package com.itheima.derm05.mapper;

import com.itheima.derm05.pojo.Student;

import java.util.List;

public interface StudentMapper {

    void insert(Student student);

    void delete(String studentNo);

    void update(Student student);

    List<Student> selectAll();

    Student selectByStudentNo(String studentNo);

    Student selectByOpenId(String openId);
}
