package org.jeecg.modules.job.rms.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecg.common.aspect.annotation.Dict;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 公司列表
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Data
@TableName("rms_company")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="rms_company对象", description="公司列表")
public class RmsCompany implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    @ApiModelProperty(value = "id")
    private java.lang.String id;
	/**公司logo*/
	@Excel(name = "公司logo", width = 15)
    @ApiModelProperty(value = "公司logo")
    private java.lang.String logo;
	/**公司简称*/
	@Excel(name = "公司简称", width = 15)
    @ApiModelProperty(value = "公司简称")
    private java.lang.String name;
	/**公司全称*/
	@Excel(name = "公司全称", width = 15)
    @ApiModelProperty(value = "公司全称")
    private java.lang.String fullName;
	/**所属行业*/
	@Excel(name = "所属行业", width = 15)
    @ApiModelProperty(value = "所属行业")
    private java.lang.Integer industryId;
	/**所在行业*/
	@Excel(name = "所在行业", width = 15)
    @ApiModelProperty(value = "所在行业")
    private java.lang.String industryName;
	/**人员规模*/
	@Excel(name = "人员规模", width = 15, dicCode = "staff_size")
	@Dict(dicCode = "staff_size")
    @ApiModelProperty(value = "人员规模")
    private java.lang.String staffSize;
	/**企业性质*/
	@Excel(name = "企业性质", width = 15, dicCode = "company_nature")
	@Dict(dicCode = "company_nature")
    @ApiModelProperty(value = "企业性质")
    private java.lang.String companyNature;
	/**公司简介*/
	@Excel(name = "公司简介", width = 15)
    @ApiModelProperty(value = "公司简介")
    private java.lang.String companyProfile;
	/**公司福利*/
	@Excel(name = "公司福利", width = 15)
    @ApiModelProperty(value = "公司福利")
    private java.lang.String welfare;
	/**地址名称*/
	@Excel(name = "地址名称", width = 15)
    @ApiModelProperty(value = "地址名称")
    private java.lang.String addressName;
	/**公司地址*/
	@Excel(name = "公司地址", width = 15)
    @ApiModelProperty(value = "公司地址")
    private java.lang.String address;
	/**门牌号*/
	@Excel(name = "门牌号", width = 15)
    @ApiModelProperty(value = "门牌号")
    private java.lang.String addressHouse;
	/**地址经度*/
	@Excel(name = "地址经度", width = 15)
    @ApiModelProperty(value = "地址经度")
    private java.lang.String longitude;
	/**地址纬度*/
	@Excel(name = "地址纬度", width = 15)
    @ApiModelProperty(value = "地址纬度")
    private java.lang.String latitude;
	/**工作开始时间*/
	@Excel(name = "工作开始时间", width = 15)
    @ApiModelProperty(value = "工作开始时间")
    private java.lang.String startTime;
	/**工作结束时间*/
	@Excel(name = "工作结束时间", width = 15)
    @ApiModelProperty(value = "工作结束时间")
    private java.lang.String endTime;
	/**休息时间*/
	@Excel(name = "休息时间", width = 15)
    @ApiModelProperty(value = "休息时间")
    private java.lang.String restTime;
	/**加班情况*/
	@Excel(name = "加班情况", width = 15, dicCode = "work_overtime")
	@Dict(dicCode = "work_overtime")
    @ApiModelProperty(value = "加班情况")
    private java.lang.String workOvertime;
	/**公司相册，逗号分隔*/
	@Excel(name = "公司相册，逗号分隔", width = 15)
    @ApiModelProperty(value = "公司相册，逗号分隔")
    private java.lang.String album;
	/**营业执照*/
	@Excel(name = "营业执照", width = 15)
    @ApiModelProperty(value = "营业执照")
    private java.lang.String businessLicense;
	/**企业名称*/
	@Excel(name = "企业名称", width = 15)
    @ApiModelProperty(value = "企业名称")
    private java.lang.String realName;
	/**法人名称*/
	@Excel(name = "法人名称", width = 15)
    @ApiModelProperty(value = "法人名称")
    private java.lang.String legalPerson;
	/**营业执照号*/
	@Excel(name = "营业执照号", width = 15)
    @ApiModelProperty(value = "营业执照号")
    private java.lang.String identity;
	/**认证状态：0-默认，1-待审核，2-审核失败，3-审核通过*/
	@Excel(name = "认证状态：0-默认，1-待审核，2-审核失败，3-审核通过", width = 15)
    @ApiModelProperty(value = "认证状态：0-默认，1-待审核，2-审核失败，3-审核通过")
    @Dict(dicCode = "verify_status")
    private java.lang.Integer verifyStatus;
	/**失败原因*/
	@Excel(name = "失败原因", width = 15)
    @ApiModelProperty(value = "失败原因")
    private java.lang.String refuseReason;
	/**提交认证时间*/
	@Excel(name = "提交认证时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "提交认证时间")
    private java.util.Date addAuthTime;
	/**审核时间*/
	@Excel(name = "审核时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "审核时间")
    private java.util.Date authDate;
	/**浏览数量*/
	@Excel(name = "浏览数量", width = 15)
    @ApiModelProperty(value = "浏览数量")
    private java.lang.Integer browseNumber;
	/**县级城市名称*/
	@Excel(name = "县级城市名称", width = 15)
    @ApiModelProperty(value = "县级城市名称")
    private java.lang.String city;
	/**县级城市编码*/
	@Excel(name = "县级城市编码", width = 15)
    @ApiModelProperty(value = "县级城市编码")
    private java.lang.String citycode;
	/**市级城市名称*/
	@Excel(name = "市级城市名称", width = 15)
    @ApiModelProperty(value = "市级城市名称")
    private java.lang.String pcity;
	/**市级城市编码*/
	@Excel(name = "市级城市编码", width = 15)
    @ApiModelProperty(value = "市级城市编码")
    private java.lang.String pcitycode;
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



	@TableField(exist = false)
	private String memberId;
    @TableField(exist = false)
    private String postName;
    @TableField(exist = false)
    private String keyword;
}
