package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.entity.Complaint;
import org.example.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/complaint")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    /**
     * 1. 用户提交投诉/建议 (POST)
     * 前端传参: { "userId": "101", "content": "医生态度不好..." }
     */
    @PostMapping("/add")
    public String addComplaint(@RequestBody Complaint complaint) {
        // 设置默认值
        complaint.setStatus(0); // 默认为未处理
        complaint.setCreateTime(LocalDateTime.now());

        boolean result = complaintService.save(complaint);
        if (result) {
            return "提交成功";
        } else {
            return "提交失败";
        }
    }

    /**
     * 2. 管理员查看所有投诉 (GET)
     * 可以带参数 status 来筛选 (例如只看未处理的)
     */
    @GetMapping("/list")
    public List<Complaint> getAllComplaints(@RequestParam(required = false) Integer status) {
        QueryWrapper<Complaint> wrapper = new QueryWrapper<>();
        if (status != null) {
            wrapper.eq("status", status);
        }
        wrapper.orderByDesc("create_time"); // 按时间倒序
        return complaintService.list(wrapper);
    }

    /**
     * 3. 管理员处理投诉 (PUT)
     * 修改状态为已处理 (1)
     */
    @PutMapping("/handle/{id}")
    public String handleComplaint(@PathVariable String id) {
        Complaint complaint = complaintService.getById(id);
        if (complaint != null) {
            complaint.setStatus(1); // 标记为已处理
            complaintService.updateById(complaint);
            return "处理成功";
        }
        return "投诉记录不存在";
    }
}