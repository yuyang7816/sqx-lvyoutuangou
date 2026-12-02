<template>
	<view>
		<!-- 购物车列表 -->
		<view class="car flex justify-center flex-wrap">
			<view class="car-title flex justify-between align-center">
				<text>购物车</text>
				<text>全部清空</text>
			</view>
			<view class="car-info">
				<scroll-view :scroll-y="true" class="scroll-box">
					<view class="car-info-item" v-for="(item,index) in shopGoodsList" :key="index">
						<view class="car-info-item-shop flex justify-between align-center">
							<up-checkbox v-model="item.checked" shape="circle" placement="column" :disabled="item.isOk==false"
								:label="item.shopName" name="agree" usedAlone>
							</up-checkbox>
							<view class="" style="color: #aaaaaa;">
								删除
							</view>
						</view>
						<view class="car-info-item-goods flex justify-between" v-for="(ite,ind) in item.order.orderGoodsList"
							:key="ind">
							<view class="car-info-item-goods-l">
								<image src="/static/logo.png" mode=""></image>
							</view>
							<view class="car-info-item-goods-r flex flex-wrap">
								<view class="car-info-item-goods-r-title">
									{{ite.goodsName?ite.goodsName:'失效商品'}}
								</view>
								<view v-if="ite.skuMessage" class="car-info-item-goods-r-sku">
									规格:{{ite.skuMessage}}
								</view>
								<view class="car-info-item-goods-r-num flex justify-between align-center">
									<view class="" style="color: red;">
										¥<text style="font-size: 38rpx;">{{ite.goodsPrice}}</text>
									</view>
									<view class="">
										<up-number-box :disabled-input="true" v-model="ite.goodsNum"></up-number-box>
										<!-- <u-number-box :disabled-input="true" v-model="ite.goodsNum"
											@minus="setJianGoodsNum(item.shopId,ite.id)" @plus="setAddGoodsNum(item.shopId,ite.id)">
										</u-number-box> -->
									</view>
								</view>
							</view>
						</view>
					</view>
				</scroll-view>
				<!-- <empty v-else /> -->
			</view>
			<view class="submit-info flex justify-between align-center">
				<view class="submit-info-left" style="margin-top: 5rpx;margin-left: 30rpx;">
					<up-checkbox active-color="#4CB6FF" shape="circle" label="全选" usedAlone>
					</up-checkbox>
				</view>
				<view class="submit-info-right flex align-center" style="margin-right: 30rpx;">
					<view class="submit-info-right-mx">
						<text style="color: #aaaaaa;font-size: 28rpx;">已选2件，</text>
						合计:<text style="color: red;">¥<text style="font-size: 38rpx;">{{price}}</text></text>
					</view>
					<view class="submit-info-right-sub">
						立即结算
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
		getCurrentInstance,
		toRefs
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	export default {
		setup() {
			const data = reactive({
				windowHeight: 0,
				btoomHeight: 0,
				shopGoodsList: [{
					checked: false,
					isOk: false,
					shopName: '蓝牙耳机',
					order: {
						orderGoodsList: [{
							goodsName: '蓝牙耳机1',
							skuMessage: '红色+带充电线',
							goodsPrice: '15.00'
						}, {
							goodsName: '蓝牙耳机1',
							skuMessage: '红色+带充电线',
							goodsPrice: '15.00'
						}]
					}
				}, {
					checked: false,
					isOk: false,
					shopName: '蓝牙耳机蓝牙耳机',
					order: {
						orderGoodsList: [{
							goodsName: '蓝牙耳机1',
							skuMessage: '红色+带充电线',
							goodsPrice: '15.00'
						}, {
							goodsName: '蓝牙耳机1',
							skuMessage: '红色+带充电线',
							goodsPrice: '15.00'
						}]
					}
				}],
				price: '160.22'
			});
			const setAddGoodsNum = (shopId, id) => { //加
				// let data = {
				// 	orderGoodsId: id,
				// 	type: 1, //1:加 2:减
				// 	num: 1,
				// 	shopId: shopId,
				// }
			};
			onShow(() => {
				const sysinfo = uni.getSystemInfoSync()
				//获取可视窗口高度
				data.windowHeight = sysinfo.windowHeight
				data.btoomHeight = data.windowHeight - uni.upx2px(270)
				console.log(sysinfo.windowHeight)
			});
			return {
				setAddGoodsNum,
				...toRefs(data)
			}
		}
	}
</script>

<style lang="scss">
	:deep().u-checkbox__label {
		color: #000000;
	}

	:deep().u-number-box__input {
		width: 50rpx !important;
		height: 40rpx !important;
	}

	:deep().uni-input-input {
		font-size: 24rpx !important;
	}

	:deep().u-number-box__plus {
		width: 40rpx !important;
		height: 40rpx !important;
	}

	:deep().u-number-box__minus {
		width: 40rpx !important;
		height: 40rpx !important;
	}

	:deep().u-icon--right {
		font-size: 22rpx !important;
	}

	:deep().uicon-minus {
		font-size: 22rpx !important;
	}

	:deep().uicon-plus {
		font-size: 22rpx !important;
	}

	:deep().u-checkbox__label-wrap:first-child text {
		color: #333333 !important;
		font-weight: bold;
		margin-left: 10rpx;
		font-size: 36rpx;
	}

	:deep().u-checkbox__label-wrap:last-child text {
		color: #333333 !important;
		font-size: 28rpx;
	}

	.scroll-box {
		width: 100%;
		height: 100%;
	}

	.car {
		width: 100%;

		align-content: space-between;
		// margin-top: 30rpx;
		position: fixed;

		.car-title {
			// width: 686rpx;
			width: 100%;
			height: 120rpx;
			background-color: #ffffff;
			padding: 0 40rpx;
			// border-radius: 16rpx 16rpx 0 0;

			text:nth-of-type(1) {
				font-size: 36rpx;
				color: #000000;
				font-weight: bold;
			}

			text:nth-of-type(2) {
				color: #aaaaaa;
			}
		}

		.car-info {
			width: 686rpx;

			.car-info-item {
				margin-top: 20rpx;
				background-color: #ffffff;
				padding: 30rpx 20rpx;
				border-radius: 8rpx;
			}

			.car-info-item-goods {
				// margin-bottom: 20rpx;
				margin-top: 20rpx;

				.car-info-item-goods-l {
					width: 160rpx;
					height: 160rpx;

					image {
						width: 100%;
						height: 100%;
						border-radius: 8rpx;
						margin-left: 44rpx;
					}
				}

				.car-info-item-goods-r {
					width: calc(100% - 224rpx);
					height: 160rpx;
					margin-left: 20rpx;
					align-content: space-between;

					.car-info-item-goods-r-title {
						width: 100%;
						font-size: 32rpx;
						overflow: hidden;
						white-space: nowrap;
						text-overflow: ellipsis;
						-o-text-overflow: ellipsis;
					}

					.car-info-item-goods-r-sku {
						width: 100%;
						color: #aaaaaa;
						// margin-top: 0rpx;
						margin-top: -10rpx;
						font-size: 28rpx;
					}

					.car-info-item-goods-r-num {
						width: 100%;
					}
				}
			}
		}

		.submit-info {
			width: 100%;
			height: 140rpx;
			background-color: #ffffff;
			position: fixed;
			bottom: 0;

			.submit-info-right-mx {
				margin-right: 10rpx;
			}

			.submit-info-right-sub {
				padding: 20rpx 30rpx;
				border-radius: 40rpx;
				background-color: #4CB6FF;
				color: #FFFFFF;
				// font-size: 36rpx;
				// font-weight: bold;
			}

		}
	}
</style>