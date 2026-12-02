<template>
	<view>
		<!-- #ifndef H5 -->
		<up-navbar title="我的" leftIcon="" :bgColor="bgColor"></up-navbar>
		<!-- #endif -->
		<view class="userInfo">
			<view class="phone-box">
				<view class="flex align-center" style="width: 100%;">
					<view style="border-radius: 50%;width: 143rpx;height: 143rpx;overflow: hidden;" v-if="token"
						@click="goUserInfo">
						<image :src="userInfo.avatar?userInfo.avatar:'/static/logo.png'" mode=""
							style="width: 100.5%;height: 100%;"></image>
					</view>
					<view style="border-radius: 50%;width: 143rpx;height: 143rpx;overflow: hidden;" v-else>
						<image src="/static/logo.png" mode="" style="width: 100.5%;height: 100%;"></image>
					</view>
					<view class="margin-left-sm" style="width: calc(100% - 160rpx);">
						<view class="f36 text-bold" v-if="token">
							{{userInfo.userName?userInfo.userName:hideMiddleDigits(userInfo.phone)}}
						</view>
						<view class="f36 text-bold" v-else @click="routeGoLogin">登录</view>
						<view class="flex align-center justify-between">
							<view class="c99 f22 id" v-if="token">ID:{{userInfo.invitationCode}}</view>
							<view class="flex align-center" @click="goUserInfo" style="margin-left: auto;">
								<view class="f24 c99">个人主页</view>
								<image src="/static/image/my/right.png" mode="" style="width: 10rpx;height: 15rpx;margin-left: 10rpx;">
								</image>
							</view>
						</view>
						<view class="flex" style="align-items: baseline;">
							<view class="" @click="routeGo('/my/followfanssc/follow')">
								<text class="f24 ">关注</text><text class="f28 text-bold"
									style="margin-left: 4rpx;">{{formatNumber(userDataInfo.followNum) || '0'}}</text>
							</view>
							<view style="border: 1rpx solid #C9C9C9;height: 16rpx;margin: 0 15rpx;"></view>
							<view class="" @click="routeGo('/my/followfanssc/fans')">
								<text class="f24 ">粉丝</text><text class="f28 text-bold"
									style="margin-left: 4rpx;">{{formatNumber(userDataInfo.fansNum) || '0'}}</text>
							</view>
							<view style="border: 1rpx solid #C9C9C9;height: 16rpx;margin: 0 15rpx;"></view>
							<view class="" @click="routeGo('/my/followfanssc/collect')">
								<text class="f24 ">收藏</text><text class="f28 text-bold"
									style="margin-left: 4rpx;">{{formatNumber(userDataInfo.collectNum) || '0'}}</text>
							</view>
							<view style="border: 1rpx solid #C9C9C9;height: 16rpx;margin: 0 15rpx;"></view>
							<view class="" @click="routeGo('/my/followfanssc/myDestination')">
								<text class="f24 ">动态</text><text class="f28 text-bold"
									style="margin-left: 4rpx;">{{formatNumber(userDataInfo.talkNum) || '0'}}</text>
							</view>
						</view>
					</view>
				</view>
			</view>
			<view class="vipImage" @click="routeGo('/my/vip/index')">
				<image src="https://tu.mianyazuju.com/2026/01/05/09a7ac61-3817-4ad1-b9ba-2119cffeaa0f.png" mode=""></image>
				<view class="viptext" v-if="userInfo.isVip == 0||Object.keys(userInfo).length == 0">
					<view class="text1">会员中心未开启</view>
					<view class="text2">开启会员中心，获取会员权益</view>
				</view>
				<view class="viptext" v-if="userInfo.isVip == 1">
					<view class="text1">会员中心已开启</view>
					<view class="text2">会员到期时间:{{userInfo.vipEndTime.slice(0,10)}}</view>
				</view>
			</view>
			<view class="moneyOrder">
				<view class="flex"
					style="align-items: baseline;padding:30rpx 0;width: calc(100% - 60rpx);justify-content: center;margin: auto;">
					<view class="" @click="routeGo('/my/ticket/ticket')">
						<text class="f24 c33">优惠券</text><text class="f32 text-bold"
							style="margin-left: 9rpx;">{{userDataInfo.couponNum || '0'}}</text>
					</view>
					<view style="border: .5rpx solid #E6E6E6;height: 16rpx;margin: 0 30rpx;"></view>
					<view class="" @click="routeGo('/my/wallet/mywallet')">
						<text class="f24 c33">钱包</text><text class="f24 text-bold">￥</text><text class="f32 text-bold"
							style="margin-left: 9rpx;">{{formatNumber(userDataInfo.amount) || '0'}}</text>
					</view>
					<view style="border: .5rpx solid #E6E6E6;height: 16rpx;margin: 0 30rpx;"></view>
					<view class="" @click="routeGo('/subpackage/signin/index')">
						<text class="f24 c33">签到积分</text><text class="f32 text-bold"
							style="margin-left: 9rpx;">{{userDataInfo.points || '0'}}</text>
					</view>
				</view>
				<view class="flex order">
					<view class="orderxg" @click="routeGo('/subpackage/order/index?currentIndex=1')">
						<image src="/static/image/my/dfk.png" mode="" style="width: 56rpx;height: 56rpx;"></image>
						<view class="f24 c66">待付款</view>
					</view>
					<view class="orderxg" @click="routeGo('/subpackage/order/index?currentIndex=2')">
						<image src="/static/image/my/dfh.png" mode="" style="width: 56rpx;height: 56rpx;"></image>
						<view class="f24 c66">待出行</view>
					</view>
					<view class="orderxg" @click="routeGo('/subpackage/order/index?currentIndex=3')">
						<image src="/static/image/my/dpj.png" mode="" style="width: 56rpx;height: 56rpx;"></image>
						<view class="f24 c66">待评价</view>
					</view>
					<view class="orderxg" @click="routeGo('/subpackage/order/index?currentIndex=4')">
						<image src="/static/image/my/sh.png" mode="" style="width: 56rpx;height: 56rpx;"></image>
						<view class="f24 c66">退款售后</view>
					</view>
					<view class="orderxg" @click="routeGo('/subpackage/order/index')">
						<image src="/static/image/my/dd.png" mode="" style="width: 56rpx;height: 56rpx;"></image>
						<view class="f24 c66">全部订单</view>
					</view>
				</view>
			</view>

			<view class="grid2" v-if="isShowRz == '是'">
				<view class="grid_item" @click="routeGo('/subpackage/shop/index')">
					<view class="grid_item_text">
						<view class="f32">好物馆</view>
						<view class="f22 c99 margin-top-xs">购买周边好物</view>
					</view>
					<image src="/static/image/my/hwg.png" mode=""></image>
				</view>
				<view class="grid_item" @click="goFirmOrRz">
					<view class="grid_item_text">
						<view class="f32">企业中心</view>
						<view class="f22 c99 margin-top-xs">制定专属旅游方案</view>
					</view>
					<image src="/static/image/my/qy.png" mode=""></image>
				</view>
			</view>
			<view v-if="isShowRz == '否'" @click="routeGo('/subpackage/shop/index')"
				style="width: calc(100% - 60rpx);margin: 25rpx auto;height: 160rpx;border-radius: 25rpx;">
				<image src="https://tu.mianyazuju.com/2025/12/29/24112e21-8dd4-42f9-a31b-c1db5e59e198.png" mode="aspectFill"
					style="width: 100%;height: 100%;border-radius: 25rpx;"></image>
			</view>
			<view class="moneyOrder setting_">
				<view class="setting" @click="routeGo('/subpackage/activity/customized')">
					<image src="../../static/image/my/dz.png" mode=""
						style="width: 46rpx;height: 46rpx;margin: auto;display: block;"></image>
					<view class="f24 c33 text-center">团队定制</view>
				</view>
				<view class="setting" @click="routeGo('/pages/my/invitationUser')">
					<image src="../../static/image/my/yq.png" mode=""
						style="width: 46rpx;height: 46rpx;margin: auto;display: block;"></image>
					<view class="f24 c33 text-center">邀请好友</view>
				</view>
				<view class="setting" @click="selectKeFu">
					<image src="../../static/image/my/kf.png" mode=""
						style="width: 46rpx;height: 46rpx;margin: auto;display: block;"></image>
					<view class="f24 c33 text-center">联系客服</view>
				</view>
				<view class="setting" @click="routeGo('/my/msg/index')">
					<image src="../../static/image/my/xx.png" mode=""
						style="width: 46rpx;height: 46rpx;margin: auto;display: block;"></image>
					<view class="f24 c33 text-center">消息中心</view>
				</view>
				<view class="setting" @click="routeGo('/my/team/team')">
					<image src="../../static/image/my/td.png" mode=""
						style="width: 46rpx;height: 46rpx;margin: auto;display:block;"></image>
					<view class="f24 c33 text-center">我的团队</view>
				</view>
				<view class="setting" @click="routeGo('/my/feedbackIndex/feedbackIndex')">
					<image src="../../static/image/my/bzzx.png" mode=""
						style="width: 46rpx;height: 46rpx;margin: auto;display: block;"></image>
					<view class="f24 c33 text-center">帮助中心</view>
				</view>
				<view class="setting" @click="routeGo('/my/feedback/index')">
					<image src="/static/image/my/wdpj.png" mode="" style="width: 46rpx;height: 46rpx;margin: auto;display:block;">
					</image>
					<view class="f24 c33 text-center">意见反馈</view>
				</view>
				<view class="setting" @click="routeGo('/settingViews/setting')">
					<image src="../../static/image/my/sz.png" mode=""
						style="width: 46rpx;height: 46rpx;margin: auto;display:block;"></image>
					<view class="f24 c33 text-center">设置中心</view>
				</view>
			</view>
		</view>
		<view style="height: 400rpx;"></view>
		<!-- <up-modal :show="showQrcode" @confirm="confirmQrcode" ref="uModal" :asyncClose="true" title="请添加企业群聊二维码">
			<view class="slot-content">
				<image src="/static/image/mdd/addphone.png" mode="" style="width: 200rpx;height: 200rpx;" v-if="!firmQrCode"
					@click="upImg">
				</image>
				<image :src="firmQrCode" mode="aspectFill" style="width: 200rpx;height: 200rpx;" v-if="firmQrCode"
					@click="upImg">
				</image>
			</view>
		</up-modal> -->
		<TabTar :index="4"></TabTar>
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
	import TabTar from '@/components/tabTar.vue'
	const {
		proxy
	} = getCurrentInstance();
	import config from '@/common/config.js'
	const bgColor = ref('transparent');
	const token = ref('');
	const userInfo = reactive({});
	const showQrcode = ref(false);
	// 用户数据统计
	const userDataInfo = reactive({});
	// 获取用户数据统计
	const indexData = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/user/indexData', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				Object.assign(userDataInfo, res.data)
			} else {}
		})
	};
	// 获取用户信息
	const getUserInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/user/getUserInfoById', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				Object.assign(userInfo, res.data)
				indexData()
			} else {
				Object.assign(userInfo, {})
			}
		})
	};
	const goUserInfo = () => {
		if (uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/my/userInfo'
			})
		} else {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}
	};
	// 未登录跳转登录
	const routeGoLogin = (url) => {
		uni.navigateTo({
			url: '/pages/public/login'
		})
	};
	// 正常页面跳转
	const routeGo = (url) => {
		if (uni.getStorageSync('token')) {
			uni.navigateTo({
				url: url
			})
		} else {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}
	};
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
	// 判断数字超出四位超出只展示第一位和最后一位
	const formatNumber = (numStr) => {
		// 确保输入是字符串
		if (typeof numStr !== 'string') {
			if (numStr == null) return ''; // 处理 null/undefined
			numStr = String(numStr);
		}

		if (!numStr) return '';

		const dotIndex = numStr.indexOf('.');
		if (dotIndex === -1) {
			// 没有小数点：判断整个字符串
			if (numStr.length > 4) {
				return numStr[0] + '**' + numStr[numStr.length - 1];
			} else {
				return numStr;
			}
		} else {
			// 有小数点：只处理小数点前的部分
			const integerPart = numStr.slice(0, dotIndex);
			const decimalPart = numStr.slice(dotIndex); // 包含 '.'

			if (integerPart.length > 4) {
				const maskedInteger = integerPart[0] + '**' + integerPart[integerPart.length - 1];
				return maskedInteger + decimalPart;
			} else {
				return numStr; // 整数部分 ≤4 位，不脱敏
			}
		}
	};
	const firmQrCode = ref('');
	// 企业入驻审核状态
	const firmStatus = ref('');
	const firmId = ref('');
	//获取用户入驻企业状态
	const getUserfirm = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/firm/getInfoByUserId', data).then(res => {
			if (res.code == 0) {
				// 企业状态:1正常 2禁用3待审核
				console.log(typeof res.data)
				if (res.data && res.data.status) {
					firmStatus.value = res.data.status
					firmId.value = res.data.firmId
					uni.setStorageSync('firmId', firmId.value)
				} else {
					firmStatus.value = 0
				}
			}
		})
	};

	// 判断审核状态跳转
	const goFirmOrRz = () => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		// uni.navigateTo({
		// 	url: '/subpackage/business/businessCenter'
		// })
		// return
		console.log(firmStatus.value, "firmStatus")
		if (firmStatus.value == 0) {
			uni.showModal({
				title: '提示',
				content: '您还没有申请入驻企业，请申请后再来',
				confirmText: '去申请',
				success: function(res) {
					if (res.confirm) {
						uni.navigateTo({
							url: '/my/apply/index'
						})
					}
				}
			});
		} else if (firmStatus.value == 3) {
			uni.showModal({
				title: '提示',
				content: '您的申请正在审核中...',
				confirmText: '查看',
				success: function(res) {
					if (res.confirm) {
						uni.navigateTo({
							url: '/my/apply/index'
						})
					}
				}
			});
		} else if (firmStatus.value == 2) {
			uni.showModal({
				title: '提示',
				content: '您的申请未通过，请按要求修改并重新提交审核',
				confirmText: '查看',
				success: function(res) {
					if (res.confirm) {
						uni.navigateTo({
							url: '/my/apply/index'
						})
					}
				}
			});
		} else if (firmStatus.value == 1) {
			uni.navigateTo({
				url: '/subpackage/business/businessCenter'
			})
		}
	};
	const selectKeFu = () => {
		if (!uni.getStorageSync('userId')) return uni.navigateTo({
			url: '/pages/public/login'
		})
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
			uni.navigateTo({
				url: '/settingViews/kefu'
			})
		}
	};
	const isShowRz = ref('否');
	onLoad(option => {
		//用户端是否展示企业入驻
		proxy.$http.get('/app/common/type/451').then(res => {
			if (res.code == 0 && res.data.value) {
				isShowRz.value = res.data.value
			}
		})
	});
	onShow(() => {
		uni.hideTabBar()
		token.value = uni.getStorageSync('token')
		if (uni.getStorageSync('token')) {
			getUserInfo()
			getUserfirm()
		} else {
			// 清空对象重置数据
			Object.keys(userInfo).forEach(key => {
				delete userInfo[key]
			})
			Object.keys(userDataInfo).forEach(key => {
				delete userDataInfo[key]
			})
		}
	});
	// 提交企业群聊二维码
	const confirmQrcode = () => {
		let data = {
			firmId: firmId.value,
			qrcode: firmQrCode.value
		};
		proxy.$http.postJson('/app/firm/updateQrcode', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '添加成功'
				})
				setTimeout(() => {
					getUserfirm()
					showQrcode.value = false
				}, 500)
			} else {
				uni.showToast({
					title: '添加失败',
					icon: 'none'
				})
			}
		})
	};
	const upImg = (type) => {
		uni.chooseImage({
			count: 1,
			success(ret) {
				uni.showLoading({
					title: '上传中...'
				});
				uni.uploadFile({
					// url: 'https://peizhen.xianmaxiong.com/sqx_fast/alioss/upload', //真实的接口地址
					url: config.UPLOAD + '/file/upload',
					filePath: ret.tempFilePaths[0],
					header: {
						token: uni.getStorageSync('token')
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data);
						console.log(url)
						if (url.code == 0) {
							firmQrCode.value = url.data.path
						} else {
							uni.showToast({
								title: url.msg,
								icon: 'none'
							})
						}
						uni.hideLoading();
					},
					fail() {
						uni.hideLoading()
						uni.showToast({
							title: '上传失败，请重试',
							icon: 'none'
						})
					}
				});
			},
			fail() {
				uni.showToast({
					title: '上传失败，请重试',
					icon: 'none'
				})
			}
		})
	};
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>

