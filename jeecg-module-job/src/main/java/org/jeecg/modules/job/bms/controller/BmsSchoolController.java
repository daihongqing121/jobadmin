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
import org.jeecg.modules.job.bms.entity.BmsSchool;
import org.jeecg.modules.job.bms.service.IBmsSchoolService;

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
 * @Description: 学校信息
 * @Author: jeecg-boot
 * @Date:   2022-10-27
 * @Version: V1.0
 */
@Api(tags="学校信息")
@RestController
@RequestMapping("/bms/bmsSchool")
@Slf4j
public class BmsSchoolController extends JeecgController<BmsSchool, IBmsSchoolService> {
	@Autowired
	private IBmsSchoolService bmsSchoolService;
	
	/**
	 * 分页列表查询
	 *
	 * @param bmsSchool
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "学校信息-分页列表查询")
	@ApiOperation(value="学校信息-分页列表查询", notes="学校信息-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<BmsSchool>> queryPageList(BmsSchool bmsSchool,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<BmsSchool> queryWrapper = QueryGenerator.initQueryWrapper(bmsSchool, req.getParameterMap());
		Page<BmsSchool> page = new Page<BmsSchool>(pageNo, pageSize);
		IPage<BmsSchool> pageList = bmsSchoolService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param bmsSchool
	 * @return
	 */
	@AutoLog(value = "学校信息-添加")
	@ApiOperation(value="学校信息-添加", notes="学校信息-添加")
	//@RequiresPermissions("org.jeecg.modules.job:bms_school:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody BmsSchool bmsSchool) {
		bmsSchoolService.save(bmsSchool);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param bmsSchool
	 * @return
	 */
	@AutoLog(value = "学校信息-编辑")
	@ApiOperation(value="学校信息-编辑", notes="学校信息-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:bms_school:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody BmsSchool bmsSchool) {
		bmsSchoolService.updateById(bmsSchool);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "学校信息-通过id删除")
	@ApiOperation(value="学校信息-通过id删除", notes="学校信息-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:bms_school:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		bmsSchoolService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "学校信息-批量删除")
	@ApiOperation(value="学校信息-批量删除", notes="学校信息-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:bms_school:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.bmsSchoolService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "学校信息-通过id查询")
	@ApiOperation(value="学校信息-通过id查询", notes="学校信息-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<BmsSchool> queryById(@RequestParam(name="id",required=true) String id) {
		BmsSchool bmsSchool = bmsSchoolService.getById(id);
		if(bmsSchool==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(bmsSchool);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param bmsSchool
    */
    //@RequiresPermissions("org.jeecg.modules.job:bms_school:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, BmsSchool bmsSchool) {
        return super.exportXls(request, bmsSchool, BmsSchool.class, "学校信息");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("bms_school:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, BmsSchool.class);
    }

}
