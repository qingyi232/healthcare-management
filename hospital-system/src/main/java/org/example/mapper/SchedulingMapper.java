package org.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.hospital.entity.Scheduling;

@Mapper
public interface SchedulingMapper extends BaseMapper<Scheduling> {
}