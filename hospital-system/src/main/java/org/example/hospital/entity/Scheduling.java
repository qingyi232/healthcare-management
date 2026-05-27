package org.example.hospital.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.IdType;

public class Scheduling {

    // 改回 String！！！不要再用 Integer！！！
    @TableId(type = IdType.ASSIGN_UUID)
    private String scheduleId;

    private String doctorId;
    private String schedulingDate;
    private String startTime;
    private String endTime;
    private Integer totalNum;
    private Integer remainNum;
    private Integer schedulingStatus;

    public String getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getSchedulingDate() {
        return schedulingDate;
    }

    public void setSchedulingDate(String schedulingDate) {
        this.schedulingDate = schedulingDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public Integer getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Integer totalNum) {
        this.totalNum = totalNum;
    }

    public Integer getRemainNum() {
        return remainNum;
    }

    public void setRemainNum(Integer remainNum) {
        this.remainNum = remainNum;
    }

    public Integer getSchedulingStatus() {
        return schedulingStatus;
    }

    public void setSchedulingStatus(Integer schedulingStatus) {
        this.schedulingStatus = schedulingStatus;
    }
}