import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '课程名称',
    align:"center",
    dataIndex: 'name'
   },
   {
    title: '图片地址',
    align:"center",
    dataIndex: 'url',
    customRender:render.renderImage,
   },
   {
    title: '简介',
    align:"center",
    dataIndex: 'brief'
   },
   {
    title: '开课时间',
    align:"center",
    dataIndex: 'startTime',
    customRender:({text}) =>{
      return !text?"":(text.length>10?text.substr(0,10):text)
    },
   },
   {
    title: '开课老师',
    align:"center",
    dataIndex: 'teachers'
   },
   {
    title: '上课地点',
    align:"center",
    dataIndex: 'address'
   },
   {
    title: '课程介绍',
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
    dataIndex: 'status_dictText'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
	{
      label: "课程名称",
      field: 'name',
      component: 'Input',
      colProps: {span: 6},
 	},
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '课程名称',
    field: 'name',
    component: 'Input',
  },
  {
    label: '图片地址',
    field: 'url',
     component: 'JImageUpload',
     componentProps:{
      },
  },
  {
    label: '简介',
    field: 'brief',
    component: 'InputTextArea',
  },
  {
    label: '开课时间',
    field: 'startTime',
    component: 'DatePicker',
  },
  {
    label: '开课老师',
    field: 'teachers',
    component: 'Input',
  },
  {
    label: '上课地点',
    field: 'address',
    component: 'Input',
  },
  {
    label: '课程介绍',
    field: 'content',
    component: 'JEditor',
  },
  {
    label: '报名人数',
    field: 'number',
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
    component: 'JDictSelectTag',
    componentProps:{
        dictCode:""
     },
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