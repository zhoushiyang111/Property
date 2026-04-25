package com.neusoft.property.service;

import com.neusoft.property.entity.ServiceWithBLOBs;
import com.neusoft.property.mapper.ServiceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ServiceService {

    @Autowired
    private ServiceMapper serviceMapper;

    /**
     * 查询所有服务记录
     */
    public List<ServiceWithBLOBs> getAllServices() {
        return serviceMapper.selectAll();
    }

    /**
     * 根据ID查询服务记录
     */
    public ServiceWithBLOBs getServiceById(Integer serviceId) {
        return serviceMapper.selectById(serviceId);
    }

    /**
     * 根据业主ID查询服务记录
     */
    public List<ServiceWithBLOBs> getServicesByOwnerId(Integer ownerId) {
        return serviceMapper.selectByOwnerId(ownerId);
    }

    /**
     * 根据员工ID查询服务记录
     */
    public List<ServiceWithBLOBs> getServicesByStaffId(Integer staffId) {
        return serviceMapper.selectByStaffId(staffId);
    }

    /**
     * 添加服务记录（报修或投诉）
     * 业务逻辑：自动设置提交时间和状态
     */
    public int addService(ServiceWithBLOBs service) {
        // 1. 设置提交时间为当前时间
        if (service.getCreateTime() == null) {
            service.setCreateTime(new Date());
        }

        // 2. 设置默认状态为待处理（0）
        if (service.getStatus() == null) {
            service.setStatus((byte) 0);
        }

        // 3. 插入数据库
        return serviceMapper.insert(service);
    }

    /**
     * 更新服务记录
     */
    public int updateService(ServiceWithBLOBs service) {
        return serviceMapper.updateById(service);
    }

    /**
     * 删除服务记录
     */
    public int deleteService(Integer serviceId) {
        return serviceMapper.deleteById(serviceId);
    }

    /**
     * 处理服务记录
     * 业务逻辑：设置处理员工、处理时间和状态
     */
    public int handleService(Integer serviceId, Integer staffId, String result) {
        ServiceWithBLOBs service = serviceMapper.selectById(serviceId);
        if (service == null) {
            throw new RuntimeException("服务记录不存在");
        }

        // 设置处理员工ID
        service.setStaffId(staffId);
        // 设置处理时间
        service.setHandleTime(new Date());
        // 设置处理结果
        service.setResult(result);
        // 设置状态为已完成（2）
        service.setStatus((byte) 2);

        return serviceMapper.updateById(service);
    }

    /**
     * 开始处理服务记录
     * 业务逻辑：设置处理员工和状态为处理中（1）
     */
    public int startHandleService(Integer serviceId, Integer staffId) {
        ServiceWithBLOBs service = serviceMapper.selectById(serviceId);
        if (service == null) {
            throw new RuntimeException("服务记录不存在");
        }

        // 设置处理员工ID
        service.setStaffId(staffId);
        // 设置状态为处理中（1）
        service.setStatus((byte) 1);

        return serviceMapper.updateById(service);
    }
}









