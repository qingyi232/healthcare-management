package org.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.example.hospital.entity.Doctor;
import org.example.mapper.DoctorMapper;
import org.example.service.DoctorService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Resource
    private DoctorMapper doctorMapper;

    // 🔥 修复：用 MP 自带方法，不用你自己的 selectAll
    @Override
    public List<Doctor> listAll() {
        return doctorMapper.selectList(new LambdaQueryWrapper<>());
    }

    @Override
    public Doctor getById(String doctorId) {
        return doctorMapper.selectById(doctorId);
    }

    @Override
    public boolean save(Doctor doctor) {
        return doctorMapper.insert(doctor) > 0;
    }

    @Override
    public boolean updateById(Doctor doctor) {
        return doctorMapper.updateById(doctor) > 0;
    }

    @Override
    public boolean removeById(String doctorId) {
        return doctorMapper.deleteById(doctorId) > 0;
    }
}