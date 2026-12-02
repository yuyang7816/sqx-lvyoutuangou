<template>
	<view class="container">
		<!-- 自定义顶部导航栏 -->
		<up-navbar title="登录" :placeholder="true" :bgColor="bgColor" leftIconColor="#FFFFFF" :autoBack="true"
			:titleStyle="{color:'#FFFFFF'}">
		</up-navbar>

		<view class="bgBot">
			<image src="https://mydz.xianmxkj.com/travel/loginbg.png" style="width: 100%;height: 100vh;"></image>
		</view>
		<!-- 小程序登录 -->
		<!-- #ifdef MP-WEIXIN -->
		<view class="wrapper" style="top: 15%;">
			<image style="width: 393rpx;height: 106rpx;margin-top: 280rpx;border-radius:20rpx"
				src="https://mydz.xianmxkj.com/travel/mylogin.png" mode="widthFix"></image>
			<view style="font-size: 28rpx;margin-top: 30rpx;" v-html="title"></view>


			<view style="width: calc(100% - 60rpx);margin:60rpx auto;">
				<button v-show="weixinPhone" style="background: #4CB6FF;color: #FFFFFF;" class="bottom"
					open-type="getPhoneNumber" @getphonenumber="getPhoneNumber">
					授权手机号
				</button>
				<button v-show="!weixinPhone" style="background: #4CB6FF;color: #FFFFFF;" class='bottom'
					bindtap="getUserProfile" @tap="wxGetUserInfo">
					授权登录
				</button>
			</view>

			<view class="content f28">
				<view>申请获取以下权限</view>
				<text>获得你的公开信息(昵称，头像、地区等)</text>
			</view>
			<!-- 协议 -->
			<view class="loginXy flex align-center justify-center">
				<view class="loginXy-box flex align-center justify-center">
					<up-checkbox activeColor="#4CB6FF" shape="circle" label="" name="agree" usedAlone v-model:checked="check">
					</up-checkbox>
					<view @click="check = !check" class="flex align-center">
						登录即代表同意
						<text @click.stop.prevent="goNav('/settingViews/userAgreement')">《用户服务协议》</text>
						及
						<text @click.stop.prevent="goNav('/settingViews/privacyPolicy')">《隐私政策》</text>
					</view>
				</view>
			</view>
		</view>
		<!-- #endif -->
		<!-- #ifndef MP-WEIXIN -->

		<view class="wrapper">
			<image style="width: 393rpx;height: 106rpx;margin-top: 280rpx;border-radius:20rpx"
				src="https://mydz.xianmxkj.com/travel/mylogin.png" mode="widthFix"></image>
			<view style="font-size: 32rpx;margin-top: 30rpx;" v-html="title"></view>

			<!-- #ifdef APP -->
			<button class='confirm-btn' @click="login_phone" v-if="AppPhone">本机号码一键登录</button>

			<button v-if="weixinLogin" class="confirm-btn margin-xxxl" @click="weixinLo">微信登录</button>
			<button v-if="!weixinLogin" class='confirm-btn margin-xxxl' @click="register(1)">账号登录</button>
			<!-- #endif -->

			<!-- #ifndef APP -->
			<button v-if="weixinLogin" class="confirm-btn margin-xxxl" @click="weixinLo">微信登录</button>
			<button v-if="!weixinLogin" class='confirm-btn margin-xxxl' @click="register(1)">账号登录</button>
			<button v-if="!weixinLogin" class="confirm-btn margin-top" @click="register(2)">验证码登录</button>
			<!-- #endif -->

			<!-- 协议 -->
			<view class="loginXy flex align-center justify-center">
				<view class="loginXy-box flex align-center justify-center">
					<up-checkbox activeColor="#4CB6FF" shape="circle" label="" name="agree" usedAlone v-model:checked="check">
					</up-checkbox>
					<view @click="check = !check" class="flex align-center">
						登录即代表同意
						<text @click.stop.prevent="goNav('/settingViews/userAgreement')">《用户服务协议》</text>
						及
						<text @click.stop.prevent="goNav('/settingViews/privacyPolicy')">《隐私政策》</text>
					</view>
				</view>
			</view>
			<view class="text-center margin-top-sm">
				<view style="font-size: 26rpx;">
					<text style="color: #FFFFFF;">没有账号？</text>
					<text style="color: #4CB6FF" @click="goRegister">立即注册</text>
				</view>
			</view>
		</view>
		<!-- #endif -->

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
	const {
		proxy
	} = getCurrentInstance();
	// 跳转注册
	const goRegister = () => {
		uni.navigateTo({
			url: '/pages/public/register'
		});
	};

	// 用户 userId
	const userId = ref('');
	// 顶部导航栏背景色
	const bgColor = ref('transparent');
	// 顶部副标题
	const title = ref('真实有趣的社交新选择');
	//是否选择协议
	const check = ref(false);
	// 账号登录
	const register = (type) => {
		if (!check.value) {
			uni.showToast({
				title: '请阅读并同意《用户服务协议》与《隐私政策》',
				icon: 'none'
			});
			return
		};
		uni.navigateTo({
			url: '/pages/public/loginphone?type=' + type
		});
	};
	const goNav = (url) => {
		uni.navigateTo({
			url
		})
	};

	// 小程序登陆开始
	const weixinPhone = ref(false); //是否获取到微信绑定手机号
	const sessionkey = ref('');
	const sendDataList = reactive({});
	const phoneNum = ref(false);
	const phone = ref('');
	const wxGetUserInfo = (e) => {
		if (!check.value) {
			uni.showToast({
				title: '请阅读并同意《用户服务协议》与《隐私政策》',
				icon: 'none'
			})
			return
		}
		wx.getUserProfile({
			desc: '业务需要',
			success: infoRes => {
				console.log("infoRes.encryptedData__________:" + JSON.stringify(infoRes.userInfo))
				let nickName = infoRes.userInfo.nickName; //昵称
				let avatarUrl = infoRes.userInfo.avatarUrl; //头像
				let sex = infoRes.userInfo.gender; //头像
				try {
					uni.showLoading({
						title: '正在登录中...'
					})
					login(nickName, avatarUrl, sex);
				} catch (e) {}
			}
		})
	}
	//登录
	const flag = ref('');
	const login = (nickName, avatarUrl, sex) => {
		// 1.wx获取登录用户code
		uni.login({
			provider: 'weixin',
			success: function(loginRes) {
				console.log(loginRes, '************')
				let data = {
					code: loginRes.code,
				}
				proxy.$http.get('/app/Login/wxLogin', data).then(res => {
					if (res.code == 0) {
						uni.hideLoading()
						uni.setStorageSync('openId', res.data.open_id)
						uni.setStorageSync('unionId', res.data.unionid)
						sessionkey.value = res.data.session_key;

						let inviterCode = '';
						if (uni.getStorageSync('otherInviterCode')) {
							inviterCode = uni.getStorageSync('otherInviterCode')
						}
						let sendData = {
							openId: uni.getStorageSync('openId'),
							unionId: uni.getStorageSync('unionId'),
							userName: nickName,
							avatar: avatarUrl,
							sex: sex, //性别
							inviterCode: inviterCode, //别人登录进来携带你的邀请码
						};
						Object.assign(sendDataList, sendData);
						flag.value = res.data.isPhone;
						// 第一次登录获取手机号
						console.log(phoneNum.value)
						if (flag.value != '1' && phoneNum) {
							weixinPhone.value = true;
						} else {
							getWeixinInfo(sendData);
						}
					} else {
						uni.showToast({
							icon: 'none',
							title: res.msg,
							duration: 2000
						});
						console.log(res, '失败')
					}
				})

			}
		});
	};
	//小程序微信登录后获取手机号
	const getPhoneNumber = (e) => {
		if (e.detail.errMsg == 'getPhoneNumber:fail user deny') {
			console.log('用户拒绝提供手机号');
		} else {
			console.log('用户同意提供手机号');
			console.log(e)
			setPhoneByInsert(e.detail.code, e.detail.iv);
		}
	};
	//小程序微信登录后获取手机号
	const setPhoneByInsert = (code, iv) => {
		let data = {
			// decryptData: decryptData,
			// key: sessionkey.value,
			// iv: iv
			code: code,
			openId: uni.getStorageSync('openId')
		};

		proxy.$http.getT('/app/auth/getWxUserPhoneNumber', data).then(res => {
			if (res.code == 0) {
				phone.value = res.data.phoneNumber;
				getWeixinInfo(sendDataList);
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				});
			}
		})
	};
	//获取个人信息
	const getWeixinInfo = (sendData) => {
		uni.showLoading({
			title: '登录中...'
		});
		let postData = {
			openId: sendData.openId, //小程序openId
			// unionId: sendData.unionId, //unionId
			userName: sendData.userName, //微信名称
			avatar: sendData.avatar, //头像
			phone: phone.value,
			superiorInvitationCode: sendData.inviterCode //邀请人邀请码
		};
		proxy.$http.postJson('/app/auth/wxJsRegister', postData).then(res => {
			uni.hideLoading();
			if (res.code == 0) {
				uni.setStorageSync('openId', res.data.user.openId)
				uni.setStorageSync('token', res.data.token);
				uni.setStorageSync('userId', res.data.user.userId);
				uni.setStorageSync('phone', res.data.user.phone);
				uni.setStorageSync('userName', res.data.user.userName);
				uni.setStorageSync('myInvitationCode', res.data.user.invitationCode);
				uni.setStorageSync('avatar', res.data.user.avatar ? res.data.user.avatar : '/static/logo.png');
				uni.showToast({
					title: '登录成功'
				})
				setTimeout(() => {
					uni.switchTab({
						url: '/pages/my/index'
					})
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 小程序登录结束
	onLoad(option => {
		userId.value = uni.getStorageSync('userId')
		// 小程序登录是否获取手机号
		proxy.$http.getT('/app/common/type/437').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.value && res.data.value == '是') {
					phoneNum.value = true;
				}
			}
		});
	});
	onShow(() => {

	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>

<style lang="scss">
	.container {
		padding-bottom: 0;
		padding-bottom: constant(safe-area-inset-bottom);
		/* 兼容 IOS<11.2 */
		padding-bottom: env(safe-area-inset-bottom);
		/* 兼容 IOS>=11.2 */
		background: transparent;
		position: relative;
		width: 100%;
		height: 100vh;
		overflow: hidden;
		color: #FFF;

		.bgBot {
			width: 100%;
			position: fixed;
			top: 0;
			left: 0;
			right: 0;
			z-index: 9;
		}

		// 小程序
		.mp_wxBox {
			position: absolute;
			top: 0;
			left: 0;
			right: 0;
			z-index: 90;
			padding-bottom: 20px;
			text-align: center;

			.headers {
				margin: 35% auto 20rpx;
				text-align: center;
				border-radius: 60rpx;
				width: 650rpx;
				height: 106rpx;

				image {
					width: 393rpx;
					height: 116rpx;
				}
			}

			.content {
				font-size: 32rpx;
				text-align: center;
				letter-spacing: 2px;
				margin-top: 20rpx;
			}

			text {
				display: block;
				color: #FFFFFF;

			}

			.bottom {
				line-height: 100rpx;
				border-radius: 80rpx;
				margin: 260px 50rpx 30rpx 50rpx;
				height: 100rpx;
				font-size: 35rpx;
			}
		}

		// H5 样式
		.wrapper {
			position: absolute;
			top: 0;
			left: 0;
			right: 0;
			z-index: 9;
			padding-bottom: 20px;
			text-align: center;
		}

	}


	.confirm-btn {
		width: 630rpx;
		height: 100rpx;
		line-height: 100rpx;
		border-radius: 30px;
		font-size: 32rpx;
		background: #4CB6FF;
		color: #FFFFFF;
	}

	.margin-xxxl {
		margin-top: 500rpx;
	}

	.loginXy {
		width: 100%;
		margin-top: 26rpx;

		.loginXy-box {
			width: 646rpx;
			font-size: 24rpx;
			color: #FFFFFF;

			text {
				color: #4CB6FF;
			}
		}
	}
</style>