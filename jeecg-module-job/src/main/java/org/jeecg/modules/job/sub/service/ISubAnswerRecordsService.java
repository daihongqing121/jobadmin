package org.jeecg.modules.job.sub.service;

import org.jeecg.modules.job.sub.entity.SubAnswerRecords;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 答题结果
 * @Author: jeecg-boot
 * @Date:   2022-10-15
 * @Version: V1.0
 */
public interface ISubAnswerRecordsService extends IService<SubAnswerRecords> {

    /**
     * 添加或更新答题结果
     * @param records
     * @return
     */
    boolean addOrUpdate(SubAnswerRecords records);

}
