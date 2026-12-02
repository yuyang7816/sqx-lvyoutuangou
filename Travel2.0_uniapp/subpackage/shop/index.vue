<template>
	<view class="">
		<!-- <up-navbar title="好物馆" :autoBack="true" :bgColor="bgColor"></up-navbar> -->
		<view class="topback">
			<view class="content-div">
				<view class="icon_header" @tap='goSearch'>
					<image class="header-imgsuo" src="https://renwu.xiansqx.com/img/20210813/80dccb59815f4191bbc9fb56a74efe5c.png"
						mode="widthFix">
					</image>
					<input type="text" placeholder="输入关键字或者粘贴宝贝标题" class="icon-headerI" style="width: 100%;" />
				</view>
			</view>
		</view>
		<!-- banner -->
		<view class="red_bg">
			<swiper class="swiper-container" :autoplay="true" :interval="4000" :circular="true" :indicator-dots="false"
				style="height: 240rpx;">
				<swiper-item class="swiper-wrapper" style="" v-for="(item, index3) in bannerList" :key="index3"
					@tap='toNavList(item.linkUrl,item.title)'>
					<image lazy-load='true' fade-show='true' :src="item.imgUrl" v-if="item"
						style="width: 100%;height: 240rpx;overflow: hidden;border-radius: 32rpx;" mode="scaleToFill"></image>
				</swiper-item>
			</swiper>
		</view>
		<!-- #ifdef H5 -->
		<view style="width:100%;height:12rpx;"></view>
		<!-- #endif -->
		<!-- #ifdef APP -->
		<view style="width:100%;height:4rpx;"></view>
		<!-- #endif -->
		<!-- #ifdef MP-WEIXIN -->
		<view style="width:100%;height:57rpx;"></view>
		<!-- #endif -->
		<!--首页菜单开始-->
		<view class="category" v-if="navlist.length>0">
			<view class="box">
				<swiper class="swiper" duration="300" :style="{ height: categoryHeight }" @change="categoryChange">
					<swiper-item v-for="(nav, index5) in navlist" :key="index5">
						<view class="category-list">
							<view class="icon" v-for="(item,ind) in nav" :key="ind" @tap="toNavList(item.url,item.title)">
								<image mode="widthFix" :src="item.image_url" style="height: 90rpx;width: 90rpx">
								</image>
								<view>{{ item.title }}</view>
							</view>
						</view>
					</swiper-item>
				</swiper>
				<view class="dots">
					<view v-for="(page, pageindex) in navlist" :key="pageindex"
						:class="{ active: pageindex == currentPageindex }"></view>
				</view>
			</view>
		</view>
		<view class="header-wus" v-if="mrscList.length>0">
			<view @tap="goCommondityList('推荐商品')" class="flex align-center justify-between"
				style="display: flex;margin-bottom: 20rpx;">
				<view class="flex align-center">
					<text class="text-bold f32">为你推荐</text>
					<view style="border: 1rpx solid #E6E6E6;height: 24rpx;margin: 0 20rpx;"></view>
					<view class="f24 c99">懂你喜好 为您精选</view>
				</view>
				<!-- <view class="fr-jutext" style="text-align: right;color: #999999;">查看更多<text class="cuIcon-right"
						style="margin-left: 2px"></text></view> -->
			</view>
			<view style="display: flex;align-items: center;justify-content: space-between;" v-if="mrscList.length>0">
				<view v-for="(g, index) in mrscList" :key="index" class="box-float" @tap='goDetail(g.id)'>
					<image style="border-radius: 16rpx;width: 200rpx;height: 200rpx;" :src="g.coverImg" mode="aspectFill"></image>
					<!-- <view>
						<view v-if="relation" class="index-conts2"><text style="font-size: 30rpx;">￥</text>{{ g.memberPrice }}
							<text
								style="font-size: 24rpx;color: #999999;text-decoration:line-through;margin-left: 4rpx">￥{{g.originalPrice}}</text>
						</view>
						<view v-if='!relation' class="index-conts2">
							<text style="font-size: 30rpx;">￥</text>{{ g.price }}
							<text
								style="font-size: 20rpx;color: #999999;text-decoration:line-through;margin-left: 4rpx;font-weight:400;">￥{{g.originalPrice}}</text>
						</view>
					</view> -->
				</view>
			</view>
		</view>
		<view class="index-views flex align-center justify-between" style="">
			<view class="index-views-item" @tap="goCommondityList('精选好物')">
				<view class="index-views-item-title">
					精选好物
				</view>
				<view class="index-views-item-title2">
					精选畅销品
				</view>
				<view class="index-views-item-img">
					<image :src="jximg1" lazy-load="true"></image>
				</view>
			</view>
			<view class="index-views-item" @tap="goCommondityList('热卖榜单')">
				<view class="index-views-item-title">
					热卖榜单
				</view>
				<view class="index-views-item-title2">
					全球惊喜爆款
				</view>
				<view class="index-views-item-img">
					<image :src="rmimg1" lazy-load="true"></image>
				</view>
			</view>
			<view class="index-views-item" @tap="goCommondityList('每日上新')">
				<view class="index-views-item-title">
					每日上新
				</view>
				<view class="index-views-item-title2">
					每日活动福利
				</view>
				<view class="index-views-item-img">
					<image :src="newsimg1" lazy-load="true"></image>
				</view>
			</view>
		</view>
		<view class="" v-if="homegoodsList.length>0" style="background-color: #F2F6FC;">
			<view style="text-align: center;margin-top: 20rpx;margin-bottom: 16rpx;padding-top: 16rpx;">
				<text class="zy_jx_tit">为&nbsp;·&nbsp;你&nbsp;·&nbsp;推&nbsp;·&nbsp;荐</text>
			</view>
			<!-- #ifdef H5 -->
			<view style="display: flex;flex-wrap: wrap;margin-bottom: 0rpx;padding: 20rpx;justify-content: space-between;"
				v-if="homegoodsList.length>0">
			<!-- #endif -->
				<!-- #ifndef H5 -->
				<view style="display: flex;flex-wrap: wrap;margin-bottom: 0rpx;padding: 20rpx;justify-content: space-between;"
					v-if="homegoodsList.length>0">
				<!-- #endif -->
					<view
						style="width: calc((100%/2) - 10rpx); background-color: #FFFFFF; border-radius: 20rpx;overflow: hidden;margin-bottom: 20rpx;"
						@tap='goDetail(item.id)' v-for="(item,index) in homegoodsList" :key='index' v-if="homegoodsList.length > 0">
						<image :src="item.coverImg" lazy-load="true" style="width: 100%;height: 340rpx;flex-shrink: 0;">
						</image>
						<view style="padding: 0rpx 16rpx 16rpx 20rpx;flex: 1;">
							<view style="margin: 5rpx 2rpx 0rpx;font-size: 28rpx;" class="text-cut2">
								{{ item.title }}
							</view>
							<view style="display: flex;flex-direction: column;justify-content: space-between;">
								<view style="padding: 0rpx 0;display: flex;justify-content: space-between;margin:10rpx 0 12rpx;">
									<view style="display: flex;justify-content: space-between;width: 94%;">
										<view
											style="font-size: 36rpx;color: #FF2638;font-weight: 700;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;">
											<text style="font-size:24rpx;">¥</text>
											{{item.price}}
										</view>
										<view
											style="margin-left:10px;font-size: 24rpx;color: #999999;margin-top: 10rpx;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;text-align: left;display: flex;align-items: center">
											销量{{item.sales}}</view>
									</view>
								</view>
							</view>
						</view>
					</view>
				</view>
				<!-- 悬浮上拉 -->
				<view class="scroll_top" @tap="topScrollTap" v-bind:class="[scrollTop ? 'active' : '','']"
					style="bottom: 56px;">
					<text class="iconfont icon-shangla"></text>
				</view>
				<!-- 加载更多提示 -->
				<view class="s-col is-col-24" v-if="homegoodsList.length > 0">
					<load-more :loadingType="loadingType" :contentText="contentText"></load-more>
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
		onPageScroll,
		onReachBottom,
		onPullDownRefresh
	} from '@dcloudio/uni-app';
	// import loadMore from '@/components/uni-pro/load-more.vue';
	const {
		proxy
	} = getCurrentInstance();
	//banner
	const bannerList = reactive([]);
	const navlist = reactive([]);
	const categoryHeight = ref('300rpx');
	const jximg1 = ref('');
	const rmimg1 = ref('');
	const newsimg1 = ref('');
	const mrscList = reactive([]);
	const homegoodsList = reactive([]); //精选好物
	const loadingType = ref(0);
	const scrollTop = ref(false);
	//分页
	const page = ref(0);
	const size = ref(10);
	const currentPageindex = ref(0);
	const relation_id = ref('');
	const relation = ref(false);
	const contentText = ref({
		contentdown: '上拉显示更多',
		contentrefresh: '正在加载...',
		contentnomore: '没有更多数据了'
	});
	const bgColor = ref('transparent');
	const opacity = ref('')
	onPageScroll((e) => {
		if (e.scrollTop <= 44) {
			opacity.value = e.scrollTop / 44 * 1
		} else if (e.scrollTop > 44) {
			opacity.value = 1
		}
	});
	onLoad(option => {
		getBannerList();
		getMenuList();
	});
	onShow(() => {
		relation_id.value = uni.getStorageSync('relation_id');
		if (relation_id.value && relation_id.value !== 'undefined') {
			relation.value = true;
		} else {
			relation.value = false;
		}
		getmrsc();
		getHomeGoods();
	});
	onPageScroll(e => {
		scrollTop.value = e.scrollTop > 200;
	});
	onReachBottom(() => {
		page.value += 1;
		getHomeGoods('');
	});
	onPullDownRefresh(() => {
		page.value = 0;
		getHomeGoods("Refresh");
	});
	//banner
	const getBannerList = () => {
		proxy.$http.getT('/app/advert/list').then(res => {
			if (res.status === 0) {
				bannerList.splice(0, bannerList.length, ...res.data)
			}
		});
	};
	// 传进数组和指定个数，进行拆分
	const chunk = (array, size) => {
		//获取数组的长度，如果你传入的不是数组，那么获取到的就是undefined
		const length = array.length
		//判断不是数组，或者size没有设置，size小于1，就返回空数组
		if (!length || !size || size < 1) {
			return []
		}
		//核心部分
		let index = 0 //用来表示切割元素的范围start
		let resIndex = 0 //用来递增表示输出数组的下标

		//根据length和size算出输出数组的长度，并且创建它。
		let result = new Array(Math.ceil(length / size))
		//进行循环
		while (index < length) {
			//循环过程中设置result[0]和result[1]的值。该值根据array.slice切割得到。
			result[resIndex++] = array.slice(index, (index += size))
		}
		//输出新数组
		return result
	};
	//金刚区列表
	const getMenuList = () => {
		proxy.$http.getT('/app/selfActivity/state?state=1').then(res => {
			if (res.status === 0) {
				if (res.data.length > 0) {
					var datanew = chunk(res.data, 10)
					navlist.splice(0, navlist.length, ...datanew);
					navlist[0].push({
						image_url: '/static/image/index/delImage/rxbd.png',
						title: '热销榜单',
						url: '/my/pages/zysc/index/commodityList'
					}, {
						image_url: '/static/image/index/delImage/mm.png',
						title: '彩妆护肤',
						url: '/my/pages/zysc/index/commodityList'
					}, {
						image_url: '/static/image/index/delImage/kp.png',
						title: '模型卡片',
						url: '/my/pages/zysc/index/commodityList'
					}, {
						image_url: '/static/image/index/delImage/tp.png',
						title: '风景美拍',
						url: '/my/pages/zysc/index/commodityList'
					}, {
						image_url: '/static/image/index/delImage/lw.png',
						title: '好物宝贝',
						url: '/my/pages/zysc/index/commodityList'
					}, {
						image_url: '/static/image/index/delImage/mx.png',
						title: '限时秒杀',
						url: '/my/pages/zysc/index/commodityList'
					})
					console.log(navlist, "navlist")
					if (navlist.length > 5) {
						categoryHeight.value = "300rpx"
					} else {
						categoryHeight.value = "300rpx"
					}

				}
			}
		});
		proxy.$http.getT('/app/selfActivity/state?state=3').then(res => {
			if (res.status === 0) {
				if (res.data.length > 0) {
					jximg1.value = res.data[0].image_url;
				}
			}
		});
		proxy.$http.getT('/app/selfActivity/state?state=4').then(res => {
			if (res.status === 0) {
				if (res.data.length > 0) {
					rmimg1.value = res.data[0].image_url;
				}
			}
		});
		proxy.$http.getT('/app/selfActivity/state?state=5').then(res => {
			if (res.status === 0) {
				if (res.data.length > 0) {
					newsimg1.value = res.data[0].image_url;
				}
			}
		});
	};
	//推荐
	const getmrsc = () => {
		proxy.$http.getT('/app/goodss/recommend?page=0&size=3&sort=createAt').then(res => {
			if (res.status === 0) {
				mrscList.splice(0, mrscList.length, ...res.data.content);
			}
		});
	};
	// 精选好物
	const getHomeGoods = (type) => {
		loadingType.value = 1;
		let data = {
			page: page.value,
			size: size.value
		}
		proxy.$http.getT('/app/goodss/homeGoods', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					homegoodsList.splice(0, homegoodsList.length);
				}
				let grade = uni.getStorageSync('grade');
				res.data.content.forEach(d => {
					d.sales = d.sales > 10000 ? (d.sales / 10000).toFixed(1) + '万' : d.sales;
					homegoodsList.push(d);
				});
				if (res.data.content.length === size.value) {
					loadingType.value = 0;
				} else {
					loadingType.value = 3;
				}
			} else {
				loadingType.value = 2;
			}
			if (type === "Refresh") {
				uni.stopPullDownRefresh(); // 停止刷新
			}
		});
	};
	//回到顶部
	const topScrollTap = () => {
		uni.pageScrollTo({
			scrollTop: 0,
			duration: 300
		});
	};
	//更新分类指示器
	const categoryChange = (event) => {
		currentPageindex.value = event.detail.current;
	};
	//搜索
	const goSearch = () => {
		uni.navigateTo({
			url: '/my/pages/zysc/index/search'
		});
	};
	const goCommondityList = (name) => {
		uni.navigateTo({
			url: '/my/pages/zysc/index/commodityList?name=' + name
		});
	};
	const goDetail = (id) => {
		uni.navigateTo({
			url: '/my/pages/zysc/index/commoditydetail?ordersId=' + id
		});
	};
	/**
	 * @param {Object} url
	 */
	const toNavList = (url, title) => {
		console.log(url)
		// if (uni.getStorageSync('token')) {
		if (url.indexOf('/pages/') !== -1 || url.indexOf('/my/') !== -1 || url.indexOf('/package/') !== -
			1) {
			if (title == '我的订单') {
				uni.navigateTo({
					url: '/my/pages/zysc/my/myList'
				});
			} else if (title == '地址管理') {
				uni.navigateTo({
					url: '/my/pages/zysc/my/myaddress'
				});
			} else if (title == '商品分类') {
				uni.navigateTo({
					url: '/my/pages/zysc/categray/category'
				});
			} else if (title == '购物车') {
				uni.navigateTo({
					url: '/my/pages/zysc/shopcar/shopcar'
				});
			} else {
				uni.navigateTo({
					url: '/my/pages/zysc/index/commodityList?name=' + title
				})
			}
			console.log()
		} else {
			//#ifndef H5
			uni.navigateTo({
				url: '/pages/webView/webView?url=' + url
			});
			//#endif
			//#ifdef H5
			if (url.indexOf('http://') !== -1 && url.indexOf('https://') !== -1) {
				window.location.href = url;
			} else {
				window.location.href = 'http://' + url;
			}
			//#endif
		}
		// } else {
		// 	this.goLoginInfo();
		// }
	};
	//统一登录跳转
	// const goLoginInfo = () => {
	// 	uni.setStorageSync('href', '/pages/zysc/index/index')
	// 	uni.navigateTo({
	// 		url: '/pages/public/login'
	// 	})
	// };
