package org.example.hospital.entity;

import java.math.BigDecimal;
import java.util.Date;

public class Source {
    private String sourceId;
    private String schedulingId;
    private String doctorId;
    private String sourceTime; // 对应数据库的 TIME 类型
    private Integer sourceNum;
    private Integer remainNum;
    private BigDecimal sourcePrice; // 对应 DECIMAL
    private Integer sourceStatus;
    private Date createTime;

    // Getter & Setter (务必补全)
    public String getSourceId() { return sourceId; }
    public void setSourceId(String sourceId) { this.sourceId = sourceId; }
    public String getSchedulingId() { return schedulingId; }
    public void setSchedulingId(String schedulingId) { this.schedulingId = schedulingId; }
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getSourceTime() { return sourceTime; }
    public void setSourceTime(String sourceTime) { this.sourceTime = sourceTime; }
    public Integer getSourceNum() { return sourceNum; }
    public void setSourceNum(Integer sourceNum) { this.sourceNum = sourceNum; }
    public Integer getRemainNum() { return remainNum; }
    public void setRemainNum(Integer remainNum) { this.remainNum = remainNum; }
    public BigDecimal getSourcePrice() { return sourcePrice; }
    public void setSourcePrice(BigDecimal sourcePrice) { this.sourcePrice = sourcePrice; }
    public Integer getSourceStatus() { return sourceStatus; }
    public void setSourceStatus(Integer sourceStatus) { this.sourceStatus = sourceStatus; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}