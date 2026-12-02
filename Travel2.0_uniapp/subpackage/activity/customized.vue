<template>
	<view class="">
		<!-- #ifndef H5 -->
		<up-navbar title="团队定制" leftIconColor="#FFFFFF" :autoBack="true" :bgColor="bgColor"></up-navbar>
		<!-- #endif -->
		<image src="https://tu.mianyazuju.com/2026/01/05/1b502387-747b-41c7-abab-c798599418d7.png" mode="" class="backimg">
		</image>
		<view class="viptop">
			<view style="margin-left: 40rpx;">
				<view class="f32">方式一：添加策划师企业微信</view>
			</view>
			<view class="phone-box">
				<view class="flex align-center">
					<image src="../../static/logo.png" mode=""
						style="border-radius: 50%;width: 80rpx;height: 80rpx;display: block;margin-right: 20rpx;margin-left: 40rpx;">
					</image>
					<view class="">
						<view class="f28">旅行策划师</view>
						<view class="f24 c99">旅行策划师</view>
					</view>
				</view>
				<view class="btnjq" @click="selectKeFu">添加</view>
			</view>
			<view style="margin: 40rpx 0 20rpx 40rpx;">
				<view class="f32">方式二：提交需求，专属策划师与您联系</view>
			</view>
			<view class="signinbox_">
				<view class="inputCan">
					<view class="">姓名</view>
					<input type="text" placeholder="请输入姓名" v-model="username" />
				</view>
				<view class="rwlist_line"></view>
				<view class="inputCan">
					<view class="">联系电话</view>
					<input type="number" placeholder="请输入你的联系方式" v-model="phone" maxlength="11" />
				</view>
				<view class="rwlist_line"></view>
				<view class="inputCan">
					<view class="">人数</view>
					<input type="text" placeholder="请输入人数" v-model="num" />
				</view>
				<view class="rwlist_line"></view>
				<view class="inputCan">
					<view class="">出行日期</view>
					<view style="color: gray;font-size: 26rpx;" @click="showDate = true" v-if="!startTime&&!endTime">请选择开始时间至结束时间
					</view>
					<view style="color: gray;font-size: 26rpx;" v-else>{{startTime}} 至 {{endTime}}</view>
				</view>
			</view>
			<view class="signinbox_" style="margin-top: 20rpx;">
				<view style="margin-left: 30rpx;">
					<view class="f32">目的地需求</view>
				</view>
				<up-textarea v-model="content" height="100" placeholder="可以简单描述一下你意向的目的地和需求" autoHeight
					class="textarea"></up-textarea>
			</view>
			<view class="confirmBtn" @click="saveDemand">立即提交</view>
		</view>

		<up-modal :show="show" title="策划师微信" :showConfirmButton="false" :closeOnClickOverlay="true" @close="show = false">
			<view class="slot-content">
				<image :src="kefuImg" mode=""></image>
			</view>
		</up-modal>
		<up-calendar :show="showDate" @close="dateclose" mode="range" @confirm="confirm"></up-calendar>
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
		onReachBottom,
		onReady,
		onPageScroll
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js';
	const {
		proxy
	} = getCurrentInstance();
	const bgColor = ref('transparent');
	const kefuImg = ref('');
	const show = ref(false);
	const showDate = ref(false);
	// 姓名     
	const username = ref('');
	//联系电话
	const phone = ref('');
	//人数
	const num = ref('');
	//开始时间
	const startTime = ref('');
	//结束时间
	const endTime = ref('');
	//目的地需求
	const content = ref('');


	// 提交需求
	const saveDemand = () => {
		if (!username.value) {
			uni.showToast({
				title: '请输入姓名',
				icon: 'none'
			})
			return
		}
		if (!phone.value) {
			uni.showToast({
				title: '请输入你的联系方式',
				icon: 'none'
			})
			return
		}
		if (phone.value.length != 11) {
			uni.showToast({
				title: '请输入正确的的联系方式',
				icon: 'none'
			})
			return
		}
		if (!num.value || num.value <= 0) {
			uni.showToast({
				title: '请输入人数',
				icon: 'none'
			})
			return
		}
		if (!startTime.value || !endTime.value) {
			uni.showToast({
				title: '请选择开始时间或结束时间',
				icon: 'none'
			})
			return
		}
		if (!content.value) {
			uni.showToast({
				title: '请描述一下你意向的目的地和需求',
				icon: 'none'
			})
			return
		}
		let data = {
			userId: uni.getStorageSync('userId'),
			username: username.value,
			phone: phone.value,
			num: num.value,
			startTime: startTime.value + ' 00:00:00',
			endTime: endTime.value + ' 00:00:00',
			content: content.value
		}
		proxy.$http.postJson('/app/travelDemand/save', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '提交成功,请耐心等待专属策划师与您联系',
					duration: 2000,
					icon: 'none'
				})
				setTimeout(() => {
					uni.navigateBack()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					duration: 2000,
					icon: 'none'
				})
			}
		})
	};
	const selectKeFu = () => {
		let SelKeFu = uni.getStorageSync('SelKeFu')
		if (SelKeFu + '' == '1') { //手机号
			uni.makePhoneCall({
				phoneNumber: uni.getStorageSync('kefuPhone')
			});
		} else if (SelKeFu + '' == '2') { //企业微信
			// #ifdef MP-WEIXIN
			wx.openCustomerServiceChat({
				extInfo: {
					url: uni.getStorageSync('kefu')
				},
				corpId: uni.getStorageSync('kefuAppId'),
				success(res) {}
			})
			// #endif
			// #ifdef H5
			window.location.href = uni.getStorageSync('kefu')
			// #endif
			// #ifdef APP
			let kefu = uni.getStorageSync('kefu')
			console.log(kefu)
			plus.runtime.openURL(kefu, function(res) {});
			// #endif
		} else { //客服二维码页面
			// uni.navigateTo({
			// 	url: '/settingViews/kefu'
			// })
			show.value = true
		}
	};
	const dateclose = () => { //关闭日期弹框
		showDate.value = false
	};
	const confirm = (e) => {
		console.log(e, "eeeeeeeeeeeee")
		const today = new Date();
		const todayStr = today.toISOString().split('T')[0];
		if (todayStr == e[0]) {
			uni.showToast({
				title: '开始时间不能选择当天,请重新选择',
				icon: 'none'
			})
			return
		} else {
			startTime.value = e[0]
			endTime.value = e[e.length - 1]
		}

		showDate.value = false
	};
	onLoad(option => {
		if (uni.getStorageSync('token')) {}
		//企业微信客服appid
		proxy.$http.get('/app/common/type/439').then(res => {
			if (res.code == 0 && res.data.value) {
				kefuImg.value = res.data.value
			}
		})
	});
	onShow(() => {});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
	onPageScroll((e) => {});
