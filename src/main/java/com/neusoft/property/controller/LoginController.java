package com.neusoft.property.controller;

import com.neusoft.property.entity.Staff;
import com.neusoft.property.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private StaffService staffService;

    /**
     * 显示登录页面
     * GET请求：http://localhost:8080/login
     */
    @GetMapping
    public String loginPage() {
        return "login";
    }

    /**
     * 处理登录请求
     * POST请求：http://localhost:8080/login
     */
    @PostMapping
    public String login(@RequestParam String username,
                       @RequestParam String password,
                       HttpSession session,
                       Model model) {
        try {
            // 1. 调用Service进行登录验证
            Staff staff = staffService.login(username, password);

            if (staff != null) {
                // 2. 登录成功，将员工信息存入Session
                session.setAttribute("loginStaff", staff);
                session.setAttribute("loginStaffId", staff.getStaffId());
                session.setAttribute("loginStaffName", staff.getStaffName());

                // 3. 重定向到首页
                return "redirect:/";
            } else {
                // 4. 登录失败，返回登录页面并显示错误信息
                model.addAttribute("error", "用户名或密码错误，或员工已离职！");
                return "login";
            }
        } catch (Exception e) {
            // 5. 如果发生异常（如数据库连接异常），抛出异常让全局异常处理器处理
            throw e;
        }
    }

    /**
     * 退出登录
     * GET请求：http://localhost:8080/login/logout
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        // 清除Session
        session.invalidate();
        return "redirect:/login";
    }
}

