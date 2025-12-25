package org.jeecg.modules.job.sub.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.vo.LoginUser;
import org.apache.shiro.SecurityUtils;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.job.sub.entity.SubSelect;
import org.jeecg.modules.job.sub.entity.SubAnswer;
import org.jeecg.modules.job.sub.entity.SubTitle;
import org.jeecg.modules.job.sub.vo.SubTitlePage;
import org.jeecg.modules.job.sub.service.ISubTitleService;
import org.jeecg.modules.job.sub.service.ISubSelectService;
import org.jeecg.modules.job.sub.service.ISubAnswerService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.jeecg.common.aspect.annotation.AutoLog;

 /**
 * @Description: 题目信息
 * @Author: jeecg-boot
 * @Date:   2022-10-04
 * @Version: V1.0
 */
@Api(tags="题目信息")
@RestController
@RequestMapping("/sub/subTitle")
@Slf4j
public class SubTitleController {
	@Autowired
	private ISubTitleService subTitleService;
	@Autowired
	private ISubSelectService subSelectService;
	@Autowired
	private ISubAnswerService subAnswerService;
	
	/**
	 * 分页列表查询
	 *
	 * @param subTitle
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "题目信息-分页列表查询")
	@ApiOperation(value="题目信息-分页列表查询", notes="题目信息-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<SubTitle>> queryPageList(SubTitle subTitle,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<SubTitle> queryWrapper = QueryGenerator.initQueryWrapper(subTitle, req.getParameterMap());
		Page<SubTitle> page = new Page<SubTitle>(pageNo, pageSize);
		IPage<SubTitle> pageList = subTitleService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param subTitlePage
	 * @return
	 */
	@AutoLog(value = "题目信息-添加")
	@ApiOperation(value="题目信息-添加", notes="题目信息-添加")
    //@RequiresPermissions("org.jeecg.modules.demo:sub_title:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody SubTitlePage subTitlePage) {
		SubTitle subTitle = new SubTitle();
		BeanUtils.copyProperties(subTitlePage, subTitle);
		subTitleService.saveMain(subTitle, subTitlePage.getSubSelectList(),subTitlePage.getSubAnswerList());
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param subTitlePage
	 * @return
	 */
	@AutoLog(value = "题目信息-编辑")
	@ApiOperation(value="题目信息-编辑", notes="题目信息-编辑")
    //@RequiresPermissions("org.jeecg.modules.demo:sub_title:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody SubTitlePage subTitlePage) {
		SubTitle subTitle = new SubTitle();
		BeanUtils.copyProperties(subTitlePage, subTitle);
		SubTitle subTitleEntity = subTitleService.getById(subTitle.getId());
		if(subTitleEntity==null) {
			return Result.error("未找到对应数据");
		}
		subTitleService.updateMain(subTitle, subTitlePage.getSubSelectList(),subTitlePage.getSubAnswerList());
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "题目信息-通过id删除")
	@ApiOperation(value="题目信息-通过id删除", notes="题目信息-通过id删除")
    //@RequiresPermissions("org.jeecg.modules.demo:sub_title:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		subTitleService.delMain(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "题目信息-批量删除")
	@ApiOperation(value="题目信息-批量删除", notes="题目信息-批量删除")
    //@RequiresPermissions("org.jeecg.modules.demo:sub_title:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.subTitleService.delBatchMain(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "题目信息-通过id查询")
	@ApiOperation(value="题目信息-通过id查询", notes="题目信息-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<SubTitle> queryById(@RequestParam(name="id",required=true) String id) {
		SubTitle subTitle = subTitleService.getById(id);
		if(subTitle==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(subTitle);

	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "题目选项通过主表ID查询")
	@ApiOperation(value="题目选项主表ID查询", notes="题目选项-通主表ID查询")
	@GetMapping(value = "/querySubSelectByMainId")
	public Result<List<SubSelect>> querySubSelectListByMainId(@RequestParam(name="id",required=true) String id) {
		List<SubSelect> subSelectList = subSelectService.selectByMainId(id);
		return Result.OK(subSelectList);
	}
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "题目答案通过主表ID查询")
	@ApiOperation(value="题目答案主表ID查询", notes="题目答案-通主表ID查询")
	@GetMapping(value = "/querySubAnswerByMainId")
	public Result<List<SubAnswer>> querySubAnswerListByMainId(@RequestParam(name="id",required=true) String id) {
		List<SubAnswer> subAnswerList = subAnswerService.selectByMainId(id);
		return Result.OK(subAnswerList);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param subTitle
    */
    //@RequiresPermissions("org.jeecg.modules.demo:sub_title:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SubTitle subTitle) {
      // Step.1 组装查询条件查询数据
      QueryWrapper<SubTitle> queryWrapper = QueryGenerator.initQueryWrapper(subTitle, request.getParameterMap());
      LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();

      //配置选中数据查询条件
      String selections = request.getParameter("selections");
      if(oConvertUtils.isNotEmpty(selections)) {
         List<String> selectionList = Arrays.asList(selections.split(","));
         queryWrapper.in("id",selectionList);
      }
      //Step.2 获取导出数据
      List<SubTitle> subTitleList = subTitleService.list(queryWrapper);

      // Step.3 组装pageList
      List<SubTitlePage> pageList = new ArrayList<SubTitlePage>();
      for (SubTitle main : subTitleList) {
          SubTitlePage vo = new SubTitlePage();
          BeanUtils.copyProperties(main, vo);
          List<SubSelect> subSelectList = subSelectService.selectByMainId(main.getId());
          vo.setSubSelectList(subSelectList);
          List<SubAnswer> subAnswerList = subAnswerService.selectByMainId(main.getId());
          vo.setSubAnswerList(subAnswerList);
          pageList.add(vo);
      }

      // Step.4 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      mv.addObject(NormalExcelConstants.FILE_NAME, "题目信息列表");
      mv.addObject(NormalExcelConstants.CLASS, SubTitlePage.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("题目信息数据", "导出人:"+sysUser.getRealname(), "题目信息"));
      mv.addObject(NormalExcelConstants.DATA_LIST, pageList);
      return mv;
    }

    /**
    * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("org.jeecg.modules.demo:sub_title:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
      MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
      Map<String, MultipartFile> fileMap = multipartRequest.getFileMap();
      for (Map.Entry<String, MultipartFile> entity : fileMap.entrySet()) {
          // 获取上传文件对象
          MultipartFile file = entity.getValue();
          ImportParams params = new ImportParams();
          params.setTitleRows(2);
          params.setHeadRows(1);
          params.setNeedSave(true);
          try {
              List<SubTitlePage> list = ExcelImportUtil.importExcel(file.getInputStream(), SubTitlePage.class, params);
              for (SubTitlePage page : list) {
                  SubTitle po = new SubTitle();
                  BeanUtils.copyProperties(page, po);
                  subTitleService.saveMain(po, page.getSubSelectList(),page.getSubAnswerList());
              }
              return Result.OK("文件导入成功！数据行数:" + list.size());
          } catch (Exception e) {
              log.error(e.getMessage(),e);
              return Result.error("文件导入失败:"+e.getMessage());
          } finally {
              try {
                  file.getInputStream().close();
              } catch (IOException e) {
                  e.printStackTrace();
              }
          }
      }
      return Result.OK("文件导入失败！");
    }

}
