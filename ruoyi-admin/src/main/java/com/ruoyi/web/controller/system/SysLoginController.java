package com.ruoyi.web.controller.system;

import java.util.List;
import java.util.Map;
import java.util.Set;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.web.core.config.WxOpenConfig;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.bean.oauth2.WxOAuth2AccessToken;
import me.chanjar.weixin.mp.api.WxMpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginBody;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.framework.web.service.SysLoginService;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.system.service.ISysMenuService;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 登录验证
 *
 * @author ruoyi
 */
@RestController
@Slf4j
public class SysLoginController
{
    @Autowired
    private SysLoginService loginService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private WxOpenConfig wxOpenConfig;

    /**
     *小程序登录 使用手机号+密码
     */

    @PostMapping("/loginUniapp")
    public AjaxResult loginUniapp(String phonenumber, String password) {
        String token = loginService.loginUniapp(phonenumber,password);

        AjaxResult ajax = AjaxResult.success();
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    /**
     * 登录方法
     *
     * @param loginBody 登录信息
     * @return 结果
     */
    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody)
    {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = loginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(),
                loginBody.getUuid());
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

//    @PostMapping("loginByOpenId")
//    public AjaxResult loginByOpenId(HttpServletRequest request, HttpServletResponse response,
//                      @RequestBody Map<String, String> requestData) throws Exception {
//        String code = requestData.get("code");
//        WxOAuth2AccessToken accessToken;
//        try {
//            WxMpService wxService = wxOpenConfig.getWxMpService();
//            String appId = wxOpenConfig.getAppId(); // 从配置中获取appId
//            String secret = wxOpenConfig.getAppSecret(); // 从配置中获取appSecret
//            log.info("wx登录");
//            String url = "https://api.weixin.qq.com/sns/jscode2session";
//            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url)
//                    .queryParam("appid", appId)
//                    .queryParam("secret", secret)
//                    .queryParam("js_code", code)
//                    .queryParam("grant_type", "authorization_code");
//
//            RestTemplate restTemplate = new RestTemplate();
//            String wx_response = restTemplate.getForObject(builder.toUriString(), String.class);
//            log.info("wx_response: " + wx_response);
//            //根据openId识别用户 解析openID
//            JSONObject jsonObject = JSONUtil.parseObj(wx_response);
//            String openid = jsonObject.getStr("openid");
//            System.out.println("openId="+openid);
//            String token = loginService.loginByOpenId(openid);
//
//            //todo 根据openId去查询用户
//
//            AjaxResult ajax = AjaxResult.success();
//            ajax.put(Constants.TOKEN, token);
//            return ajax;
////            System.out.println("openid:  " + openid);
////            R<SysUser> userByOpenId = sysLoginService.getUserByOpenId(openid);
////            SysUser data = userByOpenId.getData();
////            LoginUser user = new LoginUser();
////            user.setSysUser(data);
////            // 获取登录token
////            return R.ok(tokenService.createToken(user));
//
//        }catch (Exception e){
//            log.error("userLoginByWxOpen error", e);
//            throw new Exception("登录失败，系统错误");
//        }
//
//        // 用户登录
//        // todo 判断openid是否存在 存在就不管, 不存在就插入
//
//    }

    @PostMapping("loginByOpenId")
    public AjaxResult loginByOpenId(@RequestBody Map<String, String> requestData) throws Exception {
        System.out.println(requestData);
        String password = requestData.get("password");
        String phonenumber = requestData.get("phone");
        String number = requestData.get("number");
        System.out.println(number);
        System.out.println(password);
        System.out.println(phonenumber);
        //加密
//        String encryptPassword = SecurityUtils.encryptPassword(password);
        String token = loginService.loginByOpenNumber(phonenumber,password);
        System.out.println(token);
            //todo 根据openId去查询用户

            AjaxResult ajax = AjaxResult.success();
            ajax.put(Constants.TOKEN, token);
            return ajax;
    }


    /**
     * 获取用户信息
     *
     * @return 用户信息
     */
    @GetMapping("getInfo")
    public AjaxResult getInfo()
    {
        SysUser user = SecurityUtils.getLoginUser().getUser();
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);
        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        return ajax;
    }

    /**
     * 获取路由信息
     *
     * @return 路由信息
     */
    @GetMapping("getRouters")
    public AjaxResult getRouters()
    {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }
}
