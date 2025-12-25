package org.jeecg.modules.job.sub.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.sub.entity.SubPhaseTitle;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 阶段题目关系
 * @Author: jeecg-boot
 * @Date:   2022-10-04
 * @Version: V1.0
 */
public interface SubPhaseTitleMapper extends BaseMapper<SubPhaseTitle> {

    /**
     * 查询列表
     * @param params 参数信息
     * @return
     */
    List<SubPhaseTitle> getPhaseTitleList(@Param("params") SubPhaseTitle params);


}
