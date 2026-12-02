<template>
	<view>
		<view class="flex justify-between flex-wrap">
			<view class="shop" v-for="item,inde in 10" @click="routerGo()">
				<view class="shop-top">
					<image src="/static/image/index/delImage/图层 82@2x.png" mode="aspectFill" class="shop-image"></image>
					<view class="lookmsg">
						<image src="../../../static/image/index/liulan.png" mode="" class="lookimg"></image>
						<view class="">10万人出游</view>
					</view>
				</view>
				<view class="shop-btm">
					<view class="c993 f32 text-cut2" style="font-weight: 600;">丽江/大理/香格里拉/玉龙雪山9日8晚丽江/大理/香格里拉/玉龙雪山9日8晚</view>
					<view class="miancolor f24 text-cut" style="padding: 10rpx 0 5rpx 0;">玉龙雪山·洱海·大理双廊玉龙雪山·洱海·大理双廊</view>
					<view class="miancolor">
						<text class="f28">￥</text>
						<text class="f38 text-bold">6432</text>
						<text class="f28"> 起</text>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import {
		ref,
		reactive,
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js'
	export default {
		setup(props, context) {
			const routerGo = () => {
				uni.navigateTo({
					url: '/subpackage/activity/activityDet'
				})
			}
			onLoad(option => {});
			onShow(() => {});
			onPullDownRefresh(() => {

			});
			onReachBottom(() => {

			});
			return {
				routerGo
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #FFFFFF;
	}

	.shop {
		border-radius: 24rpx;
		overflow: hidden;
		background-color: #FFFFFF;
		width: calc((100% - 20rpx)/2);
		margin-bottom: 20rpx;
	}

	.shop-top {
		position: relative;
	}

	.shop-image {
		width: 100%;
		height: 330rpx;
		display: block;
	}

	.lookmsg {
		width: max-content;
		background-color: rgba(11, 11, 11, 0.8);
		color: #FFFFFF;
		border-radius: 22rpx;
		display: flex;
		align-items: center;
		font-size: 22rpx;
		padding: 11rpx 12rpx;
		position: absolute;
		bottom: 10rpx;
		left: 10rpx;
	}

	.lookimg {
		width: 26rpx;
		height: 20rpx;
		margin-right: 9rpx;
	}

	.shop-btm {
		margin: 15rpx 20rpx;
	}
</style>