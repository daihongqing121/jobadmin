package org.jeecg.modules.job.sub.mapper;

import java.util.List;
import org.jeecg.modules.job.sub.entity.SubSelect;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Description: 题目选项
 * @Author: jeecg-boot
 * @Date:   2022-10-04
 * @Version: V1.0
 */
public interface SubSelectMapper extends BaseMapper<SubSelect> {

	/**
	 * 通过主表id删除子表数据
	 *
	 * @param mainId 主表id
	 * @return boolean
	 */
	public boolean deleteByMainId(@Param("mainId") String mainId);

  /**
   * 通过主表id查询子表数据
   *
   * @param mainId 主表id
   * @return List<SubSelect>
   */
	public List<SubSelect> selectByMainId(@Param("mainId") String mainId);
}
