package org.jeecg.modules.job.rms.service;

import org.jeecg.modules.job.rms.entity.RmsCourse;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.job.rms.entity.RmsOuttaskApply;

/**
 * @Description: 课程信息
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IRmsCourseService extends IService<RmsCourse> {

    /**
     * 添加/更新
     * @param param
     * @return
     */
    boolean addOrUpdate(RmsCourse param);

}
