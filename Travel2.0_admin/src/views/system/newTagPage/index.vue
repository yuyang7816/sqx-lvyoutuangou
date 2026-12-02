<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="首页轮播图" name="first">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('bannerList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="name" label="名称"></el-table-column>
                    <el-table-column prop="imageUrl" label="图片">
                        <template #default="scope">
                            <img :src="scope.row.imageUrl" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="url" label="链接" width="100"></el-table-column>
                    <el-table-column prop="description" label="描述" width="100"></el-table-column>
                    <el-table-column prop="sort" label="顺序" width="100"></el-table-column>
                    <el-table-column prop="url" label="状态" width="100">
                        <template #default="scope">
                            <el-switch v-model="scope.row.state" class="ml-2" :active-value="dataContainer.active"
                                :inactive-value="dataContainer.inactive" @click="changeBtn(scope.row)"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" />

                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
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
            <el-tab-pane label="首页分类" name="second">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('bannerList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="name" label="名称"></el-table-column>
                    <el-table-column prop="imageUrl" label="图片">
                        <template #default="scope">
                            <img :src="scope.row.imageUrl" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>

                    <el-table-column prop="url" label="链接" width="100"></el-table-column>
                    <el-table-column prop="description" label="描述" width="100"></el-table-column>
                    <el-table-column prop="sort" label="顺序" width="100"></el-table-column>
                    <el-table-column prop="url" label="状态" width="100">
                        <template #default="scope">
                            <el-switch v-model="scope.row.state" class="ml-2" :active-value="dataContainer.active"
                                :inactive-value="dataContainer.inactive" @click="changeBtn(scope.row)"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" />

                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="shopChangeUW1(scope.row)"
                                style="margin: 5px;">关联商品</el-button>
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
            <el-tab-pane label="首页位置" name="secondWz">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearchW()">刷新</el-button>
                    <!-- <el-button size="small" type="primary" @click="addChangeUW()"
                        :disabled="!isAuth('bannerList:add')">添加</el-button> -->
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="name" label="名称"></el-table-column>
                    <el-table-column prop="description" label="描述"></el-table-column>
                    <el-table-column prop="code" label="标识" width="100"></el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="160">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="erjiChangeUW(scope.row)"
                                style="margin: 5px;">二级配置</el-button>
                            <!-- <el-button size="small" type="primary" @click="shopChangeUW(scope.row)"
                                style="margin: 5px;">旅游商品</el-button> -->
                            <el-button size="small" type="primary" :disabled="!isAuth('bannerList:update')"
                                @click="addChangeUW(dataContainer.parentId, scope.row)"
                                style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                @click="handleDeleteW(scope.row)" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChangeW" @current-change="handleCurrentChangeW"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableData.total">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <el-tab-pane label="分享图" name="three">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('bannerList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="name" label="名称"></el-table-column>
                    <el-table-column prop="imageUrl" label="图片">
                        <template #default="scope">
                            <img :src="scope.row.imageUrl" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>

                    <el-table-column prop="url" label="链接" width="100"></el-table-column>
                    <el-table-column prop="description" label="描述" width="100"></el-table-column>
                    <el-table-column prop="sort" label="顺序" width="100"></el-table-column>
                    <el-table-column prop="url" label="状态" width="100">
                        <template #default="scope">
                            <el-switch v-model="scope.row.state" class="ml-2" :active-value="dataContainer.active"
                                :inactive-value="dataContainer.inactive" @click="changeBtn(scope.row)"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" />

                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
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
            <el-tab-pane label="出境游轮播图" name="firstCjy">
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('bannerList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="name" label="名称"></el-table-column>
                    <el-table-column prop="imageUrl" label="图片">
                        <template #default="scope">
                            <img :src="scope.row.imageUrl" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="url" label="链接" width="100"></el-table-column>
                    <el-table-column prop="description" label="描述" width="100"></el-table-column>
                    <el-table-column prop="sort" label="顺序" width="100"></el-table-column>
                    <el-table-column prop="url" label="状态" width="100">
                        <template #default="scope">
                            <el-switch v-model="scope.row.state" class="ml-2" :active-value="dataContainer.active"
                                :inactive-value="dataContainer.inactive" @click="changeBtn(scope.row)"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" />

                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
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
            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.name" type="text"
                        placeholder="请输入名称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">链接：</span>
                    <el-input style="width:50%;" v-model="dataContainer.url" type="text" placeholder="请输入链接"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">描述：</span>
                    <el-input style="width:50%;" v-model="dataContainer.description" type="text"
                        placeholder="请输入描述"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
                    <el-input style="width:50%;" v-model="dataContainer.sort" type="text"
                        placeholder="请输入排序"></el-input>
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
            <!-- 添加/修改 位置 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleUW" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.name" type="text"
                        placeholder="请输入名称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">描述：</span>
                    <el-input style="width:50%;" v-model="dataContainer.description" type="text"
                        placeholder="请输入描述"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">标识：</span>
                    <el-input style="width:50%;" v-model="dataContainer.sort" type="text"
                        placeholder="请输入标识"></el-input>
                </div>
                <div style="margin-bottom: 10px;" v-if="dataContainer.parentId3 != 0">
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
                        </el-upload>
                    </div>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleUW = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToUW" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
            </el-dialog>
            <!-- 二级配置 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleErji" title="二级配置" width="80%" center>
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearchWer()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeUW(dataContainer.parentId2)"
                        :disabled="!isAuth('bannerList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableData2.records" v-loading="dataContainer.loading"
                    style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="name" label="名称"></el-table-column>
                    <el-table-column prop="pic" label="图片" width="100">
                        <template #default="scope">
                            <img :src="scope.row.pic" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="description" label="描述"></el-table-column>
                    <el-table-column prop="code" label="标识" width="100"></el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="160">
                        <template #default="scope">

                            <el-button size="small" type="primary" @click="shopChangeUW(scope.row)"
                                style="margin: 5px;">旅游商品</el-button>
                            <el-button size="small" type="primary" :disabled="!isAuth('bannerList:update')"
                                @click="addChangeUW(dataContainer.parentId2, scope.row)"
                                style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                @click="handleDeleteW(scope.row)" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <!-- <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChangeW" @current-change="handleCurrentChangeW"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableData.total">
                    </el-pagination> 
                </div> -->
            </el-dialog>
            <!-- 关联旅游商品 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleShop" title="关联旅游商品" width="80%" center>
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearchLys()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeShop(1)"
                        :disabled="!isAuth('bannerList:add')">添加商品</el-button>
                </div>
                <el-table :data="dataContainer.positionTours.records" v-loading="dataContainer.loadingShop"
                    style="width: 100%">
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
                    <el-table-column prop="city" label="城市">
                    </el-table-column>
                    <el-table-column prop="title" label="团游标题" fixed="left" width="300">
                    </el-table-column>
                    <el-table-column prop="tag" label="团游标签" width="200">
                    </el-table-column>
                    <el-table-column prop="departurePlace" label="出发地">
                    </el-table-column>
                    <el-table-column prop="assemblyPlace" label="集合地点" width="200">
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
                    <el-table-column prop="price" label="价格" width="150">
                    </el-table-column>
                    <el-table-column prop="number" label="成团人数">
                    </el-table-column>
                    <el-table-column prop="repastExpenseDesc" label="餐饮费用说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <template #default>
                                    <div style="width: 400px;">{{ scope.row.repastExpenseDesc }}</div>
                                </template>
                                <template #reference>
                                    <div
                                        style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                        {{ scope.row.repastExpenseDesc }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="hotelExpenseDesc" label="住宿费用说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.hotelExpenseDesc }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.hotelExpenseDesc }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="transportationExpenseDesc" label="交通费用说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.transportationExpenseDesc }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.transportationExpenseDesc }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="ticket" label="景点门票说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.ticket }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.ticket }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="expenseExclude" label="费用不包含说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.expenseExclude }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.expenseExclude }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="note" label="购买须知" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.note }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.note }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="status" label="状态" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.status == 1">正常</span>
                            <span v-if="scope.row.status == 2">禁用</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="170">
                    </el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                @click="deleteShopBtn(scope.row)" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit2"
                        :current-page="dataContainer.page2" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.positionTours.total">
                    </el-pagination>
                </div>
            </el-dialog>
            <!-- 旅游商品 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleShopLy" title="旅游商品" width="75%" center>
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearchS()">刷新</el-button>
                </div>
                <el-table :data="dataContainer.tableDataLy.records" v-loading="dataContainer.loadingShopLy"
                    style="width: 100%">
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
                    <el-table-column prop="city" label="城市">
                    </el-table-column>
                    <el-table-column prop="title" label="团游标题" fixed="left" width="300">
                    </el-table-column>
                    <el-table-column prop="tag" label="团游标签" width="200">
                    </el-table-column>
                    <el-table-column prop="departurePlace" label="出发地">
                    </el-table-column>
                    <el-table-column prop="assemblyPlace" label="集合地点" width="200">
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
                    <el-table-column prop="price" label="价格" width="150">
                    </el-table-column>
                    <el-table-column prop="number" label="成团人数">
                    </el-table-column>
                    <el-table-column prop="repastExpenseDesc" label="餐饮费用说明" width="300">
                    </el-table-column>
                    <el-table-column prop="hotelExpenseDesc" label="住宿费用说明" width="300">
                    </el-table-column>
                    <el-table-column prop="transportationExpenseDesc" label="交通费用说明" width="300">
                    </el-table-column>
                    <el-table-column prop="ticket" label="景点门票说明" width="300">
                    </el-table-column>
                    <el-table-column prop="expenseExclude" label="费用不包含说明" width="300">
                    </el-table-column>
                    <el-table-column prop="note" label="购买须知" width="300">
                    </el-table-column>
                    <el-table-column prop="status" label="状态" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.status == 1">正常</span>
                            <span v-if="scope.row.status == 2">禁用</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="170">
                    </el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                v-if="dataContainer.indexType == 1" @click="addShopBtn(scope.row)"
                                style="margin: 5px;">确认添加</el-button>
                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                v-if="dataContainer.indexType == 2" @click="addShopBtn2(scope.row)"
                                style="margin: 5px;">确认添加</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit1"
                        :current-page="dataContainer.page1" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataLy.total">
                    </el-pagination>
                </div>
            </el-dialog>
            <!-- 首页分类 关联旅游商品 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleShop1" title="关联旅游商品" width="80%" center>
                <div style="text-align: right;margin: 5px;">
                    <el-button size="small" type="primary" plain @click="handleSearchLys1()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeShop(2)"
                        :disabled="!isAuth('bannerList:add')">添加商品</el-button>
                </div>
                <el-table :data="dataContainer.positionTours.records" v-loading="dataContainer.loadingShop"
                    style="width: 100%">
                    <el-table-column prop="bid" label="编号" width="80" fixed="left">
                    </el-table-column>
                    <el-table-column prop="cityType" label="城市类型" fixed="left">
                        <template #default="scope">
                            <span v-if="scope.row.cityType == 1">国内</span>
                            <span v-if="scope.row.cityType == 2">境外</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="city" label="城市">
                    </el-table-column>
                    <el-table-column prop="title" label="团游标题" fixed="left" width="300">
                    </el-table-column>
                    <el-table-column prop="tag" label="团游标签" width="200">
                    </el-table-column>
                    <el-table-column prop="departurePlace" label="出发地" width="200">
                    </el-table-column>
                    <el-table-column prop="assemblyPlace" label="集合地点" width="200">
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
                    <el-table-column prop="price" label="价格" width="150">
                    </el-table-column>
                    <el-table-column prop="number" label="成团人数">
                    </el-table-column>
                    <el-table-column prop="repastExpenseDesc" label="餐饮费用说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.repastExpenseDesc }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.repastExpenseDesc }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="hotelExpenseDesc" label="住宿费用说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.hotelExpenseDesc }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.hotelExpenseDesc }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="transportationExpenseDesc" label="交通费用说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.transportationExpenseDesc }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.transportationExpenseDesc }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="ticket" label="景点门票说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.ticket }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.ticket }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="expenseExclude" label="费用不包含说明" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <div style="width: 400px;">{{ scope.row.expenseExclude }}</div>
                                <template #reference>
                                    <div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
                                        slot="reference">{{ scope.row.expenseExclude }}</div>
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <el-table-column prop="note" label="购买须知" width="300">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <template #default>
                                    <div style="width: 400px;">{{ scope.row.note }}</div>
                                </template>
                                <template #reference>
                                    <div
                                        style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;">
                                        {{ scope.row.note }}</div>
                                </template>
                            </el-popover>
                        </template>

                    </el-table-column>
                    <el-table-column prop="status" label="状态" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.status == 1">正常</span>
                            <span v-if="scope.row.status == 2">禁用</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="170">
                    </el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="danger" :disabled="!isAuth('bannerList:delete')"
                                @click="deleteShopBtn2(scope.row)" style="margin: 5px;">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange3" @current-change="handleCurrentChange3"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit2"
                        :current-page="dataContainer.page2" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.positionTours.total">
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
        const url = '';
        const dataContainer = reactive({
            loading: false,
            activeName: 'first',
            tableData: [],
            page: 1,
            limit: 10,
            classify: 1,
            dialogFormVisibleU: false,
            dialogFormVisibleUW: false,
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
            dialogFormVisibleShop: false,
            positionTours: {},
            page2: 1,
            limit2: 10,
            loadingShop: false,
            dialogFormVisibleShopLy: false,
            loadingShopLy: false,
            page1: 1,
            limit1: 10,
            tableDataLy: {},
            parentId: 0,
            parentId2: 0,
            parentId3: 0,
            dialogFormVisibleErji: false,
            tableData2: [],
            dialogFormVisibleShop1: false,
            indexType: '',
        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '首页轮播图') {
                dataContainer.classify = 1
                dataSelect();
            }
            if (event.srcElement.innerText == '首页分类') {
                dataContainer.classify = 2
                dataSelect();
            }


            if (event.srcElement.innerText == '商城首页轮播图') {
                dataContainer.classify = 3
                dataSelect();
            }

            if (event.srcElement.innerText == '分享图') {
                dataContainer.classify = 5
                dataSelect();
            }
            if (event.srcElement.innerText == '首页位置') {
                dataContainer.classify = 6
                dataContainer.parentId = 0
                dataSelectW();
            }
            if (event.srcElement.innerText == '出境游轮播图') {
                dataContainer.classify = 7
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


            http.post('admin/banner/page', {
                // params: {
                page: dataContainer.page,
                limit: dataContainer.limit,
                classify: dataContainer.classify,
                name: '',
                // }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableData = []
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
        function addChangeU(row) {
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.name = row.name
                dataContainer.imageUrl = row.imageUrl
                dataContainer.url = row.url
                dataContainer.sort = row.sort
                dataContainer.description = row.description
                dataContainer.state = row.state
            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.name = ''
                dataContainer.imageUrl = ''
                dataContainer.url = ''
                dataContainer.sort = ''
                dataContainer.description = ''
                dataContainer.state = ''
            }
            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data.path
        }
        function StairNoticeToU() {

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'admin/banner/save'
            } else {
                dataContainer.routeUrl = 'admin/banner/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                name: dataContainer.name,
                imageUrl: dataContainer.imageUrl,
                classify: dataContainer.classify,
                url: dataContainer.url,
                sort: dataContainer.sort,
                description: dataContainer.description,
            }, {}).then((res) => {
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
            ElMessageBox.confirm('确定删除数据?', '提示', {
                cancelButtonText: '取消',
                confirmButtonText: '确定',
                distinguishCancelAndClose: true,
            }).then(() => {
                http.post('admin/banner/delete', {
                    id: data.id
                }, {}).then((res) => {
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
        function isAuth(res) {
            return userApi.isAuth(res)
        }
        function handleSearchW() {
            dataSelectW();
        }
        /** 获取列表数据 */
        function dataSelectW() {
            dataContainer.loading = true
            http.post('admin/indexPosition/page', {
                // params: {
                page: dataContainer.page,
                limit: dataContainer.limit,
                // classify: dataContainer.classify,
                name: '',
                parentId: dataContainer.parentId,
                // }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableData = []
                let returnData = res.data
                dataContainer.tableData = returnData
            })
        }
        function handleSizeChangeW(val) {
            dataContainer.limit = val
            dataSelectW()
        }
        function handleCurrentChangeW(val) {
            dataContainer.page = val
            dataSelectW()
        }
        // 旅游商品
        function erjiChangeUW(row) {
            dataContainer.parentId2 = row.id
            dataContainer.dialogFormVisibleErji = true
            dataSelectW2()
        }
        function dataSelectW2() {
            dataContainer.loading = true
            http.post('admin/indexPosition/page', {
                // params: {
                page: 1,
                limit: 50,
                // classify: dataContainer.classify,
                // name: '',
                parentId: dataContainer.parentId2,
                // }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableData2 = []
                let returnData = res.data
                dataContainer.tableData2 = returnData
            })
        }
        function handleSearchWer() {
            dataSelectW2();
        }
        /**
        * 添加、修改 位置弹框
        */
        function addChangeUW(parentId, row) {
            dataContainer.parentId3 = parentId
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.name = row.name
                dataContainer.imageUrl = row.pic
                dataContainer.description = row.description
                dataContainer.sort = row.code
            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.name = ''
                dataContainer.description = ''
                dataContainer.imageUrl = ''
                dataContainer.sort = ''
            }
            dataContainer.dialogFormVisibleUW = true
        }
        function StairNoticeToUW() {

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'admin/indexPosition/save'
            } else {
                dataContainer.routeUrl = 'admin/indexPosition/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                name: dataContainer.name,
                pic: dataContainer.imageUrl,
                code: dataContainer.sort,
                description: dataContainer.description,
                parentId: dataContainer.parentId3,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleUW = false
                            if (dataContainer.parentId3 == 0) {
                                dataSelectW()
                            } else {
                                dataSelectW2()
                            }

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
        function handleDeleteW(data) {
            ElMessageBox.confirm('确定删除数据?', '提示', {
                cancelButtonText: '取消',
                confirmButtonText: '确定',
                distinguishCancelAndClose: true,
            }).then(() => {
                http.post('admin/indexPosition/delete', {
                    id: data.id
                }, {}).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('删除成功');
                        if (dataContainer.parentId3 == 0) {
                            dataSelectW()
                        } else {
                            dataSelectW2()
                        }
                    } else {
                        messageError(res.msg);
                    }
                })
            })
        }
        // 旅游商品
        function shopChangeUW(row) {
            dataContainer.id = row.id
            dataContainer.dialogFormVisibleShop = true
            shopSearch()
        }
        // 位置详情
        function shopSearch() {
            dataContainer.loadingShop = true
            http.post('admin/indexPositionTour/pageBaseInfo', {
                // params: {
                indexPositionId: dataContainer.id,
                page: dataContainer.page2,
                limit: dataContainer.limit2,

                // }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loadingShop = false;
                let returnData = res.data
                dataContainer.positionTours = returnData
            })
        }
        function handleSearchLys() {
            dataContainer.page2 = 1
            shopSearch()
        }
        function handleSizeChange2(val) {
            dataContainer.limit2 = val
            shopSearch()
        }
        function handleCurrentChange2(val) {
            dataContainer.page2 = val
            shopSearch()
        }
        // 旅游商品列表
        function addChangeShop(index) {
            dataContainer.indexType = index
            dataContainer.dialogFormVisibleShopLy = true
            shopChangeShop()
        }
        function shopChangeShop() {
            dataContainer.loadingShopLy = true
            http.post('admin/baseInfo/unRefPage', {
                // params: {
                indexPositionId: dataContainer.id,
                page: dataContainer.page1,
                limit: dataContainer.limit1,
                // }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loadingShopLy = false;
                let returnData = res.data
                dataContainer.tableDataLy = returnData
            })
        }

        function handleSearchS() {
            dataContainer1.page = 1
            addChangeShop()
        }
        function handleSizeChange1(val) {
            dataContainer.limit1 = val
            shopChangeShop()
        }
        function handleCurrentChange1(val) {
            dataContainer1.page = val
            shopChangeShop()
        }
        // 确认添加
        function addShopBtn(row) {
            http.post('admin/indexPosition/saveTourAndPosition', {
                tourId: row.id,
                indexPositionId: dataContainer.id
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('添加成功');
                    shopSearch();
                    dataContainer.dialogFormVisibleShopLy = false
                } else {
                    messageError(res.msg);
                }
            })
        }
        // 删除 关联商品
        function deleteShopBtn(row) {
            ElMessageBox.confirm('确定删除关联数据?', '提示', {
                cancelButtonText: '取消',
                confirmButtonText: '确定',
                distinguishCancelAndClose: true,
            }).then(() => {
                http.post('admin/indexPosition/deleteTourAndPosition', {
                    tourId: row.id,
                    indexPositionId: dataContainer.id
                }, {}).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('删除成功');
                        shopSearch();
                    } else {
                        messageError(res.msg);
                    }
                })
            })
        }
        // 首页分类 关联商品
        function shopChangeUW1(row) {
            dataContainer.id = row.id
            dataContainer.dialogFormVisibleShop1 = true
            shopSearch1()
        }
        // 首页分类 关联商品
        function shopSearch1() {
            dataContainer.loadingShop = true
            http.post('admin/bannerTour/page', {
                // params: {
                bannerId: dataContainer.id,
                page: dataContainer.page2,
                limit: dataContainer.limit2,

                // }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loadingShop = false;
                let returnData = res.data
                dataContainer.positionTours = returnData
            })
        }
        function handleSearchLys1() {
            dataContainer.page2 = 1
            shopSearch1()
        }
        function handleSizeChange3(val) {
            dataContainer.limit2 = val
            shopSearch1()
        }
        function handleCurrentChange3(val) {
            dataContainer.page2 = val
            shopSearch1()
        }
        // 确认添加
        function addShopBtn2(row) {
            http.post('admin/bannerTour/save', {
                tourId: row.id,
                bannerId: dataContainer.id
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('添加成功');
                    shopSearch1();
                    dataContainer.dialogFormVisibleShopLy = false
                } else {
                    messageError(res.msg);
                }
            })
        }
        // 删除 关联商品
        function deleteShopBtn2(row) {
            ElMessageBox.confirm('确定删除关联数据?', '提示', {
                cancelButtonText: '取消',
                confirmButtonText: '确定',
                distinguishCancelAndClose: true,
            }).then(() => {
                http.post('admin/bannerTour/delete', {
                    id: row.bid,
                    bannerId: dataContainer.id
                }, {}).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('删除成功');
                        shopSearch1();
                    } else {
                        messageError(res.msg);
                    }
                })
            })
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
            addChangeUW,
            StairNoticeToUW,
            shopChangeUW,
            shopSearch,
            addChangeShop,
            handleSizeChange1,
            handleCurrentChange1,
            addShopBtn,
            handleSearchW,
            handleSearchS,
            handleSearchLys,
            deleteShopBtn,
            handleSizeChangeW,
            handleCurrentChangeW,
            dataSelectW2,
            erjiChangeUW,
            shopChangeShop,
            handleDeleteW,
            handleSearchWer,
            shopChangeUW1,
            shopSearch1,
            handleSearchLys1,
            handleSizeChange3,
            handleCurrentChange3,
            addShopBtn2,
            deleteShopBtn2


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
