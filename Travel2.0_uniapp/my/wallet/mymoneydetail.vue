<template>
	<view>
		<view style="text-align: left;padding-bottom: 10rpx;" v-if="list.length > 0">
			<view v-for="(item, index) in list" :key="index" class="item">
				<view>
					<view style="color: #999999;font-size: 28upx;">
						<view class="flex align-center" style="margin-bottom: 8upx">
							{{item.title || '报名旅游团支出'}}
							<view @click.stop="copyClick(item.title)">
								<up-icon name="order" color="#999999" size="28"></up-icon>
							</view>
						</view>
						<view style="margin-bottom: 8upx">{{item.content || '报名新疆旅游团支出'}}</view>
						<view style="margin-bottom: 8upx"> 创建时间：{{item.createTime || '2025-3-18'}}</view>
						<view style="margin-bottom: 8upx;text-align: right;">
							<text v-if="item.type == 1" class="text-olive" style="font-size: 32upx;font-weight: 600"><text
									class="text-olive">+</text>{{item.money || '0'}}元</text>
							<text class="text-red" v-if="item.type == 2" style="font-size: 32upx;font-weight: 600"><text
									class="text-red">-</text>{{item.money || '0'}}元</text>
							<!-- v-if="item.type == 2" -->
						</view>
					</view>
				</view>
			</view>
		</view>
		<empty v-if="list.length == 0" contont="暂无明细"></empty>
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
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	const list = reactive([]);
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	onLoad(option => {
		getList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			getList();
		}
	});
	const copyClick = (title) => {
		uni.setClipboardData({
			data: title,
			success: function(res) {
				uni.showToast({
					title: "复制成功",
					icon: 'none',
				});
			},
		});
	};
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId'),
			// classify: 1,//1注册 2购买 3提现
			// type: 1,//类型（1充值 2.提现）
			// state: 1//状态 1待支付 2已到账 3取消
		}
		proxy.$http.getT('/app/wallet/detail', data).then(res => {
			if (res.code === 0) {
				res.data.records.map(item => {
					if ((item.title).indexOf('订单') != -1) {
						item.show = true
					} else {
						item.show = false
					}
				})
				pages.value = res.data.totalPage
				if (page.value === 1) {
					list.splice(0, list.length, ...res.data.records);
					console.log(list.value)
				} else {
					list.push(...res.data.records)
				}
			}
			uni.stopPullDownRefresh();
			uni.hideLoading();
		});
	};
</script>

<style lang="less">
	page {
		background: #FFFFFF;
	}

	.tui-tab-item-title {
		// color: #ffffff;
		font-size: 30rpx;
		height: 80rpx;
		line-height: 80rpx;
		flex-wrap: nowrap;
		white-space: nowrap;
	}

	.tui-tab-item-title-active {
		border-bottom: 1px solid #557EFD;
		color: #557EFD;
		font-size: 32upx;
		font-weight: bold;
		border-bottom-width: 6upx;
		text-align: center;
	}

	.item {
		background: #FFFFFF;
		padding: 32rpx;
		margin: 32rpx;
		font-size: 28rpx;
		box-shadow: 7px 9px 34px rgba(0, 0, 0, 0.1);
		border-radius: 16upx;
	}
</style>