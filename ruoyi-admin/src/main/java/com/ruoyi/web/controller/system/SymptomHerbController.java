package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.MedicinalMaterial;
import com.ruoyi.system.domain.Symptom;
import com.ruoyi.system.domain.vo.SymptomHerbVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.SymptomHerb;
import com.ruoyi.system.service.ISymptomHerbService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 症状关联药材Controller
 *
 * @author ruoyi
 * @date 2024-11-11
 */
@RestController
@RequestMapping("/system/herb")
public class SymptomHerbController extends BaseController
{
    @Autowired
    private ISymptomHerbService symptomHerbService;
    /**
     * 添加症状 药材关联信息
     */
    @GetMapping ("/addRelationData")
    public AjaxResult addRelationData(@RequestParam("symptomId") Long symptomId,
                                      @RequestParam("materialIds") List<Long> materialIds)
    {
        System.out.println(symptomId);
        System.out.println(materialIds);
        symptomHerbService.addRelationData(symptomId,materialIds);
        return AjaxResult.success();
    }


    /**
     * 查询药材名称列表
     */
    @GetMapping("/listMaterial")
    public AjaxResult listMaterial()
    {

        List<MedicinalMaterial> list = symptomHerbService.
                listMaterial();
        return AjaxResult.success(list);
    }



    /**
     * 查询症状名称列表
     */
    @GetMapping("/listSymptom")
    public AjaxResult listSymptom()
    {

        List<Symptom> list = symptomHerbService.
                listSymptom();
        return AjaxResult.success(list);
    }




    /**
     * 查询症状关联药材列表
     */
    @PreAuthorize("@ss.hasPermi('system:herb:list')")
    @GetMapping("/list")
    public TableDataInfo list(SymptomHerb symptomHerb)
    {
        startPage();
        List<SymptomHerbVo> list = symptomHerbService.
                selectSymptomHerbList(symptomHerb);
        return getDataTable(list);
    }



    /**
     * 获取症状关联药材详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:herb:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(symptomHerbService.selectSymptomHerbById(id));
    }

    /**
     * 新增症状关联药材
     */
    @PreAuthorize("@ss.hasPermi('system:herb:add')")
    @Log(title = "症状关联药材", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SymptomHerb symptomHerb)
    {
        return toAjax(symptomHerbService.insertSymptomHerb(symptomHerb));
    }

    /**
     * 修改症状关联药材
     */
    @PreAuthorize("@ss.hasPermi('system:herb:edit')")
    @Log(title = "症状关联药材", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SymptomHerb symptomHerb)
    {
        return toAjax(symptomHerbService.updateSymptomHerb(symptomHerb));
    }

    /**
     * 删除症状关联药材
     */
    @PreAuthorize("@ss.hasPermi('system:herb:remove')")
    @Log(title = "症状关联药材", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(symptomHerbService.deleteSymptomHerbByIds(ids));
    }
}
