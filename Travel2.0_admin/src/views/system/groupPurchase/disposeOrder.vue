<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="待发货订单" name="first">
                <div style="margin: 20px;">
                    <div style="display: inline-block;margin: 5px;">
                        <span>商品标题</span>
                        <el-input v-model="dataContainer.userNameT" placeholder="请输入商品标题"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>订单号：</span>
                        <el-input v-model="dataContainer.locationT" placeholder="请输入订单号"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>手机号：</span>
                        <el-input v-model="dataContainer.mobileT" placeholder="请输入手机号"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="margin:5px;display: inline-block;">
                        <span>开始时间：</span>
                        <el-date-picker v-model="dataContainer.startTime" type="date" placeholder="选择开始时间" />
                    </div>
                    <div style="margin:5px;display: inline-block;">
                        <span>截止时间：</span>
                        <el-date-picker v-model="dataContainer.endTime" type="date" placeholder="选择截止时间" />
                    </div>
                    <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                </div>
                <el-table :data="dataContainer.tableData.content" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column fixed prop="img" label="商品图片">
                        <template #default="scope">
                            <img :src="scope.row.img" alt="" width="60" height="60">
                        </template>
                    </el-table-column>
                    <el-table-column prop="title" label="商品标题" width="200">
                    </el-table-column>
                    <el-table-column prop="detailJson" label="规格" width="200">
                    </el-table-column>
                    <el-table-column prop="goodsType.name" label="商品类型">
                    </el-table-column>
                    <el-table-column prop="price" label="商品价格">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.price }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="number" label="商品个数">
                    </el-table-column>
                    <el-table-column prop="descrition" label="订单备注">
                        <template #default="scope">
                            <span>{{ scope.row.descrition ? scope.row.descrition : '未填写' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="orderNum" label="订单号" width="200">
                        <template #default="scope">
                            <span>{{ scope.row.orderNum }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="consignee" label="收货人" width="120">
                    </el-table-column>
                    <el-table-column prop="isExpress" label="是否虚拟商品" width="120">
                        <template #default="scope">
                            <span v-if="scope.row.isExpress == 1">否</span>
                            <span v-else>是</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="mobile" label="手机号" width="120">
                    </el-table-column>
                    <el-table-column prop="detail" label="详细地址" width="120">
                        <template #default="scope">
                            <span>{{ scope.row.provinces }}{{ scope.row.detail }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="postagePrice" label="运费" width="120">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.postagePrice ? scope.row.postagePrice : 0
                                }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="payMoney" label="支付金额" width="120">
                        <template #default="scope">
                            <span style="color: #f56c6c;cursor:pointer;">{{ scope.row.payMoney ? scope.row.payMoney : 0
                                }}</span>
                        </template>
                    </el-table-column>


                    <el-table-column prop="refund" label="退款原因" width="160">
                        <template #default="scope">
                            <span>{{ scope.row.refund ? scope.row.refund : '未退款' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="refusedRefund" label="驳回原因" width="160">
                        <template #default="scope">
                            <span>{{ scope.row.refusedRefund ? scope.row.refusedRefund : '未拒绝' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="payWay" label="支付方式">
                        <template #default="scope">
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 1">app微信</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 2">微信公众号</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 3">微信小程序</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 4">app支付宝</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 5">H5支付宝</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 6">零钱</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 7">积分</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === null">未支付</span>
                        </template>
                    </el-table-column>
                    <el-table-column fixed="right" prop="status" label="订单状态">
                        <template #default="scope">
                            <span style="color: #4f9dec;" v-if="scope.row.status === 1">待付款</span>
                            <span style="color: #4f9dec;" v-if="scope.row.status === 2">待发货 </span>
                            <span style="color: #999999;" v-if="scope.row.status === 3">已发货 </span>
                            <span style="color: #999999;" v-if="scope.row.status === 4">已收货</span>
                            <span style="color: #999999;" v-if="scope.row.status === 5">已取消</span>
                            <span style="color: #4f9dec;" v-if="scope.row.status === 6">退款中</span>
                            <span style="color: #999999;" v-if="scope.row.status === 7">已退款</span>
                            <span style="color: #999999;" v-if="scope.row.status === 8">拒绝退款</span>
                            <span style="color: #f56c6c;" v-if="scope.row.status === 9">拼团中</span>
                            <span style="color: #999999;" v-if="scope.row.status === 10">已评价</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createAt" label="创建时间" width="160">
                    </el-table-column>
                    <el-table-column prop="payTime" label="付款时间" width="160">
                        <template #default="scope">
                            <span>{{ scope.row.payTime ? scope.row.payTime : '未付款' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="finishTime" label="收货时间" width="160">
                        <template #default="scope">
                            <span>{{ scope.row.finishTime ? scope.row.finishTime : '未收货' }}</span>
                        </template>
                    </el-table-column>

                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="danger" @click="handleDeleteFh(scope.row)"
                                style="margin: 5px;">发货</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableData.totalElements">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <el-tab-pane label="待退款订单" name="second">
                <div style="margin: 20px;">
                    <div style="display: inline-block;margin: 5px;">
                        <span>商品标题</span>
                        <el-input v-model="dataContainer.userNameT" placeholder="请输入商品标题"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>订单号：</span>
                        <el-input v-model="dataContainer.locationT" placeholder="请输入订单号"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>手机号：</span>
                        <el-input v-model="dataContainer.mobileT" placeholder="请输入手机号"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="margin:5px;display: inline-block;">
                        <span>开始时间：</span>
                        <el-date-picker v-model="dataContainer.startTime" type="date" placeholder="选择开始时间" />
                    </div>
                    <div style="margin:5px;display: inline-block;">
                        <span>截止时间：</span>
                        <el-date-picker v-model="dataContainer.endTime" type="date" placeholder="选择截止时间" />
                    </div>
                    <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                </div>
                <el-table :data="dataContainer.tableData.content" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column fixed prop="img" label="商品图片">
                        <template #default="scope">
                            <img :src="scope.row.img" alt="" width="60" height="60">
                        </template>
                    </el-table-column>
                    <el-table-column prop="title" label="商品标题" width="200">
                    </el-table-column>
                    <el-table-column prop="detailJson" label="规格" width="200">
                    </el-table-column>
                    <el-table-column prop="goodsType.name" label="商品类型">
                    </el-table-column>
                    <el-table-column prop="price" label="商品价格">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.price }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="number" label="商品个数">
                    </el-table-column>
                    <el-table-column prop="descrition" label="订单备注">
                        <template #default="scope">
                            <span>{{ scope.row.descrition ? scope.row.descrition : '未填写' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="orderNum" label="订单号" width="200">
                        <template #default="scope">
                            <span>{{ scope.row.orderNum }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="consignee" label="收货人" width="120">
                    </el-table-column>
                    <el-table-column prop="isExpress" label="是否虚拟商品" width="120">
                        <template #default="scope">
                            <span v-if="scope.row.isExpress == 1">否</span>
                            <span v-else>是</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="mobile" label="手机号" width="120">
                    </el-table-column>
                    <el-table-column prop="detail" label="详细地址" width="120">
                        <template #default="scope">
                            <span>{{ scope.row.provinces }}{{ scope.row.detail }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="postagePrice" label="运费" width="120">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.postagePrice ? scope.row.postagePrice : 0
                                }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="payMoney" label="支付金额" width="120">
                        <template #default="scope">
                            <span style="color: #f56c6c;cursor:pointer;">{{ scope.row.payMoney ? scope.row.payMoney : 0
                                }}</span>
                        </template>
                    </el-table-column>


                    <el-table-column prop="refund" label="退款原因" width="160">
                        <template #default="scope">
                            <span>{{ scope.row.refund ? scope.row.refund : '未退款' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="refusedRefund" label="驳回原因" width="160">
                        <template #default="scope">
                            <span>{{ scope.row.refusedRefund ? scope.row.refusedRefund : '未拒绝' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="payWay" label="支付方式">
                        <template #default="scope">
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 1">app微信</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 2">微信公众号</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 3">微信小程序</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 4">app支付宝</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 5">H5支付宝</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 6">零钱</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === 7">积分</span>
                            <span style="color: #4f9dec;" v-if="scope.row.payWay === null">未支付</span>
                        </template>
                    </el-table-column>
                    <el-table-column fixed="right" prop="status" label="订单状态">
                        <template #default="scope">
                            <span style="color: #4f9dec;" v-if="scope.row.status === 1">待付款</span>
                            <span style="color: #4f9dec;" v-if="scope.row.status === 2">待发货 </span>
                            <span style="color: #999999;" v-if="scope.row.status === 3">已发货 </span>
                            <span style="color: #999999;" v-if="scope.row.status === 4">已收货</span>
                            <span style="color: #999999;" v-if="scope.row.status === 5">已取消</span>
                            <span style="color: #4f9dec;" v-if="scope.row.status === 6">退款中</span>
                            <span style="color: #999999;" v-if="scope.row.status === 7">已退款</span>
                            <span style="color: #999999;" v-if="scope.row.status === 8">拒绝退款</span>
                            <span style="color: #f56c6c;" v-if="scope.row.status === 9">拼团中</span>
                            <span style="color: #999999;" v-if="scope.row.status === 10">已评价</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createAt" label="创建时间" width="160">
                    </el-table-column>
                    <el-table-column prop="payTime" label="付款时间" width="160">
                        <template #default="scope">
                            <span>{{ scope.row.payTime ? scope.row.payTime : '未付款' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="finishTime" label="收货时间" width="160">
                        <template #default="scope">
                            <span>{{ scope.row.finishTime ? scope.row.finishTime : '未收货' }}</span>
                        </template>
                    </el-table-column>

                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)"
                                style="margin: 5px;">退款</el-button>
                            <el-button size="small" type="danger" plain @click="handleDeleteJj(scope.row)"
                                style="margin: 5px;">拒绝</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableData.totalElements">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" title="发货" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">快递名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.name" type="text"
                        placeholder="请输入快递名称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">快递单号：</span>
                    <el-input style="width:50%;" v-model="dataContainer.url" type="text"
                        placeholder="请输入快递单号"></el-input>
                </div>

                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
            <!-- 点赞列表 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleDz" title="点赞列表" width="80%" center>
                <el-table :data="dataContainer.tableDataDz" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                    <el-table-column prop="userName" label="点赞用户">
                        <template #default="scope">
                            <span v-if="scope.row.userName" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.userId)">
                                {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="avatar" label="用户图头">
                        <template #default="scope">
                            <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="点赞时间" width="180"></el-table-column>
                </el-table>
            </el-dialog>
            <!-- 评论列表 -->
            <el-dialog v-model="dataContainer.dialogFormVisiblePl" title="评论列表" width="80%" center>
                <el-table :data="dataContainer.tableDataPl" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                    <el-table-column prop="userName" label="评论用户" width="160">
                        <template #default="scope">
                            <span v-if="scope.row.userName" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.userId)">
                                {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="avatar" label="用户图头" width="100">
                        <template #default="scope">
                            <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="content" label="评论内容"></el-table-column>
                    <el-table-column prop="createTime" label="评论时间" width="180"></el-table-column>
                </el-table>
            </el-dialog>
            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleJj" title="拒绝退款" width="80%" center>

                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">拒绝原因：</span>
                    <el-input style="width:50%;" v-model="dataContainer.name" type="textarea" rows="4"
                        placeholder="请输入拒绝原因"></el-input>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleJj = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToJj" style="margin: 10px;">确认</el-button>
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
            dialogFormVisibleDz: false,
            dialogFormVisiblePl: false,
            titles: '添加',
            id: 0,
            name: "",
            imageUrl: "",
            url: "",
            sort: 0,
            description: "",
            state: 0, //订单状态1 待付款 2 已付款 3 已发货 4 已收货 5 已取消 6 退款中 7 已退款 8 拒绝退款 9 拼团中 10 已评价 11 待赠送 12 已赠送
            routeUrl: '',
            active: 1,
            inactive: 2,
            tableDataDz: [],
            tableDataPl: [],
            startTime: '',
            endTime: '',
            userNameT: '',
            locationT: '',
            mobileT: '',
            privacyT: '',
            statusT: 2,
            statusData: [
                {
                    value: 1,
                    label: '按天查询'
                }, {
                    value: 2,
                    label: '按月查询'
                }, {
                    value: 3,
                    label: '按年查询'
                }
            ],
            flag: 1,
            statusList: [ //1 待付款 2 已付款 3 已发货 4 已收货 5 已取消 6 退款中 7 已退款 8 拒绝退款 9 拼团中 10 已评价 11 待赠送 12 已赠送
                {
                    value: 0,
                    label: '全部'
                },
                {
                    value: 1,
                    label: '待付款'
                },
                {
                    value: 2,
                    label: '待发货'
                },
                {
                    value: 3,
                    label: '已发货'
                },
                {
                    value: 4,
                    label: '已收货'
                },
                {
                    value: 5,
                    label: '已取消'
                },
                {
                    value: 6,
                    label: '退款中'
                },
                {
                    value: 7,
                    label: '已退款'
                },
                {
                    value: 8,
                    label: '拒绝退款'
                },
                {
                    value: 9,
                    label: '拼团中'
                },
                {
                    value: 10,
                    label: '已评价'
                }
            ],
            tableData1: {},
            tableData2: {},
            info: getNowTime(),
            dialogFormVisibleJj: false,


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)
            dataContainer.startTime = ''
            if (event.srcElement.innerText == '待发货订单') {
                dataContainer.statusT = 2
                dataSelect();
            }
            if (event.srcElement.innerText == '待退款订单') {
                dataContainer.statusT = 6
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
            dataContainer.locationT = ''
            dataContainer.privacyT = ''
            dataContainer.mobileT = ''
            dataContainer.startTime = ''
            dataContainer.endTime = ''
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.get('selfOrders/list', {
                params: {
                    page: dataContainer.page - 1,
                    size: dataContainer.limit,
                    // userName: dataContainer.userNameT,
                    orderNum: dataContainer.locationT,
                    // orderType: dataContainer.privacyT,
                    status: dataContainer.statusT,
                    title: dataContainer.userNameT,
                    mobile: dataContainer.mobileT,
                    startTime: dataContainer.startTime,
                    endTime: dataContainer.endTime,

                }

                // classify: dataContainer.classify,
                // state: '',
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
         * 发货弹框
         */
        function handleDeleteFh(row) {
            dataContainer.id = row.id
            dataContainer.name = ''
            dataContainer.url = ''

            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data.path
        }
        function StairNoticeToU() {
            if (dataContainer.name == '') {
                ElNotification({
                    title: '提示',
                    message: '快递名称不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.url == '') {
                ElNotification({
                    title: '提示',
                    message: '快递单号不能为空',
                    type: 'warning',
                })
                return
            }

            http.get('selfOrders/express', {
                params: {
                    id: dataContainer.id,
                    expressName: dataContainer.name,
                    expressNumber: dataContainer.url,
                }
            }, {}).then((res) => {
                console.log(res)
                if (res.status == 0) {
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
            http.get('selfOrders/refundMoney', {
                params: {
                    ordersId: data.id,
                    // userId: data.userId,
                }

            }, {}).then((res) => {
                console.log(res)
                if (res.status == 0) {
                    messageSuccess('退款成功');
                    dataSelect();
                } else {
                    messageError(res.msg);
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
        /** 点赞用户 弹框 */
        function dianzanChange(row) {

            dataContainer.tableDataDz = row.imPostsLikeDataList
            dataContainer.dialogFormVisibleDz = true

        }
        /** 评论用户 弹框 */
        function pinglunChange(row) {

            dataContainer.tableDataPl = row.imPostsCommentDataList
            dataContainer.dialogFormVisiblePl = true
        }
        // 订单数据
        function rechSelect() {
            http.get('selfOrders/income', {
                params: {
                    data: dataContainer.info,
                    way: dataContainer.flag,

                }

            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.tableData1 = {}
                let returnData = res.data
                dataContainer.tableData1 = returnData
            })
            http.get('selfOrders/statistical', {
                params: {
                    data: dataContainer.info,
                }

            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.tableData2 = {}
                let returnData = res.data
                dataContainer.tableData2 = returnData
            })

        }
        function timeDate() {
            rechSelect()
        }
        // 获取时间
        function getNowTime() {
            const now = new Date();
            const year = now.getFullYear(); //得到年份
            const month = now.getMonth(); //得到月份
            const date = now.getDate(); //得到日期
            const hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
            const mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
            const ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
            console.log(month)
            const month1 = month + 1;
            const month2 = month1.toString().padStart(2, "0");
            const date1 = date.toString().padStart(2, "0");
            var defaultDate = `${year}-${month2}-${date1}`;
            // var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;

            return defaultDate;
        }
        // 拒绝退款 弹框
        function handleDeleteJj(row) {
            dataContainer.id = row.id
            dataContainer.name = ''

            dataContainer.dialogFormVisibleJj = true
        }
        function StairNoticeToJj() {
            if (dataContainer.name == '') {
                ElNotification({
                    title: '提示',
                    message: '拒绝原因不能为空',
                    type: 'warning',
                })
                return
            }

            http.get('selfOrders/refusedRefund', {
                params: {
                    ordersId: dataContainer.id,
                    refusedRefund: dataContainer.name,
                }
            }, {}).then((res) => {
                console.log(res)
                if (res.status == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleJj = false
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
        getNowTime();
        return {
            dataContainer,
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
            updates,
            dianzanChange,
            pinglunChange,
            rechSelect,
            timeDate,
            getNowTime,
            handleDeleteFh,
            handleDeleteJj,
            StairNoticeToJj,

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

.box {
    color: rgb(232, 232, 232);
    height: 110px;
    padding: 24px;
    border: 1px solid #eee;
    margin: 15px 10px;
}

.box_num {
    font-size: 14px;
    color: #66b1ff;
}

.box_num .box_color {
    color: #fff;
    font-size: 14px;
    margin-bottom: 15px;
}

.box_num div span {
    font-size: 20px;
    margin-left: 5px;
}

.text_color {
    color: #4f9dec;
}

.text_color span {
    margin-right: 5px;
}
</style>
