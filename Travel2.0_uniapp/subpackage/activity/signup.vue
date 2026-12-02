<template>
	<view>
		<view class="activity_det" v-if="Object.keys(baseInfo).length > 0">
			<image :src="baseInfo.imgUrl?baseInfo.imgUrl:'/static/logo.png'" mode="aspectFill"
				style="width: 170rpx;height: 170rpx;border-radius: 24rpx;"></image>
			<view style="width: calc(100% - 190rpx);">
				<view class="text-cut2 f28">{{baseInfo.title||''}}</view>
				<view style="margin: 5rpx 0;"><text class="f24 c99">出行日期:</text><text
						class="f24">{{timePeriodInfo.startTime.slice(0,10)}}出发</text></view>
				<view class="CF33"><text class="f24 text-bold">￥</text><text
						class="f38 text-bold">{{baseInfo.price || '0'}}</text><text class="f24">起</text></view>
			</view>
		</view>
		<view class="activity_bm" v-for="(item,index) in bmList" :key="index">
			<view class="f28 text-bold">报名信息{{index+1}}</view>
			<view class=" margin-top-lg">
				<view class="flex margin-top-lg justify-between">
					<input type="text" :placeholder="item.placeholderName" class="f28" v-model="item.userName" />
					<image src="/static/image/mdd/add.png" mode="" style="width: 39rpx;height: 39rpx;" @click="addsign"
						v-if="item.isadd == true"></image>
					<view class="f28" style="color: #4CB6FF;" v-else @click="cancelsign(index)">取消</view>
				</view>
				<view class="flex justify-between margin-top">
					<view class="f28">
						<input type="idcard" :placeholder="item.placeholder" class="f28" v-model="item.idCard" />
					</view>
					<view class="f28">
						<input type="number" :placeholder="item.placeholderPhone" class="f28" maxlength="11" v-model="item.phone"
							style="text-align: right;" />
					</view>
				</view>
			</view>
		</view>
		<view class="activity_bm">
			<view class="f30 text-bold">预订人信息</view>
			<view class="flex margin-top justify-between">
				<view class="f28">姓名</view>
				<input type="text" placeholder="预订人姓名" class="f28" v-model="consignee" style="text-align: right;" />
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">联系方式</view>
				<input type="number" placeholder="预订人联系方式" class="f28" maxlength="11" v-model="mobile"
					style="text-align: right;" />
			</view>
		</view>
		<view class="activity_bm">
			<view class="flex justify-between">
				<view class="f28">优惠券</view>
				<view class="flex align-center"
					@click="routeGo(`/my/ticket/myList?price=`+baseInfo.price +'&couponId='+discountId)">
					<view class="f28 c99" v-if="CouponNumber == 0">暂无优惠券可用</view>
					<view class="f28 CF33" v-if="CouponNumber > 0&&discountAmount==0">你有{{CouponNumber}}张优惠券</view>
					<view class="f28 CF33" v-else-if="discountAmount>0">-{{discountAmount}}元</view>
					<image src="../../static/image/my/right.png" mode="" style="width: 14rpx;height: 15rpx;margin-left: 6rpx;">
					</image>
				</view>
			</view>
			<view class="flex margin-top justify-between">
				<view class="f28">积分抵扣</view>
				<view class="flex align-center">
					<view class="f28 c99" v-if="points == 0">暂无积分可用</view>
					<view class="f28 CF33" v-if="points > 0&&isUse==false" @click="showJf">你有{{points}}积分可用</view>
					<view class="f28 CF33" v-else-if="isUse==true" @click="showJf">-{{pointsDk}}元</view>
					<image src="../../static/image/my/right.png" mode="" style="width: 14rpx;height: 15rpx;margin-left: 6rpx;">
					</image>
				</view>
			</view>
			<view style="border-top: 1px solid #F2F2F2;margin-top: 20rpx;"></view>
			<view class="flex margin-top-sm justify-between align-center">
				<view class="f24 c99">合计</view>
				<view class="CF33"><text class="f24 text-bold">￥</text><text class="f38 text-bold">{{finalAmount ||'0'}}</text>
				</view>
			</view>
		</view>
		<view class="activity_bm">
			<view class="f30 text-bold margin-bottom-lg">支付方式</view>
			<view class="flex align-center" style="margin: auto;margin-top: 20rpx;" v-for="(item, index) in payList"
				:key="index">
				<view class="">
					<image :src="item.image" mode="" style="width: 55rpx;height: 55rpx;margin-right: 20rpx;border-radius: 50rpx;">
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
					<image src="/my/static/jb.png" style="width: 55rpx;height: 55rpx;margin-right: 20rpx;border-radius: 50rpx;">
					</image>
					<view style="font-size: 30rpx;width: 70%;color: #333333;">余额
					</view>
				</view>
				<view class="" @click='selectWay(6)'>
					<image src="/static/image/index/weixuanzhongyuanquan (2).png" mode=""
						style="width: 45rpx;height: 45rpx;border-radius: 50%;margin-right: -2rpx;" v-if="payWay != 6"></image>
					<image src="/static/image/index/xuanzhong (1).png" mode="" v-if="payWay === 6"
						style="width: 45rpx;height: 45rpx;border-radius: 50%;margin-right: -2rpx;"></image>
				</view>
			</view>
		</view>
		<view class="flex flex-wrap "
			style="width: calc(100% - 60rpx);margin: auto;margin-top: 40rpx;align-items: baseline;">
			<view class="">
				<up-checkbox labelSize="12" shape="circle" label="我已阅读并同意" name="agree" usedAlone v-model:checked="aloneChecked"
					@change="checkboxChange">
				</up-checkbox>
			</view>
			<navigator @click="routeGo('/settingViews/about?type=433')" style="font-size: 24rpx;">《旅游服务协议》</navigator>
			<navigator @click="routeGo('/settingViews/about?type=434')" style="font-size: 24rpx;">《货费用说明及报名须知》</navigator>
			<navigator @click="routeGo('/settingViews/about?type=435')" style="font-size: 24rpx;">《中国公民国内旅游文明行为公约》</navigator>
		</view>
		<view style="height: 140rpx;"></view>
		<view class="footer">
			<view class="flex margin-top align-center margin-left margin-bottom-sm">
				<view class="f24">总费用：</view>
				<view class="CF33"><text class="f28 text-bold">￥</text><text class="f38 text-bold">{{finalAmount||'0'}}</text>
				</view>
			</view>
			<view class="orderBtnBack margin-right " @click="payMoney">支付</view>
		</view>
		<up-modal :show="showJfModal" :title="'你有'+points+'个积分'" :showConfirmButton="false" width="280">
			<view class="slot-content">
				<view class="f24 text-center">
					可用<text style="color: #FF3333;">{{points}}</text>个积分抵扣<text style="color: #FF3333;">{{pointsDk}}元</text>
				</view>
				<view class="flex align-center justify-end margin-top-xl">
					<view class="orderBtnBor" @click="noUse">不使用</view>
					<view class="BtnFooter margin-left" @click="confirmDk">确认抵扣</view>
				</view>
			</view>
		</up-modal>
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
		onReachBottom,
		onReady,
		onPageScroll
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js';
	import {
		test
	} from '../../uni_modules/uview-plus';
	const {
		proxy
	} = getCurrentInstance();
	const payWay = ref('');
	const isBalance = ref(false)
	const bmList = reactive([{
		placeholderName: '姓名',
		placeholder: '身份证号',
		placeholderPhone: '手机号',
		isadd: true,
		idCard: '',
		userName: '',
		phone: ''
	}]);
	const providerList = reactive([]);
	const payList = reactive([])
	const checkboxValue1 = reactive([]);
	const titles = ref('')
	const content = ref('')
	const jfshow = ref(false);
	const aloneChecked = ref(false); //协议选择
	// 报名人信息数组
	const travelApplyInfoList = reactive([{
		placeholderName: '姓名',
		placeholder: '身份证号',
		placeholderPhone: '手机号',
		isadd: true,
		idCard: '',
		userName: '',
		timePeriodId: 11
	}]);
	// 团游id
	const baseInfoId = ref(null);
	// 团游信息
	const baseInfo = reactive({});
	// 预约人姓名
	const consignee = ref('');
	// 预约人电话
	const mobile = ref('');
	// 优惠券数量
	const CouponNumber = ref(0);
	// 积分弹框
	const showJfModal = ref(false);
	// 积分数量
	const points = ref(0);
	// 积分抵扣金额
	const pointsDk = ref(0);
	// 优惠券ID
	const discountId = ref('');
	// 优惠券金额
	const discountAmount = ref(0);
	// 是否使用积分
	const isUse = ref(false);
	// 应付金额
	const totalAmount = ref(0);
	// 上个页面选择的旅行日期
	const timePeriodId = ref('');

	const checkboxChange = (n) => {
		aloneChecked.value = n
	};
	// 计算应付金额
	const finalAmount = computed(() => {
		totalAmount.value = baseInfo.price * bmList.length
		const coupon = discountAmount.value || 0;
		let points = 0;
		if (isUse.value == true) {
			points = pointsDk.value;
		} else {
			points = 0;
		}
		let lastPrice = totalAmount.value - coupon - points
		if (lastPrice <= 0) {
			uni.showToast({
				title: '订单最低支付0.01',
				icon: "none"
			})
		}

		return lastPrice > 0 ? lastPrice.toFixed(2) : 0.01;
	});
	// 支付
	const payMoney = () => {
		if (bmList.length == 0) {
			uni.showToast({
				title: '请填写报名人信息',
				icon: "none"
			})
			return
		}
		let bmrList = travelApplyInfoList
		bmrList = bmList.map(({
			placeholderName,
			placeholder,
			placeholderPhone,
			isadd,
			...rest
		}) => rest);
		// const isSave = allFieldsHaveValues(bmrList);
		// if (isSave == true) {
		// 	uni.showToast({
		// 		title: '请填写报名人信息',
		// 		icon: "none"
		// 	})
		// }
		let reg = /^[1-9]\d{5}(18|19|20)\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/;
		for (let item of bmrList) {
			if (!item.userName) {
				uni.showToast({
					title: '请填写第' + (bmrList.indexOf(item) + 1) + '位报名人姓名',
					icon: "none",
					duration: 3000
				});
				return;
			}
			if (!item.idCard) {
				uni.showToast({
					title: '请填写第' + (bmrList.indexOf(item) + 1) + '位报名人身份证号',
					icon: "none",
					duration: 3000
				});
				return;
			}
			if (!reg.test(item.idCard)) {
				uni.showToast({
					title: '请检查第' + (bmrList.indexOf(item) + 1) + '位报名人身份证号是否正确',
					icon: "none",
					duration: 3000
				});
				return;
			}
			if (!item.phone) {
				uni.showToast({
					title: '请填写第' + (bmrList.indexOf(item) + 1) + '位报名人手机号',
					icon: "none",
					duration: 3000
				});
				return;
			}
		}

		if (!consignee.value) {
			uni.showToast({
				title: '请填写预定人姓名',
				icon: "none",
				duration: 3000
			})
			return
		}
		if (!mobile.value) {
			uni.showToast({
				title: '请填写预定人手机号',
				icon: "none",
				duration: 3000
			})
			return
		}
		if (mobile.value.length != 11) {
			uni.showToast({
				title: '请填写正确的预定人手机号',
				icon: "none",
				duration: 3000
			})
			return
		}
		if (!payWay.value) {
			uni.showToast({
				title: '请选择支付方式',
				icon: "none",
				duration: 3000
			})
			return
		}
		if (aloneChecked.value == false) {
			uni.showToast({
				title: '请阅读并同意《旅游服务协议》《货费用说明及报名须知》《中国公民国内旅游文明行为公约》',
				icon: "none",
				duration: 3000
			})
			return
		}

		let data = {
			timePeriodId: timePeriodId.value, //上个页面选的旅游时间段
			travelApplyInfoList: bmrList, //报名人
			couponMoney: discountAmount.value, //优惠券金额
			userCouponsId: discountId.value,
			orderType: 1,
			payableAmount: finalAmount.value, //应付金额
			goodsId: baseInfoId.value,
			payWay: payWay.value, //支付方式（1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱）
			userId: uni.getStorageSync('userId'),
			consignee: consignee.value,
			mobile: mobile.value,
			number: 1,
			payMoney: finalAmount.value, //支付金额
			price: baseInfo.price,
			points: userPointsNum.value
		};
		let userId = uni.getStorageSync('userId');
		console.log(data, 'data')
		proxy.$http.postJson('/app/order/save', data).then(res => {
			if (res.code == 0) {
				uni.showLoading({
					title: '支付中...'
				})
				if (payWay.value === 1 || payWay.value === 2 || payWay.value === 3) { //：微信支付
					let wxpay = {
						userId: uni.getStorageSync('userId'),
						businessType: 'order', //业务类型 vip: 购买会员 recharge: 充值余额 order: 订单 publishNum: 发布次数
						redirectUri: '/subpackage/order/index',
						amount: finalAmount.value,
						tradeType: '', //支付类型  应用：APP 网页：WEB 小程序：JSAPI
						wxPayParam: {
							tradeType: '', //交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付
							openId: uni.getStorageSync('openId'),
							clientId: 19,
							orderNo: res.data.orderNum,
							ordersId: res.data.id,
						},
						extensions: {
							ordersId: res.data.id,
							orderNo: res.data.orderNum,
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
						console.log(wxpay, "wxpaywxpaywxpay")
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
									if (uni.getStorageSync('taskId')) {
										completedTask();
									}
									uni.redirectTo({
										url: '/subpackage/order/index'
									});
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
				} else if (payWay.value === 4 || payWay.value === 5) { //4：支付宝支付
					let alipay = {
						userId: uni.getStorageSync('userId'),
						businessType: 'order', //业务类型 vip: 购买会员 recharge: 充值余额 order: 订单 publishNum: 发布次数
						redirectUri: '/subpackage/order/index',
						amount: finalAmount.value,
						tradeType: '', //支付类型  应用：APP 网页：WEB 小程序：JSAPI
						aliPayParam: {
							tradeType: '', //交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付
							openId: uni.getStorageSync('openId'),
							clientId: 19,
							orderNo: res.data.orderNum,
							ordersId: res.data.id,
						},
						extensions: {
							ordersId: res.data.id,
							orderNo: res.data.orderNum,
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
						redirectUri: '/subpackage/order/index',
						amount: finalAmount.value,
						userId: uni.getStorageSync('userId'),
						extensions: {
							ordersId: res.data.id,
							orderNo: res.data.orderNum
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
					console.log(localpayData, "localpayData")
					// return
					proxy.$http.postJson('/app/localpay/pay', localpayData).then(red => {
						if (red.code == 0) {
							setTimeout(function() {
								if (uni.getStorageSync('taskId')) {
									completedTask();
								}
								uni.redirectTo({
									url: '/subpackage/order/index'
								});
							}, 1000);
						} else {
							uni.showToast({
								title: red.msg,
								icon: "none",
							})
							setTimeout(function() {
								uni.redirectTo({
									url: '/subpackage/order/index'
								});
							}, 1000);
						}
					});
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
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
					setTimeout(function() {
						if (uni.getStorageSync('taskId')) {
							completedTask();
						}
						uni.redirectTo({
							url: '/subpackage/order/index'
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
		uni.requestPayment({
			provider: name,
			orderInfo: orderObj, //微信、支付宝订单数据
			success: function(res) {
				uni.hideLoading();
				uni.showToast({
					title: '支付成功'
				});
				setTimeout(function() {
					if (uni.getStorageSync('taskId')) {
						completedTask();
					}
					uni.redirectTo({
						url: '/subpackage/order/index'
					});
				}, 1000);
			},
			fail: function(err) {
				uni.hideLoading();
			}
		});
	};
	// 完成积分任务
	const completedTask = () => {
		let data = {
			taskId: uni.getStorageSync('taskId'),
			userId: uni.getStorageSync('userId'),
		};
		proxy.$http.postT('/app/pointsTask/completedTask', data).then(res => {
			uni.removeStorageSync('taskId')
			uni.removeStorageSync('taskUserId')
		})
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
	// 不使用积分抵扣
	const noUse = () => {
		showJfModal.value = false
		isUse.value = false
	};
	// 确认抵扣积分
	const confirmDk = () => {
		isUse.value = true
		showJfModal.value = false
		userPointsNum.value = points.value
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const addsign = () => { //添加报名人

		// 团购人数减去已报名人数
		let num = Number(baseInfo.number) - Number(timePeriodInfo.currNum)
		console.log(num, "numnumnum")
		if (Number(bmList.length) < num) {
			let item = {
				placeholderName: '姓名',
				placeholder: '身份证号',
				placeholderPhone: '手机号',
				isadd: true,
				idCard: '',
				userName: '',
				timePeriodId: timePeriodId.value
			}
			bmList.push(item)
			bmList.map((item, index) => {
				console.log(bmList.length == baseInfo.number, "bmList.length == timePeriodInfo.currNum")
				// console.log(bmList.length, "bmList.lengthbmList.length")
				// console.log(timePeriodInfo.currNum, "timePeriodInfo.currNum")
				// if (bmList.length == baseInfo.number) {
				// 	item.isadd = false
				// } else {
				if (index != bmList.length - 1) {
					item.isadd = false
				}
				// }

			})
			console.log(travelApplyInfoList, "travelApplyInfoList")
			console.log(bmList, "bmList")
		} else {
			let title = '';
			if (timePeriodInfo.currNum > 0) {
				title = '当前团游成团人数最多为' + baseInfo.number + '人，已报名' + timePeriodInfo.currNum + '人'
			} else {
				title = '当前团游成团人数最多为' + baseInfo.number + '人'
			}
			uni.showToast({
				title: title,
				icon: 'none'
			})
		}
	};
	const cancelsign = (index) => { //删除报名人
		bmList.splice(index, 1)
		// bmList.map((item, index) => {
		// 	if (index != bmList.length - 1) {
		// 		item.isadd = false
		// 	}
		// })
	};
	const showJf = () => { //显示弹框
		showJfModal.value = true
		console.log('放大', showJf.value)
	};
	// 保存订单
	const saveOrder = () => {
		let data = {
			baseInfoId: baseInfoId.value,
			points: points.value
		};
		proxy.$http.get('/app/order/save', data).then(res => {
			if (res.code == 0) {
				Object.assign(baseInfo, res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	// 获取团游详情
	const getBaseInfo = () => {
		let data = {
			baseInfoId: baseInfoId.value
		};
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/baseInfo/info', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				Object.assign(baseInfo, res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	const userPointsNum = ref(0);
	// 获取用户积分数量
	const getUserInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/user/getUserInfoById', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				points.value = res.data.points
				//积分抵扣金额百分比
				proxy.$http.get('/app/common/type/424').then(red => {
					if (red.code == 0 && red.data.value) {
						// if (red.data.value < 100) {
						// 	pointsDk.value = 0
						// } else {
						pointsDk.value = (points.value / red.data.value).toFixed(2)
						// }
					}
				})
			} else {
				userInfo = {}
			}
		})
	};
	// 获取用户优惠券列表
	const getCouponList = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			page: 1,
			limit: 10,
			status: 0
		};
		proxy.$http.get('/app/couponUser/list', data).then(res => {
			if (res.code == 0) {
				CouponNumber.value = res.data.total
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	// 判断数组对象中的字段是否有值
	const allFieldsHaveValues = (array) => {
		// 遍历数组中的每个对象
		for (let obj of array) {
			// 对象的每个属性进行检查
			for (let key in obj) {
				// 如果是基本类型或者对象为空（包括空字符串、null、undefined）
				if (!obj[key] && typeof obj[key] !== 'boolean') {
					// 允许布尔值通过，因为false是一个有效值
					return false;
				}
				// 如果属性值本身是一个对象或数组，则递归检查
				if (typeof obj[key] === 'object' && obj[key] !== null) {
					if (Array.isArray(obj[key])) {
						// 如果是数组，检查数组内的每个元素
						if (!obj[key].every(item => item)) {
							return false;
						}
					} else {
						// 如果是对象，递归调用此函数
						if (!allFieldsHaveValues([obj[key]])) {
							return false;
						}
					}
				}
			}
		}
		return true;
	};
	const bmNum = ref(0);
	const timePeriodInfo = reactive({});
	onLoad(option => {
		if (uni.getStorageSync('token')) {
			if (option.baseInfoId) {
				baseInfoId.value = option.baseInfoId
				getBaseInfo()
				getCouponList()
				getUserInfo()
			}
			if (option.timePeriodId) {
				timePeriodId.value = option.timePeriodId
			}
			if (option.timePeriodInfo) {
				Object.assign(timePeriodInfo, JSON.parse(decodeURIComponent(option.timePeriodInfo)))

			}
			console.log(timePeriodInfo, "timePeriodInfotimePeriodInfo")
		}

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
	onShow(() => {
		uni.$once('getDiscountId', data => {
			discountId.value = data.discountId
			discountAmount.value = data.price
		})
	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>
<style lang="scss" scoped>
	page {
		background-color: #F5F5F5;
	}

	.orderBtnBor {
		border-radius: 32rpx;
		width: 220rpx;
		height: 60rpx;
		font-size: 24rpx;
		line-height: 60rpx;
		text-align: center;
		background-color: #F0F0F0;
		color: #999999;
	}

	.BtnFooter {
		color: #FFFFFF;
		border-radius: 32rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: 220rpx;
		height: 65rpx;
		font-size: 24rpx;
		line-height: 65rpx;
		text-align: center;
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

	:deep() .navigator-wrap {
		color: #4CB6FF;
		font-size: 24rpx;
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

	.footer {
		background-color: #FFFFFF;
		position: fixed;
		padding: 14rpx 0;
		bottom: 0;
		width: 100%;
		margin: auto;
		display: flex;
		justify-content: space-between;
		align-items: baseline;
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


	.activity_bm {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		margin-top: 15rpx;
		padding: 30rpx 20rpx;
		padding-top: 40rpx;
	}

	.activity_det {
		background-color: #FFFFFF;
		width: calc(100% - 80rpx);
		margin: auto;
		border-radius: 24rpx;
		display: flex;
		justify-content: space-between;
		padding: 25rpx 20rpx;
		align-items: center;
		/* #ifdef MP-WEIXIN */
		// margin-top: 26%;
		margin-top: 15rpx;
		/* #endif */
		/* #ifdef APP */
		margin-top: 15rpx;
		/* #endif */
		/* #ifdef H5 */
		margin-top: 4%;
		/* #endif */
	}

	.orderList {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		margin-bottom: 20rpx;
	}
</style>