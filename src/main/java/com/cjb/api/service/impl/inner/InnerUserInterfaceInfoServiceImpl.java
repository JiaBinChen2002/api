package com.cjb.api.service.impl.inner;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cjb.api.mapper.UserInterfaceInfoMapper;
import com.cjb.api.service.UserInterfaceInfoService;
import com.cjb.apicommon.model.entity.UserInterfaceInfo;
import com.cjb.apicommon.service.InnerUserInterfaceInfoService;
import org.apache.dubbo.config.annotation.DubboService;

import javax.annotation.Resource;

@DubboService
public class InnerUserInterfaceInfoServiceImpl implements InnerUserInterfaceInfoService {

    @Resource
    private UserInterfaceInfoMapper userInterfaceInfoMapper;

    @Override
    public UserInterfaceInfo getUserInterfaceInfo(long interfaceInfoId, long userId) {
        QueryWrapper<UserInterfaceInfo> queryWrapper = new QueryWrapper<UserInterfaceInfo>();
        queryWrapper.eq("userId", userId);
        queryWrapper.eq("interfaceInfoId", interfaceInfoId);
        return userInterfaceInfoMapper.selectOne(queryWrapper);
    }

    @Override
    public boolean invokeCount(UserInterfaceInfo userInterfaceInfo) {
        userInterfaceInfo.setTotalNum(userInterfaceInfo.getTotalNum() + 1);
        userInterfaceInfo.setLeftNum(userInterfaceInfo.getLeftNum() - 1);
        int res = userInterfaceInfoMapper.updateById(userInterfaceInfo);
        return res > 0;
    }
}
