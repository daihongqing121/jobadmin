package org.jeecg.modules.job.rms.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.rms.entity.RmsCompany;
import org.jeecg.modules.job.rms.entity.RmsOuttask;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 任务列表
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface RmsOuttaskMapper extends BaseMapper<RmsOuttask> {



    /**
     * 分页查询任务列表
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<RmsOuttask> getTaskPageList(IPage page, @Param("paramCondition") RmsOuttask paramCondition);


}
