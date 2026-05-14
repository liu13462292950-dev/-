package com.example.studentmanager.mapper;

import com.example.studentmanager.pojo.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentMapper {

    @Select("SELECT s.sid, s.sname, s.age, s.sex, s.phone, s.class_name, c.teacher " +
            "FROM student s LEFT JOIN classes c ON s.class_name = c.cname")
    List<Student> listAllWithClass();

    @Select("SELECT s.sid, s.sname, s.age, s.sex, s.phone, s.class_name, c.teacher " +
            "FROM student s LEFT JOIN classes c ON s.class_name = c.cname WHERE s.sname LIKE #{sname}")
    List<Student> searchByName(String sname);

    @Select("SELECT s.sid, s.sname, s.age, s.sex, s.phone, s.class_name, c.teacher " +
            "FROM student s LEFT JOIN classes c ON s.class_name = c.cname WHERE s.sid = #{id}")
    Student getById(Integer id);

    @Insert("INSERT INTO student(sname,age,sex,phone,class_name) VALUES(#{sname},#{age},#{sex},#{phone},#{className})")
    void addStudent(Student student);

    @Update("UPDATE student SET sname=#{sname},age=#{age},sex=#{sex},phone=#{phone},class_name=#{className} WHERE sid=#{sid}")
    void updateStudent(Student student);

    @Delete("DELETE FROM student WHERE sid=#{id}")
    void deleteStudent(Integer id);

    @Select("SELECT COUNT(*) FROM student")
    int countAll();

    @Select("SELECT COUNT(*) FROM student WHERE sex='男'")
    int countMale();

    @Select("SELECT COUNT(*) FROM student WHERE sex='女'")
    int countFemale();

    @Select("SELECT AVG(age) FROM student")
    Double avgAge();
}
