package org.jeecg.modules.job.wms.entity;

import java.io.Serializable;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import java.util.Date;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.UnsupportedEncodingException;

/**
 * @Description: 工作经历
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@ApiModel(value="wms_job_expect对象", description="工作经历")
@Data
@TableName("wms_job_expect")
@Accessors(chain = true)
public class WmsJobExpect implements Serializable {
    private static final long serialVersionUID = 1L;

	/**ID*/
	@TableId(type = IdType.ASSIGN_ID)
    @ApiModelProperty(value = "ID")
    private java.lang.String id;
	/**简历ID*/
    @ApiModelProperty(value = "简历ID")
    private java.lang.String resumeId;
	/**会员ID*/
	@Excel(name = "会员ID", width = 15)
    @ApiModelProperty(value = "会员ID")
    private java.lang.String memberId;
	/**求职类型：0-全职，1-兼职*/
	@Excel(name = "求职类型：0-全职，1-兼职", width = 15, dicCode = "job_type")
    @ApiModelProperty(value = "求职类型：0-全职，1-兼职")
    private java.lang.Integer jobType;
	/**工作城市*/
	@Excel(name = "工作城市", width = 15)
    @ApiModelProperty(value = "工作城市")
    private java.lang.String workCity;
	/**期望职位*/
	@Excel(name = "期望职位", width = 15)
    @ApiModelProperty(value = "期望职位")
    private java.lang.Integer postId;
	/**职位名称*/
	@Excel(name = "职位名称", width = 15)
    @ApiModelProperty(value = "职位名称")
    private java.lang.String postName;
	/**期望行业*/
	@Excel(name = "期望行业", width = 15)
    @ApiModelProperty(value = "期望行业")
    private java.lang.String industryId;
	/**行业名称*/
	@Excel(name = "行业名称", width = 15)
    @ApiModelProperty(value = "行业名称")
    private java.lang.String industryName;
	/**薪资要求*/
	@Excel(name = "薪资要求", width = 15)
    @ApiModelProperty(value = "薪资要求")
    private java.lang.String salaryLow;
	/**薪资要求*/
	@Excel(name = "薪资要求", width = 15)
    @ApiModelProperty(value = "薪资要求")
    private java.lang.String salaryUp;
	/**期望薪资，如10-20K*/
	@Excel(name = "期望薪资，如10-20K", width = 15, dicCode = "expect_salary")
    @ApiModelProperty(value = "期望薪资，如10-20K")
    private java.lang.String expectSalary;
	/**是否启用*/
	@Excel(name = "是否启用", width = 15)
    @ApiModelProperty(value = "是否启用")
    private java.lang.String status;
	/**排序*/
	@Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
    private java.lang.Integer sort;
	/**创建者*/
    @ApiModelProperty(value = "创建者")
    private java.lang.String createBy;
	/**创建时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "创建时间")
    private java.util.Date createTime;
	/**更新者*/
    @ApiModelProperty(value = "更新者")
    private java.lang.String updateBy;
	/**更新时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "更新时间")
    private java.util.Date updateTime;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @ApiModelProperty(value = "备注")
    private java.lang.String remark;
	/**所属部门编码*/
    @ApiModelProperty(value = "所属部门编码")
    private java.lang.String sysOrgCode;
	/**tenantId*/
	@Excel(name = "tenantId", width = 15)
    @ApiModelProperty(value = "tenantId")
    private java.lang.Integer tenantId;
	/**删除状态(0-正常,1-已删除)*/
	@Excel(name = "删除状态(0-正常,1-已删除)", width = 15)
    @ApiModelProperty(value = "删除状态(0-正常,1-已删除)")
    private java.lang.Integer delFlag;
}
