package com.suapi.suapicommon.service;


import com.suapi.suapicommon.model.entity.User;

/**
 * 用户服务
 *
 * @author suapi
 */
public interface InnerUserService{

    /**
     * 根据 ak 查询
     * @param accessKey
     * @return
     */
    User getInvokerUser(String accessKey);

}
