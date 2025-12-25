package org.jeecg.modules.job.wms.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.wms.entity.WmsResume;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 个人简历
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface WmsResumeMapper extends BaseMapper<WmsResume> {

    /**
     * 分页查询动态内容
     * @param page
     * @param params 参数信息
     * @return
     */
    IPage<WmsResume> getResumePageList(IPage page, @Param("params") WmsResume params);
}
