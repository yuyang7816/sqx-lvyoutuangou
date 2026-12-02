<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="用户投诉" name="first">
                <div style="display: inline-block;margin: 5px;">
                    <span>用户昵称：</span>
                    <el-input v-model="dataContainer.userNameT" placeholder="请输入用户昵称"
                        @keydown.enter.native="handleSearch" style="width: 150px;" />
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>内容：</span>
                    <el-input v-model="dataContainer.contentT" placeholder="请输入内容" @keydown.enter.native="handleSearch"
                        style="width: 150px;" />
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>状态：</span>
                    <el-select v-model="dataContainer.typeT" class="m-2" placeholder="请选择状态" style="width: 150px;"
                        @change="handleSearch">
                        <el-option v-for="(item, index) in dataContainer.inviteVerifyData" :key="index"
                            :label="item.label" :value="item.value" />
                    </el-select>
                </div>
                <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
                    <el-table-column prop="nickName" label="用户昵称" width="150" fixed="left">
                        <template #default="scope">
                            <span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row)">{{
                                scope.row.nickName ? scope.row.nickName : '未绑定' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="title" label="标题">
                    </el-table-column>
                    <el-table-column prop="picture" label="截图">
                        <template #default="scope">
                            <div v-if="scope.row.picture == null || scope.row.picture == ''">
                                暂无图片
                            </div>
                            <div v-else-if="scope.row.picture.includes(',')" style="display:flex;flex-wrap: wrap;">
                                <div v-for="item in scope.row.picture.split(',')" style="margin: 2px;">
                                    <el-popover placement="top-start" title="" trigger="hover">
                                        <img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
                                        <img style="width: 200px; height: 200px" :src="item" alt="">
                                    </el-popover>
                                </div>
                            </div>
                            <div v-else>
                                <el-popover placement="top-start" title="" trigger="hover">
                                    <img style="width: 50px; height: 50px" :src="scope.row.picture" alt=""
                                        slot="reference">
                                    <img style="width: 200px; height: 200px" :src="scope.row.picture" alt="">
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="content" label="投诉内容">
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="160">
                    </el-table-column>
                    <el-table-column prop="feedback" label="处理说明" width="100"></el-table-column>
                    <el-table-column prop="status" label="状态" width="100" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.status == 1">等待处理</span>
                            <span v-if="scope.row.status == 2">封禁账号</span>
                            <span v-if="scope.row.status == 3">已驳回</span>
                            <span v-if="scope.row.status == 4">通过但不做处理</span>
                            <!-- <el-switch v-model="scope.row.state" class="ml-2" :active-value="dataContainer.active" :inactive-value="dataContainer.inactive"
                                @change="changeBtn(scope.row)" style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" /> -->

                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;"
                                v-if="scope.row.status == 1">审核</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)"
                                style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableData.total">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <el-tab-pane label="群组投诉" name="second">
                <div style="text-align: right;margin-right: 20px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="name" label="名称"></el-table-column>
                    <el-table-column prop="imageUrl" label="图片">
                        <template #default="scope">
                            <img :src="scope.row.imageUrl" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="url" label="链接" width="100"></el-table-column>
                    <el-table-column prop="description" label="描述" width="100"></el-table-column>
                    <el-table-column prop="feedback" label="处理说明" width="100"></el-table-column>
                    <el-table-column prop="status" label="状态" width="100">
                        <template #default="scope">
                            <span v-if="scope.row.status == 1">等待处理</span>
                            <span v-if="scope.row.status == 2">封禁账号</span>
                            <span v-if="scope.row.status == 3">已驳回</span>
                            <span v-if="scope.row.status == 4">通过但不做处理</span>
                            <!-- <el-switch v-model="scope.row.state" class="ml-2" :active-value="dataContainer.active" :inactive-value="dataContainer.inactive"
                                @change="changeBtn(scope.row)" style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" /> -->

                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)"
                                style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)"
                                style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableData.total">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
                    <el-radio-group v-model="dataContainer.state" class="ml-4">

                        <el-radio :label="2">封禁账号</el-radio>
                        <el-radio :label="3">驳回</el-radio>
                        <el-radio :label="4">4通过但不做处理</el-radio>
                    </el-radio-group>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核说明：</span>
                    <el-input style="width:50%;" v-model="dataContainer.description" type="textarea" rows="4"
                        placeholder="请输入审核说明"></el-input>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
        </el-tabs>
    </div>
