package com.cjb.api.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cjb.api.model.dto.interfaceinfo.InterfaceInfoQueryRequest;
import com.cjb.api.model.vo.InterfaceInfoVO;
import com.cjb.apicommon.model.entity.InterfaceInfo;

import javax.servlet.http.HttpServletRequest;

/**
* @author q2471
* @description 针对表【interface_info(接口信息)】的数据库操作Service
* @createDate 2025-07-03 20:53:41
*/
public interface InterfaceInfoService extends IService<InterfaceInfo> {

    /**
     * 验证接口信息的字段是否合法
     * @param interfaceInfo
     * @param add
     * @return
     */
    boolean validInterfaceInfo(InterfaceInfo interfaceInfo, boolean add);

    /**
     * 将Interface实体类转化为VO响应类
     * @param interfaceInfo
     * @param request
     * @return
     */
    InterfaceInfoVO getInterfaceInfoVO(InterfaceInfo interfaceInfo, HttpServletRequest request);

    /**
     * 获取查询类的queryWrapper
     * @param interfaceInfoQueryRequest
     * @return
     */
    QueryWrapper<InterfaceInfo> getQueryWrapper(InterfaceInfoQueryRequest interfaceInfoQueryRequest);

    /**
     * 获取接口信息的包装类
     * @param interfaceInfoPage
     * @param request
     * @return
     */
    Page<InterfaceInfoVO> getInterfaceInfoVOPage(Page<InterfaceInfo> interfaceInfoPage, HttpServletRequest request);
}
