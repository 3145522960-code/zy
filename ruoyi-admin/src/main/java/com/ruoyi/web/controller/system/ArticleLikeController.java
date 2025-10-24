package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.Article;
import com.ruoyi.system.domain.vo.ArticleLikeVo;
import com.ruoyi.system.domain.vo.FavoriteOrLikeVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.ArticleLike;
import com.ruoyi.system.service.IArticleLikeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 文章点赞Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/Like")
public class ArticleLikeController extends BaseController
{
    @Autowired
    private IArticleLikeService articleLikeService;
    /**
     * 根据用户id查询收藏的文章列表
     */
    @GetMapping("/articleInfoByLike")
    public AjaxResult updateInfo(@RequestParam("userId") Long userId)
    {

        List<Article> list = articleLikeService.
                articleInfoByLike(userId);
        return AjaxResult.success(list);
    }

    /**
     * 点赞功能
     */
    @GetMapping("/updateInfo")
    public AjaxResult updateInfo(@RequestParam("userId") Long userId,
                                 @RequestParam("articleId") Long articleId,
                                 @RequestParam("isLike") Long isLike)
    {

        articleLikeService.updateInfo(userId,
                articleId,isLike);
        return AjaxResult.success();
    }




    /**
     * 查询文章点赞列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ArticleLike articleLike)
    {
        startPage();
        List<ArticleLikeVo> list = articleLikeService.selectArticleLikeList(articleLike);
        return getDataTable(list);
    }

    /**
     * 导出文章点赞列表
     */
//    @Log(title = "文章点赞", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, ArticleLike articleLike)
//    {
//        List<ArticleLike> list = articleLikeService.selectArticleLikeList(articleLike);
//        ExcelUtil<ArticleLike> util = new ExcelUtil<ArticleLike>(ArticleLike.class);
//        util.exportExcel(response, list, "文章点赞数据");
//    }

    /**
     * 获取文章点赞详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(articleLikeService.selectArticleLikeById(id));
    }

    /**
     * 新增文章点赞
     */
    @Log(title = "文章点赞", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ArticleLike articleLike)
    {
        return toAjax(articleLikeService.insertArticleLike(articleLike));
    }

    /**
     * 修改文章点赞
     */
    @Log(title = "文章点赞", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ArticleLike articleLike)
    {
        return toAjax(articleLikeService.updateArticleLike(articleLike));
    }

    /**
     * 删除文章点赞
     */
    @Log(title = "文章点赞", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(articleLikeService.deleteArticleLikeByIds(ids));
    }
}
