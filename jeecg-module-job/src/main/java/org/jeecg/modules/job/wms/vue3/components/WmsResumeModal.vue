<template>
  <BasicModal v-bind="$attrs" @register="registerModal" destroyOnClose :title="title" :width="800" @ok="handleSubmit">
      <BasicForm @register="registerForm" ref="formRef"/>
  <!-- 子表单区域 -->
    <a-tabs v-model:activeKey="activeKey" @change="handleChangeTabs">
      <a-tab-pane tab="项目经历" key="wmsProExp" :forceRender="true">
        <JVxeTable
          keep-source
          resizable
          ref="wmsProExp"
          :loading="wmsProExpTable.loading"
          :columns="wmsProExpTable.columns"
          :dataSource="wmsProExpTable.dataSource"
          :height="340"
          :rowNumber="true"
          :rowSelection="true"
          :disabled="formDisabled"
          :toolbar="true"
          />
      </a-tab-pane>
      <a-tab-pane tab="工作经历" key="wmsWorkExp" :forceRender="true">
        <JVxeTable
          keep-source
          resizable
          ref="wmsWorkExp"
          :loading="wmsWorkExpTable.loading"
          :columns="wmsWorkExpTable.columns"
          :dataSource="wmsWorkExpTable.dataSource"
          :height="340"
          :rowNumber="true"
          :rowSelection="true"
          :disabled="formDisabled"
          :toolbar="true"
          />
      </a-tab-pane>
      <a-tab-pane tab="教育经历" key="wmsEduExp" :forceRender="true">
        <JVxeTable
          keep-source
          resizable
          ref="wmsEduExp"
          :loading="wmsEduExpTable.loading"
          :columns="wmsEduExpTable.columns"
          :dataSource="wmsEduExpTable.dataSource"
          :height="340"
          :rowNumber="true"
          :rowSelection="true"
          :disabled="formDisabled"
          :toolbar="true"
          />
      </a-tab-pane>
      <a-tab-pane tab="工作经历" key="wmsJobExpect" :forceRender="true">
        <JVxeTable
          keep-source
          resizable
          ref="wmsJobExpect"
          :loading="wmsJobExpectTable.loading"
          :columns="wmsJobExpectTable.columns"
          :dataSource="wmsJobExpectTable.dataSource"
          :height="340"
          :rowNumber="true"
          :rowSelection="true"
          :disabled="formDisabled"
          :toolbar="true"
          />
      </a-tab-pane>
      <a-tab-pane tab="简历附件" key="wmsResumeFile" :forceRender="true">
        <JVxeTable
          keep-source
          resizable
          ref="wmsResumeFile"
          :loading="wmsResumeFileTable.loading"
          :columns="wmsResumeFileTable.columns"
          :dataSource="wmsResumeFileTable.dataSource"
          :height="340"
          :rowNumber="true"
          :rowSelection="true"
          :disabled="formDisabled"
          :toolbar="true"
          />
      </a-tab-pane>
    </a-tabs>
  </BasicModal>
</template>

