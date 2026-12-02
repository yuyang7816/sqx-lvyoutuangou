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
					@click="changeMonth" v-if="monthList.length > 0" :current="selMonthIndex"></up-tabs>
				<scroll-view class="scroll_tab margin-top-sm" :scroll-x="true" v-if="monthList.length > 0">
					<template v-for="(detail,indexs) in dataFrom.travelTimePeriodVoList" :key="indexs">
						<template v-for="(option,index) in detail.dateList">
							<view class="time_" v-if="((option.month>10?option.month:'0'+option.month)+'月') == selMonth"
								@click="xgDate(detail,option.daysList.length,index)">
								<image src="/subpackage/static/guanbi.png" mode="" @click.stop="delTimeInfo(option,index)"
									style="width: 30rpx;height: 30rpx;display: block;margin: 10rpx 10rpx 10rpx auto;"></image>
								<view class="">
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
					@click="addTimeList()">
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
				v-if="dataFrom&&dataFrom.slideshowImg&&dataFrom.slideshowImg.length !== 0">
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
						style="width: 150rpx;height: 150rpx;border-radius: 12rpx;margin-right: 10rpx;"
						v-if="dataFrom.slideshowImg.length <= 8">
					</image>
				</view>
			</view>
			<view class="align-center fbbox" @click="upImg('活动',dataFrom.detailImg)">
				<view class="f32" style="margin-bottom: 20rpx;font-weight: 700;">活动详情图</view>
				<view class="flex align-center flex-wrap">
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
	const isShowImg = ref(false);
	const allTyDate = reactive([]);
	const getInfo = () => {
		let data = {
			baseInfoId: baseInfoId.value
		};
		allTyDate.splice(0, allTyDate.length)
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/baseInfo/info', data).then(res => {
			if (res.code == 0) {
				selMonthIndex.value = 0

				let tagList = res.data.tag.split(',');
				res.data.tag = tagList.map(item => ({
					value: item
				}));
				res.data.slideshowImg = res.data.slideshowImg.split(','); //轮播图
				// res.data.slideshowImgs = res.data.slideshowImg; //轮播图
				if (res.data.detailImg) {
					res.data.detailImg = res.data.detailImg.split(','); //轮播图
				} else {
					res.data.detailImg = []
				}
				// 获取团游所有开始和结束日期
				let dateList = null;
				let list = [];
				res.data.travelTimePeriodVoList.forEach(item => {
					// 先清空或初始化 dateList
					item.dateList = [];
					list.push({
						name: item.date.slice(5, 7) + '月'
					})
					item.travelTimePeriodList.forEach(itm => {
						const rawDates = getDatesInRange(itm.startTime, itm.endTime);
						// 如果开始时间大于结束时间的话rawDates就是空的,没有这组数据
						const grouped = groupByStartMonth(rawDates);
						item.dateList.push(...grouped.map(g => ({
							...g,
							id: itm.id
						}))); // grouped 是对象数组，直接展开 push
					});
				});
				monthList.splice(0, monthList.length, ...list);
				selMonth.value = monthList[0].name
				let tyDateInfo = {}
				let travelJourneyList = []
				res.data.travelTimePeriodVoList.map(item => {
					item.travelTimePeriodList.map(img => {
						if (img.detailChart) {
							img.detailChart = img.detailChart.split(',');
						}
						if (img.travelJourneyList.length > 0) {
							img.travelJourneyList.map(imgItem => {
								imgItem.afternoonImg = imgItem.afternoonImg.split(',');
								imgItem.forenoonImg = imgItem.forenoonImg.split(',');
								imgItem.scenicSpotImg = imgItem.scenicSpotImg.split(',');
								imgItem.flag = randomString(7)
							})
						}

					})
				})
				Object.assign(showDateContInfo, res.data.travelTimePeriodVoList[0].travelTimePeriodList[0])
				Object.assign(dataFrom, res.data)
				isShowImg.value = true
				uni.hideLoading()
			} else {
				uni.hideLoading()
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	// 删除单个团游时间
	const delTimeInfo = (item, index) => {
		uni.showModal({
			title: '提示',
			content: '确认删除当前时间段和行程吗？',
			success: function(res) {
				if (res.confirm) {
					let data = {
						id: item.id
					}
					uni.showLoading({
						title: '删除中...'
					})
					proxy.$http.get('/app/timePeriod/delete', data).then(res => {
						uni.hideLoading()
						if (res.code == 0) {
							setTimeout(() => {
								getInfo()
							}, 1000)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	};
	// 选择集合地点
	const chooseLocation = () => {
		uni.chooseLocation({
			success: function(res) {
				// console.log('位置名称：' + res.name);
				// console.log('详细地址：' + res.address);
				// console.log('纬度：' + res.latitude);
				// console.log('经度：' + res.longitude);
				reverseMapCode(res.latitude, res.longitude)
			}
		});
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
		// console.log('groupChange', dataFrom.cityType);
	};

	const addTimeList = () => {
		let allDateList = []
		if (dataFrom.travelTimePeriodVoList.length > 0) {
			dataFrom.travelTimePeriodVoList.map(item => {
				item.travelTimePeriodList.map(option => {
					allDateList.push({
						endTime: option.endTime.slice(0, 16),
						startTime: option.startTime.slice(0, 16)
					})
				})
			})
		}
		// console.log(allDateList, "dddddddddd")
		uni.setStorageSync('allDateList', allDateList)
		routerGo('/subpackage/business/addTimeAndXcInfo?type=add&baseInfoId=' + baseInfoId.value)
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





	// 清空
	const clearShowInfo = () => {
		let obj = {};
		Object.keys(showDateContInfo).forEach(key => {
			delete showDateContInfo[key]
		})
	};
	// 展示所选指定团游
	const openContInfo = (item) => {
		Object.assign(travelJourneyInfo, item)
		item.tipsShow = true
		travelJourneyInfo.tipsShow = true
	};
	// 关闭展示内容
	const closeContInfo = (item) => {
		item.tipsShow = false
		travelJourneyInfo.tipsShow = false
		Object.assign(travelJourneyInfo, {})
	};


	const closeTk = () => {
		// 关闭所有
		dataFrom.travelTimePeriodList[addXcIndex.value].travelJourneyList.map(item => {
			item.tipsShow = false
		})
		travelJourneyInfo.tipsShow = false
	};
	// 查看团游某天详细内容
	const checkTravelJourneyInfo = (index, items) => {
		// 关闭所有
		dataFrom.travelTimePeriodList[addXcIndex.value].travelJourneyList.map(item => {
			item.tipsShow = false
		})
		// 打开指定
		items.tipsShow = true
		Object.assign(travelJourneyInfo, items)
		travelJourneyInfo.tipsShow = true
	};
	// 关闭
	const closeInfo = (index) => {
		travelJourneyInfo.tipsShow = false
		dataFrom.travelTimePeriodList[addXcIndex.value].travelJourneyList[index].tipsShow = false
	};
	// 删除
	const delInfo = (index) => {
		dataFrom.travelTimePeriodList[addXcIndex.value].travelJourneyList.splice(index, 1)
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
		dataFrom.travelTimePeriodVoList.map(item => {
			item.travelTimePeriodList.map(option => {
				dataFrom.travelTimePeriodList.push(option)
			})
		})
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
		dataFrom.tag = dataFrom.tag.map(item => item.value).join(',')
		// dataFrom.slideshowImg = dataFrom.slideshowImg.toString()
		// let slideshowImg = dataFrom.slideshowImg.toString()
		let data = {
			id: dataFrom.id,
			title: dataFrom.title,
			tag: dataFrom.tag,
			departurePlace: dataFrom.departurePlace,
			assemblyPlace: dataFrom.assemblyPlace,
			price: dataFrom.price,
			publisherId: dataFrom.publisherId,
			number: dataFrom.number,
			cityType: dataFrom.cityType,
			city: dataFrom.city
		}
		uni.setStorageSync('xgDataFrom', dataFrom)
		uni.navigateTo({
			url: '/subpackage/business/tyreleasetj?baseInfoId=' + baseInfoId.value
		})
	};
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
	// 查看详细行程弹框
	const showAddXcBtn = (index) => {
		let array = dataFrom.travelTimePeriodList[index].travelJourneyList
		let isValues = allFieldsHaveValues(array)
		// if (isValues == false || array.length == 0) {
		// 	uni.showToast({
		// 		title: '暂无详细行程,请添加',
		// 		icon: 'none',
		// 		duration: 3000
		// 	})
		// 	return
		// }
		addXcIndex.value = index
		// 关闭所有
		dataFrom.travelTimePeriodList.map(item => {
			item.detailShow = false
		})
		// 打开指定
		dataFrom.travelTimePeriodList[index].detailShow = true
	};
	// 关闭详细行程弹框
	const closeAddXcBtn = (index, detailShow) => {
		// addXcIndex.value = null
		dataFrom.travelTimePeriodList[index].detailShow = false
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
	// 生成随机数
	const randomString = (length) => {
		let chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
		let randomChars = '';
		for (let i = 0; i < length; i++) {
			randomChars += chars.charAt(Math.floor(Math.random() * chars.length));
		}
		return randomChars;
	};
	// 添加行程
	const addJourney = (index) => {
		if (showDateContInfo.dateQjContList.length >= showDateContInfo.daysNumber) {
			uni.showToast({
				title: "当前时间段行程已添加,请重新添加旅游时间",
				icon: 'none',
				duration: 2000
			})
			return
		}
		let obj = {
			scenicSpotImg: [], //景点图片
			forenoonImg: [], //上午图片
			afternoonImg: [], //下午图片
			journey: '',
			scenicSpot: '', //行程景点
			forenoon: '', //上午行程文字
			afternoon: '', //下午行程文字
			tips: '',
			repast: '', //餐饮
			hotel: '', //住宿
			transportation: '', //交通
			tipsShow: true,
			flag: randomString(7)
		}
		Object.assign(travelJourneyInfo, obj)
		addXcIndex.value = index
	};

	// 保存团游行程
	const saveItem = (detail, index) => {
		if (!travelJourneyInfo.journey) {
			uni.showToast({
				title: "请添加行程",
				icon: 'none'
			})
			return
		}
		if (travelJourneyInfo.scenicSpotImg.length == 0) {
			uni.showToast({
				title: "请添加行程详情图",
				icon: 'none'
			})
			return
		}
		if (!travelJourneyInfo.scenicSpot) {
			uni.showToast({
				title: "请添加行程景点",
				icon: 'none'
			})
			return
		}
		if (!travelJourneyInfo.forenoon || !travelJourneyInfo.afternoon) {
			uni.showToast({
				title: "请添加具体行程",
				icon: 'none'
			})
			return
		}
		if (travelJourneyInfo.forenoonImg.length == 0 || travelJourneyInfo.afternoonImg.length == 0) {
			uni.showToast({
				title: "请添加详细行程图片",
				icon: 'none'
			})
			return
		}
		if (!travelJourneyInfo.tips) {
			uni.showToast({
				title: "请输入需要补充说明的内容",
				icon: 'none'
			})
			return
		}
		if (!travelJourneyInfo.repast) {
			uni.showToast({
				title: "请输入餐饮安排的详细内容",
				icon: 'none'
			})
			return
		}
		if (!travelJourneyInfo.hotel) {
			uni.showToast({
				title: "请输入住宿的详细内容",
				icon: 'none'
			})
			return
		}
		if (!travelJourneyInfo.transportation) {
			uni.showToast({
				title: "请输入交通的详情内容",
				icon: 'none'
			})
			return
		}
		// return
		// debugger
		let listObj = showDateContInfo;
		const newItem = {}
		// 判断数组中是否有相同的flag
		let isFlagFound = listObj.travelJourneyList.some(element => element
			.flag === travelJourneyInfo.flag);;
		if (isFlagFound == true) {
			// 有相同的flag找到并替换
			for (let i = 0; i < listObj.travelJourneyList.length; i++) {
				if (listObj.travelJourneyList[i].flag === travelJourneyInfo.flag) {
					listObj.travelJourneyList.splice(i, 1, travelJourneyInfo);
					break;
				}
			}
		} else {
			// 没有则正常走流程插入
			// listObj.detailChart = travelJourneyInfo.scenicSpotImg
			Object.assign(newItem, {
				scenicSpotImg: travelJourneyInfo.scenicSpotImg,
				forenoonImg: travelJourneyInfo.forenoonImg,
				afternoonImg: travelJourneyInfo.afternoonImg,
				journey: travelJourneyInfo.journey,
				scenicSpot: travelJourneyInfo.scenicSpot,
				forenoon: travelJourneyInfo.forenoon,
				afternoon: travelJourneyInfo.afternoon,
				tips: travelJourneyInfo.tips,
				repast: travelJourneyInfo.repast,
				hotel: travelJourneyInfo.hotel,
				transportation: travelJourneyInfo.transportation,
				tipsShow: false,
				flag: travelJourneyInfo.flag
			})
			listObj.dateQjContList.push(newItem);
		}
		dataFrom.travelTimePeriodList.map(item => {
			if (item.endTime == showDateContInfo.endTime && item.startTime == showDateContInfo.startTime) {
				item.travelJourneyList.push(newItem)
			}
		});
		travelJourneyInfo.tipsShow = false
		Object.assign(travelJourneyInfo, {})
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
	// 添加团游时间
	const addTime = () => {
		Object.assign(tyDateInfo, {
			startTime: '', //起始时间
			endTime: "", //结束时间
			detailShow: false, //详细行程展示
			tyDate: [] //行程区间数组（不传）
		})
		showDate.value = true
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
	};
	const change = (e) => {}
	const dateclose = () => { //关闭日期弹框
		showDate.value = false
	}
	//团游日期区间
	const monthList = reactive([]);
	const selMonth = ref('');
	const daysOfWeek = ['周日', '周一', '周二', '周三', '周四', '周五', '周六']
	const groupByStartMonth = (dates) => {
		if (!Array.isArray(dates) || dates.length === 0) return []

		const firstDateStr = dates[0]
		const lastDateStr = dates[dates.length - 1]

		const firstDate = new Date(firstDateStr)
		const lastDate = new Date(lastDateStr)

		if (isNaN(firstDate) || isNaN(lastDate)) {
			// console.error('包含无效日期')
			return []
		}
		const startMonth = firstDate.getMonth() + 1 // 月份 1-12

		return [{
			month: startMonth,
			startTime: firstDateStr,
			startText: daysOfWeek[firstDate.getDay()],
			endTime: lastDateStr,
			endText: daysOfWeek[lastDate.getDay()],
			daysList: [...dates] // 保留原始数组
		}]
	};
	const getDatesInRange = (startTime, endTime) => {
		// 解析输入的日期字符串为 Date 对象，并将时间设置为 00:00:00（即当天开始）
		function parseDateOnly(dateTimeStr) {
			const [datePart] = dateTimeStr.split(' '); // 忽略时间部分
			const [year, month, day] = datePart.split('-').map(Number);
			return new Date(year, month - 1, day); // JavaScript 的月份是从 0 开始的
		}
		const start = parseDateOnly(startTime);
		const end = parseDateOnly(endTime);

		if (start > end) {
			return [];
		}
		const dates = [];
		let current = new Date(start); // 复制开始日期
		while (current <= end) {
			dates.push(
				`${current.getFullYear()}-${String(current.getMonth() + 1).padStart(2, '0')}-${String(current.getDate()).padStart(2, '0')}`
			);
			current.setDate(current.getDate() + 1); // 增加一天
		}
		return dates;
	};
	// 修改已选团游日期
	const showDateContInfo = reactive({}); //点击修改的日期内容
	const xgDate = (detail, daysNumber, index) => {
		let obj = {
			tyDate: {},
			dateQjContList: [],
			daysNumber: 0
		}
		obj.tyDate = detail.dateList
		obj.dateQjContList = detail.travelTimePeriodList[index].travelJourneyList
		obj.daysNumber = daysNumber
		// return
		uni.setStorageSync('allTimeAndXcListMsgUpdate', obj)
		let type = '';
		if (detail.travelTimePeriodList[index].travelJourneyList.length == 0) {
			type = 'add'
		} else {
			type = 'update'
		}
		uni.navigateTo({
			url: '/subpackage/business/addTimeAndXcInfo?type=' + type + '&baseInfoId=' + baseInfoId.value +
				'&timePeriodId=' +
				detail.travelTimePeriodList[index].id
		})
	};
	// 月份筛选
	const selMonthIndex = ref(0);
	const changeMonth = (item) => {
		selMonth.value = item.name
		selMonthIndex.value = item.index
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
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const baseInfoId = ref('');
	onLoad(option => {
		if (option.baseInfoId) {
			baseInfoId.value = option.baseInfoId
		}
	});
	onShow(() => {
		uni.$once('cityInfo', data => {
			Object.assign(cityInfo, data)
			if (data.pageText == "目的地") {
				dataFrom.city = dataFrom.cityType == 1 ? cityInfo.shortName : cityInfo.countryName
			} else {
				dataFrom.departurePlace = dataFrom.cityType == 1 ? cityInfo.shortName : cityInfo.countryName
			}
		})
		getInfo()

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

	.BtnFooter {
		color: #FFFFFF;
		border-radius: 12rpx;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: max-content;
		padding: 0 15rpx;
		height: 50rpx;
		font-size: 24rpx;
		line-height: 50rpx;
		text-align: center;
		margin-left: auto;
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