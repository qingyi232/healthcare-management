package org.example.hospital.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Department {
    private String deptId;        // 科室ID
    private String deptName;      // 科室名称
    private String deptType;      // 科室类型
    private String deptIntro;     // 科室简介 (对应截图中的 dept_intro)
    private String deptAddress;   // 科室地址
    private Date createTime;      // 创建时间
    private Date updateTime;      // 更新时间
}