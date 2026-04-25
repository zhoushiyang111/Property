package com.neusoft.property.mapper;

import com.neusoft.property.entity.Parking;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ParkingMapper {
    /**
     * 查询所有记录
     */
    List<Parking> selectAll();

    /**
     * 根据ID查询
     */
    Parking selectById(Integer id);

    /**
     * 根据类型查询（1-公告，2-停车）
     */
    List<Parking> selectByType(Byte type);

    /**
     * 根据业主ID查询停车记录
     */
    List<Parking> selectByOwnerId(Integer ownerId);

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer id);

    /**
     * 插入记录
     */
    int insert(Parking record);

    /**
     * 选择性插入
     */
    int insertSelective(Parking record);

    /**
     * 根据主键查询
     */
    Parking selectByPrimaryKey(Integer id);

    /**
     * 选择性更新
     */
    int updateByPrimaryKeySelective(Parking record);

    /**
     * 根据主键更新（包含BLOB字段）
     */
    int updateByPrimaryKeyWithBLOBs(Parking record);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(Parking record);

    /**
     * 根据主键更新（别名方法，用于Controller）
     */
    int updateById(Parking record);

    /**
     * 根据主键删除（别名方法，用于Controller）
     */
    int deleteById(Integer id);
}