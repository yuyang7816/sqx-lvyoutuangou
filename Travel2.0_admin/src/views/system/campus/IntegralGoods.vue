<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="配置列表" name="first">
                <div style="text-align:right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('couponYhq:add')">新增</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="180" fixed="left">
                    </el-table-column>
                    <el-table-column prop="amount" label="充值金额">
                    </el-table-column>
                    <!-- <el-table-column prop="sort" label="排序" width="150">
                    </el-table-column>
                    <el-table-column prop="isEnable" label="是否启用" width="150">
                        <template #default="scope">
                            <span>{{ scope.row.isEnable == 1 ? '启用' : '未启用' }}</span>
                        </template>
</el-table-column> -->
                    <el-table-column prop="createTime" label="创建时间">
                    </el-table-column>
                    <el-table-column label="操作" width="160">
                        <template #default="scope">

                            <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('couponYhq:update')">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('couponYhq:delete')">删除</el-button>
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
                    <span style="width: 200px;display: inline-block;text-align: right;">充值金额:</span>
                    <el-input style="width:50%;" v-model="dataContainer.money" type="text"
                        placeholder="请输入充值金额"></el-input>
                </div>

                <!-- <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">赠送优惠券数量：</span>
                    <el-input style="width:50%;" v-model="dataContainer.couponNum" type="text"
                        placeholder="请输入赠送优惠券数量"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">优惠券名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.couponName" @click="couponIdBtn1()" type="text"
                        placeholder="请输入优惠券名称"></el-input>
                    <el-button @click="qingkongBtn" style="margin: 10px;">清空</el-button>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
                    <el-input style="width:50%;" v-model="dataContainer.sort" type="text"
                        placeholder="请输入排序"></el-input>
                </div>

                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">是否启用：</span>
                    <el-radio-group v-model="dataContainer.isEnable">
                        <el-radio :label="1">是</el-radio>
                        <el-radio :label="0">否</el-radio>
                    </el-radio-group>

                </div> -->


                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>

            <!-- 用户列表 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleUse" title="优惠券列表" width="70%" center>
                <div style="text-align: right;">
                    <el-button size="small" type="primary" plain @click="selectU()">刷新</el-button>
                </div>
                <el-table v-loading="dataContainer.tableDataLoading" :data="dataContainer.userData.records">
                    <el-table-column prop="couponId" label="编号">
                    </el-table-column>
                    <el-table-column prop="couponName" label="优惠券名称">
                    </el-table-column>
                    <el-table-column prop="money" label="优惠券面值" width="100">
                    </el-table-column>
                    <el-table-column prop="minMoney" label="优惠券最低消费" width="150">
                    </el-table-column>
                    <el-table-column prop="validDays" label="优惠券有效期限(天)" width="150">
                        <template #default="scope">
                            <span>{{ scope.row.validDays == 0 ? '永久' : scope.row.validDays }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="操作">
                        <template #default="scope">
                            <el-button class="button-new-tag" size="small" @click="closes2(scope.row)">选择</el-button>
                        </template>
                    </el-table-column>

                </el-table>
                <div class="pagination-container" style="margin: 10px;text-align: right;">
                    <el-pagination @size-change="handleSizeChangeU" @current-change="handleCurrentChangeU"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit1"
                        :current-page="dataContainer.page1" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.userData.total">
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
            statesnum: [{
                value: -1,
                label: '全部'
            },
            {
                value: 0,
                label: '待审核'
            }, {
                value: 1,
                label: '审核成功'
            }, {
                value: 2,
                label: '拒绝'
            }
            ],
            statusT: '',
            nickNameT: '',
            phoneT: '',
            dialogFormVisibleSh: false,
            checkCertificationMessage: '',
            checkCertification: '',

            userId: '',
            phone: '',
            userName: '',

            couponId: '',
            couponName: '',
            rechargeId: '',
            money: '',
            couponNum: '',
            sort: '',

            isEnable: '',
            couponType: '',
            couponNum: '',
            userNameList: [],
            dialogFormVisibleUse: false,
            tableDataLoading: false,
            userData: {},
            inviterCode: '',
            page1: 1,
            limit1: 10,
            userIdList: [],
            userNameList: [],
            xzList: [],






        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '配置列表') {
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

        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.post('admin/rechargeConfig/page', {
                // params: {
                page: dataContainer.page,
                limit: dataContainer.limit,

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
        function handleSizeChangeU(val) {
            dataContainer.limit1 = val
            dataSelect1()
        }
        function handleCurrentChangeU(val) {
            dataContainer.page1 = val
            dataSelect1()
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
                dataContainer.couponId = row.id
                // if (row.tbCoupon) {
                //     dataContainer.couponName = row.tbCoupon.couponName
                // } else {
                //     dataContainer.couponName = ''
                // }

                dataContainer.money = row.amount
                // dataContainer.rechargeId = row.rechargeId
                // dataContainer.couponNum = row.couponNum
                // dataContainer.isEnable = row.isEnable
                // dataContainer.sort = row.sort
            } else {
                dataContainer.titles = '添加'
                dataContainer.couponId = ''
                // dataContainer.couponName = ''
                dataContainer.money = ''
                // dataContainer.rechargeId = ''
                // dataContainer.couponNum = ''
                // dataContainer.sort = ''
                // dataContainer.isEnable = 1
            }
            dataContainer.dialogFormVisibleU = true

        }
        // 清空优惠券
        function qingkongBtn() {
            dataContainer.couponId = ''
            dataContainer.couponName = ''
        }
        function StairNoticeToU() {
            if (dataContainer.money === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入充值金额',
                    type: 'warning',
                })
                return
            }
            // if (dataContainer.couponId != '' || dataContainer.couponNum !== '') {
            //     if (dataContainer.couponId == '') {
            //         ElNotification({
            //             title: '提示',
            //             message: '请选择赠送的优惠券',
            //             type: 'warning',
            //         })
            //         return
            //     }
            //     if (dataContainer.couponNum == '') {
            //         ElNotification({
            //             title: '提示',
            //             message: '请输入赠送数量',
            //             type: 'warning',
            //         })
            //         return
            //     }

            // }

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'admin/rechargeConfig/addConfig'
            } else {
                dataContainer.routeUrl = 'admin/rechargeConfig/updateConfig'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.couponId,
                // couponName: dataContainer.couponName,
                amount: dataContainer.money,
                // rechargeId: dataContainer.rechargeId,
                // couponNum: dataContainer.couponNum,
                // sort: dataContainer.sort,
                // isEnable: dataContainer.isEnable,
            }, {
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                }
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
                            dataSelect()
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
                http.get('admin/rechargeConfig/deleteConfig', {
                    params: {
                        rechargeId: data.rechargeId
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

        // 打开用户列表
        function couponIdBtn1() {
            dataContainer.page1 = 1
            dataSelect1()
            dataContainer.dialogFormVisibleUse = true
        }
        // 获取用户数据列表
        function dataSelect1() {
            dataContainer.tableDataLoading = true
            http.get('admin/coupon/getCouponPageList', {
                params: {
                    page: dataContainer.page1,
                    limit: dataContainer.limit1,

                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.userData = {}
                dataContainer.tableDataLoading = false
                if (res.code == 0) {
                    dataContainer.userData = res.data
                }
            })
        }
        function selectU() {
            dataContainer.page1 = 1
            dataSelect1()
        }

        // 确定选择优惠券
        function closes2(rows) {
            dataContainer.couponName = rows.couponName
            dataContainer.couponId = rows.couponId
            dataContainer.dialogFormVisibleUse = false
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
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            StairNoticeToU,
            handleDelete,
            couponIdBtn1,
            dataSelect1,
            selectU,
            closes2,
            handleSizeChangeU,
            handleCurrentChangeU,
            qingkongBtn,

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
