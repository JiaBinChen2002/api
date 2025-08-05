package com.cjb.api.model.dto.interfaceinfo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.cjb.api.common.PageRequest;
import lombok.Data;

import java.io.Serializable;

/**
 * 调用接口信息类
 */
@Data
public class InterfaceInfoInvokeRequest implements Serializable {
    /**
     * 主键
     */
    private Long id;

    /**
     * 请求参数
     */
    private String requestParams;

    private static final long serialVersionUID = 1L;
}