package com.cjb.apiclientsdk.client;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.cjb.apiclientsdk.model.entity.User;
import com.cjb.apiclientsdk.utils.DigestUtil;


import java.util.HashMap;
import java.util.Map;

/**
 * 调用第三方接口的客户端
 *
 */
public class BinApiClient {

    private static final String GATEWAY_HOST = "http://localhost:8090";

    private String accessKey;

    private String secretKey;

    public BinApiClient(String accessKey, String secretKey) {
        this.accessKey = accessKey;
        this.secretKey = secretKey;
    }

    public String getNameByGet(String name) {
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("name", name);

        String result = HttpUtil.get(GATEWAY_HOST + "/api/name/", paramMap);
        System.out.println(result);
        return result;
    }

    public String getNameByPost(String name) {
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("name", name);

        String result= HttpUtil.post(GATEWAY_HOST + "/api/name/", paramMap);
        return result;
    }

    public String getUserNameByPost(User user) {
        String json = JSONUtil.toJsonStr(user);
        // 向网关发送请求
        HttpResponse httpResponse = HttpRequest.post(GATEWAY_HOST + "/api/name/json/")
                .addHeaders(getHeaderMap(json))
                .body(json)
                .execute();  // 执行请求
        System.out.println(httpResponse.getStatus());
        // 返回服务器返回的结果
        String result = httpResponse.body();
        System.out.println(result);
        return result;
    }

    /**
     * 补充请求头的参数
     * @param body
     * @return
     */
    private Map<String, String> getHeaderMap(String body) {
        Map<String, String> headerMap = new HashMap<>();
        headerMap.put("accessKey", accessKey);
        // headerMap.put("secretKey", secretKey);  // 不能直接传输secretKey
        headerMap.put("body", body);
        headerMap.put("sign", DigestUtil.generateSign(secretKey, body));
        headerMap.put("nonce", RandomUtil.randomNumbers(4)); // 生成一个1-100的随机数字字符串
        headerMap.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));

        return headerMap;
    }
}
