package com.ruoyi.web.controller.ai;


import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
@RestController
@RequestMapping("/ai")
public class Test {

    @Resource
    private SparkManager sparkManager;



    private final String userInput =
            "写一篇关于理想的作文";
    @GetMapping("/generate")
    public ResponseEntity<String> test(@RequestParam("param") String param){

        String result = sparkManager.sendMesToAIUseXingHuo(param);
        return ResponseEntity.ok(result);
    }


    @GetMapping("/generateTizhi")
    public ResponseEntity<String> generateTizhi(@RequestParam("param") String param){

        String result = sparkManager.sendMesToAIUseXingHuoQuestion(param);
        return ResponseEntity.ok(result);
    }
}
