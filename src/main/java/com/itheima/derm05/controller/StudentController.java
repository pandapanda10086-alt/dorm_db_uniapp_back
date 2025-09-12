package com.itheima.derm05.controller;

import com.itheima.derm05.pojo.Student;
import com.itheima.derm05.service.StudentService;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.annotation.Resources;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Resource
    private StudentService studentService;

    @RequestMapping(path = "/insert", method = RequestMethod.POST)
    public String insert(@RequestBody Student student) {
        studentService.insert(student);
        System.out.println(student);
        return "success";
    }

    @RequestMapping(path = "/delete", method = RequestMethod.POST)
    public String delete(@RequestBody Map<String, Object> requestBody) {
        String studentNo = (String) requestBody.get("studentNo");
        studentService.delete(studentNo);
        return "success";
    }

    @RequestMapping(path = "/update", method = RequestMethod.POST)
    public String update(@RequestBody Student student) {
        studentService.update(student);
        return "success";
    }

    @RequestMapping(path = "/selectAll", method = RequestMethod.POST)
    public List<Student> selectAll() {
        return studentService.selectAll();
    }

    @RequestMapping(path = "/selectByStudentNo", method = RequestMethod.POST)
    public Student selectByStudentNo(@RequestBody Map<String, Object> requestBody) {
        String studentNo = (String) requestBody.get("studentNo");
        return studentService.selectByStudentNo(studentNo);
    }

    @RequestMapping(path = "/selectByOpenId", method = RequestMethod.POST)
    public Student selectByOpenId(@RequestBody Map<String, Object> requestBody) {
        String openId = (String) requestBody.get("openId");
        return studentService.selectByOpenId(openId);
    }
}