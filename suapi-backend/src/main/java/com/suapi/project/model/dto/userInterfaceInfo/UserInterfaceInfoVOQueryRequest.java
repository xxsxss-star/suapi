package com.suapi.project.model.dto.userInterfaceInfo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.suapi.project.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 查询请求
 *
 * @author suapi
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserInterfaceInfoVOQueryRequest extends PageRequest implements Serializable {

    /**
     * 调用用户昵称
     */
    private String userName;

    /**
     * 调用用户名
     */
    private String userAccount;

    /**
     * 接口名称
     */
    private String name;

    /**
     * 总调用次数
     */
    private Integer totalNum;

    /**
     * 剩余调用次数
     */
    private Integer leftNum;

    /**
     * 0-正常，1-禁用
     */
    private Integer status;



    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}