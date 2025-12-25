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
import org.jeecg.modules.job.ums.entity.UmsChatHistory;
import org.jeecg.modules.job.ums.service.IUmsChatHistoryService;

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
 * @Description: 聊天记录
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Api(tags="聊天记录")
@RestController
@RequestMapping("/ums/umsChatHistory")
@Slf4j
public class UmsChatHistoryController extends JeecgController<UmsChatHistory, IUmsChatHistoryService> {
	@Autowired
	private IUmsChatHistoryService umsChatHistoryService;
	
	/**
	 * 分页列表查询
	 *
	 * @param umsChatHistory
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "聊天记录-分页列表查询")
	@ApiOperation(value="聊天记录-分页列表查询", notes="聊天记录-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<UmsChatHistory>> queryPageList(UmsChatHistory umsChatHistory,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<UmsChatHistory> queryWrapper = QueryGenerator.initQueryWrapper(umsChatHistory, req.getParameterMap());
		Page<UmsChatHistory> page = new Page<UmsChatHistory>(pageNo, pageSize);
		IPage<UmsChatHistory> pageList = umsChatHistoryService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param umsChatHistory
	 * @return
	 */
	@AutoLog(value = "聊天记录-添加")
	@ApiOperation(value="聊天记录-添加", notes="聊天记录-添加")
	//@RequiresPermissions("org.jeecg.modules.job:ums_chat_history:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody UmsChatHistory umsChatHistory) {
		umsChatHistoryService.save(umsChatHistory);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param umsChatHistory
	 * @return
	 */
	@AutoLog(value = "聊天记录-编辑")
	@ApiOperation(value="聊天记录-编辑", notes="聊天记录-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:ums_chat_history:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody UmsChatHistory umsChatHistory) {
		umsChatHistoryService.updateById(umsChatHistory);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "聊天记录-通过id删除")
	@ApiOperation(value="聊天记录-通过id删除", notes="聊天记录-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_chat_history:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		umsChatHistoryService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "聊天记录-批量删除")
	@ApiOperation(value="聊天记录-批量删除", notes="聊天记录-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_chat_history:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.umsChatHistoryService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "聊天记录-通过id查询")
	@ApiOperation(value="聊天记录-通过id查询", notes="聊天记录-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<UmsChatHistory> queryById(@RequestParam(name="id",required=true) String id) {
		UmsChatHistory umsChatHistory = umsChatHistoryService.getById(id);
		if(umsChatHistory==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(umsChatHistory);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param umsChatHistory
    */
    //@RequiresPermissions("org.jeecg.modules.job:ums_chat_history:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, UmsChatHistory umsChatHistory) {
        return super.exportXls(request, umsChatHistory, UmsChatHistory.class, "聊天记录");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("ums_chat_history:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, UmsChatHistory.class);
    }

}
