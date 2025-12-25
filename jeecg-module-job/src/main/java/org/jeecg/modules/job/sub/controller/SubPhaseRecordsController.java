package org.jeecg.modules.job.sub.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.job.sub.entity.SubPhaseRecords;
import org.jeecg.modules.job.sub.service.ISubPhaseRecordsService;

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
 * @Description: 阶段答题记录
 * @Author: jeecg-boot
 * @Date:   2022-10-15
 * @Version: V1.0
 */
@Api(tags="阶段答题记录")
@RestController
@RequestMapping("/sub/subPhaseRecords")
@Slf4j
public class SubPhaseRecordsController extends JeecgController<SubPhaseRecords, ISubPhaseRecordsService> {
	@Autowired
	private ISubPhaseRecordsService subPhaseRecordsService;
	
	/**
	 * 分页列表查询
	 *
	 * @param subPhaseRecords
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "阶段答题记录-分页列表查询")
	@ApiOperation(value="阶段答题记录-分页列表查询", notes="阶段答题记录-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<SubPhaseRecords>> queryPageList(SubPhaseRecords subPhaseRecords,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<SubPhaseRecords> queryWrapper = QueryGenerator.initQueryWrapper(subPhaseRecords, req.getParameterMap());
		Page<SubPhaseRecords> page = new Page<SubPhaseRecords>(pageNo, pageSize);
		IPage<SubPhaseRecords> pageList = subPhaseRecordsService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param subPhaseRecords
	 * @return
	 */
	@AutoLog(value = "阶段答题记录-添加")
	@ApiOperation(value="阶段答题记录-添加", notes="阶段答题记录-添加")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_phase_records:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody SubPhaseRecords subPhaseRecords) {
		subPhaseRecordsService.save(subPhaseRecords);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param subPhaseRecords
	 * @return
	 */
	@AutoLog(value = "阶段答题记录-编辑")
	@ApiOperation(value="阶段答题记录-编辑", notes="阶段答题记录-编辑")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_phase_records:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody SubPhaseRecords subPhaseRecords) {
		subPhaseRecordsService.updateById(subPhaseRecords);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "阶段答题记录-通过id删除")
	@ApiOperation(value="阶段答题记录-通过id删除", notes="阶段答题记录-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_phase_records:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		subPhaseRecordsService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "阶段答题记录-批量删除")
	@ApiOperation(value="阶段答题记录-批量删除", notes="阶段答题记录-批量删除")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_phase_records:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.subPhaseRecordsService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "阶段答题记录-通过id查询")
	@ApiOperation(value="阶段答题记录-通过id查询", notes="阶段答题记录-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<SubPhaseRecords> queryById(@RequestParam(name="id",required=true) String id) {
		SubPhaseRecords subPhaseRecords = subPhaseRecordsService.getById(id);
		if(subPhaseRecords==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(subPhaseRecords);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param subPhaseRecords
    */
    //@RequiresPermissions("org.jeecg.modules.demo:sub_phase_records:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SubPhaseRecords subPhaseRecords) {
        return super.exportXls(request, subPhaseRecords, SubPhaseRecords.class, "阶段答题记录");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("sub_phase_records:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, SubPhaseRecords.class);
    }

}
