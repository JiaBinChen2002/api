package com.cjb.api.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjb.api.common.ErrorCode;
import com.cjb.api.constant.CommonConstant;
import com.cjb.api.exception.ThrowUtils;
import com.cjb.api.mapper.InterfaceInfoMapper;
import com.cjb.api.model.dto.interfaceinfo.InterfaceInfoQueryRequest;
import com.cjb.api.model.vo.InterfaceInfoVO;
import com.cjb.api.service.InterfaceInfoService;
import com.cjb.api.utils.SqlUtils;
import com.cjb.apicommon.model.entity.InterfaceInfo;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author q2471
* @description 针对表【interface_info(接口信息)】的数据库操作Service实现
* @createDate 2025-07-03 20:53:41
*/
@Service
public class InterfaceInfoServiceImpl extends ServiceImpl<InterfaceInfoMapper, InterfaceInfo>
    implements InterfaceInfoService {

    @Override
    public boolean validInterfaceInfo(InterfaceInfo interfaceInfo, boolean add) {

        ThrowUtils.throwIf(interfaceInfo == null, ErrorCode.PARAMS_ERROR);

        Long id = interfaceInfo.getId();
        String name = interfaceInfo.getName();
        String description = interfaceInfo.getDescription();
        String url = interfaceInfo.getUrl();
        String requestHeader = interfaceInfo.getRequestHeader();
        String responseHeader = interfaceInfo.getResponseHeader();
        Integer status = interfaceInfo.getStatus();
        String method = interfaceInfo.getMethod();

        // 校验参数
        if(add) {
            // 添加时
            ThrowUtils.throwIf(name == null || description == null || url == null || requestHeader == null || responseHeader == null || method == null,
                    ErrorCode.PARAMS_ERROR);
        } else {
            // 更新
            ThrowUtils.throwIf(id == null || name == null || description == null || url == null || requestHeader == null || responseHeader == null || method == null || status == null,
                    ErrorCode.PARAMS_ERROR);
        }
        return true;
    }

    @Override
    public InterfaceInfoVO getInterfaceInfoVO(InterfaceInfo interfaceInfo, HttpServletRequest request) {
        InterfaceInfoVO interfaceInfoVO = new InterfaceInfoVO();
        BeanUtil.copyProperties(interfaceInfo, interfaceInfoVO);
        return interfaceInfoVO;
    }

    @Override
    public QueryWrapper<InterfaceInfo> getQueryWrapper(InterfaceInfoQueryRequest interfaceInfoQueryRequest) {
        ThrowUtils.throwIf(interfaceInfoQueryRequest == null, ErrorCode.PARAMS_ERROR, "请求参数不能为空");

        Long id = interfaceInfoQueryRequest.getId();
        String name = interfaceInfoQueryRequest.getName();
        String description = interfaceInfoQueryRequest.getDescription();
        String url = interfaceInfoQueryRequest.getUrl();
        String requestHeader = interfaceInfoQueryRequest.getRequestHeader();
        String responseHeader = interfaceInfoQueryRequest.getResponseHeader();
        Integer status = interfaceInfoQueryRequest.getStatus();
        String method = interfaceInfoQueryRequest.getMethod();
        Long userId = interfaceInfoQueryRequest.getUserId();
        String sortField = interfaceInfoQueryRequest.getSortField();
        String sortOrder = interfaceInfoQueryRequest.getSortOrder();

        QueryWrapper<InterfaceInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq(id != null, "id", id);
        queryWrapper.eq(name != null, "name", name);
        queryWrapper.like(description != null, "description", description);
        queryWrapper.eq(url != null, "url", url);
        queryWrapper.eq(requestHeader != null, "requestHeader", requestHeader);
        queryWrapper.eq(responseHeader != null, "responseHeader", responseHeader);
        queryWrapper.eq(status != null, "status", status);
        queryWrapper.eq(method != null, "method", method);
        queryWrapper.eq(userId != null, "userId", userId);

        queryWrapper.orderBy(SqlUtils.validSortField(sortField), sortOrder.equals(CommonConstant.SORT_ORDER_ASC),
                sortField);
        return queryWrapper;
    }

    @Override
    public Page<InterfaceInfoVO> getInterfaceInfoVOPage(Page<InterfaceInfo> interfaceInfoPage, HttpServletRequest request) {
        ThrowUtils.throwIf(interfaceInfoPage == null, ErrorCode.PARAMS_ERROR);

        Page<InterfaceInfoVO> interfaceInfoVOPage = new Page<>(
            interfaceInfoPage.getCurrent(),
            interfaceInfoPage.getSize(),
            interfaceInfoPage.getTotal(),
            interfaceInfoPage.searchCount()
        );
        interfaceInfoVOPage.setPages(interfaceInfoPage.getPages());

        List<InterfaceInfoVO> interfaceInfoVOList = interfaceInfoPage.getRecords().stream().map(interfaceInfo -> {
            InterfaceInfoVO interfaceInfoVO = new InterfaceInfoVO();
            BeanUtil.copyProperties(interfaceInfo, interfaceInfoVO);
            return interfaceInfoVO;
        }).collect(Collectors.toList());

        interfaceInfoVOPage.setRecords(interfaceInfoVOList);
        return interfaceInfoVOPage;
    }
}




