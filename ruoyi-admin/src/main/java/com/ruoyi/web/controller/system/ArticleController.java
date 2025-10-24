package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.vo.ArticleVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.Article;
import com.ruoyi.system.service.IArticleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 文章Controller
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/Article")
public class ArticleController extends BaseController
{
    @Autowired
    private IArticleService articleService;

    /**
     * 获取9个随机的食谱推荐文章
     */
    @GetMapping("/listByCategoryIdByFood")
    public AjaxResult listByCategoryIdByFood(@RequestParam("categoryId")
                                  Long categoryId)
    {

        List <Article> list = articleService.
                listByCategoryIdByFood(categoryId);

        return AjaxResult.success(list);
    }

    /**
     * 根据title查询文章列表多个
     */
    @GetMapping("/listByTitle")
    public AjaxResult listByTitle(@RequestParam("title")
                                            String title)
    {

        List <Article> list = articleService.
                listByTitle(title);

        return AjaxResult.success(list);
    }



    /**
     * 根据categoryId查询文章列表多个
     */
    @GetMapping("/listByCategoryIdByall")
    public AjaxResult listByCategoryIdByall(@RequestParam("articleCategoryId")
                                                Long articleCategoryId)
    {

        List <Article> list = articleService.
                listByCategoryIdByall(articleCategoryId);

        return AjaxResult.success(list);
    }


    /**
     * 根据categoryId查询文章列表 随机查询三个
     */
    @GetMapping("/listByCategoryId")
    public AjaxResult list(@RequestParam("categoryId") Long categoryId)
    {

        List <Article> list = articleService.
                getArticleListByCategoryId(categoryId);

        return AjaxResult.success(list);
    }

    /**
     * 根据categoryId查询文章列表 随机查询4个
     */
    @GetMapping("/listByCategoryIdByFour")
    public AjaxResult listByCategoryIdByFour(@RequestParam("categoryId") Long categoryId)
    {

        List <ArticleVo> list = articleService.
                listByCategoryIdByFour(categoryId);

        return AjaxResult.success(list);
    }



    @GetMapping("/list")
    public TableDataInfo list(Article article)
    {
        startPage();
        List<Article> list = articleService.selectArticleList(article);
        return getDataTable(list);
    }






    /**
     * 导出文章列表
     */
    @Log(title = "文章", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Article article)
    {
        List<Article> list = articleService.selectArticleList(article);
        ExcelUtil<Article> util = new ExcelUtil<Article>(Article.class);
        util.exportExcel(response, list, "文章数据");
    }

    /**
     * 获取文章详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        ArticleVo articleVo = articleService.selectArticleVoById(id);
        return success(articleVo);
    }

    /**
     * 新增文章
     */
    @Log(title = "文章", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Article article)
    {
        return toAjax(articleService.insertArticle(article));
    }

    /**
     * 修改文章
     */
    @Log(title = "文章", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Article article)
    {
        return toAjax(articleService.updateArticle(article));
    }

    /**
     * 删除文章
     */
    @Log(title = "文章", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(articleService.deleteArticleByIds(ids));
    }
}
