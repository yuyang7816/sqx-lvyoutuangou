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
			<view class="align-center fbbox" @click="upImg('封面',dataFrom.imgUrl)">
				<view class="f32" style="margin-bottom: 20rpx;font-weight: 700;">封面图</view>
				<image src="/static/image/mdd/addphone.png" mode="" style="width: 150rpx;height: 150rpx;border-radius: 12rpx;"
					v-if="!dataFrom.imgUrl">
				</image>
				<template v-if="dataFrom.imgUrl">
					<image :src="dataFrom.imgUrl" mode="aspectFill" style="width: 150rpx;height: 150rpx;border-radius: 12rpx;">
					</image>
				</template>
			</view>
			<view class="align-center fbbox" @click="upImg('群聊',dataFrom.qrCode)">
				<view class="f32" style="margin-bottom: 20rpx;font-weight: 700;">群聊二维码</view>
				<image src="/static/image/mdd/addphone.png" mode="" style="width: 150rpx;height: 150rpx;border-radius: 12rpx;"
					v-if="!dataFrom.qrCode">
				</image>
				<template v-if="dataFrom.qrCode">
					<image :src="dataFrom.qrCode" mode="aspectFill" style="width: 150rpx;height: 150rpx;border-radius: 12rpx;">
					</image>
				</template>
			</view>
			<view class="align-center fbbox" @click="upImg('轮播',dataFrom.slideshowImg)">
				<view class="f32" style="margin-bottom: 20rpx;font-weight: 700;">主页轮播图</view>
				<view class="flex align-center flex-wrap">
					<image :src="item" mode="aspectFill" v-for="(item,index) in dataFrom.slideshowImg" class="lbImg">
					</image>
					<image src="/static/image/mdd/addphone.png" mode=""
						style="width: 150rpx;height: 150rpx;border-radius: 12rpx;margin-right: 10rpx;"
						v-if="dataFrom.slideshowImg.length <= 8">
					</image>
				</view>
			</view>
		</view>
		<view class="cjBtn" @click="goNext">下一步</view>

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

	const radiovalue1 = ref('1');
	const cityType = ref(1);
	const groupChange = (n) => {
		dataFrom.cityType = n
		console.log('groupChange', dataFrom.cityType);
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
		city: '', //目的地
		cityType: 1
	})
	// 团游日期区间
	const tyDateInfo = reactive({});
	// 添加团游每天内容
	const travelJourneyInfo = reactive({});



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
		if (dataFrom.imgUrl.length == 0) {
			uni.showToast({
				title: "请添加团游封面图",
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
		dataFrom.tag = dataFrom.tag.map(item => item.value).join(',')
		dataFrom.slideshowImg = dataFrom.slideshowImg.toString()
		uni.setStorageSync('xgDataFrom', dataFrom)
		uni.redirectTo({
			url: '/subpackage/business/tyreleasetj?baseInfoId=' + baseInfoId.value
		})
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
	// 上传图片
	const upImg = (type, detailImg) => {
		let count = 9;
		if (type == '封面' || type == '群聊') {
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
							console.log(url,"urlurlurl")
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
	const allTyDate = reactive([]);
	const monthList = reactive([]);
	const selMonth = ref(''); //已选月份
	const getInfo = () => {
		let data = {
			baseInfoId: baseInfoId.value
		};
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/baseInfo/info', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				let tagList = res.data.tag.split(',');
				dataFrom.tag = tagList.map(item => ({
					value: item
				}));
				dataFrom.slideshowImg = res.data.slideshowImg.split(','); //轮播图
				dataFrom.title = res.data.title; //标题
				dataFrom.departurePlace = res.data.departurePlace; //出发地
				dataFrom.assemblyPlace = res.data.assemblyPlace; //集合地点
				dataFrom.imgUrl = res.data.imgUrl; //封面图
				dataFrom.price = res.data.price; //价格
				dataFrom.number = res.data.number; //成团人数
				dataFrom.cityType = res.data.cityType; //目的地
				dataFrom.city = res.data.city; //城市
				dataFrom.qrCode = res.data.qrCode; //群聊二维码
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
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
		console.log('2222222222222', )
		if (option.baseInfoId) {
			baseInfoId.value = option.baseInfoId
			getInfo()
		}
	});
	onShow(() => {
		// uni.$once('cityInfo', data => {
		// 	Object.assign(cityInfo, data)
		// 	dataFrom.city = dataFrom.cityType == 1 ? cityInfo.shortName : cityInfo.countryName
		// })
		uni.$once('cityInfo', data => {
			Object.assign(cityInfo, data)
			if (data.pageText == "目的地") {
				dataFrom.city = dataFrom.cityType == 1 ? cityInfo.shortName : cityInfo.countryName
			} else {
				dataFrom.departurePlace = dataFrom.cityType == 1 ? cityInfo.shortName : cityInfo.countryName
			}
			console.log(data, "datadatadata")
		})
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

	.itemBox:last-child {
		margin-bottom: 0 !important;
	}

	.u-radio-group--row {
		justify-content: flex-end;
	}

	.lbImg {
		width: 150rpx;
		height: 150rpx;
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