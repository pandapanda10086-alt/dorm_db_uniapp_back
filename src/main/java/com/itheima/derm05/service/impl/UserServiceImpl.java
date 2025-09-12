package com.itheima.derm05.service.impl;

import com.itheima.derm05.mapper.UserMapper;
import com.itheima.derm05.pojo.User;
import com.itheima.derm05.service.UserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;

    @Override
    public void insert(User user) {
        userMapper.insert(user);
    }

    @Override
    public void delete(Integer id) {
        userMapper.delete(id);
    }

    @Override
    public void update(User user) {
        userMapper.update(user);
    }
    @Override
    public User selectById(Integer id) {
        return userMapper.selectById(id);
    }
    @Override
    public List<User> selectAll() {
        return userMapper.selectAll();
    }

    @Override
    public User login(User user) {
        return userMapper.login(user);
    }

    @Override
    public User register(User user) {
        return userMapper.register(user);
    }

    @Override
    public User loginWx(User user) {
        return userMapper.loginWx(user);
    }

    @Override
    public User selectByOpenId(String openId) {
        return userMapper.selectByOpenId(openId);
    }

}
