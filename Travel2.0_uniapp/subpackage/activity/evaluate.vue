<template>
	<view class="">
		<up-navbar title="评价" :autoBack="true"></up-navbar>
		<view style="margin-top: 100rpx;">
			<view class="margin-left margin-bottom flex align-center f28">
				评分：<up-rate active-color="#FA3534" inactive-color="#b2b2b2" gutter="15" @change="changeStart"
					v-model="starNum"></up-rate>
			</view>
			<up-textarea v-model="content" placeholder="请输入评价内容" class="plInput" autoHeight :maxlength="-1"
				border="none"></up-textarea>
			<view class="padding">
				<view class="flex align-center flex-wrap margin-bottom">
					<view class="flex align-center" v-if="contentImg.length > 0">
						<view style="	position: relative;">
							<image :src="item" mode="aspectFill" class="image" v-for="(item,index) in contentImg" :key="index">
							</image>
							<view style="z-index: 9;position: absolute;top: -10rpx;right: -10rpx;" @click="delImg(index)">
								<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
							</view>
						</view>
					</view>
					<view class="addimage" @click="chooseImages" v-if="contentImg.length <= 8">
						<image src="/static/image/my/addimage.png" mode="" style="width: 54rpx;height: 47rpx;margin-top: 40rpx;">
						</image>
						<view class="f20">添加图片</view>
					</view>
				</view>
			</view>
			<view class="fbBtn" @click="saveCommen">发布</view>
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
	import config from '@/common/config.js'
	const {
		proxy
	} = getCurrentInstance();
	// 发布评论内容
	const content = ref('');
	// 发布评论图片
	const contentImg = reactive([]);
	// 订单ID
	const orderId = ref('');
	// 星级
	const starNum = ref(5);


	// 发布评价
	const saveCommen = () => {
		if (!content.value) {
			uni.showToast({
				title: '请输入评论内容',
				icon: 'none'
			})
			return
		}
		if (!starNum.value) {
			uni.showToast({
				title: '请选择星级评分',
				icon: 'none'
			})
			return
		}
		let id = Number(orderId.value)
		let data = {
			targetId: id,
			content: content.value,
			contentImg: contentImg.toString(),
			targetType: 2,
			starNum: starNum.value
		};
		uni.showLoading({
			title: '提交中...'
		})
		proxy.$http.postJson('/app/comment/saveComment', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				uni.showToast({
					title: '评论成功',
					icon: 'none'
				})
				setTimeout(() => {
					uni.navigateBack()
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	// 评分
	const changeStart = (e) => {
		starNum.value = e
		console.log(e, "eeeeeeeeeeee")
	};
	// 删除
	const delImg = (index) => {
		contentImg.splice(index, 1);
	};
	const chooseImages = () => {
		uni.chooseImage({
			count: 9,
			sourceType: ['album', 'camera'],
			success: res => {
				console.log(res.tempFilePaths, "res.tempFilePaths")
				for (let i = 0; i < res.tempFilePaths.length; i++) {
					uni.showLoading({
						title: "上传中..."
					})
					uni.uploadFile({ // 上传接口
						url: config.UPLOAD + '/file/upload',
						filePath: res.tempFilePaths[i],
						name: 'file',
						success: (uploadFileRes) => {
							uni.hideLoading()
							let isImagegs = '';
							let url = JSON.parse(uploadFileRes.data);
							if (url.data.path) {
								isImagegs = isImage(url.data.path);
								if (isImagegs == false) {
									uni.showToast({
										title: '不支持上传当前图片格式',
										icon: 'none'
									})
								} else {
									contentImg.push(url.data.path)
								}
							}
						}
					});
				}
			}
		})
	};
	const isImage = (url) => {
		return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') || url
			.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith('.GIF');
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	}
	onLoad(option => {
		if (option.orderId) {
			orderId.value = option.orderId
		}
	});
	onShow(() => {});
	onPullDownRefresh(() => {});
	onReachBottom(() => {});
</script>

<style lang="scss" scoped>
	page {
		background-color: #FFFFFF;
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
		width: 160rpx;
		height: 160rpx;
		margin-right: 10rpx;
	}

	.image:nth-child(4n) {
		margin-right: 0 !important;
	}

	.plInput {
		background-color: #EAF0F8;
		padding: 20rpx;
		border-radius: 8rpx;
		width: calc(100% - 100rpx);
		margin: auto;
		font-size: 28rpx;
	}

	.addimage {
		border-radius: 12rpx;
		background-color: #F5F5F5;
		width: 170rpx;
		height: 170rpx;
		text-align: center;
		overflow: hidden;
	}
</style>