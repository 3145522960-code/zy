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
import com.ruoyi.system.domain.SymptomDiagnosis;
import com.ruoyi.system.service.ISymptomDiagnosisService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 自诊症状Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/Diagnosis")
public class SymptomDiagnosisController extends BaseController
{
    @Autowired
    private ISymptomDiagnosisService symptomDiagnosisService;

    /**
     * 查询自诊症状列表
     */
    @GetMapping("/list")
    public TableDataInfo list(SymptomDiagnosis symptomDiagnosis)
    {
        startPage();
        List<SymptomDiagnosis> list = symptomDiagnosisService.selectSymptomDiagnosisList(symptomDiagnosis);
        return getDataTable(list);
    }

    /**
     * 导出自诊症状列表
     */
    @Log(title = "自诊症状", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SymptomDiagnosis symptomDiagnosis)
    {
        List<SymptomDiagnosis> list = symptomDiagnosisService.selectSymptomDiagnosisList(symptomDiagnosis);
        ExcelUtil<SymptomDiagnosis> util = new ExcelUtil<SymptomDiagnosis>(SymptomDiagnosis.class);
        util.exportExcel(response, list, "自诊症状数据");
    }

    /**
     * 获取自诊症状详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(symptomDiagnosisService.selectSymptomDiagnosisById(id));
    }

    /**
     * 新增自诊症状
     */
    @Log(title = "自诊症状", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SymptomDiagnosis symptomDiagnosis)
    {
        return toAjax(symptomDiagnosisService.insertSymptomDiagnosis(symptomDiagnosis));
    }

    /**
     * 修改自诊症状
     */
    @Log(title = "自诊症状", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SymptomDiagnosis symptomDiagnosis)
    {
        return toAjax(symptomDiagnosisService.updateSymptomDiagnosis(symptomDiagnosis));
    }

    /**
     * 删除自诊症状
     */
    @Log(title = "自诊症状", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(symptomDiagnosisService.deleteSymptomDiagnosisByIds(ids));
    }
}
