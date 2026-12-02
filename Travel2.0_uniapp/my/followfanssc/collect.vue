<template>
	<view>
		<!-- #ifndef H5 -->
		<up-navbar title="我的收藏" :autoBack="true"></up-navbar>
		<!-- #endif -->
		<view class="container_box">
			<shopContainer :list="myList"></shopContainer>
		</view>
		<up-loadmore :status="status" v-if="myList.length>0" />
		<empty v-if="myList.length==0"></empty>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	import shopContainer from "../followfanssc/components/shopContainer.vue"
	const {
		proxy
	} = getCurrentInstance();

	// ��ҳ��
	const totalPages = ref(1);
	// ҳ��
	const page = ref(1);
	const limit = ref(10);
	//����״̬
	const status = ref('loadmore');

	const myList = reactive([])


	// ��ȡ�ҵ��ղ��б�
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			collectType: 1,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/collect/list', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					myList.splice(0, myList.length, ...res.data.records);
				} else {
					myList.push(...res.data.records);
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	}
	onLoad(option => {
		getList()
	});
	onShow(() => {});
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getList();
		}
	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #F2F2F2;
	}

	.container_box {
		/* #ifdef MP-WEIXIN */
		margin-top: 200rpx;
		/* #endif */
		/* #ifdef APP */
		margin-top: 200rpx;
		/* #endif */
		/* #ifdef H5 */
		margin-top: 30rpx;
		/* #endif */
		
		
		padding: 0 30rpx;
	}
</style>