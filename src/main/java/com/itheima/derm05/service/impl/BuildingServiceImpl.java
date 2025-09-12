package com.itheima.derm05.service.impl;

import com.itheima.derm05.mapper.BuildingMapper;
import com.itheima.derm05.pojo.Building;
import com.itheima.derm05.service.BuildingService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class BuildingServiceImpl implements BuildingService {

    @Resource
    private BuildingMapper buildingMapper;
    @Override

    public Building selectById(Integer id) {
        return buildingMapper.selectById(id);
    }
    @Override
    public void insert(Building building) {
        buildingMapper.insert(building);
    }
    @Override
    public void delete(Integer id) {
        buildingMapper.delete(id);
    }
    @Override
    public void update(Building building) {
        buildingMapper.update(building);
    }
    @Override
    public List<Building> selectAll() {
        return buildingMapper.selectAll();
    }

}
