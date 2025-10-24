package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.MetairlVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.SelfDiagnosis;
import com.ruoyi.system.service.ISelfDiagnosisService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 自诊（Self Diagnosis）Controller
 *
 * @author ruoyi
 * @date 2024-11-05
 */
@RestController
@RequestMapping("/system/selfDiagnosis")
public class SelfDiagnosisController extends BaseController
{
    @Autowired
    private ISelfDiagnosisService selfDiagnosisService;
    /**
     * 根据症状调用ai接口生成药方
     */
    @GetMapping("/generateAI")
    public AjaxResult selfAi(@RequestParam("text") String text,
                             @RequestParam("userId") String userId,
                             HttpServletRequest request)
    {
        System.out.println("123123");
        String token = request.getHeader("Authorization");
        MetairlVo metairlVo = selfDiagnosisService.generateCharacter(text,userId, token);
        return AjaxResult.success(metairlVo);
    }



    /**
     * 查询自诊（Self Diagnosis）列表
     */
    @GetMapping("/list")
    public TableDataInfo list(SelfDiagnosis selfDiagnosis)
    {
        startPage();
        List<SelfDiagnosis> list = selfDiagnosisService.selectSelfDiagnosisList(selfDiagnosis);
        return getDataTable(list);
    }

    /**
     * 导出自诊（Self Diagnosis）列表
     */
    @Log(title = "自诊（Self Diagnosis）", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SelfDiagnosis selfDiagnosis)
    {
        List<SelfDiagnosis> list = selfDiagnosisService.selectSelfDiagnosisList(selfDiagnosis);
        ExcelUtil<SelfDiagnosis> util = new ExcelUtil<SelfDiagnosis>(SelfDiagnosis.class);
        util.exportExcel(response, list, "自诊（Self Diagnosis）数据");
    }

    /**
     * 获取自诊（Self Diagnosis）详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(selfDiagnosisService.selectSelfDiagnosisById(id));
    }

    /**
     * 新增自诊（Self Diagnosis）
     */
    @Log(title = "自诊（Self Diagnosis）", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SelfDiagnosis selfDiagnosis)
    {
        return toAjax(selfDiagnosisService.insertSelfDiagnosis(selfDiagnosis));
    }

    /**
     * 修改自诊（Self Diagnosis）
     */
    @Log(title = "自诊（Self Diagnosis）", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SelfDiagnosis selfDiagnosis)
    {
        return toAjax(selfDiagnosisService.updateSelfDiagnosis(selfDiagnosis));
    }

    /**
     * 删除自诊（Self Diagnosis）
     */
    @Log(title = "自诊（Self Diagnosis）", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(selfDiagnosisService.deleteSelfDiagnosisByIds(ids));
    }
}
