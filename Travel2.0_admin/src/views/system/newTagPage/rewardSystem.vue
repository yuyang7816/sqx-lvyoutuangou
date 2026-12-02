<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="企业列表" name="first">
                <div style="display: inline-block;margin: 5px;">
                    <span>状态：</span>
                    <el-select v-model="dataContainer.statusT" class="m-2" placeholder="请选择状态" style="width: 150px;"
                        @change="handleSearch">
                        <el-option v-for="(item, index) in dataContainer.statesnum" :key="index" :label="item.label"
                            :value="item.value" />
                    </el-select>
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>企业名称：</span>
                    <el-input v-model="dataContainer.nameT" placeholder="请输入企业名称" @keydown.enter.native="handleSearch"
                        style="width: 150px;" />
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>联系方式:</span>
                    <el-input v-model="dataContainer.phoneT" placeholder="请输入联系方式" @keydown.enter.native="handleSearch"
                        style="width: 150px;" />
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>法人名称:</span>
                    <el-input v-model="dataContainer.legalPersonNameT" placeholder="请输入法人名称"
                        @keydown.enter.native="handleSearch" style="width: 150px;" />
                </div>
                <el-button size="small" type="primary" @click="handleSearch()">刷新</el-button>
                <el-button size="small" type="primary" plain @click="clearSearch()">重置</el-button>

                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="firmId" label="编号" width="80" fixed="left">
                    </el-table-column>
                    <el-table-column prop="name" label="企业名称" fixed="left">
                    </el-table-column>
                    <el-table-column prop="phone" label="联系方式">
                    </el-table-column>
                    <el-table-column prop="location" label="企业所在地" width="200">
                    </el-table-column>
                    <el-table-column prop="legalPersonName" label="法人名称">
                    </el-table-column>
                    <el-table-column prop="businessHours" label="营业时间">
                    </el-table-column>
                    <el-table-column prop="registrationTime" label="注册时间">
                    </el-table-column>
                    <el-table-column prop="registeredCapital" label="注册资金（万）">
                    </el-table-column>
                    <el-table-column prop="license" label="营业执照">
                        <template #default="scope">
                            <div v-if="scope.row.license == null || scope.row.license == ''">
                                暂无图片
                            </div>
                            <div v-else-if="scope.row.license.includes(',')" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                                    v-for="(item, index) in scope.row.license.split(',')" :key="index">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="item" alt="">
                                    </template>
                                </el-popover>
                            </div>
                            <div v-else>
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.license"
                                            alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.license" alt="">
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <!-- <el-table-column prop="qrCode" label="企业群二维码">
                        <template #default="scope">
                            <div v-if="scope.row.qrCode == null || scope.row.qrCode == ''">
                                暂无图片
                            </div>
                            <div v-else-if="scope.row.qrCode.includes(',')" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                                    v-for="(item, index) in scope.row.qrCode.split(',')" :key="index">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="item" alt="">
                                    </template>
                                </el-popover>
                            </div>
                            <div v-else>
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.qrCode"
                                            alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.qrCode" alt="">
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column> -->
                    <el-table-column prop="status" label="状态" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.status == 1">已通过</span>
                            <span v-if="scope.row.status == 2">已拒绝</span>
                            <span v-if="scope.row.status == 3">待审核</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="reason" label="审核说明" width="160">
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="160">
                    </el-table-column>
                    <el-table-column label="操作" width="160" fixed="right">
                        <template #default="scope">
                            <!-- <el-button size="small" type="primary" pl @click="shenheNoticeToU(scope.row, 1)"
                                :disabled="!isAuth('authentication:pass')" style="margin: 5px;"
                                v-if="scope.row.status == 3" plain>通过</el-button> -->
                            <el-button size="small" type="warning" @click="shenheChangeU(scope.row, 2)"
                                :disabled="!isAuth('authentication:refuse')" style="margin: 5px;"
                                v-if="scope.row.status == 3" plain>审核</el-button>
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('authentication:update')">修改</el-button>
                            <!-- <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('authentication:delete')">删除</el-button> -->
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
                    <span style="width: 200px;display: inline-block;text-align: right;">企业名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.name" type="text"
                        placeholder="请输入企业名称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">企业所在地：</span>
                    <el-input style="width:50%;" v-model="dataContainer.location" type="text"
                        placeholder="请输入企业所在地"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">法人名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.legalPersonName" type="text"
                        placeholder="请输入法人名称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">营业时间：</span>
                    <!-- <el-input style="width:50%;" v-model="dataContainer.businessHours" type="text"
                        placeholder="请输入营业时间"></el-input> -->
                    <el-time-select v-model="dataContainer.startTime" :max-time="dataContainer.endTime" class="mr-4"
                        placeholder="开始时间" start="08:30" step="00:15" end="18:30" style="width:200px;" /> -
                    <el-time-select v-model="dataContainer.endTime" :min-time="dataContainer.startTime"
                        placeholder="结束时间" start="08:30" step="00:15" end="18:30" style="width:200px;" />
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">注册资金：</span>
                    <el-input style="width:50%;" v-model="dataContainer.registeredCapital" type="text"
                        placeholder="请输入注册资金"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">注册时间：</span>
                    <!-- <el-input style="width:50%;" v-model="dataContainer.registrationTime" type="text"
                        placeholder="请输入注册时间"></el-input> -->
                    <el-date-picker v-model="dataContainer.registrationTime" type="date" placeholder="请选择日期"
                        style="width:50%;" />
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">营业执照：</span>
                    <div style="display: inline-block;">
                        <el-upload class="avatar-uploader" v-model="dataContainer.license"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                            :on-success="handleAvatarSuccess1">
                            <img v-if="dataContainer.license" :src="dataContainer.license" class="avatar"
                                style="width: 148px;height: 148px;" />
                            <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg">
                            </SvgIcon>
                        </el-upload>
                    </div>
                </div>
                <!-- <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">企业群二维码：</span>
                    <div style="display: inline-block;">
                        <el-upload class="avatar-uploader" v-model="dataContainer.qrCode"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                            :on-success="handleAvatarSuccess2">
                            <img v-if="dataContainer.qrCode" :src="dataContainer.qrCode" class="avatar"
                                style="width: 148px;height: 148px;" />
                            <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg">
                            </SvgIcon>
                        </el-upload>
                    </div>
                </div> -->

                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
            <!-- 审核 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleSh" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
                    <el-radio-group v-model="dataContainer.status" class="ml-4">
                        <el-radio :label="1">通过</el-radio>
                        <el-radio :label="2">拒绝</el-radio>
                    </el-radio-group>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核说明：</span>
                    <el-input style="width:50%;" v-model="dataContainer.checkCertificationMessage" type="textarea"
                        rows="4" placeholder="请输入审核说明"></el-input>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleSh = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="shenheNoticeToU" style="margin: 10px;">确认</el-button>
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
import { ref, defineComponent, reactive, toRef } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import SvgIcon from '@/components/svgIcon/index.vue';
import { messageSuccess, messageError } from '@/action/messagePrompt';
import { findTag, deleteTags } from '@/action/tagListTools';
import http from '@/http/request.js';
import userApi from '@/http/user.js';
import {
    // provinceAndCityData,
    regionData,
    codeToText,
    // provinceAndCityDataPlus,
    // regionDataPlus

} from 'element-china-area-data'
export default defineComponent({
    components: {
        SvgIcon
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const url = ''
        const cascaderAddr = ref(regionData);
        const multipleTableRef = ref()
        const getCodeToText = (codeStr) => {
            let codeArray = codeStr.split(",");
            let area = codeToText[codeArray[0]] + codeToText[codeArray[1]] + codeToText[codeArray[2]];
            return area;
        }
        const dataContainer = reactive({
            loading: false,
            activeName: 'first',
            tableData: {},
            page: 1,
            limit: 10,
            classify: -1,
            dialogFormVisibleU: false,
            titles: '添加',
            routeUrl: '',
            statusT: '',
            nameT: '',
            phoneT: '',
            legalPersonNameT: '',
            statesnum: [{
                value: '',
                label: '全部'
            },
            {
                value: 3,
                label: '待审核'
            }, {
                value: 1,
                label: '已通过'
            }, {
                value: 2,
                label: '已拒绝'
            }
            ],
            nickNameT: '',
            phoneT: '',
            dialogFormVisibleSh: false,
            id: '',
            name: '',
            img: '',
            sort: '',
            parentId: 1,
            // 
            firmId: '', //企业Id
            userId: '', //用户id
            phone: '', //联系方式(登录账号)
            name: '', //企业名称
            location: '', //企业所在地
            legalPersonName: '', //法人名称
            businessHours: '', //营业时间
            registeredCapital: '', //注册资金
            registrationTime: '', //注册时间
            license: '', //营业执照照片地址
            status: '', //企业状态: 1已通过 2已拒绝 3待审核
            startTime: '',
            endTime: '',
            qrCode: '',


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '企业列表') {
                dataContainer.parentId = 1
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

            dataContainer.statusT = ''
            dataContainer.nameT = ''
            dataContainer.phoneT = ''
            dataContainer.legalPersonNameT = ''
            dataContainer.page = 1
            dataSelect();
        }


        /** 获取 祝福语 列表数据 */
        function dataSelect() {

            dataContainer.loading = true
            http.post('admin/firm/page', {
                // params: {
                page: dataContainer.page,
                limit: dataContainer.limit,
                name: dataContainer.nameT,
                phone: dataContainer.phoneT,
                legalPersonName: dataContainer.legalPersonNameT,
                status: dataContainer.statusT,

                // }
            }, {
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                }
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
         * 添加、修改弹框
         */
        function addChangeU(row) {
            if (row) {
                dataContainer.firmId = row.firmId
                dataContainer.userId = row.userId
                dataContainer.phone = row.phone
                dataContainer.name = row.name
                dataContainer.location = row.location
                dataContainer.legalPersonName = row.legalPersonName

                if (row.businessHours) {
                    const times = row.businessHours.split('-')
                    dataContainer.startTime = times[0]
                    dataContainer.endTime = times[1]
                    dataContainer.businessHours = row.businessHours
                } else {
                    dataContainer.startTime = ''
                    dataContainer.endTime = ''
                    dataContainer.businessHours = ''
                }
                dataContainer.registeredCapital = row.registeredCapital
                dataContainer.registrationTime = row.registrationTime
                dataContainer.license = row.license
                dataContainer.qrCode = row.qrCode
                dataContainer.status = row.status

                dataContainer.titles = '修改'

            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.name = ''
            }
            dataContainer.dialogFormVisibleU = true

        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.license = file.data.path
        }
        function handleAvatarSuccess2(file, fileList) {
            dataContainer.qrCode = file.data.path
        }

        function StairNoticeToU() {
            // if (dataContainer.name === '') {
            //     ElNotification({
            //         title: '提示',
            //         message: '请输入祝福语',
            //         type: 'warning',
            //     })
            //     return
            // }

            dataContainer.businessHours = dataContainer.startTime + '-' + dataContainer.endTime

            http.post('admin/firm/update', {
                firmId: dataContainer.firmId,
                userId: dataContainer.userId,
                phone: dataContainer.phone,
                name: dataContainer.name,
                location: dataContainer.location,
                legalPersonName: dataContainer.legalPersonName,
                businessHours: dataContainer.businessHours,
                registeredCapital: dataContainer.registeredCapital,
                registrationTime: dataContainer.registrationTime,
                license: dataContainer.license,
            }, {
            }).then((res) => {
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
                        }
                    })
                }
            })



        }
        /** 删除 */
        function handleDelete(data) {
            ElMessageBox.confirm(`确定删除数据?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {

                http.get('admin/blessing/delete', {
                    params: {
                        blessingId: data.id
                    }
                }, {
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded'
                    }
                }).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('删除成功');
                        dataSelect();
                    } else {
                        messageError(res.msg);
                    }
                })
            })
        }
        // 审核 弹框
        function shenheChangeU(row) {
            dataContainer.titles = '审核'
            dataContainer.userId = row.firmId
            dataContainer.checkCertificationMessage = ''
            dataContainer.status = ''
            dataContainer.dialogFormVisibleSh = true
        }
        function shenheNoticeToU(row, index) {
            if (dataContainer.status == '') {
                ElNotification({
                    title: '提示',
                    message: '请选择审核结果',
                    duration: 0,
                    type: 'warning'
                })
                return
            }
            if (dataContainer.status == 2) {
                if (dataContainer.checkCertificationMessage == '') {
                    ElNotification({
                        title: '提示',
                        message: '请输入审核理由',
                        duration: 0,
                        type: 'warning'
                    })
                    return
                }
            }

            http.post('admin/firm/examine', {
                firmId: dataContainer.userId,
                status: dataContainer.status,
                reason: dataContainer.checkCertificationMessage,
            }, {
            }).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleSh = false
                            dataSelect()
                        }
                    })
                } else {
                    ElMessage({
                        message: res.msg,
                        type: 'warning',
                        onClose: () => {
                        }
                    })
                }
            })
        }

        /** 获取列表数据 */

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
            handleAvatarSuccess1,
            handleAvatarSuccess2,
            shenheNoticeToU,
            shenheChangeU,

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
