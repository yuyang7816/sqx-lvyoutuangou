<template>
	<view>
		<view class="padding">
			<!-- <view class="bg radius text-white padding">
				<view class="text-lg">可提金额</view>
				<view class="flex margin-top-sm">
					<view class="text-xxl">{{money || '222'}}元</view>
				</view>
			</view> -->
			<view class="bg radius text-white padding">
				<view class="text-lg margin-bottom">充值金额</view>
				<input type="number" placeholder="请输入充值金额" v-model="moneyNum">
			</view>
			<view class="bg radius text-white padding margin-top">
				<view class="text-lg margin-bottom">选择支付方式</view>
				<view class="flex" style="margin: auto;margin-top: 20rpx;" v-for="(item, index) in payList" :key="index">
					<view class="">
						<image :src="item.image" mode="" style="width: 60rpx;height: 60rpx;margin-right: 20rpx;border-radius: 50%;">
						</image>
					</view>
					<up-radio-group v-model="payWay" iconPlacement="right">
						<up-radio :customStyle="{marginBottom: '8px'}" :label="item.name" :name="item.name" activeColor="#4BB6FF"
							inactiveColor="#272833">
						</up-radio>
					</up-radio-group>
				</view>
			</view>
			<!-- <view class="text-center text-grey margin-top" style="font-size: 26rpx;color: grey;">{{placeholder}}</view> -->
			<!-- <view class="text-center margin-top" style="color: red;">*{{tipText}}</view> -->
			<view class="btn" @click="cashMoney">立即充值</view>
		</view>
		<!-- <view class="flex justify-around margin-top text-white">
			<view @click="goNav('/my/wallet/zhifubao')">提现账号</view>
			<view @click="goNav('/my/wallet/mymoneydetail')">资金明细</view>
			<view @click="goNav('/my/wallet/cashList')">提现记录</view>
		</view> -->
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
		onShow
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	// 提现方式
	const type = ref(1);
	const payList = reactive([]);
	const payWay = ref('');
	//充值金额
	const moneyNum = ref('');
	//提现说明
	const placeholder = ref('');
	const charge = ref('');
	const minMoney = ref(0);
	const maxMoney = ref(0);



	const radioChange = (n) => {
		console.log('radioChange', n);
		type.value == n
	};
	// 提现手续费
	const getCharge = () => {
		proxy.$http.get("/app/common/type/152").then(res => {
			if (res.code == 0) {
				charge.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
			}
		});
	};
	// 最低提现额度
	const getMinMoney = () => {
		proxy.$http.get("/app/common/type/112").then(res => {
			if (res.code == 0) {
				minMoney.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
			}
		});
	};
	// 最高提现额度
	const getMaxMoney = () => {
		proxy.$http.get("/app/common/type/153").then(res => {
			if (res.code == 0) {
				maxMoney.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
				console.log(placeholder.value, "	placeholder.value")
			}
		});
	};
	//充值
	const cashMoney = () => {
		if (!moneyNum.value) {
			uni.showToast({
				icon: 'none',
				title: '请输入充值金额'
			})
			return
		}
		if (moneyNum.value <= 0) {
			uni.showToast({
				icon: 'none',
				title: '请输入充值金额'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确定充值' + moneyNum.value + '元吗？',
			success: function(res) {
				if (res.confirm) {

					uni.showLoading({
						title: '充值中...'
					})
					if (payWay.value == '微信支付') { //：微信支付
						let data = {
							// businessType 业务类型 vip: 购买会员 recharge: 充值余额 order: 订单
							businessType: 'recharge',
							redirectUri: '/my/wallet/mywallet',
							amount: moneyNum.value,
							tradeType: '', //支付类型 应用：APP 网页：WEB 小程序：JSAPI
							userId: uni.getStorageSync('userId'),
							wxPayParam: {
								clientId: 19,
								openId: uni.getStorageSync('openId'),
								tradeType: ''
							}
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
							console.log(data, "redredreddata")
							console.log(red.data, "redredredredred")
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
										title: '充值成功'
									});
									uni.hideLoading();
									moneyNum.value = ''
									setTimeout(() => {
										uni.redirectTo({
											url: '/my/wallet/mywallet'
										})
									}, 1000);
								},
								fail: function(err) {
									uni.hideLoading();
									uni.showToast({
										title: '充值失败',
										icon: 'none'
									})
								}
							});
						});
						// #endif
					} else if (payWay.value == '支付宝支付') { //4：支付宝支付
						let data = {
							// businessType 业务类型 vip: 购买会员 recharge: 充值余额 order: 订单
							businessType: 'recharge',
							redirectUri: '/my/wallet/mywallet',
							amount: moneyNum.value,
							tradeType: '', //支付类型 应用：APP 网页：WEB 小程序：JSAPI
							userId: uni.getStorageSync('userId'),
							aliPayParam: {
								clientId: 19
							}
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
							console.log(red,"redredredredredredred")
							setPayment('alipay', red.data);
						});
						// #endif
					}
				} else if (res.cancel) {
					console.log('用户点击取消');
				}
			}
		});
	};
	const setPayment = (name, order) => {
		console.log(order, '*-*-*')
		let orderObj = {};
		if (name == 'wxpay') {
			orderObj = {
				appid: order.appId, // 微信开放平台 - 应用 - AppId，注意和微信小程序、公众号 AppId 可能不一致
				noncestr: order.nonceStr, // 随机字符串
				package: order.packageValue, // 固定值
				partnerid: order.partnerId, // 微信支付商户号
				prepayid: order.prepayId, // 统一下单订单号
				timestamp: order.timeStamp, // 时间戳（单位：秒）
				sign: order.sign // 签名，这里用的 MD5/RSA 签名}
			}
		} else {
			orderObj = order
		}
		console.log(orderObj, "orderObj")
		uni.requestPayment({
			provider: name,
			orderInfo: orderObj, //微信、支付宝订单数据
			success: function(res) {
				uni.showLoading({
					title: '充值成功'
				});
				uni.hideLoading();
				moneyNum.value = ''
				setTimeout(() => {
					uni.redirectTo({
						url: '/my/wallet/mywallet'
					})
				}, 1000);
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
					uni.showLoading({
						title: '充值成功'
					});
					uni.hideLoading();
					moneyNum.value = ''
					setTimeout(() => {
						uni.redirectTo({
							url: '/my/wallet/mywallet'
						})
					}, 1000);
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};
	onLoad(option => {
		getCharge();
		getMinMoney();
		getMaxMoney();
		// #ifdef MP-WEIXIN
		payList.splice(0, payList.length);
		let data = [{
			name: '微信支付',
			id: 1,
			image: '/my/static/wx.png',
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
			}]
			payWay.value = '微信支付';
			payList.splice(0, payList.length, ...data)
			console.log(payWay.value, "payWay.value111111111")
		} else {
			let data = [{
				name: '支付宝支付',
				id: 2,
				image: '/my/static/zhifubao.png'
			}]
			payWay.value = '支付宝支付';
			payList.splice(0, payList.length, ...data)
			console.log(payWay.value, "payWay.value")
		}
		// #endif
		// #ifdef APP-PLUS
		payList.splice(0, payList.length);
		payWay.value = '微信支付';
		let data1 = [{
			id: 1,
			image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
			name: '微信支付'
		}, {
			id: 4,
			image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
			name: '支付宝支付'
		}]
		payList.splice(0, payList.length, ...data1)
		// #endif
	});
	onShow(() => {});
</script>

<style lang="scss" scoped>
	.bg {
		background-color: #FFFFFF;
	}

	.btn {
		width: calc(100% - 60rpx);
		margin: auto;
		height: 75upx;
		background: #4BB6FF;
		border-radius: 44upx;
		text-align: center;
		line-height: 75upx;
		margin-top: 40upx;
		font-size: 28upx;
		color: #FFF;
		border: none;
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