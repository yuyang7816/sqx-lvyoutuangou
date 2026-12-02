<template>
	<view>
		<view class="activity-box margin-bottom">
			<view class="" v-if="orderInfo.status">
				<view class="f32 text-bold">{{orderStatusText(orderInfo.status)||''}}...</view>
				<view class="f24 c99 margin-top-sm">{{orderStatusTextLong(orderInfo.status)}}</view>
			</view>
		</view>
		<view class="activity_det" v-if="Object.keys(orderInfo).length > 0"
			@click.stop="routeGo('/subpackage/activity/activityDet?baseInfoId='+orderInfo.goodsId)">
			<image
				:src="orderInfo.travelBaseInfo&&orderInfo.travelBaseInfo.imgUrl?orderInfo.travelBaseInfo.imgUrl:'/static/logo.png'"
				mode="aspectFill" style="width: 170rpx;height: 170rpx;border-radius: 24rpx;"></image>
			<view style="width: calc(100% - 190rpx);">
				<view class="text-cut f28">{{orderInfo.travelBaseInfo.title || ''}}</view>
				<view class="margin-tb-xs"><text class="f24 c99">出行日期:</text><text
						class="f24">{{orderInfo.travelTimePeriod&&orderInfo.travelTimePeriod.startTime?orderInfo.travelTimePeriod.startTime.slice(0,16):''}}出发</text>
				</view>
				<view class="flex align-center"><text class="f24 c99">集合地点:</text>
					<view class="f26 text-cut" style="width: 75%;">{{orderInfo.travelBaseInfo.assemblyPlace || ''}}</view>
				</view>
			</view>
		</view>
		<view class="phone-box">
			<view class="flex align-center">
				<image :src="qyInfo.userEntity&&qyInfo.userEntity.avatar?qyInfo.userEntity.avatar:'../../static/logo.png'"
					mode="aspectFill" style="border-radius: 50%;width: 80rpx;height: 80rpx;display: block;margin-right: 20rpx;">
				</image>
				<view class="">
					<view class="f28">{{qyInfo.name||'商户'}}</view>
					<view class="f24 c99">评分：{{qyInfo.rate||'4.96'}}({{qyInfo.rateNum||'0'}}人评)</view>
				</view>
			</view>
			<image src="/static/image/index/phone.png" mode="" style="width: 44rpx;height: 42rpx;" @click="callPhone()">
			</image>
		</view>
		<view class="activity_bm margin-top" v-if="orderInfo.status == 2">
			<view style="margin: auto;width: 300rpx;height: 300rpx;">
				<!-- #ifdef APP -->
				<up-qrcode :size="150" :val="orderInfo.orderNum"></up-qrcode>
				<!-- #endif -->
				<!-- #ifndef APP -->
				<up-qrcode :size="150" :val="orderInfo.orderNum" icon="/static/logo.png"></up-qrcode>
				<!-- #endif -->
			</view>
			<view class="f28 text-center margin-bottom margin-top" @click="copyData(orderInfo.orderNum)">
				{{orderInfo.orderNum||''}}
			</view>
			<view style="border-top: 1px solid #F2F2F2;"></view>
			<view class="flex justify-between align-center margin-top padding-lr-xs">
				<view class="f28">总金额</view>
				<view class="f28">
					<text class="f24 text-bold">￥</text>
					<text class="f32 text-bold">{{orderInfo.payMoney||'0'}}</text>
				</view>
			</view>
		</view>
		<view class="activity_bm" v-if="travelApplyInfoList&&travelApplyInfoList.length > 0">
			<view class="f28 text-bold">报名信息</view>
			<view class="flex margin-top" v-for="(item,index) in travelApplyInfoList" :key="index">
				<view class="f28" style="width: 30%;">报名人</view>
				<view class="f28">{{item.userName||'未知'}} {{maskIdCard(item.idCard)||'暂无'}}</view>
			</view>
		</view>
		<view class="activity_bm">
			<view class="f30 text-bold">预订人信息</view>
			<view class="flex margin-top justify-between">
				<view class="f28">姓名</view>
				<view class="f28 c99">{{orderInfo.consignee||'未知'}}</view>
			</view>
			<view class="flex margin-top justify-between" v-if="orderInfo.mobile">
				<view class="f28">联系方式</view>
				<view class="f28 c99">{{maskedPhone(orderInfo.mobile)||'暂无'}}</view>
			</view>
		</view>
		<view class="activity_bm">
			<view class="f30 text-bold">订单信息</view>
			<view class="flex margin-top justify-between">
				<view class="f28">订单总价</view>
				<view class="f28 c99">￥{{orderInfo.payMoney||'0'}}</view>
			</view>
			<view class="flex margin-top justify-between" v-if="orderInfo.points>0">
				<view class="f28">使用积分</view>
				<view class="f28 c99">{{orderInfo.points||'0'}}个</view>
			</view>
			<view class="flex margin-top justify-between" v-if="orderInfo.couponMoney>0">
				<view class="f28">优惠券抵扣</view>
				<view class="f28 c99">￥{{orderInfo.couponMoney||'0'}}</view>
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">订单编号</view>
				<view class="flex align-center" @click="copyData(orderInfo.orderNum)">
					<view class="f28 c99">{{orderInfo.orderNum||''}}</view>
					<up-icon name="file-text" color="#999999" size="18" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">下单时间</view>
				<view class="f28 c99">{{orderInfo.createTime||''}}</view>
			</view>
		</view>
		<view style="height: 130rpx;"></view>
		<view class="footer">
			<view class="flex justify-end" style="margin-right: 30rpx;" v-if="orderInfo.status == 1">
				<view class="orderBtnBack margin-left-sm" @click="showPay = true">去支付</view>
			</view>
			<view class="flex justify-end" style="margin-right: 30rpx;">
				<view class="orderBtnBor" v-if="orderInfo.status == 2" @click.stop="getOrderCan(item)">取消订单</view>
				<view class="orderBtnBor" v-if="orderInfo.status == 1" @click.stop="cancelOrder(item)">取消订单</view>
				<view class="orderBtnBack margin-left-sm"
					v-if="orderInfo.status == 5||orderInfo.status == 11||orderInfo.status == 2"
					@click.stop="routeGo('/subpackage/activity/activityDet?baseInfoId='+orderInfo.goodsId)">再来一单
				</view>
			</view>
			<!-- <view class="orderBtnBack_line" v-if="orderInfo.status == 2" @click="orderVerify">核销</view> -->
		</view>
		<!-- 支付 -->
		<up-popup :show="showPay" @close="showPay = false" round="15">
			<view class="activity_bm">
				<view class="f30 text-bold margin-bottom-lg">支付方式</view>
				<view class="flex align-center" style="margin: auto;margin-top: 20rpx;" v-for="(item, index) in payList"
					:key="index">
					<view class="">
						<image :src="item.image" mode=""
							style="width: 55rpx;height: 55rpx;margin-right: 20rpx;border-radius: 50rpx;">
						</image>
					</view>
					<up-radio-group v-model="payWay" iconPlacement="right" @change='selectWay(item.id)'>
						<up-radio :customStyle="{marginBottom: '8px'}" :label="item.name" :name="item.id" activeColor="#4CB6FF"
							inactiveColor="#272833">
						</up-radio>
					</up-radio-group>
				</view>
				<view style="display: flex;height: 100rpx;align-items: center;" class="justify-between">
					<view style="display: flex;width:80%;align-items: center;">
						<image src="/my/static/jb.png" style="width: 55rpx;height: 55rpx;border-radius: 50rpx;"></image>
						<view style="font-size: 30rpx;margin-left: 20rpx;width: 70%;color: #333333;">余额
						</view>
					</view>
					<view class="" @click='selectWay(6)'>
						<image src="/static/image/index/weixuanzhongyuanquan (2).png" mode=""
							style="width: 45rpx;height: 45rpx;border-radius: 50%;margin-right: -2rpx;" v-if="!isBalance"></image>
						<image src="/static/image/index/xuanzhong (1).png" mode="" v-if="isBalance"
							style="width: 45rpx;height: 45rpx;border-radius: 50%;margin-right: -2rpx;"></image>
					</view>
				</view>
				<view class="payBtn" @click="payOrder">
					确认支付
				</view>
			</view>
		</up-popup>
		<up-popup :show="showCancel" @close="showCancel = false" round="12">
			<view class="padding">
				<view class="text-bold" style="color: #333;">取消政策</view>
				<view class="margin-top" style="width: 100%;">
					<scroll-view scroll-y="true" class="scroll-Y">
						<view class="f28 text-bold margin-bottom" style="color: #333;">【用户违约规则】<text
								style="color: #999;font-weight: 400;">预订成功后，因用户原因取消订单的，费用扣除标准如下:</text></view>
						<view class=""
							style="border-radius: 12rpx;width:100%;margin: auto;background-color: #f5f9ff;overflow: hidden;">
							<view class="flex align-center justify-between padding-lr padding-tb-sm f26"
								style="background-color: #EEEEEE;color: #999;">
								<view class="gzItem">取消时间</view>
								<view class="gzItem">违约金(占订单总费用)</view>
							</view>
							<view class="flex align-center justify-between padding-lr padding-tb-sm f24" style="color: #999;"
								v-for="item in userGzList">
								<view class="gzItem">使用日期前{{item.days}}天 {{item.times.slice(0,6)}}{{item.rule == 1?'之前':'之后'}}</view>
								<view class="gzItem">{{item.amount * 100}}%</view>
							</view>
						</view>

						<view class="f28 text-bold margin-tb" style="color: #333;"><text
								style="color: #999;font-weight: 400;">{{userCanGz}}</text></view>
						<view class="f28 text-bold margin-bottom" style="color: #333;">【商家违约规则】<text
								style="color: #999;font-weight: 400;">预订成功后，因商家原因取消订单的，除全额退款外，还应向用户支付违约金(不可抗力除外)，标准如下:</text></view>
						<view class=""
							style="border-radius: 12rpx;width:100%;margin: auto;background-color: #f5f9ff;overflow: hidden;">
							<view class="flex align-center justify-between padding-lr padding-tb-sm f26"
								style="background-color: #EEEEEE;color: #999;">
								<view class="gzItem">取消时间</view>
								<view class="gzItem">违约金(占订单总费用)</view>
							</view>
							<view class="flex align-center justify-between padding-lr padding-tb-sm f24" style="color: #999;"
								v-for="item in shopGzList">
								<view class="gzItem">使用日期前{{item.days}}天 {{item.times.slice(0,6)}}{{item.rule == 1?'之前':'之后'}}</view>
								<view class="gzItem">{{item.amount * 100}}%</view>
							</view>
						</view>
						<view class="f28 text-bold margin-top" style="color: #333;"><text
								style="color: #999;font-weight: 400;">{{shopCanGz}}</text></view>
					</scroll-view>
				</view>
				<view class="payBtn" @click="cancelOrder(item)">
					确认取消
				</view>
			</view>
		</up-popup>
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
	const {
		proxy
	} = getCurrentInstance();
	const logo = ref('/static/logo.png');
	// 订单详情
	const orderInfo = reactive({})
	// 订单ID
	const orderId = ref('');
	// 报名人列表
	const travelApplyInfoList = reactive([]);
	// 企业信息
	const qyInfo = reactive({});
	// 支付弹框
	const showPay = ref(false);
	// 是否选中展示零钱支付
	const isBalance = ref(false)
	const payWay = ref('');
	const providerList = reactive([]);
	const payList = reactive([])


	const priceKc = ref(0);
	const priceSy = ref(0);
	// 获取违约金额
	const getOrderCan = () => {
		let order = {
			type: 1, //1=用户 2=商家
			travelStartTime: orderInfo.travelTimePeriod.startTime
		}
		proxy.$http.get('/app/breachPolicy/getRate', order).then(res => {
			if (res.code == 0) {
				showCancel.value = true

				const payMoney = Number(orderInfo.payMoney) || 0;
				const penaltyRate = Number(res.data) || 0; // 如 0.05

				// 计算扣除的违约金（保留2位小数）
				const deductedAmount = Number((payMoney * penaltyRate).toFixed(2));

				// 计算剩余到账金额（保留2位小数）
				const remainingAmount = Number((payMoney - deductedAmount).toFixed(2));


				priceKc.value = deductedAmount; // 扣除的违约金
				priceSy.value = remainingAmount; // 剩余到账金额
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	// 取消订单
	const cancelOrder = () => {
		showCancel.value = false
		let data = {};
		let modalContent = '';
		if (orderInfo.status == 1) {
			data.orderId = orderInfo.id
			modalContent = '确定取消当前订单吗？'
		} else {
			data.orderId = orderInfo.id
			modalContent = '取消当前订单预计扣除' + priceKc.value + '元,剩余返回金额预计为' + priceSy.value + '元,具体以实际到账为准。'
		}
		uni.showModal({
			title: '提示',
			content: modalContent,
			success: function(res) {
				if (res.confirm) {
					uni.showLoading({
						title: '请稍后...'
					})
					proxy.$http.get('/app/order/cancel', data).then(res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '取消成功',
								icon: 'none'
							})
							setTimeout(() => {
								getOrderInfo()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
					console.log('用户点击确定');
				} else if (res.cancel) {
					console.log('用户点击取消');
				}
			}
		});
	};
	// 订单支付
	const payOrder = () => {
		uni.showLoading({
			title: '支付中...'
		})
		if (payWay.value === 1 || payWay.value === 2 || payWay.value === 3) { //：微信支付
			let wxpay = {
				userId: uni.getStorageSync('userId'),
				businessType: 'order', //业务类型 vip: 购买会员 recharge: 充值余额 order: 订单 publishNum: 发布次数
				redirectUri: 'subpackage/order/orderuse',
				amount: orderInfo.payMoney,
				tradeType: '', //支付类型  应用：APP 网页：WEB 小程序：JSAPI
				wxPayParam: {
					tradeType: '', //交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付
					openId: uni.getStorageSync('openId'),
					clientId: 19
				},
				extensions: {
					orderNo: orderInfo.orderNum
				}
			}
			// #ifdef H5
			wxpay.tradeType = 'WEB'
			wxpay.wxPayParam.tradeType = 'WEB'
			proxy.$http.postJson('/app/wxpay/pay', wxpay).then(red => {
				callPay(red);
			});
			// #endif
			// #ifdef APP-PLUS
			wxpay.tradeType = 'APP'
			wxpay.wxPayParam.tradeType = 'APP'
			proxy.$http.postJson('/app/wxpay/pay', wxpay).then(red => {
				console.log(red, "red.datared.data")
				console.log(wxpay, "wxpaywxpaywxpay")
				setPayment('wxpay', red.data);
			});
			// #endif
			// #ifdef MP-WEIXIN
			wxpay.tradeType = 'JSAPI'
			wxpay.wxPayParam.tradeType = 'JSAPI'
			proxy.$http.postJson('/app/wxpay/pay', wxpay).then(red => {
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
							showPay.value = false
							getOrderInfo()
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
		} else if (payWay.value === 4 || payWay.value === 5) { //4：支付宝支付
			let alipay = {
				userId: uni.getStorageSync('userId'),
				businessType: 'order', //业务类型 vip: 购买会员 recharge: 充值余额 order: 订单 publishNum: 发布次数
				redirectUri: '/subpackage/order/orderuse',
				amount: orderInfo.payMoney,
				tradeType: '', //支付类型  应用：APP 网页：WEB 小程序：JSAPI
				aliPayParam: {
					tradeType: '', //交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付
					openId: uni.getStorageSync('openId'),
					clientId: 19
				},
				extensions: {
					ordersId: orderInfo.id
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
				redirectUri: '/subpackage/order/orderuse',
				amount: orderInfo.payMoney,
				userId: uni.getStorageSync('userId'),
				extensions: {
					ordersId: orderInfo.id,
					orderNo: orderInfo.orderNum
				},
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
			proxy.$http.postJson('/app/localpay/pay', localpayData).then(red => {
				uni.hideLoading()
				if (red.code == 0) {
					setTimeout(function() {
						showPay.value = false
						getOrderInfo()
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
					uni.showToast({
						title: '支付成功'
					});
					uni.hideLoading();
					setTimeout(function() {
						showPay.value = false
						getOrderInfo()
					}, 1000);
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};
	const setPayment = (name, order) => {
		let paymentData = {};
		if (name === 'wxpay') {
			paymentData = {
				appid: order.appId, // 微信开放平台 - 应用 - AppId，注意和微信小程序、公众号 AppId 可能不一致
				noncestr: order.nonceStr, // 随机字符串
				package: order.packageValue, // 固定值
				partnerid: order.partnerId, // 微信支付商户号
				prepayid: order.prepayId, // 统一下单订单号
				timestamp: order.timeStamp, // 时间戳（单位：秒）
				sign: order.sign // 签名，这里用的 MD5/RSA 签名}
			}
		} else {
			paymentData = order
		}
		uni.requestPayment({
			provider: name,
			orderInfo: paymentData, //微信、支付宝订单数据
			success: function(res) {
				uni.hideLoading();
				uni.showToast({
					title: '支付成功'
				});
				setTimeout(function() {
					showPay.value = false
					getOrderInfo()
				}, 1000);
			},
			fail: function(err) {
				uni.hideLoading();
			}
		});
	};
	const selectWay = (id) => {
		payWay.value = id;
		if (id == 6) {
			isBalance.value = true
		} else {
			isBalance.value = false
		}
		console.log(payWay.value, 'payWay.value ')
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	// 获取订单列表
	const getOrderInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			orderId: orderId.value,
			// 订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）
		};
		proxy.$http.get('/app/order/info', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				Object.assign(orderInfo, res.data)
				// 复制报名人列表
				if (res.data.travelApplyInfoList && res.data.travelApplyInfoList.length > 0) {
					travelApplyInfoList.splice(0, travelApplyInfoList.length, ...res.data.travelApplyInfoList)
				}
				// 获取企业信息
				if (orderInfo.travelBaseInfo.publisherId) {
					firmInfo()
				}
				console.log(travelApplyInfoList, 'travelApplyInfoList')
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 获取企业信息
	const firmInfo = () => {
		let data = {
			userId: orderInfo.travelBaseInfo.publisherId
		}
		proxy.$http.get('/app/firm/getInfoByUserId', data).then(res => {
			if (res.code == 0) {
				Object.assign(qyInfo, res.data)
				console.log(qyInfo, "qyInfoqyInfoqyInfo")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 拨打电话
	const callPhone = (data) => {
		uni.makePhoneCall({
			phoneNumber: qyInfo.phone
		});
		console.log('即将拨打号码：114');
		// uni.makePhoneCall({
		// 	phoneNumber: '114', // 仅为示例
		// 	success: () => {
		// 		console.log('拨号成功，用户已进入拨号界面');
		// 	},
		// 	fail: (err) => {
		// 		console.error('拨号失败:', err);
		// 	}
		// });
	};
	// 复制内容
	const copyData = (data) => {
		uni.setClipboardData({
			data: data,
			success: r => {
				uni.showToast({
					title: '复制成功'
				})
			}
		});
	};
	// 身份证号隐藏
	const maskIdCard = (card) => {
		if (card.length <= 4) return card;
		return '*'.repeat(card.length - 4) + card.slice(-4);
	};
	// 手机号隐藏
	const maskedPhone = (phone) => {
		const val = phone;
		if (val.length < 7) return val;
		return val.slice(0, 3) + '****' + val.slice(-4);
	};
	// 订单状态
	const orderStatusText = (val) => {
		// 1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价 11已核销 12超时未支付
		switch (val) {
			case 1:
				return '待支付';
			case 2:
				return '待出行';
			case 3:
				return '已发货';
			case 4:
				return '已收货';
			case 5:
				return '已取消';
			case 6:
				return '退款中';
			case 7:
				return '已退款';
			case 10:
				return '已评价';
			case 11:
				return '已使用';
			case 12:
				return '支付超时';
		}
	};

	const orderStatusTextLong = (val) => {
		// 1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价
		switch (val) {
			case 1:
				return '订单还未支付,请尽快支付';
			case 2:
				return '订单预订成功祝你旅行愉快';
			case 3:
				return '订单预订成功祝你旅行愉快';
			case 4:
				return '订单预订成功祝你旅行愉快';
			case 5:
				return '订单已取消，请重新预定';
			case 6:
				return '售后中，请等待商家处理';
			case 7:
				return '订单已退款，售后已完成';
			case 10:
				return '订单预订成功祝你旅行愉快';
			case 11:
				return '订单预订成功祝你旅行愉快';
			case 12:
				return '支付已超时，请重新预定';
		}
	};
	// 取消弹框
	const showCancel = ref(false);
	const shopGzList = reactive([]);
	const userGzList = reactive([]);
	// 取消规则
	const breachPolicy = () => {
		proxy.$http.postJson('/app/breachPolicy/page', {
			type: ''
		}).then(res => {
			if (res.code == 0) {
				userGzList.length = 0
				shopGzList.length = 0
				res.data.records.map(item => {
					if (item.type == 1) {
						userGzList.push(item)
					} else {
						shopGzList.push(item)
					}
				})
				console.log(userGzList, "userGzList")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const userCanGz = ref('');
	const shopCanGz = ref('');
	onLoad(option => {
		if (uni.getStorageSync('token')) {
			if (option.orderId) {
				orderId.value = option.orderId
				getOrderInfo()
			}
		}
		breachPolicy()
		// 用户取消规则说明
		proxy.$http.get('/app/common/type/449').then(res => {
			if (res.code == 0 && res.data.value) {
				userCanGz.value = res.data.value
			}
		})
		// 企业取消规则说明
		proxy.$http.get('/app/common/type/450').then(res => {
			if (res.code == 0 && res.data.value) {
				shopCanGz.value = res.data.value
			}
		})
		// #ifdef MP-WEIXIN
		payList.splice(0, payList.length);
		payWay.value = 3;
		let data = [];
		let data1 = [{
			id: 3,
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
			id: 4,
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
			payWay.value = 2;
			let data1 = [{
				id: 2,
				image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
				name: '微信'
			}]
			payList.splice(0, payList.length, ...data1)
		} else {
			payWay.value = 5;
			let data1 = [{
				id: 5,
				image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
				name: '支付宝'
			}]
			payList.splice(0, payList.length, ...data1)
		}
		// #endif
	});
	onShow(() => {});
</script>

<style lang="scss" scoped>
	page {
		background-color: #F5F5F5;
	}

	.scroll-Y {
		height: 800rpx;
	}

	.payBtn {
		width: 100%;
		background-color: #4CB6FF;
		font-size: 32rpx;
		color: #FFFFFF;
		text-align: center;
		border-radius: 12rpx;
		height: 80rpx;
		line-height: 80rpx;
		margin-top: 30rpx;
	}

	:deep().u-radio {
		color: #333333;
		width: 100%;
	}

	:deep().u-radio__icon-wrap {
		border-color: #CCCCCC !important;
	}

	.orderBtnBor {
		border-radius: 32rpx;
		border: solid 2rpx #999999;
		width: 190rpx;
		height: 65rpx;
		font-size: 32rpx;
		line-height: 60rpx;
		text-align: center;
	}

	.orderBtnBack_line {
		color: #FFFFFF;
		border-radius: 12rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: calc(100% - 60rpx);
		height: 70rpx;
		font-size: 32rpx;
		line-height: 70rpx;
		margin: auto;
		text-align: center;
	}

	.orderBtnBack {
		color: #FFFFFF;
		border-radius: 32rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: 190rpx;
		height: 70rpx;
		font-size: 32rpx;
		line-height: 70rpx;
		text-align: center;
	}

	.footer {
		background-color: #FFFFFF;
		position: fixed;
		padding: 14rpx 0;
		bottom: 0;
		width: 100%;
		margin: auto;
		display: flex;
		justify-content: flex-end;
	}

	.orderBtnBor {
		border-radius: 32rpx;
		border: solid 2rpx #999999;
		width: 170rpx;
		height: 60rpx;
		font-size: 24rpx;
		line-height: 60rpx;
		text-align: center;
	}

	.phone-box {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		padding: 20rpx 20rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-top: 15rpx;
	}

	.orderBtnBack {
		color: #FFFFFF;
		border-radius: 32rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: 170rpx;
		height: 65rpx;
		font-size: 24rpx;
		line-height: 65rpx;
		text-align: center;
	}

	.activity-box {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		margin-top: 15rpx;
		display: flex;
		justify-content: space-between;
		padding: 25rpx 20rpx;
		align-items: center;
	}

	.activity_bm {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		margin-top: 15rpx;
		padding: 30rpx 20rpx;
	}

	.activity_det {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		margin-top: 15rpx;
		display: flex;
		justify-content: space-between;
		padding: 25rpx 20rpx;
		align-items: center;
	}

	.orderList {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		margin-bottom: 20rpx;
	}
</style>