package org.jeecg.modules.job.sub.service;

import org.jeecg.modules.job.sub.entity.SubSelect;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * @Description: 题目选项
 * @Author: jeecg-boot
 * @Date:   2022-10-04
 * @Version: V1.0
 */
public interface ISubSelectService extends IService<SubSelect> {

	/**
	 * 通过主表id查询子表数据
	 *
	 * @param mainId 主表id
	 * @return List<SubSelect>
	 */
	public List<SubSelect> selectByMainId(String mainId);
}
