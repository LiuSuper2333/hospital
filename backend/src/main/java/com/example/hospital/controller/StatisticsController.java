package com.example.hospital.controller;

import com.example.hospital.dto.Response;
import com.example.hospital.dto.StatisticsDTO;
import com.example.hospital.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @GetMapping
    public Response getStatistics() {
        StatisticsDTO stats = statisticsService.getStatistics();
        return Response.success(stats);
    }
}