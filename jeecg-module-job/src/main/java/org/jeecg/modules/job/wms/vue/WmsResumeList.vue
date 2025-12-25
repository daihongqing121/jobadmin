<template>
  <a-card :bordered="false">
    <!-- 查询区域 -->
    <div class="table-page-search-wrapper">
      <a-form layout="inline" @keyup.enter.native="searchQuery">
        <a-row :gutter="24">
          <a-col :xl="6" :lg="7" :md="8" :sm="24">
            <a-form-item label="会员名称">
              <a-input placeholder="请输入会员名称" v-model="queryParam.name"></a-input>
            </a-form-item>
          </a-col>
          <a-col :xl="6" :lg="7" :md="8" :sm="24">
            <a-form-item label="联系方式">
              <a-input placeholder="请输入联系方式" v-model="queryParam.phone"></a-input>
            </a-form-item>
          </a-col>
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
      <a-button type="primary" icon="download" @click="handleExportXls('个人简历')">导出</a-button>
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
        bordered
        rowKey="id"
        class="j-table-force-nowrap"
        :scroll="{x:true}"
        :columns="columns"
        :dataSource="dataSource"
        :pagination="ipagination"
        :loading="loading"
        :rowSelection="{selectedRowKeys: selectedRowKeys, onChange: onSelectChange}"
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

    <wms-resume-modal ref="modalForm" @ok="modalFormOk"/>
  </a-card>
</template>

<script>

  import { JeecgListMixin } from '@/mixins/JeecgListMixin'
  import WmsResumeModal from './modules/WmsResumeModal'
  import {filterMultiDictText} from '@/components/dict/JDictSelectUtil'
  import '@/assets/less/TableExpand.less'

  export default {
    name: "WmsResumeList",
    mixins:[JeecgListMixin],
    components: {
      WmsResumeModal
    },
    data () {
      return {
        description: '个人简历管理页面',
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
            title:'会员名称',
            align:"center",
            dataIndex: 'name'
          },
          {
            title:'联系方式',
            align:"center",
            dataIndex: 'phone'
          },
          {
            title:'头像',
            align:"center",
            dataIndex: 'avatar',
            scopedSlots: {customRender: 'imgSlot'}
          },
          {
            title:'性别：0-未知，1-男，2-女',
            align:"center",
            dataIndex: 'sex_dictText'
          },
          {
            title:'最高学历',
            align:"center",
            dataIndex: 'education_dictText'
          },
          {
            title:'开始工作时间',
            align:"center",
            dataIndex: 'timeToWork',
            customRender:function (text) {
              return !text?"":(text.length>10?text.substr(0,10):text)
            }
          },
          {
            title:'工作年限',
            align:"center",
            dataIndex: 'workYear'
          },
          {
            title:'出生日期',
            align:"center",
            dataIndex: 'birthday',
            customRender:function (text) {
              return !text?"":(text.length>10?text.substr(0,10):text)
            }
          },
          {
            title:'薪资要求',
            align:"center",
            dataIndex: 'salaryLow'
          },
          {
            title:'薪资要求',
            align:"center",
            dataIndex: 'salaryUp'
          },
          {
            title:'期望薪资，如10-20K',
            align:"center",
            dataIndex: 'expectSalary_dictText'
          },
          {
            title:'所属公司',
            align:"center",
            dataIndex: 'company'
          },
          {
            title:'公司职位',
            align:"center",
            dataIndex: 'postId'
          },
          {
            title:'个人特长',
            align:"center",
            dataIndex: 'personalSkill'
          },
          {
            title:'技能标签',
            align:"center",
            dataIndex: 'skills'
          },
          {
            title:'有限地址',
            align:"center",
            dataIndex: 'email'
          },
          {
            title:'求职状态',
            align:"center",
            dataIndex: 'jobStatus_dictText'
          },
          {
            title:'浏览数量',
            align:"center",
            dataIndex: 'browseNumber'
          },
          {
            title:'是否启用',
            align:"center",
            dataIndex: 'status'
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
            scopedSlots: { customRender: 'action' },
          }
        ],
        url: {
          list: "/wms/wmsResume/list",
          delete: "/wms/wmsResume/delete",
          deleteBatch: "/wms/wmsResume/deleteBatch",
          exportXlsUrl: "/wms/wmsResume/exportXls",
          importExcelUrl: "wms/wmsResume/importExcel",
          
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
      }
    },
    methods: {
      initDictConfig(){
      },
      getSuperFieldList(){
        let fieldList=[];
        fieldList.push({type:'string',value:'memberId',text:'会员ID',dictCode:''})
        fieldList.push({type:'string',value:'name',text:'会员名称',dictCode:''})
        fieldList.push({type:'string',value:'phone',text:'联系方式',dictCode:''})
        fieldList.push({type:'string',value:'avatar',text:'头像',dictCode:''})
        fieldList.push({type:'int',value:'sex',text:'性别：0-未知，1-男，2-女',dictCode:'sex'})
        fieldList.push({type:'string',value:'education',text:'最高学历',dictCode:'education'})
        fieldList.push({type:'date',value:'timeToWork',text:'开始工作时间'})
        fieldList.push({type:'string',value:'workYear',text:'工作年限',dictCode:''})
        fieldList.push({type:'date',value:'birthday',text:'出生日期'})
        fieldList.push({type:'string',value:'salaryLow',text:'薪资要求',dictCode:''})
        fieldList.push({type:'string',value:'salaryUp',text:'薪资要求',dictCode:''})
        fieldList.push({type:'string',value:'expectSalary',text:'期望薪资，如10-20K',dictCode:'expect_salary'})
        fieldList.push({type:'string',value:'company',text:'所属公司',dictCode:''})
        fieldList.push({type:'int',value:'postId',text:'公司职位',dictCode:''})
        fieldList.push({type:'string',value:'personalSkill',text:'个人特长',dictCode:''})
        fieldList.push({type:'string',value:'skills',text:'技能标签',dictCode:''})
        fieldList.push({type:'string',value:'email',text:'有限地址',dictCode:''})
        fieldList.push({type:'string',value:'jobStatus',text:'求职状态',dictCode:'job_status'})
        fieldList.push({type:'int',value:'browseNumber',text:'浏览数量',dictCode:''})
        fieldList.push({type:'string',value:'status',text:'是否启用',dictCode:'status'})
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