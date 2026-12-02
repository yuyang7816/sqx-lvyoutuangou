<template>
    <div class="page-container">
        <el-tabs v-model="dataContainer.activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="分类管理" name="first">
                <div style="text-align: right;margin: 20px;">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeU()"
                        :disabled="!isAuth('materialsList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="name" label="名称"></el-table-column>
                    <el-table-column prop="sort" label="排序" width="100"></el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)"
                                :disabled="!isAuth('materialsList:update')" style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row)"
                                :disabled="!isAuth('materialsList:delete')" style="margin: 5px;">删除</el-button>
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
            <el-tab-pane label="文章管理" name="second">
                <div style="margin: 5px;">
                    <span>分类: </span>
                    <el-select v-model="dataContainer.helpClassifyIdT" placeholder="请选择分类" style="width: 200px;"
                        @change="handleSearchW()">
                        <el-option v-for="(item, index) in dataContainer.tableData.records" :key="index"
                            :label="item.name" :value="item.id" />
                    </el-select>
                    <el-button size="small" type="primary" plain @click="handleSearchW()"
                        style="margin:5px;">刷新</el-button>
                    <el-button size="small" type="primary" @click="addChangeW()" style="margin:5px;"
                        :disabled="!isAuth('materialsList:add')">添加</el-button>
                </div>
                <el-table :data="dataContainer.tableDataW.records" v-loading="dataContainer.loading"
                    style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="title" label="标题"></el-table-column>
                    <el-table-column prop="content" label="内容"></el-table-column>
                    <el-table-column prop="sort" label="排序" width="100"></el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeW(scope.row)"
                                :disabled="!isAuth('materialsList:update')" style="margin: 5px;">修改</el-button>
                            <el-button size="small" type="danger" @click="handleDeleteW(scope.row)"
                                :disabled="!isAuth('materialsList:delete')" style="margin: 5px;">删除</el-button>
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
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataW.total">
                    </el-pagination>
                </div>
            </el-tab-pane>
            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">分类：</span>
                    <el-input style="width:50%;" v-model="dataContainer.helpClassifyName" type="text"
                        placeholder="请输入名称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.helpClassifyName" type="text"
                        placeholder="请输入名称"></el-input>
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
            <!-- 添加/修改 文章弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleW" :title="dataContainer.titles" width="80%" center>
                <div style="margin: 5px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">分类： </span>
                    <el-select v-model="dataContainer.helpClassifyId" placeholder="请选择分类" style="width: 50%;">
                        <el-option v-for="(item, index) in dataContainer.tableData.records" :key="index"
                            :label="item.name" :value="item.id" />
                    </el-select>
                </div>
                <div style="margin: 5px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">标题： </span>
                    <el-input style="width:50%;" v-model="dataContainer.helpWordTitle" type="text"
                        placeholder="请输入标题"></el-input>
                </div>
                <div style="margin: 5px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
                    <el-input style="width:50%;" v-model="dataContainer.sort" type="text"
                        placeholder="请输入排序"></el-input>
                </div>
                <div style="margin: 5px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">内容：</span>
                    <!-- <el-input style="width:50%;" v-model="dataContainer.helpWordContent" type="text"
                        placeholder="请输入内容"></el-input> -->
                    <div style="width:50%;display: inline-block;">
                        <QuillEditor v-model:content="dataContainer.helpWordContent" contentType="html"
                            :options="editorOptions" @ready="onEditorReady" style="min-height: 300px;" />
                    </div>
                </div>

                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleW = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToW" style="margin: 10px;">确认</el-button>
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
import { userDataStore } from '@/store/user';
import { toTree, unfoldTreeList } from '@/common/treeTools';
import DefinScrollbar from '@/components/definScrollbar.vue';
import { messageSuccess, messageError } from '@/action/messagePrompt';
import { findTag, deleteTags } from '@/action/tagListTools';
import { QuillEditor } from '@vueup/vue-quill';
import '@vueup/vue-quill/dist/vue-quill.snow.css';
import http from '@/http/request.js';
import userApi from '@/http/user.js';
export default defineComponent({
    components: {
        SvgIcon,
        DefinScrollbar,
        QuillEditor,
    },
    setup() {
        let userData = userDataStore();
        const router = useRouter();
        const route = useRoute();
        const url = ''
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
            tableDataW: {},
            page: 1,
            limit: 10,
            classify: 1,
            dialogFormVisibleU: false,
            titles: '添加',
            helpClassifyId: 0,
            helpClassifyName: "",
            sort: 0,
            parentId: 0,
            helpClassifyIdT: '',
            helpClassifyId: '',
            dialogFormVisibleW: false,
            helpWordId: '',
            helpWordTitle: '',
            helpWordContent: '',


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '分类管理') {
                dataSelect();
            }
            if (event.srcElement.innerText == '文章管理') {
                dataContainer.helpClassifyIdT = dataContainer.tableData.records[0].id
                dataSelectW();
            }
        }
        /**
         * 搜索 分类
         */
        function handleSearch() {
            dataContainer.page = 1
            dataSelect();
        }
        /** 获取分类列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.post('/admin/helpCategory/page', {

                page: dataContainer.page,
                limit: dataContainer.limit,
                helpClassifyName: '',
                parentId: 0,
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                let returnData = res.data
                dataContainer.tableData = returnData
            })
        }
        function handleSearchW() {
            dataContainer.page = 1
            dataSelectW();
        }
        /** 获取分类列表数据 */
        function dataSelectW() {
            dataContainer.loading = true
            http.post('/admin/helpArticle/page', {

                page: dataContainer.page,
                limit: dataContainer.limit,
                categoryId: dataContainer.helpClassifyIdT,
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                let returnData = res.data
                dataContainer.tableDataW = returnData
            })
        }
        dataSelect();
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
                params: {
                    id: row.id,
                    state: row.state,
                }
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
         * 添加、修改 分类弹框 
         */
        function addChangeU(row) {
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.helpClassifyId = row.id
                dataContainer.helpClassifyName = row.name
                dataContainer.parentId = row.clientType
                dataContainer.sort = row.sort
            } else {
                dataContainer.titles = '添加'
                dataContainer.helpClassifyId = ''
                dataContainer.helpClassifyName = ''
                dataContainer.parentId = 0
                dataContainer.sort = ''
            }
            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data.path
        }
        function StairNoticeToU() {

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = '/admin/helpCategory/save'
            } else {
                dataContainer.routeUrl = '/admin/helpCategory/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.helpClassifyId,
                name: dataContainer.helpClassifyName,
                clientType: dataContainer.parentId,
                sort: dataContainer.sort,
            }, {}).then((res) => {
                console.log(res)
                dataContainer.loading = false;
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
        /** 删除分类 */
        function handleDelete(data) {

            http.post('/admin/helpCategory/delete', {
                helpClassifyId: data.helpClassifyId
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('删除成功');
                    dataSelect();
                } else {
                    messageError(res.msg);
                }
            })
        }
        /**
         * 添加、修改 文章弹框 
         */
        function addChangeW(row) {
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.helpClassifyId = row.categoryId
                dataContainer.helpWordId = row.id
                dataContainer.helpWordTitle = row.title
                dataContainer.helpWordContent = row.content

                dataContainer.sort = row.sort
            } else {
                dataContainer.titles = '添加'
                dataContainer.helpWordId = ''
                dataContainer.helpClassifyId = dataContainer.helpClassifyIdT
                dataContainer.helpWordTitle = ''
                dataContainer.helpWordContent = ''
                dataContainer.sort = ''
            }
            dataContainer.dialogFormVisibleW = true


        }
        function StairNoticeToW() {
            if (dataContainer.helpWordTitle === '' || dataContainer.helpWordTitle == null) {
                ElNotification({
                    title: '提示',
                    message: '请输入标题',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.helpWordContent === '' || dataContainer.helpWordContent == null) {
                ElNotification({
                    title: '提示',
                    message: '请输入内容',
                    type: 'warning',
                })
                return
            }
            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = '/admin/helpArticle/save'
            } else {
                dataContainer.routeUrl = '/admin/helpArticle/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.helpWordId,
                categoryId: dataContainer.helpClassifyId,
                title: dataContainer.helpWordTitle,
                content: dataContainer.helpWordContent,
                sort: dataContainer.sort,
            }, {}).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleW = false
                            dataSelectW()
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
        /** 删除文章 */
        function handleDeleteW(data) {

            http.post('/admin/helpArticle/delete', {
                id: data.id
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('删除成功');
                    dataSelectW();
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
            changeBtn,
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            dataSelectW,
            handleSearchW,
            addChangeW,
            StairNoticeToW,
            handleDeleteW,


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

.editor-container {
    width: 50%;
    max-height: 100%;
    overflow-y: auto;
    border: 1px solid #d8d8d8;
}

.ql-.ql-toolbar.ql-snow {
    width: 50% !important;

}
</style>
