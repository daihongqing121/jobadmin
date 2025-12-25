package org.jeecg.modules.job.rms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.job.rms.entity.RmsCourseApply;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 课程报名
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IRmsCourseApplyService extends IService<RmsCourseApply> {

    /**
     * 报名
     * @param apply
     * @return
     */
    boolean add(RmsCourseApply apply);


    /**
     * 查询
     * @param param
     * @return
     */
    IPage<RmsCourseApply> findPageBySpec(Page<RmsCourseApply> page, RmsCourseApply param);

}
