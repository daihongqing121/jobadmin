package org.jeecg.modules.job.ums.service;

import org.jeecg.modules.job.ums.entity.UmsApplyRead;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 已读应聘记录
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IUmsApplyReadService extends IService<UmsApplyRead> {

    /**
     * 添加/更新
     * @param param
     * @return
     */
    boolean addOrUpdate(UmsApplyRead param);

}
