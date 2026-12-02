<template>
	<view>
		<view class="padding">
			<view class="bg radius text-white padding">
				<view class="text-lg">可提金额</view>
				<view class="flex margin-top-sm">
					<view class="text-xxl">{{money || '0'}}元</view>
				</view>
			</view>
			<view class="bg radius text-white padding margin-top">
				<view class="text-lg margin-bottom">提现金额</view>
				<input type="number" placeholder="请输入提现金额" v-model="moneyNum">
			</view>
			<view class="bg radius text-white padding margin-top">
				<view class="text-lg margin-bottom">选择提现方式</view>
				<view class="flex" style="margin: auto;margin-top: 20rpx;" v-for="(item, index) in payList" :key="index">
					<view class="">
						<image :src="item.image" mode="" style="width: 60rpx;height: 60rpx;margin-right: 20rpx;border-radius: 50%;">
						</image>
					</view>
					<up-radio-group v-model="type" iconPlacement="right">
						<up-radio :customStyle="{marginBottom: '8px'}" :label="item.name" :name="item.id" activeColor="#4BB6FF"
							inactiveColor="#272833" @change="radioChange">
						</up-radio>
					</up-radio-group>
				</view>
			</view>
			<view class="text-center text-grey margin-top" style="font-size: 26rpx;color: grey;">{{placeholder}}</view>
			<view class="btn" @click="cashMoney">立即提现</view>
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
	const payList = ref([{
		name: '微信支付',
		id: 2,
		image: '/my/static/wx.png'
	}, {
		name: '支付宝支付',
		id: 1,
		image: '/my/static/zhifubao.png'
	}]);
	//可提现金额
	const money = ref(0);
	//提现金额
	const moneyNum = ref('');
	//提现说明
	const placeholder = ref('');
	const tipText = ref('');
	const charge = ref('');
	const minMoney = ref(0);
	const maxMoney = ref(0);
	const ratio = ref(0);
	const zhiFuBao = ref('');
	const zhiFuBaoName = ref('');
	// 用户收款码
	const wxImg = ref('');
	//提现提示
	const sp = ref('');
	onLoad(option => {
		getMoney();
		getCharge();
		getMinMoney();
		getMaxMoney();
		getUserfirm()
	});
	onShow(() => {
		getUserInfo();
	});
	const radioChange = (n) => {
		console.log('radioChange', n);
		type.value == n
	};
	const getUserInfo = () => {
		proxy.$http.getT("/app/wallet/account?userId=" + uni.getStorageSync('userId')).then(res => {
			if (res.code == 0) {
				res.data.map(item => {
					if (item.type == 1) {
						if (item.accountNumber) {
							zhiFuBao.value = item.accountNumber;
						}
						if (item.accountName) {
							zhiFuBaoName.value = item.accountName;
						}
					}
					if (item.type == 2) {
						if (item.accountNumber) {
							wxImg.value = item.accountNumber;
						}
					}
				})
			}
		});
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const firmId = ref('')
	const getUserfirm = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/firm/getInfoByUserId', data).then(res => {
			if (res.code == 0) {
				// 企业状态:1正常 2禁用3待审核
				console.log(typeof res.data)
				if (res.data && res.data.status) {
					firmId.value = res.data.firmId
				} else {
					firmStatus.value = 0
				}
			}
		})
	};
	//获取可提现余额
	const getMoney = () => {
		let userId = uni.getStorageSync('userId');
		proxy.$http.get('/app/referral/userCommission/info', {
			userId: userId
		}).then(res => {
			if (res.code == 0) {
				money.value = res.data.commission
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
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
	//提现
	const cashMoney = () => {
		if (!moneyNum.value) {
			uni.showToast({
				icon: 'none',
				title: '请输入提现金额'
			})
			return
		}
		if (moneyNum.value <= 0) {
			uni.showToast({
				icon: 'none',
				title: '请输入正确的提现金额'
			})
			return
		}
		if (moneyNum.value > money.value * 1) {
			uni.showToast({
				icon: 'none',
				title: '您的余额不足'
			})
			return
		}
		if (type.value == 1) {
			if (!zhiFuBao.value || !zhiFuBaoName.value) {
				uni.navigateTo({
					url: '/my/wallet/zhifubao'
				})
				return
			}
		}
		if (type.value == 2) {
			if (!wxImg.value) {
				uni.showModal({
					title: '提示',
					content: '请先添加微信收款码',
					showCancel: false,
					success: function(res) {
						if (res.confirm) {} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});
				return
			}
		}
		sp.value = (moneyNum.value * charge.value).toFixed(2)

		uni.showModal({
			title: '提示',
			content: '本次提现' + moneyNum.value + '元，服务费' + sp.value + '元，是否确认提现？',
			success: function(res) {
				if (res.confirm) {
					let data = {
						amount: moneyNum.value,
						accountType: type.value,
						userId: uni.getStorageSync('userId')
					}
					if (type.value == 1) {
						data.accountNumber = zhiFuBao.value
					} else {
						data.accountNumber = wxImg.value
					}
					let url = '';
					if (!firmId.value) {
						url = '/app/withdrawRecord/save'
					} else {
						url = '/app/wallet/cashOut'
					}

					proxy.$http.postJson(url, data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								icon: 'none',
								title: '提现成功'
							})
							moneyNum.value = ''
						} else {
							uni.showToast({
								icon: 'none',
								title: res.msg
							})
						}
						getMoney();
					});
				} else if (res.cancel) {
					console.log('用户点击取消');
				}
			}
		});
	};
</script>

<style lang="scss" scoped>
	.bg {
		background-color: #FFFFFF;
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
</style>