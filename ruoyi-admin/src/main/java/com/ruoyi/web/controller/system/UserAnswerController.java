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
import com.ruoyi.system.domain.UserAnswer;
import com.ruoyi.system.service.IUserAnswerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 用户答案Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/Answer")
public class UserAnswerController extends BaseController
{
    @Autowired
    private IUserAnswerService userAnswerService;

    /**
     * 查询用户答案列表
     */
    @PreAuthorize("@ss.hasPermi('system:Answer:list')")
    @GetMapping("/list")
    public TableDataInfo list(UserAnswer userAnswer)
    {
        startPage();
        List<UserAnswer> list = userAnswerService.selectUserAnswerList(userAnswer);
        return getDataTable(list);
    }

    /**
     * 导出用户答案列表
     */
    @PreAuthorize("@ss.hasPermi('system:Answer:export')")
    @Log(title = "用户答案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UserAnswer userAnswer)
    {
        List<UserAnswer> list = userAnswerService.selectUserAnswerList(userAnswer);
        ExcelUtil<UserAnswer> util = new ExcelUtil<UserAnswer>(UserAnswer.class);
        util.exportExcel(response, list, "用户答案数据");
    }

    /**
     * 获取用户答案详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:Answer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(userAnswerService.selectUserAnswerById(id));
    }

    /**
     * 新增用户答案
     */
    @PreAuthorize("@ss.hasPermi('system:Answer:add')")
    @Log(title = "用户答案", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UserAnswer userAnswer)
    {
        return toAjax(userAnswerService.insertUserAnswer(userAnswer));
    }

    /**
     * 修改用户答案
     */
    @PreAuthorize("@ss.hasPermi('system:Answer:edit')")
    @Log(title = "用户答案", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UserAnswer userAnswer)
    {
        return toAjax(userAnswerService.updateUserAnswer(userAnswer));
    }

    /**
     * 删除用户答案
     */
    @PreAuthorize("@ss.hasPermi('system:Answer:remove')")
    @Log(title = "用户答案", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(userAnswerService.deleteUserAnswerByIds(ids));
    }
}
