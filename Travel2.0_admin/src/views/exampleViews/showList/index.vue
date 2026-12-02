<template>
    <div class="page-container main-view">

        <div>
            <div style="display: inline-block;margin: 5px;">
                <span>是否是会员 :</span>
                <el-select v-model="dataContainer.isVip" class="m-2" placeholder="请选择是否是会员" style="width: 150px;"
                    @change="handleQuery">
                    <el-option v-for="(item, index) in dataContainer.statesnum" :key="index" :label="item.label"
                        :value="item.value" />
                </el-select>
            </div>
            <div style="display: inline-block;margin: 5px;">
                <span>用户昵称 :</span>
                <el-input v-model="dataContainer.form.username" placeholder="请输入用户昵称" clearable @clear="handleQuery"
                    style="width: 150px;" @keyup.enter="handleQuery" />
            </div>
            <div style="display: inline-block;margin: 5px;">
                <span>手机号码 :</span>
                <el-input v-model="dataContainer.form.phone" placeholder="请输入" clearable @clear="handleQuery"
                    style="width: 150px;" @keyup.enter="handleQuery" />
            </div>
            <el-button type="primary" @click="handleQuery" size="small">
                <SvgIcon :style="'width:15px;height:15px;margin-right:5px;'" name="svg:search-bt.svg">
                </SvgIcon>
                查询
            </el-button>
            <el-button @click="resetQuery" size="small">
                <SvgIcon :style="'width:15px;height:15px;margin-right:5px;'" name="svg:redo.svg"></SvgIcon>
                重置
            </el-button>
        </div>
        <div class="table-box content-container page-content-box">
            <div class="table-container">
                <el-table v-loading="dataContainer.loading" :data="dataContainer.list.records"
                    @cell-dblclick="handleCopyVale" @sort-change="handleSortChange" height="100%">
                    <el-table-column prop="userId" align="center" label="编号" width="60" fixed="left" />
                    <el-table-column label="用户昵称" align="center" min-width="170" prop="nickName" fixed="left">
                        <template #default="scope">
                            {{ scope.row.userName ? scope.row.userName : scope.row.nickName }}
                        </template>
                    </el-table-column>
                    <el-table-column prop="sex" label="性别">
                        <template #default="scope">
                            <span v-if="scope.row.sex == 1">男</span>
                            <span v-else-if="scope.row.sex == 2">女</span>
                            <span v-else>未设置</span>
                        </template>
                    </el-table-column>
                    <el-table-column label="图像">
                        <template #default="scope">
                            <img v-if="scope.row.avatar == null" src="../../../assets/logo.png" alt="" width="40"
                                height="40">
                            <img v-else :src="scope.row.avatar" alt="" width="40" height="40">
                        </template>
                    </el-table-column>
                    <el-table-column prop="phone" label="手机号">
                    </el-table-column>
                    <!-- <el-table-column prop="balance" label="当前余额" width="80"></el-table-column> -->
                    <el-table-column prop="isVip" label="是否为会员">
                        <template #default="scope">
                            <span v-if="scope.row.isVip == 1">是</span>
                            <span v-else>否</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="platform" label="渠道来源">
                        <template #default="scope">
                            <span v-if="scope.row.platform == 'JS'">小程序</span>
                            <span v-else-if="scope.row.platform == 'H5'">H5</span>
                            <span v-else-if="scope.row.platform == 'APP'">APP</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="invitationCode" label="邀请码"></el-table-column>
                    <el-table-column prop="superiorInvitationCode" label="邀请人邀请码">
                    </el-table-column>
                    <!-- <el-table-column prop="zhiFuBao" label="支付宝账号">
                    </el-table-column>
                    <el-table-column prop="wxImg" label="收款二维码" width="150">
                        <template #default="scope">
                            <div v-if="scope.row.wxImg == null || scope.row.wxImg == ''">
                                暂无收款二维码
                            </div>
                            <div v-else style="display:flex;flex-wrap: wrap;">
                                <div style="margin: 2px;">
                                    <el-popover placement="top-start" title="" trigger="hover">
                                        <img style="width: 50px; height: 50px" :src="scope.row.wxImg" alt=""
                                            slot="reference">
                                        <img style="width: 300px; height: 300px" :src="scope.row.wxImg" alt="">
                                    </el-popover>
                                </div>
                            </div>
                        </template>
                    </el-table-column> -->

                    <el-table-column prop="vipEndTime" label="会员到期时间" width="160"></el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
                    <el-table-column prop="status" label="状态" fixed="right">
                        <template #default="scope">
                            <el-switch v-model="scope.row.status" class="ml-2"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949"
                                @change="changeBtn(scope.row)" :active-value="1" :inactive-value="2"
                                :disabled="!isAuth('userList:update')" />
                        </template>
                    </el-table-column>
                    <el-table-column label="操作" width="180" fixed="right" class-name="small-padding fixed-width">
                        <template #default="scope">
                            <el-button type="primary" @click="handleDetails(scope.row)" size="small"
                                style="margin:3px;">
                                用户详情
                            </el-button>
                            <el-button type="danger" @click="handleDelete(scope.row)" size="small" style="margin:3px;"
                                :disabled="!isAuth('userList:delete')">
                                删除
                            </el-button>
                            <el-button type="warning" plain @click="handleDetailVipQx(scope.row)" size="small"
                                style="margin:3px;" v-if="scope.row.isVip == 1">
                                取消会员
                            </el-button>
                            <el-button type="warning" @click="handleDetailVip(scope.row)" v-else size="small"
                                style="margin:3px;">
                                赠送会员
                            </el-button>

                        </template>
                    </el-table-column>
                </el-table>
            </div>
            <div class="pagination-container">
                <el-pagination v-show="true" :total="dataContainer.list.total" :background="true"
                    :current-page="dataContainer.form.page" :page-size="dataContainer.form.limit"
                    layout="total, sizes, prev, pager, next, jumper" :page-sizes="[10, 20, 30, 50]"
                    @size-change="handleSizeChange" @current-change="handleCurrentChange" />
            </div>
        </div>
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
import SvgIcon from '@/components/svgIcon/index.vue';
import { hasPermi } from '@/action/powerTools';
import DifinCollapse from '@/components/difinCollapse.vue';
import http from '@/http/request.js';
import userApi from '@/http/user.js';
// import { saveAs } from 'file-saver';

