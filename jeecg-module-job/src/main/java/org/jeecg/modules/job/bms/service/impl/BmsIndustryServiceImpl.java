package org.jeecg.modules.job.bms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.common.system.vo.SelectTreeModel;
import org.jeecg.modules.job.bms.entity.BmsIndustry;
import org.jeecg.modules.job.bms.mapper.BmsIndustryMapper;
import org.jeecg.modules.job.bms.service.IBmsIndustryService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 行业信息
 * @Author: jeecg-boot
 * @Date:   2022-10-27
 * @Version: V1.0
 */
@Service
public class BmsIndustryServiceImpl extends ServiceImpl<BmsIndustryMapper, BmsIndustry> implements IBmsIndustryService {

	@Override
	public void addBmsIndustry(BmsIndustry bmsIndustry) {
	   //新增时设置hasChild为0
	    bmsIndustry.setHasChild(IBmsIndustryService.NOCHILD);
		if(oConvertUtils.isEmpty(bmsIndustry.getPid())){
			bmsIndustry.setPid(IBmsIndustryService.ROOT_PID_VALUE);
		}else{
			//如果当前节点父ID不为空 则设置父节点的hasChildren 为1
			BmsIndustry parent = baseMapper.selectById(bmsIndustry.getPid());
			if(parent!=null && !"1".equals(parent.getHasChild())){
				parent.setHasChild("1");
				baseMapper.updateById(parent);
			}
		}
		baseMapper.insert(bmsIndustry);
	}
	
	@Override
	public void updateBmsIndustry(BmsIndustry bmsIndustry) {
		BmsIndustry entity = this.getById(bmsIndustry.getId());
		if(entity==null) {
			throw new JeecgBootException("未找到对应实体");
		}
		String old_pid = entity.getPid();
		String new_pid = bmsIndustry.getPid();
		if(!old_pid.equals(new_pid)) {
			updateOldParentNode(old_pid);
			if(oConvertUtils.isEmpty(new_pid)){
				bmsIndustry.setPid(IBmsIndustryService.ROOT_PID_VALUE);
			}
			if(!IBmsIndustryService.ROOT_PID_VALUE.equals(bmsIndustry.getPid())) {
				baseMapper.updateTreeNodeStatus(bmsIndustry.getPid(), IBmsIndustryService.HASCHILD);
			}
		}
		baseMapper.updateById(bmsIndustry);
	}
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public void deleteBmsIndustry(String id) throws JeecgBootException {
		//查询选中节点下所有子节点一并删除
        id = this.queryTreeChildIds(id);
        if(id.indexOf(",")>0) {
            StringBuffer sb = new StringBuffer();
            String[] idArr = id.split(",");
            for (String idVal : idArr) {
                if(idVal != null){
                    BmsIndustry bmsIndustry = this.getById(idVal);
                    String pidVal = bmsIndustry.getPid();
                    //查询此节点上一级是否还有其他子节点
                    List<BmsIndustry> dataList = baseMapper.selectList(new QueryWrapper<BmsIndustry>().eq("pid", pidVal).notIn("id",Arrays.asList(idArr)));
                    boolean flag = (dataList == null || dataList.size() == 0) && !Arrays.asList(idArr).contains(pidVal) && !sb.toString().contains(pidVal);
                    if(flag){
                        //如果当前节点原本有子节点 现在木有了，更新状态
                        sb.append(pidVal).append(",");
                    }
                }
            }
            //批量删除节点
            baseMapper.deleteBatchIds(Arrays.asList(idArr));
            //修改已无子节点的标识
            String[] pidArr = sb.toString().split(",");
            for(String pid : pidArr){
                this.updateOldParentNode(pid);
            }
        }else{
            BmsIndustry bmsIndustry = this.getById(id);
            if(bmsIndustry==null) {
                throw new JeecgBootException("未找到对应实体");
            }
            updateOldParentNode(bmsIndustry.getPid());
            baseMapper.deleteById(id);
        }
	}
	
