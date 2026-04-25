package com.neusoft.property.mapper;

import com.neusoft.property.entity.Owner;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OwnerMapper {
    /**
     * 查询所有业主
     */
    List<Owner> selectAll();

    /**
     * 根据ID查询业主
     */
    Owner selectById(Integer ownerId);

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer ownerId);

    /**
     * 插入业主
     */
    int insert(Owner record);

    /**
     * 选择性插入
     */
    int insertSelective(Owner record);

    /**
     * 根据主键查询
     */
    Owner selectByPrimaryKey(Integer ownerId);

    /**
     * 选择性更新
     */
    int updateByPrimaryKeySelective(Owner record);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(Owner record);

    /**
     * 根据主键更新（别名方法，用于Controller）
     */
    int updateById(Owner record);

    /**
     * 根据主键删除（别名方法，用于Controller）
     */
    int deleteById(Integer ownerId);
}