package com.example.studentmanager.controller;

import com.example.studentmanager.mapper.NotificationMapper;
import com.example.studentmanager.pojo.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notification")
@CrossOrigin
public class NotificationController {
    
    @Autowired
    private NotificationMapper notificationMapper;
    
    @GetMapping("/list")
    public Map<String, Object> getNotifications() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Notification> notifications = notificationMapper.getAllNotifications();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", notifications);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取通知失败：" + e.getMessage());
        }
        return result;
    }
    
    @PostMapping("/add")
    public Map<String, Object> addNotification(@RequestBody Notification notification) {
        Map<String, Object> result = new HashMap<>();
        try {
            notification.setPublishTime(LocalDateTime.now());
            if (notification.getIsImportant() == null) {
                notification.setIsImportant(0);
            }
            notificationMapper.insertNotification(notification);
            result.put("code", 200);
            result.put("message", "发布成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "发布失败：" + e.getMessage());
        }
        return result;
    }
    
    @PutMapping("/update")
    public Map<String, Object> updateNotification(@RequestBody Notification notification) {
        Map<String, Object> result = new HashMap<>();
        try {
            notificationMapper.updateNotification(notification);
            result.put("code", 200);
            result.put("message", "更新成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
        }
        return result;
    }
    
    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteNotification(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        try {
            notificationMapper.deleteNotification(id);
            result.put("code", 200);
            result.put("message", "删除成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
        }
        return result;
    }
}
