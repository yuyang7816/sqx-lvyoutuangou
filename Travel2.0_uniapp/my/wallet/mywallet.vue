<template>
	<view class="">
		<!-- #ifndef H5 -->
		<up-navbar title="我的钱包" leftIconColor="#FFFFFF" :autoBack="true" :bgColor="bgColor"></up-navbar>
		<!-- #endif -->
		<image src="https://tu.mianyazuju.com/2026/01/05/1b502387-747b-41c7-abab-c798599418d7.png" mode="" class="backimg"
			:style="{'z-index':opacity == 1?'3':'1','height':opacity == 1?'230rpx':'418rpx'}">
		</image>
		<view class="property-box">
			<view class="f30 text-center">我的资产(元)</view>
			<view class="text-center text-bold margin-top-xs" style="font-size: 60rpx;">￥<text
					style="font-size: 83rpx;">{{money||'0.00'}}</text></view>

			<view class="text-center flex align-center justify-center margin-top-xs" v-if="waitSettleAmount > 0">
				<view class="f30">待结算</view>
				<view class="margin-left-xs f28">{{ waitSettleAmount||'0.00'}}元({{days}}天后结算)</view>
			</view>
			<view class="flex justify-center margin-top-lg padding-bottom-sm">
				<view class="btn1" @click="routeGo('/my/wallet/wallet')">提现</view>
				<view class="btn2" @click="routeGo('/my/wallet/recharge')">充值</view>
			</view>

		</view>
		<view class="property-box_">
			<view class="flex justify-between align-center padding-lr-sm" style="margin-bottom: 50rpx;"
				@click="routeGo('/my/wallet/mymoneydetail')">
				<view class="flex">
					<image src="/my/static/zj.png" mode="" class="padding-right-xs" style="width: 48rpx;height: 48rpx;"></image>
					<view class="f32 padding-left-xs">资金明细</view>
				</view>
				<image src="../../static/image/my/right.png" mode="" style="width: 15rpx;height: 20rpx;"></image>
			</view>
			<view class="flex justify-between align-center padding-lr-sm" style="margin-bottom: 50rpx;"
				@click="routeGo('/my/wallet/zhifubao')">
				<view class="flex">
					<image src="/my/static/zh.png" mode="" class="padding-right-xs" style="width: 48rpx;height: 48rpx;"></image>
					<view class="f32 padding-left-xs">提现账号</view>
				</view>
				<image src="../../static/image/my/right.png" mode="" style="width: 15rpx;height: 20rpx;"></image>
			</view>
			<view class="flex justify-between align-center padding-lr-sm" style="margin-bottom: 50rpx;" @click="show = true"
				v-if="isWxOpen == '是'">
				<view class="flex">
					<image src="/my/static/shoukuanma.png" mode="" class="padding-right-xs" style="width: 48rpx;height: 48rpx;">
					</image>
					<view class="f32 padding-left-xs">微信收款码</view>
				</view>
				<image src="../../static/image/my/right.png" mode="" style="width: 15rpx;height: 20rpx;"></image>
			</view>
			<view class="flex justify-between align-center padding-lr-sm" @click="routeGo('/my/wallet/cashList')">
				<view class="flex">
					<image src="/my/static/jl.png" mode="" class="padding-right-xs" style="width: 48rpx;height: 48rpx;"></image>
					<view class="f32 padding-left-xs">提现记录</view>
				</view>
				<image src="../../static/image/my/right.png" mode="" style="width: 15rpx;height: 20rpx;"></image>
			</view>
		</view>
		<!-- 添加微信收款码 -->
		<up-modal :show="show" title="添加微信收款码" :showConfirmButton="false" :closeOnClickOverlay="true" @close="closeEwm">
			<view class="slot-content">
				<image :src="wxImg?wxImg:erweima" mode="" @click.stop="upImg"
					style="border: 4rpx solid #010101;border-radius: 16rpx;overflow: hidden;width: 500rpx;height: 500rpx;">
				</image>
			</view>
		</up-modal>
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
		onReachBottom,
		onPageScroll
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js'
	const {
		proxy
	} = getCurrentInstance();
	const opacity = ref(0);
	// 添加二维码弹框
	const show = ref(false);
	// 示例二维码
	const erweima = ref('https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/f537b096d4357ccb68437ee8b8b56cae.png');
	// 用户收款码
	const wxImg = ref('');
	// 修改收款码id
	const cashOutId = ref('');
	// 余额
	const money = ref(0);
	const bgColor = ref('transparent');
	const isWxOpen = ref('是');
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	}
	// 获取微信收款码
	const getUserInfo = () => {
		proxy.$http.getT("/app/wallet/account?userId=" + uni.getStorageSync('userId')).then(res => {
			if (res.code == 0) {
				res.data.map(item => {
					if (item.type == 2) {
						if (item.accountNumber) {
							wxImg.value = item.accountNumber;
						}
						if (item.id) {
							cashOutId.value = item.id
						}
					}
				})
			}
		});
	};
	const resultText = ref('');
	const formatNumberAutoUnit = (num) => {
		if (typeof num !== 'number' || isNaN(num)) return '无效金额';
		const sign = num < 0 ? '-' : '';
		const abs = Math.abs(num);
		let result;
		if (abs >= 1e8) {
			result = (abs / 1e8).toFixed(2);
			result = parseFloat(result);
			resultText.value = '亿';
		} else if (abs >= 1e4) {
			result = (abs / 1e4).toFixed(2);
			result = parseFloat(result);
			resultText.value = '万';
		} else {
			// 小于一万：格式化为最多两位小数，去掉多余零
			result = parseFloat(abs.toFixed(2)).toString();
		}
		return sign + result;
	};

	// 关闭二维码弹框
	const closeEwm = () => {
		show.value = false
	};
	// 上传收款码
	const upImg = (type, detailImg) => {
		let that = this;
		uni.chooseImage({
			count: 1,
			success(ret) {
				uni.showLoading({
					title: '上传中...'
				});
				uni.uploadFile({
					// url: 'https://peizhen.xianmaxiong.com/sqx_fast/alioss/upload', //真实的接口地址
					url: config.UPLOAD + '/file/upload',
					filePath: ret.tempFilePaths[0],
					header: {
						token: uni.getStorageSync('token')
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data);
						console.log(url)
						if (url.code == 0) {
							if (!wxImg.value) {
								let data = {
									accountNumber: url.data.path,
									type: 2
								}
								proxy.$http.postJson('/app/wallet/saveCashOutAccount', data).then(res => {
									if (res.code === 0) {
										uni.hideLoading();
										uni.showToast({
											title: '添加成功',
											icon: 'none',
											duration: 2000
										})
										setTimeout(function() {
											show.value = false
											getUserInfo()
										}, 1000)
									} else {
										uni.hideLoading();
										uni.showToast({
											title: res.msg,
											icon: 'none',
											duration: 2000
										})
									}
								});
							} else {
								let data = {
									accountNumber: url.data.path,
									cashOutId: cashOutId.value
								}
								proxy.$http.postJson('/app/wallet/updateCashOutAccount', data).then(res => {
									if (res.code === 0) {
										uni.hideLoading();
										uni.showToast({
											title: '修改成功',
											icon: 'none',
											duration: 2000
										})
										setTimeout(function() {
											show.value = false
											getUserInfo()
										}, 1000)
									} else {
										uni.hideLoading();
										uni.showToast({
											title: res.msg,
											icon: 'none',
											duration: 2000
										})
									}
								});
							}
							// wxImg.value = url.data
							getUserInfo()
						} else {
							uni.showToast({
								title: url.msg,
								icon: 'none'
							})
						}
						uni.hideLoading();
					},
					fail() {
						uni.hideLoading()
						uni.showToast({
							title: '上传失败，请重试',
							icon: 'none'
						})
					}
				});
			},
			fail() {
				uni.showToast({
					title: '上传失败，请重试',
					icon: 'none'
				})
			}
		})
	};
	const waitSettleAmount = ref(0.00);
	// 获取钱包详情
	const getWalletInfo = () => {
		let userId = uni.getStorageSync('userId');
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/wallet/info', {
			userId: userId
		}).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				// money.value = formatNumberAutoUnit(res.data.money)
				money.value = res.data.money
				waitSettleAmount.value = res.data.waitSettleAmount
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	onLoad(option => {

		console.log('2222222222222')
		// 是否开启微信提现
		// proxy.$http.get("/app/common/type/243").then(res => {
		// 	if (res.code == 0 && res.data.value) {
		// 		isWxOpen.value = res.data.value
		// 	}
		// });
	});
	const days = ref(7);
	onShow(() => {
		getWalletInfo()
		getUserInfo()
		proxy.$http.get('/app/common/type/452').then(res => {
			if (res.code == 0 && res.data.value) {
				days.value = res.data.value
			}
		})
	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
	onPageScroll((e) => {
		if (e.scrollTop <= 44) {
			opacity.value = e.scrollTop / 44 * 1
		} else if (e.scrollTop > 44) {
			opacity.value = 1
		}
	});
</script>

<style lang="scss">
	page {
		background-color: #F6FAFF;
	}

	.property-box_ {
		width: calc(100% - 60rpx);
		margin: auto;
		border-radius: 24rpx;
		background-color: #FFFFFF;

		padding: 35rpx 0;
		/* #ifdef MP-WEIXIN */
		margin-top: 28%;
		/* #endif */
		/* #ifndef MP-WEIXIN */
		margin-top: 22%;
		/* #endif */
	}

	.btn2 {
		color: #FFFFFF;
		background-color: #7BC9FF;
		border-radius: 36rpx;
		width: 160rpx;
		height: 70rpx;
		text-align: center;
		line-height: 70rpx;
		margin-left: 22rpx;
	}

	.btn1 {
		color: #7BC9FF;
		border: solid 1rpx #7BC9FF;
		border-radius: 36rpx;
		width: 160rpx;
		height: 70rpx;
		text-align: center;
		line-height: 70rpx;
		background: linear-gradient(-90deg, #FFFFFF 0%, #d3efff 100%);
	}

	.property-box {
		width: calc(100% - 60rpx);
		margin: auto;
		border-radius: 24rpx;
		position: relative;
		z-index: 9;
		background-color: #FFFFFF;
		padding-top: 87rpx;
		/* #ifdef MP-WEIXIN */
		top: 190rpx;
		/* #endif */
		/* #ifdef APP */
		top: 190rpx;
		/* #endif */
		/* #ifdef H5 */
		top: 133rpx;
		/* #endif */
	}

	.backimg {
		width: 100%;
		position: fixed;
	}

	.container {
		// background-color: #FFFFFF;
		// background-color: #8eabbe;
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