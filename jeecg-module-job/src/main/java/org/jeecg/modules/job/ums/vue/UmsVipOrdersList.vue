<template>
  <a-card :bordered="false">
    <!-- 查询区域 -->
    <div class="table-page-search-wrapper">
      <a-form layout="inline" @keyup.enter.native="searchQuery">
        <a-row :gutter="24">
        </a-row>
      </a-form>
    </div>
    <!-- 查询区域-END -->

    <!-- 操作按钮区域 -->
    <div class="table-operator">
      <a-button @click="handleAdd" type="primary" icon="plus">新增</a-button>
      <a-button type="primary" icon="download" @click="handleExportXls('VIP订单')">导出</a-button>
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

    <ums-vip-orders-modal ref="modalForm" @ok="modalFormOk"></ums-vip-orders-modal>
  </a-card>
</template>

<script>

  import '@/assets/less/TableExpand.less'
  import { mixinDevice } from '@/utils/mixin'
  import { JeecgListMixin } from '@/mixins/JeecgListMixin'
  import UmsVipOrdersModal from './modules/UmsVipOrdersModal'

  export default {
    name: 'UmsVipOrdersList',
    mixins:[JeecgListMixin, mixinDevice],
    components: {
      UmsVipOrdersModal
    },
    data () {
      return {
        description: 'VIP订单管理页面',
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
            title:'订单编号',
            align:"center",
            dataIndex: 'ordersSn'
          },
          {
            title:'购买会员id',
            align:"center",
            dataIndex: 'memberId'
          },
          {
            title:'VIP id',
            align:"center",
            dataIndex: 'vipId'
          },
          {
            title:'VIP名称',
            align:"center",
            dataIndex: 'vipName'
          },
          {
            title:'订单原价',
            align:"center",
            dataIndex: 'totalAmount'
          },
          {
            title:'订单实付',
            align:"center",
            dataIndex: 'payAmount'
          },
          {
            title:'支付方式',
            align:"center",
            dataIndex: 'payType'
          },
          {
            title:'订单状态',
            align:"center",
            dataIndex: 'ordersStatus'
          },
          {
            title:'订单备注',
            align:"center",
            dataIndex: 'note'
          },
          {
            title:'订单来源',
            align:"center",
            dataIndex: 'sourceType'
          },
          {
            title:'软件版本',
            align:"center",
            dataIndex: 'sourceVersion'
          },
          {
            title:'tenantId',
            align:"center",
            dataIndex: 'tenantId'
          },
          {
            title:'删除状态(0-正常,1-已删除)',
            align:"center",
            dataIndex: 'delFlag'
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
          list: "/ums/umsVipOrders/list",
          delete: "/ums/umsVipOrders/delete",
          deleteBatch: "/ums/umsVipOrders/deleteBatch",
          exportXlsUrl: "/ums/umsVipOrders/exportXls",
          importExcelUrl: "ums/umsVipOrders/importExcel",
          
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
        fieldList.push({type:'string',value:'ordersSn',text:'订单编号',dictCode:''})
        fieldList.push({type:'string',value:'memberId',text:'购买会员id',dictCode:''})
        fieldList.push({type:'string',value:'vipId',text:'VIP id',dictCode:''})
        fieldList.push({type:'string',value:'vipName',text:'VIP名称',dictCode:''})
        fieldList.push({type:'BigDecimal',value:'totalAmount',text:'订单原价',dictCode:''})
        fieldList.push({type:'BigDecimal',value:'payAmount',text:'订单实付',dictCode:''})
        fieldList.push({type:'int',value:'payType',text:'支付方式',dictCode:''})
        fieldList.push({type:'int',value:'ordersStatus',text:'订单状态',dictCode:''})
        fieldList.push({type:'string',value:'note',text:'订单备注',dictCode:''})
        fieldList.push({type:'int',value:'sourceType',text:'订单来源',dictCode:''})
        fieldList.push({type:'string',value:'sourceVersion',text:'软件版本',dictCode:''})
        fieldList.push({type:'int',value:'tenantId',text:'tenantId',dictCode:''})
        fieldList.push({type:'int',value:'delFlag',text:'删除状态(0-正常,1-已删除)',dictCode:''})
        this.superFieldList = fieldList
      }
    }
  }
</script>
<style scoped>
  @import '~@assets/less/common.less';
</style>