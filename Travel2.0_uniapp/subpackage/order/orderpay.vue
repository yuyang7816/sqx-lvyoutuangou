<template>
	<view>
		<up-navbar title="订单详情" :autoBack="true"></up-navbar>
		<view class="activity-box margin-bottom">
			<view class="">
				<view class="f32 text-bold">待付款...</view>
				<view class="f24 c99 margin-top-sm">若未付款，订单将于16:51后自动关闭</view>
			</view>
			<view class="CF33">
				<text class="f24">待支付</text><text class="f24 text-bold">￥</text><text class="f38 text-bold">184</text>
			</view>
		</view>
		<view class="activity_det">
			<!-- <image src="../../static/image/mdd/图层 16@2x.png" mode=""
				style="width: 170rpx;height: 170rpx;border-radius: 24rpx;"></image> -->
			<view style="width: calc(100% - 190rpx);">
				<view class="text-cut2 f28">巴马+通灵+德天+北海五晚六日游(印象桂西西双版纳出发-跟团游...</view>
				<view class="margin-tb-xs"><text class="f24 c99">出行日期:</text><text class="f24">2024-8-24出发</text></view>
				<view class=""><text class="f24 c99">集合地点:</text><text class="f26">西宁指定酒店</text></view>
			</view>
		</view>
		<view class="phone-box">
			<view class="flex align-center">
				<image src="../../static/logo.png" mode=""
					style="border-radius: 50%;width: 80rpx;height: 80rpx;display: block;margin-right: 20rpx;"></image>
				<view class="">
					<view class="f28">西安兵马俑旅行社</view>
					<view class="f24 c99">评分：4.96(646人评)</view>
				</view>
			</view>
			<image src="/static/image/index/phone.png" mode="" style="width: 44rpx;height: 42rpx;"></image>
		</view>
		<view class="activity_bm">
			<view class="f28 text-bold">报名信息</view>
			<view class="flex margin-top" v-for="item in 3">
				<view class="f28" style="width: 30%;">报名人</view>
				<view class="f28">哈哈**************2145</view>
			</view>
		</view>
		<view class="activity_bm">
			<view class="f30 text-bold">预订人信息</view>
			<view class="flex margin-top justify-between">
				<view class="f28">姓名</view>
				<view class="f28 c99">欢乐</view>
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">联系方式</view>
				<view class="f28 c99">1829821990</view>
			</view>
		</view>
		<view class="activity_bm">
			<view class="f30 text-bold">订单信息</view>
			<view class="flex margin-top justify-between">
				<view class="f28">订单总价</view>
				<view class="f28 c99">￥88</view>
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">订单编号</view>
				<view class="f28 c99">6561 6891 6356 6596</view>
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">下单时间</view>
				<view class="f28 c99">2021-12-26 23:14</view>
			</view>
		</view>
		<view style="height: 100rpx;"></view>
		<view class="footer">
			<view class="flex justify-end" style="margin-right: 30rpx;">
				<view class="orderBtnBor">取消订单</view>
				<view class="orderBtnBack margin-left-sm">确定付款</view>
			</view>
		</view>
	</view>
</template>

<script>
	import {
		ref,
		reactive,
		toRefs,
		computed,
		nextTick
	} from 'vue'
	import {
		onLoad
	} from "@dcloudio/uni-app"
	export default {
		setup(props, context) {
			const data = reactive({});
			const activityChange = (e) => {
				data.activityIndex = e.index
				console.log(data.activityIndex, "data.activityIndex")
			}
			const routeGo = (url) => {
				uni.navigateTo({
					url: url
				})
			}
			onLoad(option => {});
			return {
				...toRefs(data),
				activityChange,
				routeGo
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #F5F5F5;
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
		margin-top: 110rpx;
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