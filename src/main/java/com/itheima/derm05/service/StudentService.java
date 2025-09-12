package com.itheima.derm05.service;

import com.itheima.derm05.pojo.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {

    void insert(Student student);

    void delete(String studentNo);

    Student selectByStudentNo(String studentNo);

    List<Student> selectAll();

    void update(Student student);

    Student selectByOpenId(String openId);

    Student getStudentInfoByOpenId(String openId);
}
