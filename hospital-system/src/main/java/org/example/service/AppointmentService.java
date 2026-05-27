package org.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.hospital.entity.Appointment;

import java.util.List;

/**
 * 预约挂号 Service 接口
 */
public interface AppointmentService extends IService<Appointment> {

    /**
     * 根据用户ID查询挂号记录
     *
     * @param userId 用户ID
     * @return 挂号列表
     */
    List<Appointment> getByUserId(String userId);
}