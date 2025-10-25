package com.itheima.derm05.controller;


import com.itheima.derm05.pojo.Student;
import com.itheima.derm05.pojo.User;
import com.itheima.derm05.service.StudentService;
import com.itheima.derm05.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Resource
    private UserService userService;

    @RequestMapping(path = "/login", method = RequestMethod.POST)
    public String login(@RequestBody User user) {
        User user1 = userService.login(user);
        if (user1 != null) {
            return "登录成功";
        }
        return "登录失败";
    }

    @RequestMapping(path = "/register", method = RequestMethod.POST)
    public String register(@RequestBody User user) {
        userService.insert(user);
        return "注册成功";
    }

    @Resource
    private StudentService studentService;

    @RequestMapping(path = "/loginWx", method = RequestMethod.POST)
    public Object loginWx(@RequestBody User user) {
        if (user == null || user.getOpenId() == null) {
            return "Invalid user or openId";
        }

        User loginUser = userService.loginWx(user);
        if (loginUser == null) {
            return "User not found";
        }

        Student student = studentService.selectByOpenId(user.getOpenId());
        if (student == null) {
            return "Student not found";
        }

        return student;
    }


}
