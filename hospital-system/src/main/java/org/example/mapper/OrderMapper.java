package org.example.mapper;

import org.example.hospital.entity.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper {

    /**
     * 插入订单
     * SQL 定义在 OrderMapper.xml 中
     */
    int insert(Order order);

    /**
     * 根据订单ID查询订单
     */
    Order selectById(String orderId);

    /**
     * 根据号源ID查询有效订单
     */
    Order selectBySourceId(String sourceId);
}