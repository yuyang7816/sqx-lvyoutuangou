<template>
	<view>
		<view class="search-pop">
			<view class="main-title" style="background: #4CB6FF;">
				<view class="search-tab">
					<!-- <view class="close-src" @tap="navigateBack"><text class="iconfont icon-zuojiantou"></text></view> -->
					<view class="search">
						<input type="text" v-model="keywords" :placeholder="placeholder" class="search_area" @input="searchInput"
							@confirm="submitSearch" />
					</view>
					<!-- <image class="image-src"
						src="https://renwu.xiansqx.com/img/20210820/2eb99ae417e745ab9becc118b729c318.png"
						style="width: 40rpx;height: 40rpx;margin-top: -50rpx;" @tap='openPopus'></image> -->
				</view>
			</view>
			<view class="tui-tabs">
				<scroll-view id="tab-bar" scroll-with-animation class="tui-scroll-h" :scroll-x="true" :show-scrollbar="false"
					style="border-bottom: 2rpx solid #F8F8F8;">
					<view style="display: flex;align-items: center; justify-content: space-around;">
						<view v-for="(tab, index) in tabBars" :id="tab.id" :data-current="index" @tap='tabSlect(tab)'>
							<view class="tui-tab-item-title" :class="{ 'tui-tab-item-title-active': tabIndex == tab.id }">
								{{ tab.name }}</view>
						</view>
					</view>
				</scroll-view>
			</view>
		</view>
		<uni-popup ref="popus" type="top">
			<view
				style="width: 100%;height: max-content;background: #FFFFFF;padding: 20rpx 20rpx 100rpx 20rpx;margin-top: 120rpx;">
				<view class="">品牌</view>
				<view style="display: flex;flex-wrap: wrap;flex-wrap: wrap;">
					<view style="display: flex;flex-wrap: wrap;margin-left: 10rpx;" v-for="(item,ind) in brandList"
						@tap='checkState(item)'>
						<view
							:style="item.brandId == brandIndex?
							'width: 150rpx; height: 50rpx;background: #F2F2F2;text-align: center;border-radius: 50rpx;line-height: 50rpx;margin: 20rpx 0rpx 0rpx 10rpx;border: 1rpx solid #e10a07;'
							: 'width: 150rpx; height: 50rpx;background: #F2F2F2;text-align: center;border-radius: 50rpx;line-height: 50rpx;margin: 20rpx 0rpx 0rpx 10rpx;'">
							{{item.brandName}}
						</view>
					</view>
				</view>
			</view>
		</uni-popup>

		<view class="container_box">
			<view
				style="width: 345rpx;background-color: #FFFFFF; border-radius: 20rpx;margin-left: 20rpx; margin-top: 20rpx;box-shadow: rgba(183, 183, 183, 0.3) 1px 1px 10px 1px;"
				@tap='goDetail(item.id)' v-for="(item,index) in list" :key='index'>
				<image :src="item.coverImg"
					style="width: 345rpx;height: 340rpx;border-top-left-radius:20rpx;border-top-right-radius:20rpx;">
				</image>

				<view style="padding: 16rpx 2rpx 16rpx 16rpx;">
					<view style="width: 100%;">

						<text class="limapboxqing2"><text class="indexr" style=""><text>自营</text></text>{{ item.title }}</text>
					</view>
				</view>
				<view>
					<view style="padding: 0rpx 15rpx;display: flex;margin:15rpx 0;">
						<view
							style="width: 40%;font-size: 38rpx;color: #FF2A47;font-weight: 700;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;">
							¥{{item.memberPrice}}</view>
						<view
							style="width: 60%;font-size: 24rpx;color: #999999;margin-top: 10rpx;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;text-align: right;">
							{{item.sales}}人已购买
						</view>
					</view>
				</view>
			</view>

			<!-- 悬浮上拉 -->
			<view class="scroll_top" @tap="topScrollTap" v-bind:class="[scrollTop ? 'active' : '','']" style="bottom: 56px;">
				<text class="iconfont icon-shangla"></text>
			</view>

			<!-- 加载更多提示 -->
			<view class="s-col is-col-24" v-if="list.length > 0">
				<load-more :loadingType="loadingType" :contentText="contentText"></load-more>
			</view>
			<!-- 加载更多提示 -->
			<empty style="width: 100%;" v-if="list.length === 0" des="暂无数据" show="false"></empty>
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
	import loadMore from '@/components/uni-pro/load-more.vue';
	const {
		proxy
	} = getCurrentInstance();
	const placeholder = ref('输入关键字或粘贴宝贝标题');
	const tabIndex = ref('0');
	const tabBars = reactive([{
			name: '综合',
			id: '0',
			status: 'createAt'
		},
		{
			name: '销量',
			id: '1',
			status: 'sales'
		},
		{
			name: '超低价',
			id: '2',
			status: 'price'
		}
	]);
	const keywords = ref('');
	const tabStatus = ref('createAt');
	const popus = ref(null);
	const page = ref(0);
	const size = ref(10);
	const list = reactive([]);
	const loadingType = ref(0);
	const type = ref('');
	const brandId = ref('');
	const relation = ref(false);
	const brandIndex = ref(0);
	const scrollTop = ref(false);
	//筛选列表
	const brandList = reactive([]);
	const contentText = ref({
		contentdown: '上拉显示更多',
		contentrefresh: '正在加载...',
		contentnomore: '没有更多数据了'
	});


	onLoad(e => {
		let relation_id = uni.getStorageSync('relation_id');
		if (relation_id && relation_id !== 'undefined') {
			relation.value = true;
		} else {
			relation.value = false;
		}
		if (e.keyword) {
			keywords.value = e.keyword;
		}
		getList('', tabStatus.value);
		getBrandList();
	});
	onPageScroll(e => {
		scrollTop.value = e.scrollTop > 200;
	});
	onReachBottom(() => {
		page.value += 1;
		getList('', tabStatus.value);
	});
	onPullDownRefresh(() => {
		page.value = 0;
		getList('Refresh', tabStatus.value);
	});
	const topScrollTap = () => {
		uni.pageScrollTo({
			scrollTop: 0,
			duration: 300
		});
	};
	const goDetail = (id) => {
		uni.navigateTo({
			url: './commoditydetail?ordersId=' + id
		});
	};
	const checkState = (item) => {
		if (item.brandId === brandIndex.value) {
			brandIndex.value = 0;
			brandId.value = '';
		} else {
			brandIndex.value = item.brandId;
			brandId.value = item.brandId;
		}
		getList('', tabStatus.value);
		popus.value.close();
	};
	const getBrandList = () => {
		proxy.$http.getT('/app/goodss/brandList?title=' + keywords.value).then(res => {
			if (res.status === 0) {
				res.data.forEach(d => {
					brandList.push(d);
				});
			}
		});
	};
	//返回上一页
	const navigateBack = () => {
		uni.navigateBack();
	};
	//输入回掉
	const searchInput = (e) => {
		keywords.value = e.detail.value;
	};
	//搜索
	const submitSearch = () => {
		getList('', tabStatus.value)
	};
	//打开筛选弹窗
	const openPopus = () => {
		if (brandList.length == 0) {
			uni.showToast({
				title: '暂无可筛选内容',
				icon: 'none'
			})
		} else {
			popus.value.open();
		}

	};
	const tabSlect = (item) => {
		switchTab(item.id);
	};
	const switchTab = (index) => {
		page.value = 0;
		tabIndex.value = index;
		tabStatus.value = tabBars[index].status;
		list.splice(0, list.length);
		getList('', tabStatus.value);
	};
	const getList = (type, sort) => {
		loadingType.value = 1;
		uni.showLoading({
			title: '加载中...'
		});
		let data = {
			page: page.value,
			size: size.value,
			type: type.value,
			title: keywords.value,
			sort: sort,
			brandId: brandId.value
		}
		proxy.$http.getT('/app/goodss/userList', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					list.splice(0, list.length)
				}
				let grade = uni.getStorageSync('grade');
				res.data.content.forEach(d => {
					d.sales = d.sales > 10000 ? (d.sales / 10000).toFixed(1) + '万' : d.sales;
					list.push(d);
				});
				if (res.data.content.length === size.value) {
					loadingType.value = 0;
				} else {
					loadingType.value = 3;
				}
			} else {
				loadingType.value = 2;
			}
			uni.hideLoading();
			if (type === 'Refresh') {
				uni.stopPullDownRefresh(); // 停止刷新
			}
		});
	};
