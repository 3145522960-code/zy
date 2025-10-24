package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.Article;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.BrowsingHistory;
import com.ruoyi.system.service.IBrowsingHistoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 浏览记录Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/History")
public class BrowsingHistoryController extends BaseController
{
    @Autowired
    private IBrowsingHistoryService browsingHistoryService;

    /**
     * 查询浏览记录列表 根据userId
     */
    @GetMapping("/articleListByUserId")
    public AjaxResult list(@RequestParam("userId") Long userId)
    {

        List<Article> list =
                browsingHistoryService.articleListByUserId(userId);
        return AjaxResult.success(list);
    }

    /**
     * 查询浏览记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:History:list')")
    @GetMapping("/list")
    public TableDataInfo list(BrowsingHistory browsingHistory)
    {
        startPage();
        List<BrowsingHistory> list = browsingHistoryService.selectBrowsingHistoryList(browsingHistory);
        return getDataTable(list);
    }

    /**
     * 导出浏览记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:History:export')")
    @Log(title = "浏览记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BrowsingHistory browsingHistory)
    {
        List<BrowsingHistory> list = browsingHistoryService.selectBrowsingHistoryList(browsingHistory);
        ExcelUtil<BrowsingHistory> util = new ExcelUtil<BrowsingHistory>(BrowsingHistory.class);
        util.exportExcel(response, list, "浏览记录数据");
    }

    /**
     * 获取浏览记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:History:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(browsingHistoryService.selectBrowsingHistoryById(id));
    }

    /**
     * 新增浏览记录
     */
    @Log(title = "浏览记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BrowsingHistory browsingHistory)
    {
        return toAjax(browsingHistoryService.insertBrowsingHistory(browsingHistory));
    }

    /**
     * 修改浏览记录
     */
    @PreAuthorize("@ss.hasPermi('system:History:edit')")
    @Log(title = "浏览记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BrowsingHistory browsingHistory)
    {
        return toAjax(browsingHistoryService.updateBrowsingHistory(browsingHistory));
    }

    /**
     * 删除浏览记录
     */
    @PreAuthorize("@ss.hasPermi('system:History:remove')")
    @Log(title = "浏览记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(browsingHistoryService.deleteBrowsingHistoryByIds(ids));
    }
}
