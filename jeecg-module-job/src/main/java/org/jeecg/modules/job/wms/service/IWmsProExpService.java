package org.jeecg.modules.job.wms.service;

import org.jeecg.modules.job.wms.entity.WmsProExp;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * @Description: 项目经历
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IWmsProExpService extends IService<WmsProExp> {

	/**
	 * 通过主表id查询子表数据
	 *
	 * @param mainId 主表id
	 * @return List<WmsProExp>
	 */
	public List<WmsProExp> selectByMainId(String mainId);


	/**
	 * 更新/添加
	 *
	 */
	boolean update(WmsProExp param);
}
