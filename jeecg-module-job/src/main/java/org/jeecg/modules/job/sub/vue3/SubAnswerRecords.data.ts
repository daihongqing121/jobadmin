import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: 'userId',
    align:"center",
    dataIndex: 'userId'
   },
   {
    title: '阶段ID',
    align:"center",
    dataIndex: 'phaseId'
   },
   {
    title: '题目ID',
    align:"center",
    dataIndex: 'titleId'
   },
   {
    title: '选择答案',
    align:"center",
    dataIndex: 'answer'
   },
   {
    title: '是否答对',
    align:"center",
    dataIndex: 'result'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: 'userId',
    field: 'userId',
    component: 'Input',
  },
  {
    label: '阶段ID',
    field: 'phaseId',
    component: 'Input',
  },
  {
    label: '题目ID',
    field: 'titleId',
    component: 'Input',
  },
  {
    label: '选择答案',
    field: 'answer',
    component: 'Input',
  },
  {
    label: '是否答对',
    field: 'result',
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