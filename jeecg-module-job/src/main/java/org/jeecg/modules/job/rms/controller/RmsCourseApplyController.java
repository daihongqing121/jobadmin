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
import org.jeecg.modules.job.rms.entity.RmsCourseApply;
import org.jeecg.modules.job.rms.service.IRmsCourseApplyService;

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
 * @Description: 课程报名
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Api(tags="课程报名")
@RestController
@RequestMapping("/rms/rmsCourseApply")
@Slf4j
public class RmsCourseApplyController extends JeecgController<RmsCourseApply, IRmsCourseApplyService> {
	@Autowired
	private IRmsCourseApplyService rmsCourseApplyService;
	
	/**
	 * 分页列表查询
	 *
	 * @param rmsCourseApply
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "课程报名-分页列表查询")
	@ApiOperation(value="课程报名-分页列表查询", notes="课程报名-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<RmsCourseApply>> queryPageList(RmsCourseApply rmsCourseApply,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<RmsCourseApply> queryWrapper = QueryGenerator.initQueryWrapper(rmsCourseApply, req.getParameterMap());
		Page<RmsCourseApply> page = new Page<RmsCourseApply>(pageNo, pageSize);
		IPage<RmsCourseApply> pageList = rmsCourseApplyService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param rmsCourseApply
	 * @return
	 */
	@AutoLog(value = "课程报名-添加")
	@ApiOperation(value="课程报名-添加", notes="课程报名-添加")
	//@RequiresPermissions("org.jeecg.modules.job:rms_course_apply:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody RmsCourseApply rmsCourseApply) {
		rmsCourseApplyService.save(rmsCourseApply);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param rmsCourseApply
	 * @return
	 */
	@AutoLog(value = "课程报名-编辑")
	@ApiOperation(value="课程报名-编辑", notes="课程报名-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:rms_course_apply:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody RmsCourseApply rmsCourseApply) {
		rmsCourseApplyService.updateById(rmsCourseApply);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "课程报名-通过id删除")
	@ApiOperation(value="课程报名-通过id删除", notes="课程报名-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:rms_course_apply:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		rmsCourseApplyService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "课程报名-批量删除")
	@ApiOperation(value="课程报名-批量删除", notes="课程报名-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:rms_course_apply:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.rmsCourseApplyService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "课程报名-通过id查询")
	@ApiOperation(value="课程报名-通过id查询", notes="课程报名-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<RmsCourseApply> queryById(@RequestParam(name="id",required=true) String id) {
		RmsCourseApply rmsCourseApply = rmsCourseApplyService.getById(id);
		if(rmsCourseApply==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(rmsCourseApply);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param rmsCourseApply
    */
    //@RequiresPermissions("org.jeecg.modules.job:rms_course_apply:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, RmsCourseApply rmsCourseApply) {
        return super.exportXls(request, rmsCourseApply, RmsCourseApply.class, "课程报名");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("rms_course_apply:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, RmsCourseApply.class);
    }

}
