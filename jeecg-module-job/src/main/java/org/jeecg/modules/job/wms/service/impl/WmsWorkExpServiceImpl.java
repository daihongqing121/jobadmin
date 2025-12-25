package org.jeecg.modules.job.wms.service.impl;

import org.jeecg.modules.job.wms.entity.WmsWorkExp;
import org.jeecg.modules.job.wms.mapper.WmsWorkExpMapper;
import org.jeecg.modules.job.wms.service.IWmsWorkExpService;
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
public class WmsWorkExpServiceImpl extends ServiceImpl<WmsWorkExpMapper, WmsWorkExp> implements IWmsWorkExpService {
	
	@Autowired
	private WmsWorkExpMapper wmsWorkExpMapper;
	
	@Override
	public List<WmsWorkExp> selectByMainId(String mainId) {
		return wmsWorkExpMapper.selectByMainId(mainId);
	}

	@Override
	public boolean update(WmsWorkExp param) {
		//判断ID是否存在，如果不存在，则新建
		if (param.getId()!=null){
			return this.updateById(param);
		}else{
			return  this.save(param);
		}
	}
}
