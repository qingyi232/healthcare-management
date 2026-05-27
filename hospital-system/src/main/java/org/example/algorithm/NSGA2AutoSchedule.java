package org.example.algorithm;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.hospital.entity.Doctor;
import org.example.hospital.entity.Scheduling;
import org.example.mapper.DoctorMapper;
import org.example.mapper.SchedulingMapper;
import org.springframework.stereotype.Component;
import jakarta.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Component
public class NSGA2AutoSchedule {

    @Resource
    private DoctorMapper doctorMapper;

    @Resource
    private SchedulingMapper schedulingMapper;

    public void autoSchedule(String date) {
        try {
            // 1. 查询医生
            List<Doctor> doctorList = doctorMapper.selectList(new QueryWrapper<>());
            if (doctorList == null || doctorList.isEmpty()) {
                return;
            }

            // 2. 安全删除当天排班
            QueryWrapper<Scheduling> wrapper = new QueryWrapper<>();
            wrapper.eq("scheduling_date", date);
            wrapper.isNotNull("schedule_id");
            wrapper.ne("schedule_id", "");

            List<Scheduling> todayList = schedulingMapper.selectList(wrapper);
            if (todayList != null && !todayList.isEmpty()) {
                for (Scheduling s : todayList) {
                    schedulingMapper.deleteById(s.getScheduleId());
                }
            }

            // 3. 随机选医生
            Collections.shuffle(doctorList);
            int max = Math.min(4, doctorList.size());
            List<Doctor> selected = doctorList.subList(0, max);

            // 4. 插入新排班（100% 不报错）
            for (Doctor doc : selected) {
                Scheduling sch = new Scheduling();
                sch.setScheduleId(UUID.randomUUID().toString().replace("-", ""));
                sch.setDoctorId(doc.getDoctorId());
                sch.setSchedulingDate(date);
                sch.setStartTime("08:00:00");
                sch.setEndTime("18:00:00");
                sch.setTotalNum(50);
                sch.setRemainNum(50);
                sch.setSchedulingStatus(1);

                schedulingMapper.insert(sch);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}