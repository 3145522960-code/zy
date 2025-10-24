package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.MetairlVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.EvaluationQuestion;
import com.ruoyi.system.service.IEvaluationQuestionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 测评问卷问题Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/Question")
public class EvaluationQuestionController extends BaseController
{
    @Autowired
    private IEvaluationQuestionService evaluationQuestionService;

    /**
     * 根据问题回答ai分析体质
     */
    @GetMapping("/generateAI")
    public AjaxResult selfAi(@RequestParam("answer") String answer,
                             @RequestParam("userId") String userId,
                             HttpServletRequest request)
    {

        String token = request.getHeader("Authorization");

        String questionAnswer = evaluationQuestionService.generateCharacter(answer,userId, token);
        return AjaxResult.success(questionAnswer);
    }




    /**
     * 查询测评问卷问题列表
     */
    @GetMapping("/list")
    public TableDataInfo list(EvaluationQuestion evaluationQuestion)
    {
        startPage();
        List<EvaluationQuestion> list = evaluationQuestionService.selectEvaluationQuestionList(evaluationQuestion);
        return getDataTable(list);
    }

    /**
     * 导出测评问卷问题列表
     */
    @Log(title = "测评问卷问题", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EvaluationQuestion evaluationQuestion)
    {
        List<EvaluationQuestion> list = evaluationQuestionService.selectEvaluationQuestionList(evaluationQuestion);
        ExcelUtil<EvaluationQuestion> util = new ExcelUtil<EvaluationQuestion>(EvaluationQuestion.class);
        util.exportExcel(response, list, "测评问卷问题数据");
    }

    /**
     * 获取测评问卷问题详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(evaluationQuestionService.selectEvaluationQuestionById(id));
    }

    /**
     * 新增测评问卷问题
     */
    @Log(title = "测评问卷问题", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EvaluationQuestion evaluationQuestion)
    {
        return toAjax(evaluationQuestionService.insertEvaluationQuestion(evaluationQuestion));
    }

    /**
     * 修改测评问卷问题
     */
    @Log(title = "测评问卷问题", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EvaluationQuestion evaluationQuestion)
    {
        return toAjax(evaluationQuestionService.updateEvaluationQuestion(evaluationQuestion));
    }

    /**
     * 删除测评问卷问题
     */
    @Log(title = "测评问卷问题", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(evaluationQuestionService.deleteEvaluationQuestionByIds(ids));
    }
}
