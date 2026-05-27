package org.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.example.hospital.entity.User;
import java.util.List;

public interface UserService extends IService<User> {

    /**
     * 根据ID查询用户
     */
    User getUserById(String userId);

    /**
     * 查询所有用户
     */
    List<User> getAllUsers();

    /**
     * 添加用户
     */
    boolean addUser(User user);

    /**
     * 删除用户
     */
    boolean deleteUser(String userId);

    /**
     * 登录方法
     */
    User login(User user);

    // ==================== 【患者管理】新增接口 ====================
    /**
     * 分页查询患者列表（管理员用）
     */
    IPage<User> getUserPage(Page<User> page, String userName, String userPhone);

    /**
     * 修改用户状态（冻结/解封）
     */
    boolean updateUserStatus(String userId, Integer status);
}