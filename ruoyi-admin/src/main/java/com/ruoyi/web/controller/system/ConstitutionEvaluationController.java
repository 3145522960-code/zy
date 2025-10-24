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
import com.ruoyi.system.domain.ConstitutionEvaluation;
import com.ruoyi.system.service.IConstitutionEvaluationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 体质测评Controller
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/Evaluation")
public class ConstitutionEvaluationController extends BaseController
{
    @Autowired
    private IConstitutionEvaluationService constitutionEvaluationService;

    /**
     * 查询体质测评列表
     */
    @PreAuthorize("@ss.hasPermi('system:Evaluation:list')")
    @GetMapping("/list")
    public TableDataInfo list(ConstitutionEvaluation constitutionEvaluation)
    {
        startPage();
        List<ConstitutionEvaluation> list = constitutionEvaluationService.selectConstitutionEvaluationList(constitutionEvaluation);
        return getDataTable(list);
    }

    /**
     * 导出体质测评列表
     */
    @PreAuthorize("@ss.hasPermi('system:Evaluation:export')")
    @Log(title = "体质测评", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ConstitutionEvaluation constitutionEvaluation)
    {
        List<ConstitutionEvaluation> list = constitutionEvaluationService.selectConstitutionEvaluationList(constitutionEvaluation);
        ExcelUtil<ConstitutionEvaluation> util = new ExcelUtil<ConstitutionEvaluation>(ConstitutionEvaluation.class);
        util.exportExcel(response, list, "体质测评数据");
    }

    /**
     * 获取体质测评详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:Evaluation:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(constitutionEvaluationService.selectConstitutionEvaluationById(id));
    }

    /**
     * 新增体质测评
     */
    @PreAuthorize("@ss.hasPermi('system:Evaluation:add')")
    @Log(title = "体质测评", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ConstitutionEvaluation constitutionEvaluation)
    {
        return toAjax(constitutionEvaluationService.insertConstitutionEvaluation(constitutionEvaluation));
    }

    /**
     * 修改体质测评
     */
    @PreAuthorize("@ss.hasPermi('system:Evaluation:edit')")
    @Log(title = "体质测评", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ConstitutionEvaluation constitutionEvaluation)
    {
        return toAjax(constitutionEvaluationService.updateConstitutionEvaluation(constitutionEvaluation));
    }

    /**
     * 删除体质测评
     */
    @PreAuthorize("@ss.hasPermi('system:Evaluation:remove')")
    @Log(title = "体质测评", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(constitutionEvaluationService.deleteConstitutionEvaluationByIds(ids));
    }
}
