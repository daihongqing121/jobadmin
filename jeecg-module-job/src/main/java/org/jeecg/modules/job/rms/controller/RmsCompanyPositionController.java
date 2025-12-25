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
import org.jeecg.modules.job.rms.entity.RmsCompanyPosition;
import org.jeecg.modules.job.rms.service.IRmsCompanyPositionService;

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
 * @Description: 岗位列表
 * @Author: jeecg-boot
 * @Date:   2022-12-21
 * @Version: V1.0
 */
@Api(tags="岗位列表")
@RestController
@RequestMapping("/rms/rmsCompanyPosition")
@Slf4j
public class RmsCompanyPositionController extends JeecgController<RmsCompanyPosition, IRmsCompanyPositionService> {
	@Autowired
	private IRmsCompanyPositionService rmsCompanyPositionService;
	
	/**
	 * 分页列表查询
	 *
	 * @param rmsCompanyPosition
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "岗位列表-分页列表查询")
	@ApiOperation(value="岗位列表-分页列表查询", notes="岗位列表-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<RmsCompanyPosition>> queryPageList(RmsCompanyPosition rmsCompanyPosition,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<RmsCompanyPosition> queryWrapper = QueryGenerator.initQueryWrapper(rmsCompanyPosition, req.getParameterMap());
		Page<RmsCompanyPosition> page = new Page<RmsCompanyPosition>(pageNo, pageSize);
		IPage<RmsCompanyPosition> pageList = rmsCompanyPositionService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param rmsCompanyPosition
	 * @return
	 */
	@AutoLog(value = "岗位列表-添加")
	@ApiOperation(value="岗位列表-添加", notes="岗位列表-添加")
	//@RequiresPermissions("org.jeecg.modules.job:rms_company_position:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody RmsCompanyPosition rmsCompanyPosition) {
		rmsCompanyPositionService.save(rmsCompanyPosition);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param rmsCompanyPosition
	 * @return
	 */
	@AutoLog(value = "岗位列表-编辑")
	@ApiOperation(value="岗位列表-编辑", notes="岗位列表-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:rms_company_position:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody RmsCompanyPosition rmsCompanyPosition) {
		rmsCompanyPositionService.updateById(rmsCompanyPosition);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "岗位列表-通过id删除")
	@ApiOperation(value="岗位列表-通过id删除", notes="岗位列表-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:rms_company_position:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		rmsCompanyPositionService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "岗位列表-批量删除")
	@ApiOperation(value="岗位列表-批量删除", notes="岗位列表-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:rms_company_position:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.rmsCompanyPositionService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "岗位列表-通过id查询")
	@ApiOperation(value="岗位列表-通过id查询", notes="岗位列表-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<RmsCompanyPosition> queryById(@RequestParam(name="id",required=true) String id) {
		RmsCompanyPosition rmsCompanyPosition = rmsCompanyPositionService.getById(id);
		if(rmsCompanyPosition==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(rmsCompanyPosition);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param rmsCompanyPosition
    */
    //@RequiresPermissions("org.jeecg.modules.job:rms_company_position:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, RmsCompanyPosition rmsCompanyPosition) {
        return super.exportXls(request, rmsCompanyPosition, RmsCompanyPosition.class, "岗位列表");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("rms_company_position:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, RmsCompanyPosition.class);
    }

}
