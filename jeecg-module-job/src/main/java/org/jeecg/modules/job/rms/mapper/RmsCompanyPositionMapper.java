package org.jeecg.modules.job.rms.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.rms.entity.RmsCompany;
import org.jeecg.modules.job.rms.entity.RmsCompanyPosition;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 岗位列表
 * @Author: jeecg-boot
 * @Date:   2022-12-21
 * @Version: V1.0
 */
public interface RmsCompanyPositionMapper extends BaseMapper<RmsCompanyPosition> {


    /**
     * 查询岗位详情
     * @param param
     * @return
     */
    RmsCompanyPosition getPositionDetail(@Param("paramCondition") RmsCompanyPosition param);


    /**
     * 分页查询岗位列表
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<RmsCompanyPosition> getPositionPageList(IPage page, @Param("paramCondition") RmsCompanyPosition paramCondition);


    /**
     * 分页查询岗位列表
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<RmsCompanyPosition> getPositionPageListForCompany(IPage page, @Param("paramCondition") RmsCompanyPosition paramCondition);

}
