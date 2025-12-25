package org.jeecg.modules.job.rms.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.job.rms.entity.RmsCompany;
import org.jeecg.modules.job.rms.service.IRmsCompanyService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.jeecg.common.aspect.annotation.AutoLog;

 /**
 * @Description: 公司列表
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Api(tags="公司列表")
@RestController
@RequestMapping("/rms/rmsCompany")
@Slf4j
public class RmsCompanyController extends JeecgController<RmsCompany, IRmsCompanyService> {
	@Autowired
	private IRmsCompanyService rmsCompanyService;
	
	/**
	 * 分页列表查询
	 *
	 * @param rmsCompany
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "公司列表-分页列表查询")
	@ApiOperation(value="公司列表-分页列表查询", notes="公司列表-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<RmsCompany>> queryPageList(RmsCompany rmsCompany,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<RmsCompany> queryWrapper = QueryGenerator.initQueryWrapper(rmsCompany, req.getParameterMap());
		Page<RmsCompany> page = new Page<RmsCompany>(pageNo, pageSize);
		IPage<RmsCompany> pageList = rmsCompanyService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param rmsCompany
	 * @return
	 */
	@AutoLog(value = "公司列表-添加")
	@ApiOperation(value="公司列表-添加", notes="公司列表-添加")
	//@RequiresPermissions("org.jeecg.modules.job:rms_company:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody RmsCompany rmsCompany) {
		rmsCompanyService.save(rmsCompany);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param rmsCompany
	 * @return
	 */
	@AutoLog(value = "公司列表-编辑")
	@ApiOperation(value="公司列表-编辑", notes="公司列表-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:rms_company:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody RmsCompany rmsCompany) {
		rmsCompanyService.updateById(rmsCompany);
		return Result.OK("编辑成功!");
	}

	 /**
	  *  修改审核状态
	  *
	  * @param rmsCompany
	  * @return
	  */
	 @AutoLog(value = "公司认证-审核操作")
	 @ApiOperation(value="公司认证-审核操作", notes="公司认证-审核操作")
	 @RequestMapping(value = "/updateStatus", method = {RequestMethod.PUT,RequestMethod.POST})
	 public Result<String> updateStatus(@RequestBody RmsCompany rmsCompany) {
		 rmsCompanyService.updateById(rmsCompany);
		 return Result.OK("编辑成功!");
	 }

	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "公司列表-通过id删除")
	@ApiOperation(value="公司列表-通过id删除", notes="公司列表-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:rms_company:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		rmsCompanyService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "公司列表-批量删除")
	@ApiOperation(value="公司列表-批量删除", notes="公司列表-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:rms_company:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.rmsCompanyService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "公司列表-通过id查询")
	@ApiOperation(value="公司列表-通过id查询", notes="公司列表-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<RmsCompany> queryById(@RequestParam(name="id",required=true) String id) {
		RmsCompany rmsCompany = rmsCompanyService.getById(id);
		if(rmsCompany==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(rmsCompany);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param rmsCompany
    */
    //@RequiresPermissions("org.jeecg.modules.job:rms_company:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, RmsCompany rmsCompany) {
        return super.exportXls(request, rmsCompany, RmsCompany.class, "公司列表");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("rms_company:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, RmsCompany.class);
    }

}
