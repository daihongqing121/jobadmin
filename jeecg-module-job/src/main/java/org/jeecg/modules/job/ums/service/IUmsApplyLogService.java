package org.jeecg.modules.job.ums.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.job.ums.entity.UmsApplyLog;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.job.ums.entity.UmsBrowse;

/**
 * @Description: 应聘记录
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IUmsApplyLogService extends IService<UmsApplyLog> {


    /**
     * 新增/更新应聘记录
     * @param param
     * @return
     */
    boolean addOrUpdate(UmsApplyLog param);

    /**
     * 更新
     *
     * @author yzb
     * @Date 2022-05-05
     */
    void updateApplyStatus(UmsApplyLog param);

    /**
     * 分页查询应聘记录
     */
    IPage<UmsApplyLog> findPageBySpec(Page<UmsApplyLog> page, UmsApplyLog param);

}
