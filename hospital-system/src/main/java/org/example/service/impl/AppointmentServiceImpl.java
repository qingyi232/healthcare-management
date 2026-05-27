package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.hospital.entity.Appointment;
import org.example.mapper.AppointmentMapper;
import org.example.service.AppointmentService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 预约挂号 Service 实现类
 */
@Service
public class AppointmentServiceImpl
        extends ServiceImpl<AppointmentMapper, Appointment>
        implements AppointmentService {

    @Override
    public List<Appointment> getByUserId(String userId) {
        return lambdaQuery()
                .eq(Appointment::getUserId, userId)
                .orderByDesc(Appointment::getCreateTime)
                .list();
    }
}