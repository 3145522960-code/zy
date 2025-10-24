package com.ruoyi.system.domain;

import lombok.Data;

import java.util.List;
@Data
public class MetairlVo {
    private String name;
    private String descrption;
    private String start;
    private String mid;
    private String end;
    private List<String> metarilList;
}
