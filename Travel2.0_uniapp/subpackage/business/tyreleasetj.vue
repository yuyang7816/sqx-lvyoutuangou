<template>
	<view class="">
		<view class="content">
			<view class="tipsCont">
				<view class="f28" style="font-weight: 700;">交通费用</view>
				<view class=" " style="height: max-content;">
					<up-textarea v-model="transportationExpenseDesc" placeholder="请输入交通费用说明" border="none" autoHeight
						:maxlength="-1" style="margin-left: -15rpx;width:calc(100% - 30rpx);"></up-textarea>
				</view>
			</view>
			<view class="tipsCont">
				<view class="f28" style="font-weight: 700;">住宿费用</view>
				<view class=" " style="height: max-content;">
					<up-textarea v-model="hotelExpenseDesc" placeholder="请输入住宿费用说明" border="none" autoHeight :maxlength="-1"
						style="margin-left: -15rpx;width:calc(100% - 30rpx);"></up-textarea>
				</view>
			</view>
			<view class="tipsCont">
				<view class="f28" style="font-weight: 700;">餐食费用</view>
				<view class=" " style="height: max-content;">
					<up-textarea v-model="repastExpenseDesc" placeholder="请输入餐食费用说明" border="none" autoHeight :maxlength="-1"
						style="margin-left: -15rpx;width:calc(100% - 30rpx);"></up-textarea>
				</view>
			</view>
			<view class="tipsCont">
				<view class="f28" style="font-weight: 700;">景点门票</view>
				<view class=" " style="height: max-content;">
					<up-textarea v-model="ticket" placeholder="请输入景区门票费用说明" border="none" autoHeight :maxlength="-1"
						style="margin-left: -15rpx;width:calc(100% - 30rpx);"></up-textarea>
				</view>
			</view>
			<view class="tipsCont">
				<view class="f28" style="font-weight: 700;">费用不含说明</view>
				<view class=" " style="height: max-content;">
					<up-textarea v-model="expenseExclude" placeholder="请输入费用不包含的说明内容" border="none" autoHeight :maxlength="-1"
						style="margin-left: -15rpx;width:calc(100% - 30rpx);"></up-textarea>
				</view>
			</view>
			<view class="tipsCont">
				<view class="f28" style="font-weight: 700;">购买须知</view>
				<view class=" " style="height: max-content;">
					<up-textarea v-model="note" placeholder="请输入购买须知说明" border="none" autoHeight :maxlength="-1"
						style="margin-left: -15rpx;width:calc(100% - 30rpx);"></up-textarea>
				</view>
			</view>
			<view class="cjBtn" @click="confirmBtn">确认提交</view>
			<view style="height: 50rpx;"></view>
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
		onPullDownRefresh,
		onReachBottom,
		onReady
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js';
	const {
		proxy
	} = getCurrentInstance();
	//交通费用说明
	const transportationExpenseDesc = ref('');
	//住宿费用说明
	const hotelExpenseDesc = ref('');
	//餐饮费用说明
	const repastExpenseDesc = ref('');
	//景点门票说明
	const ticket = ref('');
	//费用不包含说明
	const expenseExclude = ref('');
	//购买须知
	const note = ref('');

	// 删除数组中指定元素
	const omitKeysFromObjects = (obj, keysToOmit) => {
		// 如果是数组，处理每个元素
		if (Array.isArray(obj)) {
			return obj.map(item => omitKeysFromObjects(item, keysToOmit));
		}
		// 如果是对象，删除指定键，并处理子对象
		if (obj && typeof obj === 'object') {
			const newObj = {};
			for (const key in obj) {
				if (!keysToOmit.includes(key)) {
					newObj[key] = omitKeysFromObjects(obj[key], keysToOmit);
				}
			}
			return newObj;
		}
		// 直接返回
		return obj;
	};
	// 提交团游信息
	const confirmBtn = () => {
		let from = uni.getStorageSync('dataFrom');
		if (uni.getStorageSync('dataFrom')) {
			from.slideshowImg = from.slideshowImg.toString()
			from.travelTimePeriodList.map(item => {
				item.endTime = item.endTime
				item.startTime = item.startTime
				delete item.tyDate
				delete item.date
				delete item.dateList
				item.travelJourneyList.map(img => {
					img.afternoonImg = img.afternoonImg.toString()
					img.forenoonImg = img.forenoonImg.toString()
					img.scenicSpotImg = img.scenicSpotImg.toString()

					delete img.tipsShow
					delete img.flag
				})
			})
			console.log(from.travelTimePeriodList, "from.travelTimePeriodList")
			// return
			const keysToRemove = ['detailChart', 'daysNumber']; //需要删除的键名
			from.travelTimePeriodList = omitKeysFromObjects(from.travelTimePeriodList, keysToRemove); //删除后的数组
			console.log(from, "from")
			from.detailImg = from.detailImg.toString()
			from.slideshowImg = from.slideshowImg.toString()
			from.slideshowImg = from.slideshowImg.toString()
		}

		// return
		let tagValue = '';
		if (!transportationExpenseDesc.value) {
			uni.showToast({
				title: "请填写交通费用说明",
				icon: 'none'
			})
			return
		}
		if (!hotelExpenseDesc.value) {
			uni.showToast({
				title: "请填写住宿费用说明",
				icon: 'none'
			})
			return
		}
		if (!repastExpenseDesc.value) {
			uni.showToast({
				title: "请填写餐饮费用说明",
				icon: 'none'
			})
			return
		}
		if (!ticket.value) {
			uni.showToast({
				title: "请填写景点门票说明",
				icon: 'none'
			})
			return
		}
		if (!expenseExclude.value) {
			uni.showToast({
				title: "请填写费用不包含说明",
				icon: 'none'
			})
			return
		}
		if (!note.value) {
			uni.showToast({
				title: "请填写购买须知",
				icon: 'none'
			})
			return
		}

		let data = {
			transportationExpenseDesc: transportationExpenseDesc.value,
			hotelExpenseDesc: hotelExpenseDesc.value,
			repastExpenseDesc: repastExpenseDesc.value,
			ticket: ticket.value,
			expenseExclude: expenseExclude.value,
			note: note.value
		}
		let query = {}
		let url = '';
		if (baseInfoId.value) {
			let xgDataFrom = uni.getStorageSync('xgDataFrom');
			// xgDataFrom.travelTimePeriodVoList.map(item => {
			// 	delete item.date
			// 	delete item.dateList
			// 	item.travelTimePeriodList.map(option => {
			// 		option.travelJourneyList.map(img => {
			// 			img.afternoonImg = img.afternoonImg.toString()
			// 			img.forenoonImg = img.forenoonImg.toString()
			// 			img.scenicSpotImg = img.scenicSpotImg.toString()

			// 			delete img.tipsShow
			// 			delete img.flag
			// 		})
			// 	})
			// })
			// xgDataFrom.travelTimePeriodList.map(item => {
			// 	item.travelJourneyList.map(img => {
			// 		img.afternoonImg = img.afternoonImg.toString()
			// 		img.forenoonImg = img.forenoonImg.toString()
			// 		img.scenicSpotImg = img.scenicSpotImg.toString()

			// 		delete img.tipsShow
			// 		delete img.flag
			// 	})
			// })
			// xgDataFrom.detailImg = xgDataFrom.detailImg.toString()
			delete xgDataFrom.travelTimePeriodList
			delete xgDataFrom.travelTimePeriodVoList
			delete xgDataFrom.applyCount
			delete xgDataFrom.type
			delete xgDataFrom.updateTime
			delete xgDataFrom.views
			delete xgDataFrom.visaExempt
			delete xgDataFrom.hasCollect
			delete xgDataFrom.createTime
			delete xgDataFrom.commentVo
			delete xgDataFrom.publisherId
			delete xgDataFrom.status

			xgDataFrom.detailImg = xgDataFrom.detailImg.toString()
			xgDataFrom.slideshowImg = xgDataFrom.slideshowImg.toString()
			url = '/app/baseInfo/update'
			query = {
				...data,
				...xgDataFrom,
				id: baseInfoId.value,
				publisherId: dataFrom.publisherId
			}
			console.log(xgDataFrom, "xgDataFromxgDataFrom")
		} else {
			url = '/app/baseInfo/save'
			query = {
				...data,
				...from
			}
		}
		if (query.slideshowImg) {
			query.slideshowImg = query.slideshowImg.toString()
		}

		if (!baseInfoId.value) {
			query.tag = query.tag.map(item => item.value).join(',')
			query.travelTimePeriodList.map(item => {
				item.startTime = item.startTime + ':00'
				item.endTime = item.endTime + ':59'
			})
		}
		if (query.imgUrl) {
			query.imgUrl = query.imgUrl.toString()
		}

		// 删除指定元素
		const keysToRemove = ['daysNumber']; //需要删除的键名
		query.travelTimePeriodList = omitKeysFromObjects(query.travelTimePeriodList, keysToRemove); //删除后的数组
		console.log(query, "aaaaaaaaaaa")
		proxy.$http.postJson(url, query).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: baseInfoId.value ? '修改成功' : "提交成功",
					icon: 'none'
				})
				uni.removeStorageSync('dataFrom')
				setTimeout(() => {
					uni.redirectTo({
						url: '/subpackage/business/businessCenter'
					}, 500)
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
				uni.removeStorageSync('dataFrom')
			}
		})
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const dataFrom = reactive({});
	const getInfo = () => {
		let data = {
			baseInfoId: baseInfoId.value
		};
		proxy.$http.get('/app/baseInfo/info', data).then(res => {
			if (res.code == 0) {
				Object.assign(dataFrom, res.data)
				transportationExpenseDesc.value = dataFrom.transportationExpenseDesc
				hotelExpenseDesc.value = dataFrom.hotelExpenseDesc
				repastExpenseDesc.value = dataFrom.repastExpenseDesc
				ticket.value = dataFrom.ticket
				expenseExclude.value = dataFrom.expenseExclude
				note.value = dataFrom.note
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	const baseInfoId = ref('');
	onLoad(option => {
		if (uni.getStorageSync('token')) {
			if (option.baseInfoId) {
				baseInfoId.value = option.baseInfoId
				// 有baseInfoId就是修改,获取详情回显
				getInfo()
			}
		}
	});
	onShow(() => {});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>
<style lang="scss" scoped>
	page {
		background-color: #FFFFFF;
	}

	.saveBtn {
		text-align: center;
		margin-top: 30rpx;
	}

	.addimage {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		border: 1px solid #CCCCCC;
		width: 160rpx;
		height: 160rpx;
		text-align: center;
	}

	.tipsCont {
		width: calc(100% - 80rpx);
		padding: 30rpx;
		border: 1px solid #CCCCCC;
		background: #FFFFFF;
		border-radius: 24rpx;
		overflow: hidden;
		margin: auto;
		margin-bottom: 20rpx;
	}

	:deep().uni-textarea-textarea {
		min-height: 100rpx !important;
		font-size: 24rpx;
		color: #666666;
	}

	:deep().uni-textarea-wrapper {
		min-height: 100rpx !important;
		font-size: 24rpx;
		color: #666666;
	}

	.inputxc {
		border: 1rpx solid #CCCCCC;
		border-radius: 24rpx;
		background: #F7F7F7;
		padding: 30rpx 20rpx;
	}

	.trip {
		border: solid 1rpx #999999;
		border-radius: 24rpx;
		width: 100%;
		margin: auto;
	}

	.trip-image {
		padding: 0 30rpx 30rpx 30rpx;
		display: flex;
		justify-content: space-between;

		image {
			width: calc((100% / 2) - 10rpx);
			height: 160rpx;
		}
	}

	.trip-title {
		padding: 0rpx 0 17rpx 0;
	}

	.cjBtn {
		width: calc(100% - 60rpx);
		margin: auto;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		border-radius: 50rpx;
		text-align: center;
		z-index: 8;
		color: #FFFFFF;
		height: 100rpx;
		line-height: 100rpx;
		margin: 50rpx auto;
	}

	.content {
		width: calc(100% - 60rpx);
		margin: auto;
		margin-top: 25rpx;
		padding-bottom: 1rpx;
	}

	.fbbox {
		border: 1rpx solid #999999;
		padding: 30rpx;
		border-radius: 24rpx;
		margin-bottom: 20rpx;
	}

	.input {
		text-align: right;
	}
</style>