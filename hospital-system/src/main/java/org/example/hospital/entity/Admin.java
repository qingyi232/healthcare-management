package org.example.hospital.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 管理员实体类
 * 对应数据库表：admin
 */
@Data
@TableName("admin")
public class Admin {

    /**
     * 管理员ID (主键)
     * 对应数据库字段：admin_id
     */
    @TableId(value = "admin_id", type = IdType.NONE)
    private String adminId;

    /**
     * 关联用户ID
     * 对应数据库字段：user_id
     */
    @TableField("user_id")
    private String userId;

    /**
     * 管理员等级
     * 对应数据库字段：admin_level
     */
    @TableField("admin_level")
    private Integer adminLevel;

    /**
     * 最近登录时间
     * 对应数据库字段：last_login_time
     */
    @TableField("last_login_time")
    private LocalDateTime lastLoginTime;

    /**
     * 创建时间
     * 对应数据库字段：create_time
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     * 对应数据库字段：update_time
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    // ==========================================
    // 下面是新增的字段（用于接收前端登录参数）
    // ==========================================

    /**
     * 登录用户名（非数据库字段）
     * exist = false 表示该属性在数据库表中不存在
     */
    @TableField(exist = false)
    private String username;

    /**
     * 登录密码（非数据库字段）
     * exist = false 表示该属性在数据库表中不存在
     */
    @TableField(exist = false)
    private String password;
}