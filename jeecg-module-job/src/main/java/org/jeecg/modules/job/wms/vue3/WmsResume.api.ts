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
export const wmsProExpList = Api.wmsProExpList;
/**
 * 查询子表数据
 * @param params
 */
export const wmsWorkExpList = Api.wmsWorkExpList;
/**
 * 查询子表数据
 * @param params
 */
export const wmsEduExpList = Api.wmsEduExpList;
/**
 * 查询子表数据
 * @param params
 */
export const wmsJobExpectList = Api.wmsJobExpectList;
/**
 * 查询子表数据
 * @param params
 */
export const wmsResumeFileList = Api.wmsResumeFileList;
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
