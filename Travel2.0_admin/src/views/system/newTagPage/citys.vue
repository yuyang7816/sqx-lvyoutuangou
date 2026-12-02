<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="城市列表" name="first">
                <div style="text-align: left;margin: 5px;">
                    <div style="display: inline-block;margin: 5px;">
                        <span>省/直辖市名称:</span>
                        <el-input v-model="dataContainer.phoneT" placeholder="请输入省/直辖市名称"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="clearChangeU()">重置</el-button>
                    <!-- <el-button size="small" type="primary" plain @click="addChangeU()"
                        :disabled="!isAuth('citys:add')">添加</el-button> -->

                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%"
                    border height="100%">
                    <el-table-column fixed prop="id" label="ID" width="100">
                    </el-table-column>
                    <el-table-column fixed prop="areaCode" label="编号" width="100">
                    </el-table-column>
                    <el-table-column prop="name" label="名称">
                    </el-table-column>
                    <el-table-column prop="areaCode" label="行政代码">
                    </el-table-column>
                    <el-table-column prop="zipCode" label="邮政编码">
                    </el-table-column>
                    <el-table-column prop="cityCode" label="区号">
                    </el-table-column>
                    <el-table-column prop="shortName" label="简称">
                    </el-table-column>
                    <el-table-column prop="mergerName" label="组合名">
                    </el-table-column>
                    <el-table-column prop="pinyin" label="拼音">
                    </el-table-column>
                    <!-- <el-table-column prop="cover" label="封面">
                    </el-table-column> -->
                    <el-table-column prop="album" label="相册">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="imgBtn(scope.row)"
                                style="margin: 5px;">查看</el-button>
                        </template>
                    </el-table-column>
                    <el-table-column prop="lng" label="经纬度" width="200">
                        <template #default="scope">
                            <div>经度：{{ scope.row.lng }}</div>
                            <div>纬度：{{ scope.row.lat }}</div>
                        </template>
                    </el-table-column>
                    <el-table-column label="操作" width="160" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="erChange(scope.row)"
                                style="margin: 5px;">城市列表</el-button>
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)"
                                :disabled="!isAuth('citys:update')" style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)"
                                :disabled="!isAuth('citys:delete')" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <!-- <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableData.total">
                    </el-pagination>
                </div> -->
            </el-tab-pane>
            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <div v-if="dataContainer.titles == '添加'">
                    <div style="margin-bottom: 10px;">
                        <span style="width: 200px;display: inline-block;text-align: right;">等级：</span>
                        <el-radio-group v-model="dataContainer.radio" class="ml-4" @change="selectBtn">
                            <el-radio :label="0">省/直辖市</el-radio>
                            <el-radio :label="1">市</el-radio>
                            <el-radio :label="2">区/县</el-radio>
                        </el-radio-group>
                    </div>
                    <div style="margin-bottom: 10px;" v-if="dataContainer.radio == 1 || dataContainer.radio == 2">
                        <span style="width: 200px;display: inline-block;text-align: right;">省/直辖市：</span>
                        <el-select v-model="dataContainer.provinceId" class="m-2" placeholder="请选择省/直辖市"
                            style="width: 50%;" @change="select">
                            <el-option v-for="(item, index) in dataContainer.provinceList" :key="index"
                                :label="item.name" :value="item.areaCode" />
                        </el-select>
                    </div>
                    <div style="margin-bottom: 10px;" v-if="dataContainer.radio == 2">
                        <span style="width: 200px;display: inline-block;text-align: right;">市：</span>
                        <el-select v-model="dataContainer.cityId" class="m-2" placeholder="请选择市" style="width: 50%;">
                            <el-option v-for="(item, index) in dataContainer.cityList" :key="index" :label="item.name"
                                :value="item.areaCode" />
                        </el-select>
                    </div>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.name" type="text"
                        placeholder="请输入名称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">行政编号：</span>
                    <el-input style="width:50%;" v-model="dataContainer.areaCode" type="text"
                        placeholder="请输入行政编号"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">邮政编码：</span>
                    <el-input style="width:50%;" v-model="dataContainer.zipCode" type="text"
                        placeholder="请输入邮政编码"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">区号：</span>
                    <el-input style="width:50%;" v-model="dataContainer.cityCode" type="text"
                        placeholder="请输入区号"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">简称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.shortName" type="text"
                        placeholder="请输入简称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">组合名：</span>
                    <el-input style="width:50%;" v-model="dataContainer.mergerName" type="text"
                        placeholder="请输入组合名"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">拼音：</span>
                    <el-input style="width:50%;" v-model="dataContainer.pinyin" type="text"
                        placeholder="请输入拼音"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">经度：</span>
                    <el-input style="width:50%;" v-model="dataContainer.lng" type="text" placeholder="请输入经度"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">纬度：</span>
                    <el-input style="width:50%;" v-model="dataContainer.lat" type="text" placeholder="请输入纬度"></el-input>
                </div>
                <!-- <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
                    <div style="display: inline-block;">
                        <el-upload class="avatar-uploader" v-model="dataContainer.cover"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                            :on-success="handleAvatarSuccess1">
                            <img v-if="dataContainer.cover" :src="dataContainer.cover" class="avatar"
                                style="width: 148px;height: 148px;" />
                            <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg">
                            </SvgIcon>
                        </el-upload>
                    </div>
                </div> -->

                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
            <!-- 审核 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleSh" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
                    <el-radio-group v-model="dataContainer.checkCertification" class="ml-4">
                        <el-radio :label="1">通过</el-radio>
                        <el-radio :label="2">拒绝</el-radio>
                    </el-radio-group>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核说明：</span>
                    <el-input style="width:50%;" v-model="dataContainer.checkCertificationMessage" type="textarea"
                        rows="4" placeholder="请输入审核说明"></el-input>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleSh = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="shenheNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>

            </el-dialog>
            <!-- 城市列表 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleEr" title="城市列表" width="80%" center>
                <el-table :data="dataContainer.tableDataEr.records" v-loading="dataContainer.loading"
                    style="width: 100%" border height="100%">
                    <el-table-column fixed prop="id" label="ID" width="100">
                    </el-table-column>
                    <el-table-column fixed prop="areaCode" label="编号" width="100">
                    </el-table-column>
                    <el-table-column prop="name" label="名称">
                    </el-table-column>
                    <el-table-column prop="zipCode" label="邮政编码">
                    </el-table-column>
                    <el-table-column prop="cityCode" label="区号">
                    </el-table-column>
                    <el-table-column prop="shortName" label="简称">
                    </el-table-column>
                    <el-table-column prop="mergerName" label="组合名">
                    </el-table-column>
                    <el-table-column prop="pinyin" label="拼音">
                    </el-table-column>
                    <el-table-column prop="cover" label="封面">
                    </el-table-column>
                    <el-table-column prop="album" label="相册">
                    </el-table-column>
                    <el-table-column prop="lng" label="经纬度" width="200">
                        <template #default="scope">
                            <div>经度：{{ scope.row.lng }}</div>
                            <div>纬度：{{ scope.row.lat }}</div>
                        </template>
                    </el-table-column>
                    <el-table-column label="操作" width="160" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="sanChange(scope.row)"
                                style="margin: 5px;">区县列表</el-button>
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)"
                                :disabled="!isAuth('citys:update')" style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)"
                                :disabled="!isAuth('citys:delete')" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
            </el-dialog>
            <!-- 区县列表 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleSan" title="区县列表" width="80%" center>
                <el-table :data="dataContainer.tableDataSan.records" v-loading="dataContainer.loading"
                    style="width: 100%" border height="100%">
                    <el-table-column fixed prop="id" label="ID" width="100">
                    </el-table-column>
                    <el-table-column fixed prop="areaCode" label="编号" width="100">
                    </el-table-column>
                    <el-table-column prop="name" label="名称">
                    </el-table-column>
                    <el-table-column prop="zipCode" label="邮政编码">
                    </el-table-column>
                    <el-table-column prop="cityCode" label="区号">
                    </el-table-column>
                    <el-table-column prop="shortName" label="简称">
                    </el-table-column>
                    <el-table-column prop="mergerName" label="组合名">
                    </el-table-column>
                    <el-table-column prop="pinyin" label="拼音">
                    </el-table-column>
                    <el-table-column prop="cover" label="封面">
                    </el-table-column>
                    <el-table-column prop="album" label="相册">
                    </el-table-column>
                    <el-table-column prop="lng" label="经纬度" width="200">
                        <template #default="scope">
                            <div>经度：{{ scope.row.lng }}</div>
                            <div>纬度：{{ scope.row.lat }}</div>
                        </template>
                    </el-table-column>
                    <el-table-column label="操作" width="160" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)"
                                :disabled="!isAuth('citys:update')" style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)"
                                :disabled="!isAuth('citys:delete')" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
            </el-dialog>
            <!-- 相册 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleImg" title="相册" width="80%" center>
                <div v-loading="dataContainer.refreshTableSan">
                    <div style="text-align: right;" v-if="!dataContainer.dialogFormVisibleImgShow">
                        <el-button size="small" type="primary" @click="imgChange()" :disabled="!isAuth('citys:update')"
                            style="margin: 5px;">修改</el-button>

                    </div>
                    <div style="text-align: right;" v-else>
                        <el-button size="small" type="info" @click="imgChangeQuxiao()"
                            :disabled="!isAuth('citys:update')" style="margin: 5px;">取消</el-button>
                        <el-button size="small" type="primary" @click="imgChangeBtn()"
                            :disabled="!isAuth('citys:update')" style="margin: 5px;">确认</el-button>
                    </div>
                    <div v-if="!dataContainer.dialogFormVisibleImgShow">
                        <div class="imgs" v-for="(item, index) in dataContainer.img" :key="index">
                            <img width="100%" class="images" height="100%" :src="item" alt="">
                        </div>
                    </div>
                    <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;" v-else>
                        <div class="imgs" v-for="(item, index) in dataContainer.img" :key="index">
                            <img width="100%" class="images" height="100%" :src="item" alt="">
                            <span class="dels">
                                <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                                    @click="clear2(index)" />

                            </span>
                        </div>
                        <div class="imgs"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
                            <el-upload action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload"
                                :show-file-list="false" :on-success="handleUploadSuccess4" :on-progress="onprogress2">
                                <el-progress v-if="percentage2 > 0 && percentage2 < 100" type="circle"
                                    :percentage="percentage2"></el-progress>
                                <SvgIcon style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg"></SvgIcon>
                            </el-upload>
                        </div>
                    </div>
                </div>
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
        const ElTableRef = ref(null); //组件实例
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
            classify: '',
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
            statesnum: [{
                value: '',
                label: '全部'
            },
            {
                value: 1,
                label: '待开票'
            }, {
                value: 2,
                label: '已开票'
            }
            ],
            statusT: '',
            nickNameT: '',
            phoneT: '',
            dialogFormVisibleSh: false,
            checkCertificationMessage: '',
            checkCertification: '',

            id: '',
            sort: '',
            isEnable: '',
            radio: '',
            cityName: '',
            provinceId: '',
            cityId: '',
            parentId: 0,
            agentUserId: '',
            baseKilometres: '',
            baseMoney: '',
            unitOverMoney: '',
            nightMoney: '',
            earlyMoney: '',
            minuteMoney: '',
            pingRate: '',
            riderRate: '',
            waitMinuteMoney: '',
            freeWaitTime: '',
            isCover: 0,

            userId: '',
            phone: '',
            userName: '',
            identityCardNumber: '',
            identityCardFront: '',
            identityCardVerso: '',
            selfIdentityCard: '',
            drivingLicence: '',
            realName: '',
            drivingYear: '',
            birthMention: '',
            userIds: '',
            province: '', //省
            city: '', //市
            district: '', //区
            options: regionData,
            storeAddress: [],
            storeAddre: '请选择城市',
            provinceList: [],
            cityList: [],
            shows: false,
            refreshTable: true,

            level: 1, //层级
            parentCode: 1, //父级行政代码
            areaCode: 1, //行政代码
            zipCode: 1, //邮政编码
            cityCode: "", //区号
            name: "", //名称
            shortName: "", //简称
            mergerName: "", //组合名
            pinyin: "", //拼音
            lng: 1, //经度
            lat: 1, //纬度
            cover: '',
            dialogFormVisibleEr: false,
            dialogFormVisibleSan: false,
            parentCode1: '',
            parentCode2: '',
            refreshTableEr: false,
            tableDataEr: {},
            refreshTableSan: false,
            tableDataSan: {},
            dialogFormVisibleImg: false,
            albumData: {},
            img: [],
            img2: [],
            percentage2: 0,
            dialogFormVisibleImgShow: false,





        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '城市列表') {
                // dataContainer.classify = 1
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
        function clearChangeU() {
            dataContainer.classify = ''
            dataContainer.nickNameT = ''
            dataContainer.phoneT = ''
            dataContainer.page = 1
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            dataContainer.refreshTable = false
            http.post('admin/chinaArea/page', {
                // params: {
                // parentId: 0,
                // cityName:dataContainer.phoneT,
                page: 1,
                limit: 100,
                parentCode: 0,
                // }
            }, {
            }).then((res) => {
                dataContainer.refreshTable = true;
                dataContainer.loading = false;
                dataContainer.tableData = {}
                dataContainer.shows = false
                let returnData = res.data
                dataContainer.tableData = returnData
                dataContainer.provinceList = returnData.records
            })
        }
        function load(tree, treeNode, resolve) {
            console.log(tree, treeNode, '-----', resolve)
            if (tree != undefined) {
                dataContainer.loading = true
                http.get('admin/cityInfo/getCityInfoList', {
                    params: {
                        parentId: tree.id,
                        cityName: dataContainer.phoneT,

                    }
                }, {
                }).then((res) => {
                    console.log(res)
                    dataContainer.loading = false;
                    if (res.data.records.length > 0) {
                        for (var i in res.data.records) {
                            if (res.data.records[i].hasChildren == 2) {
                                res.data.records[i].children = []
                                res.data.records[i].hasChildren = true
                            } else {
                                res.data.records[i].hasChildren = false
                            }
                        }
                    }
                    let returnData = res.data;
                    resolve(returnData.records);
                    console.log('----', returnData.records)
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
         * 添加、修改弹框
         */
        function addChangeU(row) {
            if (row) {
                console.log('-------------', dataContainer.options)
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.level = row.level
                dataContainer.parentCode = row.parentCode
                dataContainer.areaCode = row.areaCode
                dataContainer.zipCode = row.zipCode
                dataContainer.cityCode = row.cityCode
                dataContainer.cityId = row.cityId
                dataContainer.parentId = row.parentId
                dataContainer.name = row.name
                dataContainer.shortName = row.shortName
                dataContainer.mergerName = row.mergerName
                dataContainer.pinyin = row.pinyin
                dataContainer.lng = row.lng
                dataContainer.lat = row.lat
                dataContainer.cover = row.cover


            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.level = ''
                dataContainer.parentCode = ''
                dataContainer.areaCode = ''
                dataContainer.zipCode = ''
                dataContainer.cityCode = ''
                dataContainer.name = ''
                dataContainer.shortName = ''
                dataContainer.mergerName = ''
                dataContainer.pinyin = ''
                dataContainer.lng = ''
                dataContainer.lat = ''
                dataContainer.cover = ''

            }


            dataContainer.dialogFormVisibleU = true





        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.cover = file.data.path
        }
        function handleAvatarSuccess2(file, fileList) {
            dataContainer.identityCardVerso = file.data.path
        }
        function handleAvatarSuccess3(file, fileList) {
            dataContainer.drivingLicence = file.data.path
        }
        // 获取省市区
        function handleChange5(value) {
            const value0 = value[0]
            const value1 = value[1]
            const value2 = value[2]
            console.log(codeToText[value0], '====', value)


            //    value = cascaderAddr.currentLabels
            // value = this.$refs['cascaderAddr'].currentLabels
            dataContainer.province = codeToText[value0]
            dataContainer.city = codeToText[value1]
            dataContainer.district = codeToText[value2]
            if (dataContainer.city == '市辖区') {
                dataContainer.city = dataContainer.province
            }
        }
        function StairNoticeToU() {
            if (dataContainer.radio == 1) {

                dataContainer.parentId = dataContainer.provinceId

            }
            if (dataContainer.radio == 2) {

                dataContainer.parentId = dataContainer.cityId
            }

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'admin/chinaArea/save'
            } else {
                dataContainer.routeUrl = 'admin/chinaArea/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                level: dataContainer.level,
                parentCode: dataContainer.parentCode,
                areaCode: dataContainer.areaCode,
                zipCode: dataContainer.zipCode,
                cityCode: dataContainer.cityCode,
                name: dataContainer.name,
                shortName: dataContainer.shortName,
                mergerName: dataContainer.mergerName,
                pinyin: dataContainer.pinyin,
                lng: dataContainer.lng,
                lat: dataContainer.lat,
                cover: dataContainer.cover,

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
                            dataSelectEr()
                            dataSelectSan()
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
            ElMessageBox.confirm(`确定删除此条信息?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                http.post('admin/chinaArea/delete', {
                    id: data.id
                }, {
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded'
                    }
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
        // 审核 弹框
        function shenheChangeU(row) {
            dataContainer.titles = '审核'
            dataContainer.userId = row.userId
            dataContainer.checkCertificationMessage = ''
            dataContainer.checkCertification = ''
            dataContainer.dialogFormVisibleSh = true
        }
        function shenheNoticeToU() {
            if (dataContainer.checkCertification == '') {
                ElNotification({
                    title: '提示',
                    message: '请选择审核结果',
                    duration: 0,
                    type: 'warning'
                })
                return
            }
            if (dataContainer.checkCertification == 2) {
                if (dataContainer.checkCertificationMessage == '') {
                    ElNotification({
                        title: '提示',
                        message: '请输入审核理由',
                        duration: 0,
                        type: 'warning'
                    })
                    return
                }
            }

            http.post('adminerrand/checkCertification', {
                userId: dataContainer.userId,
                checkCertification: dataContainer.checkCertification,
                checkCertificationMessage: dataContainer.checkCertificationMessage,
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
                            dataContainer.dialogFormVisibleSh = false
                            dataSelect()
                            dataSelectEr()
                            dataSelectSan()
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
        // 修改状态
        function change3(row) {

            http.get('admin/cityInfo/updateEnable', {
                id: row.id,
            }, {
                // headers: {
                //     'Content-Type': 'application/x-www-form-urlencoded'
                // }
            }).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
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
        /** 展开/折叠行 */
        function handleExpand() {
            if (!ElTableRef.value) return;
            dataContainer.defaultExpandAll = !dataContainer.defaultExpandAll;
            function setupState(list) {
                list.forEach((item) => {
                    ElTableRef.value.toggleRowExpansion(item);
                    if (item.children) {
                        setupState(item.children);
                    }
                });
            }
            setupState(dataContainer.list);
        }
        function selectBtn() {
            dataContainer.provinceId = ''
            dataContainer.cityId = ''
        }
        function select() {
            dataContainer.cityId = ''
            http.post('admin/chinaArea/page', {
                // params: {
                // parentId: 0,
                // cityName:dataContainer.phoneT,
                page: 1,
                limit: 100,
                parentCode: dataContainer.provinceId,
                // }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.cityList = {}
                let returnData = res.data
                dataContainer.cityList = returnData.records
            })
        }
        // 二级列表
        function erChange(row) {
            dataContainer.parentCode1 = row.areaCode
            dataContainer.dialogFormVisibleEr = true
            dataSelectEr()
        }
        /** 二级 列表数据 */
        function dataSelectEr() {
            dataContainer.refreshTableEr = false
            http.post('admin/chinaArea/page', {
                // params: {
                // parentId: 0,
                // cityName:dataContainer.phoneT,
                page: 1,
                limit: 100,
                parentCode: dataContainer.parentCode1,
                // }
            }, {
            }).then((res) => {
                dataContainer.refreshTableEr = true;
                dataContainer.tableDataEr = {}
                let returnData = res.data
                dataContainer.tableDataEr = returnData
            })
        }
        function sanChange(row) {
            dataContainer.parentCode2 = row.areaCode
            dataContainer.dialogFormVisibleSan = true
            dataSelectSan()
        }
        /** 二级 列表数据 */
        function dataSelectSan() {
            dataContainer.refreshTableSan = false
            http.post('admin/chinaArea/page', {
                // params: {
                // parentId: 0,
                // cityName:dataContainer.phoneT,
                page: 1,
                limit: 100,
                parentCode: dataContainer.parentCode2,
                // }
            }, {
            }).then((res) => {
                dataContainer.refreshTableSan = true;
                dataContainer.tableDataSan = {}
                let returnData = res.data
                dataContainer.tableDataSan = returnData
            })
        }
        // 查看相册
        function imgBtn(row) {
            dataContainer.id = row.id
            dataSelectAlbum()
            dataContainer.dialogFormVisibleImg = true
        }

        function dataSelectAlbum() {
            dataContainer.refreshTableSan = true
            http.post('admin/chinaArea/info', {
                id: dataContainer.id,
                // }
            }, {
            }).then((res) => {
                dataContainer.refreshTableSan = false;
                dataContainer.img = []
                let returnData = res.data
                if (returnData.album) {
                    dataContainer.img = returnData.album.split(',')
                } else {
                    dataContainer.img = []
                }

            })
        }
        function handleUploadSuccess4(file, fileList) {
            dataContainer.img.push(file.data.path)
        }
        function onprogress2(event, file, fileList) {
            console.log('event, file, fileList', parseInt(event.percent))
            dataContainer.percentage2 = parseInt(event.percent)
        }
        function clear2(index) {
            dataContainer.img.splice(index, 1);
        }
        // 修改 相册 按钮
        function imgChange() {
            dataContainer.dialogFormVisibleImgShow = true
        }
        // 确认修改 图片
        function imgChangeBtn() {
            http.post('admin/chinaArea/addAlbum', {
                id: dataContainer.id,
                imageList: dataContainer.img.toString(),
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
                            dataContainer.dialogFormVisibleImgShow = false
                            dataSelectAlbum()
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
        function imgChangeQuxiao() {
            dataContainer.dialogFormVisibleImgShow = false
            dataSelectAlbum()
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
            clearChangeU,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            handleAvatarSuccess1,
            handleAvatarSuccess2,
            handleAvatarSuccess3,
            StairNoticeToU,
            handleDelete,
            updates,
            shenheChangeU,
            shenheNoticeToU,
            handleChange5,
            change3,
            load,
            handleExpand,
            selectBtn,
            select,
            erChange,
            dataSelectEr,
            sanChange,
            dataSelectSan,
            imgBtn,
            dataSelectAlbum,
            handleUploadSuccess4,
            onprogress2,
            clear2,
            imgChange,
            imgChangeQuxiao,
            imgChangeBtn,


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
