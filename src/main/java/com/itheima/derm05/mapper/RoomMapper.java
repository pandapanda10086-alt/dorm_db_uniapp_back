package com.itheima.derm05.mapper;

import com.itheima.derm05.pojo.Room;

import java.util.List;


public interface RoomMapper {
    void insert(Room room);

    void delete(Integer id);

    void update(Room room);

    Room selectById(Integer id);

    List<Room> selectAll();

    List<Room> selectByBuildingId(Integer buildingId);
}
