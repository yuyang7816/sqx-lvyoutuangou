<template>
	<view>
		<view class="setList flex align-center justify-center">
			<view class="setList-box">
				<view @click="goNav('/settingViews/upPwd')" class="setList-box-item flex align-center justify-between">
					修改密码
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/settingViews/logOff')" class="setList-box-item flex align-center justify-between">
					注销账户
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/settingViews/about?type=187')" class="setList-box-item flex align-center justify-between">
					关于我们
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/settingViews/userAgreement')" class="setList-box-item flex align-center justify-between">
					用户服务协议
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/settingViews/privacyPolicy')" class="setList-box-item flex align-center justify-between">
					隐私政策
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/settingViews/cancelAgreement')"
					class="setList-box-item flex align-center justify-between">
					用户注销协议
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/settingViews/vipAgreement')" class="setList-box-item flex align-center justify-between"
					style="border: 0;">
					会员开通协议
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
			</view>
		</view>
		<view class="outLoginBtn flex align-center justify-center">
			<view class="outLoginBtn-box flex align-center justify-center" @click="outLogin">
				退出登录
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref
	} from 'vue';
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//退出登录
	const outLogin = () => {
		uni.showModal({
			title: '提示',
			content: '确认退出登录吗？',
			complete(ret) {
				if (ret.confirm) {
					uni.removeStorageSync('token');
					uni.removeStorageSync('userId');
					uni.removeStorageSync('inviterCode');
					uni.removeStorageSync('myInvitationCode');
					uni.navigateBack()
				}
			}
		})
	};
</script>

<style lang="scss">
	.setList {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.setList-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 0 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
			font-size: 28rpx;
			color: #333333;
		}

		.setList-box-item {
			border-bottom: 1px solid #f5f5f5;
			padding: 30rpx 0rpx;
			// margin: 40rpx 0;
		}
	}

	.outLoginBtn {
		width: 100%;
		height: auto;
		margin-top: 60rpx;

		.outLoginBtn-box {
			width: 686rpx;
			height: 88rpx;
			border-radius: 44rpx;
			background-color: #4BB6FF;
			font-size: 28rpx;
			font-weight: bold;
			color: #ffffff;
		}
	}
</style>