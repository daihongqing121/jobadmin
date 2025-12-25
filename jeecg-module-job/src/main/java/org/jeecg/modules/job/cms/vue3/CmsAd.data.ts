import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '标题',
    align:"center",
    dataIndex: 'title'
   },
   {
    title: '图片地址',
    align:"center",
    dataIndex: 'pic',
    customRender:render.renderImage,
   },
   {
    title: 'URL链接类型',
    align:"center",
    dataIndex: 'urlType_dictText'
   },
   {
    title: '跳转链接',
    align:"center",
    dataIndex: 'openUrl'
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
];
//查询数据
export const searchFormSchema: FormSchema[] = [
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '标题',
    field: 'title',
    component: 'Input',
  },
  {
    label: '图片地址',
    field: 'pic',
     component: 'JImageUpload',
     componentProps:{
      },
  },
  {
    label: 'URL链接类型',
    field: 'urlType',
    component: 'JDictSelectTag',
    componentProps:{
        dictCode:"url_type"
     },
  },
  {
    label: '跳转链接',
    field: 'openUrl',
    component: 'Input',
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