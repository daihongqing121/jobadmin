<template>
  <a-spin :spinning="confirmLoading">
    <a-form ref="formRef" class="antd-modal-form" :labelCol="labelCol" :wrapperCol="wrapperCol">
      <a-row>
        <a-col :span="24">
          <a-form-item label="会员ID" v-bind="validateInfos.memberId">
            <a-input v-model:value="formData.memberId" placeholder="请输入会员ID" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="提现金额" v-bind="validateInfos.money">
	          <a-input-number v-model:value="formData.money" placeholder="请输入提现金额" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="提现前余额" v-bind="validateInfos.lastBalance">
	          <a-input-number v-model:value="formData.lastBalance" placeholder="请输入提现前余额" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="提现后余额" v-bind="validateInfos.balance">
	          <a-input-number v-model:value="formData.balance" placeholder="请输入提现后余额" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="提现状态:0-待审核，1-审核通过，2-审核失败" v-bind="validateInfos.withdrawStatus">
	          <j-dict-select-tag v-model:value="formData.withdrawStatus" dictCode="withdraw_status" placeholder="请选择提现状态:0-待审核，1-审核通过，2-审核失败" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="提现失败原因" v-bind="validateInfos.reason">
            <a-input v-model:value="formData.reason" placeholder="请输入提现失败原因" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="账户类型：0-支付宝，1-微信，2-银联" v-bind="validateInfos.accountType">
	          <j-dict-select-tag v-model:value="formData.accountType" dictCode="account_type" placeholder="请选择账户类型：0-支付宝，1-微信，2-银联" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="提现账号（账号信息、银行卡号等）" v-bind="validateInfos.withdrawAccount">
            <a-input v-model:value="formData.withdrawAccount" placeholder="请输入提现账号（账号信息、银行卡号等）" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="关联名称（支付宝-实名，微信-昵称，银联-持卡人）" v-bind="validateInfos.withdrawName">
            <a-input v-model:value="formData.withdrawName" placeholder="请输入关联名称（支付宝-实名，微信-昵称，银联-持卡人）" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="银行名称" v-bind="validateInfos.bankName">
            <a-input v-model:value="formData.bankName" placeholder="请输入银行名称" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="支行信息" v-bind="validateInfos.bankBranchName">
            <a-input v-model:value="formData.bankBranchName" placeholder="请输入支行信息" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
      </a-row>
    </a-form>
  </a-spin>
</template>

<script lang="ts" setup>
  import { ref, reactive, defineExpose, nextTick, defineProps, computed } from 'vue';
  import { defHttp } from '/@/utils/http/axios';
  import { useMessage } from '/@/hooks/web/useMessage';
  import moment from 'moment';
  import JDictSelectTag from '/@/components/Form/src/jeecg/components/JDictSelectTag.vue';
  import { getValueType } from '/@/utils';
  import { saveOrUpdate } from '../UmsWithdraw.api';
  import { Form } from 'ant-design-vue';
  
  const props = defineProps({
    disabled: { type: Boolean, default: false },
  });
  const formRef = ref();
  const useForm = Form.useForm;
  const emit = defineEmits(['register', 'ok']);
  const formData = reactive<Record<string, any>>({
    id: '',
    memberId: '',   
    money: undefined,
    lastBalance: undefined,
    balance: undefined,
    withdrawStatus: undefined,
    reason: '',   
    accountType: undefined,
    withdrawAccount: '',   
    withdrawName: '',   
    bankName: '',   
    bankBranchName: '',   
  });
  const { createMessage } = useMessage();
  const labelCol = ref<any>({ xs: { span: 24 }, sm: { span: 5 } });
  const wrapperCol = ref<any>({ xs: { span: 24 }, sm: { span: 16 } });
  const confirmLoading = ref<boolean>(false);
  //表单验证
  const validatorRules = {
  };
  const { resetFields, validate, validateInfos } = useForm(formData, validatorRules, { immediate: true });
  
  /**
   * 新增
   */
  function add() {
    edit({});
  }

  /**
   * 编辑
   */
  function edit(record) {
    nextTick(() => {
      resetFields();
      //赋值
      Object.assign(formData, record);
    });
  }

  /**
   * 提交数据
   */
  async function submitForm() {
    // 触发表单验证
    await validate();
    confirmLoading.value = true;
    const isUpdate = ref<boolean>(false);
    //时间格式化
    let model = formData;
    if (model.id) {
      isUpdate.value = true;
    }
    //循环数据
    for (let data in model) {
      //如果该数据是数组并且是字符串类型
      if (model[data] instanceof Array) {
        let valueType = getValueType(formRef.value.getProps, data);
        //如果是字符串类型的需要变成以逗号分割的字符串
        if (valueType === 'string') {
          model[data] = model[data].join(',');
        }
      }
    }
    await saveOrUpdate(model, isUpdate.value)
      .then((res) => {
        if (res.success) {
          createMessage.success(res.message);
          emit('ok');
        } else {
          createMessage.warning(res.message);
        }
      })
      .finally(() => {
        confirmLoading.value = false;
      });
  }


  defineExpose({
    add,
    edit,
    submitForm,
  });
</script>

<style lang="less" scoped>
  .antd-modal-form {
    height: 500px !important;
    overflow-y: auto;
    padding: 24px 24px 24px 24px;
  }
</style>
