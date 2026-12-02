<template>
    <div class="page-container main-view">
        <el-row :gutter="0" v-show="dataContainer.showSearch" class="page-query-box">
            <el-col :span="24" :xs="24">
                <el-form :model="dataContainer.form" ref="QueryFormRef" :inline="true" label-width="110px">
                    <el-row :gutter="0">
                        <el-col :span="18" :xs="18">
                            <el-form-item label="名称" prop="name">
                                <el-input v-model="dataContainer.form.name" placeholder="请输入" clearable
                                    @clear="handleQuery" @keyup.enter="handleQuery" style="width: 200px;"/>
                                <el-button type="primary" @click="handleQuery" style="margin: 5px;">
                                    查询
                                </el-button>
                                <!-- <el-button @click="resetQuery">
                                    重置
                                </el-button> -->
                                <el-button type="primary" @click="handleAdd" style="margin: 5px;" :disabled="!isAuth('sys:menu:save')"> 新增 </el-button>
                                
                            </el-form-item>
                        </el-col>
                    </el-row>
                </el-form>
            </el-col>
        </el-row>
        <div class="table-box content-container page-content-box">
            <div class="table-container">
                <el-table ref="ElTableRef" v-loading="dataContainer.loading" :data="dataContainer.list"
                    @cell-dblclick="handleCopyVale" border row-key="menuId" :tree-props="{children: 'children',}" height="100%">
                   <el-table-column prop="name" header-align="center" min-width="150" label="名称">
			</el-table-column>
			<el-table-column prop="parentName" header-align="center" align="center" width="120" label="上级菜单">
			</el-table-column>
			<el-table-column header-align="center" align="center" label="图标">
				<template #default="scope">
					<!-- <icon-svg :name="scope.row.icon || ''"></icon-svg> -->
                    <!-- <SvgIcon :style="'width:16px;height:16px;'" name="svg:cog-fill.svg"></SvgIcon> -->
                    <SvgIcon :style="'width:23px;height:23px;'" :name="scope.row.icon"></SvgIcon>
				</template>
			</el-table-column>
			<el-table-column prop="type" header-align="center" align="center" label="类型">
				<template #default="scope">
					<el-tag v-if="scope.row.type === 0" size="small">目录</el-tag>
					<el-tag v-else-if="scope.row.type === 1" size="small" type="success">菜单</el-tag>
					<el-tag v-else-if="scope.row.type === 2" size="small" type="info">按钮</el-tag>
				</template>
			</el-table-column>
			<el-table-column prop="orderNum" header-align="center" align="center" label="排序号">
			</el-table-column>
			<el-table-column prop="url" header-align="center" align="center" width="150" :show-overflow-tooltip="true"
				label="菜单URL">
			</el-table-column>
			<el-table-column prop="perms" header-align="center" align="center" width="150" :show-overflow-tooltip="true"
				label="授权标识">
			</el-table-column>
            <el-table-column label="操作" width="200" fixed="right" class-name="small-padding fixed-width">
                <template #default="scope">
                    <el-button :text="true" @click="handleEdit(scope.row, {isShow: false,afterTitle: ' - 编辑',})" :disabled="!isAuth('sys:menu:update')">
                        编辑
                    </el-button>
                    <el-button :text="true" type="danger" @click="handleDelete(scope.row)" :disabled="!isAuth('sys:menu:delete')">
                        删除
                    </el-button>
                </template>
            </el-table-column>
                </el-table>
            </div>
            
        </div>
        <EditDataDialog @closeEditDialog="closeEditDialog" ref="EditDataDialogRef"></EditDataDialog>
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
import { copyValue, deepCopyObj } from '@/common/otherTools';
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
        const dataContainer = reactive({
            loading: false,
            showSearch: true,
            form: {},
            params: {
                //基础参数
            },
            list: [],
        });
        const closeEditDialog = () =>{
            getDataList()
        };
        /** 获取数据列表 */
        const getDataList = debounceFn(function () {
             dataContainer.loading = true;
            http.get('sys/menu/list', {
                params: {}
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.list = userApi.treeDataTranslate(res, 'menuId')
            })




            // dataContainer.loading = true;
            // Promise.resolve(responseData)
            //     .then((res) => {
            //         let list = deepCopyObj(res.rows || []);
            //         dataContainer.list = list;
            //     })
            //     .catch(() => {
            //         return;
            //     })
            //     .finally(() => {
            //         dataContainer.loading = false;
            //     });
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
            dataContainer.form = {};
            handleQuery();
        }
        /** 导出数据 */
        function handleExport() { }
        /** 新增按钮操作 */
        function handleAdd(params) {
            if (!EditDataDialogRef.value) return;
            EditDataDialogRef.value
                .initData(
                    true,
                    {
                        ...params,
                    },
                    {
                        afterTitle: ' - 添加',
                    },
                )
                .then((data) => { })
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
                .then((data) => { })
                .catch(() => { });
        }
        /** 删除 */
        function handleDelete(data) {
            confirm('确认删除该数据？', '提示')
                .then(() => {
                    http.post('sys/menu/delete/'+data.menuId, {}, {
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
                })
                .catch(() => { });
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
            closeEditDialog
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
