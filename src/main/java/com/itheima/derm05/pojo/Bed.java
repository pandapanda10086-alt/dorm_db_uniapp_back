package com.itheima.derm05.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bed {
    private Integer id;
    private Integer roomId;
    private Integer bedNo;
    private  String status;
    private  String studentNo;
    private  String studentName;
}
