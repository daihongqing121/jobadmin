package org.jeecg.modules.job.ums.controller;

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
import org.jeecg.modules.job.ums.entity.UmsApplyLog;
import org.jeecg.modules.job.ums.service.IUmsApplyLogService;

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
 * @Description: 应聘记录
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Api(tags="应聘记录")
@RestController
@RequestMapping("/ums/umsApplyLog")
@Slf4j
public class UmsApplyLogController extends JeecgController<UmsApplyLog, IUmsApplyLogService> {
	@Autowired
	private IUmsApplyLogService umsApplyLogService;
	
	/**
	 * 分页列表查询
	 *
	 * @param umsApplyLog
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "应聘记录-分页列表查询")
	@ApiOperation(value="应聘记录-分页列表查询", notes="应聘记录-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<UmsApplyLog>> queryPageList(UmsApplyLog umsApplyLog,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<UmsApplyLog> queryWrapper = QueryGenerator.initQueryWrapper(umsApplyLog, req.getParameterMap());
		Page<UmsApplyLog> page = new Page<UmsApplyLog>(pageNo, pageSize);
		IPage<UmsApplyLog> pageList = umsApplyLogService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param umsApplyLog
	 * @return
	 */
	@AutoLog(value = "应聘记录-添加")
	@ApiOperation(value="应聘记录-添加", notes="应聘记录-添加")
	//@RequiresPermissions("org.jeecg.modules.job:ums_apply_log:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody UmsApplyLog umsApplyLog) {
		umsApplyLogService.save(umsApplyLog);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param umsApplyLog
	 * @return
	 */
	@AutoLog(value = "应聘记录-编辑")
	@ApiOperation(value="应聘记录-编辑", notes="应聘记录-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:ums_apply_log:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody UmsApplyLog umsApplyLog) {
		umsApplyLogService.updateById(umsApplyLog);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "应聘记录-通过id删除")
	@ApiOperation(value="应聘记录-通过id删除", notes="应聘记录-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_apply_log:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		umsApplyLogService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "应聘记录-批量删除")
	@ApiOperation(value="应聘记录-批量删除", notes="应聘记录-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_apply_log:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.umsApplyLogService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "应聘记录-通过id查询")
	@ApiOperation(value="应聘记录-通过id查询", notes="应聘记录-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<UmsApplyLog> queryById(@RequestParam(name="id",required=true) String id) {
		UmsApplyLog umsApplyLog = umsApplyLogService.getById(id);
		if(umsApplyLog==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(umsApplyLog);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param umsApplyLog
    */
    //@RequiresPermissions("org.jeecg.modules.job:ums_apply_log:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, UmsApplyLog umsApplyLog) {
        return super.exportXls(request, umsApplyLog, UmsApplyLog.class, "应聘记录");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("ums_apply_log:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, UmsApplyLog.class);
    }

}
