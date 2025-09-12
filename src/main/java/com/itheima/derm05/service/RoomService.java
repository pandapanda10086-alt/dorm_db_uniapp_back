package com.itheima.derm05.service;


import com.itheima.derm05.pojo.Room;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RoomService {
    void insert(Room room);

    void delete(Integer id);

    void update(Room room);

    Room selectById(Integer id);

    List<Room> selectAll();

    List<Room> selectByBuildingId(Integer buildingId);
}
