package org.jeecg.modules.job.wms.service;

import org.jeecg.modules.job.wms.entity.WmsResume;
import org.jeecg.modules.job.wms.entity.WmsResumeFile;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @Description: 简历附件
 * @Author: jeecg-boot
 * @Date:   2022-12-18
 * @Version: V1.0
 */
public interface IWmsResumeFileService extends IService<WmsResumeFile> {

	/**
	 * 通过主表id查询子表数据
	 *
	 * @param mainId 主表id
	 * @return List<WmsResumeFile>
	 */
	public List<WmsResumeFile> selectByMainId(String mainId);

	/**
	 * 导出简历ID
	 * @return
	 */
	String exportWordFile(HttpServletRequest request, WmsResume resumeParam) throws Exception;

}
