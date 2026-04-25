package com.neusoft.property.service;

import com.neusoft.property.entity.Owner;
import com.neusoft.property.mapper.OwnerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class OwnerService {

    @Autowired
    private OwnerMapper ownerMapper;

    /**
     * 查询所有业主
     */
    public List<Owner> getAllOwners() {
        return ownerMapper.selectAll();
    }

    /**
     * 根据ID查询业主
     */
    public Owner getOwnerById(Integer ownerId) {
        return ownerMapper.selectById(ownerId);
    }

    /**
     * 添加业主
     * 业务逻辑：自动设置注册时间和状态
     */
    public int addOwner(Owner owner) {
        // 1. 设置注册时间为当前时间
        if (owner.getRegisterTime() == null) {
            owner.setRegisterTime(new Date());
        }

        // 2. 设置默认状态为正常（1）
        if (owner.getStatus() == null) {
            owner.setStatus((byte) 1);
        }

        // 3. 插入数据库
        return ownerMapper.insert(owner);
    }

    /**
     * 更新业主信息
     */
    public int updateOwner(Owner owner) {
        return ownerMapper.updateById(owner);
    }

    /**
     * 删除业主
     */
    public int deleteOwner(Integer ownerId) {
        return ownerMapper.deleteById(ownerId);
    }
}









