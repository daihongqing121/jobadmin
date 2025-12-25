package org.jeecg.modules.job.ums.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.ums.entity.UmsBrowse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 浏览记录
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface UmsBrowseMapper extends BaseMapper<UmsBrowse> {

    /**
     * 分页查询浏览记录
     * @param page
     * @param paramCondition 参数信息
     * @return
     */
    IPage<UmsBrowse> getBrowsePageList(IPage page, @Param("paramCondition") UmsBrowse paramCondition);

}
