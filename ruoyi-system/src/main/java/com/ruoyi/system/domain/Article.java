package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 文章对象 Article
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public class Article extends BaseEntity
{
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

    /** 点赞数量 */
    @Excel(name = "点赞数量")
    private Integer likeCount;

    /** 收藏数量 */
    @Excel(name = "收藏数量")
    private Integer favoriteCount;

    /** 发布日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发布日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publishDate;

    /** 浏览次数 */
    @Excel(name = "浏览次数")
    private Integer views;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setCategoryId(Integer categoryId) 
    {
        this.categoryId = categoryId;
    }

    public Integer getCategoryId() 
    {
        return categoryId;
    }
    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }
    public void setImageUrl(String imageUrl) 
    {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() 
    {
        return imageUrl;
    }
    public void setVideoUrl(String videoUrl) 
    {
        this.videoUrl = videoUrl;
    }

    public String getVideoUrl() 
    {
        return videoUrl;
    }
    public void setAuthorId(Integer authorId) 
    {
        this.authorId = authorId;
    }

    public Integer getAuthorId() 
    {
        return authorId;
    }
    public void setLikeCount(Integer likeCount) 
    {
        this.likeCount = likeCount;
    }

    public Integer getLikeCount() 
    {
        return likeCount;
    }
    public void setFavoriteCount(Integer favoriteCount) 
    {
        this.favoriteCount = favoriteCount;
    }

    public Integer getFavoriteCount() 
    {
        return favoriteCount;
    }
    public void setPublishDate(Date publishDate) 
    {
        this.publishDate = publishDate;
    }

    public Date getPublishDate() 
    {
        return publishDate;
    }
    public void setViews(Integer views) 
    {
        this.views = views;
    }

    public Integer getViews() 
    {
        return views;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("categoryId", getCategoryId())
            .append("title", getTitle())
            .append("content", getContent())
            .append("imageUrl", getImageUrl())
            .append("videoUrl", getVideoUrl())
            .append("authorId", getAuthorId())
            .append("likeCount", getLikeCount())
            .append("favoriteCount", getFavoriteCount())
            .append("publishDate", getPublishDate())
            .append("views", getViews())
            .toString();
    }
}
