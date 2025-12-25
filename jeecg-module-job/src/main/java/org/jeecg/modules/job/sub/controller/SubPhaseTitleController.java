package org.jeecg.modules.job.sub.controller;

import java.util.Arrays;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.job.sub.entity.SubPhaseTitle;
import org.jeecg.modules.job.sub.service.ISubPhaseTitleService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.jeecg.common.aspect.annotation.AutoLog;

 /**
 * @Description: 阶段题目关系
 * @Author: jeecg-boot
 * @Date:   2022-10-04
 * @Version: V1.0
 */
@Api(tags="阶段题目关系")
@RestController
@RequestMapping("/sub/subPhaseTitle")
@Slf4j
public class SubPhaseTitleController extends JeecgController<SubPhaseTitle, ISubPhaseTitleService> {
	@Autowired
	private ISubPhaseTitleService subPhaseTitleService;
	
	/**
	 * 分页列表查询
	 *
	 * @param subPhaseTitle
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "阶段题目关系-分页列表查询")
	@ApiOperation(value="阶段题目关系-分页列表查询", notes="阶段题目关系-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<SubPhaseTitle>> queryPageList(SubPhaseTitle subPhaseTitle,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<SubPhaseTitle> queryWrapper = QueryGenerator.initQueryWrapper(subPhaseTitle, req.getParameterMap());
		Page<SubPhaseTitle> page = new Page<SubPhaseTitle>(pageNo, pageSize);
		IPage<SubPhaseTitle> pageList = subPhaseTitleService.page(page, queryWrapper);
		return Result.OK(pageList);
	}


	 /**
	  * 根据阶段id查询列表
	  *
	  * @param subPhaseTitle
	  * @return
	  */
	 @ApiOperation(value="根据阶段id查询列表", notes="根据阶段id查询列表")
	 @GetMapping(value = "/listByPhaseId")
	 public Result<List<SubPhaseTitle>> listByPhaseId(SubPhaseTitle subPhaseTitle) {
		 List<SubPhaseTitle> list = subPhaseTitleService.getPhaseTitleList(subPhaseTitle);
		 return Result.OK(list);
	 }
	
	/**
	 *   添加
	 *
	 * @param subPhaseTitle
	 * @return
	 */
	@AutoLog(value = "阶段题目关系-添加")
	@ApiOperation(value="阶段题目关系-添加", notes="阶段题目关系-添加")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_phase_title:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody SubPhaseTitle subPhaseTitle) {
		subPhaseTitleService.save(subPhaseTitle);
		return Result.OK("添加成功！");
	}


	 /**
	  *   添加
	  * @param subPhaseTitle
	  * @return
	  */
	 @AutoLog(value = "阶段题目关系-添加")
	 @ApiOperation(value="阶段题目关系-添加", notes="阶段题目关系-添加")
	 //@RequiresPermissions("org.jeecg.modules.demo:sub_phase_title:add")
	 @PostMapping(value = "/addBatch")
	 public Result<String> addBatch(@RequestBody SubPhaseTitle subPhaseTitle) {
		 subPhaseTitleService.addBatch(subPhaseTitle);
		 return Result.OK("添加成功！");
	 }
	
	/**
	 *  编辑
	 *
	 * @param subPhaseTitle
	 * @return
	 */
	@AutoLog(value = "阶段题目关系-编辑")
	@ApiOperation(value="阶段题目关系-编辑", notes="阶段题目关系-编辑")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_phase_title:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody SubPhaseTitle subPhaseTitle) {
		subPhaseTitleService.updateById(subPhaseTitle);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "阶段题目关系-通过id删除")
	@ApiOperation(value="阶段题目关系-通过id删除", notes="阶段题目关系-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_phase_title:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		subPhaseTitleService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "阶段题目关系-批量删除")
	@ApiOperation(value="阶段题目关系-批量删除", notes="阶段题目关系-批量删除")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_phase_title:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.subPhaseTitleService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "阶段题目关系-通过id查询")
	@ApiOperation(value="阶段题目关系-通过id查询", notes="阶段题目关系-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<SubPhaseTitle> queryById(@RequestParam(name="id",required=true) String id) {
		SubPhaseTitle subPhaseTitle = subPhaseTitleService.getById(id);
		if(subPhaseTitle==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(subPhaseTitle);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param subPhaseTitle
    */
    //@RequiresPermissions("org.jeecg.modules.demo:sub_phase_title:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SubPhaseTitle subPhaseTitle) {
        return super.exportXls(request, subPhaseTitle, SubPhaseTitle.class, "阶段题目关系");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("sub_phase_title:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, SubPhaseTitle.class);
    }

}