export default defineComponent({
    components: {
        DictTags,
        SvgIcon,
        DifinCollapse,
    },
    setup() {
        const router = useRouter();
        const dataContainer = reactive({
            loading: false,
            showSearch: true,
            checked__: false, //是否全选
            form: {
                page: 1,
                limit: 10,
                // isVip:'',
                username: '',
                phone: '',
                isVip: '',
                // platformT:'',
                userType: '',
                // inviterCode:'',
                status: '',
            },
            isVip: '',
            params: {
                //基础参数
                pageNum: 1,
                pageSize: 10,
            },
            config: {
                total: 0,
            },
            list: {}, //当前展示的数据列表
            currentRows: [], //当前多选的数据列表
            optionList: [
                { value: true, label: '不可选择', elTagType: 'danger' },
                { value: false, label: '可选择', elTagType: 'primary' },
            ],
            statesnum: [{
                value: '',
                label: '全部'
            },
            {
                value: 1,
                label: '是'
            }, {
                value: 0,
                label: '否'
            }
            ],
        });
        /** 获取数据列表 */
        const getDataList = debounceFn(function () {
            if (dataContainer.loading) return;
            dataContainer.loading = true;
            setTimeout(() => {
                http.post('admin/user/list', {
                    // params: {
                    page: dataContainer.form.page,
                    limit: dataContainer.form.limit,
                    userType: '',
                    username: dataContainer.form.username,
                    phone: dataContainer.form.phone,
                    userType: '',
                    // invitationCode:'',
                    // inviterCode:'',
                    status: '',
                    isVip: dataContainer.isVip
                    // }
                }, {
                    // headers: {
                    //     'Content-Type': 'application/json'
                    // }
                }).then((res) => {
                    console.log(res)
                    dataContainer.loading = false;
                    if (res.code == 0) {
                        dataContainer.list = res.data
                        dataContainer.config.total = res.data.totalCount;
                    } else {

                    }
                })
            }, 800);
        }, 70);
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
            dataContainer.form.username = ''
            dataContainer.form.phone = ''
            dataContainer.isVip = ''
            dataContainer.params.pageNum = 1;
            handleQuery();
        }
        /** 导出数据 */
        function handleExport() {
            let str = '保存字符串的例子！！';
            let strData = new Blob([str], { type: 'text/plain;charset=utf-8' });
            // saveAs(strData, '测试文件下载.txt');
            messageSuccess('导出成功！');
        }
        /** 新增按钮操作 */
        function handleAdd() {
            router.push({
                name: 'show-list-add',
            });
        }
        /** 详情按钮操作 */
        function handleDetails(row, querys) {
            console.log(row, 'router---', router.replace, '----------querys', querys)
            router.push({
                name: 'userDetail',
                query: {
                    userId: row.userId,
                },
                params: {
                    userId: row.userId,
                    sign: row.userId || new Date().getTime(),
                    querys,
                },
            });
        }
        /** 编辑按钮操作 */
        function handleEdit(row, querys) {
            router.push({
                name: 'show-list-update',
                params: {
                    sign: row.id || new Date().getTime(),
                },
                querys,
            });
        }
        /** 删除 */
        function handleDelete(rows) {


            confirm('确认删除所选用户？', '提示！')
                .then(() => {

                    http.post('/admin/user/delete', {
                        // params: {
                        userId: rows.userId
                        // }
                    }, {
                        // headers: {
                        //     'Content-Type': 'application/json'
                        // }
                    }).then((res) => {
                        if (res.code == 0) {
                            messageSuccess('删除成功');
                            getDataList();
                        } else {

                        }
                    })

                    // messageSuccess('删除成功');
                })
                .catch(() => { });
        }
        /** 批次确认多选操作 */
        function changeAllCheck(value) {
            if (!value) {
                dataContainer.list.forEach((item) => {
                    item.checked__ = false;
                });
            } else {
                dataContainer.list.forEach((item) => {
                    if (isDisabled(item)) {
                        item.checked__ = false;
                        return;
                    }
                    item.checked__ = true;
                });
            }
        }
        /** 计算批量操作按钮的显示隐藏 */
        function isDisabled(row) {
            /** 如果该条数据是不可选择的话可以设置 */
            return row.disabled;
        }
        // 多选框选中数据
        function handleSelectionChange(selection) {
            dataContainer.currentRows = selection || [];
        }
        function changeBtn(val) {
            var datas = {
                userId: val.userId,
                status: val.status
            }
            http.post('admin/user/update', datas, {
                // headers: {
                //     'Content-Type': 'application/x-www-form-urlencoded'
                // }
            }).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('操作成功');
                    getDataList();
                } else {
                    messageError(res.msg);
                    getDataList();
                }
            })
        }
        function handleSizeChange(val) {
            dataContainer.form.limit = val
            getDataList();
        }
        function handleCurrentChange(val) {
            dataContainer.form.page = val
            getDataList();
        }
        // 赠送会员
        function handleDetailVip(row) {
            ElMessageBox.confirm(`确定要赠送1个月会员?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                http.post('admin/user/updateVip', {
                    userId: row.userId,
                    operate: 1,
                    days: 30,
                }, {
                }).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('操作成功');
                        getDataList();
                    } else {
                        messageError(res.msg);
                    }
                })
            })
        }
        // 取消会员
        function handleDetailVipQx(row) {
            ElMessageBox.confirm(`确定要取消会员?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                http.post('admin/user/updateVip', {
                    userId: row.userId,
                    operate: 2,
                    days: '',
                }, {
                }).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('操作成功');
                        getDataList();
                    } else {
                        messageError(res.msg);
                    }
                })
            })
        }
        function isAuth(res) {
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
            hasPermi,
            changeAllCheck,
            isDisabled,
            handleSelectionChange,
            changeBtn,
            handleSizeChange,
            handleCurrentChange,
            handleDetailVip,
            handleDetailVipQx,

        };
    },
});
</script>

