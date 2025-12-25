package org.jeecg.modules.job.sub.service;

import org.jeecg.modules.job.sub.entity.SubPhaseTitle;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 阶段题目关系
 * @Author: jeecg-boot
 * @Date:   2022-10-04
 * @Version: V1.0
 */
public interface ISubPhaseTitleService extends IService<SubPhaseTitle> {

    /**
     * 批量添加
     * @param entity
     * @return
     */
    boolean addBatch(SubPhaseTitle entity);

    /**
     * 查询阶段下的题目列表
     * @return
     */
    List<SubPhaseTitle> getPhaseTitleList(SubPhaseTitle entity);

}
