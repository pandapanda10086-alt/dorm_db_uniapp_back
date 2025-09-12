package com.itheima.derm05.controller;

import com.itheima.derm05.pojo.Building;
import com.itheima.derm05.service.BuildingService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/building")
public class BuildingCtroller {

    @Resource
    private BuildingService buildingService;

    @RequestMapping(path = "/insert", method = RequestMethod.POST)
    public void insert(@RequestBody Building building) {
        buildingService.insert(building);
    }

    @RequestMapping(path = "/delete", method = RequestMethod.POST)
    public void delete(@RequestBody Map<String, Object> requestBody) {
        Integer id = (Integer) requestBody.get("id");
        buildingService.delete(id);
    }

    @RequestMapping(path = "/update", method = RequestMethod.POST)
    public void update(@RequestBody Building building) {
        buildingService.update(building);
    }

    @RequestMapping(path = "/selectById", method = RequestMethod.POST)
    public Building selectById(@RequestBody Map<String, Object> requestBody) {
        Integer id = (Integer) requestBody.get("id");
        return buildingService.selectById(id);
    }

    @RequestMapping(path = "/selectAll", method = RequestMethod.POST)
    public List<Building> selectAll() {
        return buildingService.selectAll();
    }



}
