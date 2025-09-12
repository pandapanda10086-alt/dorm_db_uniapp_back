package com.itheima.derm05.service;

import com.itheima.derm05.pojo.Building;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BuildingService {
    void insert(Building building);

    void delete(Integer id);

    void update(Building building);

    Building selectById(Integer id);

    List<Building> selectAll();


}
