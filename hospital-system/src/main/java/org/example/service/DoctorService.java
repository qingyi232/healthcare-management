package org.example.service;

import org.example.hospital.entity.Doctor;
import java.util.List;

public interface DoctorService {
    List<Doctor> listAll();
    Doctor getById(String doctorId);
    boolean save(Doctor doctor);
    boolean updateById(Doctor doctor);
    boolean removeById(String doctorId);
}