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
									class="text-olive">+</text>{{item.points||'0'}}</text>
							<text v-if="item.type == 2" class="text-red" style="font-size: 32upx;font-weight: 600"><text
									class="text-red">-</text>{{item.points || ''}}</text>
						</view>
					</view>
				</view>
			</view>
		</view>
		<empty v-if="list.length == 0" contont="暂无明细"></empty>
		<view class="s-col is-col-24" v-if="list.length > 0">
			<load-more :loadingType="loadingType" :contentText="contentText"></load-more>
		</view>
	</view>
</template>

<script setup>
	import loadMore from '@/components/uni-pro/load-more.vue';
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
	const contentText = reactive({
		contentdown: '上拉显示更多',
		contentrefresh: '正在加载...',
		contentnomore: '没有更多数据了'
	});
	const loadingType = ref(0);
	onLoad(option => {
		getList('');
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getList('Refresh');
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			getList('');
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
	const getList = (type) => {
		loadingType.value = 1;
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId')
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/wallet/userPointsPage', data).then(res => {
			uni.hideLoading()
			uni.stopPullDownRefresh(); // 停止刷新
			if (res.code === 0) {
				pages.value = res.data.totalPage
				if (page.value === 1) {
					list.splice(0, list.length, ...res.data.records);
					if (type === 'Refresh') {
						uni.stopPullDownRefresh(); // 停止刷新
					}
				} else {
					list.push(...res.data.records)
				}
				if (res.data.records.length === limit.value) {
					loadingType.value = 0;
				} else {
					loadingType.value = 3;
				}
			} else {
				loadingType.value = 2;
			}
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