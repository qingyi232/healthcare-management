package org.example.hospital.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("doctor")
public class Doctor {

    @TableId(value = "doctor_id", type = IdType.INPUT)
    private String doctorId;

    @TableField("user_id")
    private String userId;

    @TableField("dept_id")
    private String deptId;

    @TableField("doctor_name")
    private String doctorName;

    @TableField("doctor_title")
    private String doctorTitle;

    @TableField("doctor_expertise")
    private String doctorExpertise;

    @TableField("doctor_avatar")
    private String doctorAvatar;

    @TableField("doctor_status")
    private Integer doctorStatus;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}