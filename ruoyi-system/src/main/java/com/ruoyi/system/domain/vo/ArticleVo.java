package com.ruoyi.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.Date;
@Data
public class ArticleVo {
    private static final long serialVersionUID = 1L;

    /** 文章ID */
    private Integer id;

    /** 分类ID */
    @Excel(name = "分类ID")
    private Integer categoryId;

    /** 文章标题 */
    @Excel(name = "文章标题")
    private String title;

    /** 文章内容 */
    @Excel(name = "文章内容")
    private String content;

    /** 文章图片URL */
    @Excel(name = "文章图片URL")
    private String imageUrl;

    /** 文章视频URL */
    @Excel(name = "文章视频URL")
    private String videoUrl;

    /** 作者ID */
    @Excel(name = "作者ID")
    private Integer authorId;

    /** 作者昵称 */
    private String nickName;

    private Integer isLike;
    private Integer isFavorite;


    /** 点赞数量 */
    @Excel(name = "点赞数量")
    private Integer likeCount;

    /** 收藏数量 */
    @Excel(name = "收藏数量")
    private Integer favoriteCount;

    /** 发布日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "发布日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publishDate;

    /** 浏览次数 */
    @Excel(name = "浏览次数")
    private Integer views;
}
