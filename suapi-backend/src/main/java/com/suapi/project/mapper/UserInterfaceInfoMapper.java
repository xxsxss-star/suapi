package com.suapi.project.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.suapi.project.model.dto.userInterfaceInfo.UserInterfaceInfoVOQueryRequest;
import com.suapi.project.model.vo.UserInterfaceInfoVO;
import com.suapi.suapicommon.model.entity.UserInterfaceInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author xidian
* @description 针对表【user_interface_info(用户调用接口关系)】的数据库操作Mapper
* @createDate 2025-04-09 16:02:35
* @Entity generator.domain.UserInterfaceInfo
*/
public interface UserInterfaceInfoMapper extends BaseMapper<UserInterfaceInfo> {

    //List<UserInterfaceInfoVO> selectUserInterfaceInfoVOListByPage(Page<UserInterfaceInfoVO> userInterfaceInfoVOPage, UserInterfaceInfoVOQueryRequest userInterfaceInfoVOQueryRequest);
    Page<UserInterfaceInfoVO> selectUserInterfaceInfoVOListByPage(Page<UserInterfaceInfoVO> userInterfaceInfoVOPage,
                                                                  @Param("userInterfaceInfoVOQueryRequest") UserInterfaceInfoVOQueryRequest userInterfaceInfoVOQueryRequest);
}




