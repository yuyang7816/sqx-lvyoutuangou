<template>
	<view class="">
		<view class="container_box">
			<view
				style="width: calc(100% - 120rpx);margin: auto;margin-bottom: 20rpx;background-color: #FFFFFF;border-radius: 12rpx;padding: 30rpx;"
				v-for="(item,index) in myList" @click="routeGo('/pages/destination/destinationDet?talkId='+item.talkId)">
				<view class="flex align-center justify-between margin-bottom">
					<view class="flex align-center ">
						<image :src="item.userEntity&&item.userEntity.avatar?item.userEntity.avatar:'/static/logo.png'"
							mode="aspectFill" style="width: 74rpx;height: 74rpx;border-radius: 50%;"></image>
						<view class="margin-left-xs">
							<view class="f26">{{item.userEntity&&item.userEntity.userName?item.userEntity.userName:'匿名'}}</view>
							<view style="color: #999999;font-size: 24rpx;">{{item.createTime}}</view>
						</view>
					</view>
					<view class="flex align-center" v-if="item.city">
						<image src="/static/image/mdd/dizhi.png" mode="" style="width: 25rpx;height: 30rpx;"></image>
						<view style="color: #1C1C1C;font-size: 24rpx;margin-left: 8rpx;">{{item.city || ''}}</view>
					</view>
				</view>
				<view class="f30 text-bold padding-bottom-xs">{{item.title}}</view>
				<view class="f26 c33 padding-bottom-lg">{{item.content}}</view>
				<view class="">
					<view class="" v-if="item.img">
						<image :src="img" mode="aspectFill" class="addimage" v-for="(img,imgIndex) in item.img.split(',')"></image>
					</view>
					<view class="" v-if="item.videoUrl">
							<image src="/static/image/index/sp.png" mode="aspectFill" class="addimage" v-for="(img,imgIndex) in item.videoUrl.split(',')">
						</image>
						<!-- <video :src="img" v-for="(img,imgIndex) in item.videoUrl.split(',')" class="addimage" object-fit="cover"
							@click="handleItemClick(item)" :controls="false" :show-center-play-btn="false"></video> -->
					</view>
				</view>
				<view class="orderList_" v-if="item.orderInfo&&Object.keys(item.orderInfo).length > 0">
					<view style="border: 1rpx solid #EEEEEE;margin: 20rpx 0;"></view>
					<view class="flex align-center justify-between" style="width: 100%;">
						<image :src="item.travelBaseInfo&&item.travelBaseInfo.imgUrl?item.travelBaseInfo.imgUrl:'/static/logo.png'"
							mode="aspectFill" style="width: 150rpx;height: 150rpx;border-radius: 24rpx;margin-right: 15rpx;">
						</image>
						<view style="width: calc(100% - 160rpx);">
							<view class="f30 text-cut2">{{item.travelBaseInfo.title || ''}}</view>
							<view class="f26 padding-top-xs">
								出行日期：{{item.travelTimePeriod&&item.travelTimePeriod.startTime?items.travelTimePeriod.startTime.slice(5,10):''}}&nbsp;-&nbsp;{{item.travelTimePeriod&&item.travelTimePeriod.endTime?items.travelTimePeriod.endTime.slice(5,10):''}}
							</view>
							<view class="">
								<text class="f24">实付：</text><text class="f24 text-bold CF33">￥</text><text
									class="f32 text-bold CF33">{{item.orderInfo.payMoney || '0'}}</text>
							</view>
						</view>
					</view>
				</view>
				<view class="flex align-center justify-end">
					<view class="flex align-center margin-left" @click.stop="deleteTalk(item)">
						<image src="/my/static/shanchu.png" mode="" style="width: 34rpx;height: 34rpx;"></image>
						<view style="color: #1C1C1C;font-size: 24rpx;margin-left: 8rpx;">删除</view>
					</view>
				</view>
			</view>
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
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 订单列表
	const myList = reactive([])
	const avatar = ref('');
	const userName = ref('');

	// 动态详情跳转
	const handleItemClick = (item) => {
		uni.navigateTo({
			url: '/pages/destination/destinationDet?talkId=' + item.talkId
		})
	};
	// 删除动态
	const deleteTalk = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认删除当前动态吗？删除后不可恢复',
			success: function(res) {
				if (res.confirm) {
					let data = {
						talkId: item.talkId
					};
					uni.showLoading({
						title: '删除动态中...'
					})
					proxy.$http.get('/app/talk/delete', data).then(res => {
						uni.stopPullDownRefresh()
						uni.hideLoading();
						if (res.code == 0) {
							uni.showToast({
								title: '删除成功',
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
					console.log('用户点击确定');
				} else if (res.cancel) {
					console.log('用户点击取消');
				}
			}
		});
	};
	// 获取我的动态列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId')
		};
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/talk/page', data).then(res => {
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
		if (uni.getStorageSync('avatar')) {
			avatar.value = uni.getStorageSync('avatar')
		} else {
			avatar.value = '/static/logo.png'
		}
		// if (uni.getStorageSync('userName')) {
		// 	userName.value = uni.getStorageSync('userName')
		// } else {
		// 	userName.value = '未知'
		// }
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

<style lang="scss">
	page {
		background-color: #F2F6FC;
	}

	.orderList_ {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: 100%;
		margin: auto;
		// padding: 20rpx 0;
		// margin-bottom: 20rpx;
	}

	.container_box {
		width: 100%;
		/* #ifdef MP-WEIXIN */
		margin-top: 18rpx;
		/* #endif */
		/* #ifdef APP */
		margin-top: 18rpx;
		/* #endif */
		/* #ifdef H5 */
		margin-top: 30rpx;
		/* #endif */
	}

	.addimage {
		border-radius: 12rpx;
		background-color: #F5F5F5;
		width: 150rpx;
		height: 150rpx;
		text-align: center;
		overflow: hidden;
		margin-right: 10rpx;
	}

	.addimage:nth-child(4n) {
		margin-right: 0 !important;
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