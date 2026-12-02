<template>
    <div class="page-container main-view">
        <el-row :gutter="0" v-show="dataContainer.showSearch" class="page-query-box">
            <el-col :span="24" :xs="24">
                <el-form :model="dataContainer.form" ref="QueryFormRef" :inline="true" label-width="110px">
                    <el-row :gutter="0">
                        <el-col :span="6" :xs="6" style="margin:5px;">
                            <el-form-item label="用户名称" prop="name" >
                                <el-input v-model="dataContainer.userName" placeholder="请输入" clearable @keydown.enter.native="handleQuery" />
                            </el-form-item>
                        </el-col>
                        <el-button type="primary" @click="handleQuery" style="margin:5px;">
                            查询
                        </el-button>
                        <el-button @click="resetQuery" style="margin:5px;">
                            重置
                        </el-button>
                        <el-button type="primary" @click="handleAdd" style="margin:5px;" :disabled="!isAuth('sys:user:save')">
                            新增
                        </el-button>
                        <el-button plain type="danger" v-if="dataContainer.currDataList.length > 0" :disabled="!isAuth('sys:user:delete')"
                        @click="handleDelete()">
                        批量删除
                    </el-button>
                    </el-row>
                </el-form>
            </el-col>
        </el-row>
        <div class="table-box content-container page-content-box">
            <div class="table-container">
                <el-table v-loading="dataContainer.loading" :data="dataContainer.list.list" border
                    @cell-dblclick="handleCopyVale" @sort-change="handleSortChange" height="100%">
                    <el-table-column prop="userId" align="center" label="ID" width="60" />
                    <el-table-column label="用户名" show-overflow-tooltip align="center" prop="username" />
                    <el-table-column label="邮箱" show-overflow-tooltip align="center" prop="email" />
                    <el-table-column label="手机号" show-overflow-tooltip align="center" prop="mobile" />
                    <el-table-column label="用户状态" show-overflow-tooltip align="center" prop="status">
                        <template #default="scope">
                            <el-tag v-if="scope.row.status == 1"> 启用 </el-tag>
                            <el-tag v-else type="info"> 禁用 </el-tag>
                        </template>
                    </el-table-column>
                    <el-table-column label="创建时间" show-overflow-tooltip align="center" prop="createTime" />
                    <el-table-column label="操作" width="200" fixed="right" class-name="small-padding fixed-width">
                        <template #default="scope">
                            <el-button :text="true" @click="handleEdit(scope.row, {isShow: false,afterTitle: ' - 编辑',})" :disabled="!isAuth('sys:user:update')">
                                编辑
                            </el-button>
                            <el-button :text="true" type="danger" @click="handleDelete(scope.row.userId)" :disabled="!isAuth('sys:user:delete')">
                                删除
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>
            </div>
            <div class="pagination-container">
                <el-pagination v-show="true" :total="dataContainer.list.totalCount" :background="true" 
                    :current-page="dataContainer.params.pageNum" :page-size="dataContainer.params.pageSize"
                    layout="total, sizes, prev, pager, next, jumper" :page-sizes="[10, 20, 30, 50]" :pager-count="7"
                    @size-change="sizeChangeHandle" @current-change="currentChangeHandle" />
            </div>
        </div>
        <EditDataDialog @closeEditDialog="closeEditDialog" ref="EditDataDialogRef" :callback="getDataList"></EditDataDialog>
    </div>
</template>

<script>
/**
 * 页面例子
 */
