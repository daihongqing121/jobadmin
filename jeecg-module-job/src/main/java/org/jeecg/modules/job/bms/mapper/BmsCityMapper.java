package org.jeecg.modules.job.bms.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.bms.entity.BmsCity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.job.rms.entity.RmsCompany;

/**
 * @Description: 城市信息
 * @Author: jeecg-boot
 * @Date:   2022-10-27
 * @Version: V1.0
 */
public interface BmsCityMapper extends BaseMapper<BmsCity> {

    /**
     * 分页查询城市信息
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<BmsCity> getCityPageList(IPage page, @Param("paramCondition") BmsCity paramCondition);

    /**
     * 分页查询公司列表
     * @param params 参数信息
     * @return
     */
    List<Map<String, Object>> getCityMapList(@Param("paramCondition") BmsCity params);

}
