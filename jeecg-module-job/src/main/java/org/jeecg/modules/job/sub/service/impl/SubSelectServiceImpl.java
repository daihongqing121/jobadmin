package org.jeecg.modules.job.sub.service.impl;

import org.jeecg.modules.job.sub.entity.SubSelect;
import org.jeecg.modules.job.sub.mapper.SubSelectMapper;
import org.jeecg.modules.job.sub.service.ISubSelectService;
import org.springframework.stereotype.Service;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Description: 题目选项
 * @Author: jeecg-boot
 * @Date:   2022-10-04
 * @Version: V1.0
 */
@Service
public class SubSelectServiceImpl extends ServiceImpl<SubSelectMapper, SubSelect> implements ISubSelectService {
	
	@Autowired
	private SubSelectMapper subSelectMapper;
	
	@Override
	public List<SubSelect> selectByMainId(String mainId) {
		return subSelectMapper.selectByMainId(mainId);
	}
}
