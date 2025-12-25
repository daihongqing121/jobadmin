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
      <a-button type="primary" icon="download" @click="handleExportXls('公司列表')">导出</a-button>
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

    <rms-company-modal ref="modalForm" @ok="modalFormOk"></rms-company-modal>
  </a-card>
</template>

<script>

  import '@/assets/less/TableExpand.less'
  import { mixinDevice } from '@/utils/mixin'
  import { JeecgListMixin } from '@/mixins/JeecgListMixin'
  import RmsCompanyModal from './modules/RmsCompanyModal'
  import {filterMultiDictText} from '@/components/dict/JDictSelectUtil'

  export default {
    name: 'RmsCompanyList',
    mixins:[JeecgListMixin, mixinDevice],
    components: {
      RmsCompanyModal
    },
    data () {
      return {
        description: '公司列表管理页面',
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
            title:'公司logo',
            align:"center",
            dataIndex: 'logo',
            scopedSlots: {customRender: 'imgSlot'}
          },
          {
            title:'公司简称',
            align:"center",
            dataIndex: 'name'
          },
          {
            title:'公司全称',
            align:"center",
            dataIndex: 'fullName'
          },
          {
            title:'所属行业',
            align:"center",
            dataIndex: 'industryId'
          },
          {
            title:'所在行业',
            align:"center",
            dataIndex: 'industryName'
          },
          {
            title:'人员规模',
            align:"center",
            dataIndex: 'staffSize_dictText'
          },
          {
            title:'企业性质',
            align:"center",
            dataIndex: 'companyNature_dictText'
          },
          {
            title:'公司简介',
            align:"center",
            dataIndex: 'companyProfile'
          },
          {
            title:'公司福利',
            align:"center",
            dataIndex: 'welfare'
          },
          {
            title:'地址名称',
            align:"center",
            dataIndex: 'addressName'
          },
          {
            title:'公司地址',
            align:"center",
            dataIndex: 'address'
          },
          {
            title:'门牌号',
            align:"center",
            dataIndex: 'addressHouse'
          },
          {
            title:'地址经度',
            align:"center",
            dataIndex: 'longitude'
          },
          {
            title:'地址纬度',
            align:"center",
            dataIndex: 'latitude'
          },
          {
            title:'工作开始时间',
            align:"center",
            dataIndex: 'startTime'
          },
          {
            title:'工作结束时间',
            align:"center",
            dataIndex: 'endTime'
          },
          {
            title:'休息时间',
            align:"center",
            dataIndex: 'restTime'
          },
          {
            title:'加班情况',
            align:"center",
            dataIndex: 'workOvertime_dictText'
          },
          {
            title:'公司相册，逗号分隔',
            align:"center",
            dataIndex: 'album'
          },
          {
            title:'营业执照',
            align:"center",
            dataIndex: 'businessLicense',
            scopedSlots: {customRender: 'imgSlot'}
          },
          {
            title:'企业名称',
            align:"center",
            dataIndex: 'realName'
          },
          {
            title:'法人名称',
            align:"center",
            dataIndex: 'legalPerson'
          },
          {
            title:'营业执照号',
            align:"center",
            dataIndex: 'identity'
          },
          {
            title:'认证状态：0-默认，1-待审核，2-审核失败，3-审核通过',
            align:"center",
            dataIndex: 'verifyStatus'
          },
          {
            title:'失败原因',
            align:"center",
            dataIndex: 'refuseReason'
          },
          {
            title:'提交认证时间',
            align:"center",
            dataIndex: 'addAuthTime',
            customRender:function (text) {
              return !text?"":(text.length>10?text.substr(0,10):text)
            }
          },
          {
            title:'审核时间',
            align:"center",
            dataIndex: 'authDate',
            customRender:function (text) {
              return !text?"":(text.length>10?text.substr(0,10):text)
            }
          },
          {
            title:'浏览数量',
            align:"center",
            dataIndex: 'browseNumber'
          },
          {
            title:'县级城市名称',
            align:"center",
            dataIndex: 'city'
          },
          {
            title:'县级城市编码',
            align:"center",
            dataIndex: 'citycode'
          },
          {
            title:'市级城市名称',
            align:"center",
            dataIndex: 'pcity'
          },
          {
            title:'市级城市编码',
            align:"center",
            dataIndex: 'pcitycode'
          },
          {
            title:'排序',
            align:"center",
            dataIndex: 'sort'
          },
          {
            title:'备注',
            align:"center",
            dataIndex: 'remark'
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
          list: "/rms/rmsCompany/list",
          delete: "/rms/rmsCompany/delete",
          deleteBatch: "/rms/rmsCompany/deleteBatch",
          exportXlsUrl: "/rms/rmsCompany/exportXls",
          importExcelUrl: "rms/rmsCompany/importExcel",
          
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
        fieldList.push({type:'string',value:'logo',text:'公司logo',dictCode:''})
        fieldList.push({type:'string',value:'name',text:'公司简称',dictCode:''})
        fieldList.push({type:'string',value:'fullName',text:'公司全称',dictCode:''})
        fieldList.push({type:'int',value:'industryId',text:'所属行业',dictCode:''})
        fieldList.push({type:'string',value:'industryName',text:'所在行业',dictCode:''})
        fieldList.push({type:'string',value:'staffSize',text:'人员规模',dictCode:'staff_size'})
        fieldList.push({type:'string',value:'companyNature',text:'企业性质',dictCode:'company_nature'})
        fieldList.push({type:'string',value:'companyProfile',text:'公司简介',dictCode:''})
        fieldList.push({type:'string',value:'welfare',text:'公司福利',dictCode:''})
        fieldList.push({type:'string',value:'addressName',text:'地址名称',dictCode:''})
        fieldList.push({type:'string',value:'address',text:'公司地址',dictCode:''})
        fieldList.push({type:'string',value:'addressHouse',text:'门牌号',dictCode:''})
        fieldList.push({type:'string',value:'longitude',text:'地址经度',dictCode:''})
        fieldList.push({type:'string',value:'latitude',text:'地址纬度',dictCode:''})
        fieldList.push({type:'string',value:'startTime',text:'工作开始时间',dictCode:''})
        fieldList.push({type:'string',value:'endTime',text:'工作结束时间',dictCode:''})
        fieldList.push({type:'string',value:'restTime',text:'休息时间',dictCode:''})
        fieldList.push({type:'string',value:'workOvertime',text:'加班情况',dictCode:'work_overtime'})
        fieldList.push({type:'string',value:'album',text:'公司相册，逗号分隔',dictCode:''})
        fieldList.push({type:'string',value:'businessLicense',text:'营业执照',dictCode:''})
        fieldList.push({type:'string',value:'realName',text:'企业名称',dictCode:''})
        fieldList.push({type:'string',value:'legalPerson',text:'法人名称',dictCode:''})
        fieldList.push({type:'string',value:'identity',text:'营业执照号',dictCode:''})
        fieldList.push({type:'int',value:'verifyStatus',text:'认证状态：0-默认，1-待审核，2-审核失败，3-审核通过',dictCode:'verify_status'})
        fieldList.push({type:'string',value:'refuseReason',text:'失败原因',dictCode:''})
        fieldList.push({type:'date',value:'addAuthTime',text:'提交认证时间'})
        fieldList.push({type:'date',value:'authDate',text:'审核时间'})
        fieldList.push({type:'int',value:'browseNumber',text:'浏览数量',dictCode:''})
        fieldList.push({type:'string',value:'city',text:'县级城市名称',dictCode:''})
        fieldList.push({type:'string',value:'citycode',text:'县级城市编码',dictCode:''})
        fieldList.push({type:'string',value:'pcity',text:'市级城市名称',dictCode:''})
        fieldList.push({type:'string',value:'pcitycode',text:'市级城市编码',dictCode:''})
        fieldList.push({type:'int',value:'sort',text:'排序',dictCode:''})
        fieldList.push({type:'string',value:'remark',text:'备注',dictCode:''})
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