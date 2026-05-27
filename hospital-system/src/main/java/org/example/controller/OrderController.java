package org.example.controller;

import org.example.hospital.entity.Order;
import org.example.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * 预约挂号接口
     * @param userId 用户ID (实际生产中应从Token/Session中获取，而非前端传入)
     * @param sourceId 号源ID
     * @return 订单信息或错误信息
     */
    @PostMapping("/create")
    public Object createOrder(
            @RequestParam String userId,
            @RequestParam String sourceId) {

        Order order = orderService.createOrder(userId, sourceId);

        if (order != null) {
            // 返回成功结果，前端拿到orderId后去拉起微信支付
            return order;
        } else {
            // 返回失败结果，前端提示“号源已被抢光”
            return "error: source not available";
        }
    }
}