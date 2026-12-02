<template>
	<view>
		<view class="flex justify-between flex-wrap">
			<view class="shop" v-for="item,inde in list"
				@click="routerGo('/subpackage/activity/activityDet?baseInfoId='+item.id)">
				<view class="shop-top">
					<image :src="item.imgUrl?item.imgUrl:'/static/logo.png'" mode="aspectFill" class="shop-image"></image>
					<view class="lookmsg">
						<image src="../../../static/image/index/liulan.png" mode="" class="lookimg"></image>
						<view class="">{{item.applyCount||'0'}}人出游</view>
					</view>
				</view>
				<view class="shop-btm">
					<view class="c993 f32 text-cut" style="font-weight: 600;">{{item.title || ''}}</view>
					<!-- <view class="miancolor f24 text-cut" style="padding: 10rpx 0 5rpx 0;">
						{{item.tagList || ''}}
					</view> -->
					<view class="f24 padding-top-xs text-cut miancolor margin-bottom-sm">
						{{item.tag.replace(/,/g, '·')||''}}
					</view>
					<view class="miancolor">
						<text class="f28">￥</text>
						<text class="f38 text-bold" v-if="item.price">{{item.price||'0'}}</text>
						<text class="f28"> 起</text>
					</view>
				</view>
			</view>
		</view>
		<empty v-if="list.length == 0"></empty>
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty.vue'
	import {
		defineEmits,
		ref,
		reactive,
		getCurrentInstance,
		onMounted
	} from 'vue';
	const {
		list
	} = defineProps({
		//列表信息
		list: {
			type: Array,
			default: () => []
		}
	});
	// 页面跳转
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	onMounted(() => {
		let array = []
		list.map(item => {
			array.push({
				tagList: item.tag.replace(/,/g, '·'),
				...item
			})
		});
		list.splice(0, list.length, ...array)
		console.log(list, "listlistlist")
	});
</script>

<style lang="scss" scoped>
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