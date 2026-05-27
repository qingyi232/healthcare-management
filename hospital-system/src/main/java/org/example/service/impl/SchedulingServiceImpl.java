package org.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.algorithm.NSGA2AutoSchedule;
import org.example.hospital.entity.Scheduling;
import org.example.mapper.SchedulingMapper;
import org.example.service.SchedulingService;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import java.util.List;

@Service
public class SchedulingServiceImpl implements SchedulingService {

    @Resource
    private SchedulingMapper schedulingMapper;

    @Resource
    private NSGA2AutoSchedule nsga2AutoSchedule;

    @Override
    public List<Scheduling> getAllSchedules() {
        return schedulingMapper.selectList(new QueryWrapper<>());
    }

    @Override
    public Scheduling getById(String id) {
        return schedulingMapper.selectById(id);
    }

    @Override
    public boolean add(Scheduling scheduling) {
        return schedulingMapper.insert(scheduling) > 0;
    }

    @Override
    public boolean update(Scheduling scheduling) {
        return schedulingMapper.updateById(scheduling) > 0;
    }

    @Override
    public boolean delete(String id) {
        return schedulingMapper.deleteById(id) > 0;
    }

    @Override
    public void autoSchedule(String date) {
        nsga2AutoSchedule.autoSchedule(date);
    }
}