package org.example.hospital.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单实体类
 * 对应数据库表: order
 */
public class Order {

    private String orderId;        // 订单唯一标识
    private String userId;          // 关联用户表
    private String doctorId;        // 关联医生表
    private String sourceId;        // 关联号源表
    private String patientName;     // 就诊人姓名
    private String patientIdcard;   // 就诊人身份证号
    private BigDecimal orderAmount; // 订单金额
    private Integer orderStatus;    // 订单状态(0待支付 1已支付 2已取消)
    private Date payTime;           // 支付时间
    private Date createTime;        // 订单创建时间

    // 无参构造
    public Order() {
    }

    // 全参构造
    public Order(String orderId, String userId, String doctorId, String sourceId, String patientName, String patientIdcard, BigDecimal orderAmount, Integer orderStatus, Date payTime, Date createTime) {
        this.orderId = orderId;
        this.userId = userId;
        this.doctorId = doctorId;
        this.sourceId = sourceId;
        this.patientName = patientName;
        this.patientIdcard = patientIdcard;
        this.orderAmount = orderAmount;
        this.orderStatus = orderStatus;
        this.payTime = payTime;
        this.createTime = createTime;
    }

    // Getter & Setter
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getSourceId() {
        return sourceId;
    }

    public void setSourceId(String sourceId) {
        this.sourceId = sourceId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientIdcard() {
        return patientIdcard;
    }

    public void setPatientIdcard(String patientIdcard) {
        this.patientIdcard = patientIdcard;
    }

    public BigDecimal getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(BigDecimal orderAmount) {
        this.orderAmount = orderAmount;
    }

    public Integer getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(Integer orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Date getPayTime() {
        return payTime;
    }

    public void setPayTime(Date payTime) {
        this.payTime = payTime;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", userId='" + userId + '\'' +
                ", doctorId='" + doctorId + '\'' +
                ", sourceId='" + sourceId + '\'' +
                ", patientName='" + patientName + '\'' +
                ", patientIdcard='" + patientIdcard + '\'' +
                ", orderAmount=" + orderAmount +
                ", orderStatus=" + orderStatus +
                ", payTime=" + payTime +
                ", createTime=" + createTime +
                '}';
    }
}