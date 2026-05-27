package org.example.hospital.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@TableName("user")
@Data
public class User {

    @TableId(value = "user_id", type = IdType.ASSIGN_UUID)
    private String userId;

    @TableField("user_name")
    private String userName;

    @TableField("user_phone")
    private String userPhone;

    @TableField("user_password")
    private String userPassword;

    @TableField("user_idcard")
    private String userIdcard;

    @TableField("user_role")
    private Integer userRole;

    @TableField("user_status")
    private Integer userStatus;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_time")
    private Date updateTime;

    // ====================== 患者管理新增字段 ======================
    @TableField("visit_count")
    private Integer visitCount;      // 就诊次数

    @TableField("is_black")
    private Integer isBlack;         // 是否黑名单 0=正常 1=黑名单
}