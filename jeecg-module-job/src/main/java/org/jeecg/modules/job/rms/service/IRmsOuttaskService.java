package org.jeecg.modules.job.rms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.job.rms.entity.RmsCourse;
import org.jeecg.modules.job.rms.entity.RmsOuttask;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.job.rms.entity.RmsOuttaskApply;

/**
 * @Description: 任务列表
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IRmsOuttaskService extends IService<RmsOuttask> {

    /**
     * 添加/更新
     * @param param
     * @return
     */
    boolean addOrUpdate(RmsOuttask param);


    /**
     * 分页查询应聘记录
     */
    IPage<RmsOuttask> findPageBySpec(Page<RmsOuttask> page, RmsOuttask param);

}
