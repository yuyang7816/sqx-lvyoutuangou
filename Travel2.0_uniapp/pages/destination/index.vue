<template>
	<view class="container">
		<!-- #ifndef H5 -->
		<up-navbar title="目的地" leftIcon="" :bgColor="bgColor"></up-navbar>
		<!-- #endif -->
		<image src="https://tu.mianyazuju.com/2026/01/05/818e3052-36c3-4cc5-87ed-cbf9f5a0cab6.png" mode="" class="backimg"
			:style="{'height':opacity == 1?'418rpx':'418rpx'}">
		</image>

		<view class="top">
			<view class="backImage_" :style="{'top':opacity == 1?'321rpx':'321rpx'}">
				<view class="backImageTop">
					<view class="search_top ">
						<view class="inputSearch" @click="routerGo('/pages/index/category?name=目的地')"><up-icon name="search"
								color="#cccccc" size="22"></up-icon>搜索目的地</view>
					</view>
				</view>
			</view>
			<view style="background-color: #FFFFFF;width: 100%;position: relative;z-index: 1;padding-top: 14%;">
				<!-- 最近热门 -->
				<view class="hot-box">
					<view class="f32 text-bold" style="color: #242424;padding-bottom: 19rpx;">最近热门</view>
					<view class="hot-box-det">
						<view class="hot-box-det-left"
							@click="routerGo('/subpackage/destination/destinationdet?city='+hotInfo.city+'&choiceness=2')">
							<image :src="hotInfo.cover" mode="aspectFill" :lazy-load="true"></image>
							<view class="left-text margin-left-sm">
								<view class="f28 text-bold">{{hotInfo.city || ''}}</view>
								<view class="f20">{{hotInfo.description || ''}}</view>
							</view>
						</view>
						<view class="hot-box-det-right">
							<view class="margin-bottom-xs" style="margin-left: 20rpx;">
								<scroll-view class="scroll_tab" :scroll-x="true">
									<view class="hot-box-det-right_item margin-right-xs" v-for="(item,index) in hotList1" :key="index"
										style="display: inline-block;"
										@click="routerGo('/subpackage/destination/destinationdet?city='+item.city+'&choiceness=2')">
										<image :src="item.cover" mode="aspectFill" class="item_image"></image>
										<view class="hot-box-det-left-text">
											<view class="f28 text-bold text-cut">{{item.city}}</view>
											<view class="f22 c99 text-cut">{{item.description}}</view>
										</view>
									</view>
								</scroll-view>
								<scroll-view class="scroll_tab" :scroll-x="true">
									<view class="hot-box-det-right_item margin-right-xs" style="display: inline-block;"
										v-for="(item,index) in hotList2" :key="index"
										@click="routerGo('/subpackage/destination/destinationdet?city='+item.city+'&choiceness=2')">
										<image :src="item.cover" mode="aspectFill" class="item_image"></image>
										<view class="hot-box-det-left-text">
											<view class="f28 text-bold text-cut">{{item.city}}</view>
											<view class="f22 c99 text-cut">{{item.description}}</view>
										</view>
									</view>
								</scroll-view>
							</view>
						</view>
					</view>
				</view>
				<!-- 目的地精选 -->
				<view class="hot-box">
					<view class="f32 text-bold" style="color: #242424;padding-bottom: 19rpx;">目的地精选</view>
					<view class="flex justify-between">
						<view class="JxTop" :style="{backgroundImage:'url('+item.cover+')'}" v-for="item,index in JxListTop"
							:key="index" @click="routerGo('/subpackage/destination/destinationdet?city='+item.city+'&choiceness=1')">
							{{item.city}}
						</view>
					</view>
					<swiper :indicator-dots="false" class="swiper">
						<swiper-item v-for="(group, index) in groupedItems" :key="index">
							<view class="jxList">
								<view class="jxitem" v-for="(item, indexs) in group" :key="indexs"
									@click="routerGo('/subpackage/destination/destinationdet?city='+item.city+'&choiceness=1')">
									<image :src="item.cover" mode="aspectFill" style="width: 120rpx;height: 120rpx;border-radius: 20rpx;">
									</image>
									<view class="f24 text-center">{{item.city}}</view>
								</view>
							</view>
						</swiper-item>
					</swiper>

				</view>
				<!-- 境内精品/当季热品/国际路线 -->
				<view class="shop-container">
					<view class="shop-tab">
						<view :class="shopIndex == 0?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(0)">
							<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 0"></image>
							<view class="shop-text">热门动态</view>
						</view>
						<view :class="shopIndex == 1?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(1)">
							<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 1"></image>
							<view class="shop-text">我的关注</view>
						</view>
					</view>
					<waterFall ref="waterfall" :list-data="myList" @item-click="handleItemClick" @item-dzTalk="dzTalk" />
					<up-loadmore :status="status" v-if="myList.length>0" />
					<empty v-if="myList.length==0"></empty>
					<view style="height: 150rpx;"></view>
				</view>
			</view>
		</view>
		<!-- <view class="fabuDt" @click="userId?routerGo('/subpackage/destination/releaseDes'):routerGo('/pages/public/login')">
			<image src="/static/image/mdd/add.png" mode=""></image>
		</view> -->
		<TabTar :index="1"></TabTar>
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
		onReachBottom,
		onReady,
		onPageScroll
	} from '@dcloudio/uni-app';
	import shopContainer from "/pages/index/components/shopContainer.vue";
	import empty from '@/components/empty/empty.vue';
	import waterFall from "@/components/waterFall.vue";
	import TabTar from '@/components/tabTar.vue'
	const {
		proxy
	} = getCurrentInstance();
	const opacity = ref(0);
	const bgColor = ref('transparent');
	const keyValue = ref(''); //顶部搜索
	const shopIndex = ref('0');

	// 获取最近热门和目的地精选配置
	const hotList = reactive([]);
	const JxList = reactive([]);
	const hotInfo = reactive({}); //最近热门大图展示
	const JxListTop = reactive([]); //精选顶部三个配置
	// 前一半
	const hotList1 = computed(() => {
		const arr = hotList
		const mid = Math.ceil(arr.length / 2)
		return arr.slice(0, mid)
	})

	// 后一半
	const hotList2 = computed(() => {
		const arr = hotList
		const mid = Math.ceil(arr.length / 2)
		return arr.slice(mid)
	})

	// 计算轮播图显示金刚区
	const groupedItems = computed(() => {
		const size = 10; // 根据需要调整每组显示的slide 数量
		let result = [];
		for (let i = 0; i < JxList.length; i += size) {
			result.push(JxList.slice(i, i + size));
		}
		console.log(result, "resultresult")
		return result;
	});

	const indexPositionTop = () => {
		// 最近热门
		proxy.$http.postJson('/app/destination/list', {
			popular: 1
		}).then(res => {
			if (res.code == 0) {
				hotList.splice(0, hotList.length, ...res.data.slice(1));
				Object.assign(hotInfo, res.data[0])
				console.log(hotList, "hotListhotListhotList")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
		// 精选
		proxy.$http.postJson('/app/destination/list', {
			choiceness: 1
		}).then(res => {
			if (res.code == 0) {
				JxList.splice(0, JxList.length, ...res.data.slice(3))
				JxListTop.length = 0
				JxListTop.push(res.data[0], res.data[1], res.data[2])
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};


	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const myList = reactive([]);
	// 我关注的动态列表
	const followPage = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.getT('/app/talk/followPage', data).then(res => {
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
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	// 获取热门动态列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value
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
	// 动态详情跳转
	const handleItemClick = (item) => {
		uni.navigateTo({
			url: '/pages/destination/destinationDet?talkId=' + item.talkId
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
				if (shopIndex.value == 0) {
					page.value = 1
					setTimeout(() => {
						getList()
					}, 500)
				} else {
					page.value = 1
					setTimeout(() => {
						followPage()
					}, 500)
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const change = (e) => {
		console.log(e, "input输入框")
	}
	const changeShopTab = (index) => {
		shopIndex.value = index
		if (userId.value) {
			if (shopIndex.value == 1) {
				page.value = 1
				followPage()
			} else {
				page.value = 1
				getList()
			}
		} else {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}
		console.log(shopIndex.value, "shopIndexshopIndex")
	}
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const userId = ref('');
	onLoad(option => {
		console.log('2222222222222')

	});
	onShow(() => {
		userId.value = uni.getStorageSync('userId');
		shopIndex.value = 0
		if (userId.value) {
			getList()
		}
		indexPositionTop()
	});
	onPullDownRefresh(() => {
		page.value = 1;
		if (shopIndex.value == 1) {
			followPage()
		} else {
			getList()
		}
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			if (shopIndex.value == 1) {
				page.value = 1
				followPage()
			} else {
				page.value = 1
				getList()
			}
		}
	});
	onPageScroll((e) => {
		if (e.scrollTop <= 44) {
			opacity.value = e.scrollTop / 44 * 1
		} else if (e.scrollTop > 44) {
			opacity.value = 1
		}
	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #FFFFFF;
	}

	.swiper {
		height: 390rpx !important;
	}

	.inputSearch {
		width: 100%;
		background-color: #FFFFFF;
		font-size: 24rpx !important;
		height: 70rpx;
		line-height: 70rpx;
		border-radius: 40rpx;
		padding-left: 30rpx;
		color: gray;
		display: flex;
		box-shadow: 0rpx 5rpx 12rpx 0rpx #E5E5E5;
	}

	.JxTop {
		width: 225rpx;
		height: 169rpx;
		border-radius: 32rpx;
		background-size: 100% 100%;
		background-repeat: no-repeat;
		text-align: center;
		color: #FFFFFF;
		font-size: 46rpx;
		font-weight: bold;
		line-height: 178rpx;
		font-family: 'Courier New', Courier, monospace;
	}

	.fabuDt {
		width: 80rpx;
		height: 80rpx;
		border-radius: 50%;
		position: fixed;
		z-index: 55;
		bottom: 250rpx;
		right: 25rpx;

		image {
			width: 100%;
			height: 100%;
		}
	}

	.container {
		background-color: #FFFFFF;
		// background-color: #8eabbe;
	}

	.jxList {
		display: grid;
		gap: 22rpx;
		grid-template-columns: calc((100%/5) - 18rpx) calc((100%/5) - 18rpx) calc((100%/5) - 18rpx) calc((100%/5) - 18rpx) calc((100%/5) - 18rpx);
		margin-top: 20rpx;
	}

	.jxitem {
		// width: calc((100%/5) - 20rpx);
		// border: solid 1rpx;
		text-align: center;
		// margin-bottom: 30rpx;
		// margin-right: 25rpx;
	}

	.jxitem:nth-child(5n) {
		margin-right: 0 !important;
	}

	.second-tab {
		margin-top: 56rpx !important;
		// height: 500rpx;
	}

	.shop-tab {
		display: flex;
		// justify-content: space-between;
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
		white-space: nowrap;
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
		width: 216rpx;
		display: inline-block;
		margin-bottom: 10rpx;
		margin-right: 20rpx;
		// height: 110rpx;
		// position: relative;
	}

	.item_image {
		width: 100% !important;
		height: 128rpx !important;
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
		border-radius: 24rpx;

		image {
			width: 100%;
			height: 100%;
			border-radius: 24rpx;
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
		// height: 420rpx;
		position: fixed;
		z-index: 5;
	}

	.top {
		position: relative;
		top: 321rpx;
	}

	.backimg {
		width: 100%;
		height: 418rpx;
		position: fixed;
		z-index: 5;
		background: #FFFFFF;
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