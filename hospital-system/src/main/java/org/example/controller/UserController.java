package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.hospital.entity.User;
import org.example.service.UserService;
import org.example.utils.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// ✅ 我帮你加了跨域（解决前端没数据的核心问题）
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * ✅ JWT 登录接口（支持用户 / 医生）
     */
    @PostMapping(value = "/login", consumes = "application/json")
    public Map<String, Object> login(@RequestBody User user) {

        System.out.println("✅ 进入登录接口");
        System.out.println("手机号：" + user.getUserPhone());

        Map<String, Object> result = new HashMap<>();

        if (user.getUserPhone() == null || user.getUserPassword() == null) {
            result.put("code", 400);
            result.put("msg", "手机号或密码不能为空");
            return result;
        }

        List<User> list = userService.list(
                new LambdaQueryWrapper<User>()
                        .eq(User::getUserPhone, user.getUserPhone())
                        .eq(User::getUserPassword, user.getUserPassword())
                        .last("LIMIT 1")
        );

        if (!list.isEmpty()) {
            User dbUser = list.get(0);

            // ✅ 生成 token
            String token = JwtUtil.generateToken(dbUser.getUserId());

            result.put("code", 200);
            result.put("msg", "登录成功");
            result.put("token", token);

            // ✅ 关键：返回角色（前端用来跳转）
            result.put("role", dbUser.getUserRole());

            result.put("data", dbUser);
        } else {
            result.put("code", 401);
            result.put("msg", "手机号或密码错误");
        }

        return result;
    }

    // ===================== 原来的接口不动 =====================
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("msg", "查询成功");
        result.put("data", userService.list());
        return result;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable String id) {
        Map<String, Object> result = new HashMap<>();
        User user = userService.getById(id);
        if (user != null) {
            result.put("code", 200);
            result.put("msg", "查询成功");
            result.put("data", user);
        } else {
            result.put("code", 404);
            result.put("msg", "用户不存在");
        }
        return result;
    }

    @PostMapping
    public Map<String, Object> add(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", userService.save(user) ? 200 : 500);
        result.put("msg", userService.save(user) ? "添加成功" : "添加失败");
        return result;
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable String id) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", userService.removeById(id) ? 200 : 500);
        result.put("msg", userService.removeById(id) ? "删除成功" : "删除失败");
        return result;
    }

    // ===================== ✅ 管理员患者管理 新增接口 =====================

    /**
     * 患者列表（分页 + 搜索）
     */
    @GetMapping("/admin/list")
    public Map<String, Object> adminList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            String userName,
            String userPhone) {

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (userName != null && !userName.isEmpty()) {
            wrapper.like(User::getUserName, userName);
        }
        if (userPhone != null && !userPhone.isEmpty()) {
            wrapper.like(User::getUserPhone, userPhone);
        }

        IPage<User> userPage = userService.page(new Page<>(page, size), wrapper);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("msg", "查询成功");
        result.put("data", userPage);
        return result;
    }

    /**
     * 冻结账号
     */
    @PostMapping("/admin/freeze")
    public Map<String, Object> freeze(@RequestBody Map<String, String> map) {
        String userId = map.get("userId");
        User user = new User();
        user.setUserId(userId);
        user.setUserStatus(0); // 0=冻结

        boolean ok = userService.updateById(user);

        Map<String, Object> result = new HashMap<>();
        result.put("code", ok ? 200 : 500);
        result.put("msg", ok ? "冻结成功" : "冻结失败");
        return result;
    }

    /**
     * 解封账号
     */
    @PostMapping("/admin/unfreeze")
    public Map<String, Object> unfreeze(@RequestBody Map<String, String> map) {
        String userId = map.get("userId");
        User user = new User();
        user.setUserId(userId);
        user.setUserStatus(1); // 1=正常

        boolean ok = userService.updateById(user);

        Map<String, Object> result = new HashMap<>();
        result.put("code", ok ? 200 : 500);
        result.put("msg", ok ? "解封成功" : "解封失败");
        return result;
    }

    /**
     * 加入黑名单
     */
    @PostMapping("/admin/black")
    public Map<String, Object> addBlack(@RequestBody Map<String, String> map) {
        String userId = map.get("userId");
        User user = new User();
        user.setUserId(userId);
        user.setIsBlack(1); // 1=黑名单

        boolean ok = userService.updateById(user);

        Map<String, Object> result = new HashMap<>();
        result.put("code", ok ? 200 : 500);
        result.put("msg", ok ? "加入黑名单成功" : "失败");
        return result;
    }

    /**
     * 移出黑名单
     */
    @PostMapping("/admin/unblack")
    public Map<String, Object> unblack(@RequestBody Map<String, String> map) {
        String userId = map.get("userId");
        User user = new User();
        user.setUserId(userId);
        user.setIsBlack(0);

        boolean ok = userService.updateById(user);

        Map<String, Object> result = new HashMap<>();
        result.put("code", ok ? 200 : 500);
        result.put("msg", ok ? "移出黑名单成功" : "失败");
        return result;
    }
}