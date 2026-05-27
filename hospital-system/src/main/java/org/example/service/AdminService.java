package org.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.hospital.entity.Admin;

public interface AdminService extends IService<Admin> {
    // 定义登录方法：根据用户名和密码查询管理员
    Admin login(String username, String password);
}