package com.itheima.derm05.service;


import com.itheima.derm05.pojo.Repair;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RepairService {
    void insert(Repair repair);

    void delete(Integer id);

    void update(Repair repair);

    Repair selectById(Integer id);

    List<Repair> selectAll();

    List<Repair> selectByStudentNo(String studentNo);
}
