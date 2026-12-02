<template>
	<view class="">
		<!-- <up-navbar title="动态详情" :autoBack="true"></up-navbar> -->
		<view class="userbox flex align-center justify-between">
			<view class=" flex align-center " @click="routeGo('/subpackage/destination/dynamicPage?userId='+userInfo.userId)">
				<image :src="userInfo.avatar?userInfo.avatar:'/static/logo.png'" mode="aspectFill"
					style="width: 74rpx;height: 74rpx;border-radius: 50%;margin-left: 30rpx;"></image>
				<view class="f26 margin-left-xs">{{userInfo.userName||'未知'}}</view>
			</view>
			<view class="" style="margin-right: 30rpx;" v-if="userId != userInfo.userId">
				<view class="gzbtn" v-if="userInfo.hasFollow == false" @click="followUser()">关注</view>
				<view class="gzbtn" v-if="userInfo.hasFollow == true" @click="followUser()">已关注</view>
			</view>
		</view>
		<up-swiper :list="list1" height="400" indicator indicatorMode="dot" indicatorActiveColor="#4575F6"
			@click="previewImage"></up-swiper>
		<view class="dtdet">
			<view class="f32">{{talkInfo.content||''}}</view>
			<view class="flex justify-between align-center margin-top">
				<view class="f24" v-if="talkInfo.city&&talkInfo.address">{{talkInfo.city||''}}·{{talkInfo.address||''}}</view>
				<view class="f24 c99">{{talkInfo.updateTime||talkInfo.createTime}}</view>
			</view>
			<view style="border: .5rpx solid #f0f0f0;margin: 30rpx auto;"
				v-if="talkInfo.travelBaseInfo&&Object.keys(talkInfo.travelBaseInfo).length > 0"></view>
			<view class="f28 text-bold" v-if="talkInfo.travelBaseInfo&&Object.keys(talkInfo.travelBaseInfo).length > 0">文中提及
			</view>
			<view class="shop" v-if="talkInfo.travelBaseInfo&&Object.keys(talkInfo.travelBaseInfo).length > 0"
				@click="routeGo('/subpackage/activity/activityDet?baseInfoId='+talkInfo.travelBaseInfo.id)">
				<image :src="talkInfo.travelBaseInfo.imgUrl?talkInfo.travelBaseInfo.imgUrl:'/static/logo.png'" mode=""
					class="shopimage"></image>
				<view class="shoptext">
					<view class="f28 text-cut">{{talkInfo.travelBaseInfo.title||''}}</view>
					<view class="f24 c99" style="margin: 8rpx 0;">{{talkInfo.travelBaseInfo.tag.replace(/,/g, '·')||''}}</view>
					<view class="f24 CF33"><text class="text-bold">￥</text><text
							class="f34 text-bold">{{talkInfo.travelBaseInfo.price||'0'}}</text><text>起</text>
					</view>
				</view>
			</view>
		</view>
		<view class="pldet">
			<view style="padding: 30rpx 30rpx;" v-if="commentList.length > 0">
				<view class="flex align-center justify-between"
					@click="routeGo('/pages/destination/commentList?talkId='+talkId)">
					<view class="f28">评论({{commentList.length}})</view>
					<view class="f24 c99">
						查看更多<image src="/static/image/my/right.png" mode="" style="width: 8px;height: 15rpx;margin-left: 4rpx;">
						</image>
					</view>
				</view>
				<view class="" style="margin-top: 30rpx;" v-for="item in commentList">
					<view class="flex justify-between">
						<view class="flex align-center" @click="routeGo('/subpackage/destination/dynamicPage?userId='+item.userId)">
							<image :src="item.userEntity&&item.userEntity.avatar?item.userEntity.avatar:'../../static/logo.png'"
								mode="" style="width: 70rpx;height: 70rpx;border-radius: 50%;margin-right: 20rpx;">
							</image>
							<view class="">
								<view class="f26">{{hideMiddleDigits(item.userEntity.userName) || '匿名'}}</view>
								<view class="f20 c99">{{item.createTime||''}}</view>
							</view>
						</view>
						<view class="demo-tag-text flex align-center">
							<view class="" @click="dzComment(item)">
								<image src="/static/image/index/anxin_.png" mode="" style="width: 32rpx;height: 29rpx;"
									v-if="item.hasGood ==  true"></image>
								<image src="/static/image/index/aixin.png" mode="" style="width: 32rpx;height: 29rpx;"
									v-if="item.hasGood ==  false"></image>
							</view>
							<view class="c99 f24" style="margin-left: 8rpx;">
								{{item.likeCount > 99?'99+':item.likeCount || ''}}
							</view>
						</view>
					</view>
					<view class="f28" style="padding: 15rpx 0 10rpx 70rpx;">{{item.content||''}}</view>

					<view class="flex align-center flex-wrap" style="margin-left: auto;width: 90%;"
						v-if="item.contentImgList&&item.contentImgList.length > 0">
						<image :src="img" mode="aspectFill" class="image margin-bottom-sm"
							v-for="(img,index) in item.contentImgList" :key="index"
							@click="previewImagePl(item.contentImgList,index)">
						</image>
					</view>
					<view class="flex align-center justify-end">
						<view class="c99 f26 margin-right-sm" @click="delComment(item)" v-if="userId == item.userId">删除</view>
						<!-- <view class="c99 f26" @click="plShow = true">回复</view> -->
					</view>
				</view>
			</view>
			<empty v-if="commentList.length==0" :contont="'暂无评论'"></empty>
		</view>
		<view style="height: 100rpx;"></view>
		<view class="footer" v-if="Object.keys(talkInfo).length > 0">
			<view class="updatepl" @click="plShow = true">发布评论....</view>
			<view class="flex justify-between" style="width: 31%;margin-left: 38rpx;margin-right: 20rpx;">
				<view class="">
					<image src="/static/image/index/dianzan.png" mode="" style="width: 46rpx;height: 45rpx;"
						v-if="talkInfo.hasGood == false" @click="dzTalk"></image>
					<image src="/my/static/dianzan_kuai_.png" mode="" style="width: 46rpx;height: 45rpx;"
						v-if="talkInfo.hasGood == true" @click="dzTalk"></image>
					<view class="f22 ">点赞</view>
				</view>
				<view class="" @click="plShow = true">
					<image src="/static/image/index/pinglun.png" mode="" style="width: 46rpx;height: 45rpx;"></image>
					<view class="f22 ">评论</view>
				</view>
				<!-- <view class="" @click="sharUrl">
					<image src="/static/image/index/fenxiang.png" mode="" style="width: 46rpx;height: 45rpx;"></image>
					<view class="f22 ">分享</view>
				</view> -->
				<button open-type="share" class="" @click="sharUrl()" style="text-align: center;">
					<image src="/static/image/index/fenxiang.png" mode="" style="width: 46rpx;height: 45rpx;"></image>
					<view style="color: #333;">分享</view>
				</button>
			</view>
		</view>

		<!-- 发布评论 -->
		<up-popup :show="plShow" @close="plShow = false" :round="10" :closeable="true" bgColor="#EAF0F8">
			<view style="margin-top: 100rpx;">
				<input type="text" placeholder="发布评论...." v-model="content" class="plInput" />
				<view class="padding">
					<view class="flex align-center flex-wrap margin-bottom">
						<view class="flex align-center flex-wrap" v-if="contentImg.length > 0">
							<view style="position: relative;width: 215rpx;height: 215rpx;margin-right: 10rpx;"
								v-for="(item,index) in contentImg" :key="index">
								<image :src="item" mode="aspectFill" class="image" style="width: 100%;height: 100%;margin: 0;">
								</image>
								<view style="z-index: 9;position: absolute;top: -10rpx;right: -10rpx;" @click="delImg(index)">
									<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
								</view>
							</view>
						</view>
						<view class="addimage" @click="chooseImages" v-if="contentImg.length <= 8">
							<image src="/static/image/my/addimage.png" mode="" style="width: 54rpx;height: 47rpx;margin-top: 40rpx;">
							</image>
							<view class="f20">添加图片</view>
						</view>
					</view>
				</view>
				<view class="fbBtn" @click="saveCommen">发布</view>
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
		onReachBottom,
		onShareAppMessage,
		onUnload,
		onShareTimeline
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	import config from '@/common/config.js'
	const {
		proxy
	} = getCurrentInstance();
	onShareAppMessage(res => {
		return {
			path: talkInfo.title ? talkInfo.title : talkInfo.content, //这是为了传参   onload(data){let id=data.id;} 
			title: talkInfo.title ? talkInfo.title : '' + '   ' + talkInfo.content,
			imageUrl: list1[0]
		}
	});
	// 分享到朋友圈
	onShareTimeline(res => {
		return {
			path: talkInfo.title ? talkInfo.title : talkInfo.content, //这是为了传参   onload(data){let id=data.id;} 
			title: talkInfo.title ? talkInfo.title : '' + '   ' + talkInfo.content,
			imageUrl: list1[0]
		}
	});

	//分享
	const sharUrl = () => {
		// #ifndef MP-WEIXIN
		let relationId = uni.getStorageSync('myInvitationCode'); //自己的邀请码
		let modalContent = '';
		if (uni.getStorageSync('taskId')) {
			modalContent = talkInfo.title + relationId + '\n' + url.value +
				'/pages/destination/destinationDet?talkId=' +
				talkId.value + '&otherInviterCode=' + relationId + '&taskId=' + uni.getStorageSync('taskId') + '&taskUserId=' +
				uni.getStorageSync('userId');
		} else {
			modalContent = proxy.$publicYuMing() + '/pages/destination/destinationDet?talkId=' +
				talkId.value + '&otherInviterCode=' + relationId;
		}
		uni.showModal({
			title: '分享动态',
			content: modalContent,
			showCancel: true,
			cancelText: '关闭',
			confirmText: '一键复制',
			confirmColor: '#4CB6FF',
			success: res => {
				if (res.confirm) {
					uni.setClipboardData({
						data: modalContent,
						success: function() {
							console.log('success');
							uni.showToast({
								title: '复制成功',
								icon: 'none'
							})
							uni.removeStorageSync('taskId')
							uni.removeStorageSync('taskUserId')
						}
					});
				}
			}
		});
		// #endif
	};

	// 查看图片
	const previewImagePl = (urls, index) => {
		console.log(urls, "urls")
		uni.previewImage({
			urls: urls,
			current: index
		})
	};


	// 查看图片
	const previewImage = (index) => {
		let url = list1[index];
		if (isImage(url) == true) {
			uni.previewImage({
				urls: list1,
				current: index
			})
		}
	};
	// 删除评论
	const delComment = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认删除当前评论吗？',
			success: function(res) {
				if (res.confirm) {
					proxy.$http.get('/app/comment/delete?commentId=' + item.commentId).then(red => {
						if (red.code == 0) {
							uni.showToast({
								title: '已删除',
								icon: 'none'
							})
							setTimeout(() => {
								getCommentList()
							}, 500)
						} else {
							uni.showToast({
								title: red.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	};

	// 关注/取关用户
	const followUser = (item) => {
		if (userInfo.hasFollow == false) {
			follMoth(userInfo, '已关注')
		} else {
			uni.showModal({
				title: '提示',
				content: '确认取关当前用户吗?',
				success: function(res) {
					if (res.confirm) {
						follMoth(userInfo, '取关成功')
					}
				}
			})
		}
	};
	const follMoth = (item, type) => {
		let data = {
			userId: uni.getStorageSync('userId'),
			byUserId: userInfo.userId
		};
		proxy.$http.postJson('/app/follow/save', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: type,
					icon: 'none'
				})
				setTimeout(() => {
					getUserInfo(userInfo.userId)
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	// 发布评论弹框
	const plShow = ref(false);
	// 发布评论内容
	const content = ref('');
	// 发布评论图片
	const contentImg = reactive([]);
	// 顶部轮播
	const list1 = reactive([]);
	// 动态ID
	const talkId = ref('');
	// 动态详情
	const talkInfo = reactive({});
	// 评论列表
	const commentList = reactive([]);

	// 判断是否为手机号
	const isPhoneNumber = (phone) => {
		// 定义手机号的正则表达式，这里以中国大陆手机号为例
		const regex = /^1[3-9]\d{9}$/;
		return regex.test(phone);
	};
	// 是手机号则隐藏中间四位
	const hideMiddleDigits = (phone) => {
		if (isPhoneNumber(phone)) {
			// 隐藏中间4位，用*代替
			return phone.replace(/(\d{3})\d{4}(\d{4})/, '$1****$2');
		} else {
			// 如果不是手机号，直接返回原字符串
			return phone;
		}
	};
	// 点赞/取消评论
	const dzComment = (item) => {
		let data = {
			commentId: item.commentId,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.postJson('/app/talk/saveGoodComment', data).then(res => {
			if (res.code == 0) {
				setTimeout(() => {
					getCommentList()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	// 发布评论
	const saveCommen = () => {
		if (!content.value) {
			uni.showToast({
				title: '请输入评论内容',
				icon: 'none'
			})
			return
		}
		let data = {
			targetId: talkId.value,
			content: content.value,
			contentImg: contentImg.toString(),
			targetType: 1
		};
		proxy.$http.postJson('/app/comment/saveComment', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '评论成功',
					icon: 'none'
				})
				plShow.value = false
				contentImg.length = 0
				content.value = ''
				setTimeout(() => {
					getCommentList()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
				contentImg.length = 0
				content.value = ''
				plShow.value = false
			}
		})
	};
	// 获取动态评论列表
	const getCommentList = () => {
		let data = {
			targetId: talkId.value,
			page: 1,
			limit: 10,
			// userId: uni.getStorageSync('userId'),
			targetType: 1
		};
		proxy.$http.get('/app/comment/commentList', data).then(res => {
			if (res.code == 0) {
				commentList.splice(0, commentList.length, ...res.data.records.slice(0, 3));
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	// 删除
	const delImg = (index) => {
		contentImg.splice(index, 1);
	};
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
							uni.hideLoading()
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
									contentImg.push(url.data.path)
								}
							}
						}
					});
				}
			}
		})
	};
	const isImage = (url) => {
		return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') || url
			.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith('.GIF');
	};
	// 点赞/取消点赞动态
	const dzTalk = () => {
		let data = {
			talkId: talkId.value,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.postJson('/app/talk/saveGoodTalk', data).then(res => {
			if (res.code == 0) {
				setTimeout(() => {
					getList()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 获取动态详情
	const getList = () => {
		let data = {
			talkId: talkId.value,
			userId: uni.getStorageSync('userId')
		};
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/talk/info', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				Object.assign(talkInfo, res.data)
				const mediaList = [];

				if (talkInfo.img) {
					mediaList.push(...talkInfo.img.split(','));
				}
				if (talkInfo.videoUrl) {
					mediaList.push(...talkInfo.videoUrl.split(','));
				}
				list1.splice(0, list1.length, ...mediaList)
				console.log(list1, "list1")
				if (taskId.value) { //有任务id要掉完成接口
					completedTask()
				}
				console.log(talkInfo, "talkInfo")
				getCommentList()
				getUserInfo(talkInfo.userId)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const userInfo = reactive({});
	// 获取用户信息
	const getUserInfo = (userId) => {
		let data = {
			userId: userId
		};
		proxy.$http.get('/app/user/getUserInfoById', data).then(res => {
			if (res.code == 0) {
				Object.assign(userInfo, res.data)
			} else {
				Object.assign(userInfo, {})
			}
		})
	};
	// 完成积分任务
	const completedTask = () => {
		let data = {
			taskId: uni.getStorageSync('taskId'),
			userId: uni.getStorageSync('taskUserId'),
		};
		proxy.$http.postT('/app/pointsTask/completedTask', data).then(res => {
			uni.removeStorageSync('taskId')
			uni.removeStorageSync('taskUserId')
		})
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const userId = ref('');
	const url = ref('');
	const taskId = ref('');
	onLoad(option => {
		if (option.otherInviterCode) { //邀请人的邀请码
			uni.setStorageSync('otherInviterCode', option.otherInviterCode)
		}
		userId.value = uni.getStorageSync('userId')
		if (option.taskId) { //任务id
			taskId.value = option.taskId
			uni.setStorageSync('taskId', option.taskId)
			uni.setStorageSync('taskUserId', option.taskUserId)
			if (!uni.getStorageSync('token')) {
				uni.showModal({
					title: '提示',
					content: '您还未登录，请先登录',
					success: function(res) {
						if (res.confirm) {
							uni.navigateTo({
								url: '/pages/public/login'
							})
						}
					}
				})
			}
		}
		if (option.talkId) { //动态id
			talkId.value = option.talkId
			if (!uni.getStorageSync('token')) {
				uni.showModal({
					title: '提示',
					content: '您还未登录，请先登录',
					success: function(res) {
						if (res.confirm) {
							uni.navigateTo({
								url: '/pages/public/login'
							})
						}
					}
				})
			} else {
				getList()
			}
			proxy.$http.getT('/app/common/type/19').then(ress => {
				if (ress.code === 0) {
					if (ress.data && ress.data.value) {
						url.value = ress.data.value + '/pages/destination/destinationDet?talkId=' + talkId.value;
					} else {
						url.value = proxy.$publicYuMing() + '/pages/destination/destinationDet?talkId=' + talkId.value;
					}
				}
			});
		}
	});
	onUnload(() => {
		uni.removeStorageSync('taskId')
	});
	onShow(() => {});
	onPullDownRefresh(() => {});
	onReachBottom(() => {});
</script>

<style lang="scss" scoped>
	page {
		background-color: #EAF0F8;
	}

	:deep() wx-button:after {
		border: none !important;
	}

	:deep() wx-button {
		background-color: transparent;
		font-size: 24rpx !important;
		color: #999999 !important;
		padding: 0 !important;
		line-height: 36rpx;
		margin: 0 !important;
	}

	:deep() uni-button {
		background-color: transparent;
		font-size: 24rpx !important;
		color: #999999 !important;
		padding: 0 !important;
		line-height: 36rpx;
		margin: 0 !important;
	}

	:deep() uni-button:after {
		border: none !important;
	}

	:deep() button {
		background-color: transparent !important;
	}

	.gzbtn {
		width: 130rpx;
		height: 55rpx;
		text-align: center;
		font-size: 26rpx;
		border-radius: 27rpx;
		color: #FFFFFF;
		background-color: #4CB6FF;
		line-height: 55rpx;
	}

	.userbox {
		width: 100%;
		background-color: #FFFFFF;
		/* #ifndef H5 */
		margin-top: 5rpx;
		/* #endif */
		padding: 20rpx 0;
	}

	.fbBtn {
		width: calc(100% - 60rpx);
		margin: auto;
		height: 75rpx;
		border-radius: 12rpx;
		line-height: 75rpx;
		text-align: center;
		background-color: #4CB6FF;
		color: #FFFFFF;
		margin-bottom: 50rpx;
	}

	.image {
		width: 180rpx;
		height: 180rpx;
		margin-right: 10rpx;
		border-radius: 12rpx;
	}

	.image:nth-child(3n) {
		margin-right: 0 !important;
	}

	.plInput {
		background-color: #FFFFFF;
		padding: 20rpx;
		border-radius: 8rpx;
		width: calc(100% - 100rpx);
		margin: auto;
		font-size: 28rpx;
	}

	.addimage {
		border-radius: 12rpx;
		background-color: #F5F5F5;
		width: 180rpx;
		height: 180rpx;
		text-align: center;
		overflow: hidden;
	}

	.updatepl {
		background-color: #F2F2F2;
		border-radius: 35rpx;
		height: 70rpx;
		line-height: 70rpx;
		font-size: 24rpx;
		color: #999999;
		width: 55%;
		margin-left: 30rpx;
		padding-left: 30rpx;
	}

	.dtdet {
		background-color: #FFFFFF;
		padding: 30rpx 40rpx;
	}

	.shop {
		background-color: #F5F8FC;
		border-radius: 24rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 20rpx;
		margin-top: 20rpx;
	}

	.shoptext {
		width: calc(100% - 170rpx);
	}

	.shopimage {
		border-radius: 24rpx;
		width: 150rpx;
		height: 150rpx;
	}

	.pldet {
		width: 100%;
		background-color: #FFFFFF;
		padding-bottom: 30rpx;
		margin-top: 10rpx;
		min-height: 50vh;
	}

	.footer {
		background-color: #FFFFFF;
		position: fixed;
		padding: 14rpx 0;
		bottom: 0;
		width: 100%;
		margin: auto;
		display: flex;
		justify-content: space-between;
	}
</style>