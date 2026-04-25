package com.neusoft.property.controller;

import com.neusoft.property.entity.Charge;
import com.neusoft.property.service.ChargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/charges")
public class ChargeController {

    @Autowired
    private ChargeService chargeService;

    /**
     * 显示收费记录列表
     * GET请求：http://localhost:8080/charges
     */
    @GetMapping
    public String list(Model model) {
        List<Charge> charges = chargeService.getAllCharges();
        model.addAttribute("charges", charges);
        return "charge/list";
    }

    /**
     * 根据业主ID查询收费记录
     * GET请求：http://localhost:8080/charges/owner/{ownerId}
     */
    @GetMapping("/owner/{ownerId}")
    public String listByOwner(@PathVariable Integer ownerId, Model model) {
        List<Charge> charges = chargeService.getChargesByOwnerId(ownerId);
        model.addAttribute("charges", charges);
        model.addAttribute("ownerId", ownerId);
        return "charge/list";
    }

    /**
     * 显示添加收费记录页面
     * GET请求：http://localhost:8080/charges/add
     */
    @GetMapping("/add")
    public String addPage() {
        return "charge/add";
    }

    /**
     * 保存收费记录（处理表单提交）
     * POST请求：http://localhost:8080/charges/save
     */
    @PostMapping("/save")
    public String save(Charge charge) {
        chargeService.addCharge(charge);
        return "redirect:/charges";
    }

    /**
     * 查看收费记录详情
     * GET请求：http://localhost:8080/charges/detail/1
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        Charge charge = chargeService.getChargeById(id);
        model.addAttribute("charge", charge);
        return "charge/detail";
    }

    /**
     * 显示编辑页面
     * GET请求：http://localhost:8080/charges/edit/1
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Charge charge = chargeService.getChargeById(id);
        model.addAttribute("charge", charge);
        return "charge/edit";
    }

    /**
     * 更新收费记录
     * POST请求：http://localhost:8080/charges/update
     */
    @PostMapping("/update")
    public String update(Charge charge) {
        chargeService.updateCharge(charge);
        return "redirect:/charges/detail/" + charge.getChargeId();
    }

    /**
     * 删除收费记录
     * GET请求：http://localhost:8080/charges/delete/1
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        chargeService.deleteCharge(id);
        return "redirect:/charges";
    }

    /**
     * 缴费处理
     * POST请求：http://localhost:8080/charges/pay
     */
    @PostMapping("/pay")
    public String pay(@RequestParam Integer chargeId, 
                     @RequestParam String paymentMethod,
                     @RequestParam Integer staffId) {
        chargeService.payCharge(chargeId, paymentMethod, staffId);
        return "redirect:/charges/detail/" + chargeId;
    }
}









