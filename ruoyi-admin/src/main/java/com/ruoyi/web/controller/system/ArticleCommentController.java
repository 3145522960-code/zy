package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.vo.ArticleCommentVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.ArticleComment;
import com.ruoyi.system.service.IArticleCommentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 文章评论Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/Comment")
public class ArticleCommentController extends BaseController
{
    @Autowired
    private IArticleCommentService articleCommentService;

    /**
     * 查询指定文章评论列表
     */
    @GetMapping("/listByArticleId")
    public TableDataInfo listByArticleId(@RequestParam Long articleId)
    {
        startPage();
        List<ArticleCommentVo> list = articleCommentService.listByArticleId(articleId);
        return getDataTable(list);
    }


    /**
     * 查询文章评论列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ArticleComment articleComment)
    {
        startPage();
        List<ArticleComment> list = articleCommentService.selectArticleCommentList(articleComment);
        return getDataTable(list);
    }

    /**
     * 导出文章评论列表
     */
    @Log(title = "文章评论", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ArticleComment articleComment)
    {
        List<ArticleComment> list = articleCommentService.selectArticleCommentList(articleComment);
        ExcelUtil<ArticleComment> util = new ExcelUtil<ArticleComment>(ArticleComment.class);
        util.exportExcel(response, list, "文章评论数据");
    }

    /**
     * 获取文章评论详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(articleCommentService.selectArticleCommentById(id));
    }

    /**
     * 新增文章评论
     */
    @Log(title = "文章评论", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ArticleComment articleComment)
    {
        return toAjax(articleCommentService.insertArticleComment(articleComment));
    }

    /**
     * 修改文章评论
     */
    @Log(title = "文章评论", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ArticleComment articleComment)
    {
        return toAjax(articleCommentService.updateArticleComment(articleComment));
    }

    /**
     * 删除文章评论
     */
    @Log(title = "文章评论", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(articleCommentService.deleteArticleCommentByIds(ids));
    }
}
