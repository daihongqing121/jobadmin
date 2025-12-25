package org.jeecg.modules.job.wms.mapper;

import java.util.List;
import org.jeecg.modules.job.wms.entity.WmsResumeFile;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Description: 简历附件
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface WmsResumeFileMapper extends BaseMapper<WmsResumeFile> {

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
   * @return List<WmsResumeFile>
   */
	public List<WmsResumeFile> selectByMainId(@Param("mainId") String mainId);
}