</script>

<style lang="scss" scoped>
	@import '/static/scss/index.scss';
	@import '/static/css/index.css';

	page {
		background: #FFFFFF !important;
	}

	.topback {}

	.u-navbar {
		position: absolute;
		top: 0;
		left: 0;
		width: 100%;
		// z-index: 0;
		background: linear-gradient(to left, #fbfee8 0%, #ebf9ff 60%), linear-gradient(to bottom, #fbfee8 0%, #ebf9ff 60%);
		;
	}

	:deep().u-navbar__content {
		background: linear-gradient(to left, #fbfee8 0%, #ebf9ff 60%), linear-gradient(to bottom, #fbfee8 0%, #ebf9ff 60%);
		// background-color: transparent !important;
	}

	.index-views {
		padding: 0 20rpx;

		.index-views-item {
			width: calc((100%/3) - 5rpx);
			background-color: #F7FCFF;
			border-radius: 24rpx;
			padding: 20rpx 0;

			.index-views-item-title {
				width: 100%;
				text-align: center;
				font-size: 28rpx;
				font-weight: bold;
				color: #333333;
			}

			.index-views-item-title2 {
				width: 100%;
				text-align: center;
				font-size: 20rpx;
				color: #999999;
			}

			.index-views-item-img {
				display: flex;
				align-items: center;
				justify-content: center;
				margin-top: 20rpx;

				image {
					width: 90rpx;
					height: 105rpx;
				}
			}
		}
	}

	.sale {
		font-size: 20rpx;
		padding: 4rpx 20rpx;
		margin-left: 20rpx;
		font-weight: normal;
		text-align: center;
		color: #fff;
		background-color: #4CB6FF;
		border-radius: 24rpx 24rpx 24rpx 0;
	}

	.arrow_img {
		width: 78rpx;
		height: 23rpx;

	}

	.zy_jx_tit {
		font-size: 32rpx;
		font-family: YouSheBiaoTiHei;
		font-weight: bold;
		line-height: 32rpx;
		margin: 0 10rpx;
	}

	.reverse {
		display: flex;
		justify-content: flex-start;
		align-items: flex-end;
		margin-top: 28rpx;
		font-size: 24rpx;
		font-family: PingFang SC;
		/* font-weight: bold; */
		color: #FFFFFF;
		line-height: 32rpx;
	}

	.reverse>view:nth-child(1) {
		padding: 4rpx 10rpx;
		background: #FF2638;
		border-radius: 5px;
		color: #ffffff;
		margin-right: 20rpx;
		position: relative;
		top: 10rpx;
	}


	.index-conts {
		width: 200rpx;
		margin-bottom: 7px;
		overflow: hidden;
		-o-text-overflow: ellipsis;
		text-overflow: ellipsis;
		white-space: nowrap;
		display: block;
	}

	.indexr {
		color: #FFFFFF;
		background: #4CB6FF;
		font-size: 22rpx;
		padding-left: 12rpx;
		display: inline-block;
		padding-right: 13rpx;
		border-radius: 8rpx;
		margin-right: 8rpx;
		padding-top: 4rpx;
		padding-bottom: 2rpx;
	}

	.index-conts2 {
		font-size: 30rpx;
		font-weight: bold;
		position: absolute;
		float: left;
		color: #FF2638;
		width: 80%;
		text-align: left;
	}

	.header-imgsuo {
		width: 37rpx;
		// height: 31rpx;
		margin-right: 10rpx;
		align-items: center;
		display: block;
	}

	.limapboxqing2 {

		font-size: 28rpx;
		color: #333333;
		overflow: hidden;
		text-overflow: ellipsis;
		display: -webkit-box;
		-webkit-line-clamp: 2;
		-webkit-box-orient: vertical;
	}

	.icon_header {
		width: calc(700rpx - 40rpx);
		display: flex;
		height: 77rpx;
		align-items: center;
		line-height: 40rpx;
		padding: 0 20rpx;
		background-color: #FFFFFF;
		border-radius: 15rpx;
		margin-top: 14rpx;
		// margin-left: -20rpx;
	}

	.swiper-container {
		width: 690rpx;
		height: 300rpx;
		border-radius: 4rpx;
		transform: translateY(0);
		overflow: hidden;
		overflow: hidden !important;
		/* 兼容IOS，否则在swiper组件内的布局都不受border-radius和overflow的约束 */
		transform: translateY(0) !important;

		position: relative;
		top: 120rpx;
		right: 0rpx;
		left: 0;
		margin: auto;
		/* #ifdef H5 */
		padding-top: 20rpx;
		/* #endif */
	}

	.content-div {
		width: 100%;
		display: flex;
		justify-content: space-around;
		z-index: 999;
		background: linear-gradient(to left, #fbfee8 0%, #ebf9ff 60%), linear-gradient(to bottom, #fbfee8 0%, #ebf9ff 60%);
		position: fixed;
		width: 100%;
		height: 104rpx;
		z-index: 999999;
		/* #ifdef H5 */
		padding-top: 20rpx;
		margin-bottom: 20rpx;
		/* #endif */
	}

	.icon-headerI {
		font-size: 24rpx;
		color: #999999;
	}

	.news_title {
		font-weight: bold;
		color: #FF2638;
		margin-right: 32rpx;
		margin-left: 32rpx;
		width: 12rpx;
	}

	.header-wus {
		background-color: #F7FCFF;
		position: relative;
		margin: 0rpx 20rpx 0rpx 20rpx;
		border-radius: 28rpx;
		padding: 28rpx 28rpx 20rpx;
	}

	.header-wus2 {
		color: #333333;
		font-size: 32rpx;
		margin-bottom: 10rpx;
		font-weight: bold;
	}

	.header-wus3 {
		color: #333333;
		font-size: 30rpx;
		margin-bottom: 10rpx;
	}

	.home-bg {
		background: #FF2222;
		height: 350rpx;
		border-bottom-right-radius: 32rpx;
		border-bottom-left-radius: 32rpx;

	}


	.box-float {
		position: relative;
		border-radius: 10rpx;
		padding: 6rpx 0;
	}


	.icon_search {
		background: #f6f6f6;
		border-radius: 22px;
		height: 69rpx;
		line-height: 66rpx;
		font-size: 28rpx;
		color: #dcdcdc;
		text-align: left;
		text-indent: 17px;
	}

	.index_header {
		background: #FF332F;
		/* #ifdef H5 */
		height: 110rpx;
		/* #endif */
		/* #ifdef  APP-PLUS */
		height: 170rpx;
		padding-top: 50rpx;
		/* #endif */
		/* #ifdef MP-WEIXIN */
		height: 110rpx;
		/* #endif */
		background-size: 100%;
		position: fixed;
		z-index: 999;
		width: 100%;
		background: -webkit-linear-gradient(left, #FF2638 0, #FF2638 100%);
		background: -o-linear-gradient(left, #FF2638 0, #FF2638 100%);
		background: -ms-linear-gradient(left, #FF2638 0, #FF2638 100%);
		background: -webkit-gradient(linear, right top, left top, color-stop(0, #FF2638), to(#FF2638));
		background: -o-linear-gradient(right, #FF2638 0, #FF2638 100%);
		background: linear-gradient(to left, #FF2638 0, #FF2638 100%);
	}

	.category {
		width: 100%;
		/* #ifdef APP-PLUS */
		padding: 20rpx;
		/* #endif */
		/* #ifndef APP-PLUS */
		padding: 20rpx;
		/* #endif */

		.box {
			width: 100%;
			border-radius: 20rpx;
			background-color: #ffffff;

			.dots {
				display: flex;
				justify-content: center;
				height: 15rpx;
				width: calc(100% - 40rpx);

				view {
					width: 30rpx;
					height: 5rpx;
					background-color: rgba(0, 0, 0, 0.2);

					&.active {
						background-color: #ff570a;
					}
				}
			}

			.swiper {
				width: 100%;
				padding: 10rpx 0;

				.uni-swiper-dot {
					width: 20rpx;
				}

				.category-list {
					width: calc(100% - 40rpx);
					height: auto;
					display: flex;
					justify-content: flex-start;
					padding: 10rpx 0 0;
					flex-flow: wrap;

					.icon {
						width: 20%;
						display: flex;
						flex-flow: wrap;
						justify-content: center;
						font-size: 22rpx;
						color: #666;
						margin-bottom: 20rpx;

						image {
							width: 70%;
							height: 13.3vw;
						}

						view {
							width: 100%;
							display: flex;
							justify-content: center;
						}
					}
				}
			}
		}
	}

	.zy_search {
		width: 108rpx;
		height: 74rpx;
		line-height: 74rpx;
		text-align: center;
		background: #4CB6FF;
		color: #ffffff;
		border-radius: 16rpx;
		position: relative;
		right: -16rpx;
	}

	.red_bg {
		width: 100%;
		/* #ifdef MP-WEIXIN */
		height: 300rpx;
		/* #endif */
		/* #ifndef MP-WEIXIN */
		height: 414rpx;
		/* #endif */
		// border-radius: 0 0 34% 34%;
		// background-color: #4CB6FF;
		background: linear-gradient(to left, #fbfee8 0%, #ebf9ff 60%), linear-gradient(to bottom, #fbfee8 0%, #ebf9ff 60%);
		
	}
</style>