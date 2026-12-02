<template>
	<view class="">
		<up-navbar title="企业入驻" :autoBack="true"></up-navbar>
		<view class="backImage" style="width: 100%;">
			<view style="position: absolute;top: 38.5%;left: 0;right: 0;">
				<view class="applycont padding-lr-lg">
					<view class="padding-top-lg f28" style="color: red;" v-if="reason&&firmStatus == 2">拒绝理由：{{reason}}</view>
					<view class="flex justify-between align-center padding-top-lg">
						<view class="f28">企业名称</view>
						<input type="text" placeholder="请输入企业名称" class="input" v-model="name" />
					</view>
					<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
					<view class="flex justify-between align-center" @click="getAddress">
						<view class="f28">企业所在地</view>
						<view class=" f24" style="color: gray;width: 70%;text-align: right;">
							{{location?location:'请选择企业所在地'}}
						</view>
					</view>
					<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
					<view class="flex justify-between align-center">
						<view class="f28">法人名称</view>
						<input type="text" placeholder="请输入法人名称" class="input" v-model="legalPersonName" />
					</view>
					<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
					<view class="flex justify-between align-center">
						<view class="f28">联系方式</view>
						<input type="number" placeholder="请输入联系方式" class="input" v-model="phone" maxlength="11" />
					</view>
					<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
					<view class="flex justify-between align-center" @click="showDate = true">
						<view class="f28">注册时间</view>
						<view class="flex f24" style="color: gray;">
							<view @click="showDate = true">{{registrationTime?registrationTime:'请选择注册时间'}}</view>
						</view>
					</view>

					<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
					<view class="flex justify-between align-center">
						<view class="f28">营业时间</view>
						<view class="flex f24" style="color: gray;">
							<view @click="openYyTime('开始')">{{startTime?startTime:'开始时间'}}</view>
							<view class="">&nbsp;至&nbsp;</view>
							<view @click="openYyTime('结束')">{{endTime?endTime:'结束时间'}}</view>
						</view>
					</view>
					<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
					<view class="flex justify-between align-center padding-bottom-lg">
						<view class="f28">注册资金</view>
						<input type="digit" placeholder="请输入注册资金(万)" class="input" v-model="registeredCapital" />
					</view>
				</view>
				<view class="content">
					<view class="applycont_" @click="upImg">
						<image src="/my/static/yyzz.png" mode="" style="width: 312rpx;height: 209rpx;margin: auto;display: block;"
							v-if="!license">
						</image>
						<image :src="license" mode="" style="width: 312rpx;height: 209rpx;margin: auto;display: block;" v-else>
						</image>
						<view class="f24 c66 text-center">请上传营业执照照片</view>
					</view>
					<view class="tjbtn" @click="getList">确认提交</view>
				</view>
			</view>
		</view>
		<!-- 注册时间日历 -->
		<!-- <up-calendar :show="showDate" @confirm="confirmDate" @close="closeDate"></up-calendar> -->
		<up-datetime-picker :show="showDate" v-model="valueDate" mode="date" @confirm="confirmDate" @close="closeDate"
			:minDate="975635200" @cancel="showDate = false"></up-datetime-picker>
		<!-- 营业时间选择 -->
		<up-datetime-picker :show="showYyTime" v-model="value1" mode="time" @confirm="confirmYyTime" ref="datetimePickerRef"
			@cancel="closeYyTime" :title="yyTitle"></up-datetime-picker>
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
		onReachBottom,
		onReady
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js';
	const {
		proxy
	} = getCurrentInstance();
	const minDate = ref('1766336400000');
	const datetimePickerRef = ref(null);
	const valueDate = ref(Date.now());
	const value1 = ref(Date.now());
	// 营业时间弹框
	const showYyTime = ref(false);
	// 注册时间弹框
	const showDate = ref(false);
	// 联系方式
	const phone = ref('');
	//企业名称
	const name = ref('');
	//企业所在地
	const location = ref('');
	//法人名称
	const legalPersonName = ref('')
	// //营业时间
	const businessHours = ref('');
	//注册资金
	const registeredCapital = ref('')
	//注册时间
	const registrationTime = ref('');
	//营业执照照片地址
	const license = ref('');
	// 详细地址
	const addressDetail = ref('');
	// 开始时间
	const startTime = ref('');
	// 结束时间
	const endTime = ref('');
	const yyTitle = ref('开始时间')
	// 用户关联的企业ID获取入驻详情
	const firmId = ref('');

	const reason = ref('');

	// 获取入驻详情
	const getRzDetail = () => {
		let data = {
			firmId: firmId.value
		};
		proxy.$http.get('/app/firm/info', data).then(res => {
			if (res.code == 0) {
				legalPersonName.value = res.data.legalPersonName
				license.value = res.data.license
				location.value = res.data.location
				name.value = res.data.name
				phone.value = res.data.phone
				registeredCapital.value = res.data.registeredCapital
				registrationTime.value = res.data.registrationTime.slice(0, 10)
				let array = res.data.businessHours.split('-')
				startTime.value = array[0]
				endTime.value = array[1]
				reason.value = res.data.reason
			}
		})
	};
	// 营业时间选择
	const confirmYyTime = (e) => {
		if (yyTitle.value == '开始时间') {
			startTime.value = e.value
		} else {
			endTime.value = e.value
		}
		if (startTime.value == endTime.value) {
			uni.showToast({
				title: '开始营业时间和结束营业时间相同,请重新选择',
				icon: 'none',
				duration: 3000
			})
			return
		}
		showYyTime.value = false
		console.log(e, '营业时间选择');
	};
	// 选择营业时间
	const openYyTime = (text) => {
		if (text == '开始') {
			yyTitle.value = '开始时间'
		} else {
			yyTitle.value = '结束时间'
		}
		showYyTime.value = true
	};
	// 注册时间选择
	const confirmDate = (e) => {
		registrationTime.value = getTodayDate(e.value)
		showDate.value = false
		console.log(e);
	};
	// 时间戳转日期格式
	const getTodayDate = (timestamp) => {
		let today = new Date(timestamp);
		const year = today.getFullYear();
		const month = String(today.getMonth() + 1).padStart(2, '0');
		const day = String(today.getDate()).padStart(2, '0');
		return `${year}-${month}-${day}`;
	};
	const closeDate = () => {
		showDate.value = false
	};
	const closeYyTime = () => {
		showYyTime.value = false
	};
	// 获取企业所在地
	const getAddress = () => {
		console.log('99999999')
		uni.chooseLocation({
			success: function(res) {
				console.log('位置名称：' + res.name);
				console.log('详细地址：' + res.address);
				console.log('纬度：' + res.latitude);
				console.log('经度：' + res.longitude);
				location.value = res.address
			}
		})
	};
	// 提交企业认证信息
	const getList = () => {
		if (!name.value) {
			uni.showToast({
				title: '请输入企业名称',
				icon: 'none'
			})
			return
		}
		if (!location.value) {
			uni.showToast({
				title: '请选择企业所在地',
				icon: 'none'
			})
			return
		}
		if (!legalPersonName.value) {
			uni.showToast({
				title: '请输入法人名称',
				icon: 'none'
			})
			return
		}
		if (!phone.value) {
			uni.showToast({
				title: '请输入联系方式',
				icon: 'none'
			})
			return
		}
		if (phone.value.length != 11) {
			uni.showToast({
				title: '请输入正确的联系方式',
				icon: 'none'
			})
			return
		}
		if (!registrationTime.value) {
			uni.showToast({
				title: '请选择注册时间',
				icon: 'none'
			})
			return
		}
		if (!startTime.value || !endTime.value) {
			uni.showToast({
				title: '请选择营业时间',
				icon: 'none'
			})
			return
		}
		if (!registeredCapital.value) {
			uni.showToast({
				title: '请输入注册资金',
				icon: 'none'
			})
			return
		}
		if (registeredCapital.value <= 0) {
			uni.showToast({
				title: '请输入正确的注册资金',
				icon: 'none'
			})
			return
		}
		if (!license.value) {
			uni.showToast({
				title: '请上传营业执照照片',
				icon: 'none'
			})
			return
		}
		let data = {
			phone: phone.value, //联系方式(登录账号)
			name: name.value, //企业名称
			location: location.value, //企业所在地
			legalPersonName: legalPersonName.value, //法人名称
			businessHours: startTime.value + '-' + endTime.value, //营业时间
			registeredCapital: registeredCapital.value, //注册资金
			registrationTime: registrationTime.value + ' 00:00:00', //注册时间
			license: license.value, //营业执照照片地址
			userId: uni.getStorageSync('userId')
		};
		uni.showLoading({
			title: '提交中...'
		})
		let url = '';
		if (firmId.value) {
			url = '/app/firm/update'
			data.firmId = firmId.value
		} else {
			url = '/app/firm/save'
		}
		proxy.$http.postJson(url, data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				uni.showToast({
					title: '提交成功',
					icon: "none"
				})
				setTimeout(() => {
					uni.switchTab({
						url: "/pages/my/index"
					})
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	const firmStatus = ref('');
	// 获取用户所关联的企业
	const getUserfirm = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/firm/getInfoByUserId', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				if (res.data && res.data.firmId) {
					uni.setStorageSync('userFirmId', res.data.firmId)
					firmId.value = res.data.firmId
					firmStatus.value = res.data.status
					getRzDetail()
				}
			}
		})
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const formatter = (type, value) => {
		if (type === 'year') {
			return `${value}年`;
		}
		if (type === 'month') {
			return `${value}月`;
		}
		if (type === 'day') {
			return `${value}日`;
		}
		if (type === 'hour') {
			return `${value}时`;
		}
		if (type === 'minute') {
			return `${value}分`;
		}
		return value;
	};
	// 上传营业执照
	const upImg = (type) => {
		uni.chooseImage({
			count: 1,
			success(ret) {
				uni.showLoading({
					title: '上传中...'
				});
				uni.uploadFile({
					// url: 'https://peizhen.xianmaxiong.com/sqx_fast/alioss/upload', //真实的接口地址
					url: config.UPLOAD + '/file/upload',
					filePath: ret.tempFilePaths[0],
					header: {
						token: uni.getStorageSync('token')
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data);
						console.log(url)
						if (url.code == 0) {
							license.value = url.data.path
						} else {
							uni.showToast({
								title: url.msg,
								icon: 'none'
							})
						}
						uni.hideLoading();
					},
					fail() {
						uni.hideLoading()
						uni.showToast({
							title: '上传失败，请重试',
							icon: 'none'
						})
					}
				});
			},
			fail() {
				uni.showToast({
					title: '上传失败，请重试',
					icon: 'none'
				})
			}
		})
	};
	onReady(() => {
		// 微信小程序需要用此写法
		datetimePickerRef.value.setFormatter(formatter);
	});
	onLoad(option => {
		if (uni.getStorageSync('token')) {
			getUserfirm()
		}
	});
	onShow(() => {});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>


