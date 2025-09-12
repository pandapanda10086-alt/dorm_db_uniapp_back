package com.itheima.derm05.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    private String studentNo;
    private String name;
    private String gender;
    private String college;
    private String className;
    private String phone;
    private String email;
    private String openId;
    private Bed bed;
    private Room room;
    private Building building;
}
