package com.itheima.derm05.controller;

import com.itheima.derm05.pojo.User;
import com.itheima.derm05.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/user", method = RequestMethod.POST)
public class UserController {
    @Resource
    private UserService userService;

    @RequestMapping(path = "/insert", method = RequestMethod.POST)
    public void insert(@RequestBody User user) {
        userService.insert(user);
    }

    @RequestMapping(path = "/delete", method = RequestMethod.POST)
    public void delete(@RequestBody Map<String, Object> requestBody) {
        Integer id = (Integer) requestBody.get("id");
        userService.delete(id);
    }

    @RequestMapping(path = "/update", method = RequestMethod.POST)
    public void update(@RequestBody User user) {
        userService.update(user);
    }

    @RequestMapping(path = "/selectById", method = RequestMethod.POST)
    public User selectById(@RequestBody Map<String, Object> requestBody) {
        Integer id = (Integer) requestBody.get("id");
        return userService.selectById(id);
    }

    @RequestMapping(path = "/selectAll", method = RequestMethod.POST)
    public List<User> selectAll() {
        return userService.selectAll();
    }

    @RequestMapping(path = "/selectByOpenId",method = RequestMethod.POST)
    public User selectByOpenId(@RequestBody Map<String, Object> requestBody){
        String openId = (String) requestBody.get("openId");
        return userService.selectByOpenId(openId);
    }



}