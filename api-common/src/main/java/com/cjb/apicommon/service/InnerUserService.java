package com.cjb.apicommon.service;

import com.cjb.apicommon.model.entity.User;

/**
 * 用户服务
 */
public interface InnerUserService {
    /**
     * 数据库中查是否已分配给用户密钥（accessKey）
     * @param accessKey
     * @return
     */
    User getInvokeUser(String accessKey);
}
