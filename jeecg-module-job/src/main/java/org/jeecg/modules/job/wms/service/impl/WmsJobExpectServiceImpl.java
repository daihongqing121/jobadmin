package org.jeecg.modules.job.wms.service.impl;

import org.jeecg.modules.job.wms.entity.WmsJobExpect;
import org.jeecg.modules.job.wms.mapper.WmsJobExpectMapper;
import org.jeecg.modules.job.wms.service.IWmsJobExpectService;
import org.springframework.stereotype.Service;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Description: 工作经历
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
@Service
public class WmsJobExpectServiceImpl extends ServiceImpl<WmsJobExpectMapper, WmsJobExpect> implements IWmsJobExpectService {
	
	@Autowired
	private WmsJobExpectMapper wmsJobExpectMapper;
	
	@Override
	public List<WmsJobExpect> selectByMainId(String mainId) {
		return wmsJobExpectMapper.selectByMainId(mainId);
	}

	@Override
	public boolean update(WmsJobExpect param) {
		//判断ID是否存在，如果不存在，则新建
		if (param.getId()!=null){
			return this.updateById(param);
		}else{
			return  this.save(param);
		}
	}
}
