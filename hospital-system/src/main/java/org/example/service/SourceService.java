package org.example.service;

import org.example.hospital.entity.Source;
import java.util.List;

public interface SourceService {
    List<Source> getBySchedulingId(String schedulingId);
    boolean lockSource(String sourceId);
}