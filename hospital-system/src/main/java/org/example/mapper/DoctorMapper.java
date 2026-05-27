package org.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.hospital.entity.Doctor;

@Mapper
public interface DoctorMapper extends BaseMapper<Doctor> {

}