import {
    defineComponent,
    onBeforeUnmount,
    ref,
    reactive,
    getCurrentInstance,
    onActivated,
} from 'vue';
import { useRouter } from 'vue-router';
import { copyValue } from '@/common/otherTools';
import DictTags from '@/components/dictTags.vue';
import { debounceFn } from '@/common/debounceAndThrottle';
import { responseData } from './common/data.js';
import { messageSuccess, confirm } from '@/action/messagePrompt.js';
import EditDataDialog from './components/editDataDialog.vue';
import SvgIcon from '@/components/svgIcon/index.vue';
import { hasPermi } from '@/action/powerTools';
import http from '@/http/request.js';
import userApi from '@/http/user.js';
export default defineComponent({
    components: {
        DictTags,
        EditDataDialog,
        SvgIcon,
    },
    setup() {
        const EditDataDialogRef = ref(null); //组件实例
        const router = useRouter();
         const closeEditDialog = () =>{
            getDataList()
        };
        const dataContainer = reactive({
            loading: false,
            showSearch: true,
            form: {},
            params: {
                //基础参数
                pageNum: 1,
                pageSize: 10,
            },
            config: {
                total: 0,
            },
            list: {},
            currDataList: [],
            userName: '',
        });
        /** 获取数据列表 */
        const getDataList = debounceFn(function () {
            console.log('=========',)
            dataContainer.loading = true;
            http.get('sys/user/list', {
                params: {
                    page: dataContainer.params.pageNum,
                    limit: dataContainer.params.pageSize,
                    username: dataContainer.userName
                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                if (res.code == 0) {

                    dataContainer.list = res.data.page
                }
            })
        }, 300);
        getDataList();
        /** 双击单元格，复制单元格内容 */
        function handleCopyVale(_, __, ___, event) {
            copyValue(event.target.innerText);
            messageSuccess('复制成功，内容为：' + event.target.innerText);
        }
        /** 排序触发事件 */
        function handleSortChange(column, prop, order) {
            dataContainer.form.orderByColumn = column.prop;
            dataContainer.form.isAsc = column.order;
            getDataList();
        }
        /** 搜索按钮操作 */
        function handleQuery() {
            dataContainer.params.pageNum = 1;
            getDataList();
        }
        /** 重置按钮操作 */
        function resetQuery() {
            dataContainer.userName = '';
            handleQuery();
        }
        /** 导出数据 */
        function handleExport() { }
        /** 新增按钮操作 */
        function handleAdd() {
            if (!EditDataDialogRef.value) return;
            EditDataDialogRef.value
                .initData(
                    true,
                    {},
                    {
                        afterTitle: ' - 添加',
                    },
                )
                .then(() => { })
                .catch(() => { });
        }
        /** 详情按钮操作 */
        function handleDetails(row, querys) {
            if (!EditDataDialogRef.value) return;
            EditDataDialogRef.value
                .initData(
                    true,
                    {
                        ...row,
                    },
                    {
                        ...querys,
                    },
                )
                .then(() => { })
                .catch(() => { });
        }
        /** 编辑按钮操作 */
        function handleEdit(row, querys) {
            if (!EditDataDialogRef.value) return;
            EditDataDialogRef.value
                .initData(
                    true,
                    {
                        ...row,
                    },
                    {
                        ...querys,
                    },
                )
                .then(() => { })
                .catch(() => { });
        }
        /** 删除 */
        function handleDelete(id) {
            var userIds = id ? [id] : this.dataListSelections.map(item => {
                return item.userId
            })
            confirm('确认删除该数据？').then(() => {
                http.post('sys/user/delete', userIds, {
                    headers: {
                        'Content-Type': 'application/json'
                    }
                }).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('删除成功');
                        getDataList();
                    } else {
                        messageError(res.msg);
                    }
                })



                // dataContainer.loading = true;
                // deleteSalesLeadApi(rows.map(item=>item.id).join(',')).then(() => {
                //     getDataList();
                // }).catch(()=>{
                //     return;
                // }).finally(()=>{
                //     dataContainer.loading = false;
                // });
                // messageSuccess('删除成功');
            }).catch(() => { });
        }
        /**  每页数*/
        function sizeChangeHandle(val) {
            dataContainer.params.pageSize = val
            dataContainer.params.pageNum = 1
            getDataList()
        }
        /** 当前页*/
        function currentChangeHandle(val) {
            dataContainer.params.pageNum = val
            getDataList()
        }
        function isAuth(res){
            return userApi.isAuth(res)
        }
        return {
            isAuth,
            dataContainer,
            getDataList,
            handleCopyVale,
            handleSortChange,
            handleQuery,
            resetQuery,
            handleExport,
            handleAdd,
            handleDetails,
            handleEdit,
            handleDelete,
            EditDataDialogRef,
            hasPermi,
            sizeChangeHandle,
            currentChangeHandle,
            closeEditDialog,
        };
    },
});
</script>

<style lang="scss" scoped>
.main-view {
    display: flex;
    flex-direction: column;

    >.page-query-box {
        margin: 0 0 10px 0 !important;
        padding: 10px 10px 0px 10px;

        :deep(.el-form-item) {
            margin-bottom: 10px !important;
        }

        :deep(.el-form-item--default) {
            width: 100%;
            margin-right: 0;
        }
    }

    >.content-container {
        flex: 1;
        display: flex;
        flex-direction: column;
        padding: 10px 10px;
        box-sizing: border-box;
        // background: #fff;

        >.top-container {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin: 0px 0 10px 0;
        }

        >.table-container {
            flex: 1 1 auto;
            height: 0;
            overflow: auto;
        }
    }

    .pagination-container {
        display: flex;
        justify-content: flex-end;
        padding: 0;
        margin: 10px 0 0 0;
    }
}
</style>
