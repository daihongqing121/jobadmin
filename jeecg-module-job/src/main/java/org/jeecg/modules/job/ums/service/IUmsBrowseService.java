package org.jeecg.modules.job.ums.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.job.ums.entity.UmsBrowse;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 浏览记录
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IUmsBrowseService extends IService<UmsBrowse> {

    /**
     * 更新
     */
    boolean update(UmsBrowse param);


    /**
     * 分页查询浏览记录
     * @param page
     * @param params 参数信息
     * @return
     */
    IPage<UmsBrowse> getBrowsePageList(Page<UmsBrowse> page, UmsBrowse params);


    /**
     * 分页查询浏览记录
     */
    IPage<UmsBrowse> findPageBySpec(Page<UmsBrowse> page, UmsBrowse param);


    /**
     * 分页查询浏览记录
     */
    IPage<UmsBrowse> findPageBySpec2(Page<UmsBrowse> page, UmsBrowse param);


}
