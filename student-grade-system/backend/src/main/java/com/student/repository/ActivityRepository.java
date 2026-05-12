package com.student.repository;

import com.student.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
    @Query("SELECT a FROM Activity a ORDER BY a.createdAt DESC")
    List<Activity> findAllOrderByCreatedAtDesc();
    
    @Query("SELECT a FROM Activity a ORDER BY a.createdAt DESC LIMIT 10")
    List<Activity> findTop10ByOrderByCreatedAtDesc();
}