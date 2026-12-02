<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="聊天会话" name="first">

                <div style="margin: 20px;">
                    <div style="display: inline-block;margin: 5px;">
                        <span>用户昵称：</span>
                        <el-input v-model="dataContainer.userNameT" placeholder="请输入用户昵称"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>内容：</span>
                        <el-input v-model="dataContainer.contentT" placeholder="请输入内容"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                    <!-- <el-button size="small" type="primary" @click="addChangeU()">添加</el-button> -->
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100">
                        <template #default="scope">
                            {{ scope.$index + 1 }}
                        </template>
                    </el-table-column>
                    <el-table-column prop="senderUserName" label="用户昵称">
                        <template #default="scope">
                            <div v-if="scope.row.senderUserName" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.senderUserId)">
                                {{ scope.row.senderUserName ? scope.row.senderUserName : '未绑定' }}
                            </div>
                            <div v-if="scope.row.receiverUserName" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.receiverUserId)">
                                {{ scope.row.receiverUserName ? scope.row.receiverUserName : '未绑定' }}
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="senderAvatar" label="用户图头">
                        <template #default="scope">
                            <img v-if="scope.row.senderAvatar" :src="scope.row.senderAvatar"
                                style="width: 60px;height: 60px;margin: 3px;" />
                            <img v-if="scope.row.receiverAvatar" :src="scope.row.receiverAvatar"
                                style="width: 60px;height: 60px;margin: 3px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="messageCount" label="信息数量" width="180"></el-table-column>

                    <el-table-column prop="lastMessageTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="ltChange(scope.row)"
                                style="margin: 5px;">聊天记录</el-button>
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
            <el-dialog v-model="dataContainer.dialogFormVisibleLt" title="聊天记录" width="80%" center>
                <div style="margin: 10px;">
                    <div style="display: inline-block;margin: 5px;">
                        <span>用户昵称：</span>
                        <el-input v-model="dataContainer.userNameC" placeholder="请输入用户昵称"
                            @keydown.enter.native="handleSearchLt" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>聊天内容：</span>
                        <el-input v-model="dataContainer.contentC" placeholder="请输入聊天内容"
                            @keydown.enter.native="handleSearchLt" style="width: 150px;" />
                    </div>

                    <el-button size="small" type="primary" plain @click="handleSearchLt()">查询</el-button>
                    <el-button size="small" type="primary" plain @click="clearSearchLt()">重置</el-button>
                </div>
                <el-table :data="dataContainer.tableDataLt.records" v-loading="dataContainer.loadingCy">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="senderUserName" label="用户昵称">
                        <template #default="scope">
                            <span v-if="scope.row.senderUserName" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.senderUserId)">
                                {{ scope.row.senderUserName ? scope.row.senderUserName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="senderAvatar" label="用户图头">
                        <template #default="scope">
                            <img v-if="scope.row.senderAvatar" :src="scope.row.senderAvatar"
                                style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="type" label="内容类型">
                        <template #default="scope">
                            <span v-if="scope.row.type == 1">普通消息</span>
                            <span v-if="scope.row.type == 2">表情</span>
                            <span v-if="scope.row.type == 3">图片</span>
                            <span v-if="scope.row.type == 4">视频</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="content" label="聊天内容">
                        <template #default="scope">
                            <span v-if="scope.row.type == 1">{{ scope.row.content }}</span>
                            <span v-if="scope.row.type == 2">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content"
                                            alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                                    </template>
                                </el-popover>
                            </span>
                            <span v-if="scope.row.type == 3">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content"
                                            alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                                    </template>
                                </el-popover>
                            </span>
                            <span v-if="scope.row.type == 4">
                                <video style="width: 180px;height: 100px;" :src="scope.row.content" type="audio/wav"
                                    controls="controls"></video>
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChangeLt" @current-change="handleCurrentChangeLt"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataLt.total">
                    </el-pagination>
                </div>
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
import userApi from '@/http/user.js';
export default defineComponent({
    components: {
        SvgIcon,
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const url = ''
        const dataContainer = reactive({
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
            sort: 0,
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
                    label: '普通消息',
                    value: 1
                },
                {
                    label: '表情',
                    value: 2
                },
                {
                    label: '图片',
                    value: 3
                },
                {
                    label: '视频',
                    value: 4
                }
            ],
            pageC: 1,
            limitC: 10,
            userNameC: '',
            phoneC: '',
            typeC: '',
            contentC: '',
            receiverUserId: '',
            senderUserId: '',
            dialogFormVisibleLt: false,
            loadingCy: false,
            tableDataLt: {},


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '聊天会话') {
                dataContainer.classify = 1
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
            http.post('admin/history/chatHistory', {
                // params: {
                page: dataContainer.page,
                limit: dataContainer.limit,
                // targetType: dataContainer.classify,
                userName: dataContainer.userNameT,
                // type:dataContainer.typeT,
                // content: dataContainer.contentT,
                // }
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
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.name = row.name
                dataContainer.imageUrl = row.imageUrl
                dataContainer.url = row.url
                dataContainer.sort = row.sort
                dataContainer.description = row.description
                dataContainer.state = row.state
            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.name = ''
                dataContainer.imageUrl = ''
                dataContainer.url = ''
                dataContainer.sort = ''
                dataContainer.description = ''
                dataContainer.state = ''
            }
            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data.path
        }
        function StairNoticeToU() {

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'admin/base/banner/save'
            } else {
                dataContainer.routeUrl = 'admin/base/banner/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                name: dataContainer.name,
                imageUrl: dataContainer.imageUrl,
                classify: dataContainer.classify,
                url: dataContainer.url,
                sort: dataContainer.sort,
                description: dataContainer.description,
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
        /** 聊天记录 弹框 */
        function ltChange(row) {
            dataContainer.receiverUserId = row.receiverUserId
            dataContainer.senderUserId = row.senderUserId
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataContainer.typeC = ''
            dataContainer.contentC = ''
            dataContainer.pageC = 1

            dataSelectLt();
            dataContainer.dialogFormVisibleLt = true
        }
        /** 聊天记录 数据 */
        function dataSelectLt() {
            dataContainer.loadingCy = true
            http.post('admin/history/userChatHistory', {
                // params: {
                page: dataContainer.pageC,
                limit: dataContainer.limitC,
                receiverUserId: dataContainer.receiverUserId,
                senderUserId: dataContainer.senderUserId,
                userName: dataContainer.userNameC,
                // phone: dataContainer.phoneC,
                // targetType:2,
                // type:dataContainer.typeC,
                content: dataContainer.contentC,
                // }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loadingCy = false;
                dataContainer.tableDataLt = {}
                let returnData = res.data
                dataContainer.tableDataLt = returnData
            })
        }
        function handleSearchLt() {
            dataSelectLt();
        }
        function clearSearchLt() {
            dataContainer.pageC = 1
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataContainer.typeC = ''
            dataContainer.contentC = ''
            dataSelectLt();
        }
        function handleSizeChangeLt(val) {
            dataContainer.limitC = val
            dataSelectLt()
        }
        function handleCurrentChangeLt(val) {
            dataContainer.pageC = val
            dataSelectLt()
        }
        /** 跳转用户 */
        function updates(userId, querys) {
            router.push({
                name: 'userDetail',
                query: {
                    userId: userId,
                },
                params: {
                    sign: userId || new Date().getTime(),
                    querys,
                },
            });
        }
        function isAuth(res) {
            return userApi.isAuth(res)
        }


        return {
            isAuth,
            dataContainer,
            addChangeU,
            handleClick,
            handleSearch,
            clearSearch,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            ltChange,
            dataSelectLt,
            handleSearchLt,
            clearSearchLt,
            handleSizeChangeLt,
            handleCurrentChangeLt,
            updates,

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
