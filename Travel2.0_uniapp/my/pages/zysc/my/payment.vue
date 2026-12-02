<template>
	<view>
		<view
			style="width: calc(100% - 100rpx);height: 180rpx;background: #FFFFFF;margin: 30rpx auto; padding: 20rpx;border-radius: 20rpx;">
			<view style="display: flex;margin: 15rpx 0 0 20rpx;">
				<image :src="image" style="width: 20%; height: 120rpx;"></image>
				<view style="margin-left: 20rpx;width: 70%;">
					<view style="font-size: 28rpx;color: #FF332F;font-weight: bold;margin-top: 10rpx;">¥ {{money}}
					</view>
					<view
						style="width: 100%;margin-top: 20rpx;font-size: 28rpx;color: #333333;font-weight: bold;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;">
						{{title}}
					</view>
				</view>
			</view>
		</view>

		<view
			style="width: calc(100% - 100rpx);background: #FFFFFF;margin: 30rpx auto; padding: 20rpx;border-radius: 20rpx;"
			v-if="payList.length > 0">
			<view style="display: flex;height: 100rpx;margin: 0rpx 0 0 30rpx;align-items: center;"
				v-for="(item,index) in payList" :key='index'>
				<image :src="item.image" style="width: 50rpx;height: 50rpx;border-radius: 50rpx;"></image>
				<view style="font-size: 28rpx;color: #333333;margin-left: 20rpx;width: 70%;" v-if="item.name == '钱包零钱'">
					{{item.name}}({{lingqian}})
				</view>
				<view style="font-size: 28rpx;color: #333333;margin-left: 20rpx;width: 70%;" v-else>
					{{item.name}}
				</view>
				<image src="/static/image/index/xuanzhong (1).png" mode="" style="width: 50rpx;height: 50rpx;"
					v-if="openWay === item.id" @click="selectWay(item.id)"></image>
				<image src="/static/image/index/weixuanzhongyuanquan (2).png" mode="" style="width: 50rpx;height: 50rpx;"
					@click="selectWay(item.id)" v-else>
				</image>
			</view>
		</view>

		<button v-if="payList.length > 0"
			style="background-color: #4CB6FF;width: 680rpx;height: 80rpx;font-size: 28rpx;color: #FFFFFF;text-align: center;margin: 30rpx;border-radius: 50rpx;padding-top: 5rpx;"
			@tap='goPay'>确定支付</button>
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
		onBackPress
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const openWay = ref(0);
	const money = ref(0);
	const lingqian = ref(0);
	const title = ref('');
	const image = ref('');
	const id = ref('');
	const providerList = reactive([]);
	const checkWeixin = ref(true);
	const checkZhifubao = ref(true);
	const payList = reactive([{
		id: 0,
		image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
		name: '微信'
	}, {
		id: 1,
		image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
		name: '支付宝'
	}]);
	onBackPress(event => {
		if (event.from == 'backbutton') {
			uni.showModal({
				title: '温馨提示',
				content: '订单尚未完成支付,确认退出吗?',
				showCancel: true,
				cancelText: '继续支付',
				confirmText: '确定',
				success: res => {
					if (res.confirm) {
						uni.redirectTo({
							url: '../member/orderdetail?id=' + id.value
						});
					}
				}
			});
			return true; //阻止默认返回行为
		}
	});
	onLoad(d => {
		// #ifdef MP-WEIXIN
		payList.splice(0, payList.length);
		openWay.value = 0;
		let data = [];
		let data1 = [{
			id: 0,
			image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
			name: '微信'
		}]
		payList.splice(0, payList.length, ...data1)
		// #endif


		// #ifdef APP-PLUS
		payList.splice(0, payList.length);
		openWay.value = 0;
		let data1 = [{
			id: 0,
			image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
			name: '微信'
		}, {
			id: 1,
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
			openWay.value = 0;
			let data1 = [{
				id: 0,
				image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
				name: '微信'
			}]
			payList.splice(0, payList.length, ...data1)
		} else {
			openWay.value = 1;
			let data1 = [{
				id: 1,
				image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
				name: '支付宝'
			}]
			payList.splice(0, payList.length, ...data1)
		}
		// #endif
		if (d) {
			id.value = d.id;
			getCheckPay(d.id);
			getCommondityList(d.id);
		}
		uni.getProvider({
			service: 'payment',
			success: e => {
				let providerList = [];
				e.provider.map(value => {
					switch (value) {
						case 'alipay':
							providerList.push({
								name: '支付宝',
								id: value,
								loading: false
							});
							break;
						case 'wxpay':
							providerList.push({
								name: '微信',
								id: value,
								loading: false
							});
							break;
						default:
							break;
					}
				});
				providerList.splice(0, providerList.length, ...providerList);
			},
			fail: e => {
				console.log('获取支付通道失败：', e);
			}
		});
	});
	const getCheckPay = (id) => {
		proxy.$http.getT('/app/selfOrders/wxPay?ordersId=' + id).then(res => {
			if (res.status === 0) {
				uni.redirectTo({
					url: './myList'
				});
			}
		});
	};
	const getCommondityList = (id) => {
		uni.showLoading({
			title: '加载中...'
		});
		proxy.$http.getT('/app/selfOrders/find?id=' + id).then(res => {
			if (res.status === 0) {
				image.value = res.data.img;
				money.value = res.data.payMoney;
				title.value = res.data.title;
			}
			uni.hideLoading();
		});
	};
	const selectWay = (id) => {
		openWay.value = id;
	};
	const goPay = () => {
		let userId = uni.getStorageSync('userId')
		uni.showLoading({
			title: '支付中'
		});
		if (openWay.value === 0) { //0：微信支付
			// #ifdef H5
			proxy.$http.postJson('/app/pay/wxPayWeb?ordersId=' + id.value + '&userId=' + userId).then(res => {
				callPay(res);
			});
			// #endif
			// #ifdef APP-PLUS
			proxy.$http.postJson('/app/pay/wxPayApp?ordersId=' + id.value + '&userId=' + userId).then(res => {
				console.log(res,"resresAPP-PLUS")
				setPayment('wxpay', JSON.stringify(res));
			});
			// #endif
			// #ifdef MP-WEIXIN
			proxy.$http.postJson('/app/pay/wxPayJS?ordersId=' + id.value + '&userId=' + userId).then(res => {
				uni.requestPayment({
					provider: 'wxpay',
					timeStamp: res.timestamp,
					nonceStr: res.noncestr,
					package: res.package,
					signType: res.signType,
					paySign: res.sign,
					success: function(res) {
						uni.showLoading({
							title: '支付成功'
						});
						uni.hideLoading();
						setTimeout(() => {
							uni.redirectTo({
								url: '../my/myList'
							});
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
		} else if (openWay.value === 1) { //1：支付宝支付
			// #ifdef H5
			proxy.$http.getT('/app/aliPay/payH5?ordersId=' + id.value).then(res => {
				const div = document.createElement('div')
				div.innerHTML = res.data //此处form就是后台返回接收到的数据
				document.body.appendChild(div)
				document.forms[0].submit()
			});
			// #endif
			// #ifdef APP-PLUS
			proxy.$http.getT('/app/aliPay/payApp?ordersId=' + id.value).then(res => {
				setPayment('alipay', res.data);
			});
			// #endif
		}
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
				if (res.err_msg === "get_brand_wcpay_request:ok") {
					// 使用以上方式判断前端返回,微信团队郑重提示：
					//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
					uni.showLoading({
						title: '支付成功'
					});
					setTimeout(function() {
						uni.hideLoading();
						uni.redirectTo({
							url: '../member/orderdetail?id=' + id.value
						});
					}, 1000);
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};
	const setPayment = (name, order) => {
		uni.requestPayment({
			provider: name,
			orderInfo: order, //微信、支付宝订单数据
			success: function(res) {
				uni.hideLoading();
				uni.showLoading({
					title: '支付成功'
				});
				setTimeout(function() {
					uni.hideLoading();
					uni.redirectTo({
						url: '../member/orderdetail?id=' + id.value
					});
				}, 1000);
			},
			fail: function(err) {
				uni.hideLoading();
			}
		});
	};
</script>

<style scoped>
	page {
		background: #F2F2F2;
	}
</style>