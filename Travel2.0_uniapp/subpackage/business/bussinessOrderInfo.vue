<template>
	<view>
		<view class="activity_bm" v-for="(item,index) in orderInfo.applyInfos" :key="index">
			<view class="f28 text-bold flex align-center justify-between">
				<view class="">出游人{{index+1}}</view>
				<view class="flex align-center" style="color: #4CB6FF;" @click="copyData(item)">
					<view class="f28 ">复制</view>
					<up-icon name="file-text" color="#4CB6FF" size="18" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view class=" margin-top-lg">
				<view class="flex margin-top justify-between">
					<view class="f28">姓名</view>
					<view class="f28 c99">{{item.userName||''}}</view>
				</view>
				<view class="flex margin-top justify-between">
					<view class="f28">手机号</view>
					<view class="flex align-center" @click="callPhone(item.phone)">
						<view class="f28 c99">{{maskedPhone(item.phone)||''}}</view>
						<image src="/static/image/index/phone.png" mode="" style="width: 30rpx;height: 28rpx;margin-left: 20rpx;">
						</image>
					</view>
				</view>
				<view class="flex margin-top justify-between">
					<view class="f28">身份证号</view>
					<view class="f28 c99">{{maskIdCard(item.idCard)||''}}</view>
				</view>
			</view>
		</view>

		<view class="activity_bm">
			<view class="f28 text-bold flex align-center justify-between">
				<view class="">预订人信息</view>
				<view class="flex align-center" style="color: #4CB6FF;" @click="copyDatayy()">
					<view class="f28 ">复制</view>
					<up-icon name="file-text" color="#4CB6FF" size="18" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">姓名</view>
				<view class="f28 c99">{{orderInfo.consignee||'未知'}}</view>
			</view>
			<view class="flex margin-top justify-between" v-if="orderInfo.mobile">
				<view class="f28">联系方式</view>
				<view class="flex align-center" @click="callPhone(orderInfo.mobile)">
					<view class="f28 c99">{{maskedPhone(orderInfo.mobile)||'暂无'}}</view>
					<image src="/static/image/index/phone.png" mode="" style="width: 30rpx;height: 28rpx;margin-left: 20rpx;">
					</image>
				</view>
			</view>
		</view>
		<view class="activity_bm">
			<view class="f30 text-bold">订单信息</view>
			<view class="flex margin-top justify-between">
				<view class="f28">订单总价</view>
				<view class="f28 c99">￥{{orderInfo.amount||'0'}}</view>
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">订单编号</view>
				<view class="flex align-center" @click="copyDataOrder(orderInfo.orderNum)">
					<view class="f28 c99">{{orderInfo.orderNum||''}}</view>
					<up-icon name="file-text" color="#999999" size="18" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">下单时间</view>
				<view class="f28 c99">{{orderInfo.applyInfos[0].createTime||''}}</view>
			</view>
		</view>
		<view style="height: 130rpx;"></view>
		<!-- <view class="footer">
			<view class="orderBtnBack margin-left-sm">取消订单</view>
			<view class="orderBtnBack_line" v-if="orderInfo.status == 2" @click="orderVerify">核销</view>
		</view> -->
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
	// 订单详情
	const orderInfo = reactive({})
	// 订单ID
	const orderId = ref('');
	// 报名人列表
	const travelApplyInfoList = reactive([]);
	// 企业信息
	const qyInfo = reactive({});
	// 支付弹框
	const showPay = ref(false);
	// 是否选中展示零钱支付
	const isBalance = ref(false)
	const payWay = ref('');
	const providerList = reactive([]);
	const payList = reactive([])

	// 核销订单
	const orderVerify = () => {
		uni.showModal({
			title: '提示',
			content: '确认核销当前订单吗？核销后视为已使用不可申请退款',
			success: function(res) {
				if (res.confirm) {
					let data = {
						orderNo: orderInfo.orderNum
					};
					uni.showLoading({
						title: '请稍后...'
					})
					proxy.$http.postJson('/app/order/verify', data).then(res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '核销成功',
								icon: 'none'
							})
							setTimeout(() => {
								getOrderInfo()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
					console.log('用户点击确定');
				} else if (res.cancel) {
					console.log('用户点击取消');
				}
			}
		});
	};
	// 待支付取消订单
	const cancelOrder = () => {
		let data = {
			orderId: orderId.value
		};
		uni.showModal({
			title: '提示',
			content: '确认取消当前订单吗？',
			success: function(res) {
				if (res.confirm) {
					uni.showLoading({
						title: '请稍后...'
					})
					proxy.$http.get('/app/order/cancel', data).then(res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '取消成功',
								icon: 'none'
							})
							setTimeout(() => {
								getOrderInfo()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
					console.log('用户点击确定');
				} else if (res.cancel) {
					console.log('用户点击取消');
				}
			}
		});
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};

	// 拨打电话
	const callPhone = (data) => {
		uni.makePhoneCall({
			phoneNumber: data
		});
	};
	const copyDataOrder = () => {
		uni.setClipboardData({
			data: orderInfo.orderNum,
			success: r => {
				uni.showToast({
					title: '复制成功'
				})
			}
		});
	};

	// 复制内容预约人信息
	const copyDatayy = () => {
		let data = '姓名：' + orderInfo.consignee + '\n' + '手机号：' + orderInfo.mobile
		uni.setClipboardData({
			data: data,
			success: r => {
				uni.showToast({
					title: '复制成功'
				})
			}
		});
	};
	// 复制内容
	const copyData = (item) => {
		let data = '姓名：' + item.userName + '\n' + '手机号：' + item.phone + '\n' + '身份证号：' + item.idCard
		uni.setClipboardData({
			data: data,
			success: r => {
				uni.showToast({
					title: '复制成功'
				})
			}
		});
	};
	// 身份证号隐藏
	const maskIdCard = (card) => {
		if (!card || card.length <= 2) return card; // 长度 ≤2 时直接返回（至少保留首尾）
		return card[0] + '*'.repeat(card.length - 2) + card[card.length - 1];
	};
	// 手机号隐藏
	const maskedPhone = (phone) => {
		const val = phone;
		if (val.length < 7) return val;
		return val.slice(0, 3) + '****' + val.slice(-4);
	};



	// 订单状态
	const orderStatusText = (val) => {
		// 1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价
		switch (val) {
			case 1:
				return '待支付';
			case 2:
				return '待出行';
			case 3:
				return '已发货';
			case 4:
				return '已收货';
			case 5:
				return '已取消';
			case 6:
				return '退款中';
			case 7:
				return '已退款';
			case 10:
				return '已评价';
			case 11:
				return '已使用';
		}
	};
	onLoad(option => {

	});
	onShow(() => {
		Object.assign(orderInfo, uni.getStorageSync('orderInfo'))
	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #F5F5F5;
	}

	.payBtn {
		width: 100%;
		background-color: #4CB6FF;
		font-size: 32rpx;
		color: #FFFFFF;
		text-align: center;
		border-radius: 12rpx;
		height: 80rpx;
		line-height: 80rpx;
		margin-top: 30rpx;
	}

	:deep().u-radio {
		color: #333333;
		width: 100%;
	}

	:deep().u-radio__icon-wrap {
		border-color: #CCCCCC !important;
	}

	.orderBtnBor {
		border-radius: 32rpx;
		border: solid 2rpx #999999;
		width: 190rpx;
		height: 65rpx;
		font-size: 32rpx;
		line-height: 60rpx;
		text-align: center;
	}

	.orderBtnBack_line {
		color: #FFFFFF;
		border-radius: 12rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: calc(100% - 60rpx);
		height: 70rpx;
		font-size: 32rpx;
		line-height: 70rpx;
		margin: auto;
		text-align: center;
	}

	.orderBtnBack {
		color: #FFFFFF;
		border-radius: 32rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: 190rpx;
		height: 70rpx;
		font-size: 32rpx;
		line-height: 70rpx;
		text-align: center;
	}

	.footer {
		background-color: #FFFFFF;
		position: fixed;
		padding: 14rpx 0;
		bottom: 0;
		width: 100%;
		margin: auto;
		display: flex;
		justify-content: flex-end;
	}

	.orderBtnBor {
		border-radius: 32rpx;
		border: solid 2rpx #999999;
		width: 170rpx;
		height: 60rpx;
		font-size: 24rpx;
		line-height: 60rpx;
		text-align: center;
	}

	.phone-box {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		padding: 20rpx 20rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-top: 15rpx;
	}

	.orderBtnBack {
		color: #FFFFFF;
		border-radius: 32rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: 170rpx;
		height: 65rpx;
		font-size: 24rpx;
		line-height: 65rpx;
		text-align: center;
	}

	.activity-box {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		/* #ifdef MP-WEIXIN */
		margin-top: 26%;
		/* #endif */
		/* #ifndef MP-WEIXIN */
		margin-top: 4%;
		/* #endif */
		display: flex;
		justify-content: space-between;
		padding: 25rpx 20rpx;
		align-items: center;
	}

	.activity_bm {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		margin-top: 15rpx;
		padding: 30rpx 20rpx;
	}

	.activity_det {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		margin-top: 15rpx;
		display: flex;
		justify-content: space-between;
		padding: 25rpx 20rpx;
		align-items: center;
	}

	.orderList {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		margin-bottom: 20rpx;
	}
</style>