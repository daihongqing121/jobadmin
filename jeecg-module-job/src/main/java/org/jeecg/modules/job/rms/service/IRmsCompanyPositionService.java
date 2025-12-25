package org.jeecg.modules.job.rms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.rms.entity.RmsCompany;
import org.jeecg.modules.job.rms.entity.RmsCompanyPosition;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * @Description: 岗位列表
 * @Author: jeecg-boot
 * @Date:   2022-12-21
 * @Version: V1.0
 */
public interface IRmsCompanyPositionService extends IService<RmsCompanyPosition> {


    /**
     * 添加或更新职位
     * @param param
     * @return
     */
    boolean saveOrUpdatePosition(RmsCompanyPosition param);

    /**
     * 查询岗位详情
     * @param param
     * @return
     */
    RmsCompanyPosition getPositionDetail(RmsCompanyPosition param);

    /**
     * 分页查询岗位列表
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<RmsCompanyPosition> getPositionPageList(Page<RmsCompanyPosition> page, @Param("paramCondition") RmsCompanyPosition paramCondition);


    /**
     * 分页查询岗位列表
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<RmsCompanyPosition> getPositionPageListForCompany(Page<RmsCompanyPosition> page, @Param("paramCondition") RmsCompanyPosition paramCondition);



}
