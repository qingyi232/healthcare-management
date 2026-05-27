package org.example.service.impl;

import org.example.hospital.entity.Department;
import org.example.mapper.DepartmentMapper;
import org.example.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentMapper departmentMapper;

    public DepartmentServiceImpl(DepartmentMapper departmentMapper) {
        this.departmentMapper = departmentMapper;
    }

    @Override
    public boolean add(Department department) {
        return departmentMapper.insert(department) > 0;
    }

    @Override
    public Department getById(String deptId) {
        return departmentMapper.selectById(deptId);
    }

    @Override
    public List<Department> getAll() {
        return departmentMapper.selectAll();
    }

    @Override
    public boolean update(Department department) {
        return departmentMapper.update(department) > 0;
    }

    @Override
    public boolean deleteById(String deptId) {
        return departmentMapper.deleteById(deptId) > 0;
    }
}