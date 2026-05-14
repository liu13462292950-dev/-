package com.example.studentmanager.pojo;

import java.time.LocalDateTime;

public class Notification {
    private Integer id;
    private String title;
    private String content;
    private String type; // 通知类型：教学通知、系统通知、活动通知等
    private String publisher; // 发布人
    private LocalDateTime publishTime; // 发布时间
    private Integer isImportant; // 是否重要：0-普通，1-重要

    public Notification() {
    }

    public Notification(Integer id, String title, String content, String type, String publisher, LocalDateTime publishTime, Integer isImportant) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.type = type;
        this.publisher = publisher;
        this.publishTime = publishTime;
        this.isImportant = isImportant;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public LocalDateTime getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(LocalDateTime publishTime) {
        this.publishTime = publishTime;
    }

    public Integer getIsImportant() {
        return isImportant;
    }

    public void setIsImportant(Integer isImportant) {
        this.isImportant = isImportant;
    }
}
