package org.jeecg.modules.job.bms.controller;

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
import org.jeecg.modules.job.bms.entity.BmsWelfare;
import org.jeecg.modules.job.bms.service.IBmsWelfareService;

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
 * @Description: 公司福利
 * @Author: jeecg-boot
 * @Date:   2022-10-27
 * @Version: V1.0
 */
@Api(tags="公司福利")
@RestController
@RequestMapping("/bms/bmsWelfare")
@Slf4j
public class BmsWelfareController extends JeecgController<BmsWelfare, IBmsWelfareService> {
	@Autowired
	private IBmsWelfareService bmsWelfareService;
	
	/**
	 * 分页列表查询
	 *
	 * @param bmsWelfare
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "公司福利-分页列表查询")
	@ApiOperation(value="公司福利-分页列表查询", notes="公司福利-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<BmsWelfare>> queryPageList(BmsWelfare bmsWelfare,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<BmsWelfare> queryWrapper = QueryGenerator.initQueryWrapper(bmsWelfare, req.getParameterMap());
		Page<BmsWelfare> page = new Page<BmsWelfare>(pageNo, pageSize);
		IPage<BmsWelfare> pageList = bmsWelfareService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param bmsWelfare
	 * @return
	 */
	@AutoLog(value = "公司福利-添加")
	@ApiOperation(value="公司福利-添加", notes="公司福利-添加")
	//@RequiresPermissions("org.jeecg.modules.job:bms_welfare:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody BmsWelfare bmsWelfare) {
		bmsWelfareService.save(bmsWelfare);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param bmsWelfare
	 * @return
	 */
	@AutoLog(value = "公司福利-编辑")
	@ApiOperation(value="公司福利-编辑", notes="公司福利-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:bms_welfare:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody BmsWelfare bmsWelfare) {
		bmsWelfareService.updateById(bmsWelfare);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "公司福利-通过id删除")
	@ApiOperation(value="公司福利-通过id删除", notes="公司福利-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:bms_welfare:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		bmsWelfareService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "公司福利-批量删除")
	@ApiOperation(value="公司福利-批量删除", notes="公司福利-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:bms_welfare:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.bmsWelfareService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "公司福利-通过id查询")
	@ApiOperation(value="公司福利-通过id查询", notes="公司福利-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<BmsWelfare> queryById(@RequestParam(name="id",required=true) String id) {
		BmsWelfare bmsWelfare = bmsWelfareService.getById(id);
		if(bmsWelfare==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(bmsWelfare);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param bmsWelfare
    */
    //@RequiresPermissions("org.jeecg.modules.job:bms_welfare:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, BmsWelfare bmsWelfare) {
        return super.exportXls(request, bmsWelfare, BmsWelfare.class, "公司福利");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("bms_welfare:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, BmsWelfare.class);
    }

}
