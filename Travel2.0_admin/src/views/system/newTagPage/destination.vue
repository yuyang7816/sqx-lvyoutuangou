<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="目的地列表" name="first">
                <div style="text-align:left;margin: 5px;">
                    <div style="display: inline-block;margin: 5px;">
                        <span>是否热门：</span>
                        <el-select v-model="dataContainer.popularT" class="m-2" placeholder="请选择是否热门"
                            style="width: 150px;" @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.statesnum" :key="index" :label="item.label"
                                :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>是否精选：</span>
                        <el-select v-model="dataContainer.choicenessT" class="m-2" placeholder="请选择是否精选"
                            style="width: 150px;" @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.statesnum" :key="index" :label="item.label"
                                :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>城市：</span>
                        <el-input v-model="dataContainer.cityT" placeholder="请输入城市" @keydown.enter.native="handleSearch"
                            style="width: 150px;" />
                    </div>
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="warning" plain @click="handleClear()">重置</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('destination:add')">新增</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="80">
                    </el-table-column>
                    <el-table-column prop="city" label="城市">
                    </el-table-column>
                    <el-table-column prop="cover" label="封面">
                        <template #default="scope">
                            <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.cover" alt="">
                        </template>
                    </el-table-column>
                    <el-table-column prop="album" label="图片" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.album == null || scope.row.album == ''">
                                暂无图片
                            </div>
                            <div v-if="scope.row.album" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                                    v-for="(item, index) in scope.row.album.split(',')" :key="index">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="item" alt="">
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="description" label="描述" width="300">
                    </el-table-column>
                    <el-table-column prop="popular" label="是否热门">
                        <template #default="scope">
                            <span v-if="scope.row.popular == 1">是</span>
                            <span v-if="scope.row.popular == 2">否</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="choiceness" label="是否精选">
                        <template #default="scope">
                            <span v-if="scope.row.choiceness == 1">是</span>
                            <span v-if="scope.row.choiceness == 2">否</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="overseas" label="是否境外">
                        <template #default="scope">
                            <span v-if="scope.row.overseas == 1">是</span>
                            <span v-if="scope.row.overseas == 2">否</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="sort" label="排序">
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间">
                    </el-table-column>
                    <el-table-column label="操作" width="160">
                        <template #default="scope">

                            <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('destination:update')">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('destination:delete')">删除</el-button>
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
                    <span style="width: 200px;display: inline-block;text-align: right;">城市 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.city" type="text"
                        placeholder="请输入城市"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">描述 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.description" type="text"
                        placeholder="请输入描述"></el-input>
                </div>

                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">是否热门 ：</span>
                    <el-radio-group v-model="dataContainer.popular" class="ml-4">
                        <el-radio :label="1">是</el-radio>
                        <el-radio :label="2">否</el-radio>
                    </el-radio-group>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">是否精选 ：</span>
                    <el-radio-group v-model="dataContainer.choiceness" class="ml-4">
                        <el-radio :label="1">是</el-radio>
                        <el-radio :label="2">否</el-radio>
                    </el-radio-group>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">是否境外 ：</span>
                    <el-radio-group v-model="dataContainer.overseas" class="ml-4">
                        <el-radio :label="1">是</el-radio>
                        <el-radio :label="2">否</el-radio>
                    </el-radio-group>
                </div>


                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">排序 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.sort" type="text"
                        placeholder="请输入排序"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
                    <div style="display: inline-block;">
                        <el-upload class="avatar-uploader" v-model="dataContainer.img"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                            :on-success="handleAvatarSuccess1">
                            <img v-if="dataContainer.img" :src="dataContainer.img" class="avatar"
                                style="width: 148px;height: 148px;" />
                            <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg">
                            </SvgIcon>
                        </el-upload>
                    </div>
                </div>
                <div style="margin-bottom: 10px;display: flex;align-items: center;">
                    <span style="width: 200px;display: inline-block;text-align: right;">相册：</span>
                    <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
                        <div class="imgs" v-for="(item, index) in dataContainer.album" :key="index">
                            <img width="100%" class="images" height="100%" :src="item" alt="">
                            <span class="dels">
                                <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                                    @click="clear2(index)" />

                            </span>
                        </div>
                        <div class="imgs"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
                            <el-upload action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload"
                                :on-exceed="handleExceed" :show-file-list="false" :on-success="handleUploadSuccess4"
                                multiple :on-progress="onprogress2" :before-remove="beforeRemove">
                                <el-progress v-if="percentage2 > 0 && percentage2 < 100" type="circle"
                                    :percentage="percentage2"></el-progress>
                                <SvgIcon style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg"></SvgIcon>
                            </el-upload>
                        </div>
                    </div>
                </div>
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
// import { UploadProps, UploadUserFile } from '@hc/element-plus'
import {
    regionData,
    codeToText,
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
            dialogFormVisibleU: false,
            titles: '添加',
            routeUrl: '',
            dialogFormVisibleSh: false,
            id: '',
            city: "", //名称
            month: 1, //月数
            amount: 1, //会员价格
            originalAmount: 1, //原价
            sort: 1, //排序
            img: '',
            album: [],
            popular: '',
            choiceness: '',
            description: '',
            popularT: '',
            choicenessT: '',
            overseas: 2,
            cityT: '',
            statesnum: [{
                value: '',
                label: '全部'
            }, {
                value: 1,
                label: '是'
            }, {
                value: 2,
                label: '否'
            }
            ],
            percentage2: 0,


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '目的地列表') {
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
        // 重置
        function handleClear() {
            dataContainer.page = 1
            dataContainer.cityT = ''
            dataContainer.popularT = ''
            dataContainer.choicenessT = ''
            dataSelect();
        }

        /** 获取 场景配置 列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.post('admin/destination/page', {
                // params: {
                page: dataContainer.page,
                limit: dataContainer.limit,
                city: dataContainer.cityT,
                popular: dataContainer.popularT,
                choiceness: dataContainer.choicenessT,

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

        /**
         * 添加、修改弹框
         */
        function addChangeU(row) {
            if (row) {

                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.img = row.cover
                dataContainer.sort = row.sort
                dataContainer.city = row.city
                dataContainer.popular = row.popular
                dataContainer.choiceness = row.choiceness
                dataContainer.overseas = row.overseas
                dataContainer.description = row.description
                if (row.album) {
                    dataContainer.album = row.album.split(',')
                } else {
                    dataContainer.album = []
                }


            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.img = ''
                dataContainer.city = ''
                dataContainer.sort = ''
                dataContainer.popular = 1
                dataContainer.choiceness = 1
                dataContainer.overseas = 2
                dataContainer.description = ''
                dataContainer.album = []



            }
            dataContainer.dialogFormVisibleU = true

        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.img = file.data.path
        }
        function StairNoticeToU() {
            if (dataContainer.city === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入名称',
                    type: 'warning',
                })
                return
            }

            if (dataContainer.img === '') {
                ElNotification({
                    title: '提示',
                    message: '请上传图片',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'admin/destination/save'
            } else {
                dataContainer.routeUrl = 'admin/destination/update'
            }



            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                city: dataContainer.city,
                cover: dataContainer.img,
                sort: dataContainer.sort,
                popular: dataContainer.popular,
                choiceness: dataContainer.choiceness,
                description: dataContainer.description,
                overseas: dataContainer.overseas,
                album: dataContainer.album.toString()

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
                http.post('admin/destination/delete', {
                    // params: {
                    id: data.id
                    // }
                }, {
                    // headers: {
                    //     'Content-Type': 'application/x-www-form-urlencoded'
                    // }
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
        function handleUploadSuccess4(file, fileList) {
            dataContainer.album.push(file.data.path)
        }
        function onprogress2(event, file, fileList) {
            console.log('event, file, fileList', parseInt(event.percent))
            dataContainer.percentage2 = parseInt(event.percent)
        }
        function clear2(index) {
            dataContainer.album.splice(index, 1);
        }

        /** 获取列表数据 */

        function isAuth(res) {
            return userApi.isAuth(res)
        }
        // const handleExceed: UploadProps['onExceed'] = (files) => {
        //     dataContainer.album!.clearFiles()
        //     const file = files[0] as UploadRawFile
        //     file.uid = genFileId()
        //     dataContainer.album!.handleStart(file)
        // }
        function handleExceed(files, fileList) {
            messageSuccess(`当前限制选择文件，本次选择了 ${files.length} 个文件，共选择了 ${files.length + fileList.length} 个文件`);
        }
        function beforeRemove(file, fileList) {
            return messageSuccess(`确定移除 ${file.name}？`);
        }


        return {
            isAuth,
            dataContainer,
            addChangeU,
            handleClick,
            handleSearch,
            handleClear,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            StairNoticeToU,
            handleDelete,
            handleAvatarSuccess1,
            handleUploadSuccess4,
            onprogress2,
            clear2,
            handleExceed,
            beforeRemove,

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

._div {
    overflow: auto !important;
    height: 90vh;
}

.imgs {
    position: relative;
    border-radius: 6px;
    width: 148px;
    height: 148px;
    margin-right: 10px;
    display: inline-block;
}

.dels {
    position: absolute;
    top: 0;
    left: 0;
    display: none;
}

.dels .el-icon-delete {
    line-height: 148px;
    padding-left: 58px;
    font-size: 25px;
    color: #fff;

}

.imgs:hover .dels {
    width: 100%;
    height: 100%;
    background: #000;
    display: block;
    opacity: 0.5;
    line-height: 148px;
}
</style>
