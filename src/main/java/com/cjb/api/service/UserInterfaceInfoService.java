package com.cjb.api.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cjb.api.model.dto.userinterfaceinfo.UserInterfaceInfoQueryRequest;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cjb.api.model.vo.UserInterfaceInfoVO;
import com.cjb.apicommon.model.entity.UserInterfaceInfo;

import javax.servlet.http.HttpServletRequest;

/**
* @author q2471
* @description 针对表【user_interface_info(用户调用接口关系)】的数据库操作Service
* @createDate 2025-07-19 11:37:29
*/
public interface UserInterfaceInfoService extends IService<UserInterfaceInfo> {

    /**
     * 验证添加/修改的参数是否合法
     * @param userInterfaceInfo
     * @param add
     */
    void validUserInterfaceInfo(UserInterfaceInfo userInterfaceInfo, boolean add);

    /**
     * 获取封装类
     * @param userInterfaceInfo
     * @param request
     * @return
     */
    UserInterfaceInfoVO getUserInterfaceInfoVO(UserInterfaceInfo userInterfaceInfo, HttpServletRequest request);

    /**
     * 将查询参数封装到QueryWrapper中去
     * @param userInterfaceInfoQueryRequest
     * @return
     */
    Wrapper<UserInterfaceInfo> getQueryWrapper(UserInterfaceInfoQueryRequest userInterfaceInfoQueryRequest);

    /**
     * 将Page<Res> 变成Page<ResVO>
     * @param userInterfaceInfoPage
     * @param request
     * @return
     */
    Page<UserInterfaceInfoVO> getUserInterfaceInfoVOPage(Page<UserInterfaceInfo> userInterfaceInfoPage, HttpServletRequest request);

    /**
     * 调用接口统计
     * @param interfaceInfoId
     * @param userId
     * @return
     */
    boolean invokeCount(long interfaceInfoId, long userId);
}
