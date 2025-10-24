package com.ruoyi.system.controller;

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
import com.ruoyi.system.domain.PrescriptionMaterial;
import com.ruoyi.system.service.IPrescriptionMaterialService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 药方-药材关联Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/PrescriptionMaterial")
public class PrescriptionMaterialController extends BaseController
{
    @Autowired
    private IPrescriptionMaterialService prescriptionMaterialService;

    /**
     * 查询药方-药材关联列表
     */
    @PreAuthorize("@ss.hasPermi('system:Material:list')")
    @GetMapping("/list")
    public TableDataInfo list(PrescriptionMaterial prescriptionMaterial)
    {
        startPage();
        List<PrescriptionMaterial> list = prescriptionMaterialService.selectPrescriptionMaterialList(prescriptionMaterial);
        return getDataTable(list);
    }

    /**
     * 导出药方-药材关联列表
     */
    @PreAuthorize("@ss.hasPermi('system:Material:export')")
    @Log(title = "药方-药材关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PrescriptionMaterial prescriptionMaterial)
    {
        List<PrescriptionMaterial> list = prescriptionMaterialService.selectPrescriptionMaterialList(prescriptionMaterial);
        ExcelUtil<PrescriptionMaterial> util = new ExcelUtil<PrescriptionMaterial>(PrescriptionMaterial.class);
        util.exportExcel(response, list, "药方-药材关联数据");
    }

    /**
     * 获取药方-药材关联详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:Material:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(prescriptionMaterialService.selectPrescriptionMaterialById(id));
    }

    /**
     * 新增药方-药材关联
     */
    @Log(title = "药方-药材关联", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PrescriptionMaterial prescriptionMaterial)
    {
        return toAjax(prescriptionMaterialService.insertPrescriptionMaterial(prescriptionMaterial));
    }

    /**
     * 修改药方-药材关联
     */
    @PreAuthorize("@ss.hasPermi('system:Material:edit')")
    @Log(title = "药方-药材关联", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PrescriptionMaterial prescriptionMaterial)
    {
        return toAjax(prescriptionMaterialService.updatePrescriptionMaterial(prescriptionMaterial));
    }

    /**
     * 删除药方-药材关联
     */
    @PreAuthorize("@ss.hasPermi('system:Material:remove')")
    @Log(title = "药方-药材关联", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(prescriptionMaterialService.deletePrescriptionMaterialByIds(ids));
    }
}
