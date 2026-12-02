<template>
	<view class="">
		<view style="width: 100%;">
			<view class="goodsCont_sx" style="position: relative;">
				<view class="" style="display: flex;justify-content: space-between; width: calc(100% - 60rpx);margin: auto;">
					<view class="" :class="current==0?'select':''" @click="filterClick(0)">精选推荐</view>
					<view class="flex" @click="cpflCkick">
						<view class="flex align-center" style="margin: 0 auto;">
							<view :class="city?'select':''">{{city}}</view>
						</view>
					</view>
					<view class="" style="display: flex;align-items: center;" :class="current==2?'select':''"
						@click="priceSortBtn()">价格
						<view class=""
							style="display: flex;flex-direction: column;align-items: center;padding-left: 4rpx;padding-top: 4rpx;">
							<up-icon name="arrow-up-fill" size="8" :color="priceSort !== 'asc'?'#333333':'#15CAD2'"></up-icon>
							<up-icon name="arrow-down-fill" size="8" :color="priceSort !== 'desc'?'#333333':'#15CAD2'"></up-icon>
						</view>
					</view>
				</view>
				<view v-if="isShow"
					style="position: absolute;top: 80rpx;width: 100%;z-index: 10;background: rgba(0,0,0,.5);height: 100vh;"
					@click="isShow =false">
					<view class="bg-white" style="height: 490rpx;overflow: hidden;">
						<scroll-view :scroll-y="true" style="width: 100%;height: 100%;">
							<view class="flex justify-between align-center padding-tb-sm u-border-bottom"
								style="padding:15rpx 30rpx;min-height: 80rpx;border-bottom: solid 1rpx #f3f3f3;"
								v-for="item in goodsTypeList" @click.stop="getSelect(item)">
								<view class="text-df" :class="item.select?'select':''">{{item.label}}</view>
								<up-icon name="checkbox-mark" color="#15CAD2" size="28" v-if="item.select"></up-icon>
							</view>
						</scroll-view>
					</view>
				</view>
			</view>
			<!-- 境内精品/当季热品/国际路线 -->
			<view class="shop-container">
				<shopContainer :list="fbList"></shopContainer>
				<up-loadmore :status="status" v-if="fbList.length>0" />
			</view>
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
	import shopContainer from "/pages/index/components/shopContainer.vue";
	import {
		groupByWeek
	} from '@/utils/dateUtils';
	const {
		proxy
	} = getCurrentInstance();
	import config from '@/common/config.js'
	const priceType = ref('');
	const shopIndex = ref(0);
	// 团游列表
	const fbList = reactive([]);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const city = ref('');
	const choiceness = ref('');
	// 获取列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			city: city.value,
			choiceness: choiceness.value, //是否精选
			status: 1
		};
		if (priceSort.value) {
			data.sortFields = [{
				field: 'price',
				order: priceSort.value
			}]
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/baseInfo/page', data).then(res => {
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

	// 页面跳转
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const priceSort = ref('');
	const isShow = ref(false);
	const current = ref(0);
	const filterClick = (index) => {
		current.value = index
		choiceness.value = 1
		priceSort.value = ''
		getList()
	};
	// 价格升序降序
	const priceSortBtn = (type) => {
		// 1:价格正序 2:价格倒序
		priceSort.value = priceSort.value === '' ? 'asc' : priceSort.value === 'asc' ? 'desc' : 'asc';
		console.log(`现在是`, priceSort.value);
		current.value = 2
		isShow.value = false
		getList()
	};
	const getSelect = (e) => {
		console.log(e, "2222222222")

	};
	// 城市
	const cpflCkick = () => {
		// isShow.value = !isShow.value    显示弹框
		// 改成跳转页面   国外的城市
		uni.navigateTo({
			url: '/pages/index/citys/mddCitys?type=2'
		})
		priceSort.value = ''
		current.value = 1
		uni.$once('cityInfo', data => {
			city.value = data.countryName
			uni.setNavigationBarTitle({
				title: data.countryName
			})
			getList()
		})

	}
	const changeShopTab = (index) => {
		shopIndex.value = index
	}
	onLoad(option => {
		if (option.name) {
			city.value = option.name
			getList()
		}
		uni.setNavigationBarTitle({
			title: option.name
		})
		console.log('2222222222222')
	});
	onShow(() => {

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
		background-color: #F5F7FF;
	}

	.select {
		color: #4CB6FF;
	}

	.goodsCont_sx {
		font-size: 28rpx;
		color: #333333;
		font-weight: bold;
		display: flex;
		// width: calc(100% - 60rpx);
		margin: auto;
		justify-content: space-between;
		align-items: center;
		background-color: #FFFFFF;
		padding: 24rpx 0;
	}

	.second-tab {
		margin-top: 56rpx !important;
		// height: 500rpx;
	}

	.shop-tab {
		display: flex;
		justify-content: space-between;
		background-color: #FFFFFF;
		padding: 0 100rpx;
	}

	.shoptab-item-aic {
		font-size: 30rpx;
		color: #1B1B1B;
		font-weight: bold;
		// height: 120rpx;
		width: calc(100%/3.8);


		.shop-text {
			margin: auto;
			text-align: center;
			line-height: 80rpx;
			color: #028BFF;
		}
	}

	.shoptab-item {
		font-size: 28rpx;
		color: #999999;
		line-height: 80rpx;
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

	.tab-item-aic_ {
		// border: 4px solid;
		border-radius: 12rpx 12rpx 0rpx 0rpx;
		// transform: scale(1.8);
		overflow: hidden;
		padding-top: 2rpx;

		.tab-item-aic {
			// transform: scale(0.95);
			background: white;
			width: 100%;
			margin: auto;
			border-radius: 12rpx 12rpx 0rpx 0rpx;
			text-align: center;

			.tab-item1 {
				// font-size: 28rpx !important;
				color: #242424;
				// font-weight: bold;
				// transform: scale(0.555);
			}

			.tab-item2 {
				// font-size: 20rpx !important;
				color: #028BFF;
				// transform: scale(0.555);
				// margin-top: -13rpx;
			}
		}

		// background: linear-gradient(0deg, #FFFFFF 0%, #028BFF 100%);
	}

	.tab-item-aic {
		// transform: scale(1.9);
		padding: 10rpx 0;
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
		width: 200rpx;
		height: 128rpx;
		position: relative;
	}

	.item_image {
		width: 200rpx;
		height: 128rpx;
	}

	.hot-box-det-left-text {
		color: #FFFFFF;
		position: absolute;
		bottom: 10rpx;
	}

	.hot-box-det-left {
		width: 210rpx;
		height: 270rpx;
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

	.shop-container {
		width: calc(100% - 55rpx);
		margin: auto;
		margin-top: 25rpx;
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
		top: 88rpx;
		z-index: 5;
	}

	.backimg {
		width: 100%;
		// height: 418rpx;
		position: fixed;
		// position: absolute;
		// top: -20%;
		// z-index: 2;
		// width: 100%;
		// height: 100%;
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