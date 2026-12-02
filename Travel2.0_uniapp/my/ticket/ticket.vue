<template>
	<view class="">
		<!-- <u-navbar back-text="优惠券"></u-navbar> -->
		<view style="padding-bottom: 100rpx;width: calc(100% - 60rpx);margin: 0 auto;">
			<view style="width: 100%;margin: auto;">
				<view class="wdq_view">
					<view class="wdq_toptext">优惠劵商城，您的省钱小帮手</view>
				</view>
				<view style="width: 100%;margin: auto;">
					<view class="wdq_my">
						<view class="flex justify-between align-center">
							<view class="wdq_mytext">我的优惠券</view>
							<view class="flex align-center">
								<view class="wdq_mychakan" @tap="goMyQuan">查看更多</view>
								<image src="/static/images/my/right.png"></image>
							</view>
						</view>
					</view>
					<view class="" style="margin-top: 50rpx;">
						<scroll-view class="scroll-view_H" scroll-x="true" scroll-left="0">
							<view class="flex" v-if="ticketList.length > 0">
								<view class="wdq_itemview" v-for="item,index in ticketList" :key="index">
									<image src="../static/yhqbackgroud.png" class="wdq_itemimage"></image>
									<view class="itemview_item">
										<view class="item_moneyview">￥<text>{{item.money||'0'}}</text> </view>
										<view class="item_rightview">
											<view>
												<view class="item_coupName">{{item.couponName||''}}</view>
												<view class="item_coupEndTime">
													将于{{item.expirationTime.slice(0,10)}}到期</view>
											</view>
											<view class="item_coupBtn" @click="routerGo('/pages/index/index')">去使用</view>
										</view>
									</view>
								</view>
							</view>

							<view v-if="ticketList.length == 0"
								style="width: 100%;display: flex;justify-content: center;position: absolute;z-index: 3;height: 100%;">
								<image src="/my/static/noyhq.png" style="width: 251rpx;height: 150rpx;">
								</image>
							</view>
						</scroll-view>

					</view>

				</view>
			</view>

			<view class="hd_yhqview">
				<view class="hd_topview">活动优惠券</view>

				<view class="margin-top">
					<scroll-view class="hdscroll-view_H" scroll-x="true" scroll-left="0">
						<view class="flex" v-if="hdCouponList.length > 0">
							<view class="hdwdq_itemview" v-for="item,index in hdCouponList" :key="index">
								<image src="../static/hdyhq1.png" class="hdwdq_itemimage"></image>
								<view class="hditemview_item">
									<view class="hd_itemname">{{item.couponName||''}}</view>
									<view class="hditem_moneyview">￥<text>{{item.money||'0'}}</text> </view>
									<view class="hd_itemtext">满{{item.minMoney||'0'}}元使用</view>
									<view class="hd_itembtn" @click="getCoupon(item)" v-if="item.isReceive == false">去领取</view>
									<view class="hd_itembtn" v-if="item.isReceive == true">已领取</view>
								</view>
							</view>
						</view>
						<view v-if="hdCouponList.length == 0"
							style="width: 100%;display: flex;justify-content: center;position: absolute;z-index: 3;height: 100%;">
							<image src="/my/static/noyhq1.png" style="width: 251rpx;height: 150rpx;">
							</image>
						</view>
					</scroll-view>
				</view>
			</view>
			<!-- 支付方式 -->
			<!-- <u-popup v-model="showpays" mode="bottom" :closeable="closeable">
				<view class="popup_pay">
					<view style="background-color: #fff;">
						<view style="padding: 0 20upx;margin-top: 60rpx;margin-bottom: 20rpx;">
							<view style="display: flex;height: 100upx;align-items: center;padding: 20upx 0;justify-content: center;"
								v-for="(item, index) in openLists" :key='index'>
								<image :src="item.image" style="width: 55upx;height: 55upx;border-radius: 50upx;">
								</image>
								<view style="font-size: 30upx;margin-left: 20upx;width: 70%;">
									{{ item.text }}
								</view>
								<radio-group name="openWay" style="margin-left: 45upx;" @tap='selectWay(item)'>
									<label class="tui-radio">
										<radio color="#1777FF" :checked="openWay === item.id ? true : false" />
									</label>
								</radio-group>
							</view>
						</view>
					</view>
					<view class="pay_btn" @click="payYHQ()">确认支付</view>
				</view>
			</u-popup> -->

			<!-- <u-popup v-model="showkm" @close="closekm" mode="center" borderRadius="32">
					<view class="popu_view">
						<view class="popu_viewtitle">卡密兑换</view>
						<view class="popu_kamiview">
							<view class="kamiview_lefttext">卡密：</view>
							<input type="text" class="kamiview_righttext" v-model="kamiText" placeholder="请输入卡密信息"
								placeholder-class="placeholderclass" />
						</view>
						<view class="kami_btn" @tap="addKaMi">立即兑换</view>
					</view>
				</u-popup>
		-->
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
	const payWay = ref('微信支付');
	const payList = ref([{
		name: '微信支付',
		id: 1,
		image: '../static/wx.png'
	}, {
		name: '支付宝支付',
		id: 2,
		image: '../static/jb.png'
	}, {
		name: '余额支付',
		id: 3,
		image: '../static/jb.png'
	}]);
	const tabIndex = ref(0);
	const ticketList = reactive([]);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	onLoad(option => {
		getList()
		getHdCouponList()
	});
	const change = (index) => {
		tabIndex.value = index
	}
	//跳转我的优惠券
	const goMyQuan = () => {
		uni.navigateTo({
			url: '/my/ticket/myList'
		})
	}
	// 获取优惠券列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId'),
			status: 0
		};
		proxy.$http.get('/app/couponUser/list', data).then(res => {
			if (res.code == 0) {
				ticketList.splice(0, ticketList.length, ...res.data.records);
				console.log(ticketList, "res.data.records")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const hdCouponList = reactive([]);
	// 活动优惠券列表
	const getHdCouponList = () => {
		let data = {
			page: page.value,
			limit: 999,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.postJson('/app/coupon/couponList', data).then(res => {
			if (res.code == 0) {
				hdCouponList.splice(0, hdCouponList.length, ...res.data.records);
				console.log(hdCouponList, "res.data.records")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 领取优惠券
	const getCoupon = (item) => {
		let data = {
			couponId: item.couponId,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/couponUser/getCoupon', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '领取成功',
					icon: 'none'
				})
				setTimeout(() => {
					getList()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const routerGo = (url) => {
		uni.switchTab({
			url
		})
	};
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getList();
		}
	});
</script>
<style lang="scss">
	page {
		background: #F2F2F2;
	}

	.popu_view {
		width: 690rpx;
		height: 420rpx;
		padding: 40rpx 30rpx;

		.popu_viewtitle {
			width: 100%;
			text-align: center;
			font-size: 34rpx;
			font-family: PingFang SC;
			font-weight: bold;
			color: #333333;
		}

		.kami_btn {
			width: 640rpx;
			height: 88rpx;
			background: #268CFF;
			border-radius: 44rpx;
			text-align: center;
			line-height: 88rpx;
			font-size: 28rpx;
			font-family: PingFang SC;
			font-weight: bold;
			color: #FFFFFF;
			margin-top: 40rpx;
		}

		.popu_kamiview {
			display: flex;
			align-items: center;
			width: 630rpx;
			height: 100rpx;
			background: #F7F5F5;
			border-radius: 10rpx;
			margin-top: 60rpx;
			padding: 0rpx 20rpx;

			.kamiview_lefttext {
				font-size: 32rpx;
				font-family: PingFang SC;
				font-weight: 500;
				color: #999999;
			}

			.kamiview_righttext {
				width: 480rpx;
				height: 100rpx;
				font-size: 30rpx;
				color: #333333;
			}

		}

		.placeholderclass {
			font-size: 30rpx;
			color: #333333;
		}
	}


	.qb_view {
		width: 686rpx;
		height: 800rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;

		.qbscroll-view_H {
			width: 100%;
			height: 700rpx;
			padding: 30rpx 0rpx;
		}

		.qb_itemview {
			width: 626rpx;
			height: 160rpx;
			background: #FFFFFF;
			border: 1rpx solid #FEE3C0;
			border-radius: 24rpx;
			padding: 20rpx;
			margin-top: 20rpx;
			display: flex;
			align-items: center;

			.qb_btn {
				width: 140rpx;
				height: 60rpx;
				background: linear-gradient(90deg, #ED724B 0%, #FD4136 100%);
				border-radius: 30rpx;
				text-align: center;
				line-height: 60rpx;
				font-size: 24rpx;
				font-family: PingFang SC;
				font-weight: 500;
				color: #FFFFFF;
				margin-left: 20rpx;
			}

			.qb_itemname {
				width: 200rpx;
				overflow: hidden;
				white-space: nowrap;
				text-overflow: ellipsis;
				font-size: 28rpx;
				font-family: PingFang SC;
				font-weight: bold;
				color: #1A1A1A;
			}

			.qb_money {
				font-size: 24rpx;
				font-family: PingFang SC;
				font-weight: bold;
				color: #F01B1F;
			}

			.qb_oldmoney {
				font-size: 24rpx;
				font-family: PingFang SC;
				font-weight: 500;
				// text-decoration: line-through;
				color: #999999;
				margin-left: 10rpx;
			}

			image {
				width: 195rpx;
				height: 96rpx;
			}
		}
	}

	.hd_topview {
		font-size: 32rpx;
		font-family: PingFang SC;
		font-weight: 800;
		color: #050505;

		text {
			font-size: 24rpx;
			font-family: PingFang SC;
			font-weight: 500;
			color: #999999;
			margin-left: 20rpx;
		}
	}

	.wdq_view {
		width: 100%;
		margin: auto;
		height: 130rpx;
		background: linear-gradient(90deg, #31A1FE 0%, #2589FF 100%);
		border-radius: 24rpx;
		margin-top: 30rpx;
	}

	.wdq_itemview {
		width: 560rpx;
		height: 140rpx;
		margin: 15rpx auto;
		margin-right: 20rpx;

		.wdq_itemimage {
			width: 560rpx;
			height: 140rpx;
		}

		.itemview_item {
			display: flex;
			position: absolute;
			top: 10rpx;
			width: 560rpx;
			height: 140rpx;
			align-items: center;
			z-index: 99;

			.item_moneyview {
				font-size: 24rpx;
				font-family: PingFang SC;
				font-weight: bold;
				color: #84592B;
				width: 140rpx;
				text-align: center;

				text {
					font-size: 48rpx;
				}
			}

			.item_rightview {
				margin-left: 40rpx;
				display: flex;
				justify-content: space-between;
				width: 360rpx;
				height: 140rpx;
				align-items: center;

				.item_coupName {
					font-size: 28rpx;
					font-family: PingFang SC;
					font-weight: 800;
					color: #1A1A1A;
					width: 200rpx;
					overflow: hidden;
					white-space: nowrap;
					text-overflow: ellipsis;
				}

				.item_coupEndTime {
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: 500;
					color: #999999;
					margin-top: 16rpx;
				}

				.item_coupBtn {
					width: 130rpx;
					height: 50rpx;
					background: linear-gradient(90deg, #ED724B 0%, #FD4136 100%);
					border-radius: 25rpx;
					text-align: center;
					line-height: 50rpx;
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: 500;
					color: #FFFFFF;
				}
			}
		}
	}

	.scroll-view_H {
		white-space: nowrap;
		width: calc(100% - 60rpx);
		height: 150rpx;
		display: flex;
		margin: auto;
	}

	.wdq_my {
		width: 84%;
		margin: auto;
		height: 240rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		position: absolute;
		/* #ifdef H5 */
		top: 0rpx;
		margin-top: 100rpx;
		/* #endif */
		/* #ifndef H5 */
		top: 130rpx;
		/* #endif */
		// z-index: 99;
		padding: 30rpx;

		.wdq_mytext {
			font-size: 32rpx;
			font-family: PingFang SC;
			font-weight: 800;
			color: #050505;
		}

		.wdq_mychakan {
			font-size: 24rpx;
			font-family: PingFang SC;
			font-weight: 500;
			color: #999999;
			margin-right: 10rpx;
		}

		image {
			width: 11rpx;
			height: 20rpx;
		}
	}

	.popup_pay {
		width: 100%;
		position: relative;
		padding-bottom: 45rpx;
	}

	.pay_btn {
		width: 90%;
		margin: 0 auto;
		text-align: center;
		background: #0278FE;
		height: 80rpx;
		border-radius: 16rpx;
		color: #ffffff;
		line-height: 80rpx;

	}

	.wdq_toptext {
		font-size: 30rpx;
		font-family: PingFang SC;
		font-weight: bold;
		color: #FFFFFF;
		padding: 30rpx;
	}

	.imag_dw {
		position: absolute;
		top: 18upx;
		left: 15upx;
		z-index: 99;
		color: #ED724B;
		font-size: 32upx;
		font-weight: bold;
		letter-spacing: 1rpx;
	}

	.imag_dw text {
		font-size: 24upx;
	}

	.hd_yhqview {
		width: 91%;
		margin: auto;
		height: 380rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		// margin: 60rpx 30rpx;
		padding: 30rpx;
		margin-top: 100rpx;

		.hdscroll-view_H {
			white-space: nowrap;
			width: 100%;
			height: 280rpx;
			display: flex;
		}

		.hdwdq_itemview {
			margin-right: 20rpx;
			width: 220rpx;
			height: 260rpx;

			.hdwdq_itemimage {
				width: 220rpx;
				height: 260rpx;
			}

			.hditemview_item {
				position: absolute;
				top: 0rpx;
				width: 220rpx;
				height: 260rpx;
				z-index: 99;
				text-align: center;
				padding: 20rpx 0rpx;
				justify-content: center;

				.hd_itemname {
					font-size: 28rpx;
					font-family: PingFang SC;
					font-weight: bold;
					color: #1A1A1A;
					width: calc(100% - 40rpx);
					margin: auto;
					overflow: hidden;
					text-overflow: ellipsis;
					white-space: nowrap;
				}

				.hd_itemtext {
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: 500;
					color: #999999;
				}

				.hd_itembtn {
					width: 130rpx;
					height: 50rpx;
					background: #FEFAEF;
					border-radius: 25rpx;
					margin-top: 35rpx;
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: bold;
					color: #F90C14;
					text-align: center;
					line-height: 50rpx;
					margin-left: 44rpx;
					/* #ifndef H5 */
					margin-top: 55rpx;
					/* #endif */
				}

				.hditem_moneyview {
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: bold;
					color: #F01B1F;
					width: 220rpx;
					text-align: center;
					// margin: 10rpx 0rpx;

					text {
						font-size: 40rpx;
					}
				}
			}
		}
	}
</style>