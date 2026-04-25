package com.neusoft.property.service;

import com.neusoft.property.entity.Charge;
import com.neusoft.property.mapper.ChargeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ChargeService {

    @Autowired
    private ChargeMapper chargeMapper;

    /**
     * 查询所有收费记录
     */
    public List<Charge> getAllCharges() {
        return chargeMapper.selectAll();
    }

    /**
     * 根据ID查询收费记录
     */
    public Charge getChargeById(Integer chargeId) {
        return chargeMapper.selectById(chargeId);
    }

    /**
     * 根据业主ID查询收费记录
     */
    public List<Charge> getChargesByOwnerId(Integer ownerId) {
        return chargeMapper.selectByOwnerId(ownerId);
    }

    /**
     * 添加收费记录
     * 业务逻辑：自动设置状态为未缴（0）
     */
    public int addCharge(Charge charge) {
        // 1. 设置默认状态为未缴（0）
        if (charge.getStatus() == null) {
            charge.setStatus((byte) 0);
        }

        // 2. 插入数据库
        return chargeMapper.insert(charge);
    }

    /**
     * 更新收费记录
     */
    public int updateCharge(Charge charge) {
        return chargeMapper.updateById(charge);
    }

    /**
     * 删除收费记录
     */
    public int deleteCharge(Integer chargeId) {
        return chargeMapper.deleteById(chargeId);
    }

    /**
     * 缴费处理
     * 业务逻辑：设置缴费时间和状态为已缴（1）
     */
    public int payCharge(Integer chargeId, String paymentMethod, Integer staffId) {
        Charge charge = chargeMapper.selectById(chargeId);
        if (charge == null) {
            throw new RuntimeException("收费记录不存在");
        }

        // 设置缴费时间
        charge.setPaymentTime(new Date());
        // 设置缴费方式
        charge.setPaymentMethod(paymentMethod);
        // 设置操作员工ID
        charge.setStaffId(staffId);
        // 设置状态为已缴（1）
        charge.setStatus((byte) 1);

        return chargeMapper.updateById(charge);
    }
}









