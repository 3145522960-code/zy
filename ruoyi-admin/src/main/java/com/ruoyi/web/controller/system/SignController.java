package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.Sign;
import com.ruoyi.system.service.ISignService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 体征Controller
 *
 * @author ruoyi
 * @date 2024-11-23
 */
@RestController
@RequestMapping("/system/sign")
public class SignController extends BaseController
{
    @Autowired
    private ISignService signService;

    /**
     * 查询体征列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Sign sign)
    {
        startPage();
        List<Sign> list = signService.selectSignList(sign);
        return getDataTable(list);
    }

    /**
     * 导出体征列表
     */
    @Log(title = "体征", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Sign sign)
    {
        List<Sign> list = signService.selectSignList(sign);
        ExcelUtil<Sign> util = new ExcelUtil<Sign>(Sign.class);
        util.exportExcel(response, list, "体征数据");
    }

    /**
     * 获取体征详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:sign:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(signService.selectSignById(id));
    }

    /**
     * 新增体征
     */
    @PreAuthorize("@ss.hasPermi('system:sign:add')")
    @Log(title = "体征", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Sign sign)
    {
        return toAjax(signService.insertSign(sign));
    }

    /**
     * 修改体征
     */
    @PreAuthorize("@ss.hasPermi('system:sign:edit')")
    @Log(title = "体征", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Sign sign)
    {
        return toAjax(signService.updateSign(sign));
    }

    /**
     * 删除体征
     */
    @PreAuthorize("@ss.hasPermi('system:sign:remove')")
    @Log(title = "体征", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(signService.deleteSignByIds(ids));
    }
}
