package com.itheima.derm05.service.impl;

import com.itheima.derm05.pojo.Bed;
import com.itheima.derm05.mapper.BedMapper;
import com.itheima.derm05.service.BedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class BedServiceImpl implements BedService {
    @Resource
    private BedMapper bedMapper;

    @Override
    public void insert(Bed bed) {
        bedMapper.insert(bed);
    }

    @Override
    public void delete(Integer id) {
        bedMapper.delete(id);
    }

    @Override
    public void update(Bed bed) {
        bedMapper.update(bed);
    }

    @Override
    public Bed selectById(Integer id) {
        return bedMapper.selectById(id);
    }

    @Override
    public List<Bed> selectAll() {
        return bedMapper.selectAll();
    }

    @Override
    public Bed selectByStudentNo(String studentNo) {
        return bedMapper.selectByStudentNo(studentNo);
    }
    @Override
    public List<Bed> selectByRoomId(Integer roomId) {
        return bedMapper.selectByRoomId(roomId);
    }

}


