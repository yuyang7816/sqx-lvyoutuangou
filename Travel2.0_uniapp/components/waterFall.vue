<template>
	<view class="waterfall-wrapper">
		<view class="waterfall-container">
			<!-- 两列布局 -->
			<view class="waterfall-column" v-for="(column, index) in columns" :key="index" v-if="columns.length > 0">
				<view class="waterfall-item" v-for="item in column" :key="item.id">
					<!-- <image class="item-image" :src="item.img.split(',')[0]" mode="widthFix" lazy-load @load="onImageLoad(item)" /> -->
					<image class="item-image" :src="item.img?item.img.split(',')[0]:'/static/logo.png'" mode="widthFix" lazy-load
						v-if="item.img" @load="onImageLoad(item)" @click="handleItemClick(item)">
					</image>
					<video :src="item.videoUrl?item.videoUrl.split(',')[0]:'/static/logo.png'" v-else class="item-image"
						object-fit="cover" @click="handleItemClick(item)" :controls="false" :show-center-play-btn="false"></video>
					<view class="item-content">
						<text class="title text-cut2">{{ item.title?item.title:item.content || ''}}</text>
						<view class="footer margin-top-xs flex align-center justify-between">
							<view class="demo-tag-owner flex align-center">
								<image :src="item.userEntity?item.userEntity.avatar:'../static/logo.png'" mode=""
									style="width: 40rpx;height: 40rpx;border-radius: 50%;"></image>
								<view class="c99 f24 margin-left-xs">{{item.userEntity?hideMiddleDigits(item.userEntity.userName):'匿名'}}
								</view>
							</view>
							<view class="demo-tag-text flex align-center">
								<image src="/static/image/index/aixin.png" mode="" style="width: 30rpx;height: 28rpx;"
									@click="dzTalk(item)" v-if="item.hasGood == false"></image>
								<image src="/static/image/index/anxin_.png" mode="" style="width: 30rpx;height: 28rpx;"
									@click="dzTalk(item)" v-if="item.hasGood == true"></image>
								<view class="c99 f24" style="margin-left: 8rpx;">
									{{item.goodTalkCount > 99?'99+':item.goodTalkCount || ''}}
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<!-- <view class="load-more-container" v-if="hasMore">
			<view class="load-more-btn" @click="loadMore">
				{{ loading ? '加载中...' : '点击加载更多' }}
			</view>
		</view> -->
	</view>

</template>

<script setup>
	import {
		ref,
		computed,
		onMounted,
		nextTick,
		watch
	} from 'vue';

	const props = defineProps({
		listData: {
			type: Array,
			default: () => []
		},
		columnCount: {
			type: Number,
			default: 2
		},
		hasMore: {
			type: Boolean,
			default: true
		}
	});
	// 判断是否为手机号
	const isPhoneNumber = (phone) => {
		// 定义手机号的正则表达式，这里以中国大陆手机号为例
		const regex = /^1[3-9]\d{9}$/;
		return regex.test(phone);
	};
	// 是手机号则隐藏中间四位
	const hideMiddleDigits = (phone) => {
		if (isPhoneNumber(phone)) {
			// 隐藏中间4位，用*代替
			return phone.replace(/(\d{3})\d{4}(\d{4})/, '$1****$2');
		} else {
			// 如果不是手机号，直接返回原字符串
			return phone;
		}
	};
	const emits = defineEmits(['load-more', 'item-click']);
	const imageStyle = (item) => {
		return {
			'max-height': '250px',
			'aspect-ratio': item.width && item.height ?
				`${item.width}/${item.height}` : 'auto'
		}
	}
	// 列数据
	const columns = ref(Array.from({
		length: props.columnCount
	}, () => []));
	// 列高度记录
	const columnHeights = ref(Array(props.columnCount).fill(0));
	// 加载状态
	const loading = ref(false);

	// 初始化数据
	onMounted(() => {
		if (props.listData.length > 0) {
			distributeItems(props.listData);
		}
		console.log(props.listData, "props.listData")
	});

	// 监听数据变化
	watch(() => [...props.listData], (newVal) => {
		nextTick(() => {
			distributeItems(newVal)
		})
	}, {
		immediate: true,
		deep: true
	});


	// 分配元素到各列
	const distributeItems = (items) => {
		// 先清空列数据
		columns.value = Array.from({
			length: props.columnCount
		}, () => []);
		columnHeights.value = Array(props.columnCount).fill(0);

		items.forEach(item => {
			// 找到当前高度最小的列
			const minHeight = Math.min(...columnHeights.value);
			const columnIndex = columnHeights.value.indexOf(minHeight);

			// 添加到该列
			columns.value[columnIndex].push(item);

			// 更新列高度（假设图片加载后会更新实际高度）
			columnHeights.value[columnIndex] += item.height || 200; // 默认高度
		});
	};

	// 图片加载完成时更新布局
	const onImageLoad = (item) => {
		uni.createSelectorQuery()
			.select(`#item-${item.id}`)
			.boundingClientRect(rect => {
				if (rect) {
					item.height = rect.height;
					// 重新计算布局
					distributeItems(props.listData);
				}
			})
			.exec();
	};

	// 加载更多数据
	const loadMore = async () => {
		if (loading.value || !props.hasMore) return;
		loading.value = true;
		try {
			emits('load-more');
		} finally {
			loading.value = false;
		}
	};

	// 跳转详情
	const handleItemClick = (item) => {
		emits('item-click', item);
	};
	const dzTalk = (item) => {
		emits('item-dzTalk', item);
	};
</script>

<style scoped>
	.waterfall-wrapper {
		width: 100%;
	}

	.load-more-container {
		width: 100%;
		padding: 20rpx;
		box-sizing: border-box;
		text-align: center;
	}

	.load-more-btn {
		display: inline-block;
		padding: 15rpx 30rpx;
		background-color: #f5f5f5;
		border-radius: 50rpx;
		color: #666;
		font-size: 28rpx;
	}

	.waterfall-container {
		display: flex;
		/* padding: 10rpx; */
		box-sizing: border-box;
	}

	.waterfall-column {
		flex: 1;
		padding: 0 10rpx;
		box-sizing: border-box;
	}

	.waterfall-item {
		margin-bottom: 20rpx;
		background: #fff;
		border-radius: 30rpx;
		overflow: hidden;
		box-shadow: 0 2rpx 10rpx rgba(0, 0, 0, 0.1);
	}

	.item-image {
		width: 100%;
		max-height: 250px;
		border-radius: 30rpx;
		/* CSS限制 */
		/* 		object-fit: cover;
		object-position: center; */
		display: block;
		/* transition: height 0.3s ease; */
		/* 添加过渡效果 */
	}

	.item-content {
		padding: 20rpx;
	}

	.item-title {
		font-size: 28rpx;
		font-weight: bold;
		color: #333;
		display: block;
		margin-bottom: 10rpx;
	}

	.item-desc {
		font-size: 24rpx;
		color: #666;
		display: block;
	}

	.load-more {
		width: 100%;
		text-align: center;
		padding: 30rpx 0;
		font-size: 28rpx;
		color: #999;
	}
</style>