<template>
	<view class="">
		<view class="search_box">
			<up-search placeholder="输入目的地搜索团游" v-model="city" :showAction="false" class="search_input" @search="searchList"
				@clear="clearInput" @change="changeInput"></up-search>
		</view>
		<view class="orderList" v-for="(item,index) in fbList" :key="index"
			@click="routerGo('/subpackage/activity/activityDet?baseInfoId='+item.id)">
			<view class="flex align-center justify-between">
				<image :src="item.imgUrl?item.imgUrl:'/static/logo.png'" mode="aspectFill"
					style="width: 210rpx;height: 210rpx;border-radius: 24rpx;margin-right: 20rpx;"></image>
				<view class="" style="width: calc(100% - 240rpx);">
					<view class="f32 text-cut2">{{item.title||''}}</view>
					<view class="f24 padding-top-xs text-cut2 miancolor margin-bottom-sm">
						{{item.tag.replace(/,/g, '·')||''}}
					</view>
					<view class="flex align-center justify-between">
						<view class="miancolor">
							<text class="f28">￥</text><text class="f34 text-bold ">{{item.price||'0'}}</text><text
								class="f28">起</text>
						</view>
						<view class="f22 c99">{{item.applyCount||'0'}}人出游</view>
					</view>
				</view>
			</view>
			<view style="border-top: solid .5rpx #ebebeb;margin: 20rpx auto;"></view>
			<view class="flex align-center justify-end">
				<view class="orderBtnBor" @click.stop="delInfo(item)">删除</view>
				<view class="BtnFooter margin-left" @click.stop="xgBaseInfo(item)">修改</view>
			</view>
		</view>
		<empty v-if="fbList.length==0" style="height: 40vh;"></empty>
		<up-loadmore :status="status" v-if="fbList.length>0" />

		<!-- 修改团游信息或行程 -->
		<up-popup :show="show" @close="show = false" :round="10" mode="bottom" :closeable="true">
			<view>
				<view class="text-center f34 text-bold padding-tb">修改信息</view>
				<view class="xgTyMsg">
					<view class="xgTyMsg_item" @click="selXg(1)">修改团游信息</view>
					<view class="xgTyMsg_item" @click="selXg(2)">修改团游行程</view>
				</view>
			</view>
		</up-popup>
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
	import config from '@/common/config.js'

	const city = ref('');
	// 团游列表
	const fbList = reactive([]);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	// 企业信息
	const qyInfo = reactive({});
	//加载状态
	const status = ref('loadmore');
	// 个人背景图
	const backzy = ref('');
	// 修改弹框
	const show = ref(false);
	const xgItemInfo = reactive({});

	// 搜索
	const searchList = (value) => {
		city.value = value
		getList()
	};
	// 清空
	const clearInput = () => {
		city.value = ''
		getList()
	};

	const changeInput = (value) => {
		if (value == '') {
			city.value = ''
			getList()
		}
	};

	// 修改团游信息或行程弹框
	const xgBaseInfo = (item) => {
		Object.assign(xgItemInfo, item)
		show.value = true
	};
	// 获取用户信息
	const getUserInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/user/getUserInfoById', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				backzy.value = res.data.photo
			} else {
				userInfo = {}
			}
		})
	};
	// 删除团游
	const delInfo = (item) => {
		uni.showModal({
			title: '提示',
			content: '删除后不可恢复确认删除吗?',
			success: function(res) {
				if (res.confirm) {
					let data = {
						baseInfoId: item.id
					};
					uni.showLoading({
						title: '请稍后'
					})
					proxy.$http.get('/app/baseInfo/delete', data).then(res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '删除成功',
								icon: 'none'
							})
							setTimeout(() => {
								page.value = 1
								getList()
							})
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	};
	// 获取发布列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			publisherId: uni.getStorageSync('userId'),
			city: city.value
		};
		proxy.$http.postJson('/app/baseInfo/page', data).then(res => {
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
				getUserInfo()
				console.log(fbList, "res.data.records")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	// 获取顶部统计信息
	const getInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/firm/firmCenter', data).then(res => {
			if (res.code == 0) {
				Object.assign(qyInfo, res.data)
				console.log(qyInfo, "res.data.records")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const chuangjianHd = () => {
		if (qyInfo.publishNum == 0 || !qyInfo.publishNum) {
			uni.showModal({
				title: '提示',
				content: '发布次数不足,请前往购买次数在来创建活动吧',
				confirmText: '去购买',
				success: function(res) {
					if (res.confirm) {
						routerGo('/subpackage/business/payFb')
					}
				}
			})
		} else {
			routerGo('/subpackage/business/tyrelease')
		}
	};
	const clickTab = (item) => {

	};
	// 页面跳转
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	onLoad(option => {

		console.log('2222222222222')
	});
	onShow(() => {
		if (uni.getStorageSync('token')) {
			getList()
			getInfo()
		}
	});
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
		background-color: #F7F7F7;
	}

	.search_box {
		width: 100%;
		background-color: #FFFFFF;
	}

	.search_input {
		width: calc(100% - 60rpx);
		margin: auto !important;
		padding: 20rpx 0;
	}

	.inputSearch {
		width: calc(100% - 100rpx);
		// background-color: #FFFFFF;
		font-size: 24rpx !important;
		height: 70rpx;
		line-height: 70rpx;
		border-radius: 40rpx;
		padding-left: 30rpx;
		color: gray;
		display: flex;
		// box-shadow: 0rpx 5rpx 12rpx 0rpx #E5E5E5;
		background-color: rgba(6, 6, 6, 0.5);
		margin: auto;
		margin-bottom: 60rpx;
		color: #e6e6e6;
	}

	.top {
		position: relative;
		z-index: 10;
		/* #ifdef MP-WEIXIN */
		top: 200rpx;
		/* #endif */
		/* #ifndef MP-WEIXIN */
		top: 100rpx;
		/* #endif */
	}

	.container_box {
		padding-bottom: 150rpx;
		border-radius: 40rpx 40rpx 0 0;
		position: absolute;
		z-index: 4;
		top: 40%;
		left: 0;
		right: 0;
		overflow: hidden;
	}

	.xgTyMsg_item:last-child {
		border-radius: 12rpx;
		height: 80rpx;
		text-align: center;
		line-height: 80rpx;
		width: calc((100%/2) - 15rpx);
		color: #fff;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
	}

	.xgTyMsg_item:first-child {
		border-radius: 12rpx;
		height: 80rpx;
		text-align: center;
		line-height: 80rpx;
		border: solid #028BFF 1rpx;
		width: calc((100%/2) - 15rpx);
		color: #028BFF;
	}

	.xgTyMsg {
		width: calc(100% - 60rpx);
		margin: auto;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 50rpx 0;
	}

	.orderBtnBor {
		border-radius: 32rpx;
		border: solid 2rpx #999999;
		width: 170rpx;
		height: 60rpx;
		font-size: 24rpx;
		line-height: 60rpx;
		text-align: center;
	}

	.BtnFooter {
		color: #FFFFFF;
		border-radius: 32rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: 170rpx;
		height: 65rpx;
		font-size: 24rpx;
		line-height: 65rpx;
		text-align: center;
	}

	.bjBox {
		color: #FFFFFF;
		font-size: 24rpx;
		background-color: rgba(11, 11, 11, 0.6);
		width: max-content;
		height: 44rpx;
		border-radius: 22rpx;
		margin-left: auto;
		margin-right: 30rpx;
		padding: 0 15rpx;
	}

	.container_b {
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: 0 auto;
		position: fixed;
		z-index: 3;
		height: 100rpx;
		border-radius: 40rpx 40rpx 0 0;
		overflow: hidden;
	}

	.container_a {
		width: calc(100% - 60rpx);
		margin: auto;
		border-radius: 40rpx 40rpx 0 0;
		overflow: hidden;
		background-color: #FFFFFF;
		margin-bottom: 15%;
		/* #ifndef MP-WEIXIN */
		margin-top: 15%;
		/* #endif */
		/* #ifdef MP-WEIXIN */
		margin-top: 12%;
		/* #endif */
	}

	.container_a_cont {
		/* #ifndef MP-WEIXIN */
		margin-top: 20rpx;
		/* #endif */
		/* #ifdef MP-WEIXIN */
		margin-top: 110rpx;
		/* #endif */
		padding: 0 30rpx;
	}

	.cjBtn {
		width: calc(100% - 60rpx);
		margin: auto;
		background-color: #212121;
		border-radius: 50rpx;
		text-align: center;
		position: fixed;
		bottom: 70rpx;
		z-index: 8;
		color: #FFFFFF;
		left: 0;
		right: 0;
		height: 100rpx;
		line-height: 100rpx;
	}

	.orderBtnBack {
		color: #FFFFFF;
		border-radius: 32rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: 130rpx;
		height: 65rpx;
		font-size: 24rpx;
		line-height: 65rpx;
		text-align: center;
		margin-left: auto;
		margin-right: 30rpx;
	}

	.grid2 {
		width: calc(100% - 60rpx);
		margin: 0 auto;
		display: flex;
		justify-content: space-between;
		background-color: #F7F7F7;
	}

	.grid_item_text {
		margin-left: 30rpx;
	}

	.grid_item {
		// display: flex;
		// align-items: flex-end;
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc((100% / 2) - 10rpx);
		padding: 20rpx 0;
	}

	.getmoney {
		width: calc(100% - 120rpx);
		margin: auto;
		margin-top: 20rpx;
		background: linear-gradient(0deg, #FBECC6 0%, #F7E5BB 100%);
		border-radius: 24rpx;
		padding: 25rpx 30rpx;
	}

	.orderList {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		margin-top: 20rpx;
		padding: 20rpx;
	}

	.zymsg {
		position: fixed;
		width: 100%;
		// width: calc(100% - 60rpx);
		// margin: auto;
	}

	.picture {
		width: 132rpx;
		height: 120rpx;
		border-radius: 50%;
		border: solid #FFFFFF 6rpx;
		overflow: hidden;
		margin-right: 30rpx;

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
		color: #644C1C;
		background: linear-gradient(70deg, #F5D488 0%, #E7B051 100%);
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
		// justify-content: space-evenly;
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



	.backimg {
		width: 100%;
		height: 533rpx;
		position: fixed;
		z-index: 9;
		top: 0;
		/* #ifndef MP-WEIXIN */
		height: 470rpx;
		/* #endif */
		/* #ifdef MP-WEIXIN */
		height: 570rpx;
		/* #endif */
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
		// background-color: #FFFFFF;
	}

	.swiper_ {
		padding-top: 24%;
		height: 240rpx;
		width: calc(100% - 55rpx);
		margin: auto;
		position: relative;
	}

	.u-navbar {
		position: absolute;
		top: 0;
		left: 0;
		width: 100%;
		// z-index: 0;
		/* 确保 navbar 在下层 */
	}

	:deep().u-navbar__content {
		background-color: transparent !important;
	}

	:deep().u-navbar__content__title {
		color: #FFFFFF !important;
	}
</style>