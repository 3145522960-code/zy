package com.ruoyi.system.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.HealthCheckin;
import com.ruoyi.system.service.IHealthCheckinService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 健康打卡Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/CheckIn")
public class HealthCheckinController extends BaseController
{
    @Autowired
    private IHealthCheckinService healthCheckinService;

    /*
    * 保存养生方式备注
     */
    @PostMapping("/saveMessage")
    public AjaxResult saveMessage(@RequestParam("remarks") String remarks,
    @RequestParam("userId") Long userId) throws UnsupportedEncodingException {
        String decodedRemarks =
                URLDecoder.decode(remarks, String.valueOf(StandardCharsets.UTF_8));
        System.out.println("remarks="+remarks);
        System.out.println("userId="+userId);

        healthCheckinService.saveMessage(remarks,userId);

        return AjaxResult.success();
    }

    /**
     * 查询指定日期指定用户的打卡详情
     */
    @GetMapping("/searchDateInfo")
    public AjaxResult searchDateInfo(@RequestParam("userId") Long userId,
                                     @RequestParam("date") String date)
    {
        System.out.println(userId);
        System.out.println(date);
        HealthCheckin healthCheckin = healthCheckinService.
                searchDateInfo(userId,date);
        return AjaxResult.success(healthCheckin);
    }

    @GetMapping("/searchDate")
    public AjaxResult searchDate(@RequestParam("date") String date)
    {

        Boolean flag = healthCheckinService.
                searchDate(date);
        return AjaxResult.success(flag);
    }



    /**
     * 查询健康打卡列表
     */
    @GetMapping("/list")
    public TableDataInfo list(HealthCheckin healthCheckin)
    {
        startPage();
        List<HealthCheckin> list = healthCheckinService.selectHealthCheckinList(healthCheckin);
        return getDataTable(list);
    }

    /**
     * 导出健康打卡列表
     */
    @Log(title = "健康打卡", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HealthCheckin healthCheckin)
    {
        List<HealthCheckin> list = healthCheckinService.selectHealthCheckinList(healthCheckin);
        ExcelUtil<HealthCheckin> util = new ExcelUtil<HealthCheckin>(HealthCheckin.class);
        util.exportExcel(response, list, "健康打卡数据");
    }

    /**
     * 获取健康打卡详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(healthCheckinService.selectHealthCheckinById(id));
    }

    /**
     * 新增健康打卡
     */
    @Log(title = "健康打卡", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HealthCheckin healthCheckin)
    {
        System.out.println(healthCheckin
        );
        return toAjax(healthCheckinService.insertHealthCheckin(healthCheckin));
    }

    /**
     * 修改健康打卡
     */
    @Log(title = "健康打卡", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HealthCheckin healthCheckin)
    {

        return toAjax(healthCheckinService.updateHealthCheckin(healthCheckin));
    }

    /**
     * 删除健康打卡
     */
    @Log(title = "健康打卡", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(healthCheckinService.deleteHealthCheckinByIds(ids));
    }
}
