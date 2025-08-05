package com.cjb.apicommon.service;

import com.cjb.apicommon.model.entity.InterfaceInfo;

/**
* @author q2471
* @description 针对表【interface_info(接口信息)】的数据库操作Service
* @createDate 2025-07-03 20:53:41
*/
public interface InnerInterfaceInfoService {
    /**
     * 从数据库判断模拟接口是否存在（请求路径、请求方法、请求参数）
     * @param url
     * @param method
     * @return
     */
    InterfaceInfo getInterfaceInfo(String url, String method);
}
