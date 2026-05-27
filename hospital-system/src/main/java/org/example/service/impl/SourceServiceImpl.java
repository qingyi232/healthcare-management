package org.example.service.impl;

import org.example.hospital.entity.Source;
import org.example.mapper.SourceMapper;
import org.example.service.SourceService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SourceServiceImpl implements SourceService {

    private final SourceMapper sourceMapper;

    public SourceServiceImpl(SourceMapper sourceMapper) {
        this.sourceMapper = sourceMapper;
    }

    @Override
    public List<Source> getBySchedulingId(String schedulingId) {
        return sourceMapper.selectBySchedulingId(schedulingId);
    }

    @Override
    public boolean lockSource(String sourceId) {
        return sourceMapper.lockSource(sourceId) > 0;
    }
}