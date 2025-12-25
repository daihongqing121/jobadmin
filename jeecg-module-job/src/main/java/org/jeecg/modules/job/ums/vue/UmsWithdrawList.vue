<template>
  <a-card :bordered="false">
    <!-- 查询区域 -->
    <div class="table-page-search-wrapper">
      <a-form layout="inline" @keyup.enter.native="searchQuery">
        <a-row :gutter="24">
          <a-col :xl="6" :lg="7" :md="8" :sm="24">
            <a-form-item label="会员ID">
              <a-input placeholder="请输入会员ID" v-model="queryParam.memberId"></a-input>
            </a-form-item>
          </a-col>
          <a-col :xl="6" :lg="7" :md="8" :sm="24">
            <a-form-item label="提现状态:0-待审核，1-审核通过，2-审核失败">
              <j-dict-select-tag placeholder="请选择提现状态:0-待审核，1-审核通过，2-审核失败" v-model="queryParam.withdrawStatus" dictCode="withdraw_status"/>
            </a-form-item>
          </a-col>
          <template v-if="toggleSearchStatus">
            <a-col :xl="6" :lg="7" :md="8" :sm="24">
              <a-form-item label="账户类型：0-支付宝，1-微信，2-银联">
                <j-dict-select-tag placeholder="请选择账户类型：0-支付宝，1-微信，2-银联" v-model="queryParam.accountType" dictCode="account_type"/>
              </a-form-item>
            </a-col>
            <a-col :xl="6" :lg="7" :md="8" :sm="24">
              <a-form-item label="提现账号（账号信息、银行卡号等）">
                <a-input placeholder="请输入提现账号（账号信息、银行卡号等）" v-model="queryParam.withdrawAccount"></a-input>
              </a-form-item>
            </a-col>
          </template>
          <a-col :xl="6" :lg="7" :md="8" :sm="24">
            <span style="float: left;overflow: hidden;" class="table-page-search-submitButtons">
              <a-button type="primary" @click="searchQuery" icon="search">查询</a-button>
              <a-button type="primary" @click="searchReset" icon="reload" style="margin-left: 8px">重置</a-button>
              <a @click="handleToggleSearch" style="margin-left: 8px">
                {{ toggleSearchStatus ? '收起' : '展开' }}
                <a-icon :type="toggleSearchStatus ? 'up' : 'down'"/>
              </a>
            </span>
          </a-col>
        </a-row>
      </a-form>
    </div>
    <!-- 查询区域-END -->

    <!-- 操作按钮区域 -->
    <div class="table-operator">
      <a-button @click="handleAdd" type="primary" icon="plus">新增</a-button>
      <a-button type="primary" icon="download" @click="handleExportXls('用户提现')">导出</a-button>
      <a-upload name="file" :showUploadList="false" :multiple="false" :headers="tokenHeader" :action="importExcelUrl" @change="handleImportExcel">
        <a-button type="primary" icon="import">导入</a-button>
      </a-upload>
      <!-- 高级查询区域 -->
      <j-super-query :fieldList="superFieldList" ref="superQueryModal" @handleSuperQuery="handleSuperQuery"></j-super-query>
      <a-dropdown v-if="selectedRowKeys.length > 0">
        <a-menu slot="overlay">
          <a-menu-item key="1" @click="batchDel"><a-icon type="delete"/>删除</a-menu-item>
        </a-menu>
        <a-button style="margin-left: 8px"> 批量操作 <a-icon type="down" /></a-button>
      </a-dropdown>
    </div>

    <!-- table区域-begin -->
    <div>
      <div class="ant-alert ant-alert-info" style="margin-bottom: 16px;">
        <i class="anticon anticon-info-circle ant-alert-icon"></i> 已选择 <a style="font-weight: 600">{{ selectedRowKeys.length }}</a>项
        <a style="margin-left: 24px" @click="onClearSelected">清空</a>
      </div>

      <a-table
        ref="table"
        size="middle"
        :scroll="{x:true}"
        bordered
        rowKey="id"
        :columns="columns"
        :dataSource="dataSource"
        :pagination="ipagination"
        :loading="loading"
        :rowSelection="{selectedRowKeys: selectedRowKeys, onChange: onSelectChange}"
        class="j-table-force-nowrap"
        @change="handleTableChange">

        <template slot="htmlSlot" slot-scope="text">
          <div v-html="text"></div>
        </template>
        <template slot="imgSlot" slot-scope="text,record">
          <span v-if="!text" style="font-size: 12px;font-style: italic;">无图片</span>
          <img v-else :src="getImgView(text)" :preview="record.id" height="25px" alt="" style="max-width:80px;font-size: 12px;font-style: italic;"/>
        </template>
        <template slot="fileSlot" slot-scope="text">
          <span v-if="!text" style="font-size: 12px;font-style: italic;">无文件</span>
          <a-button
            v-else
            :ghost="true"
            type="primary"
            icon="download"
            size="small"
            @click="downloadFile(text)">
            下载
          </a-button>
        </template>

        <span slot="action" slot-scope="text, record">
          <a @click="handleEdit(record)">编辑</a>

          <a-divider type="vertical" />
          <a-dropdown>
            <a class="ant-dropdown-link">更多 <a-icon type="down" /></a>
            <a-menu slot="overlay">
              <a-menu-item>
                <a @click="handleDetail(record)">详情</a>
              </a-menu-item>
              <a-menu-item>
                <a-popconfirm title="确定删除吗?" @confirm="() => handleDelete(record.id)">
                  <a>删除</a>
                </a-popconfirm>
              </a-menu-item>
            </a-menu>
          </a-dropdown>
        </span>

      </a-table>
    </div>

    <ums-withdraw-modal ref="modalForm" @ok="modalFormOk"></ums-withdraw-modal>
  </a-card>
