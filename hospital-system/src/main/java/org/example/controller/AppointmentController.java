package org.example.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.example.hospital.entity.Appointment;
import org.example.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    /**
     * 1️⃣ 用户新增预约
     */
    @PostMapping("/add")
    public Map<String, Object> addAppointment(HttpServletRequest request, @RequestBody Appointment appointment) {
        Map<String, Object> result = new HashMap<>();

        // ✅ 直接从 JWT 拦截器获取，无需转换
        String userId = (String) request.getAttribute("userId");
        System.out.println("【新增预约】用户ID：" + userId);

        if (userId == null) {
            result.put("code", 401);
            result.put("msg", "未登录");
            return result;
        }

        appointment.setUserId(userId);
        boolean saved = appointmentService.save(appointment);

        result.put("code", saved ? 200 : 500);
        result.put("msg", saved ? "预约成功" : "预约失败");
        result.put("data", saved ? appointment : null);
        return result;
    }

    /**
     * 2️⃣ 我的预约
     */
    @GetMapping("/my")
    public Map<String, Object> getMyAppointments(HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();

        // ✅ 直接强转为 String，杜绝一切类型错误
        String userId = (String) request.getAttribute("userId");
        System.out.println("【查询我的预约】用户ID：" + userId);

        if (userId == null) {
            result.put("code", 401);
            result.put("msg", "未登录");
            return result;
        }

        List<Appointment> list = appointmentService.lambdaQuery()
                .eq(Appointment::getUserId, userId)
                .list();

        result.put("code", 200);
        result.put("msg", "查询成功");
        result.put("data", list);
        return result;
    }

    /**
     * 3️⃣ 医生查看自己的预约
     */
    @GetMapping("/doctor/list")
    public Map<String, Object> doctorAppointments(HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();

        // ✅ 医生登录时，JWT 里存的也是 userId
        String doctorId = (String) request.getAttribute("userId");
        System.out.println("【医生查询预约】医生ID：" + doctorId);

        if (doctorId == null) {
            result.put("code", 401);
            result.put("msg", "未登录");
            return result;
        }

        List<Appointment> list = appointmentService.lambdaQuery()
                .eq(Appointment::getDoctorId, doctorId)
                .list();

        result.put("code", 200);
        result.put("msg", "查询成功");
        result.put("data", list);
        return result;
    }

    /**
     * 4️⃣ 医生确认就诊
     */
    @PutMapping("/confirm/{id}")
    public Map<String, Object> confirmAppointment(@PathVariable String id) {
        System.out.println("【医生确认就诊】预约ID：" + id);
        Map<String, Object> result = new HashMap<>();

        boolean updated = appointmentService.lambdaUpdate()
                .eq(Appointment::getId, id)
                .set(Appointment::getStatus, 2)
                .update();

        result.put("code", updated ? 200 : 500);
        result.put("msg", updated ? "操作成功" : "操作失败");
        return result;
    }

    /**
     * 5️⃣ 医生取消预约
     */
    @PutMapping("/cancel/{id}")
    public Map<String, Object> cancelAppointment(@PathVariable String id) {
        System.out.println("【医生取消预约】预约ID：" + id);
        Map<String, Object> result = new HashMap<>();

        boolean updated = appointmentService.lambdaUpdate()
                .eq(Appointment::getId, id)
                .set(Appointment::getStatus, 3)
                .update();

        result.put("code", updated ? 200 : 500);
        result.put("msg", updated ? "取消成功" : "取消失败");
        return result;
    }
}