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
                        <span>是否精选：</span>
                        <el-select v-model="dataContainer.cityTypeT" class="m-2" placeholder="请选择是否精选"
                            style="width: 150px;" @change="handleSearch">
                            <el-option v-for="(item, index) in dataContainer.cityTypenum" :key="index"
                                :label="item.label" :value="item.value" />
                        </el-select>
                    </div>
                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>用户昵称：</span>
                        <el-input v-model="dataContainer.publisherNameT" placeholder="请输入用户昵称"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div> -->
                    <div style="display: inline-block;margin: 5px;">
                        <span>城市:</span>
                        <el-input v-model="dataContainer.cityT" placeholder="请输入城市" @keydown.enter.native="handleSearch"
                            style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>团游标题:</span>
                        <el-input v-model="dataContainer.nameT" placeholder="请输入团游标题"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="clearSearch()">重置</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('travelProducts:add')">新增</el-button>

                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="80" fixed="left">
                    </el-table-column>
                    <el-table-column prop="indentId" label="用户昵称" width="120">
                        <template #default="scope">
                            <div style="color: #4f9dec;cursor: pointer;" v-if="scope.row.publisherName"
                                @click="updates(scope.row.publisherId)">
                                {{ scope.row.publisherName }}
                            </div>
                            <div v-else>-</div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="cityType" label="城市类型" fixed="left">
                        <template #default="scope">
                            <span v-if="scope.row.cityType == 1">国内</span>
                            <span v-if="scope.row.cityType == 2">境外</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="type" label="出境游类型" fixed="left">
                        <template #default="scope">
                            <div v-if="scope.row.cityType == 2">
                                <span v-if="scope.row.type == 1">环游世界</span>
                                <span v-if="scope.row.type == 2">海岛度假</span>
                                <span v-if="scope.row.type == 3">暑期游玩</span>
                            </div>
                            <div v-else>-</div>

                        </template>
                    </el-table-column>

                    <el-table-column prop="city" label="城市">
                    </el-table-column>
                    <el-table-column prop="title" label="团游标题" fixed="left" width="300">
                    </el-table-column>
                    <el-table-column prop="tag" label="团游标签" width="200">
                    </el-table-column>
                    <el-table-column prop="departurePlace" label="出发地" width="150">
                    </el-table-column>
                    <el-table-column prop="assemblyPlace" label="集合地点" width="150">
                    </el-table-column>
                    <el-table-column prop="imgUrl" label="封面图">
                        <template #default="scope">
                            <div v-if="scope.row.imgUrl == null || scope.row.imgUrl == ''">
                                暂无图片
                            </div>
                            <div v-else>
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.imgUrl"
                                            alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.imgUrl" alt="">
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="slideshowImg" label="轮播图" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.slideshowImg == null || scope.row.slideshowImg == ''">
                                暂无图片
                            </div>
                            <div v-else="scope.row.slideshowImg" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                                    v-for="(item, index) in scope.row.slideshowImg.split(',')" :key="index">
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
                    <el-table-column prop="qrCode" label="群二维码">
                        <template #default="scope">
                            <div v-if="scope.row.qrCode == null || scope.row.qrCode == ''">
                                暂无图片
                            </div>
                            <div v-else>
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.qrCode"
                                            alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.qrCode" alt="">
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="detailImg" label="活动详情图" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.detailImg == null || scope.row.detailImg == ''">
                                暂无图片
                            </div>
                            <div v-else="scope.row.detailImg" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                                    v-for="(item, index) in scope.row.detailImg.split(',')" :key="index">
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
                    <el-table-column prop="price" label="价格" width="150">
                    </el-table-column>
                    <el-table-column prop="number" label="成团人数">
                    </el-table-column>
                    <el-table-column prop="repastExpenseDesc" label="餐饮费用说明" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.repastExpenseDesc" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <div
                                            style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                            {{ scope.row.repastExpenseDesc }}
                                        </div>
                                    </template>
                                    <template #default style="width: 420px;">
                                        <div>
                                            {{ scope.row.repastExpenseDesc }}
                                        </div>
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="hotelExpenseDesc" label="住宿费用说明" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.hotelExpenseDesc" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <div
                                            style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                            {{ scope.row.hotelExpenseDesc }}
                                        </div>
                                    </template>
                                    <template #default style="width: 420px;">
                                        <div>
                                            {{ scope.row.hotelExpenseDesc }}
                                        </div>
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="transportationExpenseDesc" label="交通费用说明" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.transportationExpenseDesc" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <div
                                            style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                            {{ scope.row.transportationExpenseDesc }}
                                        </div>
                                    </template>
                                    <template #default style="width: 420px;">
                                        <div>
                                            {{ scope.row.transportationExpenseDesc }}
                                        </div>
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="ticket" label="景点门票说明" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.ticket" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <div
                                            style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                            {{ scope.row.ticket }}
                                        </div>
                                    </template>
                                    <template #default style="width: 420px;">
                                        <div>
                                            {{ scope.row.ticket }}
                                        </div>
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="expenseExclude" label="费用不包含说明" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.expenseExclude" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <div
                                            style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                            {{ scope.row.expenseExclude }}
                                        </div>
                                    </template>
                                    <template #default style="width: 420px;">
                                        <div>
                                            {{ scope.row.expenseExclude }}
                                        </div>
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="note" label="购买须知" width="300">
                        <template #default="scope">
                            <div v-if="scope.row.note" style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <div
                                            style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                            {{ scope.row.note }}
                                        </div>
                                    </template>
                                    <template #default style="width: 420px;">
                                        <div>
                                            {{ scope.row.note }}
                                        </div>
                                    </template>
                                </el-popover>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="choiceness" label="是否精选" fixed="right">
                        <template #default="scope">
                            <div v-if="scope.row.choiceness == 1">是</div>
                            <div v-else>否</div>
                            <el-switch v-model="scope.row.choiceness" class="ml-2" :active-value="1" :inactive-value="2"
                                @click="changeBtnJx(scope.row)"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="status" label="状态" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.status == 1">上架</span>
                            <span v-if="scope.row.status == 2">下架</span>
                            <el-switch v-model="scope.row.status" class="ml-2" :active-value="1" :inactive-value="2"
                                @click="changeBtn(scope.row)"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="170">
                    </el-table-column>
                    <el-table-column label="操作" width="200" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="xqChange(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('travelProducts:updata')">时间管理</el-button>
                            <el-button size="small" type="primary" plain @click="addChangeU(scope.row)"
                                style="margin: 5px;" :disabled="!isAuth('travelProducts:updata')">修改</el-button>
                            <el-button size="small" type="primary" @click="pinglunBtn(scope.row)"
                                style="margin: 5px;">评论列表</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;"
                                :disabled="!isAuth('travelProducts:delete')">删除</el-button>
                            <el-button size="small" type="primary" @click="baomingBtn(scope.row)"
                                style="margin: 5px;">报名列表</el-button>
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
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center
                :close-on-click-modal="false" destroy-on-close @close="dataContainer.dialogFormVisibleU = false">
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">城市类型 ：</span>
                    <el-radio-group v-model="dataContainer.cityType" class="ml-4" @change="cityTypebtn()">
                        <el-radio :label="1">国内</el-radio>
                        <el-radio :label="2">境外</el-radio>
                    </el-radio-group>
                </div>
                <div style="margin-bottom: 10px;" v-if="dataContainer.cityType == 2">
                    <span style="width: 200px;display: inline-block;text-align: right;">出境游类型 ：</span>
                    <el-radio-group v-model="dataContainer.cjyType" class="ml-4">
                        <el-radio :label="1">环游世界</el-radio>
                        <el-radio :label="2">海岛度假</el-radio>
                        <el-radio :label="3">暑期游玩</el-radio>
                    </el-radio-group>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">城市 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.city" type="text"
                        placeholder="请输入城市"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">用户昵称 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.userName" type="text" @click="userbtn()"
                        placeholder="请输入用户昵称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">团游标题 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.title" type="text"
                        placeholder="请输入团游标题"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">团游标签 ：</span>

                    <el-tag v-for="(item, index) in dataContainer.tag" :key="index" class="mx-1" closable
                        :disable-transitions="false" @close="handleClose(index)" style="margin: 3px;">
                        {{ item }}
                    </el-tag>
                    <el-input v-if="dataContainer.inputVisible" v-model="dataContainer.inputValue" class="ml-1 w-20"
                        size="small" @keyup.enter="handleInputConfirm()" @blur="handleInputConfirm()"
                        style="width: 150px;margin: 3px;" />
                    <el-button v-else class="button-new-tag ml-1" size="small" @click="showInput()"
                        style="margin: 3px;">
                        + 添加
                    </el-button>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">出发地 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.departurePlace" type="text"
                        placeholder="请输入出发地"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">集合地点 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.assemblyPlace" type="text"
                        placeholder="请输入集合地点"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">价格 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.price" type="text"
                        placeholder="请输入价格"></el-input>
                </div>

                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">成团人数 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.number" type="text"
                        placeholder="请输入成团人数"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">餐饮费用说明 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.repastExpenseDesc" :rows="2" type="textarea"
                        placeholder="请输入餐饮费用说明"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">住宿费用说明 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.hotelExpenseDesc" :rows="2" type="textarea"
                        placeholder="请输入住宿费用说明"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">交通费用说明 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.transportationExpenseDesc" :rows="2"
                        type="textarea" placeholder="请输入交通费用说明"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">景点门票说明 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.ticket" :rows="2" type="textarea"
                        placeholder="请输入景点门票说明"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">费用不包含说明 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.expenseExclude" :rows="2" type="textarea"
                        placeholder="请输入费用不包含说明"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">购买须知 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.note" :rows="2" type="textarea"
                        placeholder="请输入购买须知"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">状态 ：</span>
                    <el-radio-group v-model="dataContainer.status" class="ml-4">
                        <el-radio :label="1">上架</el-radio>
                        <el-radio :label="2">下架</el-radio>
                    </el-radio-group>
                </div>
                <!-- <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">是否精选 ：</span>
                    <el-radio-group v-model="dataContainer.choiceness" class="ml-4">
                        <el-radio :label="1">是</el-radio>
                        <el-radio :label="2">否</el-radio>
                    </el-radio-group>
                </div> -->

                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">封面图 ：</span>
                    <div style="display: inline-block;">
                        <el-upload class="avatar-uploader" v-model="dataContainer.imgUrl"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                            :on-success="handleAvatarSuccess1">
                            <img v-if="dataContainer.imgUrl" :src="dataContainer.imgUrl" class="avatar"
                                style="width: 148px;height: 148px;" />
                            <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg">
                            </SvgIcon>
                        </el-upload>
                    </div>
                </div>
                <div style="margin-bottom: 10px;display: flex;align-items: center;">
                    <span style="width: 200px;display: inline-block;text-align: right;">轮播图 ：</span>
                    <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
                        <div class="imgs" v-for="(item, index) in dataContainer.slideshowImg" :key="index">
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
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">群二维码 ：</span>
                    <div style="display: inline-block;">
                        <el-upload class="avatar-uploader" v-model="dataContainer.qrCode"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                            :on-success="handleAvatarSuccess2">
                            <img v-if="dataContainer.qrCode" :src="dataContainer.qrCode" class="avatar"
                                style="width: 148px;height: 148px;" />
                            <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg">
                            </SvgIcon>
                        </el-upload>
                    </div>
                </div>

                <div style="margin-bottom: 10px;display: flex;align-items: center;">
                    <span style="width: 200px;display: inline-block;text-align: right;">活动详情图 ：</span>
                    <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
                        <div class="imgs" v-for="(item, index) in dataContainer.detailImg" :key="index">
                            <img width="100%" class="images" height="100%" :src="item" alt="">
                            <span class="dels">
                                <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                                    @click="clear6(index)" />

                            </span>
                        </div>
                        <div class="imgs"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
                            <el-upload action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload"
                                :show-file-list="false" :on-success="handleUploadSuccess6" :on-progress="onprogress5">
                                <el-progress v-if="percentage5 > 0 && percentage5 < 100" type="circle"
                                    :percentage="percentage5"></el-progress>
                                <SvgIcon style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg"></SvgIcon>
                            </el-upload>
                        </div>
                    </div>
                </div>

                <!-- <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">排序 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.sort" type="text"
                        placeholder="请输入排序"></el-input>
                </div> -->
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU = false"
                            style="margin: 10px;">取消</el-button>

                        <el-button type="primary" v-if="dataContainer.titles == '添加基本信息'" @click="StairNoticeToU"
                            style="margin: 10px;">下一步</el-button>
                        <el-button type="primary" v-else @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
            <el-dialog v-model="dataContainer.dialogFormVisible" title="用户列表" width="70%" center>
                <div style="margin:2% 0;display: inline-block;">
                    <span>手机号:</span>
                    <el-input style="width: 150px;" @keydown.enter.native="selectU" clearable placeholder="请输入手机号"
                        v-model="dataContainer.phoneU"></el-input>
                </div>
                <div style="margin:2% 0;display: inline-block;">
                    <span>昵称:</span>
                    <el-input style="width: 150px;" @keydown.enter.native="selectU" clearable placeholder="请输入昵称"
                        v-model="dataContainer.campus"></el-input>
                </div>
                <div style="display: inline-block;">
                    <el-button style="margin-left:15px;" size="small" type="primary" icon="document" @click="selectU">查询
                    </el-button>
                    <el-button style="margin-left:15px;" size="small" type="primary" icon="document" @click="cleansU">重置
                    </el-button>
                </div>
                <el-table :data="dataContainer.userData.records" v-loading="dataContainer.tableDataLoadingU"
                    style="width: 100%">

                    <el-table-column prop="userId" label="编号" width="80">
                    </el-table-column>
                    <el-table-column prop="userName" label="用户昵称" width="120">
                        <template #default="scope">
                            　<span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)"
                                v-text="scope.row.userName"></span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="avatar" label="用户头像" width="100">
                        <template #default="scope">
                            　　<img v-if="scope.row.avatar && scope.row.avatar != ''" :src="scope.row.avatar" width="40"
                                height="40" />
                            <span v-else>暂无图片</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="phone" label="手机号">
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180">
                    </el-table-column>
                    <el-table-column label="操作" prop="id" width="100" fixed='right' align="center">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="userBtns(scope.row)">详情
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit1"
                        :current-page="dataContainer.page1" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.userData.total">
                    </el-pagination>
                </div>
            </el-dialog>
            <el-dialog v-model="dataContainer.dialogFormVisibleXq" title="时间管理" width="80%" center>
                <el-tabs type="border-card" class="demo-tabs">
                    <div style="text-align: right;margin:10px 20px;">
                        <el-button size="small" type="primary" plain @click="dataSelectShop()"
                            :disabled="!isAuth('travelProducts:add')">刷新</el-button>
                        <el-button size="small" type="primary" @click="addChange()"
                            :disabled="!isAuth('travelProducts:add')">添加时间段</el-button>

                    </div>
                    <!-- <el-tab-pane v-for="(item, index) in dataContainer.shopData.records" :key="index">
                        <template #label>
                            <span class="custom-tabs-label">
                                <el-icon>
                                    <calendar />
                                </el-icon>
                                <span>{{ item.date }}</span>
                            </span>
                        </template> -->
                    <el-table :data="dataContainer.shopData.records" style="width: 100%">
                        <el-table-column prop="id" label="编号" width="80">
                        </el-table-column>
                        <el-table-column prop="startTime" label="起始时间">
                        </el-table-column>
                        <el-table-column prop="endTime" label="结束时间">
                        </el-table-column>
                        <!-- <el-table-column prop="detailChart" label="详情图">
                                <template #default="scope">
                                    <div v-if="scope.row.detailChart == null || scope.row.detailChart == ''">
                                        暂无图片
                                    </div>
                                    <div v-else="scope.row.detailChart" style="display:flex;flex-wrap: wrap;">
                                        <el-popover placement="top-start" title="" trigger="hover"
                                            popper-style="width:420px;"
                                            v-for="(item, index) in scope.row.detailChart.split(',')" :key="index">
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
                        <el-table-column prop="status" label="状态" width="180">
                            <template #default="scope">
                                <span v-if="scope.row.status == 1">正常</span>
                                <span v-if="scope.row.status == 2">禁用</span>
                                <span v-if="scope.row.status == 3">成团人数已满</span>
                                <span v-if="scope.row.status == 4">已取消</span>
                            </template>
                        </el-table-column>
                        <el-table-column label="操作" prop="id" width="120" fixed='right' align="center">
                            <template #default="scope">
                                <el-button size="small" type="primary" @click="addChange(scope.row)"
                                    :disabled="!isAuth('travelProducts:add')">修改时间段</el-button>
                                <el-button size="small" type="danger" @click="handleDeleteSjd(scope.row)"
                                    style="margin: 5px;" :disabled="!isAuth('travelProducts:delete')">删除时间段</el-button>
                                <el-button size="small" type="primary" @click="addChangeSjd(scope.row.id)"
                                    :disabled="!isAuth('travelProducts:add')">添加行程</el-button>
                                <el-button size="small" type="primary" @click="travelTimeBtns(scope.row)">行程详情
                                </el-button>

                            </template>
                        </el-table-column>
                    </el-table>
                    <!-- </el-tab-pane> -->

                </el-tabs>
            </el-dialog>
            <el-dialog v-model="dataContainer.dialogFormVisibleXqTJ" title="行程详情" width="75%" center
                style="max-height: 700px;overflow: auto;">
                <div v-if="dataContainer.travelJourneyList && dataContainer.travelJourneyList.length > 0">
                    <div v-for="(item, index) in dataContainer.travelJourneyList" :key="index">
                        <h2>{{ item.journey }}</h2>
                        <span>
                            <el-button size="small" type="primary" @click="addChangeSjd(dataContainer.id, item)"
                                :disabled="!isAuth('travelProducts:add')">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDeleteXc(item)" style="margin: 5px;"
                                :disabled="!isAuth('travelProducts:delete')">删除</el-button>
                        </span>
                        <p>{{ item.scenicSpot }}</p>
                        <div v-if="item.scenicSpotImg">
                            <span v-for="(ite, ind) in item.scenicSpotImg.split(',')" :key="ind">
                                <img width="90%" class="images" style="display: inline-block;padding: 20px;" :src="ite"
                                    alt="">
                            </span>
                        </div>
                        <el-timeline style="margin: 20px;">
                            <el-timeline-item timestamp="上午" placement="top" :hollow="true" type="primary">
                                <el-card>
                                    <h3>{{ item.forenoon }}</h3>
                                    <div v-if="item.forenoonImg">
                                        <span v-for="(ite, ind) in item.forenoonImg.split(',')" :key="ind">
                                            <img width="45%" class="images" height="45%" :src="ite" alt=""
                                                style="display: inline-block;margin: 5px;">
                                        </span>
                                    </div>
                                </el-card>
                            </el-timeline-item>
                            <el-timeline-item timestamp="下午" placement="top" :hollow="true" type="primary">
                                <el-card>
                                    <h3>{{ item.afternoon }}</h3>
                                    <div v-if="item.afternoonImg">
                                        <span v-for="(ite, ind) in item.afternoonImg.split(',')" :key="ind">
                                            <img width="45%" class="images" height="45%" :src="ite"
                                                style="display: inline-block;margin: 5px;" alt="">
                                        </span>
                                    </div>
                                </el-card>
                            </el-timeline-item>
                            <el-timeline-item timestamp="tips" placement="top" :hollow="true" type="primary">
                                <el-card>
                                    <div>{{ item.tips }}</div>
                                </el-card>
                            </el-timeline-item>
                            <el-timeline-item timestamp="餐饮" placement="top" :hollow="true" type="primary">
                                <el-card>
                                    <div>{{ item.repast }}</div>
                                </el-card>
                            </el-timeline-item>
                            <el-timeline-item timestamp="住宿" placement="top" :hollow="true" type="primary">
                                <el-card>
                                    <div>{{ item.hotel }}</div>
                                </el-card>
                            </el-timeline-item>
                            <el-timeline-item timestamp="交通" placement="top" :hollow="true" type="primary">
                                <el-card>
                                    <div>{{ item.transportation }}</div>
                                </el-card>
                            </el-timeline-item>
                        </el-timeline>
                    </div>
                </div>
                <div v-else>暂无行程</div>
            </el-dialog>
            <!-- 评论列表 -->
            <el-dialog v-model="dataContainer.dialogFormVisiblePl" title="评论列表" width="80%" center>
                <el-table :data="dataContainer.tableDataPl" v-loading="dataContainer.tableDataLoadingU"
                    style="width: 100%">
                    <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                    <el-table-column prop="userName" label="评论用户" width="160">
                        <template #default="scope">
                            <span v-if="scope.row.userEntity" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.userId)">
                                {{ scope.row.userEntity ? scope.row.userEntity.userName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="avatar" label="用户图头" width="100">
                        <template #default="scope">
                            <img v-if="scope.row.userEntity && scope.row.userEntity.avatar"
                                :src="scope.row.userEntity.avatar" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="content" label="评论内容"></el-table-column>
                    <el-table-column prop="contentImgList" label="图片" width="300">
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
                    </el-table-column>
                    <el-table-column prop="createTime" label="评论时间" width="180"></el-table-column>
                </el-table>
            </el-dialog>
            <!-- 报名列表 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleBm" title="报名列表" width="80%" center>
                <div style="margin: 5px;">
                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>报名用户：</span>
                        <el-input v-model="dataContainer.nickNameT" placeholder="请输入报名用户"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>电话:</span>
                        <el-input v-model="dataContainer.phoneT" placeholder="请输入电话"
                            @keydown.enter.native="handleSearch" style="width: 150px;" />
                    </div> -->
                    <div style="display: inline-block;margin: 5px;">
                        <span>订单号:</span>
                        <el-input v-model="dataContainer.orderNumT" placeholder="请输入订单号"
                            @keydown.enter.native="handleSearchBm" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>状态：</span>
                        <el-select v-model="dataContainer.orderStatusT" class="m-2" placeholder="请选择状态"
                            style="width: 150px;" @change="handleSearchBm">
                            <el-option v-for="(item, index) in dataContainer.statesnumBm" :key="index"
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
                    <el-button size="small" type="primary" plain @click="handleSearchBm()">刷新</el-button>
                    <el-button size="small" type="primary" plain @click="clearSearchBm()">重置</el-button>
                    <el-button size="small" type="warning" @click="daochuChange()">导出Excel</el-button>
                </div>
                <div style="color: orange;"> * 导出订单提示：导出订单前请进行时间或者状态等筛选，否则导出订单量过多易出现卡顿或系统崩溃</div>
                <el-table :data="dataContainer.tableDataBm.records" v-loading="dataContainer.tableDataLoadingU">
                    <el-table-column prop="applyInfos.applyId" label="编号" width="80" fixed="left">
                        <template #default="scope">
                            {{ scope.$index + 1 }}
                        </template>
                    </el-table-column>
                    <el-table-column prop="consignee" label="预定人用户" fixed="left">
                        <template #default="scope">
                            <span v-if="scope.row.consignee" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.applyInfos.userId)">
                                {{ scope.row.consignee ? scope.row.consignee : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="mobile" label="预定人电话">
                    </el-table-column>
                    <el-table-column prop="orderNum" label="订单号">
                    </el-table-column>
                    <el-table-column prop="amount" label="报名金额">
                    </el-table-column>
                    <el-table-column prop="orderNum" label="报名的时间段" width="200">
                        <template #default="scope">
                            {{ scope.row.startTime }} -- {{ scope.row.endTime }}
                        </template>
                    </el-table-column>
                    <el-table-column prop="orderNum" label="报名的用户信息">
                        <template #default="scope">
                            <el-button size="small" type="primary"
                                @click="bmyhSearchBm(scope.row.applyInfos)">查看</el-button>

                        </template>
                    </el-table-column>
                    <!-- <el-table-column prop="createTime" label="报名时间" width="170">
                        <template #default="scope">
                            {{ scope.row.applyInfos ? scope.row.applyInfos.createTime : '-' }}
                        </template>
                    </el-table-column> -->
                    <el-table-column prop="orderStatus" label="状态" width="170" fixed="right">
                        <template #default="scope">
                            <div v-if="scope.row.orderStatus == 1">待付款</div>
                            <div v-if="scope.row.orderStatus == 2">已付款</div>
                            <div v-if="scope.row.orderStatus == 3">已发货</div>
                            <div v-if="scope.row.orderStatus == 4">已收货</div>
                            <div v-if="scope.row.orderStatus == 5">已取消</div>
                            <div v-if="scope.row.orderStatus == 6">退款中</div>
                            <div v-if="scope.row.orderStatus == 7">已退款</div>
                            <div v-if="scope.row.orderStatus == 8">拒绝退款</div>
                            <div v-if="scope.row.orderStatus == 9">拼团中</div>
                            <div v-if="scope.row.orderStatus == 10">已评价</div>
                            <div v-if="scope.row.orderStatus == 11">已核销</div>
                            <div v-if="scope.row.orderStatus == 12">超时未支付</div>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChangeBm" @current-change="handleCurrentChangeBm"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit1"
                        :current-page="dataContainer.page1" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataBm.total">
                    </el-pagination>
                </div>
            </el-dialog>
            <el-dialog v-model="dataContainer.dialogFormVisibleBmyh" title="报名用户" width="80%" center>

                <el-table :data="dataContainer.applyInfos">
                    <el-table-column prop="applyId" label="编号" width="80" fixed="left">
                    </el-table-column>
                    <el-table-column prop="userName" label="报名用户" fixed="left">
                        <template #default="scope">
                            <span v-if="scope.row.consignee" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.userId)">
                                {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="phone" label="电话">
                    </el-table-column>
                    <el-table-column prop="orderNum" label="订单号">
                    </el-table-column>
                    <el-table-column prop="amount" label="报名金额">
                    </el-table-column>
                    <el-table-column prop="orderNum" label="时间段" width="200">
                        <template #default="scope">
                            {{ scope.row.startTime }} -- {{ scope.row.endTime }}
                        </template>
                    </el-table-column>

                    <el-table-column prop="createTime" label="报名时间" width="170">
                    </el-table-column>
                    <el-table-column prop="orderStatus" label="状态" width="170" fixed="right">
                        <template #default="scope">
                            <div v-if="scope.row.orderStatus == 1">待付款</div>
                            <div v-if="scope.row.orderStatus == 2">已付款</div>
                            <div v-if="scope.row.orderStatus == 3">已发货</div>
                            <div v-if="scope.row.orderStatus == 4">已收货</div>
                            <div v-if="scope.row.orderStatus == 5">已取消</div>
                            <div v-if="scope.row.orderStatus == 6">退款中</div>
                            <div v-if="scope.row.orderStatus == 7">已退款</div>
                            <div v-if="scope.row.orderStatus == 8">拒绝退款</div>
                            <div v-if="scope.row.orderStatus == 9">拼团中</div>
                            <div v-if="scope.row.orderStatus == 10">已评价</div>
                            <div v-if="scope.row.orderStatus == 11">已核销</div>
                            <div v-if="scope.row.orderStatus == 12">超时未支付</div>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChangeBm" @current-change="handleCurrentChangeBm"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit1"
                        :current-page="dataContainer.page1" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataBm.total">
                    </el-pagination>
                </div>
            </el-dialog>
            <!-- 添加/修改 行程 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleSjd" :title="dataContainer.titles2" width="80%" center
                :close-on-click-modal="false" destroy-on-close @close="dataContainer.dialogFormVisibleSjd = false">
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">行程 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.journey" type="text"
                        placeholder="请输入行程"></el-input>
                </div>

                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">行程景点 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.scenicSpot" type="text"
                        placeholder="请输入行程景点"></el-input>
                </div>
                <div style="margin-bottom: 10px;display: flex;align-items: center;">
                    <span style="width: 200px;display: inline-block;text-align: right;">行程景点图片 ：</span>
                    <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
                        <div class="imgs" v-for="(item, index) in dataContainer.scenicSpotImg" :key="index">
                            <img width="100%" class="images" height="100%" :src="item" alt="">
                            <span class="dels">
                                <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                                    @click="clear1(index)" />

                            </span>
                        </div>
                        <div class="imgs"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
                            <el-upload action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload"
                                :show-file-list="false" :on-success="handleUploadSuccess1" :on-progress="onprogress1">
                                <el-progress v-if="percentage1 > 0 && percentage1 < 100" type="circle"
                                    :percentage="percentage2"></el-progress>
                                <SvgIcon style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg"></SvgIcon>
                            </el-upload>
                        </div>
                    </div>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">上午行程 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.forenoon" type="text"
                        placeholder="请输入上午行程"></el-input>
                </div>
                <div style="margin-bottom: 10px;display: flex;align-items: center;">
                    <span style="width: 200px;display: inline-block;text-align: right;">上午行程图片 ：</span>
                    <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
                        <div class="imgs" v-for="(item, index) in dataContainer.forenoonImg" :key="index">
                            <img width="100%" class="images" height="100%" :src="item" alt="">
                            <span class="dels">
                                <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                                    @click="clear3(index)" />

                            </span>
                        </div>
                        <div class="imgs"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
                            <el-upload action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload"
                                :show-file-list="false" :on-success="handleUploadSuccess3" :on-progress="onprogress3">
                                <el-progress v-if="percentage3 > 0 && percentage3 < 100" type="circle"
                                    :percentage="percentage3"></el-progress>
                                <SvgIcon style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg"></SvgIcon>
                            </el-upload>
                        </div>
                    </div>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">下午行程 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.afternoon" type="text"
                        placeholder="请输入下午行程"></el-input>
                </div>
                <div style="margin-bottom: 10px;display: flex;align-items: center;">
                    <span style="width: 200px;display: inline-block;text-align: right;">下午行程图片 ：</span>
                    <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
                        <div class="imgs" v-for="(item, index) in dataContainer.afternoonImg" :key="index">
                            <img width="100%" class="images" height="100%" :src="item" alt="">
                            <span class="dels">
                                <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                                    @click="clear5(index)" />

                            </span>
                        </div>
                        <div class="imgs"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
                            <el-upload action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload"
                                :show-file-list="false" :on-success="handleUploadSuccess5" :on-progress="onprogress5">
                                <el-progress v-if="percentage5 > 0 && percentage5 < 100" type="circle"
                                    :percentage="percentage5"></el-progress>
                                <SvgIcon style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg"></SvgIcon>
                            </el-upload>
                        </div>
                    </div>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">小提示 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.tips" :rows="2" type="textarea"
                        placeholder="请输入小提示"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">住宿 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.hotel" :rows="2" type="textarea"
                        placeholder="请输入住宿"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">餐饮 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.repast" :rows="2" type="textarea"
                        placeholder="请输入餐饮"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">交通 ：</span>
                    <el-input style="width:50%;" v-model="dataContainer.transportation" :rows="2" type="textarea"
                        placeholder="请输入交通"></el-input>
                </div>

                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleSjd = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToSjd" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
            <!-- 添加/修改 行程 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleSj" :title="dataContainer.titles1" width="80%" center
                :close-on-click-modal="false" destroy-on-close @close="dataContainer.dialogFormVisibleSj = false">
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">起始时间 ：</span>
                    <el-date-picker v-model="dataContainer.startTime" type="datetime" placeholder="选择时间"
                        format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />
                </div>

                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">结束时间 ：</span>
                    <el-date-picker v-model="dataContainer.endTime" type="datetime" placeholder="选择时间"
                        format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" />

                </div>
                <!-- <div style="margin-bottom: 10px;display: flex;align-items: center;">
                    <span style="width: 200px;display: inline-block;text-align: right;">详情图 ：</span>
                    <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
                        <div class="imgs" v-for="(item, index) in dataContainer.scenicSpotImg" :key="index">
                            <img width="100%" class="images" height="100%" :src="item" alt="">
                            <span class="dels">
                                <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                                    @click="clear1(index)" />

                            </span>
                        </div>
                        <div class="imgs"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
                            <el-upload action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload"
                                :show-file-list="false" :on-success="handleUploadSuccess1" :on-progress="onprogress1">
                                <el-progress v-if="percentage1 > 0 && percentage1 < 100" type="circle"
                                    :percentage="percentage2"></el-progress>
                                <SvgIcon style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg"></SvgIcon>
                            </el-upload>
                        </div>
                    </div>
                </div> -->


                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleSj = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" v-if="dataContainer.titles1 == '添加时间配置'" @click="StairNoticeToSj"
                            style="margin: 10px;">下一步</el-button>
                        <el-button type="primary" v-else @click="StairNoticeToSj" style="margin: 10px;">确认</el-button>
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
            nameT: '', //商品名称
            statusT: '', //商品状态(默认0正常 1下架)
            goodPickT: '', //是否精选好物 0是 1不是
            specialOfferT: '', //是否特价商品 0是 1不是
            typeIdT: '', //商品类型id
            sceneIdT: '', //送礼场景id
            targetIdT: '', //送礼对象id
            startBudgetT: '', //预算起始金额
            endBudgetT: '', //预算截止金额
            publisherNameT: '',
            cityT: '',
            cityTypeT: '',



            classify: '',
            dialogFormVisibleU: false,
            titles: '添加',
            titles1: '',
            titles2: '',
            routeUrl: '',
            statesnum: [{
                value: '',
                label: '全部'
            },
            // {
            //     value: 0,
            //     label: '待审核'
            // }, 
            {
                value: 1,
                label: '上架'
            }, {
                value: 2,
                label: '下架'
            }
            ],
            cityTypenum: [
                {
                    value: '',
                    label: '全部'
                },
                {
                    value: 1,
                    label: '是'
                }, {
                    value: 2,
                    label: '否'
                }
            ],
            statesnumBm: [{
                value: '',
                label: '全部'
            },
            {
                value: 1,
                label: '待付款'
            }, {
                value: 2,
                label: '已付款'
            }, {
                value: 3,
                label: '已发货'
            }, {
                value: 4,
                label: '已收货'
            }, {
                value: 5,
                label: '已取消'
            }, {
                value: 6,
                label: '退款中'
            }, {
                value: 7,
                label: '已退款'
            }, {
                value: 8,
                label: '拒绝退款'
            }, {
                value: 9,
                label: '拼团中'
            }, {
                value: 10,
                label: '已评价'
            }, {
                value: 11,
                label: '已核销'
            }, {
                value: 12,
                label: '超时未支付'
            },
            ],

            nickNameT: '',
            phoneT: '',
            orderNumT: '',
            orderStatusT: '',

            dialogFormVisibleSh: false,
            id: '',
            cityType: 1, //城市类型 1国内 2境外
            cjyType: '',//出境游类型1 环游世界 2 海岛度假 3 暑期游玩
            city: "", //城市
            title: "", //团游标题
            tag: [], //团游标签，支持多个，以逗号分隔
            departurePlace: "", //出发地
            assemblyPlace: "", //集合地点
            imgUrl: "", //封面图
            qrCode: '',
            slideshowImg: [], //轮播图，多个，以逗号分隔
            detailImg: [],
            price: 1, //价格
            status: 1, //状态 1正常 2禁用
            number: 1, //成团人数
            repastExpenseDesc: "", //餐饮费用说明
            hotelExpenseDesc: "", //住宿费用说明
            transportationExpenseDesc: "", //交通费用说明
            ticket: "", //景点门票说明
            expenseExclude: "", //费用不包含说明
            note: "", //购买须知
            publisherId: 1, //发布者id
            userName: '',
            percentage2: 0,
            percentage5: 0,
            inputVisible: false,
            inputValue: '',
            page1: 1,
            limit1: 10,
            campus: '',
            phoneU: '',
            laundryIdU: '',
            dialogFormVisible: false,
            tableDataLoadingU: false,
            userData: {},
            shopData: {},
            dialogFormVisibleXq: false,
            travelJourneyList: [],
            dialogFormVisibleXqTJ: false,
            tableDataPl: [],
            tableDataBm: {},
            id: '',
            status: '',
            dialogFormVisiblePl: false,
            dialogFormVisibleBm: false,
            startTime: '',
            endTime: '',
            applyInfos: [],
            dialogFormVisibleBmyh: false,
            // 行程
            dialogFormVisibleSjd: false,
            timePeriodId: 1, //时间段id
            journey: "", //行程
            scenicSpot: "", //行程景点
            scenicSpotImg: [], //行程景点图片，支持多个，以逗号分隔
            forenoon: "", //上午行程
            forenoonImg: [], //上午行程图片，支持多个，以逗号分隔
            afternoon: "", //下午行程
            afternoonImg: [], //下午行程图片，支持多个，以逗号分隔
            tips: "", //小提示
            repast: "", //餐饮
            hotel: "", //住宿
            transportation: "", //交通
            percentage1: 0,
            percentage3: 0,
            percentage5: 0,
            // 时间段
            dialogFormVisibleSj: false,
            baseInfoId: '',
            choiceness: 1,

            indexTypes: 1,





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
        function clearSearch() {
            dataContainer.page = 1
            dataContainer.nameT = ''
            dataContainer.statusT = ''
            dataContainer.publisherNameT = ''
            dataContainer.cityTypeT = ''
            dataContainer.cityT = ''
            dataSelect();
        }

        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.post('admin/baseInfo/page?page=' + dataContainer.page + '&limit=' + dataContainer.limit, {
                // params: {
                // page: dataContainer.page,
                // limit: dataContainer.limit,
                title: dataContainer.nameT,
                status: dataContainer.statusT,
                publisherName: dataContainer.publisherNameT,
                // cityType: dataContainer.cityTypeT,
                // typeId: dataContainer.typeIdT,
                // sceneId: dataContainer.sceneIdT,
                // targetId: dataContainer.targetIdT,
                // startBudget: dataContainer.startBudgetT,
                // endBudget: dataContainer.endBudgetT,
                city: dataContainer.cityT,
                tag: '',
                choiceness: dataContainer.cityTypeT,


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

                dataContainer.titles = '修改基本信息'
                dataContainer.id = row.id
                dataContainer.cityType = row.cityType
                dataContainer.cjyType = row.type
                dataContainer.city = row.city
                dataContainer.title = row.title

                if (row.tag) {
                    dataContainer.tag = row.tag.split(',')
                } else {
                    dataContainer.tag = []
                }
                dataContainer.departurePlace = row.departurePlace
                dataContainer.assemblyPlace = row.assemblyPlace
                dataContainer.imgUrl = row.imgUrl
                dataContainer.qrCode = row.qrCode
                if (row.slideshowImg) {
                    dataContainer.slideshowImg = row.slideshowImg.split(',')
                } else {
                    dataContainer.slideshowImg = []
                }
                if (row.detailImg) {
                    dataContainer.detailImg = row.detailImg.split(',')
                } else {
                    dataContainer.detailImg = []
                }


                dataContainer.price = row.price
                dataContainer.status = row.status
                if (row.choiceness) {
                    dataContainer.choiceness = row.choiceness
                } else {
                    dataContainer.choiceness = 2
                }

                dataContainer.number = row.number
                dataContainer.repastExpenseDesc = row.repastExpenseDesc
                dataContainer.hotelExpenseDesc = row.hotelExpenseDesc
                dataContainer.transportationExpenseDesc = row.transportationExpenseDesc
                dataContainer.ticket = row.ticket
                dataContainer.expenseExclude = row.expenseExclude
                dataContainer.note = row.note
                dataContainer.publisherId = row.publisherId
                dataContainer.userName = row.publisherName


                if (row.img) {
                    dataContainer.img = row.img
                } else {
                    dataContainer.img = ''
                }

                dataContainer.name = row.name
                // dataContainer.sort = row.sort
            } else {
                dataContainer.indexTypes = 1
                dataContainer.titles = '添加基本信息'
                dataContainer.id = ''
                dataContainer.cityType = 1
                dataContainer.cjyType = ''
                dataContainer.city = ''
                dataContainer.title = ''
                dataContainer.tag = []
                dataContainer.departurePlace = ''
                dataContainer.assemblyPlace = ''
                dataContainer.imgUrl = ''
                dataContainer.qrCode = ''
                dataContainer.slideshowImg = []
                dataContainer.detailImg = []
                dataContainer.price = ''
                dataContainer.status = 1
                dataContainer.choiceness = 1
                dataContainer.number = ''
                dataContainer.repastExpenseDesc = ''
                dataContainer.hotelExpenseDesc = ''
                dataContainer.transportationExpenseDesc = ''
                dataContainer.ticket = ''
                dataContainer.expenseExclude = ''
                dataContainer.note = ''
                dataContainer.publisherId = ''
                dataContainer.userName = ''


            }
            dataContainer.dialogFormVisibleU = true

        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imgUrl = file.data.path
        }
        function handleAvatarSuccess2(file, fileList) {
            dataContainer.qrCode = file.data.path
        }

        function StairNoticeToU() {

            if (dataContainer.publisherId === '') {
                ElNotification({
                    title: '提示',
                    message: '请选择用户',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.city === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入城市',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.title === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入团游标题',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.departurePlace === '') {
                ElNotification({
                    title: '提示',
                    message: '请输出发地',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.assemblyPlace === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入集合地点',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.price === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入价格',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.number === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入成团人数',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.repastExpenseDesc === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入餐饮费用说明',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.hotelExpenseDesc === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入住宿费用说明',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.transportationExpenseDesc === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入交通费用说明',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.ticket === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入景点门票说明',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.expenseExclude === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入费用不包含说明',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.note === '') {
                ElNotification({
                    title: '提示',
                    message: '请输入购买须知',
                    type: 'warning',
                })
                return
            }

            if (dataContainer.imgUrl == '') {
                ElNotification({
                    title: '提示',
                    message: '请上传封面图',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.slideshowImg.length == 0) {
                ElNotification({
                    title: '提示',
                    message: '请上传轮播图',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.qrCode == '' || dataContainer.qrCode == null) {
                ElNotification({
                    title: '提示',
                    message: '请上传群二维码',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.detailImg.length == 0) {
                ElNotification({
                    title: '提示',
                    message: '请上传活动详情图',
                    type: 'warning',
                })
                return
            }


            if (dataContainer.titles == '添加基本信息') {
                dataContainer.routeUrl = 'admin/baseInfo/adminSave'
            } else {
                dataContainer.routeUrl = 'admin/baseInfo/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                cityType: dataContainer.cityType,
                type: dataContainer.cjyType,
                title: dataContainer.title,
                tag: dataContainer.tag.toString(),
                departurePlace: dataContainer.departurePlace,
                assemblyPlace: dataContainer.assemblyPlace,
                imgUrl: dataContainer.imgUrl,
                slideshowImg: dataContainer.slideshowImg.toString(),
                detailImg: dataContainer.detailImg.toString(),
                price: dataContainer.price,
                status: dataContainer.status,
                number: dataContainer.number,
                repastExpenseDesc: dataContainer.repastExpenseDesc,
                hotelExpenseDesc: dataContainer.hotelExpenseDesc,
                transportationExpenseDesc: dataContainer.transportationExpenseDesc,
                ticket: dataContainer.ticket,
                expenseExclude: dataContainer.expenseExclude,
                note: dataContainer.note,
                publisherId: dataContainer.publisherId,
                city: dataContainer.city,
                choiceness: dataContainer.choiceness,
                qrCode: dataContainer.qrCode,
            }, {
            }).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {


                        }
                    })
                    if (dataContainer.titles == '添加基本信息') {
                        dataContainer.baseInfoId = res.data.id
                        dataContainer.titles1 = '添加时间配置'
                        dataContainer.id = ''
                        dataContainer.startTime = ''
                        dataContainer.endTime = ''
                        dataContainer.status = 1
                        dataContainer.scenicSpotImg = []
                        dataContainer.dialogFormVisibleSj = true
                        dataSelect()

                    } else {
                        dataContainer.dialogFormVisibleU = false
                        dataSelect()
                    }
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
                http.get('admin/baseInfo/delete', {
                    params: {
                        baseInfoId: data.id
                    }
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
        function handleUploadSuccess4(file, fileList) {
            dataContainer.slideshowImg.push(file.data.path)
        }
        function onprogress2(event, file, fileList) {
            console.log('event, file, fileList', parseInt(event.percent))
            dataContainer.percentage2 = parseInt(event.percent)
        }
        function clear2(index) {
            dataContainer.slideshowImg.splice(index, 1);
        }
        function handleUploadSuccess6(file, fileList) {
            dataContainer.detailImg.push(file.data.path)
        }
        function onprogress5(event, file, fileList) {
            console.log('event, file, fileList', parseInt(event.percent))
            dataContainer.percentage5 = parseInt(event.percent)
        }
        function clear6(index) {
            dataContainer.detailImg.splice(index, 1);
        }

        function handleClose(index) {
            dataContainer.tag.splice(index, 1);
        }
        function handleInputConfirm() {
            dataContainer.tag.push(dataContainer.inputValue)
            dataContainer.inputVisible = false
            dataContainer.inputValue = ''
        }
        function showInput() {
            dataContainer.inputVisible = true
            dataContainer.inputValue = ''
        }

        function userbtn() {

            dataContainer.page1 = 1
            dataContainer.campus = ''
            dataContainer.phoneU = ''
            dataContainer.laundryIdU = ''
            dataContainer.dialogFormVisible = true
            dataSelectUser()
        }
        // 获取数据列表
        function dataSelectUser() {
            dataContainer.tableDataLoadingU = true
            http.post('admin/user/list', {
                // params: {
                page: dataContainer.page1,
                limit: dataContainer.limit1,
                username: dataContainer.campus,
                phone: dataContainer.phoneU,

                // }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoadingU = false;
                let returnData = res.data
                dataContainer.userData = returnData
            })


        }
        // 查询
        function selectU() {
            dataContainer.page1 = 1
            dataSelectUser()
        }
        // 重置
        function cleansU() {
            dataContainer.page1 = 1
            dataContainer.campus = ''
            dataContainer.phoneU = ''
            dataContainer.laundryIdU = ''
            dataSelectUser()
        }
        function handleSizeChange1(val) {
            dataContainer.limit1 = val
            dataSelectUser()
        }
        function handleCurrentChange1(val) {
            dataContainer.page1 = val
            dataSelectUser()
        }
        // 确认选择
        function userBtns(row) {
            dataContainer.publisherId = row.userId
            dataContainer.userName = row.userName
            dataContainer.dialogFormVisible = false
        }
        // 时间管理 按钮
        function xqChange(row) {
            dataContainer.baseInfoId = row.id
            dataContainer.id = row.id
            dataSelectShop()
            dataContainer.dialogFormVisibleXq = true

        }
        //  商品 时间段列表
        function dataSelectShop() {
            dataContainer.tableDataLoadingU = true
            http.post('admin/timePeriod/page', {
                // params: {
                baseInfoId: dataContainer.baseInfoId,
                page: 1,
                limit: 10

                // }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoadingU = false;
                let returnData = res.data
                dataContainer.shopData = returnData
            })
        }
        // 时间段详情 按钮
        function travelTimeBtns(row) {
            dataContainer.timePeriodId = row.id
            dataSelectShopXq()
            dataContainer.dialogFormVisibleXqTJ = true


        }
        //  行程详情 列表
        function dataSelectShopXq() {
            dataContainer.tableDataLoadingU = true
            http.post('admin/journey/page', {
                // params: {
                timePeriodId: dataContainer.timePeriodId,
                page: 1,
                limit: 10

                // }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoadingU = false;
                let returnData = res.data
                dataContainer.travelJourneyList = returnData.records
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

        /** 评论用户 弹框 */
        function pinglunBtn(row) {
            dataContainer.id = row.id
            dataContainer.status = ''
            dataContainer.tableDataPl = row.imPostsCommentDataList
            pinglunChange()
            dataContainer.dialogFormVisiblePl = true
        }
        function pinglunChange() {
            http.get('admin/comment/commentList', {
                params: {
                    page: 1,
                    limit: 50,
                    targetType: 2,
                    status: dataContainer.status,
                    targetId: dataContainer.id,
                }

            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    dataContainer.tableDataPl = res.data.records
                } else {
                    messageError(res.msg);
                }
            })
        }
        // 报名弹框
        function baomingBtn(row) {
            dataContainer.id = row.id
            dataContainer.status = ''
            baomingChange()
            dataContainer.dialogFormVisibleBm = true
        }
        function baomingChange() {
            dataContainer.tableDataLoadingU = true
            http.post('/admin/baseInfo/applyList', {
                // params: {
                page: dataContainer.page1,
                limit: dataContainer.limit1,
                timePeriodId: '',
                orderStatus: dataContainer.orderStatusT,
                baseInfoId: dataContainer.id,
                orderNum: dataContainer.orderNumT,
                consignee: dataContainer.nickNameT,
                mobile: dataContainer.phoneT,
                startTime: dataContainer.startTime,
                endTime: dataContainer.endTime,

                // }

            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoadingU = false
                if (res.code == 0) {
                    dataContainer.tableDataBm = res.data
                } else {
                    messageError(res.msg);
                }
            })
        }
        function handleSizeChangeBm(val) {
            dataContainer.limit1 = val
            baomingChange()
        }
        function handleCurrentChangeBm(val) {
            dataContainer.page1 = val
            baomingChange()
        }
        /**
        * 搜索
        */
        function handleSearchBm() {
            dataContainer.page1 = 1
            baomingChange();
        }
        // 重置
        function clearSearchBm() {
            dataContainer.page1 = 1
            dataContainer.nickNameT = ''
            dataContainer.phoneT = ''
            dataContainer.orderNumT = ''
            dataContainer.orderStatusT = ''
            dataContainer.startTime = ''
            dataContainer.endTime = ''
            baomingChange();
        }
        // 导出
        function daochuChange() {
            http.post('/admin/baseInfo/exportApplyList', {
                // params: {
                // page: dataContainer.page1,
                // limit: dataContainer.limit1,
                timePeriodId: '',
                orderStatus: dataContainer.orderStatusT,
                baseInfoId: dataContainer.id,
                orderNum: dataContainer.orderNumT,
                consignee: dataContainer.nickNameT,
                mobile: dataContainer.phoneT,
                startTime: dataContainer.startTime,
                endTime: dataContainer.endTime,
                // }

            }, {}).then((res) => {
                if (res.code == 0) {
                    console.log(res)
                    // location.href = res.date.path
                    window.open(res.data.path, '_blank');
                }
            })
        }
        // 查看报名用户信息
        function bmyhSearchBm(row) {
            dataContainer.applyInfos = row
            dataContainer.dialogFormVisibleBmyh = true
        }
        // 添加、修改 行程 弹框
        function addChangeSjd(id, row) {
            if (row) {
                dataContainer.titles2 = '修改行程'
                dataContainer.id = row.id
                dataContainer.journey = row.journey //行程
                dataContainer.scenicSpot = row.scenicSpot //行程景点
                if (row.scenicSpotImg) {
                    dataContainer.scenicSpotImg = row.scenicSpotImg.split(',')
                } else {
                    dataContainer.scenicSpotImg = []
                }
                dataContainer.forenoon = row.forenoon //上午行程
                if (row.forenoonImg) {
                    dataContainer.forenoonImg = row.forenoonImg.split(',')
                } else {
                    dataContainer.forenoonImg = []
                }
                dataContainer.afternoon = row.afternoon //下午行程
                if (row.afternoonImg) {
                    dataContainer.afternoonImg = row.afternoonImg.split(',')
                } else {
                    dataContainer.afternoonImg = []
                }
                dataContainer.tips = row.tips //小提示
                dataContainer.repast = row.repast, //餐饮
                    dataContainer.hotel = row.hotel //住宿
                dataContainer.transportation = row.transportation //交通

            } else {
                dataContainer.indexTypes = 3
                dataContainer.titles2 = '添加行程'
                dataContainer.id = '' //时间段id
                dataContainer.journey = ''//行程
                dataContainer.scenicSpot = '' //行程景点
                dataContainer.scenicSpotImg = []//行程景点图片，支持多个，以逗号分隔
                dataContainer.forenoon = '' //上午行程
                dataContainer.forenoonImg = [] //上午行程图片，支持多个，以逗号分隔
                dataContainer.afternoon = '' //下午行程
                dataContainer.afternoonImg = [] //下午行程图片，支持多个，以逗号分隔
                dataContainer.tips = '' //小提示
                dataContainer.repast = '' //餐饮
                dataContainer.hotel = '' //住宿
                dataContainer.transportation = ''//交通
            }
            dataContainer.percentage1 = 0
            dataContainer.percentage3 = 0
            dataContainer.percentage5 = 0
            dataContainer.dialogFormVisibleSjd = true

        }
        function StairNoticeToSjd() {
            if (dataContainer.journey === '') {
                ElNotification({
                    title: '提示',
                    message: '行程不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.scenicSpot === '') {
                ElNotification({
                    title: '提示',
                    message: '行程景点不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.scenicSpotImg.length == 0) {
                ElNotification({
                    title: '提示',
                    message: '行程景点图片不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.forenoon === '') {
                ElNotification({
                    title: '提示',
                    message: '上午行程不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.forenoonImg.length == 0) {
                ElNotification({
                    title: '提示',
                    message: '上午行程图片不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.afternoon === '') {
                ElNotification({
                    title: '提示',
                    message: '下午行程不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.afternoonImg.length == 0) {
                ElNotification({
                    title: '提示',
                    message: '下午行程图片不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.tips === '') {
                ElNotification({
                    title: '提示',
                    message: '小提示不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.repast === '') {
                ElNotification({
                    title: '提示',
                    message: '餐饮不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.hotel === '') {
                ElNotification({
                    title: '提示',
                    message: '住宿不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.transportation === '') {
                ElNotification({
                    title: '提示',
                    message: '交通不能为空',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.titles2 == '添加行程') {
                dataContainer.routeUrl = 'admin/journey/save'
            } else {
                dataContainer.routeUrl = 'admin/journey/update'
            }
            http.post(dataContainer.routeUrl, {
                baseInfoId: dataContainer.baseInfoId,
                id: dataContainer.id,
                timePeriodId: dataContainer.timePeriodId,
                journey: dataContainer.journey,
                scenicSpot: dataContainer.scenicSpot,
                scenicSpotImg: dataContainer.scenicSpotImg.toString(),
                forenoon: dataContainer.forenoon,
                forenoonImg: dataContainer.forenoonImg.toString(),
                afternoon: dataContainer.afternoon,
                afternoonImg: dataContainer.afternoonImg.toString(),
                tips: dataContainer.tips,
                repast: dataContainer.repast,
                hotel: dataContainer.hotel,
                transportation: dataContainer.transportation,
            }, {
            }).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                        }
                    })
                    if (dataContainer.indexType == 1) {
                        dataContainer.dialogFormVisibleSjd = false
                        dataContainer.dialogFormVisibleSj = false
                        dataContainer.dialogFormVisibleU = false
                        dataSelect()
                    } else {
                        dataContainer.dialogFormVisibleSjd = false
                        dataContainer.dialogFormVisibleSj = false
                        dataContainer.dialogFormVisibleU = false
                        dataSelectShopXq()
                    }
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
        function handleUploadSuccess1(file, fileList) {
            dataContainer.scenicSpotImg.push(file.data.path)
        }
        function onprogress1(event, file, fileList) {
            console.log('event, file, fileList', parseInt(event.percent))
            dataContainer.percentage1 = parseInt(event.percent)
        }
        function clear1(index) {
            dataContainer.scenicSpotImg.splice(index, 1);
        }
        function handleUploadSuccess3(file, fileList) {
            dataContainer.forenoonImg.push(file.data.path)
        }
        function onprogress3(event, file, fileList) {
            console.log('event, file, fileList', parseInt(event.percent))
            dataContainer.percentage3 = parseInt(event.percent)
        }
        function clear3(index) {
            dataContainer.forenoonImg.splice(index, 1);
        }
        function handleUploadSuccess5(file, fileList) {
            dataContainer.afternoonImg.push(file.data.path)
        }
        function onprogress5(event, file, fileList) {
            console.log('event, file, fileList', parseInt(event.percent))
            dataContainer.percentage5 = parseInt(event.percent)
        }
        function clear5(index) {
            dataContainer.afternoonImg.splice(index, 1);
        }
        // 添加/修改 时间段
        function addChange(row) {
            if (row) {
                dataContainer.titles1 = '修改时间配置'
                dataContainer.id = row.id
                dataContainer.startTime = row.startTime//起始时间
                dataContainer.endTime = row.endTime //结束时间
                dataContainer.status = row.status //状态 1正常 2禁用 3成团人数已满 4已取消
                if (row.detailChart) {
                    dataContainer.scenicSpotImg = row.detailChart.split(',')
                } else {
                    dataContainer.scenicSpotImg = []
                }
            } else {
                dataContainer.indexTypes = 2
                dataContainer.titles1 = '添加时间配置'
                dataContainer.id = ''
                dataContainer.startTime = ''
                dataContainer.endTime = ''
                dataContainer.status = 1
                dataContainer.scenicSpotImg = []

            }


            dataContainer.dialogFormVisibleSj = true
        }
        function StairNoticeToSj() {

            if (dataContainer.startTime === '') {
                ElNotification({
                    title: '提示',
                    message: '开始时间不能为空',
                    type: 'warning',
                })
                return
            }

            if (dataContainer.endTime == '') {
                ElNotification({
                    title: '提示',
                    message: '结束时间不能为空',
                    type: 'warning',
                })
                return
            }


            if (dataContainer.titles1 == '添加时间配置') {
                dataContainer.routeUrl = 'admin/timePeriod/save'
            } else {
                dataContainer.routeUrl = 'admin/timePeriod/update'
            }
            http.post(dataContainer.routeUrl, {
                baseInfoId: dataContainer.baseInfoId,
                id: dataContainer.id,
                startTime: dataContainer.startTime,
                endTime: dataContainer.endTime,
                detailChart: dataContainer.scenicSpotImg.toString(),
                status: dataContainer.status,

            }, {
            }).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                        }
                    })
                    if (dataContainer.titles1 == '添加时间配置') {
                        dataContainer.timePeriodId = res.data.id
                        dataContainer.titles2 = '添加行程'
                        dataContainer.id = '' //时间段id
                        dataContainer.journey = ''//行程
                        dataContainer.scenicSpot = '' //行程景点
                        dataContainer.scenicSpotImg = []//行程景点图片，支持多个，以逗号分隔
                        dataContainer.forenoon = '' //上午行程
                        dataContainer.forenoonImg = [] //上午行程图片，支持多个，以逗号分隔
                        dataContainer.afternoon = '' //下午行程
                        dataContainer.afternoonImg = [] //下午行程图片，支持多个，以逗号分隔
                        dataContainer.tips = '' //小提示
                        dataContainer.repast = '' //餐饮
                        dataContainer.hotel = '' //住宿
                        dataContainer.transportation = ''//交通
                        dataContainer.dialogFormVisibleSjd = true
                        dataContainer.dialogFormVisibleSj = false
                        dataSelectShop()
                    } else {
                        dataContainer.dialogFormVisibleSj = false
                        dataSelectShop()
                    }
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
        /** 删除时间段 */
        function handleDeleteSjd(data) {
            ElMessageBox.confirm(`确定删除数据?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                http.get('admin/timePeriod/delete', {
                    params: {
                        id: data.id
                    }
                }, {
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded'
                    }
                }).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('删除成功');
                        dataSelectShop();
                    } else {
                        messageError(res.msg);
                    }
                })
            })
        }
        /** 删除行程 */
        function handleDeleteXc(data) {
            ElMessageBox.confirm(`确定删除数据?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                http.get('admin/journey/delete', {
                    params: {
                        id: data.id
                    }
                }, {
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded'
                    }
                }).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('删除成功');
                        dataSelectShopXq();
                    } else {
                        messageError(res.msg);
                    }
                })
            })
        }
        function changeBtn(row) {
            http.post('admin/baseInfo/updateStatus', {

                baseInfoId: row.id,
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
        // 修改 精选  
        function changeBtnJx(row) {
            http.post('admin/baseInfo/update', {

                id: row.id,
                choiceness: row.choiceness,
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
        function cityTypebtn() {
            if (dataContainer.cityType == 2) {
                dataContainer.cjyType = 1
            } else {
                dataContainer.cjyType = ''
            }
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
            handleUploadSuccess4,
            onprogress2,
            clear2,
            handleUploadSuccess6,
            onprogress5,
            clear6,
            handleClose,
            handleInputConfirm,
            showInput,
            userbtn,
            dataSelectUser,
            handleSizeChange1,
            handleCurrentChange1,
            selectU,
            cleansU,
            userBtns,
            updates,
            xqChange,
            dataSelectShop,
            travelTimeBtns,
            pinglunBtn,
            pinglunChange,
            baomingBtn,
            baomingChange,
            handleSizeChangeBm,
            handleCurrentChangeBm,
            handleSearchBm,
            clearSearchBm,
            daochuChange,
            bmyhSearchBm,
            addChangeSjd,
            handleUploadSuccess1,
            onprogress1,
            clear1,
            handleUploadSuccess3,
            onprogress3,
            clear3,
            handleUploadSuccess5,
            onprogress5,
            clear5,
            StairNoticeToSjd,
            addChange,
            StairNoticeToSj,
            handleDeleteSjd,
            handleDeleteXc,
            changeBtn,
            clearSearch,
            handleAvatarSuccess2,
            changeBtnJx,
            dataSelectShopXq,
            cityTypebtn,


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
