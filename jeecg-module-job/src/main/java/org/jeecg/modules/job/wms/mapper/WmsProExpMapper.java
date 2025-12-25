package org.jeecg.modules.job.wms.mapper;

import java.util.List;
import org.jeecg.modules.job.wms.entity.WmsProExp;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Description: 项目经历
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface WmsProExpMapper extends BaseMapper<WmsProExp> {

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
   * @return List<WmsProExp>
   */
	public List<WmsProExp> selectByMainId(@Param("mainId") String mainId);
}
