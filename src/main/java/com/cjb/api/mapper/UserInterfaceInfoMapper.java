package com.cjb.api.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cjb.apicommon.model.entity.UserInterfaceInfo;

import java.util.List;

/**
* @author q2471
* @description 针对表【user_interface_info(用户调用接口关系)】的数据库操作Mapper
* @createDate 2025-07-19 11:37:29
* @Entity com.cjb.api.model.entity.UserInterfaceInfo
*/
public interface UserInterfaceInfoMapper extends BaseMapper<UserInterfaceInfo> {
    /**
     * 获取 top N的接口信息
     * @param limit
     * @return
     */
    List<UserInterfaceInfo> listTopInvokeInterfaceInfo(int limit);
}




