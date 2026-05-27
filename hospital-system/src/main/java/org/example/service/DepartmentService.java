package org.example.service;

import org.example.hospital.entity.Department;
import java.util.List;

public interface DepartmentService {

    // 新增科室
    boolean add(Department department);

    // 根据 ID 查询
    Department getById(String deptId);

    // 查询全部
    List<Department> getAll();

    // 更新科室
    boolean update(Department department);

    // 删除科室
    boolean deleteById(String deptId);
}