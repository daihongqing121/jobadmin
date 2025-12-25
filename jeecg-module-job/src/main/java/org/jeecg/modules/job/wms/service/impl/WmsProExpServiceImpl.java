package org.jeecg.modules.job.wms.service.impl;

import org.jeecg.modules.job.wms.entity.WmsProExp;
import org.jeecg.modules.job.wms.mapper.WmsProExpMapper;
import org.jeecg.modules.job.wms.service.IWmsProExpService;
import org.springframework.stereotype.Service;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Description: 项目经历
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Service
public class WmsProExpServiceImpl extends ServiceImpl<WmsProExpMapper, WmsProExp> implements IWmsProExpService {
	
	@Autowired
	private WmsProExpMapper wmsProExpMapper;
	
	@Override
	public List<WmsProExp> selectByMainId(String mainId) {
		return wmsProExpMapper.selectByMainId(mainId);
	}

	@Override
	public boolean update(WmsProExp param) {
		//判断ID是否存在，如果不存在，则新建
		if (param.getId()!=null){
			return this.updateById(param);
		}else{
			return  this.save(param);
		}
	}
}
