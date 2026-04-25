package com.neusoft.property.controller;

import com.neusoft.property.entity.ServiceWithBLOBs;
import com.neusoft.property.service.ServiceService;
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
@RequestMapping("/services")
public class ServiceController {

    @Autowired
    private ServiceService serviceService;

    /**
     * 显示服务记录列表
     * GET请求：http://localhost:8080/services
     */
    @GetMapping
    public String list(Model model) {
        List<ServiceWithBLOBs> services = serviceService.getAllServices();
        model.addAttribute("services", services);
        return "service/list";
    }

    /**
     * 根据业主ID查询服务记录
     * GET请求：http://localhost:8080/services/owner/{ownerId}
     */
    @GetMapping("/owner/{ownerId}")
    public String listByOwner(@PathVariable Integer ownerId, Model model) {
        List<ServiceWithBLOBs> services = serviceService.getServicesByOwnerId(ownerId);
        model.addAttribute("services", services);
        model.addAttribute("ownerId", ownerId);
        return "service/list";
    }

    /**
     * 根据员工ID查询服务记录
     * GET请求：http://localhost:8080/services/staff/{staffId}
     */
    @GetMapping("/staff/{staffId}")
    public String listByStaff(@PathVariable Integer staffId, Model model) {
        List<ServiceWithBLOBs> services = serviceService.getServicesByStaffId(staffId);
        model.addAttribute("services", services);
        model.addAttribute("staffId", staffId);
        return "service/list";
    }

    /**
     * 显示添加服务记录页面
     * GET请求：http://localhost:8080/services/add
     */
    @GetMapping("/add")
    public String addPage() {
        return "service/add";
    }

    /**
     * 保存服务记录（处理表单提交）
     * POST请求：http://localhost:8080/services/save
     */
    @PostMapping("/save")
    public String save(ServiceWithBLOBs service) {
        serviceService.addService(service);
        return "redirect:/services";
    }

    /**
     * 查看服务记录详情
     * GET请求：http://localhost:8080/services/detail/1
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        ServiceWithBLOBs service = serviceService.getServiceById(id);
        model.addAttribute("service", service);
        return "service/detail";
    }

    /**
     * 显示编辑页面
     * GET请求：http://localhost:8080/services/edit/1
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        ServiceWithBLOBs service = serviceService.getServiceById(id);
        model.addAttribute("service", service);
        return "service/edit";
    }

    /**
     * 更新服务记录
     * POST请求：http://localhost:8080/services/update
     */
    @PostMapping("/update")
    public String update(ServiceWithBLOBs service) {
        serviceService.updateService(service);
        return "redirect:/services/detail/" + service.getServiceId();
    }

    /**
     * 删除服务记录
     * GET请求：http://localhost:8080/services/delete/1
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        serviceService.deleteService(id);
        return "redirect:/services";
    }

    /**
     * 开始处理服务
     * POST请求：http://localhost:8080/services/startHandle
     */
    @PostMapping("/startHandle")
    public String startHandle(@RequestParam Integer serviceId, 
                             @RequestParam Integer staffId) {
        serviceService.startHandleService(serviceId, staffId);
        return "redirect:/services/detail/" + serviceId;
    }

    /**
     * 完成处理服务
     * POST请求：http://localhost:8080/services/completeHandle
     */
    @PostMapping("/completeHandle")
    public String completeHandle(@RequestParam Integer serviceId,
                                @RequestParam Integer staffId,
                                @RequestParam String result) {
        serviceService.handleService(serviceId, staffId, result);
        return "redirect:/services/detail/" + serviceId;
    }
}









