package com.itheima.derm05.controller;

import com.itheima.derm05.pojo.Bed;
import com.itheima.derm05.service.BedService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/bed")
public class BedController {

    @Resource
    private BedService bedService;
    @RequestMapping(path = "/insert",method = RequestMethod.POST)
    public String insert(@RequestBody Bed bed){
        bedService.insert(bed);
        return "success";
    }

    @RequestMapping(path = "/delete",method = RequestMethod.POST)
    public String delete(@RequestBody Map<String, Object> requestBody){
        Integer id = (Integer) requestBody.get("id");
        bedService.delete(id);
        return "success";
    }

    @RequestMapping(path = "/update",method = RequestMethod.POST)
    public String update(@RequestBody Bed bed){
        bedService.update(bed);
        return "success";
    }

    @RequestMapping(path = "/selectById",method = RequestMethod.POST)
    public Bed selectById(@RequestBody Map<String, Object> requestBody){
        Integer id = (Integer) requestBody.get("id");
        return bedService.selectById(id);
    }
    @RequestMapping(path = "/selectAll",method = RequestMethod.POST)
    public List<Bed> selectAll(){
        return bedService.selectAll();
    }
    @RequestMapping(path = "/selectByStudentNo",method = RequestMethod.POST)
    public Bed selectByStudentNo(@RequestBody Map<String, Object> requestBody){
        String studentNo = (String) requestBody.get("studentNo");
        return bedService.selectByStudentNo(studentNo);
    }

    @RequestMapping(path = "/selectByRoomId",method = RequestMethod.POST)
    public List<Bed> selectByRoomId(@RequestBody Map<String, Object> requestBody){
        Integer roomId = (Integer) requestBody.get("roomId");
        return bedService.selectByRoomId(roomId);
    }
}
