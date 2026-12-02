<template>
	<view>
		<!-- 自定义导航栏 -->
		<!-- <u-tabbar activeColor="#171717" inactiveColor="#C1C1C1" :value="value" :fixed="true" :placeholder="true"
			:safeAreaInsetBottom="true" :zIndex="999999" :placeholderHeight="placeholderHeight">
			<u-tabbar-item text="动态" iconS="/static/tabbar/icon/haodian_s.png" icon="/static/tabbar/icon/haodian.png"
				@click="goSwitch"></u-tabbar-item>
			<u-tabbar-item text="圈子" iconS="/static/tabbar/icon/index_s.png" icon="/static/tabbar/icon/index.png"
				@click="goSwitch"></u-tabbar-item>
			<u-tabbar-item :isTq="true" :text="text" iconS="/static/tabbar/icon/addFu.png"
				icon="/static/tabbar/icon/addFu.png" @click="goSwitch"></u-tabbar-item>
			<u-tabbar-item :badge="tagNum" text="消息" iconS="/static/tabbar/icon/message_s.png"
				icon="/static/tabbar/icon/message.png" @click="goSwitch"></u-tabbar-item>
			<u-tabbar-item text="我的" iconS="/static/tabbar/icon/my_s.png" icon="/static/tabbar/icon/my.png"
				@click="goSwitch"></u-tabbar-item>
		</u-tabbar> -->

		<up-tabbar :value="value" @change="change" :fixed="true" :placeholder="true" :safeAreaInsetBottom="true" :radius="radius" :height="120+'rpx'"
			activeColor="#232222" inactiveColor="#CCCCCC">
			<up-tabbar-item text="首页" @click="goSwitch">
				<template #active-icon>
					<image class="item_icon" src="/static/tabbar/icon/haodian_s.png">
					</image>
				</template>
				<template #inactive-icon>
					<image class="item_icon" src="/static/tabbar/icon/haodian.png"></image>
				</template>
			</up-tabbar-item>

			<up-tabbar-item text="攻略群" @click="goSwitch">
				<template #active-icon>
					<image class="item_icon" src="/static/tabbar/icon/index_s.png">
					</image>
				</template>
				<template #inactive-icon>
					<image class="item_icon" src="/static/tabbar/icon/index.png"></image>
				</template>
			</up-tabbar-item>

			<up-tabbar-item @click="goSwitch">
				<template #active-icon>
					<image class="item_icons" src="/static/tabbar/icon/addFu.png">
					</image>
				</template>
				<template #inactive-icon>
					<image class="item_icons" src="/static/tabbar/icon/addFu.png"></image>
				</template>
			</up-tabbar-item>

			<up-tabbar-item text="消息" @click="goSwitch">
				<template #active-icon>
					<image class="item_icon" src="/static/tabbar/icon/message_s.png">
					</image>
				</template>
				<template #inactive-icon>
					<image class="item_icon" src="/static/tabbar/icon/message.png"></image>
				</template>
			</up-tabbar-item>

			<up-tabbar-item text="我的" @click="goSwitch">
				<template #active-icon>
					<image class="item_icon" src="/static/tabbar/icon/my_s.png">
					</image>
				</template>
				<template #inactive-icon>
					<image class="item_icon" src="/static/tabbar/icon/my.png"></image>
				</template>
			</up-tabbar-item>
		</up-tabbar>

	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	// 接收一下父组件的传值
	defineProps({
		//下标
		value: {
			type: [String, Number],
			default: ''
		},
	})
	// 底部圆角
	const radius = ref('24rpx 24rpx 0 0');
	const change = (e) => {
		console.log(e)
	};
	const goSwitch = (e) => {
		console.log(e)
		if (e !== 2) {
			switch (e) {
				case 0:
					uni.switchTab({
						url: 'pages/index/index'
					})
					break;
				case 1:
					uni.switchTab({
						url: 'pages/index/index'
					})
					break;
				case 3:
					uni.switchTab({
						url: 'pages/msg/msg'
					})
					break;
				case 4:
					uni.switchTab({
						url: '/pages/my/index'
					})
					break;
				default:
					break;
			}
		} else {
			if (this.XCXIsSelect == '是') {
				this.releaseFrom('DT')
			} else {
				uni.navigateTo({
					url: '/my/setting/index'
				})
			}
			
		}
	}
</script>

<style lang="scss">
	.item_icon {
		width: 46rpx;
		height: 46rpx;
	}

	.item_icons {
		width: 65rpx;
		height: 65rpx;
	}
</style>