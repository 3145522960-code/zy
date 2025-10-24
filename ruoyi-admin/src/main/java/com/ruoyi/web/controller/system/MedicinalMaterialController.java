package com.ruoyi.system.controller;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.MedicinalMaterial;
import com.ruoyi.system.service.IMedicinalMaterialService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 药材Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/MedicinalMaterial")
public class MedicinalMaterialController extends BaseController
{
    @Autowired
    private IMedicinalMaterialService medicinalMaterialService;
    /**
     * 根据药材名称进行查询
     */
    @GetMapping("/selectMaterialByName")
    public AjaxResult selectMaterialByName(@RequestParam("name") String materialName)
    {

        startPage();
        MedicinalMaterial medicinalMaterial =
                medicinalMaterialService.selectMaterialByName(materialName);

        return AjaxResult.success(medicinalMaterial);
    }



    /**
     * 查询药材列表
     */
    @GetMapping("/listInfo")
    public TableDataInfo list()
    {
        System.out.println("111");
        startPage();
        List<MedicinalMaterial> list = medicinalMaterialService.selectInfo();
        return getDataTable(list);
    }

    /**
     * 导出药材列表
     */
    @Log(title = "药材", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MedicinalMaterial medicinalMaterial)
    {
        List<MedicinalMaterial> list = medicinalMaterialService.selectMedicinalMaterialList(medicinalMaterial);
        ExcelUtil<MedicinalMaterial> util = new ExcelUtil<MedicinalMaterial>(MedicinalMaterial.class);
        util.exportExcel(response, list, "药材数据");
    }

    /**
     * 获取药材详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(medicinalMaterialService.selectMedicinalMaterialById(id));
    }

    /**
     * 新增药材
     */
    @Log(title = "药材", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MedicinalMaterial medicinalMaterial)
    {
        return toAjax(medicinalMaterialService.insertMedicinalMaterial(medicinalMaterial));
    }

    /**
     * 修改药材
     */
    @Log(title = "药材", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MedicinalMaterial medicinalMaterial)
    {
        return toAjax(medicinalMaterialService.updateMedicinalMaterial(medicinalMaterial));
    }

    /**
     * 删除药材
     */
    @Log(title = "药材", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(medicinalMaterialService.deleteMedicinalMaterialByIds(ids));
    }
}
