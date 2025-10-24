package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.Article;
import com.ruoyi.system.domain.vo.ArticleFavoriteVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.ArticleFavorite;
import com.ruoyi.system.service.IArticleFavoriteService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 文章收藏Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/Favorite")
public class ArticleFavoriteController extends BaseController
{
    @Autowired
    private IArticleFavoriteService articleFavoriteService;

    /**
     * 根据用户id查询收藏的文章列表
     */
    @GetMapping("/articleInfoByFavorite")
    public AjaxResult updateInfo(@RequestParam("userId") Long userId)
    {

        List<Article> list = articleFavoriteService.
                articleInfoByFavorite(userId);
        return AjaxResult.success(list);
    }


    /**
     * 收藏功能
     */
    @GetMapping("/updateInfo")
    public AjaxResult updateInfo(@RequestParam("userId") Long userId,
                                 @RequestParam("articleId") Long articleId,
                                 @RequestParam("isLike") Long isLike)
    {

        articleFavoriteService.updateInfo(userId,
                articleId,isLike);
        return AjaxResult.success();
    }



    /**
     * 查询文章收藏列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ArticleFavorite articleFavorite)
    {
        startPage();
        List<ArticleFavoriteVo> list = articleFavoriteService.selectArticleFavoriteList(articleFavorite);
        return getDataTable(list);
    }

    /**
     * 导出文章收藏列表
     */
//    @Log(title = "文章收藏", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, ArticleFavorite articleFavorite)
//    {
//        List<ArticleFavorite> list = articleFavoriteService.selectArticleFavoriteList(articleFavorite);
//        ExcelUtil<ArticleFavorite> util = new ExcelUtil<ArticleFavorite>(ArticleFavorite.class);
//        util.exportExcel(response, list, "文章收藏数据");
//    }

    /**
     * 获取文章收藏详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return success(articleFavoriteService.selectArticleFavoriteById(id));
    }

    /**
     * 新增文章收藏
     */
    @Log(title = "文章收藏", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ArticleFavorite articleFavorite)
    {
        return toAjax(articleFavoriteService.insertArticleFavorite(articleFavorite));
    }

    /**
     * 修改文章收藏
     */

    @Log(title = "文章收藏", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ArticleFavorite articleFavorite)
    {
        return toAjax(articleFavoriteService.updateArticleFavorite(articleFavorite));
    }

    /**
     * 删除文章收藏
     */
    @Log(title = "文章收藏", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(articleFavoriteService.deleteArticleFavoriteByIds(ids));
    }
}
