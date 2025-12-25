package org.jeecg.modules.job.rms.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.rms.entity.RmsCompany;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 公司列表
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface RmsCompanyMapper extends BaseMapper<RmsCompany> {

    /**
     * 分页查询公司列表
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<RmsCompany> getCompanyPageList(IPage page, @Param("paramCondition") RmsCompany paramCondition);

    /**
     * 分页查询公司列表
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<Map> getCompanyPageMapList(IPage page, @Param("paramCondition") RmsCompany paramCondition);

}