	@Override
    public List<BmsIndustry> queryTreeListNoPage(QueryWrapper<BmsIndustry> queryWrapper) {
        List<BmsIndustry> dataList = baseMapper.selectList(queryWrapper);
        List<BmsIndustry> mapList = new ArrayList<>();
        for(BmsIndustry data : dataList){
            String pidVal = data.getPid();
            //递归查询子节点的根节点
            if(pidVal != null && !IBmsIndustryService.NOCHILD.equals(pidVal)){
                BmsIndustry rootVal = this.getTreeRoot(pidVal);
                if(rootVal != null && !mapList.contains(rootVal)){
                    mapList.add(rootVal);
                }
            }else{
                if(!mapList.contains(data)){
                    mapList.add(data);
                }
            }
        }
        return mapList;
    }

    @Override
    public List<SelectTreeModel> queryListByCode(String parentCode) {
        String pid = ROOT_PID_VALUE;
        if (oConvertUtils.isNotEmpty(parentCode)) {
            LambdaQueryWrapper<BmsIndustry> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(BmsIndustry::getPid, parentCode);
            List<BmsIndustry> list = baseMapper.selectList(queryWrapper);
            if (list == null || list.size() == 0) {
                throw new JeecgBootException("该编码【" + parentCode + "】不存在，请核实!");
            }
            if (list.size() > 1) {
                throw new JeecgBootException("该编码【" + parentCode + "】存在多个，请核实!");
            }
            pid = list.get(0).getId();
        }
        return baseMapper.queryListByPid(pid, null);
    }

    @Override
    public List<SelectTreeModel> queryListByPid(String pid) {
        if (oConvertUtils.isEmpty(pid)) {
            pid = ROOT_PID_VALUE;
        }
        return baseMapper.queryListByPid(pid, null);
    }

	/**
	 * 根据所传pid查询旧的父级节点的子节点并修改相应状态值
	 * @param pid
	 */
	private void updateOldParentNode(String pid) {
		if(!IBmsIndustryService.ROOT_PID_VALUE.equals(pid)) {
			Long count = baseMapper.selectCount(new QueryWrapper<BmsIndustry>().eq("pid", pid));
			if(count==null || count<=1) {
				baseMapper.updateTreeNodeStatus(pid, IBmsIndustryService.NOCHILD);
			}
		}
	}

	/**
     * 递归查询节点的根节点
     * @param pidVal
     * @return
     */
    private BmsIndustry getTreeRoot(String pidVal){
        BmsIndustry data =  baseMapper.selectById(pidVal);
        if(data != null && !IBmsIndustryService.ROOT_PID_VALUE.equals(data.getPid())){
            return this.getTreeRoot(data.getPid());
        }else{
            return data;
        }
    }

    /**
     * 根据id查询所有子节点id
     * @param ids
     * @return
     */
    private String queryTreeChildIds(String ids) {
        //获取id数组
        String[] idArr = ids.split(",");
        StringBuffer sb = new StringBuffer();
        for (String pidVal : idArr) {
            if(pidVal != null){
                if(!sb.toString().contains(pidVal)){
                    if(sb.toString().length() > 0){
                        sb.append(",");
                    }
                    sb.append(pidVal);
                    this.getTreeChildIds(pidVal,sb);
                }
            }
        }
        return sb.toString();
    }

    /**
     * 递归查询所有子节点
     * @param pidVal
     * @param sb
     * @return
     */
    private StringBuffer getTreeChildIds(String pidVal,StringBuffer sb){
        List<BmsIndustry> dataList = baseMapper.selectList(new QueryWrapper<BmsIndustry>().eq("pid", pidVal));
        if(dataList != null && dataList.size()>0){
            for(BmsIndustry tree : dataList) {
                if(!sb.toString().contains(tree.getId())){
                    sb.append(",").append(tree.getId());
                }
                this.getTreeChildIds(tree.getId(),sb);
            }
        }
        return sb;
    }

}
