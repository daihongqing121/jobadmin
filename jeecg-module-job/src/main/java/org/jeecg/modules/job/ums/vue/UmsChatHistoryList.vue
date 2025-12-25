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
      <a-button type="primary" icon="download" @click="handleExportXls('聊天记录')">导出</a-button>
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

    <ums-chat-history-modal ref="modalForm" @ok="modalFormOk"></ums-chat-history-modal>
  </a-card>
</template>

<script>

  import '@/assets/less/TableExpand.less'
  import { mixinDevice } from '@/utils/mixin'
  import { JeecgListMixin } from '@/mixins/JeecgListMixin'
  import UmsChatHistoryModal from './modules/UmsChatHistoryModal'

  export default {
    name: 'UmsChatHistoryList',
    mixins:[JeecgListMixin, mixinDevice],
    components: {
      UmsChatHistoryModal
    },
    data () {
      return {
        description: '聊天记录管理页面',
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
            title:'区域',
            align:"center",
            dataIndex: 'restHost'
          },
          {
            title:'common key',
            align:"center",
            dataIndex: 'appKey'
          },
          {
            title:'私聊A方',
            align:"center",
            dataIndex: 'userAId'
          },
          {
            title:'私聊B方',
            align:"center",
            dataIndex: 'userBId'
          },
          {
            title:'群聊ID',
            align:"center",
            dataIndex: 'groupId'
          },
          {
            title:'岗位ID',
            align:"center",
            dataIndex: 'positionId'
          },
          {
            title:'类型：text、audio、image、video',
            align:"center",
            dataIndex: 'type'
          },
          {
            title:'消息ID',
            align:"center",
            dataIndex: 'messageId'
          },
          {
            title:'发送者ID',
            align:"center",
            dataIndex: 'senderId'
          },
          {
            title:'接收者ID',
            align:"center",
            dataIndex: 'receiverId'
          },
          {
            title:'发送时间',
            align:"center",
            dataIndex: 'sendTime',
            customRender:function (text) {
              return !text?"":(text.length>10?text.substr(0,10):text)
            }
          },
          {
            title:'文本内容',
            align:"center",
            dataIndex: 'texts'
          },
          {
            title:'名称，针对非文本',
            align:"center",
            dataIndex: 'name'
          },
          {
            title:'内容类型：audio/m4a,image/jpeg,video/mp4等',
            align:"center",
            dataIndex: 'contentType'
          },
          {
            title:'url地址，图片或者视频地址',
            align:"center",
            dataIndex: 'url'
          },
          {
            title:'封面地址,针对视频',
            align:"center",
            dataIndex: 'coverUrl'
          },
          {
            title:'时长，视频、音频',
            align:"center",
            dataIndex: 'duration'
          },
          {
            title:'宽度',
            align:"center",
            dataIndex: 'width'
          },
          {
            title:'高度',
            align:"center",
            dataIndex: 'height'
          },
          {
            title:'大小',
            align:"center",
            dataIndex: 'size'
          },
          {
            title:'内容信息',
            align:"center",
            dataIndex: 'payload'
          },
          {
            title:'排序',
            align:"center",
            dataIndex: 'sort'
          },
          {
            title:'启用状态',
            align:"center",
            dataIndex: 'status'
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
          list: "/ums/umsChatHistory/list",
          delete: "/ums/umsChatHistory/delete",
          deleteBatch: "/ums/umsChatHistory/deleteBatch",
          exportXlsUrl: "/ums/umsChatHistory/exportXls",
          importExcelUrl: "ums/umsChatHistory/importExcel",
          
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
        fieldList.push({type:'string',value:'restHost',text:'区域',dictCode:''})
        fieldList.push({type:'string',value:'appKey',text:'common key',dictCode:''})
        fieldList.push({type:'string',value:'userAId',text:'私聊A方',dictCode:''})
        fieldList.push({type:'string',value:'userBId',text:'私聊B方',dictCode:''})
        fieldList.push({type:'string',value:'groupId',text:'群聊ID',dictCode:''})
        fieldList.push({type:'string',value:'positionId',text:'岗位ID',dictCode:''})
        fieldList.push({type:'string',value:'type',text:'类型：text、audio、image、video',dictCode:''})
        fieldList.push({type:'string',value:'messageId',text:'消息ID',dictCode:''})
        fieldList.push({type:'string',value:'senderId',text:'发送者ID',dictCode:''})
        fieldList.push({type:'string',value:'receiverId',text:'接收者ID',dictCode:''})
        fieldList.push({type:'date',value:'sendTime',text:'发送时间'})
        fieldList.push({type:'string',value:'texts',text:'文本内容',dictCode:''})
        fieldList.push({type:'string',value:'name',text:'名称，针对非文本',dictCode:''})
        fieldList.push({type:'string',value:'contentType',text:'内容类型：audio/m4a,image/jpeg,video/mp4等',dictCode:''})
        fieldList.push({type:'string',value:'url',text:'url地址，图片或者视频地址',dictCode:''})
        fieldList.push({type:'string',value:'coverUrl',text:'封面地址,针对视频',dictCode:''})
        fieldList.push({type:'double',value:'duration',text:'时长，视频、音频',dictCode:''})
        fieldList.push({type:'int',value:'width',text:'宽度',dictCode:''})
        fieldList.push({type:'int',value:'height',text:'高度',dictCode:''})
        fieldList.push({type:'double',value:'size',text:'大小',dictCode:''})
        fieldList.push({type:'Text',value:'payload',text:'内容信息',dictCode:''})
        fieldList.push({type:'int',value:'sort',text:'排序',dictCode:''})
        fieldList.push({type:'int',value:'status',text:'启用状态',dictCode:''})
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