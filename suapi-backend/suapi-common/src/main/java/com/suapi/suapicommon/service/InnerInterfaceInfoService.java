package com.suapi.suapicommon.service;


import com.suapi.suapicommon.model.entity.InterfaceInfo;

/**
* @author suapi
* @description 针对表【interface_info(接口信息)】的数据库操作Service
* @createDate 2025-04-07 15:14:15
*/
public interface InnerInterfaceInfoService{

    /**
     * 查询接口是否存在
     * @param url
     * @param method
     * @return
     */
    InterfaceInfo getInterfaceInfo(String url, String method);

}
