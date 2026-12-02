<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="投诉列表" name="first">
                <div style="margin: 5px 20px;">
                    <div style="display: inline-block;margin: 5px;">
                        <span>状态：</span>
                        <el-select v-model="dataContainer.statusT" class="m-2" placeholder="请选择状态" style="width: 150px;"
                            @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.statesnum" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>姓名：</span>
                        <el-input v-model="dataContainer.nickNameT" placeholder="请输入姓名"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>电话:</span>
                        <el-input v-model="dataContainer.phoneT" placeholder="请输入电话"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
                    <el-button size="small" type="primary" @click="clearChangeU()">重置</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column fixed prop="extensionId" label="编号" width="50">
					</el-table-column>
					<el-table-column prop="realName" label="姓名">
						<template #default="scope">
							　<span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)"
								v-text="scope.row.realName"></span>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="电话">
					</el-table-column>
					<el-table-column prop="addressDetail" label="地址">
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间">
					</el-table-column>
					<el-table-column prop="remarks" label="审核理由">
					</el-table-column>
					<el-table-column prop="createTime" label="状态">
						<template #default="scope">
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status == 1">待审核</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status == 2">已通过</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status == 3">已拒绝</span>
						</template>
					</el-table-column>

                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                             <el-button size="small" type="primary" @click="refuseClick(scope.row)" :disabled="!isAuth('recruitList:shenhe')"
                                style="margin: 5px;" v-if="scope.row.status == 1" plain>审核</el-button>
						    
                            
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
            
            <!-- 审核 弹框 -->
            <el-dialog title="审核" v-model="dataContainer.dialogFormVisible" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
                    <el-radio-group v-model="dataContainer.status" class="ml-4">
                        <el-radio :label="2">通过</el-radio>
                        <el-radio :label="3">拒绝</el-radio>
                    </el-radio-group>
                </div>
                <div style="margin-bottom: 10px;" v-if="dataContainer.status==2">
                    <span style="width: 200px;display: inline-block;text-align: right;">一级推广佣金：</span>
                    <el-input style="width:50%;" v-model="dataContainer.divideScale" type="text"
                        placeholder="请输入一级推广佣金分成比例（例:0.2即20%）"></el-input>
                </div>
                <div style="margin-bottom: 10px;" v-if="dataContainer.status==2">
                    <span style="width: 200px;display: inline-block;text-align: right;">二级推广佣金：</span>
                    <el-input style="width:50%;" v-model="dataContainer.divideTwoScale" type="text"
                        placeholder="请输入二级推广佣金分成比例（例:0.2即20%）"></el-input>
                </div>
                <div style="margin-bottom: 10px;" v-if="dataContainer.status==3">
                    <span style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">审核理由：</span>
                    <el-input style="width:50%;" v-model="dataContainer.remarks" type="textarea" :rows="4" placeholder="请输入审核理由">
                    </el-input>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisible = false">取 消</el-button>
                        <el-button type="primary" @click="refuseto()">确 定</el-button>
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
            tableDataClass:{},
            page: 1,
            limit: 10,
            classify: 1,
            dialogFormVisibleU: false,
            titles: '添加',
            id: 0,
            illegal: "",
            forfeitMoney: 0,
            
            state: 0,
            routeUrl:'',
            active:1,
            inactive:2,
            dialogFormVisible:false,
            content:'',
            helpTakeId:'',
            indentNumbers:'',
            complaintId:'',
            checkCertification:'',      
            status:'',
            remarks:'',
            divideScale:'',
            divideTwoScale:'',
            extensionId:'',  
            statesnum: [{
						value: -1,
						label: '全部'
					},
					{
						value: 1,
						label: '待审核'
					}, {
						value: 2,
						label: '已通过'
					}, {
						value: 3,
						label: '已拒绝'
					}
				],
            statusT:'',
            nickNameT:'',
            phoneT:'', 


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '投诉列表') {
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
        function clearChangeU(){
            dataContainer.page = 1
            dataContainer.nickNameT = ''
            dataContainer.phoneT = ''
            dataContainer.statusT = ''
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.get('admin/userExtension/getExtensionList', {
                params: {
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                    realName: dataContainer.nickNameT,
                    phone:dataContainer.phoneT,
                    status:dataContainer.statusT,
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
        
       
        //拒绝
      function refuseClick(rows) {
        dataContainer.status = ''
        dataContainer.remarks = ''
        dataContainer.divideScale = ''
        dataContainer.divideTwoScale = ''
        dataContainer.extensionId = rows.extensionId
        dataContainer.dialogFormVisible = true
      }
      function refuseto() {
        if (dataContainer.status == '') {
            ElNotification({
                title: '提示',
                message: '请选择审核结果',
                duration: 1800,
                 type: 'warning'
            })
          return
        }
        if (dataContainer.status == 2){
            if (dataContainer.divideScale == '') {
            ElNotification({
                title: '提示',
                message: '请输入一级推广佣金',
                duration: 0,
                 type: 'warning'
            })
          return
        }
        if (dataContainer.divideTwoScale == '') {
            ElNotification({
                title: '提示',
                message: '请输入二级推广佣金',
                duration: 1800,
                 type: 'warning'
            })
          return
        }
        }
        if (dataContainer.status == 3){
            if (dataContainer.remarks == '') {
            ElNotification({
                title: '提示',
                message: '请输入审核理由',
                duration: 1800,
                 type: 'warning'
            })
          return
        }
        }
         

        
            http.post('admin/userExtension/examine', {
                status: dataContainer.status,
                extensionId: dataContainer.extensionId,
                remarks: dataContainer.remarks,
                divideScale: dataContainer.divideScale,
                divideTwoScale: dataContainer.divideTwoScale,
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
                query:{
                    userId:userId,
                },
                params: {
                    sign: userId || new Date().getTime(),
                    querys,
                },
            });
        }


        
        function isAuth(res){
            return userApi.isAuth(res)
        }

        
        return {
            isAuth,
            dataContainer,
            handleClick,
            handleSearch,
            clearChangeU,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            refuseClick,
            refuseto,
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
