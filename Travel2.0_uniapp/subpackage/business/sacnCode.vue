<template>
	<view class="content">
		<view class="scancode">
			<view class="scancode-box">
				<view class="scancode-box-serach">
					<view class="scancode-box-serach-input">
						<u-search bg-color="#ffffff" placeholder="请输入核销码" :show-action="false" v-model="keyword"></u-search>
					</view>
					<!-- #ifndef H5 -->
					<u-icon name="scan" color="#4CB6FF" size="30" @click="scanCode()"></u-icon>
					<!-- #endif -->

				</view>
				<view class="scancode-box-buttom" @click="hexiao()">核销</view>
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
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();

	const keyword = ref('');

	//扫码核销
	const scanCode = () => {
		keyword.value = ''
		uni.scanCode({
			onlyFromCamera: true,
			success: function(res) {
				console.log('条码类型：' + res.scanType);
				console.log('条码内容：' + res.result);
				let data = {
					code: res.result
				}
				keyword.value = res.result
				if (keyword.value) {
					hexiao()
				}
			},
			fail(res) {
				console.log(res)
				uni.showToast({
					title: '核销失败',
					icon: "error"
				})
			},
		})
	}
	// const translateInfo = (id) => {
	// 	proxy.$http.postT("/app/order/translateOrder", {
	// 		orderId: id
	// 	}).then(res => {
	// 		if (res.code == 0) {} else {}
	// 	});
	// };


	const hexiao = () => {
		uni.showModal({
			title: '',
			content: '确认核销该订单吗?',
			success: function(res) {
				if (res.confirm) {
					let data = {
						orderNo: keyword.value
					};
					uni.showLoading({
						title: '加载中...'
					})
					proxy.$http.postJson("/app/order/verify", data).then(res => {
						uni.hideLoading()
						if (res && res.code == 0) {
							console.log(res)
							uni.showToast({
								title: '核销成功'
							})
							keyword.value = ''
							setTimeout(() => {
								uni.navigateBack()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: "none"
							})
						}
					})
				}
			}
		})

	}
</script>

<style lang="scss">
	page {
		background-color: #ffffff;
	}

	.slot-content {
		padding: 40rpx 0;
	}

	.content {
		background-color: #ffffff;
		width: 100%;
		padding-bottom: 40rpx;
	}

	.scancode {
		width: 100%;
		background-color: #ffffff;
		display: flex;
		justify-content: center;
		margin-top: 20rpx;

		.scancode-box {
			width: 686rpx;
			height: auto;
			display: flex;
			justify-content: center;
			flex-wrap: wrap;

			.scancode-box-serach {
				width: 99%;
				height: 90rpx;
				border: 1rpx solid #4CB6FF;
				display: flex;
				align-items: center;
				justify-content: center;
				box-sizing: border-box;

				.scancode-box-serach-input {
					width: 580rpx;
				}
			}

			.scancode-box-buttom {
				width: 100%;
				height: 100rpx;
				background-color: #4CB6FF;
				color: #ffffff;
				font-size: 32rpx;
				font-weight: bold;
				border-radius: 8rpx;
				display: flex;
				justify-content: center;
				align-items: center;
				margin-top: 30rpx;
			}
		}
	}

	.list {
		width: 100%;
		height: auto;
		display: flex;
		justify-content: center;
		flex-wrap: wrap;
		background-color: #ffffff;
		padding-bottom: 50rpx;
		margin-top: 20rpx;

		.list-box {
			width: 686rpx;

			.list-box-title {
				width: 100%;
				color: #333333;
				font-size: 32rpx;
				font-weight: bold;
			}

			.list-box-con {
				width: 100%;
				margin-top: 30rpx;

				.list-box-con-item {
					width: 100%;
					height: 180rpx;
					background: #FAFAFA;
					border-radius: 16rpx;
					margin-bottom: 20rpx;
					display: flex;
					justify-content: center;
					align-items: center;

					.list-box-con-item-box {
						width: calc(686rpx - 60rpx);
						height: 120rpx;
						display: flex;

						image {
							width: 120rpx;
							height: 120rpx;
							border-radius: 10rpx;
						}

						.list-box-con-item-box-right {
							height: 100%;
							width: 486rpx;
							display: flex;
							flex-wrap: wrap;
							align-items: flex-end;
							margin-left: 20rpx;

							view:nth-of-type(1) {
								color: #333333;
								font-size: 28rpx;
								font-weight: bold;
							}

							view {
								width: 100%;
								color: #999999;
								font-size: 24rpx;
							}
						}
					}
				}
			}
		}
	}
</style>