package org.jeecg.modules.job.ums.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.job.ums.entity.UmsShareLog;
import org.jeecg.modules.job.ums.entity.UmsShieldCompany;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 屏蔽公司
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IUmsShieldCompanyService extends IService<UmsShieldCompany> {

    /**
     * 添加/更新
     * @param param
     * @return
     */
    boolean addOrUpdate(UmsShieldCompany param);

    /**
     * 分页查询分享记录
     */
    IPage<UmsShieldCompany> findPageBySpec(Page<UmsShieldCompany> page, UmsShieldCompany param);


}
