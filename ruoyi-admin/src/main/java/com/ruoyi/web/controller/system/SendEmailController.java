package com.ruoyi.web.controller.system;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.MetairlVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/system/email")
public class SendEmailController {
    private String emailPublic;
    @Resource
    private JavaMailSender javaMailSender;
    @Autowired
    private RedisTemplate<String, String> redisTemplate; // Redis 操作工具类
    //判断输入的验证码是否正确
    @GetMapping("/isFlag")
    public AjaxResult sendEmail(@RequestParam("text") String text)
    {

        //从redis中取
        String redisCode = redisTemplate.
                opsForValue().get("email:code:" + emailPublic);

        if (text.equals(redisCode)){
            return AjaxResult.success("true");
        }else{
            return AjaxResult.error("false");
        }

    }


    @PostMapping("/send")
    public AjaxResult sendEmail(@RequestBody Map<String, String> params)
    {
        System.out.println("发送邮件");
        String email = params.get("email");
        emailPublic = email;
        // 生成 4 位随机数验证码
        String verificationCode =
                String.valueOf((int) ((Math.random() * 9 + 1) * 1000));
        SimpleMailMessage message = new SimpleMailMessage();
        // 存入 Redis，有效期 5 分钟
        redisTemplate.opsForValue().
                set("email:code:" + email, verificationCode,
                        5, TimeUnit.MINUTES);
        //  配置发送者邮箱，需要和配置文件中的 spring.mail.username 保持一致
        message.setFrom("956487724@qq.com");
        //  配置接受者邮箱
//        message.setTo("3350154493@qq.com");
        message.setTo(email);
        //  配置邮件主题
        message.setSubject("主题：验证码");
        //  配置邮件内容
        message.setText(verificationCode);
        //  发送邮件
        javaMailSender.send(message);


        // 从 Redis 中取出验证码
//        String redisCode = redisTemplate.
//                opsForValue().get("email:code:" + email);


        return AjaxResult.success();
    }

}