</script>

<style lang="scss" scoped>
	page {
		background-color: #D2ECFF;
	}

	.confirmBtn {
		background-color: #4CB6FF;
		width: calc(100% - 120rpx);
		height: 100rpx;
		margin: auto;
		font-size: 32rpx;
		color: #FFFFFF;
		border-radius: 50rpx;
		text-align: center;
		line-height: 100rpx;
		// position: ;
		margin-top: 100rpx;
	}

	:deep().u-textarea {
		width: calc(100% - 70rpx);
		margin: auto;
		// margin-top: 10rpx;
		border: none;
		font-size: 26rpx !important;
	}

	.inputCan {
		width: calc(100% - 60rpx);
		margin: auto;
		display: flex;
		justify-content: space-between;

		view {
			color: #333333;
			font-size: 32rpx;
		}

		input {
			text-align: right;
			font-size: 26rpx;
			color: #999999;
		}
	}

	.btnjq {
		color: #37CC64;
		border: 1rpx #37CC64 solid;
		width: 160rpx;
		height: 72rpx;
		border-radius: 36rpx;
		font-size: 28rpx;
		text-align: center;
		line-height: 72rpx;
		margin-right: 20rpx;
	}

	.phone-box {
		width: calc(100% - 60rpx);
		margin: 19rpx 0;
		background-color: #FFFFFF;
		padding: 25rpx 0;
		display: flex;
		align-items: center;
		justify-content: space-between;
		border-radius: 24rpx;
		margin: auto;
		margin-top: 30rpx;
	}

	.yqBtn {
		border: solid 1rpx #FF124E;
		color: #FF124E;
		padding: 0 25rpx;
		border-radius: 30rpx;
		line-height: 60rpx;
		font-size: 24rpx;
		font-weight: bold;
	}

	.rwlist {
		width: calc(100% - 60rpx);
		margin: auto;
		margin-bottom: 70rpx;
	}

	.rwlist_line {
		border-top: 1px solid #F2F2F2;
		width: calc(100% - 60rpx);
		margin: 40rpx auto;
		// margin-top: 30rpx;
		// margin-top: 30rpx;
		// padding-bottom: 37rpx;
		// padding: 20rpx 0 37rpx 0;
	}

	.rwlist:last-child {
		margin-bottom: 0rpx !important;
	}

	.signinbtn {
		width: 540rpx;
		height: 80rpx;
		background: linear-gradient(90deg, #FF124E 27%, #FF6470 100%);
		border-radius: 40rpx;
		text-align: center;
		line-height: 80rpx;
		color: #FFFFFF;
		margin: auto;
		font-size: 26rpx;
		margin-top: 20rpx;
	}

	.item_date_after {}

	.list-item_after {
		background: #FEE9EE;
		text-align: center;
		height: 98rpx;
		border-radius: 12rpx;
		padding-bottom: 10rpx;

		view {
			padding-top: 19rpx;
			padding-bottom: 10rpx;
			color: #FF124E !important;
			text-align: center;
		}
	}

	.list-item_date {
		background: linear-gradient(180deg, #FF124E 27%, #FF6470 100%);
		text-align: center;
		height: 98rpx;
		border-radius: 12rpx;
		padding-bottom: 10rpx;

		view {
			padding-top: 19rpx;
			padding-bottom: 10rpx;
			text-align: center;
		}
	}

	.item_date_after,
	.item_date {
		width: calc((100%/7) - 10rpx);
		border-radius: 12rpx;
	}

	.list-item {
		width: calc((100%/7) - 10rpx);
		border-radius: 12rpx;
		opacity: 0.5;
	}

	.list-item_ {
		background: linear-gradient(180deg, #FF124E 27%, #FF6470 100%);
		text-align: center;
		height: 98rpx;
		border-radius: 12rpx;
		padding-bottom: 10rpx;

		view {
			padding-top: 19rpx;
			padding-bottom: 10rpx;
			text-align: center;
		}
	}

	.qiand {
		width: calc(100% - 80rpx);
		border-radius: 24rpx;
		margin: auto;
		margin-top: 20rpx;
		background-color: #FFFFFF;
		padding-top: 20rpx;
		padding: 25rpx 20rpx 25rpx 20rpx;
	}

	.signinlist {
		display: flex;
		justify-content: space-between;
	}

	.signinTitle {
		padding-left: 30rpx;
	}

	.signinbox_ {
		border-radius: 32rpx;
		background: #FFFFFF;
		box-shadow: 0rpx 5rpx 1rpx 0rpx #FEFFFF;
		width: calc(100% - 60rpx);
		padding: 40rpx 0;
		margin: auto;
	}

	.signinbox {
		border-radius: 32rpx;
		background: linear-gradient(90deg, #FFF2F1 0%, #FFF9E6 100%);
		box-shadow: 0rpx 5rpx 1rpx 0rpx #FEFFFF;
		width: calc(100% - 60rpx);
		padding: 40rpx 0;
		margin: auto;
		margin-top: 50rpx;
	}

	.viptop {
		position: relative;
		top: 104rpx;
		/* #ifdef MP-WEIXIN */
		top: 225rpx;
		/* #endif */
		/* #ifdef APP */
		padding-top: 100rpx;
		/* #endif */
		// left: 54rpx;
		padding-bottom: 100rpx;
	}

	.backimg {
		width: 100%;
		position: fixed;
		height: 529rpx;
	}

	.u-navbar {
		position: absolute;
		top: 0;
		left: 0;
		width: 100%;
		// z-index: 0;
		/* 确保 navbar 在下层 */
	}

	:deep().u-navbar__content {
		background-color: transparent !important;
	}

	:deep().u-navbar__content__title {
		color: #FFFFFF !important;
	}
</style>