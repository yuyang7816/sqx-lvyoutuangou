<template>
	<view>
		<!-- <u-navbar back-text="优惠券"></u-navbar> -->
		<view class="flex align-center justify-between  bg padding">
			<view v-for="(item, index) in list" :key="index" :class="tabIndex == index ? 'active' : ''"
				@click="change(item.id,index)">
				{{ item.name }}
			</view>
		</view>

		<view class="listbox" v-for="(item, index) in ticketList" :key="index">
			<view class="flex align-start justify-between" style="width: 100%;">
				<view>
					<view style="color: #000000;font-size: 30upx;">{{ item.couponName }}</view>
					<view style="color: #999999;font-size: 24upx;margin-top: 10upx;" v-if="item.expirationTime">
						有效期至{{ item.expirationTime }}</view>
					<view style="color: #999999;font-size: 24upx;margin-top: 10upx;" v-else>永久有效</view>
				</view>
				<view style="color: #FD3C44;font-size: 30upx;">¥<text style="font-size: 48upx;font-weight: bold;">{{ item.money
			  }}</text></view>
			</view>
			<view style="width: 100%;border-top:1rpx dashed #E6E6E6;margin: 30upx 0upx;"></view>
			<view class="flex align-center justify-between">
				<view v-if="item.minMoney">满{{ item.minMoney }}元可用</view>
				<view v-else>无门槛使用</view>
				<template v-if="couponId||price>0">
					<view class="btn" @click="noShiyong(item)" v-if="item.status == 0 && couponId == item.couponId">取消使用</view>
					<view class="btn" @click="shiyong(item)" v-if="item.status == 0 && couponId != item.couponId">立即使用</view>
				</template>
				<view class="btn" @click="routerGo('/pages/index/index')" v-else-if="item.status == 0 ">立即使用</view>
			</view>
		</view>
		<up-loadmore :status="status" v-if="ticketList.length>0" />
		<empty v-if="ticketList.length == 0"></empty>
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
	const list = ref([{
		id: 0,
		name: '可使用'
	}, {
		id: 1,
		name: '已使用'
	}, {
		id: 2,
		name: '已失效'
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
	// 商品金额
	const price = ref(0);
	// 已选优惠券id
	const couponId = ref('');

	onLoad(option => {
		if (option.price) {
			price.value = option.price
		}
		if (option.couponId) {
			couponId.value = option.couponId
		}
		getList()
	});
	const statusTab = ref(0)
	const change = (id, index) => {
		tabIndex.value = index
		statusTab.value = id
		page.value = 1
		getList()
	};
	const shiyong = (item) => {
		if (price.value < item.minMoney) {
			uni.showToast({
				title: '未达到优惠券满减金额',
				icon: 'none'
			})
		} else {
			uni.$emit('getDiscountId', {
				discountId: item.couponId,
				price: item.money
			})
			uni.navigateBack()
		}
	};
	const noShiyong = (item) => {
		uni.$emit('getDiscountId', {
			discountId: '',
			price: ''
		})
		uni.navigateBack()
	};
	// 获取优惠券列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId'),
			status: statusTab.value
		};
		proxy.$http.get('/app/couponUser/list', data).then(res => {
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					ticketList.splice(0, ticketList.length, ...res.data.records);
				} else {
					ticketList.push(...res.data.records);
				}
				console.log(ticketList, "res.data.records")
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
		background: #F5F5F5;
	}

	.centre uni-image {
		height: 400rpx;
	}

	:deep(.u-checkbox-group) {
		width: 100%;
	}

	:deep(.u-checkbox) {
		background: #fff;
		width: calc(100% - 60rpx) !important;
		margin: 20rpx auto;
		border-radius: 20rpx;
	}

	:deep(.u-checkbox__label) {
		width: 100%;
		padding-bottom: 20rpx;
	}

	:deep(.u-checkbox__icon-wrap) {
		margin: 0 15rpx;
	}

	.bg {
		background: #ffffff;
	}

	.active {
		color: #4CB6FF;
		font-size: 32upx;
		font-weight: bold;
	}

	.listbox {
		margin: 30upx;
		background: #FFFFFF;
		border-radius: 8upx;
		padding: 30upx;
	}

	.btn {
		color: #FD3C44;
		border: 1rpx solid #FD3C44;
		border-radius: 55upx;
		padding: 8upx 25upx;
	}
</style>