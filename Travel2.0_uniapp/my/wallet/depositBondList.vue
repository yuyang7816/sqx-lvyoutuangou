<template>
	<view style="text-align: left;padding-bottom: 10rpx;">
		<view v-for="(item, index) in list" :key="index" class="item">
			<view>
				<!-- <view style="margin-bottom: 8upx;display: flex;justify-content: space-between;">
					<text style="margin-bottom: 8upx;color: #557EFD" v-if="item.state==1"> 提现成功</text>
					<text style="margin-bottom: 8upx;color: #557EFD" v-if="item.state==0"> 提现中</text>
					<text style="margin-bottom: 8upx;color: #e10a07" v-if="item.state==-1"> 提现失败</text>
					<text style="color: #ecd4b4;font-size: 32upx;font-weight: 600"> ￥{{item.amount || ''}}</text>
				</view> -->
				<view style="color: #999999;font-size: 28upx;">
					<view style="margin-bottom: 8upx"> {{item.title || ''}}</view>
					<view style="margin-bottom: 8upx"> {{item.description || ''}}</view>
					<view style="margin-bottom: 8upx"> 创建时间：{{item.createTime || ''}}</view>
				</view>
			</view>
		</view>
		<empty v-if="list.length === 0" contont="暂无明细"></empty>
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
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	const list = reactive([]);
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	onLoad(option => {
		getList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			getList();
		}
	});
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.postJson('/app/depositTransaction/page', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				pages.value = res.data.pages
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.records)
				} else {
					list.push(...res.data.records)
				}
			}
		})
	};
</script>

<style lang='scss'>
	page {
		background: #F5F5F5;
	}

	.item {
		background: #FFFFFF;
		padding: 32rpx;
		margin: 32rpx;
		font-size: 28rpx;
		/* box-shadow: 7px 9px 34px rgba(0, 0, 0, 0.1); */
		border-radius: 16upx;
	}
</style>