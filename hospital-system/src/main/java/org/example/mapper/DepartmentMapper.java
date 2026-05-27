package org.example.mapper;

import org.example.hospital.entity.Department;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface DepartmentMapper {
    // 根据ID查询
    Department selectById(String deptId);

    // 查询全部
    List<Department> selectAll();

    // 新增
    int insert(Department department);

    // 更新
    int update(Department department);

    // 删除
    int deleteById(String deptId);
}