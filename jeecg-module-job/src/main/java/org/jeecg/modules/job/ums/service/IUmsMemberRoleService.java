package org.jeecg.modules.job.ums.service;

import org.jeecg.modules.job.ums.entity.UmsMemberRole;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 会员公司关系
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IUmsMemberRoleService extends IService<UmsMemberRole> {

    /**
     * 添加或更新会员公司关系
     * @param role
     * @return
     */
    boolean saveOrUpdateRole(UmsMemberRole role);

    /**
     * 根据用户ID查询会员公司
     * @param memberId
     * @return
     */
    UmsMemberRole getMemberRole(String memberId);

    /**
     * 根据用户ID查询关联公司ID
     * @param memberId
     * @return
     */
    String getCompanyId(String memberId);


}
