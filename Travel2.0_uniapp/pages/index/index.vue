<template>
	<view class="container">
		<view class="backImage_">
			<view class="backImageTop" :style="{backgroundColor:opacity == 1?'#aae2ff':''}">
				<view class="search_top">
					<view class="locationImage margin-left" @click="routeGo('/pages/index/citys/mddCitys?type=1')">
						<image src="../../static/image/index/location.png" mode=""></image>
						<text class="text-cut" style="width: 110rpx;">{{city}}</text>
					</view>
					<view class="topInput margin-right" @click="routeGo('/pages/index/search')">
						<view class="inputSearch"><up-icon name="search" color="#cccccc" size="22"></up-icon>搜索需要的周边游</view>
					</view>
				</view>
			</view>
		</view>
		<view class="swiper_">
			<up-swiper :list="list" height="130" keyName="imageUrl" @click="goNavSwiper"></up-swiper>
		</view>
		<view style="background-color: #FFFFFF;width: 100%;">

			<!-- 金刚区 -->
			<view class="category-list-box">
				<view class="category-list" v-for="(item,index) in categoryList" :key="index"
					@click="routeGo('/pages/index/category?name='+item.name+'&id='+item.id)">
					<image :src="item.imageUrl" mode="" class="_image"></image>
					<view class="category-text">{{item.name}}</view>
				</view>
			</view>
			<!-- 活动 -->
			<view class="activity-box">
				<view class="activity_item" v-if="weekList.length > 0">
					<view class="padding-bottom-xs padding-left-sm text-bold text-cut padding-right-xs padding-top-sm">
						{{weekText}}
					</view>
					<image :src="weekList[0].pic" mode="" class="activity-image"
						@click="routeGo('/pages/index/categoryPositon?name='+weekText+'&id='+weekList[0].id)"></image>
				</view>
				<view class="activity_item2" v-if="sqList.length > 0">
					<view class="padding-bottom-xs padding-left-sm text-bold padding-top-sm">{{sqText}}</view>
					<view class="activity-image2">
						<image :src="item.pic" mode="" v-for="item,index in sqList" :key="index"
							@click="routeGo('/pages/index/categoryPositon?name='+sqText+'&id='+item.id)"></image>
					</view>
				</view>
			</view>
			<!-- 热门推荐 -->
			<view class="hot-box" v-if="hotList.length > 0">
				<view class="padding-tb-xs padding-left-sm text-bold ">{{rmText}}</view>
				<view class="hot-box-det">
					<view class="hot-box-det-left"
						@click="routeGo('/pages/index/categoryPositon?name='+hotListInfo.name+'&id='+hotListInfo.id)">
						<image :src="hotListInfo.pic" mode=""></image>
						<view class="hot-box-det-left-text margin-left-sm">
							<view class="f28 text-bold">{{hotListInfo.name}}</view>
							<view class="f20">{{hotListInfo.description}}</view>
						</view>
					</view>
					<view class="hot-box-det-right">
						<view class="margin-bottom-xs" style="margin-left: 20rpx;">
							<scroll-view class="scroll_tab" :scroll-x="true">
								<view class="maxCategory">
									<view class="hot-box-det-right_item margin-right-sm" v-for="(item,index) in hotList1" :key="index"
										@click="routeGo('/pages/index/categoryPositon?name='+item.name+'&id='+item.id)">
										<image :src="item.pic" mode="" class="item_image"></image>
										<view class="hot-box-det-left-text margin-left-sm">
											<view class="f28 text-bold">{{item.name}}</view>
											<view class="f20">{{item.description}}</view>
										</view>
									</view>
								</view>
							</scroll-view>
						</view>
						<view class="" style="margin-left: 20rpx; ">
							<scroll-view class="scroll_tab" :scroll-x="true">
								<view class="maxCategory">
									<view class="hot-box-det-right_item margin-right-sm" v-for="(item,index) in hotList2" :key="index"
										@click="routeGo('/pages/index/categoryPositon?name='+item.name+'&id='+item.id)">
										<image :src="item.pic" mode="" class="item_image"></image>
										<view class="hot-box-det-left-text margin-left-sm">
											<view class="f28 text-bold">{{item.name}}</view>
											<view class="f20">{{item.description}}</view>
										</view>
									</view>
								</view>
							</scroll-view>
						</view>
					</view>
				</view>
			</view>
			<!-- 精品\好评\面签\最新 -->
			<view class="second-tab">
				<view class="tab_box">
					<view v-for="(item,index) in tabList1" :key="index" :class="tabIndex == item.id?'tab-item-aic_':'tab-item'"
						@click="tabChange(item,index)">
						<view :class="tabIndex == item.id?'tab-item-aic':'tab-item'">
							<view class="tab-item1">{{item.name}}</view>
							<view class="tab-item2">{{item.text}}</view>
						</view>
					</view>
				</view>
				<view class="second-tab-swiper">
					<scroll-view class="scroll_tab" style="white-space: nowrap;" :scroll-x="true" v-if="tabGoodsList1.length > 0"
						@scrolltolower="scrolltolowerRight">
						<view class="margin-right-sm"
							style="border-radius: 30rpx;overflow: hidden;position: relative;width: 260rpx;display: inline-block;"
							v-for="(item,index) in tabGoodsList1" :key="index"
							@click="routeGo('/subpackage/activity/activityDet?baseInfoId='+item.id)">
							<view class="tab_image">
								<image :src="item.imgUrl?item.imgUrl:'/static/logo.png'" mode="aspectFill" class="tab_image"></image>
							</view>
							<view class="tab_">
								<view class="tab_text">
									<view class="f28 text-bold text-cut" style="width:240rpx;">{{item.title||''}}</view>
									<view class="f24" style="margin-top: 5rpx;">{{item.views||'0'}}人在看</view>
								</view>
							</view>
						</view>
					</scroll-view>
					<empty v-if="tabGoodsList1.length == 0"></empty>
				</view>
			</view>
			<!-- 境内精品/当季热品/国际路线 -->
			<view class="shop-container" style="padding-bottom: 150rpx;">
				<view class="shop-tab">
					<view :class="shopIndex == 5?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(5)">
						<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 5"></image>
						<view class="shop-text">境内精品</view>
					</view>
					<view :class="shopIndex == 6?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(6)">
						<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 6"></image>
						<view class="shop-text">当季热品</view>
					</view>
					<view :class="shopIndex == 7?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(7)">
						<image src="../../static/image/index/tabimage.png" mode="" v-if="shopIndex == 7"></image>
						<view class="shop-text">国际路线</view>
					</view>
				</view>
				<template v-if="tabGoodsList2.length > 0">
					<shopContainer :list="tabGoodsList2"></shopContainer>
					<up-loadmore :status="status" v-if="tabGoodsList2.length>0" />
				</template>
				<empty v-else></empty>
			</view>
		</view>
		<TabTar :index="0"></TabTar>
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


	//顶部背景色
	const tabIndex = ref(1);
	const shopIndex = ref(5)
	//详情下标
	const activityIndex = ref(0);
	const tabList1 = ref([{ //1=境外精品 2=好评榜单 3=免签出行 4=最新上架 5=境内精品 6=当季热门 7=国际路线
		name: '境外精品',
		text: '探索全世界',
		id: 1
	}, {
		name: '好评榜单',
		text: '甄选旅行',
		id: 2
	}, {
		name: '免签出行',
		text: '探索全世界',
		id: 3
	}, {
		name: '最新上架',
		text: '不停发现惊喜',
		id: 4
	}]);
	//顶部轮播图
	const list = reactive([]); //轮播图;
	//金刚区
	const categoryList = reactive([]);
	// 热门推荐的大图展示
	const hotListInfo = reactive({});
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


	// 详情tab
	const activityList = ref([{
			name: '活动详情'
		}, {
			name: '行程与准备'
		},
		{
			name: '费用与须知'
		},
		{
			name: '用户评价'
		}
	]);
	const tipsCont = ref(null);
	const opacity = ref(0);
	const tipsShow = ref(false);
	// 团游id
	const baseInfoId = ref(null);
	// 团游信息
	const baseInfo = reactive({});
	// 下周活动模块
	const weekList = reactive([]);
	// 暑期嗨玩模块
	const sqList = reactive([]);
	// 热门推荐模块
	const hotList = reactive([]);
	// 第一个tab商品列表
	const tabGoodsList1 = reactive([]);
	// 第二个tab商品列表
	const tabGoodsList2 = reactive([]);
	// 顶部城市
	const city = ref('选择位置');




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
	const weekText = ref('');
	const sqText = ref('');
	const rmText = ref('');
	// 获取顶部配置
	const indexPositionTop = () => {
		// 获取首页顶部banner图 
		proxy.$http.postJson('/app/banner/page', {
			classify: 1,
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
		// 获取金刚区
		proxy.$http.postJson('/app/banner/page', {
			classify: 2,
			state: 1
		}).then(res => {
			if (res.code == 0) {
				categoryList.splice(0, categoryList.length, ...res.data.records)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
		// 获取下周活动模块
		proxy.$http.postJson('/app/indexPosition/page', {
			code: 1
		}).then(res => {
			if (res.code == 0) {
				weekText.value = res.data.records[0].name
				proxy.$http.postJson('/app/indexPosition/info', {
					id: res.data.records[0].id
				}).then(red => {
					weekList.splice(0, weekList.length, ...red.data.children)
					// console.log(weekList, "weekListweekList")
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
		// 获取暑期嗨玩模块
		proxy.$http.postJson('/app/indexPosition/page', {
			code: 2
		}).then(res => {
			if (res.code == 0) {
				sqText.value = res.data.records[0].name
				proxy.$http.postJson('/app/indexPosition/info', {
					id: res.data.records[0].id
				}).then(red => {
					sqList.splice(0, sqList.length, ...red.data.children)
					// console.log(weekList, "weekListweekList")
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
		// 获取热门推荐模块
		proxy.$http.postJson('/app/indexPosition/page', {
			code: 3
		}).then(res => {
			if (res.code == 0) {
				rmText.value = res.data.records[0].name
				proxy.$http.postJson('/app/indexPosition/info', {
					id: res.data.records[0].id
				}).then(red => {
					Object.assign(hotListInfo, red.data.children[0])
					hotList.splice(0, hotList.length, ...red.data.children.slice(1))
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	const pageOne = ref(1);
	const totalPagesOne = ref(0);
	// 获取第一个tab点击的商品列表  1=境外精品 2=好评榜单 3=免签出行 4=最新上架 5=境内精品 6=当季热门 7=国际路线
	const getFirstTabChange = () => {

		proxy.$http.postJson('/app/baseInfo/classify', {
			classify: tabIndex.value,
			page: pageOne.value,
			limit: 3,
			status: 1
		}).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPagesOne.value = res.data.pages;
				if (pageOne.value === 1) {
					tabGoodsList1.splice(0, tabGoodsList1.length, ...res.data.records);
				} else {
					tabGoodsList1.push(...res.data.records);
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
	// tabGoodsList1的左滑更新
	const scrolltolowerRight = () => {
		if (pageOne.value < totalPagesOne.value) {
			pageOne.value += 1
			getFirstTabChange();
		}
	};

	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 获取第二个tab点击商品列表 5	境内精品9.当季热品10国际路线
	const getSecondTabChange = () => {
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/baseInfo/classify', {
			classify: shopIndex.value,
			page: page.value,
			limit: limit.value,
			city: city.value == '选择位置' ? '' : city.value,
			status: 1
		}).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					tabGoodsList2.splice(0, tabGoodsList2.length, ...res.data.records);
				} else {
					tabGoodsList2.push(...res.data.records);
				}
				console.log(tabGoodsList2, "tabGoodsList2")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}
	// 获取顶部轮播图
	const getBannerTop = () => {
		let data = {
			classify: 1
		}
		proxy.$http.postJson('/app/banner/page', data).then(res => {

		})
	};


	const change = (e) => {
		console.log(e, "input输入框")
	}
	const changeShopTab = (index) => {
		shopIndex.value = index
		page.value = 1
		getSecondTabChange()
	}
	const tabChange = (item, index) => { //热门推荐tab点击
		tabIndex.value = item.id
		uni.showLoading({
			title: '加载中...'
		})
		getFirstTabChange()
	}
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};

	// 获取详细地址
	const reverseMapCode = (lat, lng) => {
		let data = {
			lat: lat,
			lng: lng
		}
		proxy.$http.get('/app/map/getByLatAndLng', data).then(res => {
			if (res.code == 0) {
				uni.setStorageSync('city', res.data.city)
				city.value = res.data.city
				getSecondTabChange()
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const taskId = ref('');
	onLoad(option => {
		if (option.inviterCode) { //携带的邀请人邀请码
			uni.setStorageSync('inviterCode', option.inviterCode)
		}

		if (uni.getStorageSync('token')) {

		}
		if (option.taskId) { //任务id
			taskId.value = option.taskId
			uni.setStorageSync('taskId', option.taskId)
			uni.setStorageSync('taskUserId', option.taskUserId)
		}
		if (option.otherInviterCode) { //邀请人邀请码
			uni.setStorageSync('otherInviterCode', option.otherInviterCode)
		}
		getBannerTop()
		indexPositionTop()
		getFirstTabChange()
		getSecondTabChange()
		// #ifdef MP-WEIXIN
		if (option.scene) {
			const scene = decodeURIComponent(e.scene);
			let ss = scene.split(',');
			for (var i = 0; i < ss.length; i++) {
				console.log(ss[i])
				if (i === 0) {
					uni.setStorageSync('otherInviterCode', ss[i])
				} else if (i === 1) {
					uni.setStorageSync('taskId', ss[i])
				} else if (i === 2) {
					uni.setStorageSync('taskUserId', ss[i])
				}
			}
			getCommondityList(ordersId.value);
		}
		wx.getSetting({
			success(res) {
				if (!res.authSetting['scope.writePhotosAlbum']) {
					wx.authorize({
						scope: 'scope.writePhotosAlbum',
						success() {
							console.log('授权成功');
						}
					});
				}
			}
		});

		// #endif
	});
	onShow(() => {
		uni.hideTabBar()
		if (!uni.getStorageSync('city')) {
			uni.getLocation({
				type: 'wgs84',
				success: function(res) {
					console.log('当前位置的经度：' + res.longitude);
					console.log('当前位置的纬度：' + res.latitude);
					uni.setStorageSync('lat', res.latitude)
					uni.setStorageSync('lng', res.longitude)
					reverseMapCode(res.latitude, res.longitude)
				},
				fail: (err) => {}
			});
		} else {
			uni.$once('cityInfo', data => {
				city.value = data.shortName
				uni.setStorageSync('city', data.shortName)
				uni.setStorageSync('lat', data.lat)
				uni.setStorageSync('lng', data.lng)
				// getSecondTabChange()
			})
			city.value = uni.getStorageSync('city')
			getSecondTabChange()
		}

	});
	onPullDownRefresh(() => {
		uni.getLocation({
			type: 'wgs84',
			success: function(res) {
				console.log('当前位置的经度：' + res.longitude);
				console.log('当前位置的纬度：' + res.latitude);
				uni.setStorageSync('lat', res.latitude)
				uni.setStorageSync('lng', res.longitude)
				reverseMapCode(res.latitude, res.longitude)
			},
			fail: (err) => {}
		});
		page.value = 1;
		getSecondTabChange();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getSecondTabChange();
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
		bottom: 30rpx;
		z-index: 1;
		left: 15rpx;
		right: 15rpx;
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
		transform: scale(1.6);
		overflow: hidden;
		padding-top: 2rpx;

		.tab-item-aic {
			transform: scale(0.95);
			background: white;
			width: 100%;
			margin: auto;
			border-radius: 12rpx 12rpx 0rpx 0rpx;
			text-align: center;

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
		}

		background: linear-gradient(0deg, #FFFFFF 0%, #028BFF 100%);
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
		// position: absolute;
		// bottom: 0;
		// z-index: 1;
		color: #FFFFFF;
		// left: 29rpx;
		// top: 50rpx;
	}

	.tab_image {
		width: 100%;
		height: 380rpx;

	}

	.second-tab-swiper {}

	.tab_box {
		display: flex;
		background: linear-gradient(0deg, #F3FAFF 0%, #BFE5FF 100%);
		border-radius: 24rpx 24rpx 0rpx 0rpx;
		padding: 10rpx 30rpx 20rpx 30rpx;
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
		height: 270rpx;
		background-size: 100% 100%;
		background-repeat: no-repeat;
	}

	.activity_item {
		width: calc((100%/2) - 5rpx);
		background-image: url('https://tu.mianyazuju.com/2026/01/05/6b9ba507-3f3c-4749-b21b-2d2b880812c2.png');
		height: 270rpx;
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
		padding-top: 16rpx;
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
		// position: fixed;
		// top: 0;
		// z-index: 5;
		// background: linear-gradient(0deg, #EFF8FF 0%, #4BB6FF 100%);
		background:
			linear-gradient(to bottom, transparent 0%, #EFF8FF 100%) no-repeat center bottom / 100% 300px,
			linear-gradient(180deg, #8eddff 0%, #EFF8FF 100%);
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
		width: 100%;
		margin: auto;
		position: fixed;
		left: 0;
		right: 0;
		z-index: 5;
		padding: 20rpx 0;
		// background:#4BB6FF;
		// background: rgba(167, 225, 255, 1.0);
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
		width: calc(100% - 240rpx);
		// background-color: #FFFFFF;
	}

	.inputSearch {
		width: 100%;
		background-color: #FFFFFF;
		font-size: 24rpx !important;
		height: 60rpx;
		line-height: 60rpx;
		border-radius: 30rpx;
		padding-left: 30rpx;
		color: gray;
		display: flex;
	}

	.uni-input-placeholder {
		font-size: 24rpx !important;
	}

	.swiper_ {
		height: 240rpx;
		width: calc(100% - 55rpx);
		margin: auto;
		margin-top: -40%;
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