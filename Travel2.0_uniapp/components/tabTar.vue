<template>
	<view class="ynq-tabbar">
		<view class="ynq-tabbar-bg-box">
			<view class="ynq-mid-icon add flex justify-center align-center" @tap="midClick">
				<u-icon name="plus" :bold="true" color="#FFF" size="30"></u-icon>
			</view>
			<view class="ynq-tabbar-box">
				<view class="ynq-tabbar-item" v-for="tab,index in data" :key="index" @tap="tabbarItemClick(tab,index)">
					<image class="ynq-tabbar-icon" :src="tabbarIndex==index?tab.selectedIconPath:tab.iconPath" mode="aspectFill">
					</image>
					<view class="ynq-tabbar-text" :class="tabbarIndex==index?'ynq-tabbar-text-select':''">{{tab.text}}
					</view>
				</view>
				<!-- <view class="item_dian" v-if="messageCount>0">{{messageCount < 99 ?messageCount:'99+'}}
				</view> -->
			</view>
		</view>
		<!-- IOS安全距离START -->
		<view class="ynq-ios-aq"></view>
		<!-- IOS安全距离END -->
	</view>
</template>
<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance,
		computed,
		onMounted
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom,
		onReady,
		onPageScroll
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const props = defineProps({
		index: {
			type: [Number, String]
		}
	});
	const data = ref([{
			text: "首页",
			iconPath: "/static/tabbar/index.png",
			selectedIconPath: "/static/tabbar/index_.png",
			pagePath: '/pages/index/index'
		},
		{
			text: "目的地",
			iconPath: "/static/tabbar/msg.png",
			selectedIconPath: "/static/tabbar/msg_.png",
			pagePath: '/pages/destination/index'
		},
		{
			text: "",
			iconPath: "",
			selectedIconPath: "",
			pagePath: "/subpackage/destination/releaseDes"
		},
		{
			text: "出境游",
			iconPath: "/static/tabbar/mdd.png",
			selectedIconPath: "/static/tabbar/mdd_.png",
			pagePath: '/pages/outboundTravel/index'
		},
		{
			text: "我的",
			iconPath: "/static/tabbar/my.png",
			selectedIconPath: "/static/tabbar/my_.png",
			pagePath: '/pages/my/index'
		}
	])

	// 跳转主页面
	const tabbarItemClick = (tab, index) => {
		console.log(tab, index, "this.tabbarIndex")
		uni.switchTab({
			url: tab.pagePath
		})
	};
	const midClick = (name) => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.navigateTo({
			url: '/subpackage/destination/releaseDes'
		})
	};
	const tabbarIndex = ref(0);
	onMounted(() => {
		tabbarIndex.value = props.index
		console.log(props.index, 'props.index')
		uni.hideTabBar()
	});
</script>

<style lang="scss" scoped>
	@keyframes rotateBtn {
		from {
			background: #4CB6FF;
			transform: rotate(0deg);
		}

		to {
			background: #EBEBEB;
			transform: rotate(225deg);
		}
	}

	.item_dian {
		position: absolute;
		right: 23%;
		top: 0;
		z-index: 9;
		padding: 0rpx 2rpx;
		background: #4CB6FF;
		border-radius: 50rpx;
		width: 50rpx;
		height: 30rpx;
		color: #fff;
		text-align: center;
		line-height: 30rpx;
		font-size: 22rpx;
	}

	@keyframes rotateBtnBack {
		from {
			background: #EBEBEB;
			transform: rotate(225deg);
		}

		to {
			background: #4CB6FF;
			transform: rotate(0deg);
		}
	}

	.show {
		transform: translateY(0) !important;
	}

	.pointEventNon {
		pointer-events: none;
		// opacity: 0;
	}

	.animation {
		animation: rotateBtn .4s linear forwards;
	}

	.animation_back {
		animation: rotateBtnBack .4s linear forwards;
	}

	.hidden {
		opacity: 0;
	}

	.publish_panel {
		height: 90vh;
		z-index: 99;
		background-color: #FFFFFF;

		.panel {
			padding: 32rpx;

			.p_c {
				// position: absolute;
				width: 137rpx;
				height: 218rpx;
				top: 145rpx;
				left: 181rpx;
			}

			.fn {
				width: 686rpx;
				height: 180rpx;
				margin: 0 auto;
				border-radius: 24rpx;
				margin-bottom: 30rpx;

				image {
					width: 100%;
					height: 100%;
				}
			}
		}
	}

	.cancel {
		width: 100rpx;
		height: 100rpx;
		border-radius: 50%;
		background-color: #eeeeee;
		margin: auto;
	}

	.animation_btn {
		margin-top: 8%;
	}

	.add {
		width: 100rpx;
		height: 100rpx;
		border-radius: 50%;
		background: #4CB6FF;
	}

	.ynq-tabbar {
		width: 100%;
		position: fixed;
		bottom: 0;
		left: 0;
		background-color: #FFFFFF;
		z-index: 99;

		.ynq-ios-aq {
			height: env(safe-area-inset-bottom);
			background-color: #FFFFFF;
		}

		.ynq-tabbar-bg-box {
			width: 100%;
			height: 118rpx;
			position: relative;

			.ynq-tabbar-bg {
				width: 100%;
				height: 100%;
			}

			.ynq-mid-icon {
				position: absolute;
				top: 0;
				left: 50%;
				border-radius: 100%;
				width: 110rpx;
				height: 110rpx;
				background-color: #4CB6FF;
				padding: 20rpx;
				z-index: 10;
				transform: scale(0.65) translate(-78%, -15%);

				image {
					width: 100%;
					height: 100%;
					transform: scale(0.9);
				}
			}


			.ynq-tabbar-box {
				width: 100%;
				height: 96rpx;
				position: absolute;
				bottom: 0;
				left: 0;
				display: flex;

				.ynq-tabbar-item {
					flex: 1;
					height: 100%;
					display: flex;
					flex-direction: column;
					align-items: center;
					justify-content: center;

					.ynq-tabbar-icon {
						width: 46rpx;
						height: 46rpx;
						padding: 2px;
						/*  */
					}

					.ynq-tabbar-text {
						color: #999;
						margin-top: 6rpx;
						line-height: 1;
						font-size: 20rpx;
					}

					.ynq-tabbar-text-select {
						color: #4CB6FF;
					}
				}
			}
		}
	}
</style>