</template>
<script>
/**
 * 页面例子
 */
import { defineComponent, reactive, toRef } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import SvgIcon from '@/components/svgIcon/index.vue';
import { messageSuccess, messageError } from '@/action/messagePrompt';
import { findTag, deleteTags } from '@/action/tagListTools';
import http from '@/http/request.js';
import { userDataStore } from '@/store/user';
export default defineComponent({
    components: {
        SvgIcon,
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const url = ''
        let userData = userDataStore();
        const dataContainer = reactive({
            userInfo: toRef(userData, 'userInfo'),
            loading: false,
            activeName: 'first',
            tableData: {},
            page: 1,
            limit: 10,
            classify: 1,
            dialogFormVisibleU: false,
            titles: '添加',
            id: 0,
            name: "",
            imageUrl: "",
            url: "",
            targetId: '',
            description: "",
            state: 0,
            routeUrl: '',
            active: 1,
            inactive: 2,
            userNameT: '',
            contentT: '',
            typeT: '',
            inviteVerifyData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '等待处理',
                    value: 1
                },
                {
                    label: '封禁账号',
                    value: 2
                },
                {
                    label: '已驳回',
                    value: 3
                },
                {
                    label: '通过但不做处理',
                    value: 4
                }
            ]


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '用户投诉') {
                dataContainer.classify = 1
                dataSelect();
            }
            if (event.srcElement.innerText == '群组投诉') {
                dataContainer.classify = 2
                dataSelect();
            }
        }
        /**
         * 搜索
         */
        function handleSearch() {
            dataContainer.page = 1
            dataSelect();
        }
        function clearSearch() {
            dataContainer.page = 1
            dataContainer.userNameT = ''
            dataContainer.contentT = ''
            dataContainer.typeT = ''
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.get('admin/complaint/page', {
                params: {
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                    userName: dataContainer.userNameT,
                    targetType: dataContainer.classify,
                    targetUserName: dataContainer.contentT,
                    targetChatRoomsName: '',
                    status: dataContainer.typeT,
                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableData = {}
                let returnData = res.data
                dataContainer.tableData = returnData
            })
        }
        dataSelect()
        /**  分页事件*/
        function handleSizeChange(val) {
            dataContainer.limit = val
            dataSelect()
        }
        function handleCurrentChange(val) {
            dataContainer.page = val
            dataSelect()
        }
        function changeBtn(row) {
            http.post('admin/base/banner/updateState', {

                id: row.id,
                state: row.state,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '修改成功',
                        type: 'success',
                        onClose: () => {
                            dataSelect()
                        }
                    })
                } else {
                    ElMessage({
                        message: res.msg,
                        type: 'warning',
                        onClose: () => {
                            dataSelect()
                        }
                    })
                }
            })
        }
        /**
         * 添加、修改弹框
         */
        function addChangeU(row) {
            dataContainer.titles = '审核'
            dataContainer.id = row.id
            dataContainer.targetId = row.targetId
            dataContainer.description = ''
            dataContainer.state = ''

            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data.path
        }
        console.log()
        function StairNoticeToU() {

            http.post('admin/complaint/updateComplaint', {
                id: dataContainer.id,
                targetId: dataContainer.targetId,
                feedback: dataContainer.description,
                status: dataContainer.state,
                handlerId: dataContainer.userInfo.userId,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleU = false
                            dataSelect()
                        }
                    })
                } else {
                    ElMessage({
                        message: res.msg,
                        type: 'warning',
                        onClose: () => {
                            dataSelect()
                        }
                    })
                }
            })
        }
        /** 删除 */
        function handleDelete(data) {
            http.post('admin/base/banner/delete', {
                id: data.id
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('删除成功');
                    dataSelect();
                } else {
                    messageError(res.msg);
                }
            })
        }
        return {
            dataContainer,
            addChangeU,
            handleClick,
            handleSearch,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            clearSearch,

        };
    },
});
</script>



