package com.neusoft.property.service;

import com.neusoft.property.entity.Staff;
import com.neusoft.property.mapper.StaffMapper;
import com.neusoft.property.util.Md5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class StaffService {

    @Autowired
    private StaffMapper staffMapper;

    /**
     * 查询所有员工
     */
    public List<Staff> getAllStaff() {
        return staffMapper.selectAll();
    }

    /**
     * 根据ID查询员工
     */
    public Staff getStaffById(Integer staffId) {
        return staffMapper.selectById(staffId);
    }

    /**
     * 添加员工
     * 业务逻辑：自动设置入职时间、状态和密码加密
     */
    public int addStaff(Staff staff) {
        // 1. 设置入职时间为当前时间
        if (staff.getHireTime() == null) {
            staff.setHireTime(new Date());
        }

        // 2. 设置默认状态为在职（1）
        if (staff.getStatus() == null) {
            staff.setStatus((byte) 1);
        }

        // 3. 密码MD5加密
        if (staff.getPassword() != null && !staff.getPassword().isEmpty()) {
            staff.setPassword(Md5Util.md5(staff.getPassword()));
        }

        // 4. 插入数据库
        return staffMapper.insert(staff);
    }

    /**
     * 更新员工信息
     */
    public int updateStaff(Staff staff) {
        // 如果密码不为空且未加密，则进行MD5加密
        if (staff.getPassword() != null && !staff.getPassword().isEmpty()) {
            // 检查密码是否是MD5格式（32位十六进制）
            if (!staff.getPassword().matches("^[a-fA-F0-9]{32}$")) {
                staff.setPassword(Md5Util.md5(staff.getPassword()));
            }
        }
        return staffMapper.updateById(staff);
    }

    /**
     * 删除员工
     */
    public int deleteStaff(Integer staffId) {
        return staffMapper.deleteById(staffId);
    }

    /**
     * 根据用户名查询员工（用于登录）
     */
    public Staff getStaffByUsername(String username) {
        return staffMapper.selectByUsername(username);
    }

    /**
     * 员工登录验证
     * @param username 用户名
     * @param password 密码（原始密码）
     * @return 登录成功返回员工信息，失败返回null
     */
    public Staff login(String username, String password) {
        // 1. 根据用户名查询员工
        Staff staff = staffMapper.selectByUsername(username);
        if (staff == null) {
            return null;
        }

        // 2. 验证员工状态（必须是在职）
        if (staff.getStatus() == null || staff.getStatus().byteValue() != 1) {
            return null;
        }

        // 3. 验证密码（MD5加密后比较）
        if (staff.getPassword() != null && Md5Util.verify(password, staff.getPassword())) {
            // 登录成功，清除密码信息（不在返回对象中暴露密码）
            staff.setPassword(null);
            return staff;
        }

        return null;
    }
}


