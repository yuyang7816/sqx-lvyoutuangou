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
                                        <span>{{ dataContainer.tableData.userCount ? dataContainer.tableData.userCount :0 }}</span>人
                                    </div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">今日新增</div>
                                    <div class="text_color"><span>{{ dataContainer.tableData.dayUserCount ? dataContainer.tableData.dayUserCount : 0 }}</span>人</div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">本月新增</div>
                                    <div class="text_color"><span>{{ dataContainer.tableData.monthUserCount ? dataContainer.tableData.monthUserCount : 0 }}</span>人</div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">本年新增</div>
                                    <div class="text_color"><span>{{ dataContainer.tableData.yearUserCount ? dataContainer.tableData.yearUserCount : 0 }}</span>人
                                    </div>
                                </div>
                            </div>
                        </el-col>
                        <!-- <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">今日交易订单 </div>
                                    <div class="text_color">
                                        <span>{{ dataContainer.tableData.totalRevenue ? dataContainer.tableData.totalRevenue : 0 }}</span>元
                                    </div>
                                </div>
                            </div>
                        </el-col> -->
                        <!-- <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">本月交易订单</div>
                                    <div class="text_color">
                                        <span>{{ dataContainer.tableData.todayRevenue ? dataContainer.tableData.todayRevenue : 0 }}</span>元
                                    </div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">今日收入 </div>
                                    <div class="text_color">
                                        <span>{{ dataContainer.tableData.monthRevenue ? dataContainer.tableData.monthRevenue : 0 }}</span>元
                                    </div>
                                </div>
                            </div>
                        </el-col>
                        <el-col :span="6" class="cards">
                            <div class="box">
                                <div class="box_num">
                                    <div class="box_color">本月收入</div> 
                                    <div class="text_color">
                                        <span>{{ dataContainer.tableData.yearRevenue ? dataContainer.tableData.yearRevenue : 0 }}</span>元
                                    </div>
                                </div>
                            </div>
                        </el-col> -->
                    </el-row>
                    <div>
                        <el-select v-model="dataContainer.flag" style="width:150px;margin-left: 10px;" @change="orderfenxi()">
                            <el-option v-for="(item,index) in dataContainer.flags" :key="index" :label="item.label" :value="item.value">
                            </el-option>
                        </el-select>&nbsp;&nbsp;&nbsp;
                        <el-date-picker v-model="dataContainer.info" type="date" placeholder="选择时间" format="YYYY-MM-DD"
                            date-format="MMM DD, YYYY" time-format="HH:mm" @change="animeOrder()" />
                    </div>
                    <el-tabs v-model="dataContainer.activeName" @tab-click="handleClick" style="margin-left: 10px;">
                    
                        <el-tab-pane label="用户分析" name="first">
                            <el-row>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">总用户统计</div>
                                            <div class="text_color"><span>{{ dataContainer.userStat.totalNumber ? dataContainer.userStat.totalNumber : 0 }}</span>人</div>
                                        </div>
                                    </div>
                                </el-col>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">普通用户</div>
                                            <div class="text_color">
                                                <span>{{ dataContainer.userStat.userNumber ? dataContainer.userStat.userNumber : 0 }}</span>人
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                                <el-col :span="6" class="cards">
                                    <div class="box">
                                        <div class="box_num">
                                            <div class="box_color">vip用户</div>
                                            <div class="text_color">
                                                <span>{{ dataContainer.userStat.vipUserNumber ? dataContainer.userStat.vipUserNumber : 0 }}</span>人
                                            </div>
                                        </div>
                                    </div>
                                </el-col>
                            </el-row>
                        </el-tab-pane>
                        <el-tab-pane  label="支付统计" name="sixth"> 
                            <el-row>
                                <el-col :span="6" class="cards">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">支付总金额</div>
                                <div class="text_color"><span>{{ dataContainer.zongMoney ? dataContainer.zongMoney : 0}}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col>
                     <el-col :span="6" class="cards" v-for="(item,index) in dataContainer.withdrawDataZf" :key="index">
                        <div class="box">
                            <div class="box_num">
                                <div class="box_color">{{item.name}}</div>
                                <div class="text_color">
                                    <span>{{ item.amount ? item.amount : '0' }}</span>元
                                </div>
                            </div>
                        </div>
                    </el-col>

                            </el-row>
                        </el-tab-pane>
                        
                    </el-tabs>
                </div>



                <!-- <div class="echart-container">
                    <div class="top-container">
                        <div class="left">
                            <EchartContainer ref="EchartContainerRef"></EchartContainer>
                        </div>
                        <div class="right">
                            <EchartContainer ref="EchartContainerRef_1"></EchartContainer>
                        </div>
                    </div>
                    <div class="bottom-container">
                        <EchartContainer ref="EchartContainerRef_2"></EchartContainer>
                    </div>
                </div> -->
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
            activeName:'first',
            totalUsers:'',
            tableData:{},
            userStat:{},
            chongzhiData:{},
            flag:'day',
            flags:[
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
        info:getNowTime(),
        withdrawDataZf:[],
        zongMoney:0,


        });
        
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
        }
        // 选择日期
        function animeOrder() {
            userData()
            rechSelect()
        }
        // 用户统计
        function _getData() {
            http.get('admin/index/homeStatistics', {}).then((res) => {
                console.log(res.data)
                if (res.code == 0) {
                    dataContainer.tableData = res.data;
                    
                }
            })
        };
        // 用户分析
        function userData() {
            const datas = {
                findDate:dataContainer.info,
                findType:dataContainer.flag
            }
            http.get('admin/index/userAnalysis', {
                params: datas
            },{
                headers: {
                    'Content-Type': 'application/json'
                }
            }).then((res) => {
                console.log(res.data)
                if (res.code == 0) {
                    dataContainer.userStat = res.data;
                    console.log(userStat)
                }
            })
        };
        //支付统计
        function rechSelect() {
             const datas = {
                data:dataContainer.info,
                type:dataContainer.flag
            }
               http.post('admin/payDetails/payStatistics', {

                findDate: dataContainer.info,
                findType: dataContainer.flag,
            },{
                headers: {
                    'Content-Type': 'application/json'
                }
            }).then((res) => {
                console.log(res.data)
                dataContainer.withdrawDataZf = []
                dataContainer.zongMoney = 0
                for(const i in dataContainer.withdrawDataZf){
                    if(Number(dataContainer.withdrawDataZf[i].amount)>0){
                        dataContainer.zongMoney = dataContainer.zongMoney+Number(dataContainer.withdrawDataZf[i].amount)
                    }
                }
                let returnData = res.data
                dataContainer.withdrawDataZf = returnData
            })
			};

        function handleClick(tab, event){
            console.log(event.srcElement.innerText)
				if (event.srcElement.innerText == '用户分析') {
					dataContainer.info = getNowTime()
					userData()
				}
				if (event.srcElement.innerText == '支付统计') {
					dataContainer.info = getNowTime()
					rechSelect()
				}
        };
        console.log('测试权限',userApi.isAuth('userList:delete'))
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
</style>
