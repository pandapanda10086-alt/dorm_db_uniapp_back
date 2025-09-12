package com.itheima.derm05.service.impl;

import com.itheima.derm05.mapper.BedMapper;
import com.itheima.derm05.mapper.BuildingMapper;
import com.itheima.derm05.mapper.RoomMapper;
import com.itheima.derm05.mapper.StudentMapper;
import com.itheima.derm05.pojo.Bed;
import com.itheima.derm05.pojo.Building;
import com.itheima.derm05.pojo.Room;
import com.itheima.derm05.pojo.Student;
import com.itheima.derm05.service.StudentService;
import com.itheima.derm05.service.StudentService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class studentServiceImpl implements StudentService {

    @Resource
    private StudentMapper studentMapper;
    @Resource
    private BedMapper bedMapper;
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private BuildingMapper buildingMapper;

    @Override
    public void insert(Student student) {
        studentMapper.insert(student);
    }

    @Override
    public void delete(String studentNo) {
        studentMapper.delete(studentNo);
    }

    @Override
    public void update(Student student) {
        studentMapper.update(student);
    }

    @Override
    public List<Student> selectAll() {
        return studentMapper.selectAll();
    }

    @Override
    public Student selectByStudentNo(String studentNo) {
        return studentMapper.selectByStudentNo(studentNo);
    }

    @Override
    public Student selectByOpenId(String openId) {
        return studentMapper.selectByOpenId(openId);
    }

    @Override
    public Student getStudentInfoByOpenId(String openId) {
        Student student = studentMapper.selectByOpenId(openId);
        if (student == null) {
            return null;
        }

        Bed bed = bedMapper.selectByStudentNo(student.getStudentNo());
        if (bed != null) {
            Room room = roomMapper.selectById(bed.getRoomId());
            if (room != null) {
                Building building = buildingMapper.selectById(room.getBuildingId());
                if (building != null) {
                    student.setBed(bed);
                    student.setRoom(room);
                    student.setBuilding(building);
                }
            }
        }

        return student;
    }
}