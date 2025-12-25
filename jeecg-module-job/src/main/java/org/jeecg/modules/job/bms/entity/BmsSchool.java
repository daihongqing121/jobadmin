package org.jeecg.modules.job.bms.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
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
 * @Description: 学校信息
 * @Author: jeecg-boot
 * @Date:   2022-10-27
 * @Version: V1.0
 */
@Data
@TableName("bms_school")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="bms_school对象", description="学校信息")
public class BmsSchool implements Serializable {
    private static final long serialVersionUID = 1L;

	/**ID*/
	@TableId(type = IdType.ASSIGN_ID)
    @ApiModelProperty(value = "ID")
    private java.lang.String id;
	/**学校编号*/
	@Excel(name = "学校编号", width = 15)
    @ApiModelProperty(value = "学校编号")
    private java.lang.String cid;
	/**学校名称*/
	@Excel(name = "学校名称", width = 15)
    @ApiModelProperty(value = "学校名称")
    private java.lang.String name;
	/**学校层次*/
	@Excel(name = "学校层次", width = 15)
    @ApiModelProperty(value = "学校层次")
    private java.lang.String level;
	/**所在省份*/
	@Excel(name = "所在省份", width = 15)
    @ApiModelProperty(value = "所在省份")
    private java.lang.String location;
	/**城市*/
	@Excel(name = "城市", width = 15)
    @ApiModelProperty(value = "城市")
    private java.lang.String city;
	/**是否211*/
	@Excel(name = "是否211", width = 15)
    @ApiModelProperty(value = "是否211")
    private java.lang.Integer is211;
	/**是否985*/
	@Excel(name = "是否985", width = 15)
    @ApiModelProperty(value = "是否985")
    private java.lang.Integer is985;
	/**是否双一流*/
	@Excel(name = "是否双一流", width = 15)
    @ApiModelProperty(value = "是否双一流")
    private java.lang.Integer isDoubleA;
	/**分类编号*/
	@Excel(name = "分类编号", width = 15)
    @ApiModelProperty(value = "分类编号")
    private java.lang.String typeId;
	/**图标*/
	@Excel(name = "图标", width = 15)
    @ApiModelProperty(value = "图标")
    private java.lang.String img;
	/**排名*/
	@Excel(name = "排名", width = 15)
    @ApiModelProperty(value = "排名")
    private java.lang.String rank;
	/**招生办官网https://www.baokaodaxue.com/bkdx/Second_Cyclopedia/getList?keyword=&dq=&fw=&zd=&bz=&page=1&pagesize=10000*/
	@Excel(name = "招生办官网https://www.baokaodaxue.com/bkdx/Second_Cyclopedia/getList?keyword=&dq=&fw=&zd=&bz=&page=1&pagesize=10000", width = 15)
    @ApiModelProperty(value = "招生办官网https://www.baokaodaxue.com/bkdx/Second_Cyclopedia/getList?keyword=&dq=&fw=&zd=&bz=&page=1&pagesize=10000")
    private java.lang.String site;
	/**状态*/
	@Excel(name = "状态", width = 15, dicCode = "status")
	@Dict(dicCode = "status")
    @ApiModelProperty(value = "状态")
    private java.lang.Integer status;
	/**创建人*/
    @ApiModelProperty(value = "创建人")
    private java.lang.String createBy;
	/**创建时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间")
    private java.util.Date createTime;
	/**修改人*/
    @ApiModelProperty(value = "修改人")
    private java.lang.String updateBy;
	/**修改时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "修改时间")
    private java.util.Date updateTime;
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
