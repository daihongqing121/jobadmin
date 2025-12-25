package org.jeecg.modules.job.sub.entity;

import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 阶段答题记录
 * @Author: jeecg-boot
 * @Date:   2022-10-15
 * @Version: V1.0
 */
@Data
@TableName("sub_phase_records")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="sub_phase_records对象", description="阶段答题记录")
public class SubPhaseRecords implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键ID*/
	@TableId(type = IdType.ASSIGN_ID)
    @ApiModelProperty(value = "主键ID")
    private java.lang.String id;
	/**阶段标题*/
	@Excel(name = "阶段标题", width = 15)
    @ApiModelProperty(value = "阶段标题")
    private java.lang.String userId;
	/**阶段ID*/
	@Excel(name = "阶段ID", width = 15)
    @ApiModelProperty(value = "阶段ID")
    private java.lang.String phaseId;
	/**得到积分*/
	@Excel(name = "得到积分", width = 15)
    @ApiModelProperty(value = "得到积分")
    private java.lang.Integer integral;
	/**总积分*/
	@Excel(name = "总积分", width = 15)
    @ApiModelProperty(value = "总积分")
    private java.lang.Integer totalIntegral;
	/**题目数量*/
	@Excel(name = "题目数量", width = 15)
    @ApiModelProperty(value = "题目数量")
    private java.lang.Integer number;
	/**答对数量*/
	@Excel(name = "答对数量", width = 15)
    @ApiModelProperty(value = "答对数量")
    private java.lang.Integer rightNumber;
	/**答题用时*/
	@Excel(name = "答题用时", width = 15)
    @ApiModelProperty(value = "答题用时")
    private java.lang.String consumeTime;
	/**准确率*/
	@Excel(name = "准确率", width = 15)
    @ApiModelProperty(value = "准确率")
    private java.math.BigDecimal accuracyRate;
	/**排序*/
	@Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
    private java.lang.Integer sort;
	/**启用状态*/
	@Excel(name = "启用状态", width = 15)
    @ApiModelProperty(value = "启用状态")
    private java.lang.Integer status;
	/**创建人*/
    @ApiModelProperty(value = "创建人")
    private java.lang.String createBy;
	/**创建时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "创建时间")
    private java.util.Date createTime;
	/**修改人*/
    @ApiModelProperty(value = "修改人")
    private java.lang.String updateBy;
	/**修改时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "修改时间")
    private java.util.Date updateTime;
	/**所属部门编码*/
    @ApiModelProperty(value = "所属部门编码")
    private java.lang.String sysOrgCode;
	/**tenantId*/
	@Excel(name = "tenantId", width = 15)
    @ApiModelProperty(value = "tenantId")
    private java.lang.Integer tenantId;
}
