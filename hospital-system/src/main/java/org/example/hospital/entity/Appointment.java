package org.example.hospital.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("appointment")
public class Appointment {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 患者ID */
    @TableField("user_id")
    private String userId;

    /** ✅ 医生ID（外键） */
    @TableField("doctor_id")
    private String doctorId;

    /** 医生姓名（冗余字段，用于展示） */
    @TableField("doctor_name")
    private String doctorName;

    /** 预约日期 */
    @TableField("appointment_date")
    private LocalDate appointmentDate;

    /** 症状描述 */
    private String symptom;

    /** 状态：1-待就诊 2-已完成 3-已取消 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 非表字段：医生职称 */
    @TableField(exist = false)
    private String doctorTitle;
}