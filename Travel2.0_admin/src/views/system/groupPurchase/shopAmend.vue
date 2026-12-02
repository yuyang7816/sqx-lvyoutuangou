<template>
    <div style="display: inline-block;font-size:18px;margin: 10px;">
        <a href="#" @click="prev" style="text-decoration:none;font-size: 14px;">
            <Back style="width: 1em; height: 1em; margin-right: 8px" />
            返回
        </a>
        <span style="display: inline-block;margin: 0 15px;color: #D9D9D9;">|</span>
        <span>修改商品</span>
    </div>
    <div class="_div">

        <div style="overflow: auto;">
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">商品名称：</span>
                <el-input style="width:50%;" v-model="dataContainer.title" type="text" placeholder="请输入商品名称"></el-input>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">商品分类：</span>
                <el-cascader v-model="dataContainer.valueArr" :options="dataContainer.typeList" style="width: 50%;"
                    :props="dataContainer.props" @change="handleChange1" :show-all-levels="false" />

            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">封面图片：</span>
                <div style="display: inline-block;">
                    <el-upload class="avatar-uploader" v-model="dataContainer.coverImg"
                        style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                        action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                        :on-success="handleAvatarSuccess1">
                        <img v-if="dataContainer.coverImg" :src="dataContainer.coverImg" class="avatar"
                            style="width: 148px;height: 148px;" />
                        <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg"></SvgIcon>
                    </el-upload>
                </div>
            </div>
            <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
                <span style="width: 200px;display: inline-block;text-align: right;">商品图片：</span>
                <div class="imgs" v-for="(item, index) in dataContainer.img" :key="index">
                    <img width="100%" class="images" height="100%" :src="item" alt="">
                    <span class="dels">
                        <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                            @click="clear2(index)" />

                    </span>
                </div>
                <div class="imgs"
                    style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
                    <el-upload action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                        :on-success="handleUploadSuccess4" :on-progress="onprogress2">
                        <el-progress v-if="percentage2 > 0 && percentage2 < 100" type="circle"
                            :percentage="percentage2"></el-progress>
                        <SvgIcon style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg"></SvgIcon>
                    </el-upload>
                </div>
            </div>

            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">商品售价：</span>
                <el-input style="width:50%;" v-model="dataContainer.price" type="text" placeholder="请输入商品售价"></el-input>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">原价：</span>
                <el-input style="width:50%;" v-model="dataContainer.originalPrice" type="text"
                    placeholder="请输入原价"></el-input>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">折扣比例：</span>
                <el-input style="width:50%;" v-model="dataContainer.discountRatio" type="text"
                    placeholder="请输入折扣比例，如0.1"></el-input>
            </div>

            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">必买理由:</span>
                <el-input style="width:50%;" v-model="dataContainer.buyReason" type="text"
                    placeholder="请输入必买理由"></el-input>
            </div>

            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">商品状态：</span>
                <el-radio-group v-model="dataContainer.status" class="ml-4">
                    <el-radio :label="1" size="large">正常</el-radio>
                    <el-radio :label="2" size="large">下架</el-radio>
                </el-radio-group>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">是否精选好物：</span>
                <el-radio-group v-model="dataContainer.isSelect" class="ml-4">
                    <el-radio :label="1" size="large">是</el-radio>
                    <el-radio :label="0" size="large">否</el-radio>
                </el-radio-group>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">首页商品：</span>
                <el-radio-group v-model="dataContainer.homeGoods" class="ml-4">
                    <el-radio :label="1" size="large">是</el-radio>
                    <el-radio :label="0" size="large">否</el-radio>
                </el-radio-group>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">每日推荐：</span>
                <el-radio-group v-model="dataContainer.isRecommend" class="ml-4">
                    <el-radio :label="1" size="large">是</el-radio>
                    <el-radio :label="0" size="large">否</el-radio>
                </el-radio-group>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">是否发货：</span>
                <el-select v-model="dataContainer.isExpress" class="margin15" placeholder="请选择商品是否发货"
                    style="width:200px;" @change="handleChangeF">
                    <el-option v-for="(item, index) in dataContainer.isExpressmain" :key="item.index"
                        :label="item.label" :value="item.value">
                    </el-option>
                </el-select>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">是否包邮：</span>
                <el-radio-group v-model="dataContainer.positage" @change="agreeChange">
                    <el-radio :label="0">是</el-radio>
                    <el-radio :label="1">否</el-radio>
                    <el-input v-if="dataContainer.priceshow" style="width:200px;margin-left: 10px;" placeholder="请输入邮费"
                        type="number" v-model="dataContainer.postagePrice" autosize></el-input>
                </el-radio-group>
            </div>

            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">商品规格：</span>
                <el-radio-group v-model="dataContainer.guige" @change="guigeChange">
                    <el-radio :label="0">单规格</el-radio>
                    <el-radio :label="1" v-if="dataContainer.isExpress != 2">多规格</el-radio>
                </el-radio-group>
                <div v-if="dataContainer.guigeshow" style="margin-left: 20px;display: inline-block;">
                    <el-select v-model="dataContainer.ruleId" placeholder="请选择商品规格" style="width:200px;"
                        @change="selectTrigger(dataContainer.ruleId)">
                        <el-option v-for="(item, index) in dataContainer.specifdata" :key="item.index"
                            :label="item.ruleName" :value="item.id">
                        </el-option>
                    </el-select>
                </div>

                <div v-if="dataContainer.ruleValue" style="margin-left: 70px;"
                    v-loading="dataContainer.tableDataLoading3">
                    <div class="ruleitem" v-for="(item, index) in dataContainer.ruleValue" :key="index">
                        <div>{{ item.value }} <span @click="deleterule(index)">
                                <icon-svg name="schu" class="ruleicon"></icon-svg>
                            </span></div>
                        <div>
                            <el-tag :key="tag" v-for="(tag, j) in item.detail.split(',')" closable
                                :disable-transitions="false" @close="handleClose(tag, j, item)">
                                {{ tag }}
                            </el-tag>
                            <el-input class="input-new-tag" v-model="dataContainer.inputValues[index]"
                                ref="saveTagInput" size="small" style="width:120px;" placeholder="请输入属性名"
                                @keyup.enter.native="handleInputConfirm(index, item)">
                            </el-input>
                            <el-button class="button-new-tag" size="small" @click="handleInputConfirm(index, item)">添加
                            </el-button>
                        </div>
                    </div>
                    <div style="margin-top:20px;" v-if="dataContainer.ruleshow">
                        <div v-if="dataContainer.isshow" class="btn_specif">
                            <el-button type="primary" size="small" @click="btnToclick()">添加新规格</el-button>
                            <el-button type="success" size="small" @click="create()">立即生成</el-button>
                        </div>
                    </div>
                    <div style="margin-top:10px;" v-if="dataContainer.ruleshow">
                        <div style="margin-top: 20px;" v-if="!dataContainer.isshow">
                            <div style="display: inline-block;">
                                <span style="width:80px;display: inline-block;text-align: right;">规格：</span>
                                <el-input style="width:50%;" v-model="dataContainer.releobject.value"
                                    placeholder="例:颜色"></el-input>
                            </div>
                            <div style="display: inline-block;">
                                <span style="width:80px;display: inline-block;text-align: right;">规格值：</span>
                                <el-input style="width:50%;" v-model="dataContainer.releobject.detail"
                                    placeholder="例:黑色"></el-input>
                            </div>
                            <div style="display: inline-block;">
                                <el-button type="primary" size="small" @click="speciTo()">确 定</el-button>
                                <el-button size="small" @click="speciTotwo()">取 消</el-button>
                            </div>
                        </div>
                    </div>
                </div>

                <div style="display: flex;margin-top: 20px;" v-if="dataContainer.propshow"
                    v-loading="dataContainer.tableDataLoading1">
                    <span style="width: 200px;display: inline-block;text-align: right;">商品属性：</span>
                    <div class="property_table">
                        <table style="width: 100%;">
                            <tbody>
                                <tr style="display:flex;">
                                    <th style="width:120px;text-align: left;"
                                        v-for="(item, index) in dataContainer.headerData" :key="index">{{ item }}</th>
                                </tr>
                            </tbody>
                        </table>
                        <el-table :data="dataContainer.valueData">
                            <el-table-column v-if="dataContainer.detailJson.length == 1" prop="value0" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 2" prop="value0" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 2" prop="value1" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 3" prop="value0" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 3" prop="value1" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 3" prop="value2" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 4" prop="value0" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 4" prop="value1" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 4" prop="value2" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 4" prop="value3" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 5" prop="value0" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 5" prop="value1" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 5" prop="value2" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 5" prop="value3" width="120">
                            </el-table-column>
                            <el-table-column v-if="dataContainer.detailJson.length == 5" prop="value4" width="120">
                            </el-table-column>
                            <el-table-column prop="skuImg" width="100">
                                <template #default="scope">
                                    <div class="imgWrap"
                                        style=" width:60px;height:60px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 60px;">

                                        <el-upload style="width: 60px;height: 60px;" class="avatar-uploader"
                                            v-model="scope.row.skuImg"
                                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload"
                                            :show-file-list="false" :on-success="handleAvatarSuccess">
                                            <img v-if="scope.row.skuImg" :src="scope.row.skuImg" class="avatar"
                                                style="border-radius: 6px;width:60px;height: 60px;"
                                                @click="dataContainer.curRowIndex = scope.$index" />
                                            <i v-else class="el-icon-plus avatar-uploader-icon"
                                                @click="dataContainer.curRowIndex = scope.$index"></i>
                                        </el-upload>

                                    </div>
                                </template>
                            </el-table-column>
                            <el-table-column prop="skuOriginalPrice" width="120">
                                <template #default="scope">
                                    <div>
                                        <el-input type="text" v-model="scope.row.skuOriginalPrice"
                                            style="width:80px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column>
                            <el-table-column prop="skuPrice" width="120">
                                <template #default="scope">
                                    <div>
                                        <el-input type="text" v-model="scope.row.skuPrice"
                                            style="width:80px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column>
                            <!-- <el-table-column prop="memberPrice" width="120">
                                <template #default="scope">
                                    <div>
                                        <el-input type="text" v-model="scope.row.memberPrice"
                                            style="width:80px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column> -->
                            <el-table-column prop="stock" width="120">
                                <template #default="scope">
                                    <div>
                                        <el-input type="text" v-if="isExpress == 2" disabled v-model="scope.row.stock"
                                            style="width:60px;font-size:14px;">
                                        </el-input>
                                        <el-input type="text" v-else v-model="scope.row.stock"
                                            style="width:60px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column>
                            <el-table-column prop="sales" width="120">
                                <template #default="scope">
                                    <div>
                                        <el-input type="text" v-model="scope.row.sales"
                                            style="width:80px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column>
                            <el-table-column width="120">
                                <template #default="scope">
                                    <el-button :disabled="!isAuth('userList:delete')" size="mini" type="danger"
                                        @click="deleter(scope.$index)">删除
                                    </el-button>
                                </template>
                            </el-table-column>
                        </el-table>
                    </div>
                </div>
                <div style="display: flex;margin-top: 20px;" v-if="dataContainer.propshow1"
                    v-loading="dataContainer.tableDataLoading2">
                    <span style="width: 200px;display: inline-block;text-align: right;">商品属性：</span>
                    <div class="property_table">
                        <table style="width: 100%;">
                            <tbody>
                                <tr style="display:flex;">
                                    <th style="width:150px;text-align: left;"
                                        v-for="(item, index) in dataContainer.headerData2" :key="index">{{ item }}</th>
                                </tr>
                            </tbody>

                        </table>
                        <el-table :data="dataContainer.valueData2">
                            <el-table-column prop="skuImg" width="150">
                                <template #default="scope">
                                    <div class="imgWrap"
                                        style=" width:60px;height:60px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 60px;">
                                        <!-- <img v-if="scope.row.skuImg" :src="scope.row.skuImg" @click="imgBtn(5)"
                                                    class="avatar" style="border-radius: 6px;width:60px;height: 60px;" />
                                                <i v-else class="el-icon-plus avatar-uploader-icon"
                                                    style="font-size: 28px;color: #8c939d" @click="imgBtn(5)"></i> -->
                                        <el-upload style="width: 60px;height: 60px;" class="avatar-uploader"
                                            v-model="scope.row.skuImg"
                                            action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload"
                                            :show-file-list="false" :on-success="handleAvatarSuccess3">
                                            <img v-if="scope.row.skuImg" :src="scope.row.skuImg" class="avatar"
                                                style="border-radius: 6px;width:60px;height: 60px;"
                                                @click="dataContainer.curRowIndex = scope.$index" />
                                            <i v-else class="el-icon-plus avatar-uploader-icon"
                                                @click="dataContainer.curRowIndex = scope.$index"></i>
                                        </el-upload>
                                    </div>
                                </template>
                            </el-table-column>
                            <el-table-column prop="skuOriginalPrice" width="150">
                                <template #default="scope">
                                    <div>
                                        <el-input type="text" v-model="scope.row.skuOriginalPrice"
                                            style="width:80px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column>
                            <el-table-column prop="skuPrice" width="150">
                                <template #default="scope">
                                    <div>
                                        <el-input type="text" v-model="scope.row.skuPrice"
                                            style="width:80px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column>
                            <!-- <el-table-column prop="memberPrice" width="150">
                                <template #default="scope">
                                    <div>
                                        <el-input type="text" v-model="scope.row.memberPrice"
                                            style="width:80px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column> -->
                            <el-table-column prop="stock" width="150">
                                <template #default="scope">
                                    <div>

                                        <el-input type="text" v-if="dataContainer.isExpress == 2" disabled
                                            v-model="scope.row.stock" style="width:60px;font-size:14px;">
                                        </el-input>
                                        <el-input type="text" v-else v-model="scope.row.stock"
                                            style="width:60px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column>
                            <el-table-column prop="sales" width="150">
                                <template #default="scope">
                                    <div>
                                        <el-input type="text" v-model="scope.row.sales"
                                            style="width:80px;font-size:14px;">
                                        </el-input>
                                    </div>
                                </template>
                            </el-table-column>
                        </el-table>
                    </div>
                </div>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">商品描述:</span>
                <!-- <el-input style="width:50%;" v-model="dataContainer.descrition" type="text"
                    placeholder="请输入商品描述"></el-input> -->
                <div style="width:50%;margin-left: 200px;">
                    <QuillEditor v-model:content="dataContainer.descrition" contentType="html" :options="editorOptions"
                        @ready="onEditorReady" style="min-height:300px" />
                </div>
            </div>
        </div>
        <div style="text-align: center;margin: 20px;">
            <span class="dialog-footer">
                <el-button @click="prev()" style="margin: 10px;">返回上一页</el-button>
                <el-button type="primary" @click="StairNoticeToU()" style="margin: 10px;">确认</el-button>
            </span>
        </div>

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
import { QuillEditor } from '@vueup/vue-quill';
import '@vueup/vue-quill/dist/vue-quill.snow.css';
import {
    regionData,
    codeToText,
} from 'element-china-area-data'
export default defineComponent({
    components: {
        SvgIcon,
        QuillEditor,
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const url = ''

        const getCodeToText = (codeStr) => {
            let codeArray = codeStr.split(",");
            let area = codeToText[codeArray[0]] + codeToText[codeArray[1]] + codeToText[codeArray[2]];
            return area;
        }

        const formData = ref({
            id: null,
            CONT: null
        });
        const editorOptions = {
            modules: {
                toolbar: [
                    ['bold', 'italic', 'underline', 'strike'], // 加粗 斜体 下划线 删除线
                    [{ color: [] }, { background: [] }], // 字体颜色、字体背景颜色
                    [{ align: [] }], // 对齐方式
                    [{ size: ['small', false, 'large', 'huge'] }], // 字体大小
                    [{ font: [] }], // 字体种类
                    [{ header: [1, 2, 3, 4, 5, 6, false] }], // 标题
                    [{ direction: 'ltl' }], // 文本方向
                    [{ direction: 'rtl' }], // 文本方向
                    [{ indent: '-1' }, { indent: '+1' }], // 缩进
                    [{ list: 'ordered' }, { list: 'bullet' }], // 有序、无序列表
                    [{ script: 'sub' }, { script: 'super' }], // 上标/下标
                    ['blockquote', 'code-block'], // 引用  代码块
                    ['clean'], // 清除文本格式
                    ['link', 'image', 'video'], // 链接、图片、视频
                ]
            }
        }

        // 用于存储 Quill 实例
        let quillInstance = null;

        // 图片上传处理函数
        const handleImageUpload = () => {
            const input = document.createElement('input');
            input.type = 'file';
            input.accept = 'image/*';
            input.click();

            input.onchange = async (e) => {
                console.log('图片图片', e);
                const file = e.target.files[0];
                if (file) {

                    try {
                        // 上传图片axios
                        const response = await uploadImg(file);
                        const imageUrl = response;
                        console.log('response---',)
                        // insertImageToEditor(imageUrl);

                    } catch (error) {
                        console.error('图片上传失败', error);
                    }
                }
            };
        };

        // 文件上传处理函数
        const handleFileUpload = () => {
            const input = document.createElement('input');
            input.type = 'file';
            input.accept = '*/*'; // 接受所有类型的文件 .docx,.pdf
            input.click();

            input.onchange = async (e) => {
                const file = e.target.files[0];
                if (file) {
                    const maxSize = 10 * 1024 * 1024; // 10MB
                    if (file.size > maxSize) {
                        toast(t('sys.file-error-msg'), 'error');
                        return;
                    }
                    try {
                        const response = await uploadFile(file);
                        const fileUrl = response.data.url; // 假设返回的文件 URL 在 response.data
                        insertFileToEditor(fileUrl, file.name); // 插入文件链接到编辑器
                    } catch (error) {
                        console.error('文件上传失败', error);
                    }
                }
            };
        };

        // 将上传的图片插入编辑器
        const insertImageToEditor = (imageUrl) => {

            if (quillInstance) {
                const range = quillInstance.getSelection();
                quillInstance.insertEmbed(range.index, 'image', imageUrl);
            }
        };

        // 将上传的文件插入编辑器
        const insertFileToEditor = (fileUrl, fileName) => {
            if (quillInstance) {
                const range = quillInstance.getSelection();
                const link = `<a href="${fileUrl}" target="_blank">${fileName}</a>`;
                quillInstance.clipboard.dangerouslyPasteHTML(range.index, link); // 插入文件链接
            }
        };

        // 在编辑器准备好后，获取 Quill 实例
        const onEditorReady = (quill) => {
            quillInstance = quill; // 保存 quill 实例
            const toolbar = quill.getModule('toolbar');
            toolbar.addHandler('image', handleImageUpload); // 替换默认的图片上传行为
            toolbar.addHandler('link', handleFileUpload); // 添加自定义文件上传处理
        };

        const dataContainer = reactive({
            loading: false,
            activeName: 'first',
            tableData: {},
            dialogFormVisibleU: false,
            routeUrl: '',
            title: "", //商品名称
            description: "", //商品描述
            coverImg: "", //商品封面图片
            img: [], //商品图片
            price: '', //商品价格(售价)
            status: 1, //商品状态(默认0正常 1下架)
            goodPick: 1, //是否精选好物 0是 1不是
            specialOffer: 1, //是否特价商品 0是 1不是
            originalPrice: '', //原价
            discountRatio: 0.1, //折扣比例 0.1表示10%1折
            typeId: '', //商品类型id
            sceneId: '', //送礼场景id
            targetId: '', //送礼对象id
            sales: '',//库存
            descrition: '',//商品详情
            commissionPrice: '',//佣金比例
            isSelect: 1,//是否是好物 1是
            homeGoods: 1,//首页商品 1是
            isRecommend: 1,//每日推荐 1是
            brandId: '',//商品品牌
            buyReason: '',
            giftProductAttrList: [], //商品规格
            giftProductSkuList: [], //商品sku
            typeList: [],
            sceneList: [],
            targetList: [],
            percentage2: 0,
            guige: 1,
            specifdata: [],
            ruleId: '',
            propshow: false,
            guigeshow: true,
            propshow1: false,
            ruleshow: false,
            tableDataLoading1: false,
            tableDataLoading2: false,
            tableDataLoading3: false,
            ruleValue: [],
            attr: [],
            attrs: [],
            headerData: [],
            headerData2: [],
            valueData: [],
            valueData2: [],
            detailJson: [],
            inputValues: {
                inputValue0: '',
                inputValue1: '',
                inputValue2: '',
                inputValue3: '',
                inputValue4: '',
                inputValue5: ''
            },
            sku: [],
            releobject: {
                value: '',
                detail: ''
            },
            curRowIndex: 0,
            statusmain2: [{
                value: 1,
                label: '上架'
            },
            {
                value: 2,
                label: '下架'
            }
            ],
            positage: 0,
            isExpress: '',
            postagePrice: '',
            isExpressmain: [{
                value: 1,
                label: '普通商品需要发货'
            },
            {
                value: 2,
                label: '虚拟商品无需发货'
            },
            {
                value: 3,
                label: '门店核销无需发货'
            },
            {
                value: 4,
                label: '充值商品无需发货'
            }
            ],
            priceshow: false,
            isShow: true,
            valueArr: [],
            props: {
                value: 'id',
                label: 'name',
            },
            id: '',
            goodsId: '',

            circleShow: '',
            createAt: '',
            groupPlanId: '',
            isJiFenGoods: '',
            virtualCount: '',
            virtualSum: '',




        });


        /** 获取列表数据 */
        function dataSelect() {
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
            // 商品规格
            http.get('goods/info', {
                params: {}
            }, {
            }).then((res) => {
                console.log(res)

                dataContainer.specifdata = []
                let returnData = res.data
                dataContainer.specifdata = returnData
            })

        }
        dataSelect()
        init()
        // 获取商品信息
        function init() {
            dataContainer.goodsId = route.query.id
            http.get('goods/find', {
                params: {
                    id: dataContainer.goodsId
                }
            }, {
            }).then((res) => {
                console.log(res)

                console.log('data.data', res.data)
                let returnData = res.data;
                if (returnData.img) {
                    dataContainer.img = returnData.img.split(',')
                } else {
                    dataContainer.img = []
                }

                dataContainer.title = returnData.title
                dataContainer.id = returnData.id;

                dataContainer.buyReason = returnData.buyReason
                dataContainer.coverImg = returnData.coverImg
                dataContainer.title = returnData.title;
                dataContainer.commissionPrice = returnData.commissionPrice,
                    dataContainer.originalPrice = returnData.originalPrice;
                dataContainer.typeId = returnData.typeId;
                dataContainer.merchants = returnData.merchants;
                dataContainer.price = returnData.price;
                dataContainer.sales = returnData.sales;
                dataContainer.memberPrice = returnData.price;
                dataContainer.descrition = returnData.descrition;
                dataContainer.status = returnData.status;
                dataContainer.createAt = returnData.createAt;
                dataContainer.circleShow = returnData.circleShow;
                dataContainer.groupPlanId = returnData.groupPlanId;
                dataContainer.isJiFenGoods = returnData.isJiFenGoods;
                dataContainer.virtualCount = returnData.virtualCount;
                dataContainer.virtualSum = returnData.virtualSum;

                dataContainer.isSelect = returnData.isSelect;
                dataContainer.homeGoods = returnData.homeGoods;
                dataContainer.isRecommend = returnData.isRecommend;
                dataContainer.isExpress = returnData.isExpress;
                dataContainer.brandId = returnData.brandId;
                let label = JSON.parse(returnData.type.parentId)
                let value = JSON.parse(returnData.type.id)
                dataContainer.valueArr = [label, value]
                // this.postagePrice = returnData.postagePrice
                if (returnData.postagePrice) {
                    if (returnData.postagePrice == '') {
                        dataContainer.postagePrice = 0
                    } else {
                        dataContainer.postagePrice = returnData.postagePrice
                    }

                } else {
                    dataContainer.postagePrice = 0
                }

                if (dataContainer.postagePrice > 0) {
                    dataContainer.positage = 1
                    dataContainer.priceshow = true
                } else {
                    dataContainer.positage = 0
                    dataContainer.priceshow = false
                }
                if (returnData.attr) {
                    dataContainer.attr = returnData.attr
                }

                if (dataContainer.attr.length > 0) {
                    dataContainer.guige = 1
                    Triggerselect()
                    create2()
                    dataContainer.attrName = returnData.attr[0].attrName
                    dataContainer.attrValue = returnData.attr[0].attrValue
                    dataContainer.ruleId = returnData.attr[0].ruleId
                    dataContainer.goodsId = returnData.attr[0].goodsId
                    dataContainer.id = returnData.attr[0].id
                    dataContainer.isshow = true
                } else {
                    dataContainer.attrValue = returnData.attr.attrValue
                    dataContainer.guige = 0
                    echo(dataContainer.id)
                    dataContainer.ruleId = 0
                    dataContainer.sku = returnData.sku
                }
            })
        }
        // 商品规格
        function Triggerselect() {
            let id = route.query.id
            http.get('goods/findAttrValue', {
                params: {
                    goodsId: id
                }
            }, {
            }).then((res) => {
                console.log(res)

                let returnData = res.data;
                dataContainer.ruleValue = returnData.attrValue
                dataContainer.attrName = returnData.attrName
                dataContainer.ruleshow = true
            })


        }
        // 初始化立即生成
        function create2() {

            let id = route.query.id
            http.get('goods/formatAttr', {
                params: {
                    goodsId: id
                }
            }, {
            }).then((res) => {
                console.log(res)
                let returnData = res.data;
                dataContainer.headerData = returnData.header
                dataContainer.valueData = returnData.value
                dataContainer.propshow = true
                dataContainer.valueshow1 = false
                dataContainer.sku = returnData.value
                dataContainer.detailJson = returnData.value[0].detailJson.split(',')
            })




        }
        // 回显规格
        function echo(goodsId) {
            //  let id = route.query.id
            http.get('goods/formatAttr', {
                params: {
                    goodsId: goodsId
                }
            }, {
            }).then((res) => {

                let returnData = res.data;
                dataContainer.sku = returnData.value
                dataContainer.headerData2 = returnData.header
                dataContainer.valueData2 = returnData.value
                dataContainer.valueshow = false
                dataContainer.propshow1 = true
                dataContainer.guigeshow = false
                console.log(dataContainer.headerData2, dataContainer.valueData2)
            })

        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.coverImg = file.data.path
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
        function StairNoticeToU() {
            // if (dataContainer.title === '') {
            //     ElNotification({
            //         title: '提示',
            //         message: '请输入商品名称',
            //         type: 'warning',
            //     })
            //     return
            // }

            // if (dataContainer.img == '') {
            //     ElNotification({
            //         title: '提示',
            //         message: '请上传图片',
            //         type: 'warning',
            //     })
            //     return
            // }


            dataContainer.routeUrl = 'goods/update'
            http.post(dataContainer.routeUrl, {
                id: dataContainer.goodsId,
                img: dataContainer.img.toString(),
                title: dataContainer.title,
                typeId: dataContainer.typeId,
                merchants: '',
                originalPrice: dataContainer.originalPrice,
                price: dataContainer.price,
                memberPrice: dataContainer.price,
                sales: dataContainer.sales,
                status: dataContainer.status,
                coverImg: dataContainer.coverImg,
                descrition: dataContainer.descrition,
                commissionPrice: dataContainer.commissionPrice,
                isSelect: dataContainer.isSelect,
                homeGoods: dataContainer.homeGoods,
                buyReason: dataContainer.buyReason,
                isRecommend: dataContainer.isRecommend,
                isExpress: dataContainer.isExpress,
                postagePrice: dataContainer.postagePrice,
                sku: dataContainer.sku,
                attr: dataContainer.attr,
                brandId: dataContainer.brandId,
                createAt: dataContainer.createAt,
                circleShow: dataContainer.circleShow,
                groupPlanId: dataContainer.groupPlanId,
                isJiFenGoods: dataContainer.isJiFenGoods,
                virtualCount: dataContainer.virtualCount,
                virtualSum: dataContainer.virtualSum,



            }, {
            }).then((res) => {
                console.log(res)
                if (res.status == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            router.back()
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
        // 查询商品规格
        function selectTrigger(val) {
            dataContainer.tableDataLoading1 = true
            dataContainer.tableDataLoading3 = true

            http.get('selfGoodsRule/find', {
                params: {
                    id: val,
                }
            }, {
            }).then((res) => {
                console.log(res)
                let returnData = res.data;
                dataContainer.ruleValue = returnData.ruleValue
                dataContainer.attrName = returnData.ruleName
                dataContainer.ruleshow = true
                dataContainer.ruleId = returnData.id
                dataContainer.tableDataLoading3 = false
                create()
            })

        }
        // 是否多规格
        function guigeChange(val) {
            if (val == 1) {
                dataContainer.ruleId = ''
                dataContainer.guigeshow = true
                dataContainer.propshow1 = false
            } else {
                dataContainer.ruleId = 0
                dataContainer.isshow = true
                dataContainer.guigeshow = false
                dataContainer.propshow1 = true
                dataContainer.propshow = false
                dataContainer.ruleshow = false
                dataContainer.attr = []
                dataContainer.ruleValue = []
                guigeclect()
            }
        }
        // 单规格
        function guigeclect() {
            dataContainer.tableDataLoading2 = true
            if (dataContainer.originalPrice == '') {
                dataContainer.originalPrice = '0'
            }
            if (dataContainer.price == '') {
                dataContainer.price = '0'
            }
            http.get('goods/onlyFormatAttr', {
                params: {
                    originalPrice: dataContainer.originalPrice,
                    price: dataContainer.price,
                    memberPrice: dataContainer.memberPrice,
                    coverImg: dataContainer.coverImg,
                }
            }, {
            }).then((res) => {
                console.log(res)
                for (var i in res.data.value) {
                    res.data.value[i].stock = 0
                }

                let returnData = res.data;

                dataContainer.headerData2 = returnData.header
                dataContainer.valueData2 = returnData.value
                dataContainer.propshow = false
                dataContainer.propshow1 = true
                dataContainer.sku = returnData.value
                dataContainer.tableDataLoading2 = false




            })

        }
        // 是否包邮
        function agreeChange(val) {
            if (val == 1) {
                dataContainer.priceshow = true
                dataContainer.postagePrice = ''
            } else {
                dataContainer.priceshow = false
                dataContainer.postagePrice = 0
            }
        }
        function handleChangeF(value) {
            console.log('value', value)
            if (value == 2) {
                dataContainer.ruleId = 0
                dataContainer.guige = 0
                dataContainer.guigeshow = false
                dataContainer.propshow1 = true
                dataContainer.propshow = false
                dataContainer.ruleshow = false
                dataContainer.attr = []
                dataContainer.ruleValue = []
                guigeclect()
            }
        }
        // 删除未生成的 规格属性
        function deleterule(index) {
            dataContainer.ruleValue.splice(index, 1);
        }
        // 删除 规格属性值
        function handleClose(tag, j, item) {
            var detailarr = item.detail.split(',')
            detailarr.splice(j, 1);
            if (detailarr.length < 1) {
                ElMessage({
                    message: '规格值至少要有一个',
                    type: 'warning',
                    onClose: () => {
                    }
                })
                return
            } else {
                item.detail = String(detailarr)
            }
        }
        // 添加规格属性值
        function handleInputConfirm(index, item) {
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
            dataContainer.inputVisible = false;
        }
        // 生成新规格
        function btnToclick() {
            dataContainer.isshow = false
            dataContainer.releobject.value = ''
            dataContainer.releobject.detail = ''
        }
        // 立即生产规格
        function create() {
            dataContainer.tableDataLoading1 = true
            dataContainer.attr = []
            dataContainer.attr.push({
                attrName: dataContainer.attrName,
                attrValue: dataContainer.ruleValue,
                ruleId: dataContainer.ruleId
            })
            if (dataContainer.originalPrice == '') {
                dataContainer.originalPrice = '0'
            }
            if (dataContainer.price == '') {
                dataContainer.price = '0'
            }
            if (dataContainer.memberPrice == '') {
                dataContainer.memberPrice = '0'
            }

            let datas = dataContainer.attr[0]
            // datas.originalPrice = dataContainer.originalPrice.toString()
            // datas.price = dataContainer.price.toString()
            // datas.memberPrice = dataContainer.memberPrice.toString()
            // datas.coverImg = dataContainer.coverImg
            console.log('dataContainer.attr', datas)
            http.post('goods/isFormatAttr?coverImg=' + dataContainer.coverImg + '&price=' + dataContainer.price + '&memberPrice=' + dataContainer.memberPrice + '&originalPrice=' + dataContainer.originalPrice, datas, {
            }).then((res) => {
                console.log(res)
                if (dataContainer.isExpress == 2) {
                    for (var i in res.data.value) {
                        res.data.value[i].stock = 0
                    }
                }
                let returnData = res.data;
                dataContainer.headerData = returnData.header
                dataContainer.valueData = returnData.value
                dataContainer.propshow = true
                dataContainer.propshow1 = false
                dataContainer.sku = returnData.value
                dataContainer.detailJson = returnData.value[0].detailJson.split(',')
                dataContainer.tableDataLoading1 = false
                dataContainer.isshow = true
            })
        }
        // 确定 新增规格
        function speciTo() {
            if (dataContainer.releobject.value == '') {

                ElMessage({
                    message: '请输入规格',
                    type: 'warning',
                    onClose: () => {
                    }
                })
                return
            }
            if (dataContainer.releobject.detail == '') {
                ElMessage({
                    message: '请输入规格值',
                    type: 'warning',
                    onClose: () => {
                    }
                })
                return
            }
            dataContainer.ruleValue.push({
                value: dataContainer.releobject.value,
                detail: dataContainer.releobject.detail
            });
            dataContainer.isshow = true
            dataContainer.releobject.value = ''
            dataContainer.releobject.detail = ''
        }
        // 取消 新增规格
        function speciTotwo() {
            dataContainer.isshow = true
            dataContainer.releobject.value = ''
            dataContainer.releobject.detail = ''
        }
        // 上传图片
        function handleAvatarSuccess(file) {
            if (dataContainer.curRowIndex == 0) {
                dataContainer.skuImg = file.data.path;
                dataContainer.valueData[0].skuImg = dataContainer.skuImg
                return
            } else {
                dataContainer.skuImg = file.data.path;
                dataContainer.valueData[dataContainer.curRowIndex].skuImg = dataContainer.skuImg
            }
        }
        // 图标上传
        function handleAvatarSuccess3(file) {
            dataContainer.skuImg = file.data.path;
            dataContainer.valueData2[0].skuImg = dataContainer.skuImg
        }
        // 删除已生成的 商品属性
        function deleter(index) {
            let length = dataContainer.sku.length
            if (length == 1) {
                ElMessage({
                    message: '属性至少要有一个',
                    type: 'warning',
                    onClose: () => {
                    }
                })

                return
            } else {
                dataContainer.sku.splice(index, 1);
            }
        }
        function handleChange1(value) {
            console.log(value, '--------', dataContainer.valueArr)
            dataContainer.valueArr.forEach(element => {
                dataContainer.typeId = element;
            });
        }


        /** 获取列表数据 */

        function isAuth(res) {
            return userApi.isAuth(res)
        }
        // 返回上一页
        function prev() {
            router.back()
        }
        function uploadImg(file) {
            const formData = new FormData();
            formData.append('file', file);
            http.post("/file/upload", formData, {
                headers: {
                    'Content-Type': 'multipart/form-data'
                }
            }).then((res) => {
                console.log(res)
                insertImageToEditor(res.data.path);

            });
        }
        function uploadFile(file) {
            const formData = new FormData();
            formData.append('file', file);
            http.post("/upload/file", formData, {
                headers: {
                    'Content-Type': 'multipart/form-data'
                }
            });
        }

        return {
            isAuth,
            prev,
            dataContainer,
            dataSelect,
            init,
            StairNoticeToU,
            handleAvatarSuccess1,
            handleUploadSuccess4,
            onprogress2,
            clear2,
            guigeChange,
            guigeclect,
            selectTrigger,
            agreeChange,
            handleChangeF,
            deleterule,
            handleClose,
            handleInputConfirm,
            btnToclick,
            create,
            speciTo,
            speciTotwo,
            handleAvatarSuccess,
            handleAvatarSuccess3,
            deleter,
            handleChange1,
            Triggerselect,
            create2,
            echo,
            editorOptions,
            onEditorReady,
            handleImageUpload,
            insertFileToEditor,
            uploadImg,
            uploadFile,



        };
    },
});
</script>



<style lang="scss" scoped>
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

.chesks .el-checkbox__label {
    width: 100% !important;
}

.main-cont {
    max-width: 100%;
    min-width: 80%;
    padding-bottom: 5%;
    background-color: #fff;
}

.tinymce-container {
    position: relative;
    line-height: normal;
}

//   .tinymce-container>>>.mce-fullscreen {
//     z-index: 10000;
//   }

// .tinymce-textarea {
//     visibility: ;
//     z-index: -1;
// }

.hide .el-upload--picture-card {
    display: none;
}

.margin15 {
    margin-right: 15px;
    margin-top: 10px;
}

.ruleitem {
    padding-left: 10px;
    margin-top: 15px;
}

.ruleitem .ruleicon {
    position: relative;
    top: 3px;
    left: 2px;
    width: 1.2em;
    height: 1.2em;
}

.el-tag+.el-tag {
    margin-left: 10px;
}

.button-new-tag {
    height: 32px;
    line-height: 31px;
    padding-top: 0;
    padding-bottom: 0;
    border-radius: 4px;
    border-top-left-radius: 0;
    border-bottom-left-radius: 0;
    background-color: #f5f7fa;
    position: relative;
    left: -5px;
    border-color: #dcdfe6;
    border: 1px solid #dcdfe6;
}

.input-new-tag {
    width: 90px;
    margin-left: 10px;
    vertical-align: bottom;
}

.el-input--small .el-input__inner {
    border-top-right-radius: 0;
    border-bottom-right-radius: 0;
}

.el-table--enable-row-transition .el-table__body td {
    text-align: center;
}

.imgWrap .avatar-uploader .el-upload {
    width: 60px;
}

.el-table .cell {
    text-align: center !important;
}

.el-tag--medium {
    margin-right: 10px;
}

/* ```````````` */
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
}

.bqList {
    padding: 4px 14px;
    margin: 4px;
    border: 1px solid #efefef;
    font-size: 12px;
    color: #999;
    border-radius: 4px;
    margin-right: 15px;
}

.delss {
    display: none;
    position: relative;
}

.delss .el-icon-delete {
    position: absolute;
    top: 0;
}

.bqList:hover .delss {
    display: initial;
    opacity: 0.5;

}

.tj {
    padding: 6px !important;
    margin: 4px;
    font-size: 12px;
    border: 1px solid #ccc;
    border-radius: 4px;
}

.deletesB {
    position: absolute;
    right: -10px;
    top: -10px;
    padding: 5px;
    /* background: #efefef;
		border: 1px solid #999; */
    border-radius: 50%;
    height: 30px;
    width: 30px;
    opacity: 0.8;
}
</style>
