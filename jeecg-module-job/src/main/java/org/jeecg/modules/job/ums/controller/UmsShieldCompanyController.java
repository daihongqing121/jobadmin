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
import org.jeecg.modules.job.ums.entity.UmsShieldCompany;
import org.jeecg.modules.job.ums.service.IUmsShieldCompanyService;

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
 * @Description: 屏蔽公司
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Api(tags="屏蔽公司")
@RestController
@RequestMapping("/ums/umsShieldCompany")
@Slf4j
public class UmsShieldCompanyController extends JeecgController<UmsShieldCompany, IUmsShieldCompanyService> {
	@Autowired
	private IUmsShieldCompanyService umsShieldCompanyService;
	
	/**
	 * 分页列表查询
	 *
	 * @param umsShieldCompany
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "屏蔽公司-分页列表查询")
	@ApiOperation(value="屏蔽公司-分页列表查询", notes="屏蔽公司-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<UmsShieldCompany>> queryPageList(UmsShieldCompany umsShieldCompany,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<UmsShieldCompany> queryWrapper = QueryGenerator.initQueryWrapper(umsShieldCompany, req.getParameterMap());
		Page<UmsShieldCompany> page = new Page<UmsShieldCompany>(pageNo, pageSize);
		IPage<UmsShieldCompany> pageList = umsShieldCompanyService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param umsShieldCompany
	 * @return
	 */
	@AutoLog(value = "屏蔽公司-添加")
	@ApiOperation(value="屏蔽公司-添加", notes="屏蔽公司-添加")
	//@RequiresPermissions("org.jeecg.modules.job:ums_shield_company:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody UmsShieldCompany umsShieldCompany) {
		umsShieldCompanyService.save(umsShieldCompany);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param umsShieldCompany
	 * @return
	 */
	@AutoLog(value = "屏蔽公司-编辑")
	@ApiOperation(value="屏蔽公司-编辑", notes="屏蔽公司-编辑")
	//@RequiresPermissions("org.jeecg.modules.job:ums_shield_company:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody UmsShieldCompany umsShieldCompany) {
		umsShieldCompanyService.updateById(umsShieldCompany);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "屏蔽公司-通过id删除")
	@ApiOperation(value="屏蔽公司-通过id删除", notes="屏蔽公司-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_shield_company:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		umsShieldCompanyService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "屏蔽公司-批量删除")
	@ApiOperation(value="屏蔽公司-批量删除", notes="屏蔽公司-批量删除")
	//@RequiresPermissions("org.jeecg.modules.job:ums_shield_company:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.umsShieldCompanyService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "屏蔽公司-通过id查询")
	@ApiOperation(value="屏蔽公司-通过id查询", notes="屏蔽公司-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<UmsShieldCompany> queryById(@RequestParam(name="id",required=true) String id) {
		UmsShieldCompany umsShieldCompany = umsShieldCompanyService.getById(id);
		if(umsShieldCompany==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(umsShieldCompany);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param umsShieldCompany
    */
    //@RequiresPermissions("org.jeecg.modules.job:ums_shield_company:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, UmsShieldCompany umsShieldCompany) {
        return super.exportXls(request, umsShieldCompany, UmsShieldCompany.class, "屏蔽公司");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("ums_shield_company:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, UmsShieldCompany.class);
    }

}
