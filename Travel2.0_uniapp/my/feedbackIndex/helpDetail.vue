<template>
	<view>
		<!-- <u-navbar back-text="返回"></u-navbar> -->
		<!-- <view class="helpTitle">{{ resultData.title }}</view> -->
		<view class="helpCon" v-html="resultData.content"></view>

	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();

	const helpWordId = ref('');
	const resultData = reactive({});
	const content = ref('');
	onLoad(option => {
		helpWordId.value = option.helpWordId
		uni.setNavigationBarTitle({
			title: option.title
		});
		if (helpWordId.value) {
			getContent()
		}
	})
	const getContent = () => {
		proxy.$http.postJson('/app/help/article/info', {
			id: helpWordId.value
		}).then(res => {
			if (res.code == 0) {
				Object.assign(resultData, res.data)
				// resultData.splice(0, resultData.length, ...res.data)
				// content.value = res.data.content.replace("img", 'img style="width:100%;height:auto"');
				content.value = res.data.content
			}
		})
	}
</script>

<style>
	page {
		background-color: #FFFFFF;
	}

	.helpTitle {
		font-size: 40rpx;
		font-weight: bold;
		margin: 50rpx 30rpx 30rpx;
		color: #000;
	}

	.helpCon {
		font-size: 30rpx;
		margin: 30rpx 30rpx 50rpx;
		color: #000;
		line-height: 2em;
	}
</style>