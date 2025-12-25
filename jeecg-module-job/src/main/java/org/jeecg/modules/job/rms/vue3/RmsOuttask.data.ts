import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '任务名称',
    align:"center",
    dataIndex: 'name'
   },
   {
    title: '类型，如小程序开发、app开发等',
    align:"center",
    dataIndex: 'taskType_dictText'
   },
   {
    title: '预算金额',
    align:"center",
    dataIndex: 'money'
   },
   {
    title: '需求描述',
    align:"center",
    dataIndex: 'content',
    slots: { customRender: 'htmlSlot' },
   },
   {
    title: '报名人数',
    align:"center",
    dataIndex: 'number'
   },
   {
    title: '会员ID',
    align:"center",
    dataIndex: 'memberId'
   },
   {
    title: '公司ID',
    align:"center",
    dataIndex: 'companyId'
   },
   {
    title: '排序',
    align:"center",
    dataIndex: 'sort'
   },
   {
    title: '备注',
    align:"center",
    dataIndex: 'remark'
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
   {
    title: '状态',
    align:"center",
    dataIndex: 'status'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '任务名称',
    field: 'name',
    component: 'Input',
  },
  {
    label: '类型，如小程序开发、app开发等',
    field: 'taskType',
    component: 'JDictSelectTag',
    componentProps:{
        dictCode:"task_type"
     },
  },
  {
    label: '预算金额',
    field: 'money',
    component: 'InputNumber',
  },
  {
    label: '需求描述',
    field: 'content',
    component: 'JEditor',
  },
  {
    label: '报名人数',
    field: 'number',
    component: 'InputNumber',
  },
  {
    label: '会员ID',
    field: 'memberId',
    component: 'InputNumber',
  },
  {
    label: '公司ID',
    field: 'companyId',
    component: 'InputNumber',
  },
  {
    label: '排序',
    field: 'sort',
    component: 'InputNumber',
  },
  {
    label: '备注',
    field: 'remark',
    component: 'Input',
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
  {
    label: '状态',
    field: 'status',
    component: 'Input',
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