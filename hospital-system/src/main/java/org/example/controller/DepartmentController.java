package org.example.controller;

import org.example.hospital.entity.Department;
import org.example.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // 测试
    @GetMapping("/test")
    public String test() {
        return "department controller ok";
    }

    // 新增
    @PostMapping
    public String add(@RequestBody Department department) {
        return departmentService.add(department) ? "添加成功" : "添加失败";
    }

    // 查询单个
    @GetMapping("/{id}")
    public Department getById(@PathVariable String id) {
        return departmentService.getById(id);
    }

    // 查询全部
    @GetMapping
    public List<Department> getAll() {
        return departmentService.getAll();
    }

    // 更新
    @PutMapping("/{id}")
    public String update(@PathVariable String id,
                         @RequestBody Department department) {
        department.setDeptId(id);
        return departmentService.update(department) ? "更新成功" : "更新失败";
    }

    // 删除
    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        return departmentService.deleteById(id) ? "删除成功" : "删除失败";
    }
}