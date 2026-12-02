<template>
	<view class="">
		<view class="content">
			<view class="flex justify-between align-center fbbox">
				<view class="f28">团游标题</view>
				<input type="text" placeholder="请输入团游标题" class="f28 input" v-model="dataFrom.title" />
			</view>
			<view class="flex justify-between align-center fbbox" v-for="(item,index) in dataFrom.tag" :key="index">
				<view class="f28">{{index+1}}.团游标签</view>
				<input type="text" placeholder="请输入团游标签" class="f28 input" v-model="item.value" />
				<view style="color: #4BB6FF;font-size: 28rpx;font-weight: 500;" @click="addTag" v-if="index == 0">添加</view>
				<view style="color: #4BB6FF;font-size: 28rpx;font-weight: 500;" @click="delTag(index)" v-if="index != 0">删除
				</view>
			</view>
			<view class="flex justify-between align-center fbbox" style="padding: 15rpx 30rpx;">
				<view class="f28">目的地范围</view>
				<up-radio-group v-model="dataFrom.cityType" placement="row" @change="groupChange">
					<up-radio :customStyle="{marginBottom: '8px'}" v-for="(item, index) in radiolist1" :key="index"
						:label="item.name" :name="item.cityType">
					</up-radio>
				</up-radio-group>
			</view>
			<view class="flex justify-between align-center fbbox"
				@click="routerGo('/pages/index/citys/mddCitys?type='+dataFrom.cityType+'&pageText=目的地')">
				<view class="f28">目的地</view>
				<view class="f28 input" style="color: gray;">{{dataFrom.city||'请选择目的地'}}</view>
			</view>
			<view class="flex justify-between align-center fbbox"
				@click="routerGo('/pages/index/citys/mddCitys?type='+dataFrom.cityType+'&pageText=出发地')">
				<view class="f28">出发地</view>
				<!-- <input type="text" placeholder="请输入出发地" class="f28 input" v-model="dataFrom.departurePlace" /> -->
				<view class="f28 input" style="color: gray;">{{dataFrom.departurePlace||'请输入出发地'}}</view>
			</view>
			<view class="flex justify-between align-center fbbox" @click="chooseLocation">
				<view class="f28">集合地点</view>
				<!-- <input type="text" placeholder="请输入集合地点" class="f28 input" v-model="dataFrom.assemblyPlace" /> -->
				<view class="f28 input" style="color: gray;width: 75%;">{{dataFrom.assemblyPlace||'请输入集合地点'}}</view>
			</view>
			<view class="flex justify-between align-center fbbox">
				<view class="f28">成团人数</view>
				<input type="number" placeholder="请输入成团人数" class="f28 input" v-model="dataFrom.number" />
			</view>
			<view class="flex justify-between align-center fbbox">
				<view class="f28">团游价格</view>
				<input type="digit" placeholder="请输入团游价格" class="f28 input" v-model="dataFrom.price" />
			</view>
			<!-- 已选日期数组 -->
			<view :class="monthList.length> 0?'fbbox':''"
				:style="{'padding':monthList.length > 0?'8rpx 30rpx 15rpx 30rpx':''}">
				<up-tabs :list="monthList" :activeStyle="{ color: '#4CB6FF',fontSize: '28rpx',}" :scrollable="true"
					@click="changeMonth" v-if="monthList.length > 0"></up-tabs>
				<scroll-view class="scroll_tab margin-top-sm" :scroll-x="true" v-if="monthList.length > 0">
					<template v-for="(detail,indexs) in dataFrom.travelTimePeriodList" :key="indexs">
						<template v-for="(option,index) in detail.tyDate">
							<view class="time_" v-if="(option.month+'月') == selMonth">
								<image src="/subpackage/static/guanbi.png" mode=""
									@click.stop="delTimeInfo(option,index,detail.tyDate,indexs)"
									style="width: 30rpx;height: 30rpx;display: block;margin: 10rpx 10rpx 10rpx auto;"></image>
								<view class="" @click="xgDate(option.startTime,option.endTime,option.daysList.length)">
									<view class="c33 f22 flex align-center justify-between"
										style="width: calc(100% - 55rpx);margin: auto;">
										<view class="">{{option.startText}}</view>
										<view class="">{{option.endText}}</view>
									</view>
									<view class="c33 f22 flex align-center justify-between"
										style="width: calc(100% - 35rpx);margin: auto;padding-top: 5rpx;padding-bottom: 15rpx;">
										<view class="">{{option.startTime.slice(5,10).replace(/-/g, '.')}}</view>
										<view class=""> —</view>
										<view class="">{{option.endTime.slice(5,10).replace(/-/g, '.')}}</view>
									</view>
								</view>
								<view class="c33 f22 text-center ym">修改</view>
							</view>
						</template>
					</template>
				</scroll-view>
				<view class="align-center fbbox margin-top-sm" style="text-align: center;font-weight: 700;border:dashed 1rpx ;"
					@click="addTimeList">
					添加旅游时间</view>
			</view>
			<view class="align-center fbbox" @click="upImg('封面',dataFrom.imgUrl)">
				<view class="f32" style="margin-bottom: 20rpx;font-weight: 700;">封面图</view>
				<image src="/static/image/mdd/addphone.png" mode="" style="width: 150rpx;height: 150rpx;border-radius: 12rpx;"
					v-if="!dataFrom.imgUrl">
				</image>
				<template v-if="dataFrom.imgUrl">
					<view style="	position: relative;display: inline-block;padding-top: 20rpx;">
						<image :src="dataFrom.imgUrl" mode="aspectFill" style="width: 150rpx;height: 150rpx;border-radius: 12rpx;">
						</image>
						<view style="z-index: 9;position: absolute;top: 6rpx;right: -12rpx;"
							@click.stop="delImg(dataFrom.imgUrl,0,'封面')">
							<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
						</view>
					</view>
				</template>
			</view>
			<view class="align-center fbbox" @click="upImg('群聊',dataFrom.qrCode)">
				<view class="f32" style="margin-bottom: 20rpx;font-weight: 700;">群聊二维码</view>
				<image src="/static/image/mdd/addphone.png" mode="" style="width: 150rpx;height: 150rpx;border-radius: 12rpx;"
					v-if="!dataFrom.qrCode">
				</image>
				<template v-if="dataFrom.qrCode">
					<view style="	position: relative;display: inline-block;padding-top: 20rpx;">
						<image :src="dataFrom.qrCode" mode="aspectFill" style="width: 150rpx;height: 150rpx;border-radius: 12rpx;">
						</image>
						<view style="z-index: 9;position: absolute;top: 6rpx;right: -12rpx;"
							@click.stop="delImg(dataFrom.qrCode,0,'群聊')">
							<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
						</view>
					</view>
				</template>
			</view>
			<view class="align-center fbbox" @click="upImg('轮播',dataFrom.slideshowImg)"
				v-if="dataFrom.slideshowImg&&dataFrom.slideshowImg.length > 0">
				<view class="f32" style="margin-bottom: 20rpx;font-weight: 700;">主页轮播图</view>
				<view class="flex align-center flex-wrap">
					<view style="	position: relative;display: inline-block;padding-top: 20rpx;"
						v-for="(item,index) in dataFrom.slideshowImg" :key="index">
						<image :src="item" mode="aspectFill" class="lbImg">
						</image>
						<view style="z-index: 9;position: absolute;top: 6rpx;right: -12rpx;"
							@click.stop="delImg(dataFrom.slideshowImg,index,'轮播')">
							<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
						</view>
					</view>
					<image src="/static/image/mdd/addphone.png" mode=""
						style="width: 145rpx;height: 145rpx;border-radius: 12rpx;margin-right: 10rpx;"
						v-if="dataFrom.slideshowImg.length <= 8">
					</image>
				</view>
			</view>
			<view class="align-center fbbox" @click="upImg('活动',dataFrom.detailImg)">
				<view class="f32" style="margin-bottom: 20rpx;font-weight: 700;">活动详情图</view>
				<view class="flex align-center flex-wrap" v-if="dataFrom&&dataFrom.detailImg&&dataFrom.detailImg.length > 0">
					<view style="	position: relative;display: inline-block;padding-top: 20rpx;"
						v-for="(item,index) in dataFrom.detailImg" :key="index">
						<image :src="item" mode="aspectFill" class="lbImg"></image>
						<view style="z-index: 9;position: absolute;top: 6rpx;right: -12rpx;"
							@click.stop="delImg(dataFrom.detailImg,index,'活动')">
							<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
						</view>
					</view>
					<image src="/static/image/mdd/addphone.png" mode=""
						style="width: 145rpx;height: 145rpx;border-radius: 12rpx;margin-right: 10rpx;"
						v-if="dataFrom.detailImg.length <= 8">
					</image>
				</view>
			</view>
		</view>
		<view class="cjBtn" @click="goNext">下一步</view>
		<view style="height: 50rpx;"></view>
		<!-- <up-calendar :show="showDate" @close="dateclose" mode="range" @confirm="confirm" :minDate="minDate"></up-calendar> -->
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
	import {
		groupByWeek
	} from '@/utils/dateUtils';
	const {
		proxy
	} = getCurrentInstance();
	import config from '@/common/config.js'

	// 目的地信息
	const cityInfo = reactive({});
	const radiolist1 = reactive([{
			name: '国内',
			cityType: 1,
		},
		{
			name: '国外',
			cityType: 2,
		}
	]);

	// 选择集合地点
	const chooseLocation = () => {
		uni.chooseLocation({
			success: function(res) {
				console.log('位置名称：' + res.name);
				console.log('详细地址：' + res.address);
				console.log('纬度：' + res.latitude);
				console.log('经度：' + res.longitude);
				reverseMapCode(res.latitude, res.longitude)
			}
		});
	};

	// 删除时间段
	const delTimeInfo = (item, index, tyDateList, TimePeriodListIndexs) => {
		uni.showModal({
			title: '提示',
			content: '确认删除当前时间段和行程吗？',
			success: function(res) {
				if (res.confirm) {
					console.log(dataFrom.travelTimePeriodList[TimePeriodListIndexs],
						"dataFrom.travelTimePeriodList[TimePeriodListIndexs]")
					tyDateList.splice(index, 1)
					if (dataFrom.travelTimePeriodList[TimePeriodListIndexs].tyDate.length == 0) {
						monthList.splice(selMonth, 1)
					}
				}
			}
		})
	};
	const reverseMapCode = (lat, lng) => {
		let data = {
			lat: lat,
			lng: lng
		}
		proxy.$http.get('/app/map/getByLatAndLng', data).then(res => {
			if (res.code == 0) {
				dataFrom.assemblyPlace = res.data.city + res.data.district + res.data.address
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	const radiovalue1 = ref('1');
	const cityType = ref(1);
	const groupChange = (n) => {
		dataFrom.cityType = n
		dataFrom.city = ''
		dataFrom.departurePlace = ''
		console.log('groupChange', dataFrom.cityType);
	};

	const minDate = ref('');
	const getDate = () => {
		// 获取当前时间后一天的时间戳（毫秒）
		const now = new Date();
		const nextDay = new Date(now);
		nextDay.setDate(now.getDate() + 1); // 加一天

		const timestamp = nextDay.getTime(); // 毫秒时间戳
		minDate.value =
			console.log(timestamp);
	};

	const showDate = ref(false);
	// const tipsShow = ref(false);
	const value = ref('');
	// 详细行程弹框
	const showAddXc = ref(false);
	// 当前展示的详细行程下标
	const addXcIndex = ref(0);
	// 团游信息
	const dataFrom = reactive({
		title: '', //团游标题
		tag: [{
			value: ''
		}], //团游标签多个，逗号分隔
		departurePlace: '', //出发地
		assemblyPlace: '', //集合地点
		imgUrl: '', //封面图
		slideshowImg: [], //轮播图多个，逗号分隔
		price: '', //价格
		number: '', //成团人数
		travelTimePeriodList: [], //旅游时间段列表
		city: '', //目的地
		cityType: 1,
		qrCode: '',
		detailImg: []
	})
	// 团游日期区间
	const tyDateInfo = reactive({});
	// 添加团游每天内容
	const travelJourneyInfo = reactive({});


	const addTimeList = () => {
		let allDateList = []
		if (dataFrom.travelTimePeriodList.length > 0) {
			dataFrom.travelTimePeriodList.map(item => {
				item.tyDate.map(option => {
					allDateList.push(option)
				})
			})
		}
		uni.setStorageSync('allDateList', allDateList)
		routerGo('/subpackage/business/addTimeAndXcInfo')
	};


	// 清空
	const clearShowInfo = () => {
		let obj = {};
		Object.keys(showDateContInfo).forEach(key => {
			delete showDateContInfo[key]
		})
		console.log(showDateContInfo, "showDateContInfo")
	};
	// 展示所选指定团游
	const openContInfo = (item) => {
		Object.assign(travelJourneyInfo, item)
		item.tipsShow = true
		travelJourneyInfo.tipsShow = true
		console.log(travelJourneyInfo, "travelJourneyInfo")
	};
	// 关闭展示内容
	const closeContInfo = (item) => {
		item.tipsShow = false
		travelJourneyInfo.tipsShow = false
		Object.assign(travelJourneyInfo, {})
		console.log(travelJourneyInfo, "travelJourneyInfo")
	};

	const goNext = () => {
		if (!dataFrom.title) {
			uni.showToast({
				title: "请输入团游标题",
				icon: 'none'
			})
			return
		}
		if (dataFrom.tag.length == 0) {
			uni.showToast({
				title: "请输入团游标签",
				icon: 'none'
			})
			return
		}
		let hasEmptyValue = dataFrom.tag.some(item => item.value === '');
		if (hasEmptyValue == true) {
			uni.showToast({
				title: "请输入团游标签",
				icon: 'none'
			})
			return
		}
		if (!dataFrom.cityType) {
			uni.showToast({
				title: "请选择目的地范围",
				icon: 'none'
			})
			return
		}
		if (!dataFrom.city) {
			uni.showToast({
				title: "请选择目的地",
				icon: 'none'
			})
			return
		}
		if (!dataFrom.departurePlace) {
			uni.showToast({
				title: "请输入出发地",
				icon: 'none'
			})
			return
		}
		if (!dataFrom.assemblyPlace) {
			uni.showToast({
				title: "请输入集合地",
				icon: 'none'
			})
			return
		}
		if (!dataFrom.number || dataFrom.number <= 0) {
			uni.showToast({
				title: "请输入成团人数",
				icon: 'none'
			})
			return
		}
		if (!dataFrom.price || dataFrom.price <= 0) {
			uni.showToast({
				title: "请输入团游价格",
				icon: 'none'
			})
			return
		}
		if (dataFrom.travelTimePeriodList.length == 0) {
			uni.showToast({
				title: "请添加团游时间",
				icon: 'none'
			})
			return
		}
		if (dataFrom.imgUrl.length == 0) {
			uni.showToast({
				title: "请添加团游封面图",
				icon: 'none'
			})
			return
		}
		if (!dataFrom.qrCode) {
			uni.showToast({
				title: "请添加团游群聊二维码",
				icon: 'none'
			})
			return
		}
		if (dataFrom.slideshowImg.length == 0) {
			uni.showToast({
				title: "请添加团游轮播图",
				icon: 'none'
			})
			return
		}
		if (dataFrom.detailImg.length == 0) {
			uni.showToast({
				title: "请添加团游活动详情图",
				icon: 'none'
			})
			return
		}
		uni.setStorageSync('dataFrom', dataFrom)
		uni.navigateTo({
			url: '/subpackage/business/tyreleasetj'
		})
	};

	// 生成随机数
	const randomString = (length) => {
		let chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
		let randomChars = '';
		for (let i = 0; i < length; i++) {
			randomChars += chars.charAt(Math.floor(Math.random() * chars.length));
		}
		return randomChars;
	};

	// 添加团游标签
	const addTag = () => {
		dataFrom.tag.push({
			value: ''
		})
	};
	// 删除团游标签
	const delTag = (index) => {
		dataFrom.tag.splice(index, 1)
		console.log(index, "sssssssss")
		console.log(dataFrom.tag, "sssssssss")
	};
	const change = (e) => {
		console.log(e, "input输入框")
	}

	//团游日期区间
	const monthList = reactive([]);
	const selMonth = ref('');

	// 修改已选团游日期
	const showDateContInfo = reactive({}); //点击修改的日期内容
	const xgDate = (sTime, eTime) => {
		dataFrom.travelTimePeriodList.map((item, index) => {
			item.isUpdate = null
			if (sTime == item.startTime && eTime == item.endTime) {
				Object.assign(showDateContInfo, item || {})
				showDateContInfo.isUpdateIndex = index
				item.isUpdate = true
			}
		})
		showDateContInfo.dateQjContList = showDateContInfo.travelJourneyList
		console.log(dataFrom.travelTimePeriodList, "dataFrom.travelTimePeriodList")
		// return
		uni.setStorageSync('allTimeAndXcListMsgUpdate', showDateContInfo)
		uni.navigateTo({
			url: '/subpackage/business/addTimeAndXcInfo'
		})
	};

	// 月份筛选
	const changeMonth = (item) => {
		selMonth.value = item.name
	};
	// 上传图片
	const upImg = (type, detailImg) => {
		let count = 9;
		if (type == '封面') {
			count = 1
		} else {
			count = 9
		}
		uni.chooseImage({
			count: count,
			sourceType: ['album', 'camera'],
			success(res) {
				for (let i = 0; i < res.tempFilePaths.length; i++) {
					uni.showLoading({
						title: "上传中..."
					})
					uni.uploadFile({ // 上传接口
						url: config.UPLOAD + '/file/upload',
						filePath: res.tempFilePaths[i],
						name: 'file',
						success: (uploadFileRes) => {
							let url = JSON.parse(uploadFileRes.data);
							console.log(url)
							if (url.code == 0) {
								if (type == '上午') {
									detailImg.unshift(url.data.path)
								} else if (type == '下午') {
									detailImg.unshift(url.data.path)
								} else if (type == '封面') {
									dataFrom.imgUrl = url.data.path
								} else if (type == '轮播') {
									detailImg.push(url.data.path)
								} else if (type == '详情') {
									detailImg.push(url.data.path)
								} else if (type == '行程') {
									detailImg.unshift(url.data.path)
								} else if (type == '群聊') {
									dataFrom.qrCode = url.data.path
								} else if (type == '活动') {
									detailImg.push(url.data.path)
								}
							} else {
								uni.showToast({
									title: url.msg,
									icon: 'none'
								})
							}
							uni.hideLoading();
						}
					});
				}
			},
			fail() {
				uni.showToast({
					title: '上传失败，请重试',
					icon: 'none'
				})
			}
		})
	};

	const delImg = (detailImg, index, type) => {
		if (type == '封面') {
			dataFrom.imgUrl = null
		} else if (type == '群聊') {
			dataFrom.qrCode = null
		} else {
			detailImg.splice(index, 1)
		}
	};
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	onLoad(option => {
		console.log('2222222222222', )
	});
	onShow(() => {
		uni.$once('cityInfo', data => {
			Object.assign(cityInfo, data)
			if (data.pageText == "目的地") {
				dataFrom.city = dataFrom.cityType == 1 ? cityInfo.shortName : cityInfo.countryName
			} else {
				dataFrom.departurePlace = dataFrom.cityType == 1 ? cityInfo.shortName : cityInfo.countryName
			}
			console.log(data, "datadatadata")
		})

		if (uni.getStorageSync('allTimeAndXcListMsg')) {
			let tyDateInfo = uni.getStorageSync('allTimeAndXcListMsg').travelTimePeriodInfo
			let travelJourneyList = uni.getStorageSync('allTimeAndXcListMsg').dateQjContList
			// // 每个日期区间有多少天
			let daysArray = 0;
			tyDateInfo.tyDate.map(item => {
				const exists = monthList.some(existingItem => existingItem.name === item.month + '月');
				if (!exists) {
					monthList.push({
						name: item.month + '月'
					})
				}
				daysArray += item.daysList.length
			})
			// debugger
			let obj = {
				startTime: tyDateInfo.tyDate[0].startTime,
				endTime: tyDateInfo.tyDate[0].endTime,
				daysNumber: daysArray, //每个行程的天数
				tyDate: tyDateInfo.tyDate, //行程区间数组（不传）
				travelJourneyList: travelJourneyList
			}
			// 判断数组中是否有相同的flag
			let isFlagFound = dataFrom.travelTimePeriodList.some(element => element.isUpdate === true);
			if (isFlagFound == true) {
				for (let i = 0; i < dataFrom.travelTimePeriodList.length; i++) {
					if (dataFrom.travelTimePeriodList[i].isUpdate === true) {
						dataFrom.travelTimePeriodList.splice(i, 1, obj);
						break;
					}
				}
			} else {
				dataFrom.travelTimePeriodList.push(obj);
			}

			// console.log()
			selMonth.value = monthList[0].name
			uni.removeStorageSync('allTimeAndXcListMsg')
		}
	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #FFFFFF;
	}

	.itemBox:last-child {
		margin-bottom: 0 !important;
	}

	.u-radio-group--row {
		justify-content: flex-end;
	}

	.lbImg {
		width: 145rpx;
		height: 145rpx;
		border-radius: 12rpx;
		margin-right: 8rpx;
		margin-bottom: 8rpx;
	}

	.lbImg:nth-child(4n) {
		margin-right: 0rpx !important;
	}

	.scroll-view_H {
		white-space: nowrap;
		width: 100%;
	}

	.scroll_tab {
		width: 100%;
		white-space: nowrap;
	}

	.ym {
		background-color: #D9D9D9;
		line-height: 40rpx;
	}

	.time_ {
		background-color: #F7F7F7;
		width: calc((100%/3) - 10rpx);
		border-radius: 15rpx;
		margin-right: 20rpx;
		display: inline-block;
		overflow: hidden;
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
		width: 100%;
		padding: 0 20rpx 30rpx 20rpx;
		border: 1px solid #CCCCCC;
		background: #F2F2F2;
		border-radius: 24rpx;
		overflow: hidden;
	}

	:deep().uni-textarea-textarea {
		min-height: 200rpx !important;
		font-size: 24rpx;
		color: #666666;
	}

	:deep().uni-textarea-wrapper {
		min-height: 200rpx !important;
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
		width: 280rpx;
		height: 160rpx;
		border-radius: 12rpx;

		// image {
		// 	width: 280rpx;
		// 	height: 160rpx;
		// 	border-radius: 12rpx;
		// }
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
		margin-top: 50rpx;
	}

	.content {
		width: calc(100% - 60rpx);
		margin: auto;
		margin-top: 25rpx;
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