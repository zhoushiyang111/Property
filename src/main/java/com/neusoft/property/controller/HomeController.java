package com.neusoft.property.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {

    /**
     * 首页
     * GET请求：http://localhost:8080/
     * 允许未登录用户访问首页，但无法点击查看模块内容（由前端控制）
     */
    @GetMapping
    public String index() {
        return "index";
    }
}






