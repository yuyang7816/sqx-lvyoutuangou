<template>
	<view>
		<view
			style="width: calc(100% - 60rpx);height: 130rpx;background: #FFFFFF;margin: auto;margin-top: 20rpx; padding: 10rpx;border-radius: 20rpx;"
			@tap='goEditAddress' v-if="isExpress === 1">
			<view style="display: flex;margin: 10rpx 0 0 20rpx;">
				<image src="/static/image/my/addressIcon.png" style="width: 70rpx; height: 70rpx;margin-top: 10rpx;"
					mode="aspectFill">
				</image>
				<view style="margin-left: 20rpx;width: 80%;" v-if="checkAddress">
					<view style="display: flex;">
						<view style="font-size: 32rpx;color: #333333;width: 60%;">{{consignee}}</view>
						<view style="font-size: 28rpx;color: #999999;margin-left: 10rpx;">{{mobile}}</view>
					</view>
					<view v-if="consignee"
						style="margin-top: 10rpx;font-size: 30rpx;color: #333333;width: 90%; white-space: nowrap;overflow: hidden;text-overflow: ellipsis;">
						{{provinces}}{{detail}}
					</view>
				</view>
				<view v-if="checkAddress == false" style="margin-left: 20rpx;width: 80%;margin-top: 25rpx;">
					暂无地址信息，请添加地址信息</view>
				<image src="https://api.shengqianxiong.com.cn/img/20201112/e0eb6f49777b4b3293d402cb2f991eb5.png"
					style="width: 17rpx;height: 28rpx;margin-top: 35rpx;"></image>
			</view>
		</view>

		<view
			style="width:  calc(100% - 60rpx);height: max-content;background: #FFFFFF;margin: auto;margin-top: 20rpx; padding: 10rpx;border-radius: 20rpx;">
			<view style="display: flex;padding: 20rpx;">
				<image :src="attrValuecoverImg" style="width: 200rpx; height: 200rpx;"></image>
				<view style="width: 65%;margin-left: 20rpx;">
					<view
						style="margin-top: 10rpx;font-size: 28rpx;color: #333333;overflow: hidden;text-overflow: ellipsis;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;">
						{{title}}
					</view>
					<view style="display: flex;width: 100%;" v-if="checkString != ''">
						<view style="font-size: 24rpx;color: #333333;margin-top: 25rpx;">商品规格:</view>
						<view style="font-size: 24rpx;color: #333333;margin-top: 25rpx;margin-left: 15rpx;">
							{{checkString}}
						</view>
					</view>
					<view style="display: flex;">
						<view
							:style="checkString != '' ? 'display: flex;width: 70%;margin-top: 10rpx;' : 'display: flex;width: 70%;margin-top: 30rpx;'">
							<view style="font-size: 30rpx;color: #333333;margin-top: 25rpx;">¥ {{money}}</view>
							<view style="font-size: 20rpx;color: #666666;margin-top: 30rpx;margin-left: 15rpx;">
								x{{numbers}}</view>
						</view>
						<view v-if="isExpress === 1 && className === '' && checkString == '' "
							style="width:200rpx;height: 60rpx;display: flex;margin-top: 30rpx;border-radius: 5rpx;border:1px solid #E6E6E6;">
							<view
								style="border-right:1px solid #E6E6E6;width: 70rpx;color: #999999;text-align: center;margin-top: 15rpx;"
								@click="jian">-</view>
							<view style="width: 80rpx;text-align: center;font-size: 24rpx;color: #333333;margin-top: 15rpx;">
								{{numbers}}
							</view>
							<view
								style="border-left:1px solid #E6E6E6;width: 70rpx;color: #999999;text-align: center;margin-top: 15rpx"
								@click="jia">+</view>
						</view>
					</view>
				</view>
			</view>
			<view style="display: flex;padding: 20rpx;">
				<view style="font-size: 30rpx;color: #333333;width: 25%;">快递</view>
				<view style="font-size: 30rpx;color: #000000;margin-left: 10rpx;width: 40%;">
					{{postagePrice == 0 ? '包邮' : postagePrice + '元'}}
				</view>
			</view>
			<!-- 领劵end -->
			<view style="display: flex;padding: 30rpx 20rpx;">
				<view style="font-size: 30rpx;color: #333333;width: 25%;">订单备注</view>
				<input type="text" style="width: 70%;font-size: 30rpx;color: #999999;margin-left: 10rpx;" v-model="descrition"
					placeholder="选填" />
			</view>
		</view>
		<view style="display: flex;background-color: #FFFFFF;width: 100%;height: 100rpx;position: fixed;bottom: 0rpx;">
			<view style="display: flex;font-size: 28rpx;color: #333333;width: 50%;align-items: center;padding-left: 20rpx;">
				<view v-if="className != 'jifen'" style="font-size: 28rpx;color: #333333;padding: 5rpx 0 10rpx 10rpx;">
					总金额：</view>
				<view v-if="className != 'jifen'" style="font-size: 40rpx;color: #FF3737;padding: 0rpx 0 10rpx 10rpx;">
					¥{{Number(price) + Number(postagePrice) ||'0'}}</view>
				<view v-if="className === 'jifen'" style="font-size: 40rpx;color: #FF3737;padding: 0rpx 0 10rpx 10rpx;">
					{{price ||'0'}}
					<text style="font-size: 28rpx;">积分</text>
				</view>
			</view>
			<button
				style="background-color: #4CB6FF;width: 300rpx;height: 70rpx;font-size: 28rpx;color: #FFFFFF;text-align: center;margin-top: 15rpx;border-radius: 50rpx;"
				@tap='goPay'>提交订单</button>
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
		onShow,
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const descrition = ref('');
	const numbers = ref(1);
	const money = ref(0);
	const consignee = ref('');
	const provinces = ref('');
	const commissionPrice = ref(0);
	const id = ref(0);
	const price = ref(0);
	const couponUserId = ref('');
	const postagePrice = ref(0);
	const title = ref('');
	const attrValuecoverImg = ref('');
	const isExpress = ref(1);
	const checkString = ref('');
	const detail = ref('');
	const skuId = ref(0);
	const lessMoney = ref(0);
	const maxNumber = ref(0);
	const groupPinkId = ref('');
	const mobile = ref('');
	const jianMoney = ref(0);
	const list = reactive({});
	const editAddress = reactive({});
	const className = ref('');
	const userByinvitationId = ref('');
	const checkAddress = ref(false);
	onShow(() => {
		Object.assign(editAddress, uni.getStorageSync('EditAddress'))
		if (Object.keys(editAddress).length > 0) {
			checkAddress.value = true;
			detail.value = editAddress.detail;
			consignee.value = editAddress.consignee;
			mobile.value = editAddress.mobile;
			provinces.value = editAddress.provinces;
		} else {
			getAddressList();
		}
	});
	onLoad(d => {
		if (d.id) {
			if (d.maxNumber) {
				maxNumber.value = parseFloat(d.maxNumber);
			}
			className.value = d.className ? d.className : '';
			id.value = d.id;
			groupPinkId.value = d.groupPinkId;
			if (d.userByinvitationId) {
				userByinvitationId.value = d.userByinvitationId;
			}
			if (d.checkString) {
				money.value = d.numberMoney;
				checkString.value = d.checkString;
				numbers.value = d.number;
				price.value = parseFloat(d.money);
				skuId.value = d.skuId;
				attrValuecoverImg.value = d.attrValuecoverImg;
			} else {
				numbers.value = 1;
				price.value = parseFloat(d.money);
				// money.value = d.numberMoney;
				money.value = d.money;
			}
			jianMoney.value = price.value;
			getCommondityList(d.id);
		}
	});
	const numFilter = (value) => {
		// 截取当前数据到小数点后三位
		let tempVal = parseFloat(value).toFixed(2)
		let realVal = tempVal.substring(0, tempVal.length - 1)
		return realVal
	};
	const getCommondityList = (id) => {
		uni.showLoading({
			title: '加载中...'
		});
		proxy.$http.getT('/app/goodss/find?id=' + id).then(res => {
			if (res.status === 0) {
				Object.assign(list, res.data)
				attrValuecoverImg.value = res.data.coverImg;
				if (checkString.value == '' && list.sku.length > 0) {
					price.value = parseFloat(list.sku[0].skuPrice);
					money.value = parseFloat(list.sku[0].skuPrice);
					maxNumber.value = list.sku[0].stock ? list.sku[0].stock : 1;
				}
				isExpress.value = res.data.isExpress;
				console.log(isExpress.value)
				title.value = list.title;
				if (list.postagePrice) {
					postagePrice.value = parseFloat(list.postagePrice);
				} else {
					postagePrice.value = 0;
				}
				commissionPrice.value = parseFloat(list.commissionPrice);
			}
			uni.hideLoading();
		});
	};
	//查询用户默认地址
	const getAddressList = () => {
		proxy.$http.getT('/app/address/findDefaultByUserId?userId=' + uni.getStorageSync('userId')).then(res => {
			if (res.status === 0) {
				if (res.data) {
					checkAddress.value = true;
					detail.value = res.data.detail;
					consignee.value = res.data.consignee;
					mobile.value = res.data.mobile;
					provinces.value = res.data.provinces;
				} else {
					checkAddress.value = false;
				}
			} else {
				checkAddress.value = false;
			}
		});
	};
	const goPay = () => {
		if (!checkAddress.value && isExpress.value === 1) {
			uni.showToast({
				title: '请设置收货地址信息',
				icon: 'none'
			})
			return;
		}
		if (skuId.value === 0 && list.sku.length > 0) {
			skuId.value = list.sku[0].id;
		}
		var orderType = '1'; //1普通订单 2拼团 3秒杀
		var type = '';
		var status = '';
		var secKillId = '';
		var groupId = '';
		var goodsId = '';
		var isExpress1 = '';
		var commissionPrice = '';
		status = '1';
		type = list.type.id;
		goodsId = list.id;
		isExpress1 = list.isExpress;
		commissionPrice = commissionPrice.value;
		let data = {
			userId: uni.getStorageSync('userId'),
			status: status,
			consignee: consignee.value,
			mobile: mobile.value,
			provinces: provinces.value,
			detail: detail.value,
			type: type,
			secKillId: secKillId,
			groupPinkId: groupPinkId.value,
			orderType: orderType,
			title: list.title,
			groupId: groupId,
			couponMoney: lessMoney.value, //这个是优惠券金额，替换了descrition的值描述
			userCouponsId: couponUserId.value,
			goodsId: goodsId,
			img: attrValuecoverImg.value,
			isExpress: isExpress1,
			descrition: descrition.value,
			skuId: skuId.value,
			price: money.value,
			number: numbers.value,
			postagePrice: postagePrice.value,
			payMoney: price.value + postagePrice.value,
			relationId: userByinvitationId.value,
			detailJson: checkString.value,
			commissionPrice: commissionPrice
		}
		proxy.$http.postJson('/app/selfOrders/save', data).then(res => {
			if (res.status === 0) {
				uni.redirectTo({
					url: '../my/payment?money=' + price.value + '&title=' + list.title +
						'&img=' + list.img + '&id=' +
						res.data.id + '&orderType=' + orderType
				});
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		});
	};
	const goEditAddress = () => {
		uni.navigateTo({
			url: '../my/myaddress'
		});
	};
	const jian = () => {
		if (numbers.value != 1) {
			let number = numbers.value - 1
			numbers.value = number
			price.value = parseFloat(numFilter(parseFloat(price.value) - parseFloat(money.value)));
		}
	};
	const jia = () => {
		let number = numbers.value + 1
		if (maxNumber.value >= number) {
			numbers.value = number
			price.value = parseFloat(numFilter(parseFloat(price.value) + parseFloat(money.value)));
		} else {
			uni.showToast({
				title: '没库存啦，只能买这么多了！',
				icon: 'none'
			})
		}
	};
</script>

<style scoped>
	page {
		background: #F2F2F2;
	}

	.topic_cont_text {
		padding: 30rpx;
		color: #999;
		background: #E1FFFF;
		max-height: 130rpx;
		overflow: hidden;
		word-break: break-all;
		/* break-all(允许在单词内换行。) */
		text-overflow: ellipsis;
		/* 超出部分省略号 */
		display: -webkit-box;
		/** 对象作为伸缩盒子模型显示 **/
		-webkit-box-orient: vertical;
		/** 设置或检索伸缩盒对象的子元素的排列方式 **/
		-webkit-line-clamp: 2;
		/** 显示的行数 **/
	}
</style>