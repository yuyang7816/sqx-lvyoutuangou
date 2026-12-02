<template>
	<view>
		<!-- <up-navbar title="全部订单" :autoBack="true"></up-navbar> -->
		<view class="activity-box margin-bottom-sm ">

			<view class="flex align-center justify-between" style="width: 94%;margin: auto;">
				<up-search placeholder="输入订单编号搜索" v-model="orderNum" style="width: 85%;" @search="orderListSearch"
					@change="orderListChange" :clearabled="false" :showAction="false"></up-search>
				<view class="flex align-center justify-between">
					<view class="topBtn" @click="showDate = true">筛选</view>
					<view class="topBtn" @click="exportApplySJ">导出</view>
					<view class="topBtn" @click="toggleManageMode">
						{{isManageMode ? '退出' : '选择' }}
					</view>
					<view class=" flex align-start" v-if="isManageMode">
						<view class="topBtn" :style="{backgroundColor:isAllSelected == true?'#cccccc':'#4CB6FF'}"
							@click="toggleSelectAll">
							{{isAllSelected == true?'取消':'全选'}}
						</view>
					</view>
				</view>

			</view>
			<up-tabs :list="list" :scrollable="false" :inactiveStyle="{
			    color: '#000000',
			    fontSize:'28rpx',
			}" :activeStyle="{
			    color: '#4CB6FF',
					fontSize:'28rpx',
			}" lineColor="#4CB6FF" @click="clickTabs" :current="currentIndex"></up-tabs>
		</view>
		<view style="margin-top:220rpx;">
			<view class="orderList" v-for="(item,index) in orderList" :key="index">
				<!-- &&item.orderStatus == 2 -->
				<view class="margin-right-lg flex align-center margin-bottom" v-if="isManageMode" @click="toggleItem(item)">
					<image src="/static/image/index/xuanzhong (1).png" mode="" style="width: 45rpx;height: 45rpx;"
						v-if="item.selected == true"></image>
					<image src="/static/image/index/weixuanzhongyuanquan (2).png" mode="" style="width: 45rpx;height: 45rpx;"
						v-else>
					</image>
					<view style="color: #515151;font-size: 24rpx;font-weight: 700;margin-left: 15rpx;">
						预计扣除{{item.penaltyAmount||'0'}},预计到账{{item.refundAmount||'0'}}</view>
				</view>
				<view class="" @click.stop="routeGoInfo('/subpackage/business/bussinessOrderInfo?orderId='+item.id,item)">
					<view class="flex align-center justify-between">
						<view class="flex align-center" @click.stop="copyDataOrder(item.orderNum)">
							<view style="color: #515151;font-size: 24rpx;font-weight: 700;">{{item.orderNum||''}}</view>
							<up-icon name="file-text" color="#4CB6FF" size="18" style="margin-top: 4rpx;"></up-icon>
						</view>
						<view style="color: #4CB6FF;font-size: 24rpx;font-weight: 700;"
							@click.stop="routeGoInfo('/subpackage/business/bussinessOrderInfo?orderId='+item.id,item)">查看报名人
						</view>
					</view>
					<view style="border-top: 1rpx solid #EEEEEE;margin: 20rpx 0;"></view>
					<view class="flex align-center justify-between">
						<view style="color: #515151;font-size: 24rpx;font-weight: 700;">预约人：{{item.consignee||''}}</view>
						<view style="color: #515151;font-size: 24rpx;font-weight: 700;">手机号：{{item.mobile||''}}</view>
					</view>
					<view class="flex align-center justify-between margin-top-sm">
						<view style="color: #515151;font-size: 24rpx;font-weight: 700;">
							开始时间：{{item.startTime?item.startTime.slice(0,10):'暂无'}}
						</view>
						<view style="color: #515151;font-size: 24rpx;font-weight: 700;">
							结束时间：{{item.endTime?item.endTime.slice(0,10):'暂无'}}</view>
					</view>
					<view style="border-top: 1rpx solid #EEEEEE;margin: 20rpx 0;"></view>
					<view class="flex align-center justify-between">
						<view class="">
							<text class="f24">实付：</text><text class="f24 text-bold CF33">￥</text><text
								class="f32 text-bold CF33">{{item.amount || '0'}}</text>
						</view>
						<!-- v-if="item.orderStatus == 2" -->
						<view class="flex align-center justify-end" v-if="item.orderStatus == 2">
							<view class="orderBtnBor" @click.stop="getOrderCan(item)">取消订单</view>
							<view class="orderBtnBack margin-left-sm" @click.stop="routeGo('/subpackage/business/sacnCode')">去核销
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>

		<view style="height: 100rpx;"></view>
		<up-loadmore :status="status" v-if="orderList.length>0" />
		<empty v-if="orderList.length==0"></empty>

		<view class="bg fixedBox" v-if="isManageMode">
			<view class="f26 margin-left">总扣除：<text class="f26 text-bold cff0">￥</text><text
					class="f40 text-bold cff0">{{totalPenalty||'0'}}</text></view>
			<view class="f26 margin-left">总返还：<text class="f26 text-bold cff0">￥</text><text
					class="f40 text-bold cff0">{{totalRefund||'0'}}</text></view>
			<view class="yuyueBtn" @click="piliangCan">批量取消</view>
		</view>

		<up-popup :show="showDate" @close="showDate = false" round="12">
			<view class="padding">
				<view class="flex align-center justify-between margin-bottom-xl">
					<view class="text-bold ">选择日期</view>
					<view style="color:#4CB6FF;font-weight: 500;" @click="reset">重置</view>
				</view>
				<view class="flex align-center">
					<view class="" :class="index == timePeriodIndex?'timeBox_aic':'timeBox'" v-for="item,index in dateList"
						:key="index" @click="changeTimePeriod(item,index)">
						{{item.startTime.slice(5,10)}} 至 {{item.endTime.slice(5,10)}}
					</view>
				</view>
				<view class="payBtn" @click="searchOrderList">
					确认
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
				<view class="payBtn" @click="cancelOrder()">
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
		getCurrentInstance,
		computed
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
			name: '待核销',
			id: '2'
		},
		{
			name: '已核销',
			id: '11'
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
	const orderNum = ref('');
	const showDate = ref(false);
	const dateList = reactive([]);
	const timePeriodIndex = ref(null);
	const timePeriodInfo = reactive({});
	const showOrder = ref(false)
	const orderInfo = reactive({});

	const downloadUrl = ref('');
	const showDownloadLink = ref(false);
	const isMobileH5 = ref(false);
	// 是否在管理状态（显示删除按钮）
	const isManageMode = ref(false)

	const piliangCan = () => {
		if (selectedItems.value.length == 0) {
			uni.showToast({
				title: '请选择订单',
				icon: 'none'
			})
			return
		}
		showCancel.value = true
	}
	const copyDataOrder = (orderNum) => {
		uni.setClipboardData({
			data: orderNum,
			success: r => {
				uni.showToast({
					title: '复制成功'
				})
			}
		});
	};

	// 总扣除金额
	const totalPenalty = computed(() => {
		return orderList.filter(item => item.selected)
			.reduce((sum, item) => sum + (item.penaltyAmount || 0), 0)
	})
	// 总返还金额
	const totalRefund = computed(() => {
		return orderList.filter(item => item.selected)
			.reduce((sum, item) => sum + (item.refundAmount || 0), 0)
	})

	// ====== 工具函数 ======
	const getOverdueDays = (startTimeStr) => {
		const now = new Date()
		const start = new Date(startTimeStr.replace(' ', 'T'))
		if (isNaN(start.getTime())) return 0
		const diffDays = Math.floor((now - start) / (1000 * 60 * 60 * 24))
		return Math.max(0, diffDays)
	}

	const getPenaltyRate = (days) => {
		for (const rule of shopGzList) {
			if (days <= rule.days) return rule.amount
		}
		return 0
	}

	// 计算所有选中订单的扣除金额和返还金额
	const calculatePenaltyForItem = (item) => {
		if (!item.selected) {
			// 如果取消选中，可清空计算字段（可选）
			delete item.overdueDays
			delete item.penaltyAmount
			delete item.refundAmount
			return
		}

		const days = getOverdueDays(item.startTime)
		const rate = getPenaltyRate(days)
		const penalty = item.amount * rate
		const refund = item.amount - penalty


		item.overdueDays = days
		item.penaltyAmount = Number(penalty.toFixed(2))
		item.refundAmount = Number(refund.toFixed(2))
		// console.log(item, "itemitem")
	}

	// // 切换管理状态
	const toggleManageMode = () => {
		isManageMode.value = !isManageMode.value
	};

	const selectedItems = ref([])
	// 是否全选
	const isAllSelected = computed(() => {
		return orderList.length > 0 && orderList.every(item => item.selected)
	});
	const toggleSelectAll = () => {
		let shouldSelect = !isAllSelected.value
		orderList.forEach(item => {
			if (item.orderStatus == 2) {
				item.selected = shouldSelect
			} else {
				uni.showToast({
					title: '没有可取消订单',
					icon: 'none'
				})
			}
		})
		orderList.forEach(calculatePenaltyForItem)
		updateSelectedItems() // 同步到新数组
		console.log(orderList, "orderListorderList")
	};

	const updateSelectedItems = () => {
		selectedItems.value = orderList.filter(item => item.selected)
	};
	// 选择单个
	const toggleItem = (item) => {
		if (item.orderStatus == 2) {
			item.selected = !item.selected
			updateSelectedItems() // 同步到新数组
			calculatePenaltyForItem(item)
		} else {
			uni.showToast({
				title: '没有可取消订单',
				icon: 'none'
			})
		}
	};
	// 导出
	const exportApplySJ = () => {
		uni.showLoading({
			title: '请稍后...'
		});
		let data = {
			baseInfoId: baseInfoId.value
		}
		proxy.$http.postJson('/app/baseInfo/exportApplyList', data).then(res => {
			uni.hideLoading();
			if (res.code === 0) {
				const url = res.data.path; // 后端返回的完整 HTTPS 下载地址

				// ======================
				// H5 平台处理
				// ======================
				// #ifdef H5
				uni.showModal({
					title: '复制链接前往浏览器下载',
					content: url,
					success: function(res) {
						if (res.confirm) {
							uni.setClipboardData({
								data: url,
								success: r => {
									uni.showToast({
										title: '复制成功'
									})
								}
							});
						}
					}
				})
				// #endif
				// ======================
				// 微信小程序
				// ======================
				// #ifdef MP-WEIXIN
				uni.downloadFile({
					url,
					success: (resDl) => {
						if (resDl.statusCode === 200) {
							uni.openDocument({
								filePath: resDl.tempFilePath,
								success: () => console.log('打开成功'),
								fail: () => uni.showToast({
									title: '无法打开文件',
									icon: 'none'
								})
							});
						} else {
							uni.showToast({
								title: '下载失败',
								icon: 'none'
							});
						}
					},
					fail: () => uni.showToast({
						title: '网络错误',
						icon: 'none'
					})
				});
				// #endif

				// ======================
				// App 端（iOS/Android）
				// ======================
				// #ifdef APP-PLUS
				const task = plus.downloader.createDownload(
					url, {},
					(download, status) => {
						if (status === 200) {
							plus.runtime.openFile(download.filename);
						} else {
							uni.showToast({
								title: '下载失败',
								icon: 'none'
							});
						}
					}
				);
				task.start();
				// #endif
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				});
			}
		}).catch(err => {
			uni.hideLoading();
			uni.showToast({
				title: '请求失败',
				icon: 'none'
			});
		});
	};
	const showOrderInfo = (item) => {
		showOrder.value = true
		Object.assign(orderInfo, item)
	};

	const changeTimePeriod = (item, index) => {
		timePeriodIndex.value = index
		console.log(timePeriodIndex.value, 'timePeriodIndex.value')
		Object.assign(timePeriodInfo, item)
		console.log(timePeriodInfo, 'timePeriodInfotimePeriodInfo')
	};

	// 重置
	const reset = () => {
		showDate.value = false
		timePeriodIndex.value = null
		Object.keys(timePeriodInfo).forEach(key => delete timePeriodInfo[key]);
		getMyOrderList()
	};

	const orderListSearch = (e) => {
		orderNum.value = e
		page.value = 1
		getMyOrderList()
	};

	const orderListChange = (e) => {
		if (e.length == 0) {
			orderNum.value = ''
			page.value = 1
			getMyOrderList()
		}
	};

	const orderListClear = (e) => {
		orderNum.value = ''
		page.value = 1
		getMyOrderList()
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
			uni.hideLoading()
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
	const priceKc = ref(0);
	const priceSy = ref(0);
	// 获取违约金额
	const getOrderCan = (item) => {
		let order = {
			type: 2, //1=用户 2=商家
			travelStartTime: item.startTime
		}
		proxy.$http.get('/app/breachPolicy/getRate', order).then(res => {
			if (res.code == 0) {
				showCancel.value = true

				const payMoney = Number(item.amount) || 0;
				const penaltyRate = Number(res.data) || 0; // 如 0.05

				// 计算扣除的违约金（保留2位小数）
				const deductedAmount = Number((payMoney * penaltyRate).toFixed(2));

				// 计算剩余到账金额（保留2位小数）
				const remainingAmount = Number((payMoney - deductedAmount).toFixed(2));


				item.priceKc = deductedAmount; // 扣除的违约金
				item.priceSy = remainingAmount; // 剩余到账金额

				Object.assign(orderInfo, item)
				console.log(item, "itemitemitemitem")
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
		let data = {
			orderIds: [],
			userId: uni.getStorageSync('userId')
		};
		let modalText = '取消所选订单吗?'
		if (selectedItems.value.length > 0) {
			data.orderIds = [...selectedItems.value.map(item => {
				return item.orderId
			})]
			modalText = '取消所选订单吗?'
		} else {
			data.orderIds = [orderInfo.orderId]
			// modalText = '取消当前订单预计扣除违约金' + orderInfo.priceKc + '元,剩余返回金额预计为' + orderInfo.priceSy + '元,具体以实际到账为准。'
			modalText = '取消当前订单预计扣除违约金' + orderInfo.priceKc + '元,具体以实际扣除金额为准。'
		}
		showCancel.value = false

		uni.showModal({
			title: '提示',
			content: modalText,
			success: function(res) {
				if (res.confirm) {
					uni.showLoading({
						title: '请稍后...'
					})
					proxy.$http.postJson('/app/order/shopCancel', data).then(res => {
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
			orderStatus: orderStatus.value,
			// 订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）
			baseInfoId: baseInfoId.value,
			orderNum: orderNum.value
		};
		if (Object.keys(timePeriodInfo).length > 0) {
			data.timePeriodId = timePeriodInfo.id
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/baseInfo/applyList', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				res.data.records.map(item => {
					item.selected = false
				})
				if (page.value === 1) {
					orderList.splice(0, orderList.length, ...res.data.records);
				} else {
					orderList.push(...res.data.records);
				}
				console.log(orderList, "orderList")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const searchOrderList = () => {
		getMyOrderList()
		showDate.value = false
	};
	// 订单状态
	const orderStatusText = (val) => {
		// 订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）11已核销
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
		}
	};
	const clickTabs = (e) => {
		orderStatus.value = e.id
		page.value = 1
		currentIndex.value = e.index
		getMyOrderList()
	}
	const routeGoInfo = (url, item) => {
		uni.navigateTo({
			url: url
		})
		uni.setStorageSync('orderInfo', item)
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};

	const baseInfo = reactive({});

	const getBaseInfo = () => {
		let data = {
			baseInfoId: baseInfoId.value,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/baseInfo/info', data).then(res => {
			if (res.code == 0) {
				Object.assign(baseInfo, res.data)
				// 团游月份列表
				let result = [];
				baseInfo.travelTimePeriodVoList.forEach(item => {
					if (Array.isArray(item.travelTimePeriodList)) {
						item.travelTimePeriodList.forEach(timeItem => {
							result.push({
								id: timeItem.id,
								startTime: timeItem.startTime,
								endTime: timeItem.endTime
							});
						});
					}
				});
				// timePeriodIndex.value = 0
				dateList.splice(0, dateList.length, ...result);
				// Object.assign(timePeriodInfo, dateList[0])
				console.log(dateList, "dateListdateList")
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	const baseInfoId = ref('');
	const userCanGz = ref('');
	const shopCanGz = ref('');
	onLoad(option => {
		if (option.baseInfoId) {
			baseInfoId.value = option.baseInfoId
			getBaseInfo()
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

	.yuyueBtn {
		background: linear-gradient(0deg, #4CB6FF 0%, #7cd6ff 100%);
		padding: 0 40rpx;
		color: #FFFFFF;
		margin-right: 30rpx;
		height: 70rpx;
		line-height: 70rpx;
		border-radius: 35rpx;
		margin-top: 5rpx;
		font-size: 28rpx;
	}

	.fixedBox {
		position: fixed;
		bottom: 0;
		width: 100%;
		height: 120rpx;
		display: flex;
		justify-content: space-between;
		align-items: center;
		background-color: #FFFFFF;
	}

	.topBtn {
		color: #FFFFFF;
		font-size: 28rpx;
		background-color: #4CB6FF;
		font-size: 28rpx;
		line-height: 50rpx;
		padding: 0 15rpx;
		border-radius: 8rpx;
		margin: 0 10rpx;
	}

	.timeBox_aic {
		background-color: #4CB6FF;
		width: 30%;
		font-size: 28rpx;
		color: #FFFFFF;
		border-radius: 12rpx;
		padding: 0 15rpx;
		text-align: center;
		margin-right: 15rpx;
		height: 65rpx;
		line-height: 65rpx;
	}

	.timeBox {
		background-color: #e3e7ec;
		width: 30%;
		font-size: 28rpx;
		color: #666666;
		border-radius: 12rpx;
		padding: 0rpx 15rpx;
		text-align: center;
		margin-right: 15rpx;
		height: 65rpx;
		line-height: 65rpx;
	}

	.timeBox:nth-child(3n) {
		margin-right: 0 !important;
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
		margin-top: 50rpx;
	}

	.orderBtnBor {
		border-radius: 32rpx;
		border: solid 2rpx #999999;
		width: 170rpx;
		height: 62rpx;
		font-size: 24rpx;
		line-height: 62rpx;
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
		padding: 30rpx 0 10rpx 0;
	}

	.orderList {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 120rpx);
		margin: auto;
		margin-bottom: 20rpx;
		// display: flex;
		// align-items: center;
		// justify-content: space-between;
		padding: 30rpx;
	}
</style>