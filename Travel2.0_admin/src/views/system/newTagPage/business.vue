<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="投诉列表" name="first">
                <div style="text-align: right;margin: 5px 20px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="complaintId" label="编号" width="100" fixed="left"></el-table-column>

                    <!-- <el-table-column prop="cityName" label="代理城市"></el-table-column> -->
                    <el-table-column prop="indentNumber" label="订单号" width="200" align="center">
                    </el-table-column>
                    <el-table-column prop="nickName" label="被投诉的师傅" width="180" fixed="left">
                        <template #default="scope">
                            <span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">
                                {{ scope.row.nickName ? scope.row.nickName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="illegal" label="投诉类型" width="150">
                        <!-- <template #default="scope">
                                <div v-if="scope.row.complaintType=='1'">取消订单</div>
                                <div v-if="scope.row.complaintType=='2'">拒绝系统推单</div>
                                <div v-if="scope.row.complaintType=='3'">残损违规</div>
                            </template> -->
                    </el-table-column>
                    <el-table-column prop="wrongExplain" label="违规说明" width="300"></el-table-column>
                    <el-table-column prop="resultHanding" label="处理结果" width="120" align="center">
                        <template #default="scope">
                            <span v-if="scope.row.complaintState == '5'">待审核</span>
                            <span v-else-if="scope.row.complaintState == '6'">投诉未通过</span>
                            <span v-else>投诉通过</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="complaintTime" label="投诉时间" width="100"></el-table-column>
                    <!-- <el-table-column prop="appealType" label="申诉类型" width="100">
                            <template #default="scope">
                                <div v-if="scope.row.appealType=='1'">取消订单</div>
                                <div v-if="scope.row.appealType=='2'">拒绝系统推单</div>
                                <div v-if="scope.row.appealType=='3'">残损违规</div>
                            </template>
                        </el-table-column> -->
                    <el-table-column prop="appealMessage" label="申诉理由" width="200" align="center">
                    </el-table-column>

                    <el-table-column prop="appealTime" label="申诉时间" width="100"></el-table-column>
                    <el-table-column prop="auditMessage" label="申诉结果" width="200" align="center">
                    </el-table-column>
                    <el-table-column prop="complaintState" label="状态" width="100" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.complaintState == '1'">可申诉</span>
                            <span v-if="scope.row.complaintState == '2'">申诉中</span>
                            <span v-if="scope.row.complaintState == '3'">申诉未通过</span>
                            <!-- <span v-if="scope.row.complaintState=='4'">申诉未通过</span> -->
                            <span v-if="scope.row.complaintState == '4'">申诉通过</span>
                            <span v-if="scope.row.complaintState == '5'">待审核</span>
                            <span v-if="scope.row.complaintState == '6'">投诉未通过</span>
                        </template>
                    </el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">

                            <el-button size="small" type="warning" plain v-if="scope.row.complaintState == '5'"
                                @click="refuseClick(scope.row)" :disabled="!isAuth('business:jujue')"
                                style="margin: 5px;">拒绝投诉
                            </el-button>
                            <!-- :disabled="!isAuth('autonym:jujue') || scope.row.checkCertification !== '0'" -->
                            <el-button size="small" type="warning" v-else @click="refuseClick(scope.row)"
                                :disabled="!isAuth('business:jujue')" style="margin: 5px;">拒绝申诉
                            </el-button>
                            <el-button size="small" type="primary" plain v-if="scope.row.complaintState == '5'"
                                @click="passClicks1(scope.row)" :disabled="!isAuth('business:tongguo')"
                                style="margin: 5px;">通过投诉
                            </el-button>
                            <!--  :disabled="!isAuth('autonym:tongguo') || scope.row.checkCertification !== '0'" -->
                            <el-button size="small" type="primary" v-else @click="passClicks(scope.row)"
                                :disabled="!isAuth('business:tongguo')" style="margin: 5px;">通过申诉
                            </el-button>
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
            <el-tab-pane label="投诉分类" name="second">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearchCl()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableDataClass.list" v-loading="dataContainer.loading"
                    style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="illegal" label="名称"></el-table-column>
                    <el-table-column prop="forfeitMoney" label="投诉扣除金额"></el-table-column>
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
                    <el-pagination @size-change="handleSizeChangeCl" @current-change="handleCurrentChangeCl"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataClass.totalCount">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.illegal" type="text"
                        placeholder="请输入名称"></el-input>
                </div>

                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">投诉扣除金额：</span>
                    <el-input style="width:50%;" v-model="dataContainer.forfeitMoney" type="text"
                        placeholder="请输入投诉扣除金额"></el-input>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
            <!-- 任务拒绝弹框 -->
            <el-dialog title="审核拒绝" v-model="dataContainer.dialogFormVisible" center>
                <div style="margin-bottom: 10px;">
                    <span
                        style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">拒绝理由：</span>
                    <el-input style="width:50%;" v-model="dataContainer.content" type="textarea" :rows="4"
                        placeholder="请输入拒绝理由">
                    </el-input>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisible = false" style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="refuseto()" style="margin: 10px;">确认</el-button>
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
            tableDataClass: {},
            page: 1,
            limit: 10,
            classify: 1,
            dialogFormVisibleU: false,
            titles: '添加',
            id: 0,
            illegal: "",
            forfeitMoney: 0,

            state: 0,
            routeUrl: '',
            active: 1,
            inactive: 2,
            dialogFormVisible: false,
            content: '',
            helpTakeId: '',
            indentNumbers: '',
            complaintId: '',


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '投诉列表') {
                dataSelect();
            }
            if (event.srcElement.innerText == '投诉分类') {
                dataSelectClass();
            }
        }
        /**
         * 搜索
         */
        function handleSearch() {
            dataContainer.page = 1
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.get('adminerrand/findAllAppeal', {
                params: {
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                    complaintState: '',
                    indentNumber: '',
                    illegalId: '',
                    cityId: '',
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
        function handleSizeChangeCl(val) {
            dataContainer.limit = val
            dataSelectClass()
        }
        function handleCurrentChangeCl(val) {
            dataContainer.page = val
            dataSelectClass()
        }
        function handleSearchCl() {
            dataContainer.page = 1
            dataSelectClass();
        }
        // 投诉分类
        function dataSelectClass() {
            dataContainer.loading = true
            http.get('/adminerrand/selectIllegalTypePage', {
                params: {
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableDataClass = {}
                let returnData = res.data
                dataContainer.tableDataClass = returnData
            })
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
                dataContainer.illegal = row.illegal
                dataContainer.imageUrl = row.imageUrl
                dataContainer.url = row.url
                dataContainer.forfeitMoney = row.forfeitMoney
                dataContainer.description = row.description
                dataContainer.state = row.state
            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.illegal = ''
                dataContainer.imageUrl = ''
                dataContainer.url = ''
                dataContainer.forfeitMoney = ''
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
                dataContainer.routeUrl = 'adminerrand/insertIllegalType'
            } else {
                dataContainer.routeUrl = 'adminerrand/updateIllegalType'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                illegal: dataContainer.illegal,
                forfeitMoney: dataContainer.forfeitMoney,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleU = false
                            dataSelectClass()
                        }
                    })
                } else {
                    ElMessage({
                        message: res.msg,
                        type: 'warning',
                        onClose: () => {
                            dataSelectClass()
                        }
                    })
                }
            })
        }
        /** 删除 */
        function handleDelete(data) {
            http.get('adminerrand/deleteIllegalType', {
                params: {
                    id: data.id
                }
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('删除成功');
                    dataSelectClass();
                } else {
                    messageError(res.msg);
                }
            })
        }
        // 注销
        function deleteuser(row) {

            http.post('user/deleteUserByUserId/' + row.userId, {}, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('操作成功');
                    dataSelect();
                } else {
                    messageError(res.msg);
                }
            })

        }
        //拒绝
        function refuseClick(rows) {
            console.log(rows.indentNumber, rows.complaintState, '1111111111')
            if (rows.complaintState == '2') {
                dataContainer.status = 3
            }
            if (rows.complaintState == '5') {
                dataContainer.status = 6
            }

            dataContainer.helpTakeId = rows.riderUserId
            dataContainer.content = ''
            dataContainer.indentNumbers = rows.indentNumber
            dataContainer.complaintId = rows.complaintId
            dataContainer.dialogFormVisible = true
        }
        function refuseto() {
            if (dataContainer.content == '') {
                ElNotification({
                    title: '提示',
                    message: '请输入拒绝理由',
                    duration: 0,
                    type: 'warning'
                })
                return
            }

            if (dataContainer.status == 3) {
                http.post('indent/updateComplaintState', {
                    riderUserId: dataContainer.helpTakeId,
                    indentNumber: dataContainer.indentNumbers,
                    complaintState: dataContainer.status,
                    auditMessage: dataContainer.content,
                    complaintId: dataContainer.complaintId,
                }, {}).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        ElMessage({
                            message: '操作成功',
                            type: 'success',
                            onClose: () => {
                                dataContainer.dialogFormVisible = false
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
            if (dataContainer.status == 6) {
                http.get('indent/updateCustomerComplaint', {
                    params: {
                        complaintState: dataContainer.status,
                        complaintId: dataContainer.complaintId,
                        auditMessage: '驳回投诉',

                    }
                }, {
                }).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        ElMessage({
                            message: '操作成功',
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

        }
        //单条投诉通过
        function passClicks1(row) {
            console.log(row.indentNumber, row, '22222222')
            dataContainer.status = 1
            dataContainer.content = '同意'
            http.get('indent/updateCustomerComplaint', {
                params: {
                    complaintState: dataContainer.status,
                    complaintId: dataContainer.complaintId,
                    auditMessage: '审核通过',

                }
            }, {
            }).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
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
        //单条任务通过
        function passClicks(row) {
            console.log(row.indentNumber, row, '22222222')
            dataContainer.status = 4
            dataContainer.content = '同意'
            http.post('indent/updateComplaintState', {
                riderUserId: row.helpTakeId,
                indentNumber: row.indentNumbers,
                complaintState: dataContainer.status,
                auditMessage: '审核通过',
                complaintId: row.complaintId,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisible = false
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
        /** 跳转用户详情 */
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
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            deleteuser,
            refuseClick,
            refuseto,
            passClicks1,
            passClicks,
            dataSelectClass,
            handleSizeChangeCl,
            handleCurrentChangeCl,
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
