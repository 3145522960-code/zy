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
import com.ruoyi.system.domain.Symptom;
import com.ruoyi.system.service.ISymptomService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 常见症状Controller
 *
 * @author ruoyi
 * @date 2024-11-09
 */
@RestController
@RequestMapping("/system/symptom")
public class SymptomController extends BaseController
{
    @Autowired
    private ISymptomService symptomService;
    /**
     * 查询常见症状列表前7个
     */
    @GetMapping("/listByInfo")
    public AjaxResult listByInfo()
    {

        List<Symptom> list = symptomService.listByInfo();
        return AjaxResult.success(list);
    }


    /**
     * 查询常见症状列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Symptom symptom)
    {
        startPage();
        List<Symptom> list = symptomService.selectSymptomList(symptom);
        return getDataTable(list);
    }

    /**
     * 导出常见症状列表
     */
    @Log(title = "常见症状", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Symptom symptom)
    {
        List<Symptom> list = symptomService.selectSymptomList(symptom);
        ExcelUtil<Symptom> util = new ExcelUtil<Symptom>(Symptom.class);
        util.exportExcel(response, list, "常见症状数据");
    }

    /**
     * 获取常见症状详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(symptomService.selectSymptomById(id));
    }

    /**
     * 新增常见症状
     */
    @Log(title = "常见症状", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Symptom symptom)
    {
        return toAjax(symptomService.insertSymptom(symptom));
    }

    /**
     * 修改常见症状
     */
    @Log(title = "常见症状", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Symptom symptom)
    {
        return toAjax(symptomService.updateSymptom(symptom));
    }

    /**
     * 删除常见症状
     */
    @Log(title = "常见症状", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(symptomService.deleteSymptomByIds(ids));
    }
}
