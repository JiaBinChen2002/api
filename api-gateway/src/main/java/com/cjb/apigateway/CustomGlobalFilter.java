package com.cjb.apigateway;

import cn.hutool.core.util.StrUtil;
import com.cjb.apiclientsdk.utils.DigestUtil;
import com.cjb.apicommon.model.entity.InterfaceInfo;
import com.cjb.apicommon.model.entity.User;
import com.cjb.apicommon.model.entity.UserInterfaceInfo;
import com.cjb.apicommon.service.InnerInterfaceInfoService;
import com.cjb.apicommon.service.InnerUserInterfaceInfoService;
import com.cjb.apicommon.service.InnerUserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.List;

/**
 * 全局过滤
 */
@Slf4j
@Component
public class CustomGlobalFilter implements GlobalFilter, Ordered {

    @DubboReference
    private InnerUserService innerUserService;

    @DubboReference
    private InnerInterfaceInfoService innerInterfaceInfoService;

    @DubboReference
    private InnerUserInterfaceInfoService innerUserInterfaceInfoService;

    private static final List<String> IP_WHITE_LIST = Collections.singletonList("127.0.0.1");

    private static final String INNER_GATEWAY_ADDRESS = "http://localhost:8123";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // 1.用户发送请求到网关
        // 2.请求日志
        ServerHttpRequest request = exchange.getRequest();
        String url = String.valueOf(request.getPath());
        String method = String.valueOf(request.getMethod());
        log.info("请求唯一标识:" + request.getId());
        log.info("请求路径:" + url);
        log.info("请求方法:" + method);
        log.info("请求参数:" + request.getQueryParams());
        String sourceAddress = request.getLocalAddress().getHostString();
        log.info("请求来源地址的域名:" + sourceAddress);
        log.info("请求来源地址:" + request.getRemoteAddress());

        // 拿到响应
        ServerHttpResponse response = exchange.getResponse();
        // 3.（黑白名单）
        if (!IP_WHITE_LIST.contains(sourceAddress)) {
            return handleNoAuth(response);
        }
        // 4.网关对用户进行鉴权
        HttpHeaders headers = request.getHeaders();
        String accessKey = headers.getFirst("accessKey");
        String sign = headers.getFirst("sign");
        String nonce = headers.getFirst("nonce");
        String timestamp = headers.getFirst("timestamp");
        String body = headers.getFirst("body");

            // 1.验证必填参数是否存在
        if (StrUtil.isAllBlank(accessKey, sign, nonce, timestamp, body)) {
            log.error("请求头参数不完整;");
            throw new RuntimeException("请求头参数不完整;");
        }
            // 2.验证时间戳是否有效 假设允许5分钟内的请求
        long currentTime = System.currentTimeMillis() / 1000;
        long requestTime = Long.parseLong(timestamp);
        long timeDiff = currentTime - requestTime;
        if (timeDiff > 5 * 60) {
            log.error("请求已过时");
            return handleNoAuth(response);
        }
            // 3.验证nonce是否重复
//        if (nonceUtil.hasMember(nonce)) {
//            log.error("重复请求");
//            throw new RuntimeException("重复请求");
//        }
//        nonceUtil.add(nonce);

            // 4.验证accessKey是否存在
        User invokeUser = innerUserService.getInvokeUser(accessKey);
        if (invokeUser == null) {
            return handleNoAuth(response);
        }
        // 5.验证签名
        String secretKey = invokeUser.getSecretKey();
        String serverSign = DigestUtil.generateSign(secretKey, body);
        if (!sign.equals(serverSign)) {
            log.error("密钥错误");
            throw new RuntimeException("密钥错误");
        }
        // 5.接口是否存在
        InterfaceInfo interfaceInfo = innerInterfaceInfoService.getInterfaceInfo(INNER_GATEWAY_ADDRESS + url, method);
        if (interfaceInfo == null) {
            return handleNoAuth(response);
        }
        UserInterfaceInfo userInterfaceInfo = innerUserInterfaceInfoService.getUserInterfaceInfo(interfaceInfo.getId(), invokeUser.getId());
        if (userInterfaceInfo == null || userInterfaceInfo.getLeftNum() <= 0) {
            return handleNoAuth(response);
        }
        // 6.请求转发，调用模拟接口
        return chain.filter(exchange)
                .then(Mono.fromRunnable(() -> {
                    // 5. 记录响应日志（异步回调）
                    ServerHttpResponse res = exchange.getResponse();
                    log.info("响应状态码: " + res.getStatusCode());

                    // 6. 根据响应结果处理
                    if (res.getStatusCode() == HttpStatus.OK) {
                        log.info("接口调用成功");
                        innerUserInterfaceInfoService.invokeCount(userInterfaceInfo);
                    } else {
                        log.error("接口调用失败");
                        // 这里可以记录错误日志或发送告警
                        handleNoAuth(res);
                    }
                }));
    }

    @Override
    public int getOrder() {
        return -1;
    }

    public Mono<Void> handleNoAuth(ServerHttpResponse response) {
        // 设置状态码为403 禁止访问
        response.setStatusCode(HttpStatus.FORBIDDEN);
        // 返回处理完成的响应
        return response.setComplete();
    }

    public Mono<Void> handleInvokeError(ServerHttpResponse response) {
        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        return response.setComplete();
    }
}
