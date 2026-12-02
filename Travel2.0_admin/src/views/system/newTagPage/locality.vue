<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="团队定制列表" name="first">
                <div style="margin: 20px;">

                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>状态：</span>
                        <el-select v-model="dataContainer.statusT" class="m-2" placeholder="请选择状态" style="width: 150px;"
                            @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.statusData" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div> -->
                    <div style="display: inline-block;margin: 5px;">
                        <span>姓名：</span>
                        <el-input v-model="dataContainer.usernameT" placeholder="请输入姓名"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>电话:</span>
                        <el-input v-model="dataContainer.phoneT" placeholder="请输入电话"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                    <!-- <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('locality:add')">添加</el-button> -->
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="userId" label="姓名" width="100">
                        <template #default="scope">
                            <span style="color: #13ce66;cursor: pointer;" @click="updates(scope.row.userId)">
                                {{ scope.row.username ? scope.row.username : '-' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="phone" label="联系电话">
                    </el-table-column>
                    <el-table-column prop="num" label="人数">
                    </el-table-column>
                    <el-table-column prop="content" label="目的地需求" width="300"></el-table-column>
                    <el-table-column prop="startTime" label="开始时间" width="180"></el-table-column>
                    <el-table-column prop="endTime" label="结束时间" width="180"></el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 3px;"
                                :disabled="!isAuth('locality:update')">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 3px;"
                                :disabled="!isAuth('locality:delete')">删除</el-button>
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


            <!-- 添加/修改 卡片 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <!-- <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">选择用户 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.username" type="text"
                        placeholder="请输入姓名"></el-input>
                </div> -->
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">姓名 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.username" type="text"
                        placeholder="请输入姓名"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">联系电话 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.phone" type="text"
                        placeholder="请输入联系电话"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">人数 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.num" type="text" placeholder="请输入人数"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">开始时间 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.startTime" type="text"
                        placeholder="请输入开始时间"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">结束时间 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.endTime" type="text"
                        placeholder="请输入结束时间"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">目的地需求 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.content" type="text"
                        placeholder="请输入目的地需求"></el-input>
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

            dialogFormVisibleU: false,
            titles: '添加',

            cardImg: "",

            usernameT: '',
            phoneT: '',
            statusT: '',
            statusData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '正常',
                    value: 1
                },
                {
                    label: '禁用',
                    value: 2
                }
            ],

            id: '',
            userId: 1, //用户id
            username: "", //姓名
            phone: "", //联系电话
            num: 1, //人数
            startTime: "2025-09-04 14:53:57", //开始时间
            endTime: "2025-09-04 14:53:57", //结束时间
            content: "", //目的地需求




        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '团队定制列表') {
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
            dataContainer.usernameT = ''
            dataContainer.phoneT = ''
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.post('admin/travelDemand/page', {
                // params: {
                page: dataContainer.page,
                limit: dataContainer.limit,
                userName: dataContainer.usernameT,
                phone: dataContainer.phoneT,
                // cardCategoryId: dataContainer.inviteVerifyT,
                // status: dataContainer.statusT,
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


        /**
         * 添加、修改 卡片弹框
         */
        function addChangeU(row) {
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.userId = row.userId
                dataContainer.username = row.username
                dataContainer.phone = row.phone
                dataContainer.num = row.num
                dataContainer.startTime = row.startTime
                dataContainer.endTime = row.endTime
                dataContainer.content = row.content



            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.userId = ''
                dataContainer.username = ''
                dataContainer.phone = ''
                dataContainer.num = ''
                dataContainer.startTime = ''
                dataContainer.endTime = ''
                dataContainer.content = ''


            }
            dataContainer.dialogFormVisibleU = true
        }
        // 确认 添加、修改
        function StairNoticeToU() {

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'admin/travelDemand/save'
            } else {
                dataContainer.routeUrl = 'admin/travelDemand/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                userId: dataContainer.userId,
                username: dataContainer.username,
                phone: dataContainer.phone,
                num: dataContainer.num,
                startTime: dataContainer.startTime,
                endTime: dataContainer.endTime,
                content: dataContainer.content,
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
            http.post('admin/travelDemand/delete', {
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

            StairNoticeToU,
            handleDelete,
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
