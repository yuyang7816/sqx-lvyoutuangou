<template>
	<view class="">
		<view class="container_box">
			<view class="padding"
				style="background-color: #FFFFFF;width: calc(100% - 120rpx);margin: auto;margin-bottom: 20rpx;border-radius: 12rpx;"
				v-for="item in commentList">
				<view class="flex justify-between" @click="routeGo('/subpackage/destination/dynamicPage?userId='+item.userId)">
					<view class="flex align-center">
						<image :src="item.userEntity.avatar?item.userEntity.avatar:'../../static/logo.png'" mode=""
							style="width: 50rpx;height: 50rpx;border-radius: 4rpx;margin-right: 20rpx;">
						</image>
						<view class="f28">{{hideMiddleDigits(item.userEntity.userName)||'匿名'}}</view>
					</view>
					<view class="" v-if="baseInfoId">
						<image src="/static/image/index/startl.png" mode="" style="width: 18rpx;height: 16rpx;margin-right: 5rpx;"
							v-for="item in item.starNum"></image>
						<image src="/static/image/index/starth.png" mode="" style="width: 18rpx;height: 16rpx;"
							v-for="item in (5 - item.starNum)">
						</image>
					</view>
					<view class="demo-tag-text flex align-center" v-if="talkId">
						<view class="" @click="dzComment(item)">
							<image src="/static/image/index/anxin_.png" mode="" style="width: 32rpx;height: 29rpx;"
								v-if="item.hasGood ==  true"></image>
							<image src="/static/image/index/aixin.png" mode="" style="width: 32rpx;height: 29rpx;"
								v-if="item.hasGood ==  false"></image>
						</view>
						<view class="c99 f28" style="margin-left: 8rpx;">
							{{item.likeCount > 99?'99+':item.likeCount || ''}}
						</view>
					</view>
				</view>
				<view class="f28 c99" style="padding: 15rpx 0 10rpx 70rpx;">{{item.content||''}}</view>
				<view class="pjImage">
					<image :src="img" mode="" style="width: 160rpx;height: 160rpx;border-radius: 15rpx;"
						v-for="img,index in item.contentImgList" @click="previewImageOther(item.contentImgList,index)">
					</image>
				</view>
				<view class="f28 c99" style="padding: 0rpx 0 10rpx 70rpx;">{{item.createTime||''}}</view>
			</view>
		</view>

		<up-loadmore :status="status" v-if="commentList.length>0" />
		<empty v-if="commentList.length==0"></empty>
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
	import config from '@/common/config.js'
	const {
		proxy
	} = getCurrentInstance();
	// 动态ID
	const talkId = ref('');
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 评论列表
	const commentList = reactive([]);
	// 团游ID
	const baseInfoId = ref('');


	// 获取动态评论列表
	const getCommentList = () => {

		let data = {
			page: page.value,
			limit: 10,
			// userId: uni.getStorageSync('userId')
		};
		if (baseInfoId.value) {
			data.targetId = baseInfoId.value
			data.targetType = 2
		} else {
			data.targetId = talkId.value
			data.targetType = 1
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/comment/commentList', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					commentList.splice(0, commentList.length, ...res.data.records);
				} else {
					commentList.push(...res.data.records);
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
	};
	// 查看图片
	const previewImageOther = (urls, index) => {
		uni.previewImage({
			urls: urls,
			current: index
		})
	};
	// 点赞/取消评论
	const dzComment = (item) => {
		let data = {
			commentId: item.commentId,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.postJson('/app/talk/saveGoodComment', data).then(res => {
			if (res.code == 0) {
				setTimeout(() => {
					getCommentList()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	onLoad(option => {
		if (option.talkId) {
			talkId.value = option.talkId
		}
		if (option.baseInfoId) {
			baseInfoId.value = option.baseInfoId
		}
		getCommentList()
	});
	onShow(() => {});
	onPullDownRefresh(() => {
		page.value = 1;
		getCommentList();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getCommentList();
		}
	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #EAF0F8;
	}

	.container_box {
		margin-top: 15rpx;
		padding-bottom: 30rpx;
	}

	.pjImage {
		padding: 0 0 0rpx 70rpx;
		display: flex;
		flex-wrap: wrap;

		image {
			margin-right: 15rpx;
			margin-bottom: 20rpx;
		}
	}

	.pjImage image:nth-child(3n) {
		margin-right: 0 !important;
	}

	.fbBtn {
		width: calc(100% - 60rpx);
		margin: auto;
		height: 75rpx;
		border-radius: 12rpx;
		line-height: 75rpx;
		text-align: center;
		background-color: #4CB6FF;
		color: #FFFFFF;
		margin-bottom: 50rpx;
	}

	.image {
		width: 150rpx;
		height: 150rpx;
		margin-right: 10rpx;
	}

	.image:nth-child(4n) {
		margin-right: 0 !important;
	}

	.plInput {
		background-color: #FFFFFF;
		padding: 20rpx;
		border-radius: 8rpx;
		width: calc(100% - 100rpx);
		margin: auto;
		font-size: 28rpx;
	}

	.addimage {
		border-radius: 12rpx;
		background-color: #F5F5F5;
		width: 150rpx;
		height: 150rpx;
		text-align: center;
		overflow: hidden;
	}

	.updatepl {
		background-color: #F2F2F2;
		border-radius: 35rpx;
		height: 70rpx;
		line-height: 70rpx;
		font-size: 24rpx;
		color: #999999;
		width: 55%;
		margin-left: 30rpx;
		padding-left: 30rpx;
	}

	.dtdet {
		background-color: #FFFFFF;
		padding: 30rpx 40rpx;
	}

	.shop {
		background-color: #F5F8FC;
		border-radius: 24rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 20rpx;
		margin-top: 20rpx;
	}

	.shoptext {
		width: calc(100% - 170rpx);
	}

	.shopimage {
		border-radius: 24rpx;
		width: 150rpx;
		height: 150rpx;
	}

	.pldet {
		width: 100%;
		background-color: #FFFFFF;
		padding-bottom: 30rpx;
		margin-top: 10rpx;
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
</style>