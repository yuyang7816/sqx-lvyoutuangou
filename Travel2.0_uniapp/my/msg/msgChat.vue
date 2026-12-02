<template>
	<view class="">
		<view class="container_box">
			<view class="msgList" v-for="item,index in list" :key="index">
				<!-- <image src="/my/static/tongzhi.png" mode="" style="width: 88rpx;height: 88rpx;border-radius: 50%;"></image> -->
				<view class="margin-left-xs" style="width: calc(100% - 0rpx);">
					<view class="flex align-center justify-between">
						<view class="f28">{{item.title||''}}</view>
						<view class="f24 c99">{{item.createTime.slice(0,15)||''}}</view>
					</view>
					<view class="f24 c99" style="margin-top: 6rpx;">{{item.content?item.content : '暂无消息'}}</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="list.length>0" />
			<empty v-if="list.length==0"></empty>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance,
		computed
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();

	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const list = reactive([]);
	//通知消息
	const getTzMsg = () => {
		let data = {
			page: page.value,
			limit: limit.value
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson("/app/messages/page", data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					list.splice(0, list.length, ...res.data.records);
				} else {
					list.push(...res.data.records);
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	onLoad(option => {
		getTzMsg()
	})

	onPullDownRefresh(() => {
		page.value = 1;
		getTzMsg();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getTzMsg();
		}
	});
</script>

<style lang="scss" scoped>
	.container_box {
		margin-top: 2%;
	}

	.msgList {
		width: calc(100% - 100rpx);
		margin: auto;
		background-color: #FFFFFF;
		border-radius: 18rpx;
		margin-bottom: 20rpx;
		// display: flex;
		// align-items: center;
		padding: 20rpx;
	}
</style>