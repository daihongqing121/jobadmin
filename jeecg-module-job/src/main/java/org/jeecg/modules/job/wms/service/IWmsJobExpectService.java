package org.jeecg.modules.job.wms.service;

import org.jeecg.modules.job.wms.entity.WmsJobExpect;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * @Description: 工作经历
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IWmsJobExpectService extends IService<WmsJobExpect> {

	/**
	 * 通过主表id查询子表数据
	 *
	 * @param mainId 主表id
	 * @return List<WmsJobExpect>
	 */
	public List<WmsJobExpect> selectByMainId(String mainId);

	/**
	 * 更新/添加
	 *
	 */
	boolean update(WmsJobExpect param);


}
