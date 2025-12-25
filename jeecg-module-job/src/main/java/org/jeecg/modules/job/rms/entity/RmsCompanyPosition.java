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
 * @Description: 岗位列表
 * @Author: jeecg-boot
 * @Date:   2022-12-21
 * @Version: V1.0
 */
@Data
@TableName("rms_company_position")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="rms_company_position对象", description="岗位列表")
public class RmsCompanyPosition implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    @ApiModelProperty(value = "id")
    private java.lang.String id;
	/**类型：1-普通职位，2-灵活用工，3-共享用工*/
	@Excel(name = "类型：1-普通职位，2-灵活用工，3-共享用工", width = 15, dicCode = "position_type")
	@Dict(dicCode = "position_type")
    @ApiModelProperty(value = "类型：1-普通职位，2-灵活用工，3-共享用工")
    private java.lang.Integer positionType;
	/**是否兼职：1-兼职，0-全职*/
	@Excel(name = "是否兼职：1-兼职，0-全职", width = 15, dicCode = "if_parttime")
	@Dict(dicCode = "if_parttime")
    @ApiModelProperty(value = "是否兼职：1-兼职，0-全职")
    private java.lang.Integer ifParttime;
	/**公司ID*/
	@Excel(name = "公司ID", width = 15)
    @ApiModelProperty(value = "公司ID")
    private java.lang.String companyId;
    /**用户id*/
    @ApiModelProperty(value = "用户id")
    private java.lang.String memberId;
	/**名称ID*/
	@Excel(name = "名称ID", width = 15)
    @ApiModelProperty(value = "名称ID")
    private java.lang.String postId;
	/**职位名称*/
	@Excel(name = "职位名称", width = 15)
    @ApiModelProperty(value = "职位名称")
    private java.lang.String postName;
	/**职位描述*/
	@Excel(name = "职位描述", width = 15)
    @ApiModelProperty(value = "职位描述")
    private java.lang.String descr;
	/**地址名称*/
	@Excel(name = "地址名称", width = 15)
    @ApiModelProperty(value = "地址名称")
    private java.lang.String addressName;
	/**门牌号*/
	@Excel(name = "门牌号", width = 15)
    @ApiModelProperty(value = "门牌号")
    private java.lang.String addressHouse;
	/**工作地点*/
	@Excel(name = "工作地点", width = 15)
    @ApiModelProperty(value = "工作地点")
    private java.lang.String address;
	/**地点经度*/
	@Excel(name = "地点经度", width = 15)
    @ApiModelProperty(value = "地点经度")
    private java.lang.String longitude;
	/**地点纬度*/
	@Excel(name = "地点纬度", width = 15)
    @ApiModelProperty(value = "地点纬度")
    private java.lang.String latitude;
	/**经验要求*/
	@Excel(name = "经验要求", width = 15)
    @ApiModelProperty(value = "经验要求")
    private java.lang.String expRequire;
	/**最低学历*/
	@Excel(name = "最低学历", width = 15, dicCode = "education")
	@Dict(dicCode = "education")
    @ApiModelProperty(value = "最低学历")
    private java.lang.String minEducation;
	/**薪资范围*/
	@Excel(name = "薪资范围", width = 15)
    @ApiModelProperty(value = "薪资范围")
    private java.lang.String salaryLow;
	/**薪资范围*/
	@Excel(name = "薪资范围", width = 15)
    @ApiModelProperty(value = "薪资范围")
    private java.lang.String salaryUp;
	/**薪资月份*/
	@Excel(name = "薪资月份", width = 15)
    @ApiModelProperty(value = "薪资月份")
    private java.lang.Integer salaryMonth;
	/**薪资范围*/
	@Excel(name = "薪资范围", width = 15)
    @ApiModelProperty(value = "薪资范围")
    private java.lang.String salary;
	/**薪资单位，兼职，元/时，元/天，元/周，元/月*/
	@Excel(name = "薪资单位，兼职，元/时，元/天，元/周，元/月", width = 15)
    @ApiModelProperty(value = "薪资单位，兼职，元/时，元/天，元/周，元/月")
    private java.lang.String unit;
	/**兼职，薪资单价*/
	@Excel(name = "兼职，薪资单价", width = 15)
    @ApiModelProperty(value = "兼职，薪资单价")
    private java.math.BigDecimal unitMoney;
	/**奖金绩效*/
	@Excel(name = "奖金绩效", width = 15)
    @ApiModelProperty(value = "奖金绩效")
    private java.lang.String bonus;
	/**结算方式，兼职，日结、周结、月结、完工结*/
	@Excel(name = "结算方式，兼职，日结、周结、月结、完工结", width = 15)
    @ApiModelProperty(value = "结算方式，兼职，日结、周结、月结、完工结")
    private java.lang.Integer settlementType;
	/**招聘人数*/
	@Excel(name = "招聘人数", width = 15)
    @ApiModelProperty(value = "招聘人数")
    private java.lang.Integer recruitsNumber;
	/**兼职工作日*/
	@Excel(name = "兼职工作日", width = 15)
    @ApiModelProperty(value = "兼职工作日")
    private java.lang.String partDate;
	/**兼职时间*/
	@Excel(name = "兼职时间", width = 15)
    @ApiModelProperty(value = "兼职时间")
    private java.lang.String partTime;
	/**联系电话*/
	@Excel(name = "联系电话", width = 15)
    @ApiModelProperty(value = "联系电话")
    private java.lang.String phone;
	/**技能要求*/
	@Excel(name = "技能要求", width = 15)
    @ApiModelProperty(value = "技能要求")
    private java.lang.String skill;
	/**开始日期*/
	@Excel(name = "开始日期", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "开始日期")
    private java.util.Date startDate;
	/**结束日期*/
	@Excel(name = "结束日期", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "结束日期")
    private java.util.Date endDate;
	/**工作天数*/
	@Excel(name = "工作天数", width = 15)
    @ApiModelProperty(value = "工作天数")
    private java.lang.Integer workDays;
	/**共享人数*/
	@Excel(name = "共享人数", width = 15)
    @ApiModelProperty(value = "共享人数")
    private java.lang.Integer shareNumber;
	/**分享佣金*/
	@Excel(name = "分享佣金", width = 15)
    @ApiModelProperty(value = "分享佣金")
    private java.math.BigDecimal shareMoney;
	/**浏览数量*/
	@Excel(name = "浏览数量", width = 15)
    @ApiModelProperty(value = "浏览数量")
    private java.lang.Integer browseNumber;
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
	/**状态*/
	@Excel(name = "状态", width = 15)
    @ApiModelProperty(value = "状态")
    private java.lang.String status;

    @TableField(exist = false)
    private String memberName;
    @TableField(exist = false)
    private String memberAvatar;
    @TableField(exist = false)
    private String memberPostName;
    @TableField(exist = false)
    private String companyName;
    @TableField(exist = false)
    private String companyStaffSize;
    @TableField(exist = false)
    private String industryName;
    @TableField(exist = false)
    private String companyLogo;
    @TableField(exist = false)
    private String companyNature;
    @TableField(exist = false)
    private boolean ifApply;//是否投递
    @TableField(exist = false)
    private boolean ifCollect;//是否收藏
    @TableField(exist = false)
    private double distance;//距离

    @TableField(exist = false)
    private String keyword;
    //类型：1-最新发布，2-热门职位，3-高薪优选，4-兼职,5-附近热门职位
    @TableField(exist = false)
    private Integer type;
    //行业id
    @TableField(exist = false)
    private Long industryId;
    //企业性质
    @TableField(exist = false)
    private String nature;

}
