package com.neusoft.property.mapper;

import com.neusoft.property.entity.Charge;
import org.apache.ibatis.annotations.Mapper;


import java.util.List;

@Mapper
public interface ChargeMapper {
    /**
     * 查询所有收费记录
     */
    List<Charge> selectAll();

    /**
     * 根据ID查询收费记录
     */
    Charge selectById(Integer chargeId);

    /**
     * 根据业主ID查询收费记录
     */
    List<Charge> selectByOwnerId(Integer ownerId);

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer chargeId);

    /**
     * 插入收费记录
     */
    int insert(Charge record);

    /**
     * 选择性插入
     */
    int insertSelective(Charge record);

    /**
     * 根据主键查询
     */
    Charge selectByPrimaryKey(Integer chargeId);

    /**
     * 选择性更新
     */
    int updateByPrimaryKeySelective(Charge record);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(Charge record);

    /**
     * 根据主键更新（别名方法，用于Controller）
     */
    int updateById(Charge record);

    /**
     * 根据主键删除（别名方法，用于Controller）
     */
    int deleteById(Integer chargeId);
}