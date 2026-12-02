<template>
	<view class="container">
		<up-navbar :title="titleText" leftIcon="" :bgColor="bgColor" :titleStyle="titleStyle"></up-navbar>
		<up-swiper :list="list" height="204" radius='0' keyName="imageUrl" @click="goNavSwiper"></up-swiper>
		<view style="background-color: #FFFFFF;width: 100%;">
			<!-- 热门推荐 -->
			<view class="hot-box">
				<view class="f32 text-bold padding-top padding-bottom-sm">畅游全球</view>
				<view class="hot-box-det">
					<view class="hot-box-det-left" @click="routerGo('/pages/outboundTravel/category?name='+hotInfo.name)"
						v-if="hotInfo">
						<image :src="hotInfo.pic" mode="aspectFill" style="border-radius: 12rpx;"></image>
						<view class="hot-box-det-left-text margin-left-sm">
							<view class="f28 text-bold text-cut">{{hotInfo.name||''}}</view>
							<view class="f20 text-cut">{{hotInfo.description||''}}</view>
						</view>
					</view>
					<view class="hot-box-det-right">
						<view class="margin-bottom-xs" style="margin-left: 20rpx;">
							<scroll-view class="scroll_tab" :scroll-x="true">
								<view class="maxCategory">
									<view class="hot-box-det-right_item margin-right-sm" v-for="(item,index) in hotList1" :key="index"
										@click="routerGo('/pages/outboundTravel/category?name='+item.name)">
										<image :src="item.pic" mode="aspectFill" class="item_image"></image>
										<view class="hot-box-det-left-text margin-left-sm">
											<view class="f28 text-bold text-cut">{{item.name}}</view>
											<view class="f20 text-cut">{{item.description}}</view>
										</view>
									</view>
								</view>
							</scroll-view>
						</view>
						<view class="" style="margin-left: 20rpx; ">
							<scroll-view class="scroll_tab" :scroll-x="true">
								<view class="maxCategory">
									<view class="hot-box-det-right_item margin-right-sm" v-for="(item,index) in hotList2" :key="index"
										@click="routerGo('/pages/outboundTravel/category?name='+item.name)">
										<image :src="item.pic" mode="aspectFill" class="item_image"></image>
										<view class="hot-box-det-left-text margin-left-sm ">
											<view class="f28 text-bold text-cut ">{{item.name}}</view>
											<view class="f20 text-cut">{{item.description}}</view>
										</view>
									</view>
								</view>
							</scroll-view>
						</view>
					</view>
				</view>
				<view class="flex justify-between margin-top-sm">
					<view class="JxTop" :style="{backgroundImage:'url('+item.pic+')'}" style="background-image: 100% 100%;"
						v-for="item,index in bottomList" :key="index"
						@click="routerGo('/pages/outboundTravel/category?name='+item.name)">
						{{item.name}}
					</view>
				</view>
			</view>
			<view class="hot-box" v-if="djHotShop.length > 0">
				<view class="f32 text-bold padding-top padding-bottom-sm">当季热门</view>
				<up-swiper :list="djHotShop" height="204" radius='12' keyName="imgUrl" :current="hotIndex"
					@change="hotChange"></up-swiper>
				<view class="swipertext" v-for="(item,index) in djHotShop" :key="index"
					@click="routerGo('/subpackage/activity/activityDet?baseInfoId='+item.id)">
					<template v-if="index == hotIndex">
						<view class="f32 cFF margin-left-sm text-cut2 margin-right-sm">{{item.title}}</view>
						<view class="swiperTag_">
							<view class="swiperTag" v-for="(tag,tagIndex) in item.tag.split(',')" :key="tabIndex">{{tag}}</view>
						</view>
					</template>
				</view>
			</view>
			<!-- 境内精品/当季热品/国际路线 -->
			<view class="shop-container " style="padding-bottom: 200rpx;">
				<view class="shop-tab">
					<view :class="shopIndex == 0?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(0)">
						<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 0"></image>
						<view class="shop-text">热门推荐</view>
					</view>
					<view :class="shopIndex == 1?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(1)">
						<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 1"></image>
						<view class="shop-text">环游世界</view>
					</view>
					<view :class="shopIndex == 2?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(2)">
						<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 2"></image>
						<view class="shop-text">海岛度假</view>
					</view>
					<view :class="shopIndex == 3?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(3)">
						<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 3"></image>
						<view class="shop-text">暑期游玩</view>
					</view>
				</view>
				<shopContainer :list="tabShopList"></shopContainer>
				<up-loadmore :status="status" v-if="tabShopList.length>0" />
				<!-- <empty v-if="tabShopList.length==0"></empty> -->
			</view>
		</view>
		<TabTar :index="3"></TabTar>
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
	import TabTar from '@/components/tabTar.vue'
	const {
		proxy
	} = getCurrentInstance();
	const list = reactive([]); //轮播图
	const opacity = ref(0);
	const keyValue = ref(''); //顶部搜索
	const tabIndex = ref(0); //精品下标
	const shopIndex = ref(0);
	const hotIndex = ref('');
	const bgColor = ref('transparent');
	const titleStyle = ref({
		'color': '#ffffff'
	});

	const djHotShop = reactive([]); //当季热门
	const hotInfo = reactive({});
	const hotList = reactive([]);
	const bottomList = reactive([]);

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


	// 获取首页配置
	const indexPositionTop = () => {
		// 获取顶部banner图 
		proxy.$http.postJson('/app/banner/page', {
			classify: 9,
			state: 1
		}).then(res => {
			if (res.code == 0) {
				list.splice(0, list.length, ...res.data.records)
				console.log(list, "dsdd")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
		// 最近热门
		proxy.$http.postJson('/app/indexPosition/page', {
			code: 9,
		}).then(res => {
			if (res.code == 0) {
				proxy.$http.postJson('/app/indexPosition/info', {
					id: res.data.records[0].id
				}).then(red => {
					Object.assign(hotInfo, red.data.children[0])
					bottomList.splice(0, bottomList.length, ...red.data.children.slice(-3))
					hotList.splice(0, hotList.length, ...red.data.children.slice(1, red.data.children.length - 3))
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
		// 获取当季热门4.当季热门
		proxy.$http.postJson('/app/indexPosition/page', {
			code: 4
		}).then(res => {
			if (res.code == 0) {
				if (res.data.records.length > 0) {
					djHotShop.splice(0, djHotShop.length, ...res.data.records[0].positionTours)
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

	const tabShopList = reactive([]);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 12.热门推荐13.环游世界14.海岛度假15.暑期游玩
	const shopTabChange = () => {
		uni.showLoading({
			title: '加载中...'
		})
		if (shopIndex.value == 0) {
			shopIndex.value = ""
		}
		proxy.$http.postJson('/app/baseInfo/overseaType', {
			type: shopIndex.value, // //出境游类型 0=推荐 1=环游世界 2=海岛度假 3=暑期游玩
			page: page.value,
			limit: limit.value,
		}).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					tabShopList.splice(0, tabShopList.length, ...res.data.records);
				} else {
					tabShopList.push(...res.data.records);
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}
	const change = (e) => {
		console.log(e, "input输入框")
	}
	const changeShopTab = (index) => {
		shopIndex.value = index
		page.value = 1
		shopTabChange()
		console.log(shopIndex.value, "shopIndexshopIndex")
	}
	const hotChange = (e) => { //当季热门轮播图
		hotIndex.value = e.current
		// console.log(e, "eeeeeeeeeeee")
	}
	// 页面跳转
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//轮播图跳转
	const goNavSwiper = (index) => {
		console.log(index, 'index')
		// item.url,item.name,item.describes
		if (uni.getStorageSync('sendMsg')) {
			console.log('授权+1')
			wx.requestSubscribeMessage({
				tmplIds: this.arr,
				success(re) {
					console.log(JSON.stringify(re), 111111111111)
					var datas = JSON.stringify(re);
					if (datas.indexOf("accept") != -1) {
						console.log(re)
					}
				},
				fail: (res) => {
					console.log(res)
				}
			})
		}
		if (list[index].describes && list[index].describes === '跳转小程序') {
			let appid = list[index].url.substring(0, list[index].url.indexOf(','))
			let usls = list[index].url.substring(list[index].url.indexOf(',') + 1)
			uni.navigateToMiniProgram({
				appId: appid,
				path: usls,
				envVersion: 'release',
				success(res) {
					// 打开成功
					console.log(res);
				}
			})
			return;
		}
		// 判断是否是应用内链接
		if (list[index].url.indexOf('/pages/') !== -1 || list[index].url.indexOf('/package/') !== -1) {
			uni.navigateTo({
				url: list[index].url
			});
		} else if (list[index].url.indexOf('http') !== -1) {
			//#ifndef H5
			uni.navigateTo({
				url: '/pages/webView/webView?url=' + list[index].url
			})
			//#endif
			//#ifdef H5
			window.location.href = list[index].url;
			//#endif
		} else if (list[index].url.indexOf('客服') !== -1) {
			selectKeFu()
		}
	};
	// 获取顶部banner图
	const getBanner = () => {
		proxy.$http.postJson('/app/banner/page', {
			classify: 7,
			state: 1
		}).then(res => {
			if (res.code == 0) {
				list.splice(0, list.length, ...res.data.records)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}
	onLoad(option => {
		getBanner()
	});
	onShow(() => {
		uni.hideTabBar()
		shopIndex.value = 0
		indexPositionTop()
		shopTabChange()
	});
	onPullDownRefresh(() => {
		page.value = 1;
		shopTabChange();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			shopTabChange();
		}
	});
	const titleText = ref('');
	onPageScroll((e) => {
		if (e.scrollTop <= 44) {
			bgColor.value = 'transparent'
			titleStyle.value = {
				'color': '#ffffff'
			}
		} else if (e.scrollTop > 44) {
			bgColor.value = '#FFFFFF'
			titleStyle.value = {
				'color': '#333333'
			}
			titleText.value = '出境游'
		}
	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #FFFFFF;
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

	.swiperTag_ {
		display: flex;
		overflow: hidden;
		flex-wrap: wrap;
		margin: auto;
		margin: 10rpx 20rpx 0 20rpx;
	}

	.swiperTag {
		color: #EC7D31;
		background-color: #FFECDE;
		border-radius: 8rpx;
		font-size: 24rpx;
		padding: 5rpx 8rpx;
		margin-right: 10rpx;
		margin-top: 10rpx;
	}

	.swipertext {
		position: absolute;
		bottom: 20rpx;
	}

	.container {
		background-color: #FFFFFF;
		// background-color: #8eabbe;
	}

	.second-tab {
		margin-top: 56rpx !important;
		// height: 500rpx;
	}

	.shop-tab {
		display: flex;
		justify-content: space-between;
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
		width: 200rpx;
		height: 128rpx;
		position: relative;
	}

	.item_image {
		width: 200rpx;
		height: 128rpx;
		border-radius: 15rpx;
	}

	.hot-box-det-left-text {
		color: #FFFFFF;
		position: absolute;
		bottom: 6rpx;
		width: calc(100% - 30rpx);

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

	.shop-container,
	.second-tab,
	.hot-box {
		width: calc(100% - 55rpx);
		margin: auto;
	}

	.hot-box {
		position: relative;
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
</style>