</template>

<script>

  import '@/assets/less/TableExpand.less'
  import { mixinDevice } from '@/utils/mixin'
  import { JeecgListMixin } from '@/mixins/JeecgListMixin'
  import UmsWithdrawModal from './modules/UmsWithdrawModal'
  import {filterMultiDictText} from '@/components/dict/JDictSelectUtil'

  export default {
    name: 'UmsWithdrawList',
    mixins:[JeecgListMixin, mixinDevice],
    components: {
      UmsWithdrawModal
    },
    data () {
      return {
        description: '用户提现管理页面',
        // 表头
        columns: [
          {
            title: '#',
            dataIndex: '',
            key:'rowIndex',
            width:60,
            align:"center",
            customRender:function (t,r,index) {
              return parseInt(index)+1;
            }
          },
          {
            title:'会员ID',
            align:"center",
            dataIndex: 'memberId'
          },
          {
            title:'提现金额',
            align:"center",
            dataIndex: 'money'
          },
          {
            title:'提现前余额',
            align:"center",
            dataIndex: 'lastBalance'
          },
          {
            title:'提现后余额',
            align:"center",
            dataIndex: 'balance'
          },
          {
            title:'提现状态:0-待审核，1-审核通过，2-审核失败',
            align:"center",
            dataIndex: 'withdrawStatus_dictText'
          },
          {
            title:'提现失败原因',
            align:"center",
            dataIndex: 'reason'
          },
          {
            title:'账户类型：0-支付宝，1-微信，2-银联',
            align:"center",
            dataIndex: 'accountType_dictText'
          },
          {
            title:'提现账号（账号信息、银行卡号等）',
            align:"center",
            dataIndex: 'withdrawAccount'
          },
          {
            title:'关联名称（支付宝-实名，微信-昵称，银联-持卡人）',
            align:"center",
            dataIndex: 'withdrawName'
          },
          {
            title:'银行名称',
            align:"center",
            dataIndex: 'bankName'
          },
          {
            title:'支行信息',
            align:"center",
            dataIndex: 'bankBranchName'
          },
          {
            title: '操作',
            dataIndex: 'action',
            align:"center",
            fixed:"right",
            width:147,
            scopedSlots: { customRender: 'action' }
          }
        ],
        url: {
          list: "/ums/umsWithdraw/list",
          delete: "/ums/umsWithdraw/delete",
          deleteBatch: "/ums/umsWithdraw/deleteBatch",
          exportXlsUrl: "/ums/umsWithdraw/exportXls",
          importExcelUrl: "ums/umsWithdraw/importExcel",
          
        },
        dictOptions:{},
        superFieldList:[],
      }
    },
    created() {
    this.getSuperFieldList();
    },
    computed: {
      importExcelUrl: function(){
        return `${window._CONFIG['domianURL']}/${this.url.importExcelUrl}`;
      },
    },
    methods: {
      initDictConfig(){
      },
      getSuperFieldList(){
        let fieldList=[];
        fieldList.push({type:'string',value:'memberId',text:'会员ID',dictCode:''})
        fieldList.push({type:'BigDecimal',value:'money',text:'提现金额',dictCode:''})
        fieldList.push({type:'BigDecimal',value:'lastBalance',text:'提现前余额',dictCode:''})
        fieldList.push({type:'BigDecimal',value:'balance',text:'提现后余额',dictCode:''})
        fieldList.push({type:'int',value:'withdrawStatus',text:'提现状态:0-待审核，1-审核通过，2-审核失败',dictCode:'withdraw_status'})
        fieldList.push({type:'string',value:'reason',text:'提现失败原因',dictCode:''})
        fieldList.push({type:'int',value:'accountType',text:'账户类型：0-支付宝，1-微信，2-银联',dictCode:'account_type'})
        fieldList.push({type:'string',value:'withdrawAccount',text:'提现账号（账号信息、银行卡号等）',dictCode:''})
        fieldList.push({type:'string',value:'withdrawName',text:'关联名称（支付宝-实名，微信-昵称，银联-持卡人）',dictCode:''})
        fieldList.push({type:'string',value:'bankName',text:'银行名称',dictCode:''})
        fieldList.push({type:'string',value:'bankBranchName',text:'支行信息',dictCode:''})
        this.superFieldList = fieldList
      }
    }
  }
</script>
<style scoped>
  @import '~@assets/less/common.less';
</style>