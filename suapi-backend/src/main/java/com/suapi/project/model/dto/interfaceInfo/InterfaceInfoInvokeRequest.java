package com.suapi.project.model.dto.interfaceInfo;

import lombok.Data;

import java.io.Serializable;

/**
 * 调用接口
 *
 * @TableName product
 */
@Data
public class InterfaceInfoInvokeRequest implements Serializable {

    /**
     * 接口id
     */
    private Long id;

    /**
     * 用户发送的请求参数
     */
    private String userRequestParams;

    private static final long serialVersionUID = 1L;

}