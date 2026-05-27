package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.hospital.entity.Doctor;
import org.example.hospital.entity.Scheduling;
import org.example.mapper.DoctorMapper;
import org.example.mapper.SchedulingMapper;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Resource
    private SchedulingMapper schedulingMapper;

    @Resource
    private DoctorMapper doctorMapper;

    // 管理员查询指定日期排班（管理员页面核心接口）
    @GetMapping("/schedule/list")
    public Map<String, Object> getScheduleList(@RequestParam(required = false) String date) {
        Map<String, Object> result = new HashMap<>();
        try {
            QueryWrapper<Scheduling> wrapper = new QueryWrapper<>();
            // 按日期筛选，不传则查全部
            if (date != null && !date.isEmpty()) {
                wrapper.eq("scheduling_date", date);
            }
            List<Scheduling> scheduleList = schedulingMapper.selectList(wrapper);

            // 关联医生信息，补全医生姓名、科室中文名（解决管理员页面显示问题）
            Map<String, Doctor> doctorMap = new HashMap<>();
            List<Doctor> doctorList = doctorMapper.selectList(null);
            doctorList.forEach(d -> doctorMap.put(d.getDoctorId(), d));

            // 科室编码转中文映射（和小程序保持一致）
            Map<String, String> deptNameMap = new HashMap<>();
            deptNameMap.put("dept001", "内科");
            deptNameMap.put("dept002", "外科");
            deptNameMap.put("dept003", "骨科");
            deptNameMap.put("dept004", "儿科");

            // 给排班数据补全医生姓名、科室中文名
            List<Map<String, Object>> resultList = scheduleList.stream().map(s -> {
                Map<String, Object> item = new HashMap<>();
                Doctor doc = doctorMap.get(s.getDoctorId());
                item.put("scheduleId", s.getScheduleId());
                item.put("doctorId", s.getDoctorId());
                item.put("doctorName", doc != null ? doc.getDoctorName() : s.getDoctorId());
                item.put("deptId", doc != null ? doc.getDeptId() : "");
                item.put("deptName", doc != null ? deptNameMap.getOrDefault(doc.getDeptId(), doc.getDeptId()) : "未知科室");
                item.put("schedulingDate", s.getSchedulingDate());
                item.put("startTime", s.getStartTime());
                item.put("endTime", s.getEndTime());
                item.put("totalNum", s.getTotalNum());
                item.put("remainNum", s.getRemainNum());
                item.put("status", s.getSchedulingStatus());
                return item;
            }).toList();

            result.put("code", 200);
            result.put("data", resultList);
            result.put("msg", "查询成功");
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "加载失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员新增/修改排班
    @PostMapping("/schedule/save")
    public Map<String, Object> saveSchedule(@RequestBody Scheduling scheduling) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (scheduling.getScheduleId() == null || scheduling.getScheduleId().isEmpty()) {
                // 新增：MyBatis-Plus自动生成UUID
                schedulingMapper.insert(scheduling);
            } else {
                // 修改
                schedulingMapper.updateById(scheduling);
            }
            result.put("code", 200);
            result.put("msg", "保存成功");
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "保存失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员删除排班
    @DeleteMapping("/schedule/delete/{id}")
    public Map<String, Object> deleteSchedule(@PathVariable String id) {
        Map<String, Object> result = new HashMap<>();
        try {
            schedulingMapper.deleteById(id);
            result.put("code", 200);
            result.put("msg", "删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "删除失败：" + e.getMessage());
        }
        return result;
    }
}