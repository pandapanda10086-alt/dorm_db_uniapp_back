package com.itheima.derm05.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class WxTemplate {
    private Integer id;
    private String templateId;
    private String scene;
    private String title;
}
