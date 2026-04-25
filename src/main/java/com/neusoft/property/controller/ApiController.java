package com.neusoft.property.controller;

import com.neusoft.property.entity.*;
import com.neusoft.property.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST API控制器 - 提供JSON格式的数据接口
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private OwnerService ownerService;

    @Autowired
    private StaffService staffService;

    @Autowired
    private ChargeService chargeService;

    @Autowired
    private ServiceService serviceService;

    @Autowired
    private ParkingService parkingService;

    /**
     * 获取业主列表
     */
    @GetMapping("/owners")
    public ResponseEntity<Map<String, Object>> getOwners() {
        List<Owner> owners = ownerService.getAllOwners();
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", owners);
        result.put("type", "owners");
        result.put("title", "业主管理");
        return ResponseEntity.ok(result);
    }

    /**
     * 获取员工列表
     */
    @GetMapping("/staffs")
    public ResponseEntity<Map<String, Object>> getStaffs() {
        List<Staff> staffs = staffService.getAllStaff();
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", staffs);
        result.put("type", "staffs");
        result.put("title", "员工管理");
        return ResponseEntity.ok(result);
    }

    /**
     * 获取收费记录列表
     */
    @GetMapping("/charges")
    public ResponseEntity<Map<String, Object>> getCharges() {
        List<Charge> charges = chargeService.getAllCharges();
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", charges);
        result.put("type", "charges");
        result.put("title", "收费管理");
        return ResponseEntity.ok(result);
    }

    /**
     * 获取服务记录列表
     */
    @GetMapping("/services")
    public ResponseEntity<Map<String, Object>> getServices() {
        List<ServiceWithBLOBs> services = serviceService.getAllServices();
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", services);
        result.put("type", "services");
        result.put("title", "服务管理");
        return ResponseEntity.ok(result);
    }

    /**
     * 获取停车/公告列表
     */
    @GetMapping("/parkings")
    public ResponseEntity<Map<String, Object>> getParkings() {
        List<Parking> parkings = parkingService.getAllParkings();
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", parkings);
        result.put("type", "parkings");
        result.put("title", "停车/公告管理");
        return ResponseEntity.ok(result);
    }
}




