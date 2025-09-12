package com.itheima.derm05.service.impl;

import com.itheima.derm05.mapper.RoomMapper;
import com.itheima.derm05.pojo.Room;
import com.itheima.derm05.service.RoomService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {
    @Resource
    private RoomMapper roomMapper;

    @Override
    public void delete(Integer id) {
        roomMapper.delete(id);
    }

    @Override
    public void update(Room room) {
        roomMapper.update(room);
    }

    @Override
    public void insert(Room room) {
        roomMapper.insert(room);
    }

    @Override
    public Room selectById(Integer id) {
        return roomMapper.selectById(id);
    }

    @Override
    public List<Room> selectAll() {
        return roomMapper.selectAll();
    }

    @Override
    public List<Room> selectByBuildingId(Integer buildingId) {
        return roomMapper.selectByBuildingId(buildingId);
    }

}
