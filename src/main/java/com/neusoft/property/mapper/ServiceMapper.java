package com.neusoft.property.mapper;

import com.neusoft.property.entity.Service;
import com.neusoft.property.entity.ServiceWithBLOBs;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ServiceMapper {
    /**
     * 查询所有服务记录
     */
    List<ServiceWithBLOBs> selectAll();

    /**
     * 根据ID查询服务记录
     */
    ServiceWithBLOBs selectById(Integer serviceId);

    /**
     * 根据业主ID查询服务记录
     */
    List<ServiceWithBLOBs> selectByOwnerId(Integer ownerId);

    /**
     * 根据员工ID查询服务记录
     */
    List<ServiceWithBLOBs> selectByStaffId(Integer staffId);

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer serviceId);

    /**
     * 插入服务记录
     */
    int insert(ServiceWithBLOBs record);

    /**
     * 选择性插入
     */
    int insertSelective(ServiceWithBLOBs record);

    /**
     * 根据主键查询
     */
    ServiceWithBLOBs selectByPrimaryKey(Integer serviceId);

    /**
     * 选择性更新
     */
    int updateByPrimaryKeySelective(ServiceWithBLOBs record);

    /**
     * 根据主键更新（包含BLOB字段）
     */
    int updateByPrimaryKeyWithBLOBs(ServiceWithBLOBs record);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(Service record);

    /**
     * 根据主键更新（别名方法，用于Controller）
     */
    int updateById(ServiceWithBLOBs record);

    /**
     * 根据主键删除（别名方法，用于Controller）
     */
    int deleteById(Integer serviceId);
}