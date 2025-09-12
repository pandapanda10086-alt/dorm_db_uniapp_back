package com.itheima.derm05.service;

import com.itheima.derm05.pojo.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    void insert(User user);
    void delete(Integer id);
    void update(User user);
    User selectById(Integer id);
    List<User> selectAll();

    User login(User user);

    User register(User user);

    User loginWx(User user);

    User selectByOpenId(String openId);
}
