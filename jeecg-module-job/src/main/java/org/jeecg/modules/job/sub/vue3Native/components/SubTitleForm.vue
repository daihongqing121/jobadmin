<template>
  <a-spin :spinning="loading">
    <a-form v-bind="formItemLayout">
      <a-row>
        <a-col :span="24">
          <a-form-item label="题目名称" v-bind="validateInfos.title">
            <a-input v-model:value="formData.title" placeholder="请输入题目名称" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="题目类型" v-bind="validateInfos.subType">
	          <j-dict-select-tag v-model:value="formData.subType" dictCode="sub_type" placeholder="请选择题目类型" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="排序" v-bind="validateInfos.sort">
	          <a-input-number v-model:value="formData.sort" placeholder="请输入排序" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
      </a-row>
    </a-form>

		<!-- 子表单区域 -->
    <a-tabs v-model:activeKey="activeKey">
      <a-tab-pane tab="题目选项" key="subSelect" :forceRender="true">
        <j-vxe-table
          :keep-source="true"
          ref="subSelectTableRef"
          :loading="subSelectTable.loading"
          :columns="subSelectTable.columns"
          :dataSource="subSelectTable.dataSource"
          :maxHeight="300"
          :disabled="formDisabled"
          :rowNumber="true"
          :rowSelection="true"
          :toolbar="true"/>
      </a-tab-pane>
      <a-tab-pane tab="题目答案" key="subAnswer" :forceRender="true">
        <sub-answer-form ref="subAnswerFormRef" :disabled="formDisabled"></sub-answer-form>
      </a-tab-pane>
    </a-tabs>
  </a-spin>
</template>

<script lang="ts">
  import { defineComponent, ref, reactive, computed, toRaw } from 'vue';
  import { useValidateAntFormAndTable } from '/@/hooks/system/useJvxeMethods';
  import { querySubSelectListByMainId, queryDataById, saveOrUpdate } from '../SubTitle.api';
  import SubAnswerForm from './SubAnswerForm.vue'
  import { JVxeTable } from '/@/components/jeecg/JVxeTable';
  import {subSelectColumns} from '../SubTitle.data';
  import JDictSelectTag from '/@/components/Form/src/jeecg/components/JDictSelectTag.vue';
  import { Form } from 'ant-design-vue';
  const useForm = Form.useForm;

  export default defineComponent({
    name: "SubTitleForm",
    components:{
      JDictSelectTag,
      JVxeTable,
      SubAnswerForm,
    },
    props:{
      disabled:{
        type: Boolean,
        default: false
      }
    },
    emits:['success'],
    setup(props, {emit}) {
      const loading = ref(false);
      const subSelectTableRef = ref();
      const subSelectTable = reactive<Record<string, any>>({
        loading: false,
        columns: subSelectColumns,
        dataSource: []
      });
      const subAnswerFormRef = ref();
      const activeKey = ref('subSelect');
      const formData = reactive<Record<string, any>>({
        id: '',
        title: '',
        subType: '',
        sort: '',
      });

      //表单验证
      const validatorRules = reactive({
      });
      const {resetFields, validate, validateInfos} = useForm(formData, validatorRules, {immediate: true});
      const dbData = {};
      const formItemLayout = {
        labelCol: {xs: {span: 24}, sm: {span: 5}},
        wrapperCol: {xs: {span: 24}, sm: {span: 16}},
      };

      const formDisabled = computed(() => {
        return props.disabled;
      });

      function add() {
        resetFields();
        subSelectTable.dataSource = [];
        subAnswerFormRef.value.initFormData();
      }

      async function edit(row) {
        //主表数据
        await queryMainData(row.id);
        //子表数据
        const subSelectDataList = await querySubSelectListByMainId(row['id']);
        subSelectTable.dataSource = [...subSelectDataList];
        await subAnswerFormRef.value.initFormData(row['id']);
      }

      async function queryMainData(id) {
        const row = await queryDataById(id);
        Object.keys(row).map(k => {
          formData[k] = row[k];
        });
      }

      const {getSubFormAndTableData, transformData} = useValidateAntFormAndTable(activeKey, {
        'subSelect': subSelectTableRef,
        'subAnswer': subAnswerFormRef,
      });

      async function getFormData() {
        await validate();
        return transformData(toRaw(formData))
      }

      async function submitForm() {
        const mainData = await getFormData();
        const subData = await getSubFormAndTableData();
        const values = Object.assign({}, dbData, mainData, subData);
        console.log('表单提交数据', values)
        const isUpdate = values.id ? true : false
        await saveOrUpdate(values, isUpdate);
        //关闭弹窗
        emit('success');
      }
      
      function setFieldsValue(values) {
        if(values){
          Object.keys(values).map(k=>{
            formData[k] = values[k];
          });
        }
      }

      /**
       * 值改变事件触发-树控件回调
       * @param key
       * @param value
       */
      function handleFormChange(key, value) {
        formData[key] = value;
      }


      return {
        subSelectTableRef,
        subSelectTable,
        subAnswerFormRef,
        validatorRules,
        validateInfos,
        activeKey,
        loading,
        formData,
        setFieldsValue,
        handleFormChange,
        formItemLayout,
        formDisabled,
        getFormData,
        submitForm,
        add,
        edit
      }
    }
  });
</script>