<template>
	<view class="">
		<view class="syBox">
			<view class="c33 f28">剩余发布次数</view>
			<view class="flex align-center justify-between margin-top">
				<view class="f38">{{qyInfo.publishNum||'0'}}</view>
				<view class="f28" @click="rouerGo('/subpackage/business/fbDetail')">次数明细</view>
			</view>
		</view>
		<view class="syBox" style="padding-bottom: 0;">
			<view class="c33 f28">购买面值</view>
			<view class="flex align-center justify-between margin-top flex-wrap">
				<view class="flex  justify-center f26 margin-bottom-sm" v-for="item,index in mzList" :key="index"
					:class="selMz == index?'csBox_':'csBox'" @click="changeMz(item,index)"><text
						style="font-size: 36rpx;">{{item.num||'0'}}</text><text style="font-size: 28rpx;">次</text>
					<view class="margin-left-sm">
						￥<text style="font-size: 36rpx;">{{item.price||'0'}}</text>
					</view>
				</view>
				<!-- <view class="flex  justify-center f26 csBox_">购买<text style="font-size: 36rpx;">10</text>
					<view class="margin-left-sm">
						￥<text style="font-size: 36rpx;">10</text>
					</view>
				</view> -->
			</view>
		</view>

		<view class="bg radius text-white padding margin-top syBox">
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

		<view class="btn" @click="cashMoney">立即充值</view>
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
	const payList = reactive([]);
	const payWay = ref('');



	//充值
	const cashMoney = () => {
		if (!selMzInfo && !selMzInfo.num) {
			uni.showToast({
				icon: 'none',
				title: '请选择购买面值'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确定购买' + selMzInfo.num + '次发布次数并支付' + selMzInfo.price + '元吗？',
			success: function(res) {
				if (res.confirm) {
					let data = {
						// businessType   业务类型 vip: 购买会员 recharge: 充值余额 order: 订单 publishNum: 发布次数
						businessType: 'publishNum',
						redirectUri: '/subpackage/business/payFb',
						amount: selMzInfo.price,
						userId: uni.getStorageSync('userId'),
					}
					uni.showLoading({
						title: '购买中...'
					})
					if (payWay.value == '微信支付') { //：微信支付
						data.wxPayParam = {
							tradeType: 'JSAPI', //支付类型 应用：APP 网页：WEB 小程序：JSAPI
							openId: uni.getStorageSync('openId'),
							clientId: 19
						}
						// #ifdef H5
						data.tradeType = 'WEB'
						proxy.$http.postJson('/app/wxpay/pay', data).then(red => {
							callPay(red);
						});
						// #endif
						// #ifdef APP-PLUS
						data.tradeType = 'APP'
						proxy.$http.postJson('/app/wxpay/pay', data).then(red => {
							setPayment('wxpay', red.data);
						});
						// #endif
						// #ifdef MP-WEIXIN
						proxy.$http.postJson('/app/wxpay/pay', data).then(red => {
							uni.requestPayment({
								appId: red.data.appId,
								provider: 'wxpay',
								timeStamp: red.data.timeStamp,
								nonceStr: red.data.nonceStr,
								package: red.data.packageValue,
								signType: red.data.signType,
								paySign: red.data.paySign,
								success: function(ress) {
									uni.showLoading({
										title: '购买成功'
									});
									uni.hideLoading();
									setTimeout(() => {
										uni.navigateBack()
									}, 500);
								},
								fail: function(err) {
									uni.hideLoading();
									uni.showToast({
										title: '购买失败',
										icon: 'none'
									})
								}
							});
						});
						// #endif
					} else if (payWay.value == '支付宝支付') { //4：支付宝支付
						data.aliPayParam = {
							clientId: 19
						}
						// #ifdef H5
						data.tradeType = 'WEB'
						proxy.$http.postJson('/app/alipay/wapPay', data).then(red => {
							const div = document.createElement('div')
							div.innerHTML = red.data //此处form就是后台返回接收到的数据
							document.body.appendChild(div)
							document.forms[0].submit()
						});
						// #endif
						// #ifdef APP-PLUS
						data.tradeType = 'APP'
						proxy.$http.postJson('/app/alipay/wapPay', data).then(red => {
							setPayment('alipay', red.data);
						});
						// #endif
					} else { //零钱支付
						let data = {
							// 业务类型 vip: 购买会员 recharge: 充值余额 order: 订单 publishNum: 发布次数
							businessType: 'publishNum',
							redirectUri: '/subpackage/business/payFb',
							amount: selMzInfo.price,
							userId: uni.getStorageSync('userId'),
							extensions: {
								num: selMzInfo.num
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
								uni.showLoading({
									title: '购买成功'
								});
								uni.hideLoading();
								setTimeout(() => {
									// getInfo()
									uni.navigateBack()
								}, 500);
							} else {
								uni.showToast({
									title: red.msg,
									icon: "none",
									duration: 3000
								})
							}
						});

					}
				} else if (res.cancel) {
					console.log('用户点击取消');
				}
			}
		});
	};
	const setPayment = (name, order) => {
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
				uni.showLoading({
					title: '购买成功'
				});
				uni.hideLoading();
				setTimeout(() => {
					uni.navigateBack()
				}, 500);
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
						title: '购买成功'
					});
					uni.hideLoading();
					setTimeout(() => {
						uni.navigateBack()
					}, 500);
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};


	// 获取顶部统计信息
	const qyInfo = reactive({});
	const getInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/firm/firmCenter', data).then(res => {
			if (res.code == 0) {
				Object.assign(qyInfo, res.data)
				console.log(qyInfo, "res.data.records")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 获取购买面值配置
	const mzList = reactive([]);
	const selMz = ref(0);
	const selMzInfo = reactive({}); //所选面值信息
	const getPayList = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			page: 1, //当前页
			limit: 999 //页大小
		};
		proxy.$http.postJson('/app/publicationConfig/page', data).then(res => {
			if (res.code == 0) {
				mzList.splice(0, mzList.length, ...res.data.records)
				Object.assign(selMzInfo, mzList[0])
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 切换面值
	const changeMz = (item, index) => {
		selMz.value = index
		Object.assign(selMzInfo, item)
	}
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
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const rouerGo = (url) => {
		uni.navigateTo({
			url
		})
	}
	onLoad(option => {
		getInfo()
		getWalletInfo()
		getPayList()
	});
</script>

<style lang="scss" scoped>
	.syBox {
		width: calc(100% - 120rpx);
		border-radius: 12rpx;
		padding: 30rpx;
		margin: auto;
		background-color: #fff;
		margin-top: 20rpx;
	}

	.btn {
		width: calc(100% - 60rpx);
		margin: auto;
		height: 85upx;
		background: #4BB6FF;
		border-radius: 44upx;
		text-align: center;
		line-height: 85upx;
		margin-top: 20upx;
		font-size: 28upx;
		color: #FFF;
		border: none;
	}

	.csBox {
		width: calc((100% / 2) - 15rpx);
		text-align: center;
		background-color: #f3f3f3;
		color: #333;
		line-height: 100rpx;
		border-radius: 12rpx;
		align-items: baseline;
	}

	.csBox_ {
		width: calc((100% / 2) - 15rpx);
		text-align: center;
		background-color: #4CB6FF;
		color: #fff;
		line-height: 100rpx;
		border-radius: 12rpx;
		align-items: baseline;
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