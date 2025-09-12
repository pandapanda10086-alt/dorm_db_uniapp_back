package com.itheima.derm05.mapper;

import com.itheima.derm05.pojo.Repair;

import java.util.List;

public interface RepairMapper {
    void insert(Repair repair);

    void delete(Integer id);

    void update(Repair repair);

    Repair selectById(Integer id);

    List<Repair> selectAll();

    List<Repair> selectByStudentNo(String studentNo);
}
