package org.example.controller;

import org.example.hospital.entity.Doctor;
import org.example.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctor")
@CrossOrigin
public class DoctorController {

    @Resource
    private DoctorService doctorService;

    // 🔥 给小程序用：获取所有医生（自动匹配姓名）
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> res = new HashMap<>();
        List<Doctor> list = doctorService.listAll();
        res.put("code", 200);
        res.put("data", list);
        return res;
    }

    @GetMapping("/detail")
    public Map<String, Object> detail(@RequestParam String doctorId) {
        Map<String, Object> res = new HashMap<>();
        Doctor doctor = doctorService.getById(doctorId);
        res.put("code", 200);
        res.put("data", doctor);
        return res;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Doctor doctor) {
        Map<String, Object> res = new HashMap<>();
        try {
            boolean ok = doctorService.save(doctor);
            res.put("code", ok ? 200 : 500);
            res.put("msg", ok ? "添加成功" : "添加失败");
        } catch (Exception e) {
            res.put("code", 500);
            res.put("msg", "系统异常：" + e.getMessage());
        }
        return res;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Doctor doctor) {
        Map<String, Object> res = new HashMap<>();
        try {
            boolean ok = doctorService.updateById(doctor);
            res.put("code", ok ? 200 : 500);
            res.put("msg", ok ? "修改成功" : "修改失败");
        } catch (Exception e) {
            res.put("code", 500);
            res.put("msg", "系统异常：" + e.getMessage());
        }
        return res;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam String doctorId) {
        Map<String, Object> res = new HashMap<>();
        try {
            boolean ok = doctorService.removeById(doctorId);
            res.put("code", ok ? 200 : 500);
            res.put("msg", ok ? "删除成功" : "删除失败");
        } catch (Exception e) {
            res.put("code", 500);
            res.put("msg", "系统异常：" + e.getMessage());
        }
        return res;
    }
}