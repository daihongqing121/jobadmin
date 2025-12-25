package org.jeecg.modules.job.ums.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.rms.entity.RmsOuttask;
import org.jeecg.modules.job.ums.entity.UmsShieldCompany;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 屏蔽公司
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface UmsShieldCompanyMapper extends BaseMapper<UmsShieldCompany> {


    /**
     * 分页查询屏蔽公司
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<UmsShieldCompany> getShieldPageList(IPage page, @Param("paramCondition") UmsShieldCompany paramCondition);


}