<style lang="scss" scoped>
.main-view {
    display: flex;
    flex-direction: column;
    /** 页面间隔css变量，可自行调节 */
    --view-gap: 10px;

    >.page-query-box {
        margin: 0 0 var(--view-gap) 0 !important;
        background-color: #3c3f45;
        padding: var(--view-gap) var(--view-gap) 0px var(--view-gap);

        :deep(.el-form-item) {
            margin-bottom: var(--view-gap) !important;
        }

        :deep(.el-form-item--default) {
            width: 100%;
            margin-right: 0;
        }

        >.el-form-item__label {
            color: #2b2d31 !important;
        }
    }

    >.content-container {
        flex: 1;
        display: flex;
        flex-direction: column;
        padding: var(--view-gap) var(--view-gap);
        box-sizing: border-box;
        // background: #2b2d31;

        >.top-container {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin: 0px 0 var(--view-gap) 0;

            >.left {
                display: flex;
                flex-direction: row;
                align-items: center;

                >* {
                    margin: 0 var(--view-gap) 0 0 !important;
                }
            }

            >.right {
                display: flex;
                flex-direction: row;
                align-items: center;
                justify-content: flex-end;

                >* {
                    margin: 0 0px 0 var(--view-gap) !important;
                }
            }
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
        margin: var(--view-gap) 0 0 0;
    }
}
</style>
