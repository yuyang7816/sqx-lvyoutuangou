<template>
	<view class="container">
		<image src="https://tu.mianyazuju.com/2026/01/05/c9b465d3-b625-4908-88e8-c7184cbcb0e0.png" mode="" class="backimg">
		</image>
		<view class="top">
			<view class="zymsg">
				<view class="flex align-center margin-left">
					<view class="picture">
						<image :src="userInfo.avatar?userInfo.avatar:'../../static/logo.png'" mode=""></image>
					</view>
					<view class="cFF">
						<view class="f42 text-bold padding-bottom-xs">{{firmInfo.name || '匿名'}}</view>
						<view class="f22" v-if="userInfo.invitationCode">ID:{{userInfo.invitationCode}}</view>
					</view>
				</view>
				<view class="flex align-center justify-between"
					style="width: calc(100% - 80rpx);margin: auto;margin-top: 10rpx;">
					<view class="flex cFF" style="align-items: baseline;">
						<view class="f24">关注 <text class="text-bold f32">{{firmInfo.followNum||'0'}}</text></view>
						<view class="margin-lr" style="border-left: .5rpx solid #C9C9C9;height: 16rpx;"></view>
						<view class="f24">粉丝 <text class="text-bold f32">{{firmInfo.fansNum||'0'}}</text></view>
						<view class="margin-lr" style="border-left: .5rpx solid #C9C9C9;height: 16rpx;"></view>
						<view class="f24">获赞 <text class="text-bold f32">{{firmInfo.likeNum||'0'}}</text></view>
					</view>
					<template v-if="userId != firmInfo.userId">
						<view class="gzbtn" v-if="firmInfo.hasFollow == false" @click="followUser">关注</view>
						<view class="gzbtn" v-if="firmInfo.hasFollow == true" @click="followUser">已关注</view>
					</template>

				</view>
				<view
					style="background-color: #FFFFFF;width: 100%;border-radius: 40rpx 40rpx 0 0;width: 100%;margin-top: 40rpx;">
					<view class="shop-tab" style="width: 100%;">
						<view :class="shopIndex == 0?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(0)">
							<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 0"></image>
							<view class="shop-text">TA的活动</view>
						</view>
						<view :class="shopIndex == 1?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(1)">
							<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 1"></image>
							<view class="shop-text">TA的动态</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view style="width: calc(100% - 60rpx);margin: auto;position: relative;z-index: 4;padding-top: 77%;">
			<view class="orderList" v-for="item,index in fbList" :key="index" v-if="shopIndex == 0"
				@click="routerGo('/subpackage/activity/activityDet?baseInfoId='+item.id)">
				<view class="flex align-center justify-between">
					<image :src="item.imgUrl?item.imgUrl:'/static/logo.png'" mode=""
						style="width: 210rpx;height: 210rpx;border-radius: 24rpx;margin-right: 20rpx;"></image>
					<view class="" style="width: calc(100% - 240rpx);">
						<view class="f32 text-cut2">{{item.title||'暂无'}}</view>
						<view class="f24 padding-top-xs text-cut2 miancolor margin-bottom-sm">{{item.tag.replace(/,/g, '·')||''}}
						</view>
						<view class="miancolor">
							<text class="f28">￥</text><text class="f34 text-bold ">{{item.price||'0'}}</text><text
								class="f28">起</text>
						</view>
					</view>
				</view>
				<view style="border: 1rpx solid #EEEEEE;margin: 30rpx 0;width: calc(100% - 240rpx);margin-left: auto;"></view>
			</view>
			<view class="" v-if="shopIndex == 1">
				<!-- <waterFall :list="myList"></waterFall> -->
				<!-- <waterFall :listData="myList" :columns="2" @item-click="handleItemClick" /> -->
				<waterFall ref="waterfall" :list-data="myList" :has-more="hasMore" @load-more="getList"
					@item-click="handleItemClick" @item-dzTalk="dzTalk" />
			</view>
			<up-loadmore :status="status" v-if="myList.length>0" />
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
	import {
		groupByWeek
	} from '@/utils/dateUtils';
	const {
		proxy
	} = getCurrentInstance();
	import config from '@/common/config.js';
	import waterFall from "@/components/waterFall.vue"
	const hasMore = ref(true);
	// const page = ref(1);
	const loading = ref(false);

	const items = ref([{
			id: 1,
			title: 'Item 1',
			image: 'https://via.placeholder.com/150'
		},
		{
			id: 2,
			title: 'Item 2',
			image: 'https://via.placeholder.com/150'
		},
		// 更多项...
	]);
	// 动态详情跳转 
	const handleItemClick = (item) => {
		uni.navigateTo({
			url: '/pages/destination/destinationDet?talkId=' + item.talkId
		})
	};





	// 企业id
	const firmId = ref('');

	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	// 获取企业信息
	const firmInfo = reactive({});
	const getFirmInfo = () => {
		let dataInfo = {
			firmId: firmId.value
		};
		proxy.$http.get('/app/firm/info', dataInfo).then(res => {
			if (res.code == 0) {
				Object.assign(firmInfo, res.data)
				getUserInfo()
			}
		})
	};
	// 获取用户信息
	const userInfo = reactive({});
	const getUserInfo = () => {
		let data = {
			userId: firmInfo.userId
		};
		proxy.$http.get('/app/user/getUserInfoById', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				Object.assign(userInfo, res.data)
			} else {
				Object.assign(userInfo, {})
			}
		})
	};

	const shopIndex = ref(0);
	const changeShopTab = (index) => {
		shopIndex.value = index
		if (index == 0) {
			page.value = 1
			getFirmList()
		} else {
			page.value = 1
			getList()
		}
		console.log(shopIndex.value, "shopIndexshopIndex")
	};
	// 获取企业团游

	const fbList = reactive([]); // 团游列表
	const totalPages = ref(1); // 总页数
	const page = ref(1); // 页数
	const limit = ref(10);
	const qyInfo = reactive({}); // 企业信息
	const status = ref('loadmore'); //加载状态
	const getFirmList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			publisherId: firmInfo.userId
		};
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/baseInfo/page', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					fbList.splice(0, fbList.length, ...res.data.records);
				} else {
					fbList.push(...res.data.records);
				}
				console.log(fbList, "res.data.records")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 获取动态列表
	const myList = reactive([]); // 动态列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: firmInfo.userId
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
				console.log(myList, 'myList')
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 点赞/取消点赞动态
	const dzTalk = (item) => {
		let data = {
			talkId: item.talkId,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.postJson('/app/talk/saveGoodTalk', data).then(res => {
			if (res.code == 0) {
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
	// 关注/取关用户
	const followUser = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			byUserId: firmInfo.userId
		};
		proxy.$http.postJson('/app/follow/save', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '已关注',
					icon: 'none'
				})
				getFirmInfo()
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const userId = ref('');
	onLoad(option => {
		userId.value = uni.getStorageSync('userId')
		if (option.firmId) {
			firmId.value = option.firmId
			getFirmInfo()
			page.value = 1
			getFirmList()
		}
	});
	onShow(() => {

	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #FFFFFF;
	}

	.orderList {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		// width: calc(100% - 60rpx);
		// margin: auto;
		margin-bottom: 20rpx;
	}

	.zymsg {
		position: fixed;
		width: 100%;
		// width: calc(100% - 60rpx);
		// margin: auto;
	}

	.picture {
		width: 132rpx;
		height: 132rpx;
		border-radius: 50%;
		border: solid #FFFFFF 6rpx;
		overflow: hidden;
		margin-right: 30rpx;
		background-color: #FFFFFF;

		image {
			width: 100%;
			height: 100%;

		}
	}

	.gzbtn {
		width: 130rpx;
		height: 55rpx;
		text-align: center;
		font-size: 26rpx;
		border-radius: 27rpx;
		color: #FFFFFF;
		background-color: #4CB6FF;
		line-height: 55rpx;
	}

	.container {
		background-color: #FFFFFF;
		// background-color: #8eabbe;
	}

	.jxList {
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;
		margin-top: 20rpx;
	}

	.jxitem {
		width: calc((100%/5) - 20rpx);
		// border: solid 1rpx;
		text-align: center;
		margin-bottom: 30rpx;
	}

	.second-tab {
		margin-top: 56rpx !important;
		// height: 500rpx;
	}

	.shop-tab {
		display: flex;
		justify-content: space-evenly;
	}

	.shoptab-item-aic {
		font-size: 32rpx;
		color: #1B1B1B;
		font-weight: 800;
		position: relative;
		height: 120rpx;
		width: calc(100%/3.8);

		image {
			width: 160rpx;
			height: 120rpx;
			margin: auto;
			display: block;
		}

		.shop-text {
			position: absolute;
			top: 0;
			bottom: 0;
			left: 0;
			right: 0;
			margin: auto;
			text-align: center;
			line-height: 110rpx;
		}
	}

	.shoptab-item {
		font-size: 28rpx;
		color: #999999;
		line-height: 110rpx;
		width: calc(100%/3.8);
		text-align: center;
	}

	.tab_ {
		position: absolute;
		bottom: 0;
		z-index: 1;
	}

	.tab-item {
		.tab-item1 {
			font-size: 24rpx;
			color: #242424;
		}

		.tab-item2 {
			font-size: 20rpx;
			color: #999999;
		}
	}

	.tab-item-aic {

		.tab-item1 {
			font-size: 28rpx !important;
			color: #242424;
			font-weight: bold;
			transform: scale(0.555);
		}

		.tab-item2 {
			font-size: 20rpx !important;
			color: #028BFF;
			transform: scale(0.555);
			margin-top: -13rpx;
		}

		padding: 20px;
		background: white;
		border-radius: 10px;
		position: relative;
		z-index: 1;
	}

	/* 使用多层阴影模拟渐变效果 */
	.tab-item-aic::before {
		content: '';
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		z-index: -1;
		background: linear-gradient(0deg, #FFFFFF, #028BFF);
		border-radius: 10px;
		padding: 2px;
		-webkit-mask: linear-gradient(#fff 0 0) content-box, linear-gradient(#fff 0 0);
		-webkit-mask-composite: xor;
		mask-composite: exclude;
		clip-path: polygon(0 0,
				100% 0,
				100% calc(100% - 2px),
				0 calc(100% - 2px));
	}

	.tab_back {
		width: 250rpx;
		height: 140rpx;
		border-radius: 0 0 28rpx 28rpx;
		// border-radius: 50% 50% 0 0;
		position: relative;
		overflow: hidden;
	}

	// .tab_back::before {
	// 	content: '';
	// 	position: absolute;
	// 	top: 0;
	// 	left: 0;
	// 	width: 250rpx;
	// 	height: 140rpx;
	// 	border-radius: 50% 50% 0 0;
	// 	transform: translateY(-50%);
	// }

	.tab_text {
		position: absolute;
		bottom: 0;
		z-index: 1;
		color: #FFFFFF;
		left: 29rpx;
		top: 50rpx;
	}

	.tab_image {
		width: 250rpx;
		height: 380rpx;
	}

	.second-tab-swiper {}

	.tab_box {
		display: flex;
		background: linear-gradient(0deg, #F3FAFF 0%, #BFE5FF 100%);
		border-radius: 24rpx 24rpx 0rpx 0rpx;
		padding: 20rpx 30rpx 30rpx 30rpx;
		justify-content: space-between;
		text-align: center;
	}

	.scroll_tab {
		width: 100%;
	}

	.hot-box-det {
		display: flex;
		width: 100%;
	}

	.maxCategory {
		display: flex;
		align-items: center;
	}

	.hot-box-det-right {
		// display: flex;
		width: 68%;
	}

	.hot-box-det-right_item {
		width: 180rpx;
		margin-bottom: 10rpx;
		// height: 110rpx;
		// position: relative;
	}

	.item_image {
		width: 200rpx;
		height: 128rpx;
		border-radius: 24rpx 24rpx 0 0;
	}

	.hot-box-det-left-text {
		color: #242424;
		// position: absolute;
		// bottom: 10rpx;
	}

	.left-text {
		color: #FFFFFF;
		position: absolute;
		bottom: 10rpx;
	}

	.hot-box-det-left {
		width: 290rpx;
		height: 400rpx;
		position: relative;

		image {
			width: 100%;
			height: 100%;
		}
	}

	.hot-title {
		width: 117rpx;
		height: 29rpx;
		margin: 30rpx 0 20rpx 0;
	}

	.shop-container,
	.second-tab,
	.hot-box {
		width: calc(100% - 55rpx);
		margin: auto;
	}

	.activity-image2 {
		width: 300rpx;
		height: 170rpx;
		margin: auto;
		display: flex;
		justify-content: space-between;
	}

	.activity-image2 image {
		width: calc((100%/2) - 5rpx);
		height: 100%;
	}

	.textImage {
		width: 147rpx;
		height: 29rpx;
		margin: 23rpx 0 10rpx 24rpx;
	}

	.activity-image {
		width: 300rpx;
		height: 170rpx;
		margin: auto;
		display: block;
	}

	.activity_item2 {
		width: calc((100%/2) - 5rpx);
		background-image: url('https://tu.mianyazuju.com/2026/01/05/8412af40-0fac-4735-a6bf-043c83bcf35d.png');
		height: 258rpx;
		background-size: 100% 100%;
		background-repeat: no-repeat;
	}

	.activity_item {
		width: calc((100%/2) - 5rpx);
		background-image: url('https://tu.mianyazuju.com/2026/01/05/6b9ba507-3f3c-4749-b21b-2d2b880812c2.png');
		height: 258rpx;
		background-size: 100% 100%;
		background-repeat: no-repeat;
	}

	.activity-box {
		width: calc(100% - 55rpx);
		margin: auto;
		display: flex;
		justify-content: space-between;
	}

	.category-list-box {
		width: calc(100% - 30rpx);
		margin: auto;
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;
		margin-top: 5%;
	}

	.category-list {
		width: calc(100% / 5);
		margin-bottom: 24rpx;
		// border: solid;
	}

	.category-list ._image {
		width: 70rpx;
		height: 70rpx;
		display: block;
		margin: auto;
	}

	.category-text {
		color: #1B1B1B;
		font-size: 24rpx;
		text-align: center;
	}

	.uni-page-head {
		background: transparent !important;
		color: #FFFFFF !important;
	}

	.backImage_ {
		width: 100%;
		height: 420rpx;
		position: fixed;
		// top: 321rpx;
		z-index: 5;
	}

	.top {
		position: relative;
		top: 210rpx;
		z-index: 10;
	}

	.backimg {
		width: 100%;
		height: 533rpx;
		position: fixed;
		z-index: 9;
	}

	.backImageTop {
		width: calc(100% - 55rpx);
		margin: auto;
		position: absolute;
		left: 0;
		right: 0;
	}

	.search_top {
		display: flex;
		align-items: center;
	}

	.locationImage {
		color: #F7F7F7;
		display: flex;
		font-size: 24rpx;

		image {
			display: block;
			width: 27rpx;
			height: 37rpx;
			margin-right: 14rpx;
		}
	}

	.topInput {
		width: calc(100% - 110rpx);
		// background-color: #FFFFFF;
		margin-left: auto;
	}

	.inputSearch {
		background-color: #FFFFFF;
	}

	.swiper_ {
		padding-top: 24%;
		height: 240rpx;
		width: calc(100% - 55rpx);
		margin: auto;
		position: relative;
	}
</style>