<script lang="ts" setup>
    import {ref, computed, unref,reactive} from 'vue';
    import {BasicModal, useModalInner} from '/@/components/Modal';
    import {BasicForm, useForm} from '/@/components/Form/index';
    import { JVxeTable } from '/@/components/jeecg/JVxeTable'
    import { useJvxeMethod } from '/@/hooks/system/useJvxeMethods.ts'
    import {formSchema,wmsProExpColumns,wmsWorkExpColumns,wmsEduExpColumns,wmsJobExpectColumns,wmsResumeFileColumns} from '../WmsResume.data';
    import {saveOrUpdate,wmsProExpList,wmsWorkExpList,wmsEduExpList,wmsJobExpectList,wmsResumeFileList} from '../WmsResume.api';
    import { VALIDATE_FAILED } from '/@/utils/common/vxeUtils'
    // Emits声明
    const emit = defineEmits(['register','success']);
    const isUpdate = ref(true);
    const formDisabled = ref(false);
    const refKeys = ref(['wmsProExp', 'wmsWorkExp', 'wmsEduExp', 'wmsJobExpect', 'wmsResumeFile', ]);
    const activeKey = ref('wmsProExp');
    const wmsProExp = ref();
    const wmsWorkExp = ref();
    const wmsEduExp = ref();
    const wmsJobExpect = ref();
    const wmsResumeFile = ref();
    const tableRefs = {wmsProExp, wmsWorkExp, wmsEduExp, wmsJobExpect, wmsResumeFile, };
    const wmsProExpTable = reactive({
          loading: false,
          dataSource: [],
          columns:wmsProExpColumns
    })
    const wmsWorkExpTable = reactive({
          loading: false,
          dataSource: [],
          columns:wmsWorkExpColumns
    })
    const wmsEduExpTable = reactive({
          loading: false,
          dataSource: [],
          columns:wmsEduExpColumns
    })
    const wmsJobExpectTable = reactive({
          loading: false,
          dataSource: [],
          columns:wmsJobExpectColumns
    })
    const wmsResumeFileTable = reactive({
          loading: false,
          dataSource: [],
          columns:wmsResumeFileColumns
    })
    //表单配置
    const [registerForm, {setProps,resetFields, setFieldsValue, validate}] = useForm({
        //labelWidth: 150,
        schemas: formSchema,
        showActionButtonGroup: false,
        baseColProps: {span: 24}
    });
     //表单赋值
    const [registerModal, {setModalProps, closeModal}] = useModalInner(async (data) => {
        //重置表单
        await reset();
        setModalProps({confirmLoading: false,showCancelBtn:data?.showFooter,showOkBtn:data?.showFooter});
        isUpdate.value = !!data?.isUpdate;
        formDisabled.value = !data?.showFooter;
        if (unref(isUpdate)) {
            //表单赋值
            await setFieldsValue({
                ...data.record,
            });
             requestSubTableData(wmsProExpList, {id:data?.record?.id}, wmsProExpTable)
             requestSubTableData(wmsWorkExpList, {id:data?.record?.id}, wmsWorkExpTable)
             requestSubTableData(wmsEduExpList, {id:data?.record?.id}, wmsEduExpTable)
             requestSubTableData(wmsJobExpectList, {id:data?.record?.id}, wmsJobExpectTable)
             requestSubTableData(wmsResumeFileList, {id:data?.record?.id}, wmsResumeFileTable)
        }
        // 隐藏底部时禁用整个表单
       setProps({ disabled: !data?.showFooter })
    });
    //方法配置
    const [handleChangeTabs,handleSubmit,requestSubTableData,formRef] = useJvxeMethod(requestAddOrEdit,classifyIntoFormData,tableRefs,activeKey,refKeys);

    //设置标题
    const title = computed(() => (!unref(isUpdate) ? '新增' : '编辑'));

    async function reset(){
      await resetFields();
      activeKey.value = 'wmsProExp';
      wmsProExpTable.dataSource = [];
      wmsWorkExpTable.dataSource = [];
      wmsEduExpTable.dataSource = [];
      wmsJobExpectTable.dataSource = [];
      wmsResumeFileTable.dataSource = [];
    }
    function classifyIntoFormData(allValues) {
         let main = Object.assign({}, allValues.formValue)
         return {
           ...main, // 展开
           wmsProExpList: allValues.tablesValue[0].tableData,
           wmsWorkExpList: allValues.tablesValue[1].tableData,
           wmsEduExpList: allValues.tablesValue[2].tableData,
           wmsJobExpectList: allValues.tablesValue[3].tableData,
           wmsResumeFileList: allValues.tablesValue[4].tableData,
         }
       }
    //表单提交事件
    async function requestAddOrEdit(values) {
        try {
            setModalProps({confirmLoading: true});
            //提交表单
            await saveOrUpdate(values, isUpdate.value);
            //关闭弹窗
            closeModal();
            //刷新列表
            emit('success');
        } finally {
            setModalProps({confirmLoading: false});
        }
    }
</script>

<style lang="less" scoped>
	/** 时间和数字输入框样式 */
    :deep(.ant-input-number){
		width: 100%
	}

	:deep(.ant-calendar-picker){
		width: 100%
	}
</style>