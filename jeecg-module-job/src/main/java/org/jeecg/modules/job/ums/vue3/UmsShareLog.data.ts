import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '类型：0-职位分享，1-课程分享，3-外包分享，4-简历分享',
    align:"center",
    dataIndex: 'shareType_dictText'
   },
   {
    title: '会员ID',
    align:"center",
    dataIndex: 'memberId'
   },
   {
    title: '招聘者ID',
    align:"center",
    dataIndex: 'comMemberId'
   },
   {
    title: '推广码',
    align:"center",
    dataIndex: 'tcode'
   },
   {
    title: '数据ID',
    align:"center",
    dataIndex: 'dataId'
   },
   {
    title: '公司ID',
    align:"center",
    dataIndex: 'companyId'
   },
   {
    title: '阅读人数',
    align:"center",
    dataIndex: 'number'
   },
   {
    title: '排序',
    align:"center",
    dataIndex: 'sort'
   },
   {
    title: '启用状态',
    align:"center",
    dataIndex: 'status'
   },
   {
    title: 'tenantId',
    align:"center",
    dataIndex: 'tenantId'
   },
   {
    title: '删除状态(0-正常,1-已删除)',
    align:"center",
    dataIndex: 'delFlag'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
	{
      label: "类型：0-职位分享，1-课程分享，3-外包分享，4-简历分享",
      field: 'shareType',
      component: 'JDictSelectTag',
      componentProps:{
          dictCode:"share_type"
      },
      colProps: {span: 6},
 	},
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '类型：0-职位分享，1-课程分享，3-外包分享，4-简历分享',
    field: 'shareType',
    component: 'JDictSelectTag',
    componentProps:{
        dictCode:"share_type"
     },
  },
  {
    label: '会员ID',
    field: 'memberId',
    component: 'Input',
  },
  {
    label: '招聘者ID',
    field: 'comMemberId',
    component: 'Input',
  },
  {
    label: '推广码',
    field: 'tcode',
    component: 'Input',
  },
  {
    label: '数据ID',
    field: 'dataId',
    component: 'Input',
  },
  {
    label: '公司ID',
    field: 'companyId',
    component: 'Input',
  },
  {
    label: '阅读人数',
    field: 'number',
    component: 'InputNumber',
  },
  {
    label: '排序',
    field: 'sort',
    component: 'InputNumber',
  },
  {
    label: '启用状态',
    field: 'status',
    component: 'InputNumber',
  },
  {
    label: 'tenantId',
    field: 'tenantId',
    component: 'InputNumber',
  },
  {
    label: '删除状态(0-正常,1-已删除)',
    field: 'delFlag',
    component: 'InputNumber',
  },
	// TODO 主键隐藏字段，目前写死为ID
	{
	  label: '',
	  field: 'id',
	  component: 'Input',
	  show: false
	},
];



/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}