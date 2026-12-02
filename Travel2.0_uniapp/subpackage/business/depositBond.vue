<template>
	<view class="">
		<view class="backBox">
			<view class="container_box">
				<view class="f28 text-center">{{deposit > 0?'保证金余额':'需缴纳保证金'}}(元)</view>
				<view class=" text-center margin-top" style="padding-bottom: 20rpx;font-size: 68rpx;">
					{{deposit?deposit:marginDeposit||'0'}}
				</view>
				<view class=" text-center margin-tb f28" @click="routerGo('/my/wallet/depositBondList')">保证金明细</view>
				<view class="flex align-center justify-between">
					<view class="backBorder" v-if="deposit > 0" @click="refundDeposit">退保证金</view>
					<view class="backBtn" @click="payShow = true" :style="{width:deposit > 0?'305rpx':'100%'}">缴纳保证金</view>
				</view>
			</view>
			<view class="f38 text-heavy padding-top-xl padding-left ">保证金规则</view>
			<view style="padding-top: 55rpx;" class="padding-left">
				<view class="padding-bottom-xs">保证金退款</view>
				<view class="f28 c66 padding-right">{{depositTk}}</view>
			</view>
			<view style="padding-top: 55rpx;" class="padding-left ">
				<view class="padding-bottom-xs">保证金缴纳</view>
				<view class="f28 c66 padding-right">{{depositJn}}</view>
			</view>
		</view>
		<up-popup :show="payShow" @close="payShow = false" :closeOnClickOverlay="true" round="12" :closeable="true">
			<view class="activity_bm  padding">
				<view class="f30 text-bold margin-bottom-lg">支付方式</view>
				<view class="flex align-center" style="margin: auto;margin-top: 20rpx;" v-for="(item, index) in payList"
					:key="index">
					<view class="">
						<image :src="item.image" mode=""
							style="width: 55rpx;height: 55rpx;margin-right: 20rpx;border-radius: 50upx;">
						</image>
					</view>
					<up-radio-group v-model="payWay" iconPlacement="right" @change='selectWay(item.id)'>
						<up-radio :customStyle="{marginBottom: '8px'}" :label="item.name" :name="item.id" activeColor="#0087FC"
							inactiveColor="#272833">
						</up-radio>
					</up-radio-group>
				</view>
				<!-- <view style="display: flex;height: 100rpx;align-items: center;" class="justify-between">
					<view style="display: flex;width:80%;align-items: center;">
						<image src="/my/static/jb.png" style="width: 55rpx;height: 55rpx;margin-right: 20rpx;border-radius: 50rpx;">
						</image>
						<view style="font-size: 30rpx;width: 70%;color: #333333;">余额
						</view>
					</view>
					<view class="" @click='selectWay(6)'>
						<image src="/static/image/index/weixuanzhongyuanquan (2).png" mode=""
							style="width: 38rpx;height: 38rpx;border-radius: 50%;" v-if="!isBalance"></image>
						<image src="/static/image/index/xuanzhong (1).png" mode="" v-if="isBalance"
							style="width: 38rpx;height: 38rpx;border-radius: 50%;"></image>
					</view>
				</view> -->
				<view class="payBtn" @click="buyCard">立即支付</view>
			</view>
		</up-popup>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance,
		computed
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

	const buyCard = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			platform: payWay.value, //支付平台 1微信 2支付宝 3paypal 4stripe 5余额
			businessType: 'deposit', //业务类型vip=会员 order=订单 deposit=店铺缴纳保证金	
			redirectUri: '/my/depositBond/depositBond',
			amount: marginDeposit.value,
			// extensions: {}
		}
		// #ifdef H5
		data.tradeType = 'WEB'; //支付类型 应用：APP 网页：WEB 小程序：JSAPI
		// #endif
		// #ifdef APP-PLUS
		data.tradeType = 'APP'
		// #endif
		// #ifdef MP-WEIXIN
		data.tradeType = 'JSAPI'
		// #endif
		uni.showLoading({
			title: '支付中...'
		})
		if (payWay.value === 1) { //：微信支付
			let wxpay = {
				userId: uni.getStorageSync('userId'),
				businessType: 'deposit', //业务类型 vip: 购买会员 recharge: 充值余额 order: 订单 publishNum: 发布次数，保证金deposit
				redirectUri: '/subpackage/business/businessCenter',
				amount: marginDeposit.value,
				wxPayParam: {
					tradeType: '', //交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付
					openId: uni.getStorageSync('openId'),
					clientId: 19
				}
			}
			// #ifdef H5
			wxpay.tradeType = 'WEB'
			wxpay.wxPayParam.tradeType = 'JSAPI'
			proxy.$http.postJson('/app/wxpay/pay', wxpay).then(red => {
				callPay(red);
			});
			// #endif
			// #ifdef APP-PLUS
			wxpay.tradeType = 'APP'
			wxpay.wxPayParam.tradeType = 'APP'
			proxy.$http.postJson('/app/wxpay/pay', wxpay).then(red => {
				console.log(red, "redredred")
				setPayment('wxpay', red.data);
			});
			// #endif
			// #ifdef MP-WEIXIN
			wxpay.tradeType = 'JSAPI'
			wxpay.wxPayParam.tradeType = 'JSAPI'
			proxy.$http.postJson('/app/wxpay/pay', wxpay).then(red => {
				console.log(red, "redredredredredredred")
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
							uni.navigateBack()
						}, 1000);
					},
					fail: function(err) {
						console.log(err, "errerrerr")
						uni.hideLoading();
						uni.showToast({
							title: '支付失败',
							icon: 'none'
						})
					}
				});
			});
			// #endif
		} else if (payWay.value === 2) { //4：支付宝支付
			let alipay = {
				userId: uni.getStorageSync('userId'),
				businessType: 'deposit', //业务类型 vip: 购买会员 recharge: 充值余额 order: 订单 publishNum: 发布次数
				redirectUri: '/subpackage/business/depositBond',
				amount: marginDeposit.value,
				tradeType: '', //支付类型  应用：APP 网页：WEB 小程序：JSAPI
				aliPayParam: {
					tradeType: '', //交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付
					openId: uni.getStorageSync('openId'),
					clientId: 19
				}
			}
			// #ifdef H5
			alipay.tradeType = 'WEB'
			alipay.aliPayParam.tradeType = 'WEB'
			proxy.$http.postJson('/app/alipay/wapPay', alipay).then(red => {
				const div = document.createElement('div')
				div.innerHTML = red.data //此处form就是后台返回接收到的数据
				document.body.appendChild(div)
				document.forms[0].submit()
			});
			// #endif
			// #ifdef APP-PLUS
			alipay.tradeType = 'APP'
			alipay.aliPayParam.tradeType = 'APP'
			proxy.$http.postJson('/app/alipay/appPay', alipay).then(red => {
				setPayment('alipay', red.data);
			});
			// #endif
		} else { //零钱支付
			let localpayData = {
				// businessType 业务类型 vip: 购买会员 recharge: 充值余额 order: 订单
				businessType: 'order',
				redirectUri: '/subpackage/business/businessCenter',
				amount: deposit.value,
				userId: uni.getStorageSync('userId'),
				aliPayParam: {
					clientId: 19
				}
			}
			// #ifdef H5
			localpayData.tradeType = 'WEB';
			// #endif
			// #ifdef APP-PLUS
			localpayData.tradeType = 'APP'
			// #endif
			// #ifdef MP-WEIXIN
			localpayData.tradeType = 'JSAPI'
			// #endif
			console.log(localpayData, "localpayData")
			// return
			proxy.$http.postJson('/app/localpay/pay', localpayData).then(red => {
				if (red.code == 0) {
					setTimeout(function() {
						uni.navigateBack()
					}, 1000);
				} else {
					uni.showToast({
						title: red.msg,
						icon: "none",
					})
				}
			});
		}
	};

	const setPayment = (name, order) => {
		console.log('*-*-*')
		let paymentData = {};
		if (name === 'wxpay') {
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
				uni.navigateBack()
				getShopInfo()
				payShow.value = false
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
					uni.navigateBack()
					payShow.value = false
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};
	const payShow = ref(false); //支付弹框
	const payWay = ref('2');
	const isBalance = ref(false);
	const payList = reactive([])
	const selectWay = (id) => {
		payWay.value = id;
		if (id == 5) {
			isBalance.value = true
		} else {
			isBalance.value = false
		}
		console.log(payWay.value, 'payWay.value ')
	};
	// 退还保证金
	const refundDeposit = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			amount: deposit.value
		}
		proxy.$http.postJson('/app/user/refundDeposit', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '退款成功',
					icon: 'none'
				})
				setTimeout(() => {
					uni.navigateBack()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	const deposit = ref(0);
	// 获取入驻信息
	const getShopInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/firm/firmCenter', data).then(res => {
			if (res.code == 0) {
				deposit.value = res.data.deposit
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 页面跳转
	const routerGo = (url) => {
		uni.navigateTo({
			url
		})
	};
	const marginDeposit = ref(0);
	const depositJn = ref('');
	const depositTk = ref('');
	onLoad(option => {
		// 保证金金额
		proxy.$http.get('/app/common/type/446').then(res => {
			if (res.code == 0 && res.data.value) {
				marginDeposit.value = res.data.value
			}
		})
		// 保证金缴纳规则
		proxy.$http.get('/app/common/type/447').then(res => {
			if (res.code == 0 && res.data.value) {
				depositJn.value = res.data.value
			}
		})
		// 保证金退款规则
		proxy.$http.get('/app/common/type/448').then(res => {
			if (res.code == 0 && res.data.value) {
				depositTk.value = res.data.value
			}
		})
		getShopInfo()
		// #ifdef MP-WEIXIN
		payList.splice(0, payList.length);
		payWay.value = 1;
		let data = [];
		let data1 = [{
			id: 1,
			image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
			name: '微信'
		}]
		payList.splice(0, payList.length, ...data1)
		// #endif


		// #ifdef APP-PLUS
		payList.splice(0, payList.length);
		payWay.value = 1;
		let data1 = [{
			id: 1,
			image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
			name: '微信'
		}, {
			id: 2,
			image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
			name: '支付宝'
		}]
		payList.splice(0, payList.length, ...data1)
		// #endif

		// #ifdef H5
		let target = navigator.userAgent.toLowerCase();
		let isWeixin = (/micromessenger/.test(target)) ? true : false;
		payList.splice(0, payList.length);
		if (isWeixin) {
			payWay.value = 1;
			let data1 = [{
				id: 1,
				image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
				name: '微信'
			}]
			payList.splice(0, payList.length, ...data1)
		} else {
			payWay.value = 2;
			let data1 = [{
				id: 2,
				image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
				name: '支付宝'
			}]
			payList.splice(0, payList.length, ...data1)
		}
		// #endif
	})
</script>


<style lang="scss" scoped>
	.payBtn {
		background-color: #4BB6FF;
		border-radius: 44rpx;
		height: 88rpx;
		color: #FFFFFF;
		text-align: center;
		line-height: 88rpx;
		width: 100%;
		margin-top: 50rpx;
	}

	:deep().u-checkbox {
		margin: 0rpx !important;
	}

	:deep().u-radio__text {
		font-size: 28rpx !important;
		color: #333333 !important;
	}

	:deep().u-radio {
		// justify-content: space-between;
		width: 100%;
	}

	:deep().u-radio__icon-wrap {
		// background-color: #272833 !important;
		// border: solid #CCCCCC 1rpx !important;
		border-color: #CCCCCC !important;
	}

	.backBox {
		background:
			linear-gradient(to bottom, transparent 0%, rgba(225, 246, 254, 0.1) 100%) no-repeat center bottom / 100% 0px,
			linear-gradient(180deg, #4BB6FF 0%, rgba(225, 246, 254, 0.1) 100%);
		width: 100%;
		height: 400rpx;
		padding-top: 50rpx;
	}

	.container_box {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 120rpx);
		margin: auto;
		box-shadow: 0rpx 1rpx 29rpx 0rpx rgba(51, 138, 254, 0.13);
		padding: 50rpx 30rpx;
	}

	.backBtn {
		width: 305rpx;
		height: 88rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		color: #FFFFFF;
		text-align: center;
		line-height: 88rpx;
		font-size: 28rpx;
		border-radius: 44rpx;
	}

	.backBorder {
		width: 305rpx;
		height: 86rpx;
		border: solid 1rpx #CCCCCC;
		color: #333333;
		text-align: center;
		line-height: 86rpx;
		font-size: 28rpx;
		border-radius: 44rpx;
	}
</style>