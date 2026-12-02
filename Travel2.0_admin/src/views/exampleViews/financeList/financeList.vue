<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="普通用户提现" name="first">
                <div style="margin: 20px;">
                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>用户类型：</span>
                        <el-select v-model="dataContainer.userType" class="m-2" placeholder="请选择状态"
                            style="width: 150px;" @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.userTypeData" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div> -->
                    <div style="display: inline-block;margin: 5px;">
                        <span>用户昵称：</span>
                        <el-input v-model="dataContainer.userNameT" placeholder="请输入用户昵称"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>手机号：</span>
                        <el-input v-model="dataContainer.zhifubaoT" placeholder="请输入手机号"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>订单编号：</span>
                        <el-input v-model="dataContainer.nameT" placeholder="请输入订单编号"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div> -->
                    <div style="display: inline-block;margin: 5px;">
                        <span>状态：</span>
                        <el-select v-model="dataContainer.statusT" class="m-2" placeholder="请选择状态" style="width: 150px;"
                            @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.statusData" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>提现方式：</span>
                        <el-select v-model="dataContainer.inviteVerifyT" class="m-2" placeholder="请选择提现方式"
                            style="width: 150px;" @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.inviteVerifyData" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>开始时间：</span>
                        <el-date-picker v-model="dataContainer.startTime" type="datetime" placeholder="选择时间"
                            format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>结束时间：</span>
                        <el-date-picker v-model="dataContainer.endTime" type="datetime" placeholder="选择时间"
                            format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />
                    </div>

                    <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                    <!-- <el-button size="small" type="primary" @click="addChangeU()">添加</el-button> -->
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column fixed prop="id" label="编号" width="80">
                    </el-table-column>
                    <el-table-column prop="userEntity.userName" label="提现用户" width="150">
                    </el-table-column>
                    <el-table-column prop="userEntity.phone" label="手机号" width="150">
                    </el-table-column>
                    <el-table-column prop="zhifubao" label="支付宝账号" width="150">
                        <template #default="scope">
                            <span v-if="scope.row.accountType == 1">{{ scope.row.withdrawalAccount ? scope.row.withdrawalAccount : '未绑定' }}</span>
                            <span v-else>-</span>
                        </template>
                    </el-table-column>

                    <!-- <el-table-column prop="orderNumber" label="转账订单号" width="150">
                    </el-table-column> -->
                    <el-table-column prop="zhifubaoName" label="支付宝名称" width="100">
                        <template #default="scope">
                            <span v-if="scope.row.accountType == 1">{{ scope.row.withdrawalAccount ? scope.row.withdrawalAccount : '未绑定' }}</span>
                            <span v-else>-</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="cashQrCode" label="微信二维码" width="150">
                        <template #default="scope">
                            <div v-if="scope.row.accountType == 2">
                                <div style="display:flex;flex-wrap: wrap;">
                                    <div style="margin: 2px;">
                                        <el-popover placement="top-start" title="" trigger="hover">
                                            <img style="width: 50px; height: 50px" :src="scope.row.cashQrCode" alt=""
                                                slot="reference">
                                            <img style="width: 300px; height: 300px" :src="scope.row.cashQrCode" alt="">
                                        </el-popover>
                                    </div>
                                </div>
                            </div>
                            <div v-else>-</div>

                        </template>
                    </el-table-column>
                    <el-table-column prop="accountType" label="提现方式" width="100">
                        <template #default="scope">
                            <span v-if="scope.row.accountType == 1">支付宝</span>
                            <span v-else-if="scope.row.accountType == 2">微信</span>
                            <span v-else>暂无数据</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="amount" label="提现金额" width="100">
                    </el-table-column>
                    <el-table-column prop="serviceFee" label="手续费" width="100">
                    </el-table-column>
                    <el-table-column prop="actualAmount" label="实际到账金额" width="100">
                    </el-table-column>
                    <el-table-column prop="status" label="状态" width="100" fixed="right">
                        <template #default="scope">
                            <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status == 1">待转账</span>
                            <span v-if="scope.row.status == 2">已转账</span>
                            <span v-if="scope.row.status == 3">已拒绝</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="reason" label="拒绝原因" width="220">
                    </el-table-column>
                    <el-table-column prop="createTime" label="申请时间" width="170">
                    </el-table-column>
                    <el-table-column prop="withdrawTime" label="转账/拒绝时间" width="180">
                    </el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)"
                                v-if="scope.row.status == 1" :disabled="!isAuth('financeList:transfer')"
                                style="margin: 5px;">审核</el-button>
                            <!-- <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;">删除</el-button> -->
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
            <el-tab-pane label="企业用户提现" name="firstQy">
                <div style="margin: 20px;">
                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>用户类型：</span>
                        <el-select v-model="dataContainer.userType" class="m-2" placeholder="请选择状态"
                            style="width: 150px;" @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.userTypeData" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div> -->
                    <div style="display: inline-block;margin: 5px;">
                        <span>用户昵称：</span>
                        <el-input v-model="dataContainer.userNameT" placeholder="请输入用户昵称"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>手机号：</span>
                        <el-input v-model="dataContainer.zhifubaoT" placeholder="请输入手机号"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>订单编号：</span>
                        <el-input v-model="dataContainer.nameT" placeholder="请输入订单编号"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div> -->
                    <div style="display: inline-block;margin: 5px;">
                        <span>状态：</span>
                        <el-select v-model="dataContainer.statusT" class="m-2" placeholder="请选择状态" style="width: 150px;"
                            @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.statusData" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>提现方式：</span>
                        <el-select v-model="dataContainer.inviteVerifyT" class="m-2" placeholder="请选择提现方式"
                            style="width: 150px;" @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.inviteVerifyData" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>开始时间：</span>
                        <el-date-picker v-model="dataContainer.startTime" type="datetime" placeholder="选择时间"
                            format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>结束时间：</span>
                        <el-date-picker v-model="dataContainer.endTime" type="datetime" placeholder="选择时间"
                            format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />
                    </div>

                    <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                    <!-- <el-button size="small" type="primary" @click="addChangeU()">添加</el-button> -->
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column fixed prop="id" label="编号" width="80">
                    </el-table-column>
                    <el-table-column prop="userName" label="提现用户" width="150">
                    </el-table-column>
                    <el-table-column prop="phone" label="手机号" width="150">
                    </el-table-column>
                    <el-table-column prop="zhifubao" label="支付宝账号" width="150">
                        <template #default="scope">
                            <span v-if="scope.row.classify == 1">{{ scope.row.accountNumber ?
                                scope.row.accountNumber : '未绑定' }}</span>
                            <span v-else>-</span>
                        </template>
                    </el-table-column>


                    <el-table-column prop="accountName" label="支付宝名称" width="100">
                        <template #default="scope">
                            <span v-if="scope.row.classify == 1">{{ scope.row.accountName ?
                                scope.row.accountName : '未绑定' }}</span>
                            <span v-else>-</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="accountNumber" label="微信二维码" width="150">
                        <template #default="scope">
                            <div v-if="scope.row.classify == 2">
                                <div style="margin: 2px;">
                                    <el-popover placement="top-start" title="" trigger="hover"
                                        popper-style="width:420px;">
                                        <template #reference>
                                            <img style="width: 50px; height: 50px;margin: 3px;"
                                                :src="scope.row.accountNumber" alt="">
                                        </template>
                                        <template #default>
                                            <img style="width: 400px; height: auto;" :src="scope.row.accountNumber"
                                                alt="">
                                        </template>
                                    </el-popover>
                                </div>
                            </div>
                            <div v-else>-</div>

                        </template>
                    </el-table-column>
                    <el-table-column prop="classify" label="提现方式" width="100">
                        <template #default="scope">
                            <span v-if="scope.row.classify == 1">支付宝</span>
                            <span v-else-if="scope.row.classify == 2">微信</span>
                            <span v-else>暂无数据</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="amount" label="提现金额" width="100">
                    </el-table-column>
                    <el-table-column prop="state" label="状态" width="100" fixed="right">
                        <template #default="scope">
                            <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 0">待转账</span>
                            <span v-if="scope.row.state == 1">已转账</span>
                            <span v-if="scope.row.state == -1">已拒绝</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="refund" label="拒绝原因" width="220">
                    </el-table-column>
                    <el-table-column prop="createTime" label="申请时间" width="170">
                    </el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)"
                                v-if="scope.row.state == 0" :disabled="!isAuth('financeList:transfer')"
                                style="margin: 5px;">审核</el-button>
                            <!-- <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;">删除</el-button> -->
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
            <el-tab-pane label="提现统计" name="second">
                <div>
                    <el-select v-model="dataContainer.flag" style="width:150px;margin-left: 10px;"
                        @change="orderfenxi()">
                        <el-option v-for="(item, index) in dataContainer.flags" :key="index" :label="item.label"
                            :value="item.value">
                        </el-option>
                    </el-select>&nbsp;&nbsp;&nbsp;
                    <el-date-picker v-model="dataContainer.info" type="date" placeholder="选择时间" format="YYYY-MM-DD"
                        value-format="YYYY-MM-DD" @change="animeOrder()" />
                </div>
                <el-row>
                    <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">累计提现金额</div>
                                <div class="text_color">
                                    <span>{{ dataContainer.withdrawData.totalAmount ?
                                        dataContainer.withdrawData.totalAmount : '0'
                                        }}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col>
                    <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">提现次数</div>
                                <div class="text_color">
                                    <span>{{ dataContainer.withdrawData.totalCount ?
                                        dataContainer.withdrawData.totalCount : '0'
                                        }}</span>笔
                                </div>
                            </div>
                        </div>
                    </el-col>
                    <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">待转账次数</div>
                                <div class="text_color">
                                    <span>{{ dataContainer.withdrawData.waitCount ? dataContainer.withdrawData.waitCount
                                        : '0'
                                        }}</span>笔
                                </div>
                            </div>
                        </div>
                    </el-col>
                </el-row>
            </el-tab-pane>
            <el-tab-pane label="支付统计" name="three">
                <div>
                    <el-select v-model="dataContainer.flag" style="width:150px;margin-left: 10px;"
                        @change="orderfenxi()">
                        <el-option v-for="(item, index) in dataContainer.flags" :key="index" :label="item.label"
                            :value="item.value">
                        </el-option>
                    </el-select>&nbsp;&nbsp;&nbsp;
                    <el-date-picker v-model="dataContainer.info" type="date" placeholder="选择时间" format="YYYY-MM-DD"
                        value-format="YYYY-MM-DD" @change="animeOrder()" />
                </div>
                <el-row>
                    <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">支付总金额</div>
                                <div class="text_color"><span>{{ dataContainer.zongMoney ? dataContainer.zongMoney :
                                    0 }}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col>
                    <el-col :span="6" class="cards" v-for="(item, index) in dataContainer.withdrawDataZf" :key="index">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">{{ item.desc }}</div>
                                <div class="text_color">
                                    <span>{{ item.amount ? item.amount : '0' }}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col>

                    <!--  <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">小程序支付金额</div>
                                <div class="text_color">
                                    <span>{{ dataContainer.chongzhiData.wxAppMoney ? chongzhiData.wxAppMoney :
                                        0}}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col>
                    <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">APP支付金额</div>
                                <div class="text_color">
                                    <span>{{ dataContainer.chongzhiData.appMoney ? chongzhiData.appMoney : 0 }}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col>
                    <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">微信二维码支付金额</div>
                                <div class="text_color">
                                    <span>{{ dataContainer.chongzhiData.wxRwmMoney ? chongzhiData.wxRwmMoney :
                                        0}}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col>
                    <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">支付宝APP支付金额</div>
                                <div class="text_color">
                                    <span>{{ dataContainer.chongzhiData.zfbMoney ? chongzhiData.zfbMoney : 0 }}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col>
                    <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">支付宝H5支付金额</div>
                                <div class="text_color">
                                    <span>{{ dataContainer.chongzhiData.zfbH5Money ? chongzhiData.zfbH5Money :
                                        0}}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col> -->
                </el-row>
            </el-tab-pane>
            <el-tab-pane label="支付记录" name="four">
                <div style="margin: 20px;">
                    <div style="display: inline-block;margin: 5px;">
                        <span>用户昵称：</span>
                        <el-input v-model="dataContainer.userNameT" placeholder="请输入用户昵称"
                            @keydown.enter.native="handleSearchZf" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>订单编号：</span>
                        <el-input v-model="dataContainer.nameT" placeholder="请输入订单编号"
                            @keydown.enter.native="handleSearchZf" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>状态：</span>
                        <el-select v-model="dataContainer.statusT" class="m-2" placeholder="请选择状态" style="width: 150px;"
                            @change="handleSearchZf">
                            <el-option v-for="(item, index) in dataContainer.statusDataZ" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>支付方式：</span>
                        <el-select v-model="dataContainer.inviteVerifyT" class="m-2" placeholder="请选择支付方式："
                            style="width: 150px;" @change="handleSearchZf">
                            <el-option v-for="(item, index) in dataContainer.inviteVerifyDataZ" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>开始时间：</span>
                        <el-date-picker v-model="dataContainer.startTime" type="date" placeholder="选择时间"
                            format="YYYY-MM-DD" date-format="MMM DD, YYYY" time-format="HH:mm" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>结束时间：</span>
                        <el-date-picker v-model="dataContainer.endTime" type="date" placeholder="选择时间"
                            format="YYYY-MM-DD" date-format="MMM DD, YYYY" time-format="HH:mm" />
                    </div>

                    <el-button size="small" type="primary" plain @click="handleSearchZf()">查询</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearchZf()">重置</el-button>
                </div>
                <el-table :data="dataContainer.tableDataZf.records" v-loading="dataContainer.loading"
                    style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
                    <el-table-column prop="userName" label="用户昵称" fixed="left">
                        <template #default="scope">
                            <span v-if="scope.row.userName" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.userId)">
                                {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
                    <el-table-column prop="orderNo" label="支付订单号" width="200"></el-table-column>
                    <el-table-column prop="amount" label="支付金额"></el-table-column>
                    <el-table-column prop="userId" label="会员编号"></el-table-column>
                    <el-table-column label="支付方式">
                        <template #default="scope">
                            <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.platform == 1">微信 </span>
                            <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.platform == 2">支付宝</span>
                            <!-- <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.platform == 3">微信小程序</span>
                            <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.platform == 4">支付宝H5</span> -->
                            <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.platform == 5">余额</span>
                            <!-- <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.platform == 6">扫码支付</span> -->
                        </template>
                    </el-table-column>
                    <el-table-column label="状态">
                        <template #default="scope">
                            <span style="color: #999;cursor: pointer;" v-if="scope.row.state == 0">待支付</span>
                            <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 1">支付成功</span>
                            <span style="color: red;cursor: pointer;" v-if="scope.row.state == 2">支付失败</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="170">
                    </el-table-column>
                    <el-table-column prop="payTime" label="支付时间" width="170">
                        <template #default="scope">
                            <span v-if='scope.row.payTime == null'>暂未支付</span>
                            <span v-else>{{ scope.row.payTime }}</span>
                        </template>
                    </el-table-column>
                    <!-- <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;">审核</el-button>
                        </template>
                    </el-table-column> -->
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChangeZf" @current-change="handleCurrentChangeZf"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataZf.total">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
                    <el-radio-group v-model="dataContainer.state" class="ml-4">
                        <el-radio :label="2">通过</el-radio>
                        <el-radio :label="3">拒绝</el-radio>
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
                        <el-button type="primary" v-if="dataContainer.userType == 1" @click="StairNoticeToU"
                            style="margin: 10px;">确认</el-button>
                        <el-button type="primary" v-if="dataContainer.userType == 2" @click="StairNoticeToU2"
                            style="margin: 10px;">确认</el-button>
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
            tableDataZf: {},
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
            nameT: '',
            statusT: '',
            inviteVerifyT: '',
            zhifubaoT: '',
            startTime: '',
            endTime: '',
            statusData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '待审核',
                    value: 1
                },
                {
                    label: '转账成功',
                    value: 2
                },
                {
                    label: '拒绝转账',
                    value: 3
                }
            ],
            inviteVerifyData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '支付宝',
                    value: 1
                },
                {
                    label: '微信',
                    value: 2
                }
            ],
            inviteVerifyDataZ: [  //1 微信 2 支付宝 3 paypal 4 stripe 5 余额
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '微信',
                    value: 1
                },
                {
                    label: '支付宝',
                    value: 2
                },
                {
                    label: 'paypal支付',
                    value: 3
                },
                {
                    label: 'stripe支付',
                    value: 4
                },
                {
                    label: '余额',
                    value: 5
                }
            ],
            statusDataZ: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '待支付',
                    value: 0
                },
                {
                    label: '支付成功',
                    value: 1
                },
                {
                    label: '支付失败',
                    value: 2
                }
            ],
            chongzhiData: {},
            withdrawData: {},
            withdrawDataZf: [],
            zongMoney: 0,
            flag: 'day',
            flags: [
                {
                    value: 'day',
                    label: '按天查询'
                }, {
                    value: 'month',
                    label: '按月查询'
                }, {
                    value: 'year',
                    label: '按年查询'
                }
            ],
            info: getNowTime(),
            userType: 1,// 提现用户类型
            userTypeData: [
                {
                    label: '普通用户',
                    value: 1
                },
                {
                    label: '企业用户',
                    value: 2
                }
            ],


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)
            dataContainer.userNameT = ''
            dataContainer.inviteVerifyT = ''
            dataContainer.statusT = ''
            dataContainer.nameT = ''
            dataContainer.zhifubaoT = ''
            dataContainer.startTime = ''
            dataContainer.endTime = ''
            if (event.srcElement.innerText == '普通用户提现') {
                dataContainer.userType = 1
                dataSelect();
            }
            if (event.srcElement.innerText == '企业用户提现') {
                dataContainer.userType = 2
                dataSelect();
            }
            if (event.srcElement.innerText == '提现统计') {
                dataContainer.flag = 'day'
                dataContainer.info = getNowTime()
                dataSelectTj();
            }
            if (event.srcElement.innerText == '支付统计') {
                dataContainer.flag = 'day'
                dataContainer.info = getNowTime()
                dataSelectZftj();
            }
            if (event.srcElement.innerText == '支付记录') {

                dataSelectZf();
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
            dataContainer.inviteVerifyT = ''
            dataContainer.statusT = ''
            dataContainer.nameT = ''
            dataContainer.zhifubaoT = ''
            dataContainer.startTime = ''
            dataContainer.endTime = ''
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {


            if (dataContainer.userType == 1) {
                dataContainer.loading = true
                http.post('admin/withdrawRecord/page', {
                    // params: {
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                    userName: dataContainer.userNameT,
                    accountType: dataContainer.inviteVerifyT,
                    status: dataContainer.statusT,
                    orderNumber: dataContainer.nameT,

                    startTime: dataContainer.startTime,
                    endTime: dataContainer.endTime,
                    // zhifubao: dataContainer.zhifubaoT,
                    // zhifubaoName: '',
                    phone: dataContainer.zhifubaoT,
                    userType: '',


                    // }
                }, {
                }).then((res) => {
                    console.log(res)
                    dataContainer.loading = false;
                    dataContainer.tableData = {}
                    let returnData = res.data
                    dataContainer.tableData = returnData
                })
            } else {
                dataContainer.loading = true
                http.get('admin/wallet/cashOutList', {
                    params: {
                        page: dataContainer.page,
                        limit: dataContainer.limit,
                        userName: dataContainer.userNameT,
                        classify: dataContainer.inviteVerifyT,
                        state: dataContainer.statusT,
                        orderNumber: dataContainer.nameT,

                        startTime: dataContainer.startTime,
                        endTime: dataContainer.endTime,
                        // zhifubao: dataContainer.zhifubaoT,
                        // zhifubaoName: '',
                        phone: dataContainer.zhifubaoT,
                        userType: '',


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

        }
        dataSelect()
        /** 获取 提现统计 数据 */
        function dataSelectTj() {
            dataContainer.loading = true
            http.post('admin/index/cashOutStatistics', {

                findDate: dataContainer.info,
                findType: dataContainer.flag,

            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.withdrawData = {}
                let returnData = res.data
                dataContainer.withdrawData = returnData
            })
        }
        /** 获取 支付统计 数据 */
        function dataSelectZftj() {
            dataContainer.loading = true
            http.post('admin/index/rechargeStatistics', {

                findDate: dataContainer.info,
                findType: dataContainer.flag,

            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.withdrawDataZf = []

                let returnData = res.data
                dataContainer.zongMoney = returnData.totalAmount
                dataContainer.withdrawDataZf = returnData.rechargeRecords

            })
        }
        /** 获取支付列表数据 */
        function dataSelectZf() {
            dataContainer.loading = true
            http.post('admin/index/rechargeRecord', {

                page: dataContainer.page,
                limit: dataContainer.limit,
                userName: dataContainer.userNameT,
                state: dataContainer.statusT,
                platform: '',
                // orderNo: dataContainer.nameT,
                startTime: dataContainer.startTime,
                endTime: dataContainer.endTime,
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableDataZf = {}
                let returnData = res.data
                dataContainer.tableDataZf = returnData
            })
        }
        /**
        * 搜索
        */
        function handleSearchZf() {
            dataContainer.page = 1
            dataSelectZf();
        }
        function clearSearchZf() {
            dataContainer.page = 1
            dataContainer.userNameT = ''
            dataContainer.inviteVerifyT = ''
            dataContainer.statusT = ''
            dataContainer.nameT = ''
            dataContainer.zhifubaoT = ''
            dataContainer.startTime = ''
            dataContainer.endTime = ''
            dataSelectZf();
        }
        /**  分页事件*/
        function handleSizeChange(val) {
            dataContainer.limit = val
            dataSelect()
        }
        function handleCurrentChange(val) {
            dataContainer.page = val
            dataSelect()
        }
        function handleSizeChangeZf(val) {
            dataContainer.limit = val
            dataSelectZf()
        }
        function handleCurrentChangeZf(val) {
            dataContainer.page = val
            dataSelectZf()
        }
        function changeBtn(row) {
            http.post('admin/group/updateStatus', {

                id: row.id,
                status: row.status,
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
            dataContainer.description = ''
            dataContainer.state = ''

            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data.path
        }
        function StairNoticeToU() {

            if (dataContainer.state == '') {
                ElMessage({
                    message: '请选择审核结果',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.state == 3) {
                if (dataContainer.description == '') {
                    ElMessage({
                        message: '拒绝原因不能为空',
                        type: 'warning',
                    })
                    return
                }

            }

            http.post('admin/withdrawRecord/confirm', {
                id: dataContainer.id,
                status: dataContainer.state,
                reason: dataContainer.description,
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
        function StairNoticeToU2() {

            if (dataContainer.state == '') {
                ElMessage({
                    message: '请选择审核结果',
                    type: 'warning',
                })
                return
            }
            let status = 1
            if (dataContainer.state == 3) {
                status = -1
                if (dataContainer.description == '') {
                    ElMessage({
                        message: '拒绝原因不能为空',
                        type: 'warning',
                    })
                    return
                }

            }

            http.get('admin/wallet/confirmCashOut', {
                params: {
                    cashOutId: dataContainer.id,
                    status: status,
                    reason: dataContainer.description,
                }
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
        // 选择日期类型
        function orderfenxi() {
            dataSelectTj()
            dataSelectZftj()
        }
        // 选择日期
        function animeOrder() {
            dataSelectTj()
            dataSelectZftj()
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
        getNowTime();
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
            handleSizeChangeZf,
            handleCurrentChangeZf,
            changeBtn,
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            updates,
            dataSelectZf,
            handleSearchZf,
            clearSearchZf,
            orderfenxi,
            animeOrder,
            getNowTime,
            dataSelectTj,
            dataSelectZftj,
            StairNoticeToU2,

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

.main-view {
    display: flex;
    flex-direction: column;
    width: 100%;
    color: rgb(232, 232, 232);

    .container {
        width: 100%;
        min-height: 800px;
        border-radius: 5px;
        padding: 15px;
        box-sizing: border-box;

        >* {
            margin: 0 0 30px 0;

            &:last-child {
                margin: 0;
            }
        }

        >.echart-container {
            width: 100%;

            >.top-container {
                display: flex;
                flex-direction: row;
                height: 300px;

                >.left,
                >.right {
                    width: 0;
                    flex: 1 1 0;
                }

                >.left {
                    flex: 2 1 0;
                    margin-right: 60px;
                }
            }

            >.bottom-container {
                width: 100%;
                height: 400px;
                margin-top: 30px;
            }
        }
    }
}

.box {
    padding: 44px;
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