</script>


<style lang="less">
	@import '/static/scss/index.scss';
	@import '/static/css/index.css';

	page {
		background: #F8F8F8;
	}

	.container_box {
		display: flex;
		flex-wrap: wrap;
		/* #ifdef APP */
		margin-top: -25rpx;
		/* #endif */
		padding-top: 50rpx;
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

	.indexr {
		color: #FFFFFF;
		font-size: 22rpx;
		padding-left: 12rpx;
		display: inline-block;
		padding-right: 13rpx;
		border-radius: 8rpx;
		margin-right: 8rpx;
		padding-top: 4rpx;
		line-height: 38rpx;

		background-color: #4CB6FF;
	}

	.main-title {

		border-bottom-color: transparent;
		// padding: 16rpx 20rpx;
		position: fixed;
		top: 0;
		left: 0;
		width: 100%;
		z-index: 120;
		display: block;
		box-sizing: border-box;
	}

	.search-pop .search-tab {
		/* #ifdef APP-PLUS */
		margin: 10rpx 0 20rpx;
		/* #endif */
		/* #ifndef APP-PLUS */
		margin: 10rpx 0 20rpx;
		/* #endif */
		color: #fff;
		font-size: 32rpx;
		text-align: center;
	}

	.search-pop .search-tab .my-sub-src {
		margin: 0 auto 0 40rpx;
		display: inline-block;
		color: #fff;
		line-height: 60rpx;
		margin-bottom: 20rpx !important;
	}

	.search-pop .search-tab .my-sub-src:nth-child(1) {
		margin-left: 0px !important;
	}

	.main-title .search-tab .cur {
		opacity: 1;
		border-bottom: 2rpx solid #fff;
	}

	.main-title .search-tab .close-src {
		position: absolute;
		left: 20rpx;
		display: block;
		float: left;
		color: #ffffff;
		margin-top: 10rpx;
	}

	.main-title .search-tab .image-src {
		position: fixed;
		left: 680rpx;
		display: block;
		float: right;
		color: #ffffff;
	}

	.main-title .search-tab .close-src .iconfont {
		font-size: 40rpx;
	}

	.main-title .search {
		background-color: #fff;
		border-radius: 40rpx;
		width: calc(100% - 60rpx);
		position: relative;
		padding: 0rpx 18rpx;
		// height: 64rpx;
		// line-height: 64rpx;
		font-size: 26rpx;
		margin: auto;
		margin-top: 20rpx;
		/* #ifdef APP-PLUS */
		// margin-top: 10rpx;
		/* #endif */
	}

	.search_submit {
		width: 25%;
		height: 64rpx;
		background: #ffb925;
		color: #fff;
		float: right;
		margin-top: -64rpx;
		position: relative;
		border-radius: 32rpx;
		margin-right: -32rpx;
		z-index: 30;
	}

	.clear {
		width: 70rpx;
		background: white;
		color: crimson;
		position: absolute;
		z-index: 999;
		font-size: 32rpx;
		/* height: 56rpx; */
		margin-left: 86rpx;
		margin-top: -64rpx;
	}

	.main-title .search input {
		border: none;
		outline: 0;
		height: 64rpx;
		font-size: 26rpx;
		line-height: 60rpx;
		background: #fff;
		color: #666;
		border-radius: 10rpx;
		padding: 0 0 0 10rpx;
		text-align: left;
	}

	.main-title .search input.search_area {
		background-color: transparent;
		position: relative;
		z-index: 99;
		width: 80%;
		color: #333;
		font-size: 28rpx;
	}

	.tui-tabs {
		flex: 1;
		flex-direction: column;
		overflow: hidden;
		background-color: #fafafa;
		/* #ifdef MP-ALIPAY || MP-BAIDU */
		height: 100vh;
		/* #endif */
		padding-top: 130rpx;
		/* #ifdef APP-PLUS */
		padding-top: 160rpx;
		/* #endif */
	}

	.tui-scroll-h {
		width: 750rpx;
		height: 80rpx;
		background-color: #ffffff;
		flex-direction: row;
		/* #ifndef APP-PLUS */
		white-space: nowrap;
		/* #endif */
		/* #ifdef APP-PLUS */
		position: fixed;
		top: 44px;
		left: 0;
		margin-top: 10rpx;
		z-index: 999;
		/* #endif */
		/* #ifdef H5 */
		position: fixed;
		top: 44px;
		left: 0;
		margin-top: 10rpx;
		z-index: 999;
		/* #endif */
		/* #ifdef MP-WEIXIN */
		position: fixed;
		top: 32px;
		left: 0;
		margin-top: 40rpx;
		z-index: 999;
		/* #endif */
	}

	.tui-line-h {
		/* #ifdef APP-PLUS */
		height: 1rpx;
		background-color: #cccccc;
		/* #endif */
		position: relative;
	}

	/* #ifndef APP-PLUS*/
	.tui-line-h::after {
		content: '';
		position: absolute;
		border-bottom: 1rpx solid #cccccc;
		-webkit-transform: scaleY(0.5);
		transform: scaleY(0.5);
		bottom: 0;
		right: 0;
		left: 0;
	}

	/* #endif */

	.tui-tab-item {
		/* #ifndef APP-PLUS */
		display: flex;
		/* #endif */
	}

	.tui-tab-item-title {
		color: #555;
		font-size: 30rpx;
		height: 80rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		box-sizing: border-box;
		flex-wrap: nowrap;
		/* #ifndef APP-PLUS */
		white-space: nowrap;
		/* #endif */
	}

	.tui-tab-item-title-active {
		color: #4CB6FF;
		font-size: 32rpx;
		font-weight: bold;
		border-bottom-width: 6rpx;
		text-align: center;
	}
</style>