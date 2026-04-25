package com.neusoft.property.service;

import com.neusoft.property.entity.Parking;
import com.neusoft.property.mapper.ParkingMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ParkingService {

    @Autowired
    private ParkingMapper parkingMapper;

    /**
     * 查询所有记录
     */
    public List<Parking> getAllParkings() {
        return parkingMapper.selectAll();
    }

    /**
     * 根据ID查询
     */
    public Parking getParkingById(Integer id) {
        return parkingMapper.selectById(id);
    }

    /**
     * 根据类型查询（1-公告，2-停车）
     */
    public List<Parking> getParkingsByType(Byte type) {
        return parkingMapper.selectByType(type);
    }

    /**
     * 根据业主ID查询停车记录
     */
    public List<Parking> getParkingsByOwnerId(Integer ownerId) {
        return parkingMapper.selectByOwnerId(ownerId);
    }

    /**
     * 添加记录
     * 业务逻辑：自动设置发布时间
     */
    public int addParking(Parking parking) {
        // 1. 设置发布时间为当前时间
        if (parking.getPublishTime() == null) {
            parking.setPublishTime(new Date());
        }

        // 2. 插入数据库
        return parkingMapper.insert(parking);
    }

    /**
     * 更新记录
     */
    public int updateParking(Parking parking) {
        return parkingMapper.updateById(parking);
    }

    /**
     * 删除记录
     */
    public int deleteParking(Integer id) {
        return parkingMapper.deleteById(id);
    }

    /**
     * 添加公告（类型为1）
     */
    public int addAnnouncement(String title, String content, Integer publisherId) {
        Parking parking = new Parking();
        parking.setType((byte) 1);
        parking.setTitle(title);
        parking.setContent(content);
        parking.setPublisherId(publisherId);
        parking.setPublishTime(new Date());
        return parkingMapper.insert(parking);
    }

    /**
     * 添加停车记录（类型为2）
     */
    public int addParkingRecord(Integer ownerId, String carPlate, String parkingNo) {
        Parking parking = new Parking();
        parking.setType((byte) 2);
        parking.setOwnerId(ownerId);
        parking.setCarPlate(carPlate);
        parking.setParkingNo(parkingNo);
        parking.setPublishTime(new Date());
        return parkingMapper.insert(parking);
    }
}









