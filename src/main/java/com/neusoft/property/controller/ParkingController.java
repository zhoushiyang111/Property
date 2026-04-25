package com.neusoft.property.controller;

import com.neusoft.property.entity.Parking;
import com.neusoft.property.service.ParkingService;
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
@RequestMapping("/parkings")
public class ParkingController {

    @Autowired
    private ParkingService parkingService;

    /**
     * 显示所有记录列表
     * GET请求：http://localhost:8080/parkings
     */
    @GetMapping
    public String list(Model model) {
        List<Parking> parkings = parkingService.getAllParkings();
        model.addAttribute("parkings", parkings);
        return "parking/list";
    }

    /**
     * 根据类型查询（1-公告，2-停车）
     * GET请求：http://localhost:8080/parkings/type/1
     */
    @GetMapping("/type/{type}")
    public String listByType(@PathVariable Byte type, Model model) {
        List<Parking> parkings = parkingService.getParkingsByType(type);
        model.addAttribute("parkings", parkings);
        model.addAttribute("type", type);
        return "parking/list";
    }

    /**
     * 根据业主ID查询停车记录
     * GET请求：http://localhost:8080/parkings/owner/{ownerId}
     */
    @GetMapping("/owner/{ownerId}")
    public String listByOwner(@PathVariable Integer ownerId, Model model) {
        List<Parking> parkings = parkingService.getParkingsByOwnerId(ownerId);
        model.addAttribute("parkings", parkings);
        model.addAttribute("ownerId", ownerId);
        return "parking/list";
    }

    /**
     * 显示添加记录页面
     * GET请求：http://localhost:8080/parkings/add
     */
    @GetMapping("/add")
    public String addPage() {
        return "parking/add";
    }

    /**
     * 保存记录（处理表单提交）
     * POST请求：http://localhost:8080/parkings/save
     */
    @PostMapping("/save")
    public String save(Parking parking) {
        parkingService.addParking(parking);
        return "redirect:/parkings";
    }

    /**
     * 添加公告
     * POST请求：http://localhost:8080/parkings/addAnnouncement
     */
    @PostMapping("/addAnnouncement")
    public String addAnnouncement(@RequestParam String title,
                                  @RequestParam String content,
                                  @RequestParam Integer publisherId) {
        parkingService.addAnnouncement(title, content, publisherId);
        return "redirect:/parkings/type/1";
    }

    /**
     * 添加停车记录
     * POST请求：http://localhost:8080/parkings/addParkingRecord
     */
    @PostMapping("/addParkingRecord")
    public String addParkingRecord(@RequestParam Integer ownerId,
                                   @RequestParam String carPlate,
                                   @RequestParam String parkingNo) {
        parkingService.addParkingRecord(ownerId, carPlate, parkingNo);
        return "redirect:/parkings/type/2";
    }

    /**
     * 查看记录详情
     * GET请求：http://localhost:8080/parkings/detail/1
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        Parking parking = parkingService.getParkingById(id);
        model.addAttribute("parking", parking);
        return "parking/detail";
    }

    /**
     * 显示编辑页面
     * GET请求：http://localhost:8080/parkings/edit/1
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Parking parking = parkingService.getParkingById(id);
        model.addAttribute("parking", parking);
        return "parking/edit";
    }

    /**
     * 更新记录
     * POST请求：http://localhost:8080/parkings/update
     */
    @PostMapping("/update")
    public String update(Parking parking) {
        parkingService.updateParking(parking);
        return "redirect:/parkings/detail/" + parking.getId();
    }

    /**
     * 删除记录
     * GET请求：http://localhost:8080/parkings/delete/1
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        parkingService.deleteParking(id);
        return "redirect:/parkings";
    }
}









