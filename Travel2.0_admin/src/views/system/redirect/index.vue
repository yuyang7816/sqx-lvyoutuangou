<template>

    <DefinScrollbar height="100%" :showUpBt="true">
        <div class="page-container main-view">
            <div class="container">
                <div class="record_date">
                    <el-row>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">总用户数</div>
                                    <div class="text_color">
                                        <span>{{ dataContainer.tableData.totalUserCount ?
                                            dataContainer.tableData.totalUserCount : 0
                                            }}</span>人
                                    </div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">今日新增</div>
                                    <div class="text_color"><span>{{ dataContainer.tableData.todayUserCount ?
                                        dataContainer.tableData.todayUserCount : 0 }}</span>人</div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">本月新增</div>
                                    <div class="text_color"><span>{{ dataContainer.tableData.monthUserCount ?
                                        dataContainer.tableData.monthUserCount : 0 }}</span>人</div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">本年新增</div>
                                    <div class="text_color"><span>{{ dataContainer.tableData.yearUserCount ?
                                        dataContainer.tableData.yearUserCount : 0 }}</span>人
                                    </div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">今日订单 </div>
                                    <div class="text_color">
                                        <span>{{ dataContainer.tableData.dayOrderCount ?
                                            dataContainer.tableData.dayOrderCount : 0 }}</span>单
                                    </div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">今日收入</div>
                                    <div class="text_color">
                                        <span>{{ dataContainer.tableData.dayAmount ? dataContainer.tableData.dayAmount :
                                            0 }}</span>元
                                    </div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">本月收入 </div>
                                    <div class="text_color">
                                        <span>{{ dataContainer.tableData.monthAmount ?
                                            dataContainer.tableData.monthAmount : 0 }}</span>元
                                    </div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">本年收入</div>
                                    <div class="text_color">
                                        <span>{{ dataContainer.tableData.yearAmount ? dataContainer.tableData.yearAmount
                                            : 0 }}</span>元
                                    </div>
                                </div>
                            </div>
                        </el-col>
                    </el-row>
                    <div>
                        <el-select v-model="dataContainer.flag" style="width:150px;margin-left: 10px;"
                            @change="orderfenxi()">
                            <el-option v-for="(item, index) in dataContainer.flags" :key="index" :label="item.label"
                                :value="item.value">
                            </el-option>
                        </el-select>&nbsp;&nbsp;&nbsp;
                        <el-date-picker v-model="dataContainer.info" type="date" placeholder="选择一个日期"
                            :disabled-date="disabledDate" @change="animeOrder()" format="YYYY-MM-DD"
                            value-format="YYYY-MM-DD" />
                    </div>
                    <el-tabs v-model="dataContainer.activeName" @tab-click="handleClick" style="margin-left: 10px;">
                        <el-tab-pane label="用户分析" name="first">
                            <el-row>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">总用户统计</div>
                                            <div class="text_color"><span>{{ dataContainer.userStat.totalCount ?
                                                dataContainer.userStat.totalCount : 0 }}</span>人</div>
                                        </div>
                                    </div>
                                </el-col>
                            </el-row>
                        </el-tab-pane>
                        <el-tab-pane label="订单统计" name="second">
                            <el-row>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">累计订单</div>
                                            <div class="text_color"><span>{{ dataContainer.withdrawDataZf.totalCount ?
                                                dataContainer.withdrawDataZf.totalCount : 0 }}</span>笔
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                                <el-col :span="6" class="cards"
                                    v-for="(item, index) in dataContainer.withdrawDataZf.orderStatisticsList"
                                    :key="index">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">{{ item.desc }}</div>
                                            <div class="text_color"><span>{{ item.count ?
                                                item.count : 0 }}</span>笔
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                            </el-row>
                        </el-tab-pane>
                        <el-tab-pane label="旅游商品统计" name="three">

                            <el-row>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">商品总数量</div>
                                            <div class="text_color"><span>{{
                                                dataContainer.withdrawDataLvshop.baseInfoCount ?
                                                    dataContainer.withdrawDataLvshop.baseInfoCount : 0 }}</span>
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">境外数量商品</div>
                                            <div class="text_color"><span>{{
                                                dataContainer.withdrawDataLvshop.overseasCount ?
                                                    dataContainer.withdrawDataLvshop.overseasCount : 0 }}</span>
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">境内数量商品</div>
                                            <div class="text_color"><span>{{
                                                dataContainer.withdrawDataLvshop.domesticCount ?
                                                    dataContainer.withdrawDataLvshop.domesticCount : 0 }}</span>
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                            </el-row>
                        </el-tab-pane>
                        <el-tab-pane label="动态统计" name="four">
                            <el-row>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">动态总数</div>
                                            <div class="text_color"><span>{{
                                                dataContainer.withdrawDataDt.totalCount ?
                                                    dataContainer.withdrawDataDt.totalCount : 0 }}</span>
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">待审核动态数</div>
                                            <div class="text_color"><span>{{
                                                dataContainer.withdrawDataDt.waitExamineCount ?
                                                    dataContainer.withdrawDataDt.waitExamineCount : 0 }}</span>
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">已发布动态数</div>
                                            <div class="text_color"><span>{{
                                                dataContainer.withdrawDataDt.examinePassCount ?
                                                    dataContainer.withdrawDataDt.examinePassCount : 0 }}</span>
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">已下架动态数</div>
                                            <div class="text_color"><span>{{
                                                dataContainer.withdrawDataDt.examineFailCount ?
                                                    dataContainer.withdrawDataDt.examineFailCount : 0 }}</span>
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                            </el-row>
                        </el-tab-pane>
                        <el-tab-pane label="待审核统计" name="five">
                            <el-row>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">提现待审核</div>
                                            <div class="text_color"><span>{{
                                                dataContainer.numberDt ?
                                                    dataContainer.numberDt : 0 }}</span>
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">注销待审核</div>
                                            <div class="text_color"><span>{{
                                                dataContainer.numberZx ?
                                                    dataContainer.numberZx : 0 }}</span>
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                            </el-row>
                        </el-tab-pane>

                    </el-tabs>
                </div>
            </div>
        </div>
    </DefinScrollbar>
