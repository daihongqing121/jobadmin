package org.jeecg.modules.job.rms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.job.rms.entity.RmsCompany;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * @Description: 公司列表
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IRmsCompanyService extends IService<RmsCompany> {

    /**
     * 审核
     * @param company
     * @return
     */
    boolean updateStatus(RmsCompany company);


    /**
     * 分页查询公司列表
     * @param page
     * @param params 参数信息
     * @return
     */
    IPage<RmsCompany> getCompanyPageList(Page<RmsCompany> page, RmsCompany params);


    /**
     * 分页查询公司列表
     * @param page
     * @param params 参数信息
     * @return
     */
    IPage getCompanyPageMapList(Page<RmsCompany> page, RmsCompany params);


    /**
     * 更新公司信息
     * @param param
     * @return
     */
    boolean updateCompany(RmsCompany param);



}
