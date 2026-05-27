package org.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.hospital.entity.User;
import org.example.mapper.UserMapper;
import org.example.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;
import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User getUserById(String userId) {
        return baseMapper.getUserById(userId);
    }

    // 这里加上 public 就不报错了
    @Override
    public List<User> getAllUsers() {
        return baseMapper.getAllUsers();
    }

    @Override
    public boolean addUser(User user) {
        if (baseMapper.getUserById(user.getUserId()) != null) {
            return false;
        }
        return baseMapper.insert(user) > 0;
    }

    @Override
    public boolean deleteUser(String userId) {
        return baseMapper.deleteById(userId) > 0;
    }

    /**
     * 微信登录逻辑（全自动补全非空字段版）
     */
    @Override
    public User login(User user) {
        String nickName = user.getUserName();

        if (nickName == null || nickName.trim().isEmpty()) {
            return null;
        }

        // 1. 根据微信昵称查询用户
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name", nickName);
        User existingUser = this.getOne(queryWrapper);

        // 2. 如果是老用户，直接返回
        if (existingUser != null) {
            return existingUser;
        }

        // 3. 如果是新用户，准备自动注册数据
        String newUserId = UUID.randomUUID().toString().replace("-", "");
        user.setUserId(newUserId);

        // 1. 手机号
        if (user.getUserPhone() == null) {
            user.setUserPhone("13800000000");
        }

        // 2. 密码
        if (user.getUserPassword() == null) {
            user.setUserPassword("123456");
        }

        // 3. 身份证号
        if (user.getUserIdcard() == null) {
            user.setUserIdcard("000000000000000000");
        }

        // 4. 角色
        if (user.getUserRole() == null) {
            user.setUserRole(0);
        }

        // 5. 状态
        if (user.getUserStatus() == null) {
            user.setUserStatus(0);
        }

        // 6. 时间
        Date now = new Date();
        user.setCreateTime(now);
        user.setUpdateTime(now);

        // 4. 保存
        try {
            this.save(user);
            return user;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==================== 患者管理新增方法 ====================
    @Override
    public IPage<User> getUserPage(Page<User> page, String userName, String userPhone) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        if (userName != null && !userName.isEmpty()) {
            wrapper.like("user_name", userName);
        }
        if (userPhone != null && !userPhone.isEmpty()) {
            wrapper.like("user_phone", userPhone);
        }
        return this.page(page, wrapper);
    }

    @Override
    public boolean updateUserStatus(String userId, Integer status) {
        User user = new User();
        user.setUserId(userId);
        user.setUserStatus(status);
        return this.updateById(user);
    }
}