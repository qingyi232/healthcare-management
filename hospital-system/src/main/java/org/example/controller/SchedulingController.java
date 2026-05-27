package org.example.controller;

import org.example.hospital.entity.Scheduling;
import org.example.service.SchedulingService;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
public class SchedulingController {

    @Resource
    private SchedulingService schedulingService;

    // ==================== 小程序接口 ====================
    @GetMapping("/api/scheduling")
    public List<Scheduling> getAllForApi() {
        return schedulingService.getAllSchedules();
    }

    @GetMapping("/api/scheduling/{id}")
    public Scheduling getOneApi(@PathVariable String id) {
        return schedulingService.getById(id);
    }

    @PostMapping("/api/scheduling")
    public boolean addApi(@RequestBody Scheduling scheduling) {
        return schedulingService.add(scheduling);
    }

    @PutMapping("/api/scheduling")
    public boolean updateApi(@RequestBody Scheduling scheduling) {
        return schedulingService.update(scheduling);
    }

    @DeleteMapping("/api/scheduling/{id}")
    public boolean deleteApi(@PathVariable String id) {
        return schedulingService.delete(id);
    }

    // ✅ 修复 500：加 try-catch，绝不崩！
    @PostMapping("/api/scheduling/auto")
    public String autoScheduleApi(@RequestBody Map<String, String> params) {
        try {
            String date = params.get("date");
            System.out.println("自动排班日期：" + date);
            schedulingService.autoSchedule(date);
            return "success";
        } catch (Exception e) {
            e.printStackTrace(); // 后台打印错误
            return "fail";
        }
    }

    // ==================== 管理后台接口 ====================
    @GetMapping("/scheduling")
    public List<Scheduling> getAll() {
        return schedulingService.getAllSchedules();
    }

    @GetMapping("/scheduling/{id}")
    public Scheduling getOne(@PathVariable String id) {
        return schedulingService.getById(id);
    }

    @PostMapping("/scheduling")
    public boolean add(@RequestBody Scheduling scheduling) {
        return schedulingService.add(scheduling);
    }

    @PutMapping("/scheduling")
    public boolean update(@RequestBody Scheduling scheduling) {
        return schedulingService.update(scheduling);
    }

    @DeleteMapping("/scheduling/{id}")
    public boolean delete(@PathVariable String id) {
        return schedulingService.delete(id);
    }

    @PostMapping("/scheduling/auto")
    public String autoSchedule(@RequestBody Map<String, String> params) {
        try {
            String date = params.get("date");
            schedulingService.autoSchedule(date);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "fail";
        }
    }
}