package com.cjb.api.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cjb.api.common.BaseResponse;
import com.cjb.api.common.ResultUtils;
import com.cjb.api.mapper.UserInterfaceInfoMapper;
import com.cjb.api.model.vo.InterfaceInfoVO;
import com.cjb.api.model.vo.UserInterfaceInfoVO;
import com.cjb.api.service.InterfaceInfoService;
import com.cjb.api.service.UserInterfaceInfoService;
import com.cjb.apicommon.model.entity.InterfaceInfo;
import com.cjb.apicommon.model.entity.UserInterfaceInfo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/analysis")
public class AnalysisController {

    @Resource
    private UserInterfaceInfoMapper userInterfaceInfoMapper;

    @Resource
    private InterfaceInfoService interfaceInfoService;

//    @GetMapping("/top/interface/invoke")
//    public BaseResponse<List<InterfaceInfoVO>> listTopInvokeInterfaceInfo() {
//        List<UserInterfaceInfo> userInterfaceInfoList = userInterfaceInfoMapper.listTopInvokeInterfaceInfo(3);  	// 此时只有id和totalNum，需要关联interfaceInfo表
//        List<InterfaceInfoVO>  interfaceInfoVOList = userInterfaceInfoList.stream()
//                .map(userInterfaceInfo -> {
//                    Long interfaceInfoId = userInterfaceInfo.getInterfaceInfoId();
//                    Integer totalNum = userInterfaceInfo.getTotalNum();
//                    InterfaceInfo interfaceInfoById = interfaceInfoService.getById(interfaceInfoId);
//
//                    InterfaceInfoVO interfaceInfoVO = new InterfaceInfoVO();
//                    BeanUtil.copyProperties(interfaceInfoById, interfaceInfoVO);
//                    interfaceInfoVO.setTotalNum(totalNum);
//                    return interfaceInfoVO;
//                }).collect(Collectors.toList());
//
//        return ResultUtils.success(interfaceInfoVOList);
//    }

    @GetMapping("/top/interface/invoke")
    public BaseResponse<List<InterfaceInfoVO>> listTopInvokeInterfaceInfo() {
        // 1. 查询调用次数最多的接口
        List<UserInterfaceInfo> userInterfaceInfoList = userInterfaceInfoMapper.listTopInvokeInterfaceInfo(3);  // 此时只有id和totalNum，需要关联interfaceInfo表
        if (CollUtil.isEmpty(userInterfaceInfoList)) {
            return ResultUtils.success(Collections.emptyList());
        }

        // 2. 批量获取接口信息（避免N+1查询）
        List<Long> interfaceInfoIdList = userInterfaceInfoList.stream().map(UserInterfaceInfo::getInterfaceInfoId).collect(Collectors.toList());
        Map<Long, InterfaceInfo> interfaceInfoMap = interfaceInfoService.listByIds(interfaceInfoIdList).stream()
                .collect(Collectors.toMap(InterfaceInfo::getId, Function.identity()));

        // 3. 组装VO
        List<InterfaceInfoVO>  interfaceInfoVOList = userInterfaceInfoList.stream()
                .map(userInterfaceInfo -> {
                    Long interfaceInfoId = userInterfaceInfo.getInterfaceInfoId();
                    InterfaceInfo interfaceInfo = interfaceInfoMap.get(interfaceInfoId);
                    if (interfaceInfo == null) {
                        return null;
                    }
                    InterfaceInfoVO interfaceInfoVO = new InterfaceInfoVO();
                    BeanUtil.copyProperties(interfaceInfo, interfaceInfoVO);
                    interfaceInfoVO.setTotalNum(userInterfaceInfo.getTotalNum());
                    return interfaceInfoVO;
                }).collect(Collectors.toList());

        return ResultUtils.success(interfaceInfoVOList);
    }
}
