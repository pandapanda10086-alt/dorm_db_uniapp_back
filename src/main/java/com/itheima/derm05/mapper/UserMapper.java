package com.itheima.derm05.mapper;

import com.itheima.derm05.pojo.Student;
import com.itheima.derm05.pojo.User;

import java.util.List;

public interface UserMapper {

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
