<template>
  <a-spin :spinning="confirmLoading">
    <a-form ref="formRef" class="antd-modal-form" :labelCol="labelCol" :wrapperCol="wrapperCol">
      <a-row>
        <a-col :span="24">
          <a-form-item label="区域" v-bind="validateInfos.restHost">
            <a-input v-model:value="formData.restHost" placeholder="请输入区域" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="common key" v-bind="validateInfos.appKey">
            <a-input v-model:value="formData.appKey" placeholder="请输入common key" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="私聊A方" v-bind="validateInfos.userAId">
            <a-input v-model:value="formData.userAId" placeholder="请输入私聊A方" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="私聊B方" v-bind="validateInfos.userBId">
            <a-input v-model:value="formData.userBId" placeholder="请输入私聊B方" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="群聊ID" v-bind="validateInfos.groupId">
            <a-input v-model:value="formData.groupId" placeholder="请输入群聊ID" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="岗位ID" v-bind="validateInfos.positionId">
            <a-input v-model:value="formData.positionId" placeholder="请输入岗位ID" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="类型：text、audio、image、video" v-bind="validateInfos.type">
            <a-input v-model:value="formData.type" placeholder="请输入类型：text、audio、image、video" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="消息ID" v-bind="validateInfos.messageId">
            <a-input v-model:value="formData.messageId" placeholder="请输入消息ID" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="发送者ID" v-bind="validateInfos.senderId">
            <a-input v-model:value="formData.senderId" placeholder="请输入发送者ID" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="接收者ID" v-bind="validateInfos.receiverId">
            <a-input v-model:value="formData.receiverId" placeholder="请输入接收者ID" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="发送时间" v-bind="validateInfos.sendTime">
		        <a-date-picker placeholder="请选择发送时间" v-model:value="formData.sendTime" value-format="YYYY-MM-DD"  style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="文本内容" v-bind="validateInfos.texts">
            <a-input v-model:value="formData.texts" placeholder="请输入文本内容" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="名称，针对非文本" v-bind="validateInfos.name">
            <a-input v-model:value="formData.name" placeholder="请输入名称，针对非文本" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="内容类型：audio/m4a,image/jpeg,video/mp4等" v-bind="validateInfos.contentType">
            <a-input v-model:value="formData.contentType" placeholder="请输入内容类型：audio/m4a,image/jpeg,video/mp4等" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="url地址，图片或者视频地址" v-bind="validateInfos.url">
            <a-input v-model:value="formData.url" placeholder="请输入url地址，图片或者视频地址" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="封面地址,针对视频" v-bind="validateInfos.coverUrl">
            <a-input v-model:value="formData.coverUrl" placeholder="请输入封面地址,针对视频" :disabled="disabled"></a-input>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="时长，视频、音频" v-bind="validateInfos.duration">
	          <a-input-number v-model:value="formData.duration" placeholder="请输入时长，视频、音频" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="宽度" v-bind="validateInfos.width">
	          <a-input-number v-model:value="formData.width" placeholder="请输入宽度" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="高度" v-bind="validateInfos.height">
	          <a-input-number v-model:value="formData.height" placeholder="请输入高度" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="大小" v-bind="validateInfos.size">
	          <a-input-number v-model:value="formData.size" placeholder="请输入大小" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="内容信息" v-bind="validateInfos.payload">
	          <a-textarea v-model:value="formData.payload" rows="4" placeholder="请输入内容信息" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="排序" v-bind="validateInfos.sort">
	          <a-input-number v-model:value="formData.sort" placeholder="请输入排序" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="启用状态" v-bind="validateInfos.status">
	          <a-input-number v-model:value="formData.status" placeholder="请输入启用状态" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="tenantId" v-bind="validateInfos.tenantId">
	          <a-input-number v-model:value="formData.tenantId" placeholder="请输入tenantId" style="width: 100%" :disabled="disabled"/>
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="删除状态(0-正常,1-已删除)" v-bind="validateInfos.delFlag">
	          <a-input-number v-model:value="formData.delFlag" placeholder="请输入删除状态(0-正常,1-已删除)" style="width: 100%" :disabled="disabled"/>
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
  import { getValueType } from '/@/utils';
  import { saveOrUpdate } from '../UmsChatHistory.api';
  import { Form } from 'ant-design-vue';
  
  const props = defineProps({
    disabled: { type: Boolean, default: false },
  });
  const formRef = ref();
  const useForm = Form.useForm;
  const emit = defineEmits(['register', 'ok']);
  const formData = reactive<Record<string, any>>({
    id: '',
    restHost: '',   
    appKey: '',   
    userAId: '',   
    userBId: '',   
    groupId: '',   
    positionId: '',   
    type: '',   
    messageId: '',   
    senderId: '',   
    receiverId: '',   
    sendTime: '',   
    texts: '',   
    name: '',   
    contentType: '',   
    url: '',   
    coverUrl: '',   
    duration: undefined,
    width: undefined,
    height: undefined,
    size: undefined,
    payload: '',   
    sort: undefined,
    status: undefined,
    tenantId: undefined,
    delFlag: undefined,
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
