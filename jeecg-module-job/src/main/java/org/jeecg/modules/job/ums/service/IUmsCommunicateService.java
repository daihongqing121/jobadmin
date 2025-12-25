package org.jeecg.modules.job.ums.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.job.rms.entity.RmsOuttaskApply;
import org.jeecg.modules.job.ums.entity.UmsCommunicate;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 沟通记录
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IUmsCommunicateService extends IService<UmsCommunicate> {

    /**
     * 添加/更新
     * @param param
     * @return
     */
    boolean addOrUpdate(UmsCommunicate param);

    /**
     * 分页查询沟通记录
     */
    IPage<UmsCommunicate> findPageBySpec(Page<UmsCommunicate> page, UmsCommunicate param);


}
