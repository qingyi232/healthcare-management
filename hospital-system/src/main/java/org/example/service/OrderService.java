package org.example.service;

import org.example.hospital.entity.Order;
import org.example.hospital.entity.Source;
import org.example.mapper.OrderMapper;
import org.example.mapper.SourceMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderMapper orderMapper;
    private final SourceMapper sourceMapper;

    // 构造器注入（推荐写法）
    public OrderService(OrderMapper orderMapper, SourceMapper sourceMapper) {
        this.orderMapper = orderMapper;
        this.sourceMapper = sourceMapper;
    }

    /**
     * 创建预约订单（核心业务逻辑）
     * @param userId 用户ID
     * @param sourceId 号源ID
     * @return 成功返回订单对象，失败返回null
     */
    @Transactional // 事务注解：保证扣号和建单要么都成功，要么都失败
    public Order createOrder(String userId, String sourceId) {
        // 1. 锁定号源（利用数据库行锁，防止超卖）
        int updatedRows = sourceMapper.lockSource(sourceId);

        // 如果更新行数为0，说明号源已被抢光或不存在
        if (updatedRows == 0) {
            return null;
        }

        // 2. 查询号源信息，用于填充订单
        // （注意：这里为了演示简化，实际项目中你可能需要在lock前先查一次Source对象）
        // Source source = sourceMapper.selectById(sourceId);

        // 3. 生成订单对象
        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString().replace("-", "")); // 生成唯一订单ID
        order.setUserId(userId);
        // order.setDoctorId(source.getDoctorId()); // 从号源中获取医生ID
        order.setSourceId(sourceId);
        order.setPatientName("张三"); // 实际应从前端传入或从User表查询
        order.setPatientIdcard("110101199901011234"); // 实际应从前端传入
        order.setOrderAmount(new BigDecimal("50.00")); // 实际应从号源或排班表查询价格
        order.setOrderStatus(0); // 0 代表待支付
        order.setCreateTime(new Date());

        // 4. 插入订单
        orderMapper.insert(order);

        return order;
    }
}