<style lang="scss" scoped>
.new-tag-page-view {
    display: flex;
    flex-direction: column;
    width: 100%;
    justify-content: center;
    align-items: center;

    >.container {
        // background-color: white;
        width: 100%;
        max-width: 1200px;
        height: fit-content;
        border-radius: 12px;
        padding: 60px 15px;
        box-sizing: border-box;
        display: flex;
        flex-direction: column;
        align-items: center;
        background-image: url(https://cn.bing.com/th?id=OHR.MtPrevostDuncan_ZH-CN2333619635_1920x1080.jpg&rf=LaDigue_1920x1080.jpg&pid=hp);
        background-size: cover;
        background-repeat: no-repeat;
        box-shadow: 1px 1px 3px 0 rgba(0, 0, 0, 0.319);
        background-position: center top;

        >.title {
            background: -webkit-linear-gradient(120deg, #83befa 30%, #409eff);
            -webkit-background-clip: text;
            background-clip: text;
            -webkit-text-fill-color: transparent;
            font-size: 50px;
            margin-bottom: 55px;
            letter-spacing: 5px;
            font-weight: bold;
        }

        >.search {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            align-items: center;
            width: 100%;
            margin-bottom: 30px;

            :deep(.el-input) {
                width: 100%;
                max-width: 700px;
                height: 50px;
                border: 2px solid rgb(3, 3, 3);
                box-shadow: 1px 1px 3px 0 rgba(0, 0, 0, 0.319);
                border-radius: 12px;
                overflow: hidden;
                font-size: 15px;
                padding: 0 15px;
                backdrop-filter: blur(12px);
                background-color: #ffffff3d;

                .el-input__wrapper {
                    box-shadow: none !important;
                    padding: 0 !important;

                    input {
                        color: rgb(255, 255, 255);
                    }
                }

                .el-input__suffix {
                    .el-icon {
                        font-size: 20px !important;
                        color: #3c3c3c !important;
                    }
                }
            }
        }

        >.item-list {
            display: flex;
            flex-direction: row;
            justify-content: center;
            flex-wrap: wrap;

            >.item {
                padding: 30px 30px;

                >.container {
                    display: flex;
                    flex-direction: column;
                    align-items: center;
                    justify-content: center;
                    position: relative;
                    cursor: pointer;
                    color: white;

                    &:hover {
                        >.icon {
                            transform: scale(1.1);
                            box-shadow: 3px 3px rgba(0, 0, 0, 0.1);
                        }

                        >.name {
                            color: #5240ff;
                            font-weight: bold;
                        }
                    }

                    >.icon {
                        width: 60px;
                        height: 60px;
                        display: flex;
                        flex-direction: row;
                        align-items: center;
                        justify-content: center;
                        background-color: rgb(240, 240, 240);
                        border-radius: 50%;
                        transition: all 0.2s;
                        border: 2px solid rgb(3, 3, 3);
                        box-sizing: border-box;
                        box-shadow: 1px 1px 1px 0 rgba(0, 0, 0, 0.653);
                        color: rgb(56, 56, 56);
                    }

                    >.name {
                        transition: all 0.2s;
                        width: 150px;
                        text-align: center;
                        position: absolute;
                        top: calc(100% + 10px);
                    }
                }
            }
        }
    }
}
</style>
