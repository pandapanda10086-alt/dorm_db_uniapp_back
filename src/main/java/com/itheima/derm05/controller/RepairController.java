package com.itheima.derm05.controller;

import com.itheima.derm05.pojo.Repair;
import com.itheima.derm05.service.RepairService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/repair")
public class RepairController {
    @Resource
    private RepairService repairService;

    @RequestMapping(path = "/insert", method = RequestMethod.POST)
    public void insert(@RequestBody Repair repair) {
        repairService.insert(repair);
    }

    @RequestMapping(path = "/delete", method = RequestMethod.POST)
    public void delete(@RequestBody Map<String, Object> requestBody) {
        Integer id = (Integer) requestBody.get("id");
        repairService.delete(id);
    }

    @RequestMapping(path = "/update", method = RequestMethod.POST)
    public void update(@RequestBody Repair repair) {
        repairService.update(repair);
    }

    @RequestMapping(path = "/selectById", method = RequestMethod.POST)
    public Repair selectById(@RequestBody Map<String, Object> requestBody) {
        Integer id = (Integer) requestBody.get("id");
        return repairService.selectById(id);
    }

    @RequestMapping(path = "/selectAll", method = RequestMethod.POST)
    public List<Repair> selectAll() {
        return repairService.selectAll();
    }

    @PostMapping("/upload")
    public String uploadImage(@RequestParam("image") MultipartFile file, @RequestParam("id") Integer id) {
        if (file.isEmpty()) {
            return "File is empty";
        }

        // Define the upload directory
        String uploadDir = "D:/uploads/";
        File uploadPath = new File(uploadDir);
        if (!uploadPath.exists()) {
            uploadPath.mkdirs();
        }

        // Define the file path
        String filePath = uploadDir + file.getOriginalFilename();

        try {
            // Save the file locally
            file.transferTo(new File(filePath));

            // Update the repair record with the photo URL
            Repair repair = repairService.selectById(id);
            if (repair != null) {
                repair.setPhotoUrl(filePath);
                repairService.update(repair);
            }

            return "File uploaded successfully: " + filePath;
        } catch (IOException e) {
            e.printStackTrace();
            return "Error uploading file";
        }
    }

    @RequestMapping(path = "/selectByStudentNo", method = RequestMethod.POST)
    public List<Repair> selectByStudentNo(@RequestBody Map<String, Object> requestBody) {
        String studentNo = (String) requestBody.get("studentNo");
        return repairService.selectByStudentNo(studentNo);
    }
}