package org.jeecg.modules.job.ums.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.job.ums.entity.UmsCommunicate;
import org.jeecg.modules.job.ums.entity.UmsShareLog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 分享记录
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IUmsShareLogService extends IService<UmsShareLog> {


    /**
     * 添加/更新
     * @param param
     * @return
     */
    boolean addOrUpdate(UmsShareLog param);

    /**
     * 分页查询分享记录
     */
    IPage<UmsShareLog> findPageBySpec(Page<UmsShareLog> page, UmsShareLog param);

}
