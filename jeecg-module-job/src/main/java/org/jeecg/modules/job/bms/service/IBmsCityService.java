package org.jeecg.modules.job.bms.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.job.bms.entity.BmsCity;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.job.rms.entity.RmsCompany;

import java.util.List;
import java.util.Map;

/**
 * @Description: 城市信息
 * @Author: jeecg-boot
 * @Date:   2022-10-27
 * @Version: V1.0
 */
public interface IBmsCityService extends IService<BmsCity> {

    /**
     * 分页查询公司列表
     * @param page
     * @param params 参数信息
     * @return
     */
    IPage<BmsCity> getCityPageList(Page<BmsCity> page, BmsCity params);

    /**
     * 分页查询公司列表
     * @param params 参数信息
     * @return
     */
    List<Map<String, Object>> getCityMapList(BmsCity params);

    /**
     * 查询城市列表
     * @param param
     * @return
     */
    Map<String, Object> findListForApp(BmsCity param);

}
