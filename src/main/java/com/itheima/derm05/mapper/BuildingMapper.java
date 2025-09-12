package com.itheima.derm05.mapper;

import com.itheima.derm05.pojo.Building;

import java.util.List;

public interface BuildingMapper {
    void insert(Building building);

    void delete(Integer id);

    void update(Building building);

    Building selectById(Integer id);

    List<Building> selectAll();


}