<style lang="scss">
	page {
		background-color: #FFFFFF;
	}

	.tjbtn {
		width: calc(100% - 60rpx);
		margin: auto;
		background-color: #000000;
		height: 88rpx;
		border-radius: 44rpx;
		text-align: center;
		line-height: 88rpx;
		color: #FFFFFF;
	}

	.content {
		background-color: #4CB6FF;
		width: 100%;
		padding-top: 20rpx;
		padding-bottom: 50rpx;
	}

	.applycont_ {
		width: calc(100% - 140rpx);
		margin: auto;
		margin-bottom: 50rpx;
		background-color: #FFFFFF;
		border-radius: 32rpx;
		padding: 40rpx 40rpx;
	}

	.applycont {
		width: calc(100% - 140rpx);
		margin: auto;
		// margin-bottom: 50rpx;
		background-color: #FFFFFF;
		border-radius: 32rpx;
		// position: absolute;
		// top: 43%;
		// left: 0;
		// padding: 40rpx 40rpx;
		// right: 0;
	}

	.input {
		color: #999999;
		font-size: 24rpx;
		text-align: right;
	}

	.backImage {
		background-image: url('https://xianyu.xianmaxiong.com/file/uploadPath/2025/12/01/be184e57e47707ca3bdf90b5270c3f34.png');
		width: 100%;
		height: 100vh;
		background-size: 100% 100%;
		margin-top: 88rpx;
	}

	.gzBtn_ {
		width: 144rpx;
		height: 60rpx;
		color: #FFFFFF;
		border-radius: 30rpx;
		text-align: center;
		line-height: 65rpx;
		background-color: #4CB6FF;
	}

	.gzBtn {
		width: 144rpx;
		height: 60rpx;
		color: #CCCCCC;
		border-radius: 30rpx;
		border: solid #CCCCCC 1rpx;
		text-align: center;
		line-height: 65rpx;
	}

	.container {
		background-color: #FFFFFF;
		// background-color: #8eabbe;
	}
</style>