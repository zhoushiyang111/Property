package com.neusoft.property.controller;

import com.neusoft.property.entity.Owner;
import com.neusoft.property.service.OwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/owners")
public class OwnerController {

    @Autowired
    private OwnerService ownerService;

    /**
     * 显示业主列表
     * GET请求：http://localhost:8080/owners
     */
    @GetMapping
    public String list(Model model) {
        List<Owner> owners = ownerService.getAllOwners();
        model.addAttribute("owners", owners);
        return "owner/list";
    }

    /**
     * 显示添加业主页面
     * GET请求：http://localhost:8080/owners/add
     */
    @GetMapping("/add")
    public String addPage() {
        return "owner/add";
    }

    /**
     * 保存业主（处理表单提交）
     * POST请求：http://localhost:8080/owners/save
     */
    @PostMapping("/save")
    public String save(Owner owner) {
        ownerService.addOwner(owner);
        return "redirect:/owners";
    }

    /**
     * 查看业主详情
     * GET请求：http://localhost:8080/owners/detail/1
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        Owner owner = ownerService.getOwnerById(id);
        model.addAttribute("owner", owner);
        return "owner/detail";
    }

    /**
     * 显示编辑页面
     * GET请求：http://localhost:8080/owners/edit/1
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Owner owner = ownerService.getOwnerById(id);
        model.addAttribute("owner", owner);
        return "owner/edit";
    }

    /**
     * 更新业主信息
     * POST请求：http://localhost:8080/owners/update
     */
    @PostMapping("/update")
    public String update(Owner owner) {
        ownerService.updateOwner(owner);
        return "redirect:/owners/detail/" + owner.getOwnerId();
    }

    /**
     * 删除业主
     * GET请求：http://localhost:8080/owners/delete/1
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        ownerService.deleteOwner(id);
        return "redirect:/owners";
    }
}









