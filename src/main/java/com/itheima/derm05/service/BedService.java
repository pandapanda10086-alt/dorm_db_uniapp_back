package com.itheima.derm05.service;

import com.itheima.derm05.pojo.Bed;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BedService {
    void insert(Bed bed);

    void delete(Integer id);

    void update(Bed bed);

    Bed selectById(Integer id);

    List<Bed> selectAll();


    Bed selectByStudentNo(String studentNo);

    List<Bed> selectByRoomId(Integer roomId);
}
