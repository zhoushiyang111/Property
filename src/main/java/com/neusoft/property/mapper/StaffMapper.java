package com.neusoft.property.mapper;

import com.neusoft.property.entity.Staff;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StaffMapper {
    /**
     * 查询所有员工
     */
    List<Staff> selectAll();

    /**
     * 根据ID查询员工
     */
    Staff selectById(Integer staffId);

    /**
     * 根据用户名查询员工（用于登录）
     */
    Staff selectByUsername(String username);

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer staffId);

    /**
     * 插入员工
     */
    int insert(Staff record);

    /**
     * 选择性插入
     */
    int insertSelective(Staff record);

    /**
     * 根据主键查询
     */
    Staff selectByPrimaryKey(Integer staffId);

    /**
     * 选择性更新
     */
    int updateByPrimaryKeySelective(Staff record);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(Staff record);

    /**
     * 根据主键更新（别名方法，用于Controller）
     */
    int updateById(Staff record);

    /**
     * 根据主键删除（别名方法，用于Controller）
     */
    int deleteById(Integer staffId);
}