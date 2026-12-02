<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="首页轮播图" name="first">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU1()"
                        :disabled="!isAuth('bannerList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableData" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="imgUrl" label="图片">
                        <template #default="scope">
                            <img :src="scope.row.imgUrl" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="linkUrl" label="链接"></el-table-column>
                    <el-table-column prop="createAt" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100">
                        <template #default="scope">
                            <el-button size="small" type="primary" :disabled="!isAuth('bannerList:update')"
                                @click="addChangeU1(scope.row)" style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                @click="handleDelete1(scope.row)" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
            </el-tab-pane>
            <el-tab-pane label="首页导航" name="second">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('bannerList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableData" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="title" label="名称"></el-table-column>
                    <el-table-column prop="image_url" label="图片">
                        <template #default="scope">
                            <img :src="scope.row.image_url" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>

                    <el-table-column prop="url" label="链接"></el-table-column>
                    <el-table-column prop="createAt" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100">
                        <template #default="scope">
                            <el-button size="small" type="primary" :disabled="!isAuth('bannerList:update')"
                                @click="addChangeU(scope.row)" style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                @click="handleDelete(scope.row)" style="margin: 5px;">删除</el-button>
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
            <el-tab-pane label="精选商品" name="shopFirst">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearch2()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU2(0)"
                        :disabled="!isAuth('bannerList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.choicenData.content" v-loading="dataContainer.loading"
                    style="width: 100%">
                    <el-table-column fixed prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column fixed prop="coverImg" label="商品图片">
                        <template #default="scope">
                            <img :src="scope.row.coverImg" alt="" width="60" height="60">
                        </template>
                    </el-table-column>
                    <el-table-column prop="title" label="商品标题" width="200">
                    </el-table-column>
                    <el-table-column prop="originalPrice" label="商品原价">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.originalPrice ? scope.row.originalPrice : 0
                                }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="price" label="商品价格">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.price ? scope.row.price : 0 }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="memberPrice" label="会员价格">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.memberPrice ? scope.row.memberPrice : 0 }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="commissionPrice" label="佣金">
                    </el-table-column>
                    <el-table-column prop="sales" label="商品销量">
                    </el-table-column>
                    <el-table-column prop="createAt" label="创建时间" width="160">
                    </el-table-column>
                    <el-table-column label="操作" width="100">
                        <template #default="scope">

                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                @click="handleDelete2(scope.row)" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.choicenData.totalElements">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <el-tab-pane label="每日推荐" name="tuijianFirst">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearch2()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU2(1)"
                        :disabled="!isAuth('bannerList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.choicenData.content" v-loading="dataContainer.loading"
                    style="width: 100%">
                    <el-table-column fixed prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column fixed prop="coverImg" label="商品图片">
                        <template #default="scope">
                            <img :src="scope.row.coverImg" alt="" width="60" height="60">
                        </template>
                    </el-table-column>
                    <el-table-column prop="title" label="商品标题" width="200">
                    </el-table-column>
                    <el-table-column prop="originalPrice" label="商品原价">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.originalPrice ? scope.row.originalPrice : 0
                                }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="price" label="商品价格">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.price ? scope.row.price : 0 }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="memberPrice" label="会员价格">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.memberPrice ? scope.row.memberPrice : 0 }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="commissionPrice" label="佣金">
                    </el-table-column>
                    <el-table-column prop="sales" label="商品销量">
                    </el-table-column>
                    <el-table-column prop="createAt" label="创建时间" width="160">
                    </el-table-column>
                    <el-table-column label="操作" width="100">
                        <template #default="scope">

                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                @click="handleDelete3(scope.row)" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.choicenData.totalElements">
                    </el-pagination>
                </div>
            </el-tab-pane>

            <!-- 添加/修改 轮播图 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU1" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">链接：</span>
                    <el-input style="width:50%;" v-model="dataContainer.url" type="text" placeholder="请输入链接"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">图像：</span>
                    <div style="display: inline-block;">
                        <el-upload class="avatar-uploader" v-model="dataContainer.imageUrl"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                            :on-success="handleAvatarSuccess1">
                            <img v-if="dataContainer.imageUrl" :src="dataContainer.imageUrl" class="avatar"
                                style="width: 148px;height: 148px;" />
                            <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg">
                            </SvgIcon>
                            <!-- <Plus v-else style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"/> -->
                            <!-- <Edit style="width: 1em; height: 1em; margin-right: 8px" /> -->

                        </el-upload>
                    </div>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU1 = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToU1" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
            <!-- 添加/修改 首页导航 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.name" type="text"
                        placeholder="请输入名称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">分类：</span>
                    <el-select v-model="dataContainer.state" class="m-2" placeholder="请选择分类" style="width: 50%;">
                        <el-option v-for="(item, index) in dataContainer.states" :key="index" :label="item.label"
                            :value="item.value" />
                    </el-select>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">链接：</span>
                    <el-input style="width:50%;" v-model="dataContainer.url" type="text" placeholder="请输入链接"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">图像：</span>
                    <div style="display: inline-block;">
                        <el-upload class="avatar-uploader" v-model="dataContainer.imageUrl"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                            :on-success="handleAvatarSuccess1">
                            <img v-if="dataContainer.imageUrl" :src="dataContainer.imageUrl" class="avatar"
                                style="width: 148px;height: 148px;" />
                            <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg">
                            </SvgIcon>
                            <!-- <Plus v-else style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"/> -->
                            <!-- <Edit style="width: 1em; height: 1em; margin-right: 8px" /> -->

                        </el-upload>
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
            <!-- 添加商品 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU2" :title="dataContainer.titles" width="80%" center>
                <div style="position: relative;display: inline-block;float: right;">
                    <span>标题：</span>
                    <el-input style="width: 200px;" @keydown.enter.native="shousuo()" placeholder="根据标题搜索商品"
                        v-model="dataContainer.title">
                    </el-input>
                    <el-button size="small" type="primary" plain @click="shousuo()" style="margin: 5px;">查询</el-button>
                </div>
                <el-table :data="dataContainer.choicenData2.content" v-loading="dataContainer.loading1"
                    style="width: 100%">
                    <el-table-column fixed prop="id" label="编号" width="80">
                    </el-table-column>
                    <el-table-column fixed prop="coverImg" label="商品图片">
                        <template #default="scope">
                            <img :src="scope.row.coverImg" alt="" width="60" height="60">
                        </template>
                    </el-table-column>
                    <el-table-column prop="type.name" label="商品类型">
                    </el-table-column>
                    <el-table-column prop="title" label="商品标题" width="200">
                    </el-table-column>
                    <el-table-column prop="originalPrice" label="商品原价">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.originalPrice | numFilter }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="price" label="商品价格">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.price | numFilter }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="memberPrice" label="会员价格">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.memberPrice | numFilter }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="commissionPrice" label="佣金">
                    </el-table-column>
                    <el-table-column prop="sales" label="商品销量">
                    </el-table-column>
                    <el-table-column prop="createAt" label="创建时间" width="160">
                    </el-table-column>
                    <el-table-column fixed="right" label="操作" prop="id">
                        <template #default="scope">
                            <el-button size="mini" type="primary" @click="StairNoticeToU2(scope.row)">添加
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.choicenData2.totalElements">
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
            tableData: [],
            page: 1,
            limit: 10,
            classify: 1,
            dialogFormVisibleU: false,
            dialogFormVisibleU1: false,
            dialogFormVisibleU2: false,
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
            states: [{
                value: '1',
                label: '首页导航'
            },
            {
                value: '2',
                label: '精选好物'
            },
            {
                value: '3',
                label: '热卖榜单'
            },
            {
                value: '4',
                label: '每日上新'
            },
            {
                value: '5',
                label: '拼团购'
            },
            {
                value: '6',
                label: '邀请图'
            },
            {
                value: '7',
                label: '首页邀请图'
            }
            ],
            choicenData: {},
            choicenData2: {},
            loading1: false,
            pages: 1,
            types: 0,
            title: '',


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '首页轮播图') {
                dataContainer.classify = 1
                dataSelect();
            }
            if (event.srcElement.innerText == '首页导航') {
                dataContainer.classify = 2
                dataSelect();
            }
            if (event.srcElement.innerText == '精选商品') {
                dataContainer.classify = 3
                dataSelect();
            }
            if (event.srcElement.innerText == '每日推荐') {
                dataContainer.classify = 4
                dataSelect();
            }

        }
        /**
         * 搜索
         */
        function handleSearch() {
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            if (dataContainer.classify == 1) {

                http.get('advert/list', {
                    params: {
                        // page: dataContainer.page,
                        // limit: dataContainer.limit,
                        // classify: dataContainer.classify,
                        // name: '',
                    }
                }, {
                }).then((res) => {
                    console.log(res)
                    dataContainer.loading = false;
                    dataContainer.tableData = []
                    let returnData = res.data
                    dataContainer.tableData = returnData
                })
            } else if (dataContainer.classify == 2) {
                http.get('selfActivity/list', {
                    params: {
                        state: '',
                        // page: dataContainer.page,
                        // limit: dataContainer.limit,
                        // classify: dataContainer.classify,
                        // name: '',
                    }
                }, {
                }).then((res) => {
                    console.log(res)
                    dataContainer.loading = false;
                    dataContainer.tableData = []
                    let returnData = res.data
                    dataContainer.tableData = returnData
                })
            } else if (dataContainer.classify == 3) {
                http.get('goods/selectGoods', {
                    params: {
                        state: '',
                        page: dataContainer.page - 1,
                        size: dataContainer.limit,
                        sort: 'createAt',
                    }
                }, {
                }).then((res) => {
                    console.log(res)
                    dataContainer.loading = false;
                    dataContainer.choicenData = {}
                    let returnData = res.data
                    dataContainer.choicenData = returnData
                })
            } else if (dataContainer.classify == 2) {
                http.get('selfActivity/list', {
                    params: {
                        state: '',
                        // page: dataContainer.page,
                        // limit: dataContainer.limit,
                        // classify: dataContainer.classify,
                        // name: '',
                    }
                }, {
                }).then((res) => {
                    console.log(res)
                    dataContainer.loading = false;
                    dataContainer.tableData = []
                    let returnData = res.data
                    dataContainer.tableData = returnData
                })
            } else if (dataContainer.classify == 4) {
                http.get('goods/recommend', {
                    params: {
                        state: '',
                        page: dataContainer.page - 1,
                        size: dataContainer.limit,
                        sort: 'createAt',
                    }
                }, {
                }).then((res) => {
                    console.log(res)
                    dataContainer.loading = false;
                    dataContainer.choicenData = {}
                    let returnData = res.data
                    dataContainer.choicenData = returnData
                })
            }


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
            http.post('admin/banner/updateState', {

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
        function addChangeU1(row) {
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.imageUrl = row.imgUrl
                dataContainer.url = row.linkUrl
            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.imageUrl = ''
                dataContainer.url = ''
            }
            dataContainer.dialogFormVisibleU1 = true
        }
        /**
         * 添加、修改弹框
         */
        function addChangeU(row) {
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.name = row.title
                dataContainer.imageUrl = row.image_url
                dataContainer.url = row.url
                dataContainer.state = row.state
            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.name = ''
                dataContainer.imageUrl = ''
                dataContainer.url = ''
                dataContainer.state = ''
            }
            dataContainer.dialogFormVisibleU = true
        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data.path
        }
        function StairNoticeToU() {

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'selfActivity/save'
            } else {
                dataContainer.routeUrl = 'selfActivity/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                title: dataContainer.name,
                image_url: dataContainer.imageUrl,
                url: dataContainer.url,
                state: dataContainer.state,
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
                        }
                    })
                }
            })
        }
        /** 删除 */
        function handleDelete(data) {
            ElMessageBox.confirm('确定删除数据?', '提示', {
                cancelButtonText: '取消',
                confirmButtonText: '确定',
                distinguishCancelAndClose: true,
            }).then(() => {
                http.get('selfActivity/delete', {
                    params: {
                        id: data.id
                    }
                }, {}).then((res) => {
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
        function StairNoticeToU1() {

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'advert/save'
            } else {
                dataContainer.routeUrl = 'advert/save'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                imgUrl: dataContainer.imageUrl,
                linkUrl: dataContainer.url,
            }, {}).then((res) => {
                console.log(res)
                if (res.status == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleU1 = false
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
        function handleDelete1(data) {
            ElMessageBox.confirm('确定删除数据?', '提示', {
                cancelButtonText: '取消',
                confirmButtonText: '确定',
                distinguishCancelAndClose: true,
            }).then(() => {
                http.get('advert/delete', {
                    params: {
                        id: data.id
                    }
                }, {}).then((res) => {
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
        /**
         * 添加、修改弹框
         */
        function addChangeU2(index) {
            dataContainer.pages = 1
            dataContainer.title = ''
            handpick(index)
            dataContainer.dialogFormVisibleU2 = true
        }
        // 精选淘宝商品
        function handpick(index) {
            dataContainer.types = index
            console.log('this.types:', dataContainer.types)
            dataContainer.tableDataLoading = true
            let datas = {}
            if (dataContainer.types == 1) {
                datas.page = dataContainer.pages - 1
                datas.size = 10
                datas.title = dataContainer.title
                datas.type = ''
                datas.status = 1
                datas.isRecommend = 1
            } else if (dataContainer.types == 0) {
                datas.page = dataContainer.pages - 1
                datas.size = 10
                datas.title = dataContainer.title
                datas.type = ''
                datas.status = 1
                datas.isSelect = 1
            }
            http.get('goods/list',

                {
                    params: datas
                }, {

            }).then((res) => {
                console.log(res)
                if (data && data.status === 0) {
                    this.tableDataLoading = false
                    let returnData = data.data;
                    dataContainer.choicenData2 = returnData
                }
            })


        }
        function shousuo() {
            dataContainer.pages = 1
            handpick(dataContainer.types)
        }
        function StairNoticeToU2(row) {
            if (dataContainer.types == 1) {
                http.get('goods/addRecommend', {
                    params: {
                        id: data.id
                    }
                }, {}).then((res) => {
                    console.log(res)
                    if (res.status == 0) {
                        ElMessage({
                            message: '操作成功',
                            type: 'success',
                            onClose: () => {
                                // dataContainer.dialogFormVisibleU2 = false
                                dataSelect()
                                handpick(dataContainer.types)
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
            } else {
                http.get('goods/addSelectGoods', {
                    params: {
                        id: data.id
                    }
                }, {}).then((res) => {
                    console.log(res)
                    if (res.status == 0) {
                        ElMessage({
                            message: '操作成功',
                            type: 'success',
                            onClose: () => {
                                dataContainer.dialogFormVisibleU2 = false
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

        }
        /** 删除 */
        function handleDelete2(data) {
            ElMessageBox.confirm('确定删除数据?', '提示', {
                cancelButtonText: '取消',
                confirmButtonText: '确定',
                distinguishCancelAndClose: true,
            }).then(() => {
                http.get('goods/deleteSelectGoods', {
                    params: {
                        ids: data.id
                    }
                }, {}).then((res) => {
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
        /** 删除 */
        function handleDelete3(data) {
            ElMessageBox.confirm('确定删除数据?', '提示', {
                cancelButtonText: '取消',
                confirmButtonText: '确定',
                distinguishCancelAndClose: true,
            }).then(() => {
                http.get('goods/deleteRecommend', {
                    params: {
                        ids: data.id
                    }
                }, {}).then((res) => {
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
        function handleSizeChange4(val) {
            dataContainer.limit = val;
            handpick(dataContainer.types)
        }
        function handleCurrentChange4(val) {
            dataContainer.pages = val;
            handpick(dataContainer.types)
        }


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
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            addChangeU1,
            StairNoticeToU1,
            handleDelete1,
            addChangeU2,
            handpick,
            StairNoticeToU2,
            handleDelete2,
            handleSizeChange4,
            handleCurrentChange4,
            shousuo,
            handleDelete3,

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
