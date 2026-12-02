<template>
	<view>
		<!-- #ifndef H5 -->
		<up-navbar :title="city" :autoBack="true"></up-navbar>
		<!-- #endif -->
		<view class="container_image" v-if="imgList.length > 0">
			<ImageGallery :images="imgList" />
		</view>
		<view class="openxc" @click="previewImage(-1)" v-if="imgList.length > 0">
			<view class="f24 cFF">打开相册</view>
			<image src="/static/image/mdd/xiangce.png" mode="" style="width: 23rpx;height: 23rpx;"></image>
		</view>
		<view class="shop-container">
			<view class="shop-tab">
				<view :class="shopIndex == 0?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(0)">
					<image src="/static/image/index/tabimage.png" mode="" v-if="shopIndex == 0"></image>
					<view class="shop-text">精选路线</view>
				</view>
				<view :class="shopIndex == 1?'shoptab-item-aic':'shoptab-item'" @click="changeShopTab(1)">
					<image src="/static/image/index/tabimage.png" mode="" v-if="shopIndex == 1"></image>
					<view class="shop-text">用户分享</view>
				</view>
			</view>
			<view class="lxbox" v-if="shopIndex == 0">
				<view class="lx" style="margin-bottom: 20rpx;" v-for="item,index in jxList"
					@click="routeGo('/subpackage/activity/activityDet?baseInfoId='+item.id)">
					<image :src="item.imgUrl?item.imgUrl:'/static/logo.png'" mode="aspectFill"
						style="width: 100%;height: 368rpx;">
					</image>
					<view class="padding-lr" style="margin-top: -15%;position: relative;z-index: 2;background-color: #FFFFFF;">
						<view class="f34 padding-top-sm text-cut2">{{item.title || ''}}</view>
						<view class="flex justify-between align-center">
							<view class="lxtag">
								<view class="" v-for="tag in item.tag.split(',').splice(0,3)">{{tag}}</view>
							</view>
							<view class=""><text class="cF8 f28">￥</text><text class="cF8 f38 text-bold">{{item.price}}</text><text
									class="cF8 f28">起</text>
							</view>
						</view>
					</view>
					<view style="border-top: 1px solid #F0F0F2;width: calc(100% - 60rpx);margin: auto;" v-if="item.commentVo">
					</view>
					<view class="flex padding-tb-sm padding-lr" v-if="item.commentVo">
						<image :src="item.commentVo?item.commentVo.userEntity.avatar:'../../static/logo.png'" mode="aspectFill"
							style="width: 40rpx;height: 40rpx;border-radius: 50%;margin-right: 10rpx;"></image>
						<view class="f24" style="color: #AB7B61;">"{{item.commentVo.content}}"</view>
					</view>
				</view>
				<empty v-if="jxList.length==0"></empty>
				<up-loadmore :status="status" v-if="jxList.length>0" />
			</view>
			<view class="" v-if="shopIndex == 1">
				<view class="sharebox" v-for="item,index in talkList" :key="index"
					@click="routeGo('/pages/destination/destinationDet?talkId='+item.talkId)">
					<view class="flex justify-between">
						<view class="flex">
							<image :src="item.userEntity&&item.userEntity.avatar?item.userEntity.avatar:'/static/logo.png'" mode=""
								style="width: 74rpx;height: 74rpx;border-radius: 50%;margin-right: 20rpx;"></image>
							<view class="">
								<view class="flex align-center">
									<text class="f26">{{item.userEntity&&item.userEntity.userName?item.userEntity.userName:'匿名'}}</text>
									<view class="xbtag" v-if="item.userEntity">
										<image src="/subpackage/static/nv.png" mode="" v-if="item.userEntity.sex == 2"
											style="width: 20rpx;height: 20rpx;margin-left: 10rpx;">
										</image>
										<image src="/subpackage/static/nan.png" mode="" v-if="item.userEntity.sex == 1"
											style="width: 20rpx;height: 20rpx;margin-left: 10rpx;">
										</image>
										<view class="cFF f20">{{item.userEntity.age||'18'}}</view>
									</view>
								</view>
								<view class="f24 c99">{{item.createTime||''}}</view>
							</view>
						</view>
						<template v-if="userId != item.userId">
							<view class="gzbtn" v-if="item.hasFollow == false" @click.stop="followUser(item)">关注</view>
							<view class="gzbtn" v-if="item.hasFollow == true" @click.stop="followUser(item)">已关注</view>
						</template>
					</view>
					<view class="f28 margin-tb">
						{{item.title}} {{item.content}}
					</view>
					<view class="pjImage">
						<view class="" v-if="item.img">
							<image :src="img" mode="aspectFill" class="addimage" v-for="(img,imgIndex) in item.img.split(',')">
							</image>
						</view>
						<view class="" v-if="item.videoUrl">
							<image :src="img" mode="aspectFill" class="addimage" v-for="(img,imgIndex) in item.videoUrl.split(',')">
							</image>
						</view>
					</view>
					<view class="flex align-center justify-between">
						<view class="f24 c99">{{item.popularValue||'0'}}浏览</view>
						<view class="flex align-center">
							<image src="/my/static/dianzan_kuai.png" mode="" style="width: 36rpx;height: 36rpx;margin-right: 8rpx;"
								v-if="item.hasGood == false" @click.stop="dzTalk(item)"></image>
							<image src="/my/static/dianzan_kuai_.png" mode="" style="width: 36rpx;height: 36rpx;margin-right: 8rpx;"
								v-if="item.hasGood == true" @click.stop="dzTalk(item)"></image>
							<view class="f24">点赞</view>
						</view>
						<view class="flex align-center">
							<image src="/my/static/pinglun.png" mode="" style="width: 36rpx;height: 36rpx;margin-right: 8rpx;">
							</image>
							<view class="f24" @click="routeGo('/pages/destination/destinationDet?talkId='+item.talkId)">评论</view>
						</view>
					</view>
				</view>
				<up-loadmore :status="status" v-if="talkList.length!=0" />
				<empty v-if="talkList.length==0"></empty>
			</view>
		</view>


		<view style="height: 100rpx;"></view>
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
		onShareAppMessage
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	import config from '@/common/config.js';
	import ImageGallery from '@/components/ImageGallery.vue';
	const {
		proxy
	} = getCurrentInstance();




	const imgList = reactive([]);
	const shopIndex = ref(0);


	const city = ref(''); //所选目的地


	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const jxList = reactive([]);
	// 目的地精选路线
	const baseList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			choiceness: choiceness.value, //精选路线 1是 2否
			areaName: city.value,
			status: 1
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/baseInfo/destination', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					jxList.splice(0, jxList.length, ...res.data.records);
				} else {
					jxList.push(...res.data.records);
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
	// 点赞/取消点赞动态
	const dzTalk = (item) => {
		let data = {
			talkId: item.talkId,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.postJson('/app/talk/saveGoodTalk', data).then(res => {
			if (res.code == 0) {
				page.value = 1
				setTimeout(() => {
					getTalkList()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 用户分享
	const talkList = reactive([]);
	const getTalkList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			city: city.value
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.getT('/app/talk/page', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					talkList.splice(0, talkList.length, ...res.data.records);
				} else {
					talkList.push(...res.data.records);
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
	const popular = ref(''); //热门 
	const choiceness = ref(''); //精选 
	const getImgList = () => {
		let data = {
			city: city.value
		};
		if (popular.value) {
			data.popular = popular.value
		}
		if (choiceness.value) {
			data.choiceness = choiceness.value
		}
		proxy.$http.postJson('/app/destination/page', data).then(res => {
			if (res.code == 0) {
				if (res.data && res.data.records.length > 0) {
					imgList.splice(0, imgList.length, ...res.data.records[0].album.split(','))
				}
				console.log(imgList, 'imgList')
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}
	const changeShopTab = (index) => { //
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		shopIndex.value = index
		if (shopIndex.value == 0) {
			page.value = 1
			status.value = 'loadmore';
			baseList()
		} else {
			page.value = 1
			status.value = 'loadmore';
			getTalkList()
		}
		console.log(shopIndex.value, "shopIndexshopIndex")
	};
	// 关注/取关用户
	const followUser = (item) => {
		if (item.hasFollow == false) {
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
					getTalkList()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	}
	const itemRows = computed(() => { //图片排列计算
		const rows = [];
		let currentRow = [];
		let images = imgList ? imgList : '';
		for (let i = 1; i < images.length; i++) {
			currentRow.push(images[i]);
			if (currentRow.length === 3) {
				rows.push(currentRow);
				currentRow = [];
			}
		}
		if (currentRow.length) {
			rows.push(currentRow); // 如果最后一行不足 3 个项目，剩下的放在最后一行
		}
		console.log(rows, "rows")
		return rows;
	});
	const previewImage = (index) => {
		let that = this;
		let urls = imgList
		if (index != -1) {
			uni.previewImage({
				current: urls[index], // 当前显示图片的http链接
				urls: urls, // 需要预览的图片http链接列表
			});
		} else {
			uni.previewImage({
				urls: urls, // 需要预览的图片http链接列表
			});
		}

	};
	const userId = ref('');
	onLoad(option => {
		if (option.popular) {
			popular.value = option.popular
		}
		if (option.choiceness) {
			choiceness.value = option.choiceness
		}
		if (option.city) {
			city.value = option.city
		}
		userId.value = uni.getStorageSync('userId')
	});
	onShow(() => {
		baseList()
		getImgList()
	});
	onPullDownRefresh(() => {
		page.value = 1;
		status.value = 'loadmore';
		if (shopIndex.value == 0) {
			baseList()
		} else {
			getTalkList()
		}
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			if (shopIndex.value == 0) {
				baseList()
			} else {
				getTalkList()
			}
		}
	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #F7F7F9;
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

	.item-large:first-child {
		width: 500rpx;
		height: 500rpx;
		margin-bottom: 5rpx;

		image {
			width: 100%;
			height: 100%;
			display: block;
		}
	}

	.item-large_ {
		width: 246rpx;
		height: 248rpx;

		image {
			width: 100%;
			height: 100%;
		}
	}

	.pjImage {
		// padding: 0 0 0rpx 70rpx;
		display: flex;
		flex-wrap: wrap;
		margin-top: 15rpx;

		image {
			// margin-right: 15rpx;
			margin-bottom: 20rpx;
		}
	}

	// .pjImage image:nth-child(3n) {
	// 	margin-right: 0 !important;
	// }

	.xbtag {
		border-radius: 10rpx;
		background-color: #38CAFF;
		width: max-content;
		height: 30rpx;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		line-height: 30rpx;
		padding-right: 10rpx;
		margin-left: 10rpx;

		image {
			// margin-top: 4rpx;
		}
	}

	.gzbtn {
		border: solid 1rpx #4CB6FF;
		color: #4CB6FF;
		font-size: 24rpx;
		width: 110rpx;
		border-radius: 26rpx;
		height: 52rpx;
		text-align: center;
		line-height: 55rpx;
	}

	.sharebox {
		width: calc(100% - 120rpx);
		margin: auto;
		border-radius: 24rpx;
		background-color: #FFFFFF;
		padding: 30rpx;
		margin-bottom: 20rpx;
	}

	.openxc {
		background-color: rgba(27, 27, 27, 0.5);
		padding: 6rpx 17rpx;
		border-radius: 22rpx;
		position: absolute;
		top: 35%;
		right: 15px;
		display: flex;
		align-items: center;
		width: 130rpx;

		view {
			margin-right: 10rpx;
		}
	}

	.lxtag {
		display: flex;
		padding-top: 20rpx;
		padding-bottom: 25rpx;

		view {
			padding: 0rpx 10rpx;
			height: 40rpx;
			text-align: center;
			color: #EC7D31;
			background-color: #FFECDE;
			border-radius: 8rpx;
			font-size: 24rpx;
			margin-right: 10rpx;
			line-height: 40rpx;
		}
	}

	.lx {
		width: calc(100% - 60rpx);
		margin: auto;
		border-radius: 24rpx;
		overflow: hidden;
		background-color: #FFFFFF;
	}

	.shop-tab {
		display: flex;
		// justify-content: space-between;
		border-radius: 32rpx 32rpx 0 0;
		margin-bottom: 10rpx;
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

	.shop-container {
		width: 100%;
		position: relative;
		background-color: #F7F7F9;
		overflow: hidden;
		border-radius: 32rpx 32rpx 0 0;
		z-index: 9;
		margin-top: -15%;

	}

	.container_image {
		// display: flex;
		width: 100%;
		// padding: 10px;
		// border-radius: 10px;
		/* 添加圆角 */
		// overflow: hidden;
		/* 确保内容不会溢出容器 */
		/* #ifndef H5 */
		margin-top: 12%;
		/* #endif */
	}

	.item-large-container {
		width: 100%;
		display: flex;
		// flex-direction: column;
		// gap: 1px;

		// border-radius: 10px;
		/* 给大图或视频添加圆角 */
		overflow: hidden;
		/* 确保内容不会溢出容器 */
	}

	.item-small {
		position: relative;
		height: 120px;
	}

	.image-small {
		width: 100%;
		height: 120px;
		object-fit: cover;
	}

	.tag-left {
		width: 120rpx;
		// border: solid 1rpx;
	}

	.btnjq {
		color: #37CC64;
		border: 1rpx #37CC64 solid;
		width: 200rpx;
		height: 72rpx;
		border-radius: 36rpx;
		font-size: 28rpx;
		text-align: center;
		line-height: 72rpx;
		margin-right: 20rpx;
	}

	.btnbm {
		color: #FFFFFF;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: 200rpx;
		height: 72rpx;
		border-radius: 36rpx;
		font-size: 28rpx;
		text-align: center;
		line-height: 72rpx;
	}

	.footer {
		background-color: #FFFFFF;
		position: fixed;
		padding: 14rpx 0;
		bottom: 0;
		width: 100%;
		margin: auto;
		display: flex;
		justify-content: space-between;
	}

	.buy-text {
		line-height: 40rpx;
	}

	.buyxz {
		padding: 29rpx 30rpx 82rpx 30rpx;
	}

	.table-name {
		width: 30%;
		border-right: 1px solid #CCCCCC;
		display: flex;
		justify-content: center;
		align-items: center;
		padding: 35rpx 0;
	}

	.table-cont {
		width: 70%;
		display: flex;
		justify-content: center;
		flex-direction: column;
		padding: 10rpx 5rpx;
	}

	.table {
		border-radius: 24rpx;
		border: solid 1rpx #CCCCCC;
		width: calc(100% - 60rpx);
		margin: auto;
		overflow: hidden;
	}

	.table-title {
		font-size: 28rpx;
		color: #232323;
		font-weight: bold;
		width: 100%;
		background-color: #F6F7FB;
		height: 85rpx;
		line-height: 85rpx;
		padding-left: 30rpx;
		border-bottom: solid 1rpx #CCCCCC;
	}

	.trip {
		background-color: #F6F6FF;
		border-radius: 24rpx;
		width: calc(100% - 50rpx);
		margin: auto;
	}

	.trip-image {
		padding: 0 30rpx 30rpx 30rpx;
		display: flex;
		justify-content: space-between;

		image {
			width: calc((100% / 2) - 10rpx);
			height: 160rpx;
		}
	}

	.trip-title {
		padding: 0rpx 0 17rpx 0;
	}

	.maxCategory {
		display: flex;
		align-items: center;
	}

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

	.scroll_tab {
		width: 100%;
	}

	.date-view {
		border-radius: 15rpx;
		width: 200rpx;
		background-color: #F7F7F7;
		overflow: hidden;
		margin-right: 20rpx;

		.ym {
			background-color: #D9D9D9;
			line-height: 40rpx;
		}
	}

	.date-view_ {
		border-radius: 15rpx;
		width: 200rpx;
		background-color: #DFF2FF;
		overflow: hidden;
		margin-right: 20rpx;
		border: solid 1rpx #4CB6FF;

		.ym {
			background-color: #8ACFFF;
			line-height: 40rpx;
		}
	}

	.date-box {
		margin: 19rpx 0;
		background-color: #FFFFFF;
		padding: 30rpx 20rpx;
	}

	.date-box_ {
		// margin: 19rpx 0;
		background-color: #FFFFFF;
		padding: 15rpx 20rpx;
	}

	.phone-box {
		width: calc(100% - 60rpx);
		margin: auto;
		margin: 19rpx 0;
		background-color: #FFFFFF;
		padding: 20rpx 20rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.dzbtn {
		background: linear-gradient(90deg, #4EE3D6 0%, #00C0FA 100%);
		width: 95rpx;
		height: 39rpx;
		color: #FFFFFF;
		border-radius: 20rpx;
		font-size: 22rpx;
		line-height: 39rpx;
		padding-left: 11rpx;
		display: flex;
		align-items: center;
	}

	.tag_ {
		border-radius: 20rpx;
		background-color: #FFEEEC;
		color: #F9284A;
		font-size: 22rpx;
		width: max-content;
		height: 40rpx;
		line-height: 40rpx;
		padding: 0 16rpx;
	}

	.activity-box {
		border-radius: 30rpx 30rpx 0rpx 0rpx;
		background: #FFFFFF;
		width: 100%;
		margin-top: -7%;
		position: relative;
	}

	.price {
		color: #FF3333;
		font-size: 50rpx;
	}

	.activity-price {
		padding: 40rpx 30rpx 28rpx 30rpx;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.activity-title {
		font-size: 34rpx;
		color: #333333;
		font-weight: 600;
		width: calc(100% - 60rpx);
		margin: auto;
	}

	.box {
		width: calc(100% - 60rpx);
		margin: 30rpx auto;
	}

	.image-wrapper {
		// position: relative;
		// display: inline-block;
	}

	.image-item {
		width: 50rpx;
		height: 50rpx;
		border-radius: 50%;
	}

	// .image-item:nth-child(n + 2) {
	// 	transform: translateX(-50%);
	// }

	:deep().u-tabs__wrapper__nav__line {
		background-color: transparent !important;
	}
</style>