package com.itheima.derm05.mapper;

import com.itheima.derm05.pojo.Bed;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


public interface BedMapper {

    void insert(Bed bed);

    void delete(Integer id);

    void update(Bed bed);

    Bed selectById(Integer id);

    List<Bed> selectAll();

    Bed selectByStudentNo(String studentNo);

    List<Bed> selectByRoomId(Integer roomId);
}
