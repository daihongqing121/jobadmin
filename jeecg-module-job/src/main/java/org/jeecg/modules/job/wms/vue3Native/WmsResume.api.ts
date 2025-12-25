import {defHttp} from '/@/utils/http/axios';
import { useMessage } from "/@/hooks/web/useMessage";

const { createConfirm } = useMessage();

enum Api {
  list = '/wms/wmsResume/list',
  save='/wms/wmsResume/add',
  edit='/wms/wmsResume/edit',
  deleteOne = '/wms/wmsResume/delete',
  deleteBatch = '/wms/wmsResume/deleteBatch',
  importExcel = '/wms/wmsResume/importExcel',
  exportXls = '/wms/wmsResume/exportXls',
  queryDataById = '/wms/wmsResume/queryById',
  wmsProExpList = '/wms/wmsResume/queryWmsProExpByMainId',
  wmsWorkExpList = '/wms/wmsResume/queryWmsWorkExpByMainId',
  wmsEduExpList = '/wms/wmsResume/queryWmsEduExpByMainId',
  wmsJobExpectList = '/wms/wmsResume/queryWmsJobExpectByMainId',
  wmsResumeFileList = '/wms/wmsResume/queryWmsResumeFileByMainId',
}
/**
 * 导出api
 * @param params
 */
export const getExportUrl = Api.exportXls;

/**
 * 导入api
 */
export const getImportUrl = Api.importExcel;

/**
 * 查询子表数据
 * @param params
 */
export const queryWmsProExpListByMainId = (id) => defHttp.get({url: Api.wmsProExpList, params:{ id }});
/**
 * 查询子表数据
 * @param params
 */
export const queryWmsWorkExpListByMainId = (id) => defHttp.get({url: Api.wmsWorkExpList, params:{ id }});
/**
 * 查询子表数据
 * @param params
 */
export const queryWmsEduExpListByMainId = (id) => defHttp.get({url: Api.wmsEduExpList, params:{ id }});
/**
 * 查询子表数据
 * @param params
 */
export const queryWmsJobExpectListByMainId = (id) => defHttp.get({url: Api.wmsJobExpectList, params:{ id }});
/**
 * 查询子表数据
 * @param params
 */
export const queryWmsResumeFileListByMainId = (id) => defHttp.get({url: Api.wmsResumeFileList, params:{ id }});

/**
 * 列表接口
 * @param params
 */
export const list = (params) =>
  defHttp.get({url: Api.list, params});

/**
 * 删除单个
 */
export const deleteOne = (params,handleSuccess) => {
  return defHttp.delete({url: Api.deleteOne, params}, {joinParamsToUrl: true}).then(() => {
    handleSuccess();
  });
}
/**
 * 批量删除
 * @param params
 */
export const batchDelete = (params, handleSuccess) => {
  createConfirm({
    iconType: 'warning',
    title: '确认删除',
    content: '是否删除选中数据',
    okText: '确认',
    cancelText: '取消',
    onOk: () => {
      return defHttp.delete({url: Api.deleteBatch, data: params}, {joinParamsToUrl: true}).then(() => {
        handleSuccess();
      });
    }
  });
}
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdate = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({url: url, params});
}

/**
* 根据id查询数据
* @param params
*/
export const queryDataById = (id) => defHttp.get({url: Api.queryDataById, params:{ id }});

