package org.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper; // 必须导入这个
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.hospital.entity.Admin;
import org.example.mapper.AdminMapper; // 注意检查你的 Mapper 路径
import org.example.service.AdminService;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {

    @Override
    public Admin login(String username, String password) {
        // 1. 创建查询构造器
        QueryWrapper<Admin> wrapper = new QueryWrapper<>();

        // 2. 设置查询条件：WHERE username = ? AND password = ?
        wrapper.eq("username", username).eq("password", password);

        // 3. 执行查询，getOne 表示只查一条数据
        return this.getOne(wrapper);
    }
}