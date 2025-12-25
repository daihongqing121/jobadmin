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
import org.jeecg.modules.job.ums.entity.UmsRobotLog;
import org.jeecg.modules.job.ums.service.IUmsRobotLogService;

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
 * @Description: 智能聊天
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Api(tags="智能聊天")
@RestController
@RequestMapping("/ums/umsRobotLog")
@Slf4j
public class UmsRobotLogController extends JeecgController<UmsRobotLog, IUmsRobotLogService> {
	@Autowired
	private IUmsRobotLogService umsRobotLogService;
	
	/**
	 * 分页列表查询
	 *
	 * @param umsRobotLog
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "智能聊天-分页列表查询")
	@ApiOperation(value="智能聊天-分页列表查询", notes="智能聊天-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<UmsRobotLog>> queryPageList(UmsRobotLog umsRobotLog,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<UmsRobotLog> queryWrapper = QueryGenerator.initQueryWrapper(umsRobotLog, req.getParameterMap());
		Page<UmsRobotLog> page = new Page<UmsRobotLog>(pageNo, pageSize);
		IPage<UmsRobotLog> pageList = umsRobotLogService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param umsRobotLog
	 * @return
	 */
	@AutoLog(value = "智能聊天-添加")
	@ApiOperation(value="智能聊天-添加", notes="智能聊天-添加")
	//@RequiresPermissions("org.jeecg.modules.job:ums_robot_log:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody UmsRobotLog umsRobotLog) {
		umsRobotLogService.save(umsRobotLog);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param umsRobotLog
	 * @return
	 */
	@AutoLog(value = "智能聊天-编辑")
	@ApiOperation(value="智能聊天-编辑", notes="智能聊天-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:ums_robot_log:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody UmsRobotLog umsRobotLog) {
		umsRobotLogService.updateById(umsRobotLog);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "智能聊天-通过id删除")
	@ApiOperation(value="智能聊天-通过id删除", notes="智能聊天-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_robot_log:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		umsRobotLogService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "智能聊天-批量删除")
	@ApiOperation(value="智能聊天-批量删除", notes="智能聊天-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_robot_log:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.umsRobotLogService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "智能聊天-通过id查询")
	@ApiOperation(value="智能聊天-通过id查询", notes="智能聊天-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<UmsRobotLog> queryById(@RequestParam(name="id",required=true) String id) {
		UmsRobotLog umsRobotLog = umsRobotLogService.getById(id);
		if(umsRobotLog==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(umsRobotLog);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param umsRobotLog
    */
    //@RequiresPermissions("org.jeecg.modules.job:ums_robot_log:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, UmsRobotLog umsRobotLog) {
        return super.exportXls(request, umsRobotLog, UmsRobotLog.class, "智能聊天");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("ums_robot_log:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, UmsRobotLog.class);
    }

}