</template>
<script>
/**
 * 首页
 */
import { defineComponent, reactive, ref } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import SvgIcon from '@/components/svgIcon/index.vue';
import DefinScrollbar from '@/components/definScrollbar.vue';
import http from '@/http/request.js';
import userApi from '@/http/user.js';

// import EchartContainer from '@/components/echartContainer.vue';
// import * as echarts from 'echarts';

export default defineComponent({
    components: {
        SvgIcon,
        DefinScrollbar,
        // EchartContainer,
    },
    setup() {
        const dataContainer = reactive({
            name: import.meta.env.VITE_APP_name,
            loading: false,
            activeName: 'first',
            totalUsers: '',
            tableData: {},
            userStat: {},
            chongzhiData: {},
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
            withdrawDataZf: {},
            withdrawDataLvshop: {},
            zongMoney: 0,
            withdrawDataDt: {},
            numberDt: 0,
            numberZx: 0,


        });
        function getListNum() {
            // 定时获取待审核数据

        }
        function isAuth(res) {
            return userApi.isAuth(res)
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

        // 选择日期类型
        function orderfenxi() {
            userData()
            rechSelect()
            rechLvSelect()
            dongtaiSelect()
        }
        // 选择日期
        function animeOrder() {
            console.log('dataContainer.info', dataContainer.info)
            userData()
            rechSelect()
            rechLvSelect()
        }
        // 用户统计
        function _getData() {
            http.get('admin/index/indexStatistics', {}).then((res) => {
                console.log(res.data)
                if (res.code == 0) {
                    dataContainer.tableData = res.data;

                }
            })
        };
        // 用户分析
        function userData() {
            const datas = {
                findDate: dataContainer.info,
                findType: dataContainer.flag
            }
            http.post('admin/index/userStatistics', datas, {
                // headers: {
                //     'Content-Type': 'application/json'
                // }
            }).then((res) => {
                console.log(res.data)
                if (res.code == 0) {
                    dataContainer.userStat = res.data;
                }
            })
        };
        //订单分析
        function rechSelect() {

            http.post('admin/index/orderStatistics', {
                findDate: dataContainer.info,
                findType: dataContainer.flag,
            }, {
                // headers: {
                //     'Content-Type': 'application/x-www-form-urlencoded'
                // }
            }).then((res) => {
                console.log(res.data)
                dataContainer.withdrawDataZf = {}
                let returnData = res.data
                dataContainer.withdrawDataZf = returnData
            })
        };
        //旅游商品统计
        function rechLvSelect() {

            http.post('admin/index/productStatistics', {
                findDate: dataContainer.info,
                findType: dataContainer.flag,
            }, {
                // headers: {
                //     'Content-Type': 'application/x-www-form-urlencoded'
                // }
            }).then((res) => {
                console.log(res.data)
                dataContainer.withdrawDataLvshop = {}
                let returnData = res.data
                dataContainer.withdrawDataLvshop = returnData
            })
        };
        //动态统计
        function dongtaiSelect() {

            http.post('admin/index/talkStatistics', {
                findDate: dataContainer.info,
                findType: dataContainer.flag,
                startTime: '',
                endTime: '',
            }, {
                // headers: {
                //     'Content-Type': 'application/x-www-form-urlencoded'
                // }
            }).then((res) => {
                console.log(res.data)
                dataContainer.withdrawDataDt = {}
                let returnData = res.data
                dataContainer.withdrawDataDt = returnData
            })
        };
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)
            if (event.srcElement.innerText == '用户分析') {
                dataContainer.info = getNowTime()
                userData()
            }
            if (event.srcElement.innerText == '订单统计') {
                dataContainer.info = getNowTime()
                rechSelect()
            }
            if (event.srcElement.innerText == '旅游商品统计') {
                dataContainer.info = getNowTime()
                rechLvSelect()
            }
            if (event.srcElement.innerText == '动态统计') {
                dataContainer.info = getNowTime()
                dongtaiSelect()
            }
            if (event.srcElement.innerText == '待审核统计') {
                dataContainer.numberDt = sessionStorage.getItem('numberDt')
                dataContainer.numberZx = sessionStorage.getItem('numberZx')
                // rechLvSelect()
            }

        };
        function Btns(index) {
            if (index == 1) {
                router.push({
                    name: 'financeList',
                    query: {
                        state: 0,
                    },

                });

            }
            if (index == 2) {
                router.push({
                    name: 'messageZx',
                    query: {
                        status: 1,
                    },

                });
            }
        }
        // 定时获取待审核数据
        function getListNum() {

        }

        _getData();
        userData();
        return {
            dataContainer,
            _getData,
            userData,
            handleClick,
            getNowTime,
            orderfenxi,
            animeOrder,
            isAuth,
            rechLvSelect,
            dongtaiSelect,
            Btns,
            getListNum,
        };
    },
});


</script>



<style lang="scss" scoped>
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

.el-tabs__item {
    color: #242425 !important;
}
</style>
