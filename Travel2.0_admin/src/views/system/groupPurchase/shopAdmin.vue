<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="商品列表" name="first">
                <div style="margin: 5px;">
                    <div style="display: inline-block;margin: 5px;">
                        <span>状态：</span>
                        <el-select v-model="dataContainer.statusT" class="m-2" placeholder="请选择状态" style="width: 150px;"
                            @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.statesnum" :key="index" :label="item.label"
                                :value="item.value" />
                        </el-select>
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>商品标题：</span>
                        <el-input v-model="dataContainer.nameT" placeholder="请输入商品标题"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>商品类型:</span>
                        <el-cascader v-model="dataContainer.valueArr" :options="dataContainer.typeList"
                            style="width: 150px;" :props="dataContainer.props" @change="handleChange1"
                            :show-all-levels="false" />
                    </div>
                    <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
                    <el-button size="small" type="primary" plain @click="clearSearch()">重置</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('classifyAdmin:add')">新增</el-button>
                </div>
                <el-table :data="dataContainer.tableData.content" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column fixed="left" prop="id" label="编号" width="80">
                    </el-table-column>
                    <el-table-column fixed="left" prop="coverImg" label="封面图片">
                        <template #default="scope">
                            <div v-if="scope.row.coverImg == null || scope.row.coverImg == ''">
                                暂无图片
                            </div>
                            <div v-else>
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.coverImg"
                                            alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.coverImg" alt="">
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="img" label="商品图片">
                        <template #default="scope">
                            <div v-if="scope.row.img == null || scope.row.img == ''">
                                暂无图片
                            </div>
                            <div v-else="scope.row.img.includes(',')" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                                    v-for="(item, index) in scope.row.img.split(',')" :key="index">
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
                    <el-table-column prop="type" label="商品类型">
                        <template #default="scope">
                            <span v-if="scope.row.type == null">暂无分类</span>
                            <span v-else>{{ scope.row.type.name }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="title" label="商品标题" width="200" fixed="left">
                    </el-table-column>
                    <el-table-column prop="descrition" label="商品描述" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.descrition" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <div
                                            style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                            {{ scope.row.descrition }}
                                        </div>
                                    </template>
                                    <template #default style="width: 420px;">
                                        <div v-html="scope.row.descrition">
                                        </div>
                                    </template>
                                </el-popover>
                            </div>
                        </template>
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
                    <!-- <el-table-column
	  		  prop="memberPrice"
	  		  label="会员价格">
			  <template #default="scope">
			  		<span style="color: #f56c6c;">{{scope.row.memberPrice  ? scope.row.memberPrice : 0}}</span>
			  </template>
	  		  </el-table-column> -->
                    <!-- <el-table-column prop="commissionPrice" label="佣金">
                        <template #default="scope">
                            <span style="color: #f56c6c;">{{ scope.row.commissionPrice ? scope.row.commissionPrice : 0
                            }}</span>
                        </template>
                    </el-table-column> -->
                    <el-table-column prop="sales" label="商品销量">
                    </el-table-column>
                    <el-table-column prop="buyReason" label="必买理由" width="200">
                        <template #default="scope">
                            <div v-if="scope.row.buyReason" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <div
                                            style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                            {{ scope.row.buyReason }}
                                        </div>
                                    </template>
                                    <template #default style="width: 420px;">
                                        <div>
                                            {{ scope.row.buyReason }}
                                        </div>
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <!-- <el-table-column
					prop="merchants"
					label="商户号"
					width="180">
			    </el-table-column> -->
                    <el-table-column label="精选好物" width="120">
                        <template #default="scope">
                            <span v-if="scope.row.isSelect == 0">否</span>
                            <span v-if="scope.row.isSelect == 1">是</span>
                        </template>
                    </el-table-column>
                    <el-table-column label="首页商品" width="120">
                        <template #default="scope">
                            <span v-if="scope.row.homeGoods == 0">否</span>
                            <span v-if="scope.row.homeGoods == 1">是</span>
                        </template>
                    </el-table-column>
                    <el-table-column label="每日推荐" width="120">
                        <template #default="scope">
                            <span v-if="scope.row.isRecommend == 0">否</span>
                            <span v-if="scope.row.isRecommend == 1">是</span>
                        </template>
                    </el-table-column>
                    <el-table-column label="是否需要发货" width="150">
                        <template #default="scope">
                            <span v-if="scope.row.isExpress == 2">虚拟商品无需发货</span>
                            <span v-if="scope.row.isExpress == 1">普通商品需要发货</span>
                            <span v-if="scope.row.isExpress == 3">门店核销无需发货</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="status" label="商品状态" fixed="right">
                        <template #default="scope">
                            <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status === 1">上架</span>
                            <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status === 2">下架</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createAt" label="创建时间" width="170">
                    </el-table-column>
                    <el-table-column label="操作" width="160" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="pinglunBtn(scope.row)"
                                style="margin: 5px;">评论列表</el-button>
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
                        :total="dataContainer.tableData.totalElements">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">分类名称:</span>
                    <el-input style="width:50%;" v-model="dataContainer.name" type="text"
                        placeholder="请输入分类名称"></el-input>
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
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
                    <el-input style="width:50%;" v-model="dataContainer.sort" type="text"
                        placeholder="请输入排序"></el-input>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
            <!-- 评论列表 -->
            <el-dialog v-model="dataContainer.dialogFormVisiblePl" title="评论列表" width="80%" center>
                <el-table :data="dataContainer.tableDataPl" v-loading="dataContainer.tableDataLoadingU"
                    style="width: 100%">
                    <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                    <el-table-column prop="userName" label="评论用户" width="160">
                        <template #default="scope">
                            <span v-if="scope.row.userId" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.userId)">
                                {{ scope.row.userName && scope.row.userName != '' ? scope.row.userName : '游客' }}
                            </span>
                            <span v-else @click="updates(scope.row.userId)">游客</span>
                        </template>
                    </el-table-column>
                    <!-- <el-table-column prop="avatar" label="用户图头" width="100">
                        <template #default="scope">
                            <img v-if="scope.row.userEntity && scope.row.userEntity.avatar"
                                :src="scope.row.userEntity.avatar" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column> -->
                    <el-table-column prop="content" label="评论内容"></el-table-column>
                    <el-table-column prop="score" label="评分" width="180"></el-table-column>
                    <!-- <el-table-column prop="contentImgList" label="图片" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.contentImgList">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                                    v-for="(item, index) in scope.row.contentImgList" :key="index">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="item" alt="">
                                    </template>
                                </el-popover>
                            </div>

                        </template>
                    </el-table-column> -->
                    <el-table-column prop="createTime" label="评论时间" width="180"></el-table-column>
                </el-table>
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
            nameT: '', //商品名称
            statusT: '', //商品状态(默认0正常 1下架)
            goodPickT: '', //是否精选好物 0是 1不是
            specialOfferT: '', //是否特价商品 0是 1不是
            typeIdT: '', //商品类型id
            sceneIdT: '', //送礼场景id
            targetIdT: '', //送礼对象id
            startBudgetT: '', //预算起始金额
            endBudgetT: '', //预算截止金额

            classify: '',
            dialogFormVisibleU: false,
            titles: '添加',
            routeUrl: '',
            statesnum: [{
                value: '',
                label: '全部'
            },
            {
                value: 1,
                label: '上架'
            }, {
                value: 2,
                label: '下架'
            }
            ],
            nickNameT: '',
            phoneT: '',
            dialogFormVisibleSh: false,
            id: '',
            name: "", //商品名称
            description: "", //商品描述
            coverImg: "", //商品封面图片
            img: "", //商品图片
            price: 1, //商品价格(售价)
            status: 1, //商品状态(默认0正常 1下架)
            goodPick: 1, //是否精选好物 0是 1不是
            specialOffer: 1, //是否特价商品 0是 1不是
            originalPrice: 1, //原价
            discountRatio: 1, //折扣比例 0.1表示10%1折
            typeId: 1, //商品类型id
            sceneId: 1, //送礼场景id
            targetId: 1, //送礼对象id
            giftProductAttrList: [], //商品规格
            giftProductSkuList: [], //商品sku

            typeList: [],
            valueArr: [],
            props: {
                value: 'id',
                label: 'name',
            },
            tableDataPl: [],
            dialogFormVisiblePl: false,

        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '商品列表') {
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
        function clearSearch() {
            dataContainer.page = 1
            dataContainer.nameT = ''
            dataContainer.statusT = ''
            dataContainer.goodPickT = ''
            dataContainer.valueArr = []
            dataSelect();
        }

        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.get('goods/list', {
                params: {
                    page: dataContainer.page - 1,
                    size: dataContainer.limit,
                    title: dataContainer.nameT,
                    status: dataContainer.statusT,
                    type: dataContainer.goodPickT,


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
        dataSelectFl()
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
                router.push({
                    name: 'shopAmend',
                    query: {
                        id: row.id,
                    },
                });
                // dataContainer.titles = '修改'
                // dataContainer.id = row.id
                // if(row.img){
                //     dataContainer.img = row.img
                // }else{
                //     dataContainer.img = ''
                // }

                // dataContainer.name = row.name
                // dataContainer.sort = row.sort
            } else {
                router.push({
                    name: 'shopPublish',
                    query: {
                    },
                });
                // dataContainer.titles = '添加'
                // dataContainer.id = ''
                // dataContainer.img = ''
                // dataContainer.name = ''
                // dataContainer.sort = ''
            }
            // dataContainer.dialogFormVisibleU = true

        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.img = file.data.path
        }
        function StairNoticeToU() {
            if (dataContainer.name === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入分类名称',
                    type: 'warning',
                })
                return
            }

            if (dataContainer.img == '') {
                ElNotification({
                    title: '提示',
                    message: '请上传图片',
                    type: 'warning',
                })
                return
            }


            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'admin/productType/save'
            } else {
                dataContainer.routeUrl = 'admin/productType/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                img: dataContainer.img,
                name: dataContainer.name,
                sort: dataContainer.sort,
                parentId: dataContainer.parentId,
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
                http.get('goods/delete', {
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
        /** 获取列表数据 */
        function dataSelectFl() {
            // 商品分类
            http.get('goodsType/list', {
                params: {}
            }, {
            }).then((res) => {
                console.log(res)

                dataContainer.typeList = []
                let returnData = res.data
                dataContainer.typeList = returnData
            })
        }
        function handleChange1(value) {
            console.log(value, '--------', dataContainer.valueArr)
            dataContainer.valueArr.forEach(element => {
                dataContainer.goodPickT = element;
            });
            dataSelect();
        }
        /** 评论用户 弹框 */
        function pinglunBtn(row) {
            dataContainer.id = row.id
            dataContainer.status = ''
            dataContainer.tableDataPl = row.imPostsCommentDataList
            pinglunChange()
            dataContainer.dialogFormVisiblePl = true
        }
        function pinglunChange() {
            http.get('selfGoodsComment/list', {
                params: {
                    page: 0,
                    size: 50,
                    goodsId: dataContainer.id,
                    scoreType: 0,
                }

            }, {}).then((res) => {
                console.log(res)
                if (res.status == 0) {
                    dataContainer.tableDataPl = res.data.content
                } else {
                    messageError(res.msg);
                }
            })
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
            StairNoticeToU,
            handleDelete,
            handleAvatarSuccess1,
            clearSearch,
            dataSelectFl,
            handleChange1,
            pinglunBtn,
            pinglunChange,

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

.el-popover>>>img {

    // /deep/ img:{
    //      width:500px;
    // }
    width: 100% !important;
}
</style>
