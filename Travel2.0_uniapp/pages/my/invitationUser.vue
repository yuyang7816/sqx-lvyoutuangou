<template>
	<view>
		<!-- 分享图片 -->
		<view class="backgroundImg flex align-center justify-center">
			<view class="backgroundImg-box flex">
				<image :src="backgroundImage?backgroundImage:'/static/logo.png'" mode=""></image>
			</view>
		</view>
		<!-- 个人信息 -->
		<view class="userInfo flex align-center justify-center">
			<view class="userInfo-box flex align-center justify-between">
				<view class="flex align-center">
					<image :src="avatar?avatar:'/static/logo.png'" mode="aspectFill"></image>
					<view class="userInfo-box-info">
						<view class="userInfo-box-info-name">
							{{userName?userName:'匿名用户'}}
						</view>
						<view class="userInfo-box-info-code">
							ID:{{myInvitationCode || ''}}
						</view>
					</view>
				</view>
				<image style="width: 100rpx;height: 100rpx;border-radius: 0;" v-if="qrImg" :src="qrImg" mode="aspectFill">
				</image>
			</view>
		</view>
		<!-- 分享按钮 -->
		<view class="shareBtn flex align-center justify-center">
			<view class="shareBtn-box flex align-center justify-between">
				<view @click="sharurl()" class="shareBtn-box-item flex align-center justify-center shareBtn-box-items">
					文案推广
				</view>
				<!-- <view @click="getShareImg()" class="shareBtn-box-item flex align-center justify-center">
					分享海报
				</view> -->
				<view @click="generatePoster()" class="shareBtn-box-item flex align-center justify-center">
					分享海报
				</view>

			</view>
		</view>
		<!-- 二维码 -->
		<!-- #ifdef H5 -->
		<view class="qrcodeBox" v-if="shareH5Url">
			<up-qrcode :size="200" @result="resultQr" :val="shareH5Url"></up-qrcode>
		</view>
		<canvas canvas-id="myShareImg" id="myShareImg" :style="{width:shareImgWidth+'px',height:shareImgHeight+'px'}"
			class="myShareImg"></canvas>
		<!-- #endif -->
		<!-- #ifndef H5 -->
		<view class="qrcodeBox" v-if="qrModalContent">
			<up-qrcode :size="200" @result="resultQrHb" :val="qrModalContent"></up-qrcode>
		</view>
		<!-- #endif -->
		<up-popup :show="showShareposterImageUrl" @close="showShareposterImageUrl = false" mode="center">
			<view class="flex">
				<image :src="posterImageUrl" class="poster-image" style="border-radius: 20rpx;" mode="widthFix"></image>
			</view>
		</up-popup>
		<up-poster ref="poster" :json="posterConfig"></up-poster>
		<up-popup :show="showShareImg" @close="closeShareImg" mode="center">
			<view class="flex">
				<image :src="canvasImgSrc" :style="{width:shareImgWidth+'px',height:shareImgHeight+'px'}" mode="">
				</image>
			</view>
		</up-popup>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance,
		reactive
	} from 'vue';
	import {
		onLoad,
		onUnload
	} from '@dcloudio/uni-app';
	import configdata from '../../common/config.js';
	const {
		proxy
	} = getCurrentInstance();
	const backgroundImage = ref('/static/logo.png');
	// 自己的邀请码
	const myInvitationCode = ref('');
	const userName = ref('');
	const avatar = ref('');
	//推广文案
	const tuiguang1 = ref('');
	const url = ref('');
	const qrImg = ref('');
	const shareH5Url = ref('');
	//海报宽度
	const shareImgWidth = ref(uni.upx2px(686));
	//海报高度
	const shareImgHeight = ref(0);
	//canvas生成的图片
	const canvasImgSrc = ref('');
	//是否显示海报弹窗
	const showShareImg = ref(false);
	// 任务id 是否通过签到任务进入的页面
	const taskId = ref('');


	const posterConfig = ref({
		css: {
			width: '700rpx',
			height: '1100rpx',
			background: '#FFFFFF'
		},
		views: [{
				type: 'image',
				src: 'https://tu.mianyazuju.com/2026/01/07/5c8be2c4-8cfb-44e3-ae2b-24d45741707c.png',
				css: {
					position: 'absolute',
					left: '25rpx',
					top: '25rpx',
					width: '650rpx',
					height: '800rpx',
					radius: '20rpx'
				}
			},
			{
				type: 'text',
				text: '扫码下载并填写我的邀请码',
				css: {
					position: 'absolute',
					color: '#333333',
					left: '25rpx',
					top: '870rpx',
					fontSize: '36rpx',
					fontWeight: 'bold'
				}
			},
			{
				type: 'text',
				text: '',
				css: {
					position: 'absolute',
					color: '#333333',
					left: '25rpx',
					top: '950rpx',
					fontSize: '32rpx'
				}
			},
			{
				type: 'text',
				text: '长按或扫描识别二维码',
				css: {
					position: 'absolute',
					color: '#666666',
					left: '25rpx',
					top: '1000rpx',
					fontSize: '28rpx'
				}
			}, {
				type: 'image',
				src: '',
				css: {
					position: 'absolute',
					left: '500rpx',
					top: '900rpx',
					width: '150rpx',
					height: '150rpx'
				}
			}
		]
	});
	const showShareposterImageUrl = ref(false)
	const poster = ref(null);
	const posterImageUrl = ref('');
	const generatePoster = async () => {
		try {
			uni.showLoading({
				title: '海报生成中...'
			});
			const result = await poster.value.exportImage();
			posterImageUrl.value = result.path;
			uni.hideLoading();
			uni.showToast({
				title: '海报生成成功',
				icon: 'success'
			});
			showShareposterImageUrl.value = true
			uni.saveImageToPhotosAlbum({
				filePath: posterImageUrl.value,
				success(res) {
					setTimeout(() => {
						uni.showToast({
							title: '保存成功'
						})
					}, 1000)
				}
			})
			console.log(posterImageUrl.value, "posterImageUrl.value")
		} catch (error) {
			uni.hideLoading();
			uni.showToast({
				title: '海报生成失败',
				icon: 'none'
			});
		}
	};
	const qrImgNewQr = ref(null);
	const resultQrHb = (e) => {
		qrImgNewQr.value = e;
		posterConfig.value.views[4].src = qrImgNewQr.value
	};










	onLoad(option => {
		getBackImageList();
		if (uni.getStorageSync('token')) {
			getUserInfo();
		}
		if (uni.getStorageSync('taskId')) {
			taskId.value = uni.getStorageSync('taskId')
		}
		console.log(shareImgWidth.value)
	});
	onUnload(() => {
		uni.removeStorageSync('taskId')
	});
	//关闭海报弹窗
	const closeShareImg = () => {
		showShareImg.value = false
	};
	const getShareImg = async () => {
		//如果已经生成了海报，则直接显示
		if (canvasImgSrc.value) {
			showShareImg.value = true
		} else { //没有则去用canvas生成
			await shareImg();
		}
	};
	//生成海报
	const shareImg = async () => {
		uni.showLoading({
			title: '生成中...'
		})
		resultQr()
		let _imgInfo = await getImageInfo(backgroundImage.value);
		console.log(_imgInfo)
		//获取canvas的上下文对象
		const ctx = uni.createCanvasContext('myShareImg');
		//设置画布的高度（根据图片的宽高比）
		// shareImgHeight.value = (shareImgWidth.value * _imgInfo.height) / _imgInfo.width;
		console.log(shareImgHeight.value)
		ctx.setFillStyle('#ffffff'); //canvas背景颜色
		ctx.fillRect(0, 0, shareImgWidth.value, shareImgHeight.value); //canvas画布大小
		//绘制背景图片
		ctx.drawImage(_imgInfo.path, 0, 0, shareImgWidth.value, shareImgHeight.value);
		// 在底部绘制个人信息与二维码
		//绘制头像
		const _avatarInfo = ref('');
		//头像宽高
		const avatarWidthOrHeight = ref(60);
		//边距
		const paddingNum = ref(20);
		//如果有头像
		if (avatar.value) {
			_avatarInfo.value = await getImageInfo(avatar.value)
		} else { //没有头像使用本地logo绘制
			_avatarInfo.value = await getImageInfo('/static/logo.png')
			console.log(_avatarInfo.value.path)
		}
		ctx.save();
		ctx.beginPath();
		//计算头像的中心坐标
		const avatarCenterX = paddingNum.value + avatarWidthOrHeight.value / 2;
		const avatarCenterY = shareImgHeight.value - paddingNum.value - avatarWidthOrHeight.value / 2;
		//绘制圆形头像
		ctx.arc(avatarCenterX, avatarCenterY, avatarWidthOrHeight.value / 2, 0, 2 * Math.PI);
		ctx.clip();
		//绘制头像
		ctx.drawImage(_avatarInfo.value.path, paddingNum.value, shareImgHeight.value - paddingNum.value -
			avatarWidthOrHeight.value, avatarWidthOrHeight.value,
			avatarWidthOrHeight.value);
		ctx.restore();
		//绘制用户昵称
		ctx.setFontSize(18);
		ctx.setFillStyle('#333333');
		ctx.fillText(userName.value, paddingNum.value + paddingNum.value / 2 + avatarWidthOrHeight.value,
			shareImgHeight.value - (
				avatarWidthOrHeight.value / 2) - paddingNum.value - paddingNum.value / 2);
		//绘制用户邀请码
		if (taskId.value) {
			ctx.fillText('ID:' + myInvitationCode.value, '任务ID:' + taskId.value, '邀请人:' + uni.getStorageSync('userId'),
				paddingNum.value + paddingNum.value / 2 +
				avatarWidthOrHeight
				.value, shareImgHeight
				.value - avatarWidthOrHeight.value / 2);
		} else {
			ctx.fillText('ID:' + myInvitationCode.value, paddingNum.value + paddingNum.value / 2 + avatarWidthOrHeight
				.value, shareImgHeight
				.value - avatarWidthOrHeight.value / 2);
		}
		console.log(qrImg.value, "qrImg.valueqrImg.value")
		//绘制二维码
		ctx.drawImage(qrImg.value, shareImgWidth.value - paddingNum.value - avatarWidthOrHeight.value,
			shareImgHeight.value - paddingNum
			.value -
			avatarWidthOrHeight.value, avatarWidthOrHeight.value,
			avatarWidthOrHeight.value);

		ctx.draw(false, () => {
			console.log('绘制完成')
			uni.hideLoading()
			getCanvasNewImage();
		});
	};
	//把canvas画布转为图片
	const getCanvasNewImage = () => {
		uni.canvasToTempFilePath({
			canvasId: 'myShareImg',
			quality: 1,
			complete: res => {
				console.log(res.tempFilePath)
				canvasImgSrc.value = res.tempFilePath;
				showShareImg.value = true;
			}
		});
	};
	//异步获取图片信息
	const getImageInfo = async (imgSrc) => {
		return new Promise((resolve, errs) => {
			uni.getImageInfo({
				src: imgSrc,
				success: function(image) {
					resolve(image);
				},
				fail(err) {
					errs(err);
					uni.showToast({
						title: '海报生成失败'
					})
					uni.hideLoading()
				}
			});
		});
	};
	//生成二维码回掉的图片（base64）
	const resultQr = (e) => {
		qrImg.value = e;
	};

	const qrModalContent = ref('');
	//文案推广
	const getTuiguang1 = () => {
		proxy.$http.getT('/app/common/type/276').then(res => {
			if (res.code === 0) {
				if (res.data && res.data.value) {
					tuiguang1.value = res.data.value;
				}
			}
		});
		// #ifndef H5
		proxy.$http.getT('/app/common/type/25').then(res => {
			if (res.code === 0) {
				if (res.data && res.data.value) {
					url.value = res.data.value;
					if (taskId.value) {
						qrModalContent.value = url.value + '/?otherInviterCode=' + myInvitationCode
							.value + '&taskId=' + taskId.value + '&taskUserId=' + uni.getStorageSync('userId')
					} else {
						qrModalContent.value = url.value + '/?otherInviterCode=' + myInvitationCode
							.value
					}
					console.log(qrModalContent.value, "二维码内容")
				}
			}
		});
		//#endif
		// #ifdef H5
		proxy.$http.getT('/app/common/type/19').then(ress => {
			if (ress.code === 0) {
				if (ress.data && ress.data.value) {
					url.value = ress.data.value;
					shareH5Url.value = url.value
				} else {
					url.value = proxy.$publicYuMing();
					shareH5Url.value = url.value
				}

			}
		});
		//#endif

		console.log(qrModalContent.value, "qrModalContent.valueqrModalContent.value")
	};
	// 获取用户信息
	const getUserInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/user/getUserInfoById', data).then(res => {
			if (res.code == 0) {
				myInvitationCode.value = res.data.invitationCode
				posterConfig.value.views[2].text = '邀请码：' + res.data.invitationCode
				userName.value = res.data.userName
				avatar.value = res.data.avatar
				uni.setStorageSync('avatar', res.data.avatar)
				getTuiguang1();
			}
		})
	};
	// //获取分享海报的图片
	const getBackImageList = () => {
		proxy.$http.getT('/app/common/type/289').then(async res => {
			if (res.code === 0) {
				if (res.data && res.data.value) {
					backgroundImage.value = res.data.value;
					let _imgInfo = await getImageInfo(backgroundImage.value);
					shareImgHeight.value = (shareImgWidth.value * _imgInfo.height) / _imgInfo.width;
				}
			}
		});
	};
	const sharurl = () => {
		let relationId = myInvitationCode.value;
		let modalContent = '';
		if (taskId.value) {
			modalContent = tuiguang1.value + '\n' + url.value + '/?otherInviterCode=' + relationId + '&taskId=' + taskId
				.value +
				'&taskUserId=' + uni.getStorageSync('userId')
		} else {
			modalContent = tuiguang1.value + '\n' + url.value + '/?otherInviterCode=' + relationId
		}
		uni.showModal({
			title: '文案推广',
			content: modalContent,
			showCancel: true,
			cancelText: '关闭',
			confirmText: '一键复制',
			confirmColor: '#4BB6FF',
			success: res => {
				if (res.confirm) {
					uni.setClipboardData({
						data: modalContent,
						success: function() {
							console.log('success');
							uni.showToast({
								title: '复制成功',
								icon: 'none'
							})
						}
					});
				}
			}
		});
	};
