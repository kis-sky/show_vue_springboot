package com.student.service;

import com.student.entity.Activity;
import com.student.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityService {
    @Autowired
    private ActivityRepository activityRepository;
    
    public List<Activity> getRecentActivities(int limit) {
        return activityRepository.findTop10ByOrderByCreatedAtDesc();
    }
    
    public void addActivity(String type, String description) {
        Activity activity = new Activity();
        activity.setType(type);
        activity.setDescription(description);
        activity.setUsername("admin"); // 暂时硬编码为admin
        activityRepository.save(activity);
    }
    
    public List<Activity> getAllActivities() {
        return activityRepository.findAllOrderByCreatedAtDesc();
    }
}