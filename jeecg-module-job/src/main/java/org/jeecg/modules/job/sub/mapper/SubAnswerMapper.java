package org.jeecg.modules.job.sub.mapper;

import java.util.List;
import org.jeecg.modules.job.sub.entity.SubAnswer;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Description: 题目答案
 * @Author: jeecg-boot
 * @Date:   2022-10-04
 * @Version: V1.0
 */
public interface SubAnswerMapper extends BaseMapper<SubAnswer> {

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
   * @return List<SubAnswer>
   */
	public List<SubAnswer> selectByMainId(@Param("mainId") String mainId);
}
