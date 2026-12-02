<template>
	<view>
		<view
			style="margin: auto;height: max-content;background-color: #FFFFFF;margin-top: 10rpx;padding: 30rpx 30rpx 10rpx 30rpx;border-bottom-left-radius: 20rpx;border-radius: 20rpx;width: calc(100% - 120rpx);"
			v-for="(item,index) in list" :key='index' @click='goBackByAddress(item)'>
			<view style="display: flex;">
				<view style="font-size: 30rpx;color: #333333;width: 67%;">{{item.consignee}}</view>
				<view style="font-size: 30rpx;color: #333333;width: 30%;margin-left: 20rpx;">{{item.mobile}}</view>
			</view>
			<view style="display: flex;margin-top: 30rpx;height: 70rpx;">
				<view
					style="font-size: 30rpx;color: #333333;width: 90%;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;">
					{{item.provinces}}{{item.detail}}
				</view>
			</view>
			<view style="margin-top: 10rpx;height: 1rpx;background-color: #E3E4E5;"></view>
			<view style="display: flex;padding: 20rpx 20rpx 20rpx 0rpx;font-size: 30rpx;">
				<radio-group name="openWay" style="text-align: left;width: 60%;">
					<label class="tui-radio" v-if="item.isDefault === 1">
						<radio :checked="item.isDefault === 1 ? true : false" color="#4CB6FF" disabled='true'
							style="transform:scale(0.8);" />
						<text style="font-size: 30rpx;color: #4CB6FF;margin-left: 10rpx;">默认地址</text>
					</label>
				</radio-group>
				<view style="display: flex;margin-left: 80rpx;margin-top: 5rpx;">
					<view style="font-size: 30rpx;color: #999999;width: 70rpx;" @click.stop.prevent='deleteAddressList(item.id)'>
						删除
					</view>
					<view style="font-size: 30rpx;color: #999999;width: 70rpx;margin-left: 70rpx;"
						@click.stop.prevent='goAddress(item.id)'>编辑</view>
				</view>
			</view>
		</view>
		<empty v-if="list.length == 0" contont="暂无地址" />
		<button style="background: #4CB6FF;color: #FFFFFF;margin: 30rpx;position: fixed;bottom: 0rpx;width: 90%;"
			@tap="goAddress('')">+新建收货地址</button>
		<!-- 悬浮上拉 -->
		<view class="scroll_top" @tap="topScrollTap" v-bind:class="[scrollTop ? 'active' : '', '']" style="bottom: 56px;">
			<text class="iconfont icon-shangla"></text>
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
		onPageScroll
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	import empty from '@/components/empty/empty.vue';
	const openWay = ref(0);
	const list = reactive([]);
	const type = ref(1);
	const scrollTop = ref(false);
	onPageScroll(e => {
		scrollTop.value = e.scrollTop > 200;
	})
	onShow(() => {
		if (uni.getStorageSync('token')) {
			getAddressList('');
		}
	});
	onLoad(() => {
		if (uni.getStorageSync('token')) {
			getAddressList('');
		}
	});
	const goBackByAddress = (item) => {
		uni.setStorageSync('EditAddress', item)
		uni.$emit('EditAddress', item)
		uni.navigateBack();
	};
	const deleteAddressList = (id) => {
		uni.showModal({
			title: '温馨提示',
			content: '您确定要删除此地址信息吗?',
			showCancel: true,
			cancelText: '取消',
			confirmText: '确认',
			success: res => {
				if (res.confirm) {
					proxy.$http.getT('/app/address/delete?id=' + id).then(res => {
						if (res.status === 0) {
							uni.showToast({
								title: '删除成功',
								icon: 'none'
							})
							getAddressList('');
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					});
				}
			}
		});
	};
	//获取地址列表
	const getAddressList = (type) => {
		uni.showLoading({
			title: '加载中...'
		});
		proxy.$http.getT('/app/address/findByUserId?userId=' + uni.getStorageSync('userId')).then(res => {
			if (res.status === 0) {
				list.splice(0, list.length)
				res.data.forEach(d => {
					list.push(d);
				});
			}
			uni.hideLoading();
			if (type === 'Refresh') {
				uni.stopPullDownRefresh(); // 停止刷新
			}
		});
	};
	const goAddress = (id) => {
		uni.navigateTo({
			url: './EditAddress?id=' + id
		});
	};
	const topScrollTap = () => {
		uni.pageScrollTo({
			scrollTop: 0,
			duration: 300
		});
	};
</script>

<style lang="less" scoped>
	@import '/static/scss/index.scss';
	@import '/static/css/index.css';

	page {
		background: #F2F2F2;
	}

	.tui-line-cell {
		width: 100%;
		box-sizing: border-box;
		display: flex;
		align-items: center;
		justify-content: space-between;
		border-bottom: 2rpx solid #f2f2f2;
		padding: 0 0 16rpx 0;
	}

	.tui-title {
		line-height: 32rpx;
		min-width: 120rpx;
		flex-shrink: 0;
	}

	.tui-input {
		font-size: 32rpx;
		color: #333;
		padding-left: 20rpx;
		flex: 1;
	}
</style>