</script>

<style lang="scss" scoped>
	page {
		background-color: #ffffff;
	}

	.backgroundImg {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.backgroundImg-box {
			width: 686rpx;
			height: 100%;

			image {
				width: 100%;
				height: 800rpx;
				border-radius: 24rpx 24rpx 0 0;
			}
		}
	}

	.userInfo {
		width: 100%;
		height: auto;

		.userInfo-box {
			width: calc(682rpx - 40rpx);
			height: 100%;
			border-left: 1px solid #d6d7d9;
			border-right: 1px solid #d6d7d9;
			border-bottom: 1px solid #d6d7d9;
			border-radius: 0 0 24rpx 24rpx;
			padding: 20rpx;

			image {
				width: 100rpx;
				height: 100rpx;
				border-radius: 50%;
			}

			.userInfo-box-info {
				margin-left: 20rpx;
				color: #333333;
			}

			.userInfo-box-info-name {
				font-size: 30rpx;
				font-weight: bold;
			}

			.userInfo-box-info-code {
				font-size: 24rpx;
			}
		}
	}

	.shareBtn {
		width: 100%;
		height: auto;
		margin-top: 30rpx;

		.shareBtn-box {
			width: 686rpx;
			height: 100%;
		}

		.shareBtn-box-items {
			background-color: #ffffff !important;
			color: #4BB6FF !important;
			border: 1px solid #4BB6FF;
		}

		.shareBtn-box-item {
			width: 333rpx;
			height: 80rpx;
			background-color: #4BB6FF;
			color: #ffffff;
			border-radius: 14rpx;
		}
	}

	.qrcodeBox {
		position: fixed;
		left: -1000px;
	}

	.myShareImg {
		position: fixed;
		left: -1000px;
	}
</style>