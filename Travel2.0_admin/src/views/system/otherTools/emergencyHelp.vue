<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="求助列表" name="first">
                <div style="margin: 5px 20px;text-align: right;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                </div>
                
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column fixed prop="id" label="编号" width="80">
                    </el-table-column>
                    <el-table-column prop="userName" label="求助人昵称" width="100">
                        <template #default="scope">
                            <span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">
                                {{ scope.row.userName?scope.row.userName:'未绑定'}}
                            </span>
                        </template>
                    </el-table-column>
                    
                    <el-table-column prop="image" label="求助语音" width="400">
                        <template #default="scope">
                            <audio v-if="scope.row.image!=''&&scope.row.image!=null"
                                :src="scope.row.image" type="audio/wav" controls="controls"></audio>
                            <span v-else>暂无语音</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="content" label="地址" width="150">
                        <template #default="scope">
                            <span>{{scope.row.content?scope.row.content:'-'}}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="type" label="经度">
                    </el-table-column>
                    <el-table-column prop="platform" label="纬度">
                    </el-table-column>
                    <el-table-column prop="createAt" label="求助时间" width="160"></el-table-column>
                    <el-table-column label="处理状态" width="160" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.url=='1'" style="color: #13ce66;">已处理</span>
                            <span v-else style="color: #ff4949;">待处理</span>
                            <el-button  v-if="scope.row.url!=='1'" size="small" type="danger" style="margin: 5px;" :disabled="!isAuth('emergencyHelp:chuli')"
                                @click="classdelete(scope.row)">处理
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
            url: "",
            couponName:'',  
            phone:'',
            status:'',  
            statusData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '未使用',
                    value: 0
                },
                {
                    label: '已使用',
                    value: 1
                },
                {
                    label: '已过期',
                    value: 2
                }
            ],    
           
            


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '求助列表') {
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
        function clearSearch(){
            dataContainer.page = 1
            dataContainer.couponName = ''
            dataContainer.phone = ''
            dataContainer.status = ''
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true  
            http.get('message/page/9/'+dataContainer.page+'/'+dataContainer.limit, {
                params: {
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
                        state:row.state,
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
                    }else{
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
        function classdelete(row){
            ElMessageBox.confirm(`确定处理该求助?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                http.post('message/auditMessage', {
                    ids:row.id,
                    status:1,
                    auditContent:'',

                }, {
                    headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                }
                }).then((res) => {
                            console.log(res)
                            if (res.code == 0) {
                                messageSuccess('操作成功');
                                dataSelect();
                            } else {
                                messageError(res.msg);
                            }
                        })
             })
        }
       
        function isAuth(res){
            return userApi.isAuth(res)
        }

        
        return {
            isAuth,
            dataContainer,
           
            handleClick,
            handleSearch,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            clearSearch,
            classdelete,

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
