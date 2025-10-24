package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 浏览记录对象 Browsing_History
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public class BrowsingHistory extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 浏览记录ID */
    private Integer id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 文章ID */
    @Excel(name = "文章ID")
    private Integer articleId;

    /** 浏览日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "浏览日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date browseDate;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setUserId(Integer userId) 
    {
        this.userId = userId;
    }

    public Integer getUserId() 
    {
        return userId;
    }
    public void setArticleId(Integer articleId) 
    {
        this.articleId = articleId;
    }

    public Integer getArticleId() 
    {
        return articleId;
    }
    public void setBrowseDate(Date browseDate) 
    {
        this.browseDate = browseDate;
    }

    public Date getBrowseDate() 
    {
        return browseDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("articleId", getArticleId())
            .append("browseDate", getBrowseDate())
            .toString();
    }
}
