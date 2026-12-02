<template>
	<view>
		<view class="orderList">
			<view class="">
				<input type="text" placeholder="请写标题更容易被推荐哦~" class="desTitle" v-model="title" />
			</view>
			<view style="border: 1rpx solid #f1f1f1;"></view>
			<up-textarea v-model="content" placeholder="来分享你的玩乐生活把~" border="none" :maxlength="-1" :height="200"
				style="margin-left: -10rpx;"></up-textarea>
			<view class="flex align-center flex-wrap margin-bottom">
				<template v-if="imgList.length > 0">
					<view style="	position: relative;" v-for="(item,index) in imgList">
						<image :src="item" mode="aspectFill" class="image">
						</image>
						<view style="z-index: 9;position: absolute;top: -10rpx;right: -10rpx;">
							<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx" @click="delUrl(imgList,index)"></u-icon>
						</view>
					</view>
				</template>
				<template v-if="videoUrl.length > 0">
					<view style="	position: relative;" v-for="(item,index) in videoUrl">
						<image src="/static/image/index/sp.png" mode="aspectFill" class="image">
						</image>
						<!-- <view class="glass-img"></view> -->
						<view style="z-index: 9;position: absolute;top: -10rpx;right: -10rpx;" @click="delUrl(videoUrl,index)">
							<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
						</view>
					</view>
				</template>
				<view class="addimage" @click="selectUpload">
					<image src="/static/image/my/addimage.png" mode="" style="width: 54rpx;height: 47rpx;margin-top: 40rpx;">
					</image>
					<view class="f20">添加图片</view>
				</view>
			</view>
			<view class="flex align-center">
				<view class="flex xzdizhi" @click="getShowLocation">
					<image src="/static/image/mdd/dizhi.png" mode="" style="width: 24rpx;height: 28rpx;margin-right: 10rpx;">
					</image>
					<view class="f24">{{addressInfo.city||'获取位置'}}</view>
				</view>
				<view class="glorder" @click="orderShow = true">关联订单
					<image src="/static/image/index/jiantouxia.png" mode=""
						style="width: 20rpx;height: 12rpx;margin-left: 10rpx;"></image>
				</view>
			</view>
		</view>
		<!-- 已选关联订单 -->
		<view class="orderList_" v-if="Object.keys(orderInfo).length > 0">
			<view class="flex align-center justify-between">
				<view class="flex align-center" @click="copyData(orderInfo.orderNum)">
					<view style="color: #4CB6FF;font-size: 24rpx;font-weight: 700;">订单编号：{{orderInfo.orderNum||''}}</view>
					<up-icon name="file-text" color="#4CB6FF" size="18" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view style="border: 1rpx solid #EEEEEE;margin: 20rpx 0;"></view>
			<view class="flex align-center justify-between" style="width: 100%;">
				<image
					:src="orderInfo.travelBaseInfo&&orderInfo.travelBaseInfo.imgUrl?orderInfo.travelBaseInfo.imgUrl:'/static/logo.png'"
					mode="aspectFill" style="width: 135rpx;height: 135rpx;border-radius: 24rpx;margin-right: 15rpx;">
				</image>
				<view style="width: calc(100% - 140rpx);">
					<view class="f30 text-cut">{{orderInfo.travelBaseInfo.title || ''}}</view>
					<view class="f26 padding-top-xs">
						出行日期：{{orderInfo.travelTimePeriod&&orderInfo.travelTimePeriod.startTime?orderInfo.travelTimePeriod.startTime.slice(5,10):''}}&nbsp;-&nbsp;{{orderInfo.travelTimePeriod.endTime.slice(5,10)||''}}
					</view>
					<view class="">
						<text class="f24">实付：</text><text class="f24 text-bold CF33">￥</text><text
							class="f32 text-bold CF33">{{orderInfo.payMoney || '0'}}</text>
					</view>
				</view>
			</view>
		</view>
		<!-- <view style="height: 100rpx;"></view> -->
		<view class="releaseBtn" @click="saveTalk">发布</view>
		<up-popup :show="orderShow" @close="close" @open="open" :round="10" :closeable="true">
			<view class="orderbox">
				<view class="orderTitle">选择订单</view>
				<view style="margin: 30rpx auto;">
					<up-search placeholder="输入订单编号搜索" v-model="orderNum"></up-search>
				</view>
				<view style="height: 50vh;">
					<scroll-view :scroll-y="true" style="height: 100%;" @scrolltolower="scrolltolower">
						<template v-if="orderList.length > 0">
							<view class="orderList_" v-for="(item,index) in orderList" :key="index">
								<view class="flex align-center justify-between" @click="selOrder(item,index)">
									<view class="flex align-center" @click="copyData(item.orderNum)">
										<view style="color: #4CB6FF;font-size: 24rpx;font-weight: 700;">订单编号：{{item.orderNum||''}}</view>
										<up-icon name="file-text" color="#4CB6FF" size="18" style="margin-top: 4rpx;"></up-icon>
									</view>
									<view class="margin-top-xs">
										<image src="/static/image/index/weixuanzhongyuanquan (2).png" mode=""
											style="width: 36upx;height: 36upx;border-radius: 50%;" v-if="!item.isSel"></image>
										<image src="/static/image/index/xuanzhong (1).png" mode="" v-if="item.isSel"
											style="width: 36upx;height: 36upx;border-radius: 50%;"></image>
									</view>
								</view>
								<view style="border: 1rpx solid #EEEEEE;margin: 20rpx 0;"></view>
								<view class="flex align-center justify-between" style="width: 100%;">
									<image
										:src="item.travelBaseInfo&&item.travelBaseInfo.imgUrl?item.travelBaseInfo.imgUrl:'/static/logo.png'"
										mode="aspectFill" style="width: 155rpx;height: 155rpx;border-radius: 24rpx;margin-right: 15rpx;">
									</image>
									<view style="width: calc(100% - 160rpx);">
										<view class="f30 text-cut2">{{item.travelBaseInfo.title || ''}}</view>
										<view class="f26 padding-top-xs">
											出行日期：{{item.travelTimePeriod.startTime.slice(5,10)||''}}&nbsp;-&nbsp;{{item.travelTimePeriod.endTime.slice(5,10)||''}}
										</view>
										<view class="">
											<text class="f24">实付：</text><text class="f24 text-bold CF33">￥</text><text
												class="f32 text-bold CF33">{{item.payMoney || '0'}}</text>
										</view>
									</view>
								</view>
							</view>
						</template>
						<up-loadmore :status="status" v-if="orderList.length>0" />
						<empty v-if="orderList.length==0" :contont="'暂无团游订单'"></empty>
					</scroll-view>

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
	import config from '@/common/config.js'
	const {
		proxy
	} = getCurrentInstance();
	// 动态标题
	const title = ref('');
	// 动态视频
	const videoUrl = reactive([]);
	// 动态图片
	const imgList = reactive([]);
	// 动态内容
	const content = ref('');
	// 关联订单弹框
	const orderShow = ref(false);
	// 关联订单弹框搜索
	const orderNum = ref('');
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 订单列表
	const orderList = reactive([])
	// 发布的动态绑定订单信息
	const orderInfo = reactive({});
	// 动态绑定地址
	const addressInfo = reactive({
		city: "", //城市
		address: "", //地址
		longitude: "", //经度
		latitude: "", //纬度
		district: "", //区划
		province: ""
	});
	// 任务ID
	const taskId = ref('');




	// 发布动态
	const saveTalk = () => {
		// if (!title.value) {
		// 	uni.showToast({
		// 		title: '请输入动态标题',
		// 		icon: 'none'
		// 	})
		// 	return
		// }
		if (!content.value) {
			uni.showToast({
				title: '请输入动态内容',
				icon: 'none'
			})
			return
		}
		if (videoUrl.length == 0 && imgList.length == 0) {
			uni.showToast({
				title: '请上传动态视频或图片',
				icon: 'none'
			})
			return
		}
		// if (!orderInfo.goodsId) {
		// 	uni.showToast({
		// 		title: '请选择动态关联订单',
		// 		icon: 'none'
		// 	})
		// 	returns
		// }
		let data = {
			title: title.value,
			content: content.value,
			userId: uni.getStorageSync('userId'),
			img: imgList.toString(),
			videoUrl: videoUrl.toString(),
			baseInfoId: orderInfo.goodsId,
			city: addressInfo.city, //城市
			address: addressInfo.address, //地址
			longitude: addressInfo.longitude, //经度
			latitude: addressInfo.latitude, //纬度
			district: addressInfo.district, //区划
			province: addressInfo.province, //省
			orderId: orderInfo.id
		};
		uni.showLoading({
			title: '动态发布中...'
		})
		proxy.$http.postJson('/app/talk/save', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				if (taskId.value) {
					completedTask()
				} else {
					uni.showToast({
						title: '发布成功',
						icon: 'none'
					})
				}
				setTimeout(() => {
					uni.switchTab({
						url: '/pages/destination/index'
					})
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 完成积分任务
	const completedTask = () => {
		let data = {
			taskId: taskId.value,
			userId: uni.getStorageSync('userId'),
		};
		proxy.$http.postT('/app/pointsTask/completedTask', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '动态发布任务已完成',
					icon: 'none'
				})
				uni.removeStorageSync('taskId')
				uni.removeStorageSync('taskUserId')
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 获取地址
	const getShowLocation = () => {
		let that = this;
		uni.chooseLocation({
			success: function(res) {
				console.log('位置名称：' + res.name);
				console.log('详细地址：' + res.address);
				console.log('纬度：' + res.latitude);
				console.log('经度：' + res.longitude);
				selectCity(res.longitude, res.latitude);
			}
		});
	};
	// 获取详细地址
	const selectCity = (lng, lat) => {
		let data = {
			lat: lat,
			lng: lng
		}
		proxy.$http.get('/app/map/getByLatAndLng', data).then(res => {
			if (res.code == 0) {
				addressInfo.city = res.data.city
				addressInfo.province = res.data.province
				addressInfo.district = res.data.district
				addressInfo.address = res.data.address
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 选中动态绑定订单
	const selOrder = (item, index) => {
		orderList.map(item => {
			item.isSel = false
		})
		orderList[index].isSel = true
		orderShow.value = false
		Object.assign(orderInfo, item)
		console.log(orderInfo, 'orderInfo')
	};
	// 订单弹框上拉加载
	const scrolltolower = (e) => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getMyOrderList();
		}
	};
	// 获取订单
	const getMyOrderList = () => {
		let data = {
			page: 1,
			limit: 10,
			userId: uni.getStorageSync('userId'),
			status: 11,
			// 订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）
		};
		proxy.$http.get('/app/order/page', data).then(res => {
			uni.stopPullDownRefresh()
			// uni.hideLoading();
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
				orderList.splice(0, orderList.length, ...orderList.map(item => ({
					...item,
					isSel: false
				})));
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 删除所选内容
	const delUrl = (urlList, index) => {
		console.log('1111111')
		urlList.splice(index, 1)
	};
	// 复制内容
	const copyData = (data) => {
		uni.setClipboardData({
			data: data,
			success: r => {
				uni.showToast({
					title: '复制成功'
				})
			}
		});
	};
	const isImage = (url) => {
		return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') || url
			.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith('.GIF');
	};
	const selectUpload = () => {
		uni.showActionSheet({
			title: '选择上传类型',
			itemList: ['图片', '视频'],
			success: res => {
				console.log(res);
				if (res.tapIndex == 0) {
					chooseImages();
				} else {
					chooseVideo();
				}
			}
		});
	};
	// 上传视频
	const chooseVideo = () => {
		uni.chooseVideo({
			maxDuration: 60,
			count: 1,
			sourceType: ['camera', 'album'],
			success: res => {
				uni.showLoading({
					title: "上传中..."
				})
				uni.uploadFile({
					url: config.UPLOAD + '/file/upload',
					filePath: res.tempFilePath,
					name: 'file',
					success(res1) {
						uni.hideLoading();
						let a = JSON.parse(res1.data);
						videoUrl.push(a.data.path)
						console.log(videoUrl, "dddddddddddd")
					},
					fail(res) {
						uni.hideLoading();
						console.log(res)
					}
				});
			}
		});
	};
	// 上传图片
	const chooseImages = () => {
		uni.chooseImage({
			count: 9,
			sourceType: ['album', 'camera'],
			success: res => {
				console.log(res.tempFilePaths, "res.tempFilePaths")
				for (let i = 0; i < res.tempFilePaths.length; i++) {
					uni.showLoading({
						title: "上传中..."
					})
					uni.uploadFile({ // 上传接口
						url: config.UPLOAD + '/file/upload',
						filePath: res.tempFilePaths[i],
						name: 'file',
						success: (uploadFileRes) => {
							uni.hideLoading();
							let isImagegs = '';
							let url = JSON.parse(uploadFileRes.data);
							if (url.data.path) {
								isImagegs = isImage(url.data.path);
								if (isImagegs == false) {
									uni.showToast({
										title: '不支持上传当前图片格式',
										icon: 'none'
									})
								} else {
									imgList.push(url.data.path)
								}
							}
						}
					});
				}
			}
		})
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	}
	const open = () => { //关联订单弹框
		orderShow.value = true
	}
	const close = () => { //关联订单弹框
		orderShow.value = false
	}
	onLoad(option => {
		// 通过积分任务跳转
		if (option.taskId) {
			taskId.value = option.taskId
		}
		getMyOrderList()
		uni.getLocation({
			type: 'wgs84', //wgs84  gcj02
			success: function(res) {
				console.log(res, '99999999')
				addressInfo.latitude = res.latitude
				addressInfo.longitude = res.longitude
				selectCity(res.longitude, res.latitude);
			},
			fail: function(ret) {
				console.log('获取地址失败', ret)
			},
			complete: function(ree) {
				console.log('获取地址失败==', ree)
			}
		})
	});
	onShow(() => {});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>
<style lang="scss" scoped>
	page {
		background-color: #F5F5F5;
	}

	.addimage {
		border-radius: 12rpx;
		background-color: #F5F5F5;
		width: 150rpx;
		height: 150rpx;
		text-align: center;
		overflow: hidden;
	}

	.image {
		width: 150rpx;
		height: 150rpx;
		margin-right: 5rpx;
		object-fit: cover;
	}

	.glass-img {
		position: absolute;
		top: 0;
		left: 0;
		width: 100%;
		height: 100%;
		margin-right: 5rpx;
		background: rgba(255, 255, 255, 0.2);
		/* 半透明白 */
		backdrop-filter: blur(10px);
		/* 关键：模糊背景 */
		-webkit-backdrop-filter: blur(10px);
		/* Safari 兼容 */
		pointer-events: none;
		/* 防止遮挡点击 */
	}

	.image:nth-child(4n) {
		margin-right: 0 !important;
	}

	:deep().u-search {
		width: calc(100% - 60rpx);
		margin: auto !important;
	}

	:deep().u-search__content {
		background-color: #FFFFFF !important;
	}

	:deep().u-search__content__input {
		background-color: #FFFFFF !important;
	}

	.orderList_ {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 120rpx);
		margin: auto;
		padding: 20rpx 30rpx;
		margin-bottom: 20rpx;
	}

	.orderbox {
		background-color: #F2F6FC;
		border-radius: 20rpx 20rpx 0 0;
		padding-bottom: 30rpx;
		width: 100%;
	}

	.orderTitle {
		font-weight: bold;
		text-align: center;
		padding-top: 30rpx;
		margin-bottom: 30rpx;
	}

	.releaseBtn {
		width: calc(100% - 60rpx);
		color: #FFFFFF;
		background-color: #4CB6FF;
		text-align: center;
		border-radius: 49rpx;
		height: 98rpx;
		line-height: 98rpx;
		margin: auto;
		position: fixed;
		bottom: 100rpx;
		left: 0;
		right: 0;
	}

	// :deep().uni-textarea-textarea {
	// 	height: 400rpx !important;
	// }

	// :deep().uni-textarea-wrapper {
	// 	height: 400rpx !important;
	// }

	.glorder {
		background-color: #4CB6FF;
		color: #FFFFFF;
		font-size: 24rpx;
		text-align: center;
		border-radius: 24rpx;
		padding: 8rpx 15rpx;
		margin-left: 20rpx;
		display: flex;
		align-items: center;
	}

	.xzdizhi {
		color: #4CB6FF;
		width: max-content;
		border: solid 1rpx #4CB6FF;
		border-radius: 24rpx;
		padding: 6rpx 15rpx;
		align-items: center;
	}

	.desTitle {
		font-size: 36rpx;
		font-weight: 600;
		padding: 30rpx 0;
	}

	.orderList {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 120rpx);
		margin: auto;
		margin-bottom: 20rpx;
		margin-top: 30rpx;
		padding: 30rpx;
	}
</style>