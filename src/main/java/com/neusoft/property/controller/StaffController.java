package com.neusoft.property.controller;

import com.neusoft.property.entity.Staff;
import com.neusoft.property.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/staffs")
public class StaffController {

    @Autowired
    private StaffService staffService;

    /**
     * 显示员工列表
     * GET请求：http://localhost:8080/staffs
     */
    @GetMapping
    public String list(Model model) {
        List<Staff> staffs = staffService.getAllStaff();
        model.addAttribute("staffs", staffs);
        return "staff/list";
    }

    /**
     * 显示添加员工页面
     * GET请求：http://localhost:8080/staffs/add
     */
    @GetMapping("/add")
    public String addPage() {
        return "staff/add";
    }

    /**
     * 保存员工（处理表单提交）
     * POST请求：http://localhost:8080/staffs/save
     */
    @PostMapping("/save")
    public String save(Staff staff) {
        staffService.addStaff(staff);
        return "redirect:/staffs";
    }

    /**
     * 查看员工详情
     * GET请求：http://localhost:8080/staffs/detail/1
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        Staff staff = staffService.getStaffById(id);
        model.addAttribute("staff", staff);
        return "staff/detail";
    }

    /**
     * 显示编辑页面
     * GET请求：http://localhost:8080/staffs/edit/1
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Staff staff = staffService.getStaffById(id);
        model.addAttribute("staff", staff);
        return "staff/edit";
    }

    /**
     * 更新员工信息
     * POST请求：http://localhost:8080/staffs/update
     */
    @PostMapping("/update")
    public String update(Staff staff) {
        staffService.updateStaff(staff);
        return "redirect:/staffs/detail/" + staff.getStaffId();
    }

    /**
     * 删除员工
     * GET请求：http://localhost:8080/staffs/delete/1
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        staffService.deleteStaff(id);
        return "redirect:/staffs";
    }
}









