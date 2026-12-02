<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="规格列表" name="first">
                <div style="text-align:right;margin: 5px;">
                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>状态：</span>
                        <el-select v-model="dataContainer.classify" class="m-2" placeholder="请选择状态" style="width: 150px;"
                            @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.statesnum" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>昵称：</span>
                        <el-input v-model="dataContainer.nickNameT" placeholder="请输入昵称"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>电话:</span>
                        <el-input v-model="dataContainer.phoneT" placeholder="请输入电话"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div> -->
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('classifyAdmin:add')">新增</el-button>
                </div>
                <el-table :data="dataContainer.tableData.content" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="80">
                    </el-table-column>
                    <el-table-column prop="ruleName" label="规格名称">
                    </el-table-column>
                    <el-table-column label="规格值">
                        <template #default="scope">
                            <div v-for="(item, index) in scope.row.ruleValue" :key="index">
                                <div>
                                    <span>{{ item.value }}:</span>
                                    <span>{{ item.detail }}</span>
                                </div>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="170">
                    </el-table-column>
                    <el-table-column label="操作" width="160">
                        <template #default="scope">

                            <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('classifyAdmin:update')">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('classifyAdmin:delete')">删除</el-button>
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
                    <span style="width: 200px;display: inline-block;text-align: right;">规格标题：</span>
                    <el-input v-model="dataContainer.ruleName" style="width:200px;" placeholder="请输入规格标题："></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <div style="margin-left:200px;">
                        <div class="ruleitem" v-for="(item, index) in dataContainer.ruleValue" :key="index">
                            <div>{{ item.value }}
                                <span @click="deleterule1(index)">
                                    <Delete style="width: 1em; height: 1em; margin-right: 8px" />
                                    <!-- <icon-svg name="schu" class="ruleicon"></icon-svg> -->
                                </span>
                            </div>
                            <div>
                                <el-tag :key="tag" v-for="(tag, j) in item.detail.split(',')" closable
                                    style="margin: 5px;" :disable-transitions="false"
                                    @close="handleClose(tag, j, item)">
                                    {{ tag }}
                                </el-tag>
                                <el-input class="input-new-tag" v-model="dataContainer.inputValues[index]"
                                    ref="saveTagInput" size="small" style="width:120px;" placeholder="请输入属性名"
                                    @keyup.enter.native="handleInputConfirm(index, item)">
                                </el-input>
                                <el-button class="button-new-tag" size="small"
                                    @click="handleInputConfirm(index, item)">添加</el-button>
                            </div>
                        </div>
                    </div>
                </div>
                <div style="margin-bottom: 20px;">
                    <div style="margin-left:283px;">
                        <div v-if="dataContainer.isshow" class="btn_specif">
                            <el-button size="small" type="primary" @click="btnToclick1()">添加新规格</el-button>
                        </div>
                    </div>
                    <div style="margin-top:40px;">
                        <div v-if="!dataContainer.isshow" style="margin-top: 20px;margin-left: 140px;">
                            <div style="display: inline-block;">
                                <span style="width: 100px;display: inline-block;text-align: right;">规格：</span>
                                <el-input style="width:50%;" v-model="dataContainer.releobject.value"
                                    placeholder="请输入规格"></el-input>
                            </div>
                            <div style="display: inline-block;">
                                <span style="width: 100px;display: inline-block;text-align: right;">规格值：</span>
                                <el-input style="width:50%;" v-model="dataContainer.releobject.detail"
                                    placeholder="请输入规格值"></el-input>
                            </div>
                            <div style="display: inline-block;">
                                <el-button type="primary" size="small" @click="speciTo1()">确 定</el-button>
                                <el-button size="small" @click="speciTotwo1()">取 消</el-button>
                            </div>
                        </div>
                    </div>
                </div>
                <!-- <div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="dataContainer.sort" type="text" placeholder="请输入排序"></el-input>
			</div> -->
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
            nickNameT: '',
            phoneT: '',
            dialogFormVisibleSh: false,
            id: '',
            name: '',
            img: '',
            sort: '',
            parentId: 0,
            ruleName: '',
            releobject: {
                value: '',
                detail: '',
                id: '',
                ruleId: '',
            },
            ruleValue: [],
            isshow: false,
            inputVisible: false,
            inputValues: {
                inputValue0: '',
                inputValue1: '',
                inputValue2: '',
                inputValue3: '',
                inputValue4: '',
                inputValue5: ''
            },
            createTime: '',



        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '规格列表') {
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
            http.get('selfGoodsRule/list', {
                params: {
                    page: dataContainer.page - 1,
                    size: dataContainer.limit,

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

        /**
         * 添加、修改弹框
         */
        function addChangeU(row) {
            if (row) {

                dataContainer.titles = '修改'
                var rowsValue = JSON.parse(JSON.stringify(row));
                dataContainer.id = rowsValue.id
                dataContainer.ruleName = rowsValue.ruleName
                dataContainer.ruleValue = rowsValue.ruleValue
                dataContainer.createTime = rowsValue.createTime



            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.ruleName = ''
                dataContainer.ruleValue = []
                dataContainer.createTime = ''
            }
            dataContainer.dialogFormVisibleU = true

        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.img = file.data.path
        }
        function StairNoticeToU() {
            if (dataContainer.ruleName === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入规格标题',
                    type: 'warning',
                })
                return
            }

            //  if(dataContainer.img==''){
            //      ElNotification({
            //         title: '提示',
            //         message: '请上传图片',
            //         type: 'warning',
            //     })
            //     return
            // }


            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'selfGoodsRule/save'
            } else {
                dataContainer.routeUrl = 'selfGoodsRule/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                ruleName: dataContainer.ruleName,
                ruleValue: dataContainer.ruleValue,

            }, {
            }).then((res) => {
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
            ElMessageBox.confirm(`确定删除数据?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                http.get('selfGoodsRule/delete', {
                    params: {
                        id: data.id
                    }
                }, {
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded'
                    }
                }).then((res) => {
                    console.log(res)
                    if (res.status == 0) {
                        messageSuccess('删除成功');
                        dataSelect();
                    } else {
                        messageError(res.msg);
                    }
                })
            })
        }
        // 添加 新规格框
        function btnToclick1() {
            dataContainer.isshow = false
            dataContainer.releobject.value = ''
            dataContainer.releobject.detail = ''
            dataContainer.releobject.id = ''
            dataContainer.releobject.ruleId = dataContainer.id

        }
        // 添加属性 值
        function handleInputConfirm(index, item) {
            console.log(index, item);
            let inputValue = dataContainer.inputValues[index];
            if (inputValue) {
                var detailarr = item.detail.split(',')
                detailarr.push(inputValue)
                for (var i = 0; i < detailarr.length; i++) {
                    for (var j = 0; j < detailarr.length; j++) {
                        if (detailarr[i] == detailarr[j] && i != j) {
                            detailarr.splice(j, 1);
                        }
                    }
                }
                item.detail = String(detailarr)
                dataContainer.inputValues[index] = '';
            }
        }
        // 删除属性值
        function handleClose(tag, j, item) {
            var detailarr = item.detail.split(',')
            if (detailarr.length > 1) {
                detailarr.splice(detailarr.indexOf(tag), 1);
                item.detail = String(detailarr)
                console.log(item.detail)
            } else {
                console.log(item.detail)
                ElMessage({
                    message: '规格值至少要有一个',
                    type: 'warning',
                    onClose: () => {
                    }
                })

            }
        }
        // 确定 添加规格值
        function speciTo1() {




            dataContainer.ruleValue.push({
                value: dataContainer.releobject.value,
                detail: dataContainer.releobject.detail,
                id: dataContainer.releobject.id,
                ruleId: dataContainer.releobject.ruleId
            });
            dataContainer.isshow = true
            dataContainer.releobject.value = ''
            dataContainer.releobject.detail = ''
            dataContainer.releobject.id = ''
            dataContainer.releobject.ruleId = dataContainer.id
        }
        // 取消 添加规格值
        function speciTotwo1() {
            dataContainer.isshow = true
            dataContainer.releobject.value = ''
            dataContainer.releobject.detail = ''
            dataContainer.releobject.id = ''
            dataContainer.releobject.ruleId = dataContainer.id
        }
        // 删除规格
        function deleterule1(index) {
            dataContainer.ruleValue.splice(index, 1);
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
            StairNoticeToU,
            handleDelete,
            handleAvatarSuccess1,

            btnToclick1,
            handleInputConfirm,
            handleClose,
            speciTo1,
            speciTotwo1,
            deleterule1,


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
