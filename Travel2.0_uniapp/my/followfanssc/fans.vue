<template>
	<view class="container_page">
		<!-- #ifndef H5 -->
		<up-navbar title="我的粉丝" :autoBack="true"></up-navbar>
		<!-- #endif -->
		<view class="container_box">
			<view class="flex justify-between align-center"
				style="width: calc(100% - 60rpx);margin: auto;margin-bottom: 50rpx;" v-for="item,index in orderList"
				:key="index">
				<view class="flex justify-between align-center"
					@click="routeGo('/subpackage/destination/dynamicPage?userId='+item.userId)">
					<image :src="item.userAvatar?item.userAvatar:'../../static/logo.png'" mode=""
						style="width: 88rpx;height: 88rpx;border-radius: 50%;"></image>
					<view class="padding-left-sm">
						<view class="f30">{{hideMiddleDigits(item.userName) || '匿名'}}</view>
						<view class="f26 c99 padding-top-xs">{{item.createTime.slice(0,10) || '暂无'}}</view>
					</view>
				</view>
				<view class="gzBtn_" v-if="item.follow == false" @click="followUser(item)">
					<view class="f26">关注</view>
				</view>
				<view class="gzBtn" @click="followUser(item)" v-if="item.follow == true">
					<view class="f26">互相关注</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="orderList.length>0" />
			<empty v-if="orderList.length==0"></empty>
		</view>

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

	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 订单列表
	const orderList = reactive([])

	// 关注/取关用户
	const followUser = (item) => {
		if (item.follow == false) {
			follMoth(item, '已关注')
		} else {
			uni.showModal({
				title: '提示',
				content: '确认取关当前用户吗?',
				success: function(res) {
					if (res.confirm) {
						follMoth(item, '取关成功')
					}
				}
			})
		}
	};

	const follMoth = (item, type) => {
		let data = {
			userId: uni.getStorageSync('userId'),
			byUserId: item.userId
		};
		proxy.$http.postJson('/app/follow/save', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: type,
					icon: 'none'
				})
				setTimeout(() => {
					getList()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	// 获取我的粉丝列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/follow/fansList', data).then(res => {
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
					orderList.splice(0, orderList.length, ...res.data.records);
				} else {
					orderList.push(...res.data.records);
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 判断是否为手机号
	const isPhoneNumber = (phone) => {
		// 定义手机号的正则表达式，这里以中国大陆手机号为例
		const regex = /^1[3-9]\d{9}$/;
		return regex.test(phone);
	};
	// 是手机号则隐藏中间四位
	const hideMiddleDigits = (phone) => {
		if (isPhoneNumber(phone)) {
			// 隐藏中间4位，用*代替
			return phone.replace(/(\d{3})\d{4}(\d{4})/, '$1****$2');
		} else {
			// 如果不是手机号，直接返回原字符串
			return phone;
		}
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
		background-color: #FFFFFF !important;
	}


	.container_box {
		background-color: #FFFFFF;
		width: 100%;
		/* #ifdef MP-WEIXIN */
		margin-top: 180rpx;
		/* #endif */
		/* #ifdef APP */
		padding-top: 180rpx;
		/* #endif */
		/* #ifdef H5 */
		margin-top: 30rpx;
		/* #endif */
		padding-bottom: 1rpx;
	}

	.gzBtn_ {
		width: 144rpx;
		height: 60rpx;
		color: #FFFFFF;
		border-radius: 30rpx;
		text-align: center;
		line-height: 65rpx;
		background-color: #4CB6FF;
	}

	.gzBtn {
		width: 144rpx;
		height: 60rpx;
		color: #CCCCCC;
		border-radius: 30rpx;
		border: solid #CCCCCC 1rpx;
		text-align: center;
		line-height: 65rpx;
	}

	.container {
		background-color: #FFFFFF;
		// background-color: #8eabbe;
	}
</style>