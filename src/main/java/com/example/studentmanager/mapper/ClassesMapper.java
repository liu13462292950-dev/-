package com.example.studentmanager.mapper;

import com.example.studentmanager.pojo.Classes;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ClassesMapper {

    @Select("select cid, cname as className, teacher from classes")
    List<Classes> findAll();

    @Select("select cid, cname as className, teacher from classes where cid = #{cid}")
    Classes findById(Integer cid);

    @Insert("insert into classes(cname, teacher) values(#{className}, #{teacher})")
    @Options(useGeneratedKeys = true, keyProperty = "cid")
    int addClasses(Classes classes);

    @Update("update classes set cname=#{className}, teacher=#{teacher} where cid=#{cid}")
    int updateClasses(Classes classes);

    @Delete("delete from classes where cid = #{cid}")
    int deleteClasses(Integer cid);

    @Select("SELECT c.cid, c.cname as className, c.teacher, COUNT(s.sid) as studentCount " +
            "FROM classes c LEFT JOIN student s ON c.cname = s.class_name GROUP BY c.cid, c.cname, c.teacher")
    List<Classes> findAllWithCount();
}
