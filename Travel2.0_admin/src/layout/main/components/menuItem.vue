<script>
import { reactive, toRef } from 'vue';
import SvgIcon from '@/components/svgIcon/index.vue';
import { useRouter, useRoute } from 'vue-router';
import linkItem from './linkItem.vue';

export default {
    name: 'MenuItem',
    components: {
        SvgIcon,
        linkItem,
    },
    props: {
        /** 所显示的数据列表 */
        dataInfo: {
            type: Object,
            default: () => {
                return {};
            },
        },
    },
    setup(props) {
        const router = useRouter();
        const route = useRoute();
        const dataContainer = reactive({
            dataInfo: toRef(props, 'dataInfo'),
        });

        /** 跳转相应链接 */
        function handleClick(params) {
            console.log('菜单', dataContainer.dataInfo)
            // console.log(params,'-------',params.url,'===',params.isLink)
            // if (!params.path) return;
            /** 如果是一个链接的话直接跳转 */
            if (params.isLink) {
                window.open(params.url);
            } else {
                console.log(params, '-------', params.url, '===', params.isLink)
                router.push(params.url);
            }
        }
        return {
            dataContainer,
            handleClick,
            route,
        };
    },
};
</script>

<template>
    <div class="menu-item-container">
        <!-- 没有子目录的 -->

        <el-menu-item v-if="!dataContainer.dataInfo.list || dataContainer.dataInfo.list.length == 0"
            :index="dataContainer.dataInfo.url" :class="{
                'is-active': dataContainer.dataInfo.url == route.url,
            }" @click="handleClick(dataContainer.dataInfo)">
            <el-badge class="item" :value="3">
                <SvgIcon
                    :style="'width:18px;height:18px;margin:3px 5px;display: inline-block;position: relative;top: 2px;'"
                    :name="dataContainer.dataInfo.icon"></SvgIcon>
                {{ dataContainer.dataInfo.name }}
            </el-badge>
            <!-- <div v-else>
                <SvgIcon :style="'width:18px;height:18px;margin:3px 5px'" :name="dataContainer.dataInfo.icon"></SvgIcon>
            {{ dataContainer.dataInfo.name }}
              </div> -->



            <!-- <SvgIcon :style="'width:18px;height:18px;margin:3px 5px'" :name="dataContainer.dataInfo.icon"></SvgIcon>
            {{ dataContainer.dataInfo.name }} -->
        </el-menu-item>

        <!-- 有子目录且父节点不可点击 -->
        <el-sub-menu v-else :index="dataContainer.dataInfo.name">
            <template #title>
                <SvgIcon :style="'width:25px;height:25px;margin:0px 5px'" :name="dataContainer.dataInfo.icon">
                </SvgIcon>
                {{ dataContainer.dataInfo.name }}
                <linkItem :dataInfo="dataContainer.dataInfo.url"></linkItem>
            </template>
            <MenuItem v-for="(item, index) in dataContainer.dataInfo.list" :key="item.url" :dataInfo="item">
            </MenuItem>

        </el-sub-menu>
    </div>
</template>

<style scoped lang="scss">
.menu-item-container {
    height: fit-content;
    width: 100%;
}

.el-menu-item {
    .item {
        :deep(.is-fixed) {
            right: 0px !important;
            top: 3px !important;

        }
    }
}
</style>
