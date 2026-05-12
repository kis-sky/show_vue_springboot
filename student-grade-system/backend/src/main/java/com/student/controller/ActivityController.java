package com.student.controller;

import com.student.entity.Activity;
import com.student.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/activities")
public class ActivityController {
    @Autowired
    private ActivityService activityService;
    
    @GetMapping("/recent")
    public ResponseEntity<List<Activity>> getRecentActivities() {
        List<Activity> activities = activityService.getRecentActivities(10);
        return ResponseEntity.ok(activities);
    }
    
    @GetMapping
    public ResponseEntity<List<Activity>> getAllActivities() {
        List<Activity> activities = activityService.getAllActivities();
        return ResponseEntity.ok(activities);
    }
}