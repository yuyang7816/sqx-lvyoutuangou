<template>
	<view class="container_box">
		<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2025/12/01/1dc3c1298c57cde79347c890d93c67d3.png" mode=""
			class="backimg">
		</image>
		<view class="viptop">
			<view class="flex align-center " style="margin-left: 54rpx;">
				<image :src="userInfo.avatar?userInfo.avatar:'/static/logo.png'" mode=""
					style="border-radius: 50%;width: 94rpx;height: 94rpx;display: block;margin-right: 20rpx;"></image>
				<view class="">
					<view class="cFF f32 id">{{userInfo.userName}}</view>
					<view class="flex cFF f24" style="align-items: baseline;padding-top: 10rpx;" v-if="userInfo.isVip == 0">
						您当前未开通VIP</view>
					<view class="flex cFF f24" style="align-items: baseline;padding-top: 10rpx;" v-if="userInfo.isVip == 1">
						会员到期时间:{{userInfo.vipEndTime.slice(0,10)}}
					</view>

				</view>
			</view>
			<view class="vipqy" v-if="vipRightsList.length > 0">
				<view class="f28 cF6 text-center padding">会员专属特权</view>
				<view class="second-tab-swiper">
					<scroll-view class="scroll_tab" :scroll-x="true">
						<view class="maxCategory">
							<view class="qy_item padding-bottom" v-for="item in vipRightsList">
								<image :src="item.img" mode="" style="width: 80rpx;height: 80rpx;margin: auto;display: block;">
								</image>
								<view class="f24 cF6 text-center padding-top-sm">{{item.name||''}}</view>
							</view>
						</view>
					</scroll-view>
				</view>
			</view>
			<view class="vipjg">
				<scroll-view scroll-x="true">
					<view class="maxCategory_">
						<scroll-view class="scroll-view_H" scroll-x="true">
							<view class=" margin-right-xs" v-for="item,index in vipList" :key="index"
								:class="selVip == index?'vipchoose':'aic_box'" @click="selVipInfo(item,index)">
								<!-- <view class="f26"
									style="background-color: #DCB57C;width: max-content;padding: 3rpx 15rpx;border-radius: 30rpx 0 30rpx 0;">
									新人优惠价</view> -->
								<view class="" style="padding-top: 45rpx;text-align: center;">
									<view class="text1 f32 text-center">{{item.name}}</view>
									<view class="text2 text-bold text-center" style="font-size: 64rpx;"><text class="f30"
											style="font-weight: 500;">￥</text>{{item.amount || '0'}}
									</view>
									<view class="text3 f26 text-center" style="text-decoration: line-through;">
										<text>￥</text>{{item.originalAmount|| '0'}}
									</view>
								</view>
							</view>
						</scroll-view>

					</view>
				</scroll-view>
			</view>
			<view class="paybox">
				<view class="padding-top padding-left cFF text-bold">支付方式</view>
				<view class="flex" style="width: calc(100% - 60rpx);margin: auto;margin-top: 20rpx;"
					v-for="(item, index) in payList" :key="index">
					<template v-if="item.isShow == true">
						<view class="">
							<image :src="item.image" mode=""
								style="width: 60rpx;height: 60rpx;margin-right: 20rpx;border-radius: 50%;">
							</image>
						</view>
						<up-radio-group v-model="payWay" iconPlacement="right" @change="radioChange">
							<up-radio :customStyle="{marginBottom: '8px'}" :label="item.name" :name="item.name" activeColor="#DCB57C"
								inactiveColor="#272833" labelColor="#FFFFFF">
							</up-radio>
						</up-radio-group>
					</template>
				</view>
			</view>
			<view class="payBtn_">
				<view class="payBtn" @click="submitOrderPay">立即开通</view>
				<view class="f24 cFF flex justify-center margin-top" style="align-items: center;">
					<up-checkbox label="我已阅读并同意遵守" name="agree" usedAlone shape="circle" v-model:checked="aloneChecked"
						@change="changeCheckbox" labelColor="#FFFFFF" labelSize="12px">
					</up-checkbox>
					<text @click="routerGo('/settingViews/userAgreement')">《用户协议》</text>和<text
						@click="routerGo('/settingViews/privacyPolicy')">《隐私政策》</text>
				</view>
			</view>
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
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	const payList = reactive([]);
	const payWay = ref('');
	const aloneChecked = ref(false);
	const vipList = reactive([]);
	const selVip = ref(0);
	const vipInfo = reactive({});
	const bgColor = ref('transparent');


	//支付
	const submitOrderPay = () => {
		if (aloneChecked.value == false) {
			uni.showToast({
				title: '请先阅读并同意《用户协议》和《隐私政策》',
				icon: 'none',
				duration: 2000
			})
			return
		}
		let data = {
			// businessType 业务类型 vip: 购买会员 recharge: 充值余额 order: 订单
			businessType: 'vip',
			redirectUri: '/my/vip/index',
			amount: vipInfo.amount,
			tradeType: '', //支付类型 应用：APP 网页：WEB 小程序：JSAPI
			userId: uni.getStorageSync('userId'),
			extensions: {
				vipPlanId: vipInfo.id
			},
			aliPayParam: {
				clientId: 19
			}
		}
		uni.showLoading({
			title: '支付中...'
		})
		if (payWay.value == '微信支付') { //：微信支付
			data.wxPayParam = {
				tradeType: '', //交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付
				openId: uni.getStorageSync('openId'),
				clientId: 19
			}
			// #ifdef H5
			data.tradeType = 'WEB'
			data.wxPayParam.tradeType = 'WEB'
			proxy.$http.postJson('/app/wxpay/pay', data).then(red => {
				callPay(red);
			});
			// #endif
			// #ifdef APP-PLUS
			data.tradeType = 'APP'
			data.wxPayParam.tradeType = 'APP'
			proxy.$http.postJson('/app/wxpay/pay', data).then(red => {
				console.log(JSON.stringify(red), "JSON.stringify(red.data)JSON.stringify(red.data)")
				setPayment('wxpay', red.data);
			});
			// #endif
			// #ifdef MP-WEIXIN
			data.tradeType = 'JSAPI'
			data.wxPayParam.tradeType = 'JSAPI'
			proxy.$http.postJson('/app/wxpay/pay', data).then(red => {
				uni.requestPayment({
					provider: 'wxpay',
					timeStamp: red.data.timeStamp,
					nonceStr: red.data.nonceStr,
					package: red.data.packageValue,
					signType: red.data.signType,
					paySign: red.data.paySign,
					success: function(ress) {
						uni.showLoading({
							title: '支付成功'
						});
						uni.hideLoading();
						setTimeout(() => {
							getUserInfo()
						}, 1000);
					},
					fail: function(err) {
						uni.hideLoading();
						uni.showToast({
							title: '支付失败',
							icon: 'none'
						})
					}
				});
			});
			// #endif
		} else if (payWay.value == '支付宝支付') { //4：支付宝支付
			data.aliPayParam = {
				tradeType: '', //交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付
				openId: uni.getStorageSync('openId'),
				clientId: 19
			}
			// #ifdef H5
			data.tradeType = 'WEB'
			data.aliPayParam.tradeType = 'WEB'
			proxy.$http.postJson('/app/alipay/wapPay', data).then(red => {
				const div = document.createElement('div')
				div.innerHTML = red.data //此处form就是后台返回接收到的数据
				document.body.appendChild(div)
				document.forms[0].submit()
			});
			// #endif
			// #ifdef APP-PLUS
			data.tradeType = 'APP'
			data.aliPayParam.tradeType = 'APP'
			proxy.$http.postJson('/app/alipay/appPay', data).then(red => {
				setPayment('alipay', red.data);
			});
			// #endif
		} else { //余额支付
			let data = {
				// businessType 业务类型 vip: 购买会员 recharge: 充值余额 order: 订单
				businessType: 'vip',
				redirectUri: '/my/vip/index',
				amount: vipInfo.amount,
				userId: uni.getStorageSync('userId'),
				extensions: {
					vipPlanId: vipInfo.id
				},
				aliPayParam: {
					clientId: 19
				}
			}
			// #ifdef H5
			data.tradeType = 'WEB';
			// #endif
			// #ifdef APP-PLUS
			data.tradeType = 'APP'
			// #endif
			// #ifdef MP-WEIXIN
			data.tradeType = 'JSAPI'
			// #endif
			proxy.$http.postJson('/app/localpay/pay', data).then(red => {
				if (red.code == 0) {
					uni.showToast({
						title: '支付成功',
						icon: "none",
						duration: 2000
					})
					uni.hideLoading();
					setTimeout(() => {
						getUserInfo()
					}, 1000);
				} else {
					uni.showToast({
						title: red.msg,
						icon: "none",
						duration: 3000
					})
				}
			});
		}
	};
	const setPayment = (name, order) => {
		console.log('*-*-*')
		let paymentData = {};
		if (name === 'wxpay' && order) {
			paymentData = JSON.stringify({
				appid: order.appId, // 微信开放平台 - 应用 - AppId，注意和微信小程序、公众号 AppId 可能不一致
				noncestr: order.nonceStr, // 随机字符串
				package: order.packageValue, // 固定值
				partnerid: order.partnerId, // 微信支付商户号
				prepayid: order.prepayId, // 统一下单订单号
				timestamp: order.timeStamp, // 时间戳（单位：秒）
				sign: order.sign // 签名，这里用的 MD5/RSA 签名}
			})
		} else {
			paymentData = order
		}
		uni.requestPayment({
			provider: name,
			orderInfo: paymentData, //微信、支付宝订单数据
			success: function(res) {
				console.log(res)
				uni.hideLoading();
				uni.showLoading({
					title: '支付成功'
				});
				getUserInfo()
			},
			fail: function(err) {
				console.log(err)
				uni.hideLoading();
			},
			complete() {
				uni.hideLoading();
			}
		});
	};
	const callPay = (response) => {
		if (typeof WeixinJSBridge === "undefined") {
			if (document.addEventListener) {
				document.addEventListener('WeixinJSBridgeReady', onBridgeReady(response), false);
			} else if (document.attachEvent) {
				document.attachEvent('WeixinJSBridgeReady', onBridgeReady(response));
				document.attachEvent('onWeixinJSBridgeReady', onBridgeReady(response));
			}
		} else {
			onBridgeReady(response);
		}
	};
	const onBridgeReady = (response) => {
		if (!response.package) {
			return;
		}
		console.log(response, '++++++++')
		WeixinJSBridge.invoke(
			'getBrandWCPayRequest', {
				"appId": response.appid, //公众号名称，由商户传入
				"timeStamp": response.timestamp, //时间戳，自1970年以来的秒数
				"nonceStr": response.noncestr, //随机串
				"package": response.package,
				"signType": response.signType, //微信签名方式：
				"paySign": response.sign //微信签名
			},
			function(res) {
				console.log(res, '/*-/*-/*-')
				if (res.err_msg === "get_brand_wcpay_request:ok") {
					// 使用以上方式判断前端返回,微信团队郑重提示：
					//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
					uni.hideLoading();
					uni.showLoading({
						title: '支付成功'
					});
					getUserInfo()
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};


	const routerGo = (url) => {
		uni.navigateTo({
			url
		})
	}





	const radioChange = (e) => {
		console.log(e, "eeeeeeeeeeee")
		payWay.value = e
	};

	const changeCheckbox = (e) => {
		console.log(e, "eeeeeeeeeeee")
	};
	const selVipInfo = (item, index) => {
		selVip.value = index
		Object.assign(vipInfo, item)
	};

	// 获取会员套餐分类
	const getList = () => {
		proxy.$http.postT('/app/vipPlan/list').then(res => {
			if (res.code == 0) {
				vipList.splice(0, vipList.length, ...res.data)
				Object.assign(vipInfo, res.data[0])
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	// 获取会员特权
	const vipRightsList = reactive([]);
	const vipRights = () => {
		proxy.$http.postT('/app/vipRights/list').then(res => {
			if (res.code == 0) {
				vipRightsList.splice(0, vipRightsList.length, ...res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	// 获取用户信息
	const userInfo = reactive({});
	const getUserInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/user/getUserInfoById', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				Object.assign(userInfo, res.data)
				getWalletInfo()
			} else {
				userInfo = {}
			}
		})
	};
	// 获取用户余额
	const moneyShow = ref(false);
	const getWalletInfo = () => {
		let userId = uni.getStorageSync('userId');
		proxy.$http.get('/app/wallet/info', {
			userId: userId
		}).then(res => {
			if (res.code == 0) {
				if (res.data.money > 0) {
					moneyShow.value = true
				} else {
					moneyShow.value = false
				}
				// #ifdef MP-WEIXIN
				payList.splice(0, payList.length);
				let data = [{
					name: '微信支付',
					id: 1,
					image: '/my/static/wx.png',
					isShow: true
				}, {
					name: '余额支付',
					id: 3,
					image: '/my/static/jb.png',
					isShow: moneyShow.value
				}]
				payWay.value = '微信支付';
				payList.splice(0, payList.length, ...data)
				// #endif
				// #ifdef H5
				let target = navigator.userAgent.toLowerCase();
				let isWeixin = (/micromessenger/.test(target)) ? true : false;
				payList.splice(0, payList.length);
				console.log(payList, "payList")
				if (isWeixin) {
					let data = [{
						name: '微信支付',
						id: 1,
						image: '/my/static/wx.png',
						isShow: true
					}, {
						name: '余额支付',
						id: 3,
						image: '/my/static/jb.png',
						isShow: moneyShow.value
					}]
					payWay.value = '微信支付';
					payList.splice(0, payList.length, ...data)
					console.log(payWay.value, "payWay.value111111111")
				} else {
					let data = [{
						name: '支付宝支付',
						id: 2,
						image: '/my/static/zhifubao.png',
						isShow: true
					}, {
						name: '余额支付',
						id: 3,
						image: '/my/static/jb.png',
						isShow: moneyShow.value
					}]
					payWay.value = '支付宝支付';
					payList.splice(0, payList.length, ...data)
					console.log(payWay.value, "payWay.value")
				}
				// #endif
				// #ifdef APP
				payList.splice(0, payList.length);
				let data = [{
					name: '微信支付',
					id: 1,
					image: '/my/static/wx.png',
					isShow: true
				}, {
					name: '支付宝支付',
					id: 2,
					image: '/my/static/zhifubao.png',
					isShow: true
				}, {
					name: '余额支付',
					id: 3,
					image: '/my/static/jb.png',
					isShow: moneyShow.value
				}]
				payWay.value = '微信支付';
				payList.splice(0, payList.length, ...data)
				// #endif
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	onLoad(option => {
		getList()
		vipRights()
		getUserInfo()



	});


	onPullDownRefresh(() => {});
	onReachBottom(() => {});
</script>

<style lang="scss" scoped>
	.container_box {
		background-color: #131217;
		height: 100vh;
		padding-bottom: 150rpx;
	}

	.aic_box {
		background: #272833;
		color: #FFFFFF;
		border-radius: 24rpx;
		width: calc((100% / 3) - 10rpx);
		height: 260rpx;
		display: inline-block;

		.text1 {
			font-size: 32rpx;
		}
	}

	.scroll-view_H {
		white-space: nowrap;
		width: 100%;
	}

	.payBtn_ {
		position: fixed;
		bottom: 30rpx;
		width: 100%;
	}

	.payBtn {
		width: calc(100% - 60rpx);
		margin: auto;
		background: linear-gradient(90deg, #F2E0C4 0%, #EABE7B 100%);
		font-size: 32rpx;
		color: #56260A;
		font-size: 32rpx;
		border-radius: 50rpx;
		text-align: center;
		height: 100rpx;
		line-height: 100rpx;
	}

	.paybox {
		background-color: #272833;
		border-radius: 32rpx;
		// position: absolute;
		width: calc(100% - 60rpx);
		margin: auto;
		padding-bottom: 15rpx;
	}

	.vipjg {
		width: calc(100% - 60rpx);
		margin: 47rpx auto;
	}

	.vipchoose_ {
		padding: 50rpx 0;
	}

	.vipchoose {
		background: linear-gradient(-32deg, #EFC69A 0%, #FCDEAC 53%, #FFE8C9 100%);
		// border-image: linear-gradient(0deg, #DDB97A, #DCB57C) 10 10;
		border-radius: 24rpx;
		width: calc((100% / 3) - 10rpx);
		color: #84512A;
		height: 260rpx;
		display: inline-block;

		.text1 {
			font-size: 32rpx;
		}
	}

	.qy_item {
		// width: calc(100%/4);
		// border: solid 1rpx #FFFFFF;
		// margin-right: 80rpx;
	}

	.maxCategory_ {
		display: flex;
		align-items: center;
		width: 100%;
		margin: auto;
		justify-content: space-between;
	}

	.maxCategory {
		display: flex;
		align-items: center;
		width: 90%;
		margin: auto;
		justify-content: space-between;
	}

	.scroll_tab {
		width: 100%;
	}

	.vipqy {
		background-color: #272833;
		border-radius: 32rpx;
		width: calc(100% - 60rpx);
		margin: auto;
		margin-top: 47rpx;
	}

	.viptop {
		position: relative;
		/* #ifdef MP-WEIXIN */
		top: 200rpx;
		/* #endif */
		/* #ifndef MP-WEIXIN */
		top: 104rpx;
		/* #endif */
	}

	.backimg {
		width: 100%;
		position: fixed;
		height: 295rpx;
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

	:deep().u-radio {
		// justify-content: space-between;
		width: 100%;
	}

	:deep().u-radio__icon-wrap {
		// background-color: #272833 !important;
		border: solid #CCCCCC 1rpx !important;
		border-color: #CCCCCC !important;
	}
</style>