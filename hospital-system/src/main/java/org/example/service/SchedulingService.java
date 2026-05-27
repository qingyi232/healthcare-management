package org.example.service;

import org.example.hospital.entity.Scheduling;
import java.util.List;

public interface SchedulingService {
    List<Scheduling> getAllSchedules();
    Scheduling getById(String id);
    boolean add(Scheduling scheduling);
    boolean update(Scheduling scheduling);
    boolean delete(String id);
    void autoSchedule(String date);
}