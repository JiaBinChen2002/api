package com.cjb.apicommon.service;


import com.cjb.apicommon.model.entity.UserInterfaceInfo;

/**
* @author q2471
* @description 针对表【user_interface_info(用户调用接口关系)】的数据库操作Service
* @createDate 2025-07-19 11:37:29
*/
public interface InnerUserInterfaceInfoService {

    /**
     * 获取用户-接口实体类
     * @param interfaceInfoId
     * @param userId
     * @return
     */
    UserInterfaceInfo getUserInterfaceInfo(long interfaceInfoId, long userId);

    /**
     * 调用接口统计 次数 +1
     * @param userInterfaceInfo
     * @return
     */
    boolean invokeCount(UserInterfaceInfo userInterfaceInfo);
}