<style lang="scss" scoped>
	page {
		background: #F2F2F2;
		min-height: 100vh;
	}

	.setting_ {
		display: flex;
		flex-wrap: wrap;
		padding-top: 50rpx;
	}

	.setting {
		width: calc(100%/4);
		margin-bottom: 50rpx;

		view {
			margin-top: 15rpx;
		}
	}

	.grid2 {
		width: calc(100% - 60rpx);
		margin: 25rpx auto;
		display: flex;
		justify-content: space-between;
	}

	.grid_item_text {
		margin-left: 30rpx;
	}

	.grid_item {
		display: flex;
		align-items: center;
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc((100% / 2) - 10rpx);
		padding: 20rpx 0;

		image {
			width: 119rpx;
			height: 123rpx;
			display: block;
			margin-left: auto;
		}
	}

	.order {
		width: calc(100% - 10rpx);
		border-top: solid .5rpx #E6E6E6;
		justify-content: space-between;
		margin: auto;
		padding-top: 23rpx;
		padding-bottom: 40rpx;
	}

	.orderxg {
		width: calc(100%/5);
		text-align: center;

		image {
			margin: auto;
			display: block;
		}
	}

	.moneyOrder {
		width: calc(100% - 60rpx);
		margin: auto;
		margin-top: 20rpx;
		border-radius: 24rpx;
		background-color: #FFFFFF;
	}

	.viptext {
		position: absolute;
		top: 30rpx;
		left: 38rpx;

		.text2 {
			color: #7694b5;
			font-size: 24rpx;
			margin-top: 15rpx;
		}

		.text1 {
			color: #2d7c9d;
			font-weight: bold;
			font-size: 38rpx;
		}
	}

	.vipImage {
		width: calc(100% - 60rpx);
		margin: auto;
		height: 161rpx;
		margin-top: 15rpx;
		position: relative;

		image {
			width: 100%;
			height: 100%;
		}
	}

	.id {
		width: max-content;
		background-color: #DCF1F2;
		border-radius: 8rpx;
		padding: 3rpx 16rpx;
		text-align-last: justify;
		text-align-last: justify;
		margin: 10rpx 0;
	}

	.userInfo {
		background: linear-gradient(90deg, #E3F4FE 0%, #F1F8FF 54%, #FFF9E1 100%);
		width: 100%;
		height: 416rpx;
		/* #ifndef H5 */
		padding-top: 150rpx;
		/* #endif */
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

	.phone-box {
		padding: 20rpx 20rpx;
		padding-top: 60rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
	}
</style>