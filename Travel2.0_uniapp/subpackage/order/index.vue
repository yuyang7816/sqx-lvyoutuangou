<template>
	<view>
		<!-- <up-navbar title="全部订单" :autoBack="true"></up-navbar> -->
		<view class="activity-box margin-bottom-sm">
			<up-tabs :list="list" :scrollable="false" :inactiveStyle="{
			    color: '#000000',
			    fontSize:'28rpx',
			}" :activeStyle="{
			    color: '#4CB6FF',
					fontSize:'28rpx',
			}" lineColor="#4CB6FF" @click="clickTabs" :current="currentIndex" v-if="list.length > 0"></up-tabs>
		</view>
		<view style="margin-top: 100rpx;">
			<view class="orderList" v-for="(item,index) in orderList" :key="index"
				@click="routeGo('/subpackage/order/orderuse?orderId='+item.id)">
				<view class="flex align-center padding justify-between">
					<image :src="item.travelBaseInfo&&item.travelBaseInfo.imgUrl?item.travelBaseInfo.imgUrl:'/static/logo.png'"
						mode="aspectFill" style="width: 135rpx;height: 135rpx;border-radius: 24rpx;margin-right: 20rpx;"></image>
					<view style="width: calc(100% - 150rpx);">
						<view class="f32 text-cut">{{item.travelBaseInfo.title || ''}}</view>
						<view class="f26 padding-top-xs">
							出行日期：{{item.travelTimePeriod&&item.travelTimePeriod.startTime?item.travelTimePeriod.startTime.slice(5,16):''}}&nbsp;-&nbsp;{{item.travelTimePeriod&&item.travelTimePeriod.endTime?item.travelTimePeriod.endTime.slice(5,16):''}}
						</view>
						<view class="">
							<text class="f24">{{item.status == 1||item.status == 5||item.status == 12?'应付':'实付'}}：</text><text
								class="f24 text-bold CF33">￥</text><text class="f32 text-bold CF33">{{item.payMoney || '0'}}</text>
						</view>
					</view>
				</view>
				<view style="border: 1rpx solid #EEEEEE;"></view>
				<view class="flex align-center justify-between padding-lr padding-tb-sm">
					<view class="f28" style="color: #4CB6FF;">{{orderStatusText(item.status) || ''}}</view>
					<view class="flex justify-end">
						<view class="orderBtnBor" v-if="item.status == 1" @click.stop="cancelOrder(item)">取消订单
						</view>
						<view class="orderBtnBor" v-if="item.status == 2" @click.stop="getOrderCan(item)">取消订单
						</view>
						<view class="orderBtnBack margin-left-sm"
							@click.stop="routeGo('/subpackage/order/orderuse?orderId='+item.id)" v-if="item.status == 1">去支付</view>
						<view class="orderBtnBack margin-left-sm" @click.stop="showQrCode(item)"
							v-if="item.status == 11||item.status == 2">进群
						</view>
						 <!-- isComment 是否评价 1=未评价 2=已评价 -->
						<view class="orderBtnBor margin-left-sm"
							@click.stop="routeGo('/subpackage/activity/evaluate?orderId='+item.id)"
							v-if="item.status == 11&&item.isComment == 1">去评价
						</view>
						<!-- <view class="orderBtnBack margin-left-sm"
							@click.stop="routeGo('/subpackage/activity/activityDet?baseInfoId='+item.goodsId)"
							v-if="item.status == 5||item.status == 11||item.status == 2">
							再来一单
						</view> -->
					</view>
				</view>
			</view>
		</view>

		<view style="height: 100rpx;"></view>
		<up-loadmore :status="status" v-if="orderList.length>0" />
		<empty v-if="orderList.length==0"></empty>
		<up-modal :show="show" title="群聊二维码" confirmText="点击下载" @confirm="confirmDownFile" @close="show = false"
			:closeOnClickOverlay="true">
			<view class="slot-content" v-if="orderInfo.travelBaseInfo">
				<image :src="orderInfo.travelBaseInfo.qrCode?orderInfo.travelBaseInfo.qrCode:''" mode="aspectFit"></image>
			</view>
		</up-modal>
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
				<view class="payBtn" @click="cancelOrder(orderInfo)">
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
	// 订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）11已核销
	const list = ref([{
			name: '全部',
			id: ''
		},
		{
			name: '待付款',
			id: '1'
		},
		{
			name: '待出行',
			id: '2'
		},
		{
			name: '待评价',
			id: '11'
		},
		{
			name: '退款/售后',
			id: '7'
		}
	]);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 订单列表
	const orderList = reactive([])
	// 列表状态筛选
	const orderStatus = ref('');
	// tab绑定下标
	const currentIndex = ref(0);
	// 取消弹框
	const showCancel = ref(false);
	const shopGzList = reactive([]);
	const userGzList = reactive([]);
	const show = ref(false)
	const showQrCode = (item) => {
		show.value = true
		Object.assign(orderInfo, item)
	};
	const confirmDownFile = () => {
		// #ifdef H5
		downloadImage(orderInfo.travelBaseInfo.qrCode)
		// #endif
		// #ifndef H5
		uni.downloadFile({
			url: orderInfo.travelBaseInfo.qrCode, //仅为示例，并非真实的资源
			success: (res) => {
				if (res.statusCode === 200) {
					console.log(res, "ssssssssssssssss")
					uni.saveImageToPhotosAlbum({
						filePath: res.tempFilePath,
						success: function() {
							show.value = false
							uni.showToast({
								title: '二维码下载成功，请在相册查看',
								icon: 'none',
								duration: 2000
							})
						},
						fail: function(fail) {
							console.log(fail, "fail")
						},
					});
				}
			}
		});
		// #endif
	};
	const downloadImage = (imageUrl, fileName = 'image.jpg') => {
		// 创建一个隐藏的 <a> 元素
		const a = document.createElement('a');
		a.style.display = 'none';
		document.body.appendChild(a);
		// 设置下载链接和文件名
		a.href = imageUrl; // 可以是网络图片 URL 或 base64 数据
		a.download = fileName; // 指定下载的文件名
		// 触发点击事件
		a.click();
		// 清理：移除元素
		document.body.removeChild(a);
	};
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
	const orderInfo = reactive({});
	const priceKc = ref(0);
	const priceSy = ref(0);
	// 获取违约金额
	const getOrderCan = (item) => {
		let order = {
			type: 1, //1=用户 2=商家
			travelStartTime: item.travelTimePeriod.startTime
		}
		proxy.$http.get('/app/breachPolicy/getRate', order).then(res => {
			if (res.code == 0) {
				showCancel.value = true

				const payMoney = Number(item.payMoney) || 0;
				const penaltyRate = Number(res.data) || 0; // 如 0.05

				// 计算扣除的违约金（保留2位小数）
				const deductedAmount = Number((payMoney * penaltyRate).toFixed(2));

				// 计算剩余到账金额（保留2位小数）
				const remainingAmount = Number((payMoney - deductedAmount).toFixed(2));


				priceKc.value = deductedAmount; // 扣除的违约金
				priceSy.value = remainingAmount; // 剩余到账金额

				Object.assign(orderInfo, item)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	// 取消订单
	const cancelOrder = (item) => {
		showCancel.value = false
		let data = {};
		let modalContent = '';
		if (item.status == 1) {
			data.orderId = item.id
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
								getMyOrderList()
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
	// 获取订单列表
	const getMyOrderList = () => {
		let data = {
			page: page.value,
			limit: 10,
			userId: uni.getStorageSync('userId'),
			status: orderStatus.value,
			// 订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）
		};
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/order/page', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					orderList.splice(0, orderList.length, ...res.data.records);
				} else {
					orderList.push(...res.data.records);
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 订单状态
	const orderStatusText = (val) => {
		// 订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）11已核销 12超时未支付
		switch (val) {
			case 1:
				return '待付款';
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
				return '已完成';
			case 11:
				return '已使用';
			case 12:
				return '支付超时';
		}
	};
	const clickTabs = (e) => {
		orderStatus.value = e.id
		page.value = 1
		getMyOrderList()
	}
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const userCanGz = ref('');
	const shopCanGz = ref('');
	onLoad(option => {
		if (option.currentIndex) {
			currentIndex.value = option.currentIndex
		}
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
	});
	onShow(() => {
		page.value = 1;
		getMyOrderList()
		breachPolicy()
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getMyOrderList();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getMyOrderList();
		}
	});
</script>
<style lang="scss" scoped>
	page {
		background-color: #F2F6FC;
	}

	.scroll-Y {
		height: 800rpx;
	}

	.gzItem {
		width: 50%;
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

	.orderBtnBor {
		border-radius: 32rpx;
		border: solid 2rpx #999999;
		width: 170rpx;
		height: 60rpx;
		font-size: 24rpx;
		line-height: 60rpx;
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

	.activity-box {
		background-color: #FFFFFF;
		position: fixed;
		top: 0;
		width: 100%;
		z-index: 99;
	}

	.orderList {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		margin-bottom: 20rpx;
	}
</style>