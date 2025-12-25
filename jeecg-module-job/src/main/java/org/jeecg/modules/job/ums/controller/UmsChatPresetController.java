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
import org.jeecg.modules.job.ums.entity.UmsChatPreset;
import org.jeecg.modules.job.ums.service.IUmsChatPresetService;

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
 * @Description: 预设对话
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Api(tags="预设对话")
@RestController
@RequestMapping("/ums/umsChatPreset")
@Slf4j
public class UmsChatPresetController extends JeecgController<UmsChatPreset, IUmsChatPresetService> {
	@Autowired
	private IUmsChatPresetService umsChatPresetService;
	
	/**
	 * 分页列表查询
	 *
	 * @param umsChatPreset
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "预设对话-分页列表查询")
	@ApiOperation(value="预设对话-分页列表查询", notes="预设对话-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<UmsChatPreset>> queryPageList(UmsChatPreset umsChatPreset,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<UmsChatPreset> queryWrapper = QueryGenerator.initQueryWrapper(umsChatPreset, req.getParameterMap());
		Page<UmsChatPreset> page = new Page<UmsChatPreset>(pageNo, pageSize);
		IPage<UmsChatPreset> pageList = umsChatPresetService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param umsChatPreset
	 * @return
	 */
	@AutoLog(value = "预设对话-添加")
	@ApiOperation(value="预设对话-添加", notes="预设对话-添加")
	//@RequiresPermissions("org.jeecg.modules.job:ums_chat_preset:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody UmsChatPreset umsChatPreset) {
		umsChatPresetService.save(umsChatPreset);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param umsChatPreset
	 * @return
	 */
	@AutoLog(value = "预设对话-编辑")
	@ApiOperation(value="预设对话-编辑", notes="预设对话-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:ums_chat_preset:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody UmsChatPreset umsChatPreset) {
		umsChatPresetService.updateById(umsChatPreset);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "预设对话-通过id删除")
	@ApiOperation(value="预设对话-通过id删除", notes="预设对话-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_chat_preset:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		umsChatPresetService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "预设对话-批量删除")
	@ApiOperation(value="预设对话-批量删除", notes="预设对话-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_chat_preset:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.umsChatPresetService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "预设对话-通过id查询")
	@ApiOperation(value="预设对话-通过id查询", notes="预设对话-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<UmsChatPreset> queryById(@RequestParam(name="id",required=true) String id) {
		UmsChatPreset umsChatPreset = umsChatPresetService.getById(id);
		if(umsChatPreset==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(umsChatPreset);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param umsChatPreset
    */
    //@RequiresPermissions("org.jeecg.modules.job:ums_chat_preset:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, UmsChatPreset umsChatPreset) {
        return super.exportXls(request, umsChatPreset, UmsChatPreset.class, "预设对话");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("ums_chat_preset:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, UmsChatPreset.class);
    }

}
