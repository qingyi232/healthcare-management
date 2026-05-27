package org.example.controller;

import org.example.hospital.entity.Source;
import org.example.service.SourceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/source")
public class SourceController {

    private final SourceService sourceService;

    public SourceController(SourceService sourceService) {
        this.sourceService = sourceService;
    }

    // 供小程序调用的接口
    @GetMapping("/list")
    public List<Source> listByScheduling(@RequestParam String schedulingId) {
        return sourceService.getBySchedulingId(schedulingId);
    }
}