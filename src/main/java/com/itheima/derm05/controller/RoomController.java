package com.itheima.derm05.controller;

import com.itheima.derm05.pojo.Room;
import com.itheima.derm05.service.RoomService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/room",method = RequestMethod.POST)
public class RoomController {
    @Resource
    private RoomService roomService;

    @RequestMapping(path = "/insert",method = RequestMethod.POST)
    public void insert(@RequestBody Room room){
        roomService.insert(room);
    }

    @RequestMapping(path = "/delete",method = RequestMethod.POST)
    public void delete(@RequestBody Map<String, Object> requestBody){
        Integer id = (Integer) requestBody.get("id");
        roomService.delete(id);
    }

    @RequestMapping(path = "/update",method = RequestMethod.POST)
    public void update(@RequestBody Room room){
        roomService.update(room);
    }
    @RequestMapping(path = "/selectById",method = RequestMethod.POST)
    public Room selectById(@RequestBody Map<String, Object> requestBody){
        Integer id = (Integer)requestBody.get("id");
        return roomService.selectById(id);
    }
    @RequestMapping(path = "/selectAll",method = RequestMethod.POST)
    public List<Room> selectAll(){
        return roomService.selectAll();
    }
    @RequestMapping(path = "/selectByBuildingId",method = RequestMethod.POST)
    public List<Room> selectByBuildingId(@RequestBody Map<String, Object> requestBody){
        Integer buildingId = (Integer)requestBody.get("buildingId");
        return roomService.selectByBuildingId(buildingId);
    }
}
