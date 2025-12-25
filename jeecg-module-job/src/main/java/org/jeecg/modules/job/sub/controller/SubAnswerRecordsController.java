package org.jeecg.modules.job.sub.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.job.sub.entity.SubAnswerRecords;
import org.jeecg.modules.job.sub.service.ISubAnswerRecordsService;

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
 * @Description: 答题结果
 * @Author: jeecg-boot
 * @Date:   2022-10-15
 * @Version: V1.0
 */
@Api(tags="答题结果")
@RestController
@RequestMapping("/sub/subAnswerRecords")
@Slf4j
public class SubAnswerRecordsController extends JeecgController<SubAnswerRecords, ISubAnswerRecordsService> {
	@Autowired
	private ISubAnswerRecordsService subAnswerRecordsService;
	
	/**
	 * 分页列表查询
	 *
	 * @param subAnswerRecords
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "答题结果-分页列表查询")
	@ApiOperation(value="答题结果-分页列表查询", notes="答题结果-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<SubAnswerRecords>> queryPageList(SubAnswerRecords subAnswerRecords,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<SubAnswerRecords> queryWrapper = QueryGenerator.initQueryWrapper(subAnswerRecords, req.getParameterMap());
		Page<SubAnswerRecords> page = new Page<SubAnswerRecords>(pageNo, pageSize);
		IPage<SubAnswerRecords> pageList = subAnswerRecordsService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param subAnswerRecords
	 * @return
	 */
	@AutoLog(value = "答题结果-添加")
	@ApiOperation(value="答题结果-添加", notes="答题结果-添加")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_answer_records:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody SubAnswerRecords subAnswerRecords) {
		subAnswerRecordsService.save(subAnswerRecords);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param subAnswerRecords
	 * @return
	 */
	@AutoLog(value = "答题结果-编辑")
	@ApiOperation(value="答题结果-编辑", notes="答题结果-编辑")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_answer_records:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody SubAnswerRecords subAnswerRecords) {
		subAnswerRecordsService.updateById(subAnswerRecords);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "答题结果-通过id删除")
	@ApiOperation(value="答题结果-通过id删除", notes="答题结果-通过id删除")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_answer_records:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		subAnswerRecordsService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "答题结果-批量删除")
	@ApiOperation(value="答题结果-批量删除", notes="答题结果-批量删除")
	//@RequiresPermissions("org.jeecg.modules.demo:sub_answer_records:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.subAnswerRecordsService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "答题结果-通过id查询")
	@ApiOperation(value="答题结果-通过id查询", notes="答题结果-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<SubAnswerRecords> queryById(@RequestParam(name="id",required=true) String id) {
		SubAnswerRecords subAnswerRecords = subAnswerRecordsService.getById(id);
		if(subAnswerRecords==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(subAnswerRecords);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param subAnswerRecords
    */
    //@RequiresPermissions("org.jeecg.modules.demo:sub_answer_records:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SubAnswerRecords subAnswerRecords) {
        return super.exportXls(request, subAnswerRecords, SubAnswerRecords.class, "答题结果");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("sub_answer_records:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, SubAnswerRecords.class);
    }

}
