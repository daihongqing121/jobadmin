package org.jeecg.modules.job.ums.service;

import org.jeecg.modules.job.ums.entity.UmsAccount;
import org.jeecg.modules.job.ums.entity.UmsWithdraw;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 用户提现
 * @Author: jeecg-boot
 * @Date:   2023-03-30
 * @Version: V1.0
 */
public interface IUmsWithdrawService extends IService<UmsWithdraw> {

    /**
     * 提交提现申请
     * @param param
     * @return
     */
    boolean add(UmsWithdraw param);

}
