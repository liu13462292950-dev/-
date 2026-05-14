package com.example.studentmanager.mapper;

import com.example.studentmanager.pojo.Notification;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface NotificationMapper {
    
    @Select("SELECT * FROM notification ORDER BY publish_time DESC")
    List<Notification> getAllNotifications();
    
    @Select("SELECT * FROM notification WHERE id = #{id}")
    Notification getNotificationById(Integer id);
    
    @Insert("INSERT INTO notification(title, content, type, publisher, publish_time, is_important) " +
            "VALUES(#{title}, #{content}, #{type}, #{publisher}, #{publishTime}, #{isImportant})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertNotification(Notification notification);
    
    @Update("UPDATE notification SET title=#{title}, content=#{content}, type=#{type}, " +
            "is_important=#{isImportant} WHERE id=#{id}")
    int updateNotification(Notification notification);
    
    @Delete("DELETE FROM notification WHERE id=#{id}")
    int deleteNotification(Integer id);
}
