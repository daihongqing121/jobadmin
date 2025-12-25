package org.jeecg.modules.job.ums.service;

import org.jeecg.modules.job.ums.entity.UmsAccountRecords;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 账号流水
 * @Author: jeecg-boot
 * @Date:   2022-12-23
 * @Version: V1.0
 */
public interface IUmsAccountRecordsService extends IService<UmsAccountRecords> {

    /**
     * 查询统计
     * @param paramCondition
     * @return
     */
    UmsAccountRecords getStatistics(UmsAccountRecords paramCondition);

}
