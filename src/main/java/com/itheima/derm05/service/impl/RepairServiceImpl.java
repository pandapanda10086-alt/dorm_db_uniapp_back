package com.itheima.derm05.service.impl;

import com.itheima.derm05.mapper.RepairMapper;
import com.itheima.derm05.pojo.Repair;
import com.itheima.derm05.service.RepairService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class RepairServiceImpl implements RepairService {
    @Resource
    private RepairMapper repairMapper;

    @Override
    public void insert(Repair repair) {
        repairMapper.insert(repair);
    }

    @Override
    public void delete(Integer id) {
        repairMapper.delete(id);
    }

    @Override
    public void update(Repair repair) {
        repairMapper.update(repair);
    }

    @Override
    public Repair selectById(Integer id) {
        return repairMapper.selectById(id);
    }

    @Override
    public List<Repair> selectAll() {
        return repairMapper.selectAll();
    }

    @Override
    public List<Repair> selectByStudentNo(String studentNo) {
        return repairMapper.selectByStudentNo(studentNo);
    }
}
