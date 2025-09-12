package com.itheima.derm05.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Room {

    private Integer id;
    private Integer buildingId;
    private String name;
    private Integer capacity;
    private Integer occupied;
    private String qrCode;
}
