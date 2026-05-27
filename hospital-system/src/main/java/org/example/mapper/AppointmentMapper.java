package org.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.hospital.entity.Appointment;

/**
 * 预约挂号 Mapper
 */
@Mapper
public interface AppointmentMapper extends BaseMapper<Appointment> {
}