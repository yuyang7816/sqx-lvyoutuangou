<template>
	<view class="container_page">
		<!-- #ifndef H5 -->
		<up-navbar title="签到中心" leftIconColor="#FFFFFF" :autoBack="true" :bgColor="bgColor"></up-navbar>
		<!-- #endif -->
		<view class="viptop">
			<!-- <image src="/static/image/index/qdimg.png" mode="" class="backimg"> </image> -->
			<view class="topBackImg">
				<view style="margin-left: 68rpx;padding-top: 24%;">
					<view class="text-bold f30 cFF">当前积分</view>
					<view class="text-bold cFF f68 padding-tb-xs">{{Poinsts}}</view>
					<view class="f22 cFF" @click="routeGo('/subpackage/signin/pintsDetail')">积分明细
						<image src="/static/image/my/backb (1).png" mode="" style="width: 8rpx;height: 14rpx;"></image>
					</view>
				</view>
			</view>
			<view class="signinbox_top">
				<view class="signinbox">
					<view class="signinTitle">
						<text class="f34 text-bold c16">签到领积分</text><text class="f26 c16 padding-left-sm">签到7天必得</text><text
							style="color: #FF124E;font-size: 26rpx;">{{lxqdPoinsts}}积分</text>
					</view>
					<view class="qiand">
						<view class="signinlist">
							<view class="" v-for="(item,index) in signList" :key="index">
								<view class=""
									:class="(index + 1) <= consecutiveDays?'list-item_':(isSign == false&& index == consecutiveDays?'list-item_date':'list-item_after')">
									<view class="text-bold f20 cFF">{{item.reward}}</view>
									<image src="/static/image/my/jb.png" mode="" style="width: 38rpx;height: 38rpx;"></image>
								</view>
								<view class="f22 c9A padding-top-xs" v-if="(index + 1) > consecutiveDays">第{{item.daysNum}}天</view>
								<view class="f22 padding-top-xs" style="color: #FF124E;text-align: center;" v-else>已签到
								</view>
							</view>
						</view>
						<view class="signinbtn" @click="signInRecord" v-if="isSign == false">去签到</view>
					</view>
				</view>
				<view class="signinbox_">
					<view class="signinTitle">
						<text class="f34 text-bold c16">日常任务</text>
					</view>
					<view class="rwlist_line"></view>
					<view class="rwlist flex align-center justify-between" v-for="(item,index) in taskList" :key="index">
						<view class="">
							<view class="flex align-center">
								<view class="f28 text-bold">{{item.name ||''}}</view>
								<image src="../../static/image/my/jb.png" mode="" style="width: 32rpx;height: 32rpx;margin: 0 13rpx;">
								</image>
								<view class="f28 text-bold" style="color: #FF124E;">+{{item.reward}}</view>
							</view>
							<view class="f22 c99 padding-top-xs">{{item.description}}</view>
						</view>
						<!-- "type": 1, //类型 1:每日任务 2:一次性任务 -->
						<view class="yqBtn" @click="completedTask(item)"
							v-if="(item.type == 1||item.type == 2)&&item.completed == false">去完成</view>
						<view class="yqBtn_" v-if="item.completed == true">已完成</view>
					</view>

				</view>
			</view>


		</view>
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
	import config from '@/common/config.js'

	const token = ref('');
	const signList = reactive([]);
	// 当前日期
	const today = new Date();
	const todayStr = today.toISOString().split('T')[0];
	// 签到7天必得积分
	const lxqdPoinsts = ref(0);
	// 当前总积分
	const Poinsts = ref(0);
	// 积分列表
	const taskList = reactive([]);
	// 任务类型  报名参加团游	apply_tour   发布动态	publish_talk  分享团游	share_tour  分享动态	share_talk  邀请新朋友登录	invite_new
	const code = ref('')
	const bgColor = ref('transparent');

	const percent = computed(() => {
		return signList[0]?.userSignCount / signList[signList.length]?.days || -'0'
	})


	// 选择任务去完成
	const completedTask = (item) => {
		let val = item.code;
		switch (val) {
			case 'apply_tour': //报名参加团游
				uni.setStorageSync('taskId', item.id);
				return uni.switchTab({
					url: '/pages/index/index'
				})
			case 'invite_new': //邀请新朋友登录
				uni.setStorageSync('taskId', item.id);
				return uni.navigateTo({
					url: '/pages/my/invitationUser'
				})
			case 'publish_talk': //发布动态
				return uni.navigateTo({
					url: '/subpackage/destination/releaseDes?taskId=' + item.id
				});
			case 'share_tour': //分享团游
				uni.setStorageSync('taskId', item.id);
				return uni.switchTab({
					url: '/pages/index/index'
				})
			case 'share_talk': //分享动态
				uni.setStorageSync('taskId', item.id);
				return uni.switchTab({
					url: '/pages/destination/index'
				})
		}
	};
	// 获取任务列表
	const getTaskList = () => {
		proxy.$http.postT('/app/pointsTask/userTaskList', {
			userId: uni.getStorageSync('userId')
		}).then(ret => {
			if (ret.code == 0) {
				taskList.splice(0, taskList.length, ...ret.data);
			} else {
				uni.showToast({
					title: ret.msg,
					icon: 'none'
				})
			}
		})
	};
	// 点击签到
	const signInRecord = () => {
		uni.showLoading({
			title: '签到中...'
		})
		proxy.$http.postJson('/app/signInRecord/sign', {}).then(ret => {
			if (ret.code == 0) {
				uni.showToast({
					title: '签到成功',
					icon: 'none'
				})
				setTimeout(() => {
					signInConfig()
				}, 500)
			} else {
				uni.showToast({
					title: ret.msg,
					icon: 'none'
				})
			}
		})
	};
	// 获取当前签到总积分
	const getUserInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/user/getUserInfoById', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				Poinsts.value = res.data.points
			} else {}
		})
	};
	// 判断日期是否超出，添加 status ：1=当天，2=已过，3=未到
	const processedDates = (dataArray) => {
		return dataArray.map(item => {
			// 提取日期部分并转换为 Date 对象
			const itemDateStr = item.dateTime.split(' ')[0]; // 取出 YYYY-MM-DD
			console.log(itemDateStr, 'itemDate')
			// 比较年月日部分
			const isToday = itemDateStr === todayStr;
			const isPast = itemDateStr < todayStr;
			const isFuture = itemDateStr > todayStr;
			let status = 1; // 默认当天
			if (isPast) status = 2;
			if (isFuture) status = 3;
			return {
				...item,
				status
			};
		});
	};
	// 获取日期格式
	const getFutureDatesArrays = (daysCount) => {
		var datesArray = [];
		var currentDate = new Date();
		for (var i = 0; i < 7; i++) {
			var futureDate = new Date(currentDate.getTime() + i * 24 * 60 * 60 * 1000);
			var formattedDate = [
				futureDate.getFullYear(),
				('0' + (futureDate.getMonth() + 1)).slice(-2),
				('0' + futureDate.getDate()).slice(-2)
			].join('-');
			datesArray.push(formattedDate);

		}
		return datesArray;
	};
	// 连续签到天数
	const consecutiveDays = ref(0);
	const isSign = ref(false);
	// 获取签到总天数
	const signInConfig = () => {
		uni.showLoading({
			title: '加载中...'
		})
		let signinList = []
		proxy.$http.get('/app/signInConfig/list').then(res => {
			if (res.code == 0) {
				proxy.$http.get('/app/signInRecord/checkInToday').then(red => {
					const days = ['一', '二', '三', '四', '五', '六', '七', '八', '九', '十'];
					res.data.map((item, index) => {
						item.daysNum = days[index]
					})
					// 连续签到天数
					consecutiveDays.value = red.data.consecutiveDays
					// 今天是否签到
					isSign.value = red.data.isSign
					// 计算七天总积分
					let allNum = res.data.map(item => item.reward);
					lxqdPoinsts.value = allNum.reduce((sum, num) => sum + num, 0);
					getUserInfo()
					let data = {
						userId: uni.getStorageSync('userId'),
						page: 1,
						limit: 7
					}
					// 获取用户签到日期
					proxy.$http.postJson('/app/signInRecord/page', data).then(ret => {
						uni.hideLoading()
						if (ret.code == 0) {
							ret.data.records.map((item, index) => {
								// 判断是否签到
								// if (signinList[index] && Object.keys(signinList[index]).length > 0) {
								// 	if (item.signTime.toString() == signinList[index].dateTime.toString()) {
								// 		signinList[index].signStatus = 1
								// 	}
								// }
							})
							signList.splice(0, signList.length, ...res.data)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	const routeGo = (url) => {
		if (uni.getStorageSync('token')) {
			uni.navigateTo({
				url: url
			})
		} else {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}
	}
	onLoad(option => {
		token.value = uni.getStorageSync('token')
		if (token.value) {
			signInConfig()
			getTaskList()
		}
		setTimeout(() => {
			console.log(signList, "signListsignList")
		}, 5000)
	});
	onShow(() => {});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #FF124E !important;
		height: 100%;
	}

	.container_page {
		background-color: #FF124E !important;
		box-sizing: border-box;
		height: 100%;
		/* 确保容器高度至少为视窗高度 */
	}

	.signinbox_top {
		// position: absolute;
		// top: 22%;
		// left: 0;
		// right: 0;
		margin-top: -20%;
		background-color: #FF124E !important;
		padding-bottom: 30rpx;
	}

	.topBackImg {
		background-image: url('https://tu.mianyazuju.com/2026/01/05/5a1d63b8-c01d-451c-9c87-79eba1a7034e.png');
		width: 100%;
		height: 529rpx;
		background-size: 100% 100%;
		background-repeat: no-repeat;
	}

	.yqBtn_ {
		color: #FFFFFF;
		padding: 0 25rpx;
		border-radius: 30rpx;
		line-height: 60rpx;
		font-size: 24rpx;
		font-weight: bold;
		background-color: #FF124E;
	}

	.yqBtn {
		border: solid 1rpx #FF124E;
		color: #FF124E;
		padding: 0 25rpx;
		border-radius: 30rpx;
		line-height: 60rpx;
		font-size: 24rpx;
		font-weight: bold;
	}

	.rwlist {
		width: calc(100% - 60rpx);
		margin: auto;
		margin-bottom: 70rpx;
	}

	.rwlist_line {
		border-top: 1px solid #F2F2F2;
		width: calc(100% - 60rpx);
		margin: auto;
		margin-top: 20rpx;
		padding-bottom: 37rpx;
		// padding: 20rpx 0 37rpx 0;
	}

	.rwlist:last-child {
		margin-bottom: 0rpx !important;
	}

	.signinbtn {
		width: 540rpx;
		height: 80rpx;
		background: linear-gradient(90deg, #FF124E 27%, #FF6470 100%);
		border-radius: 40rpx;
		text-align: center;
		line-height: 80rpx;
		color: #FFFFFF;
		margin: auto;
		font-size: 26rpx;
		margin-top: 20rpx;
	}

	.item_date_after {}

	.list-item_after {
		background: #FEE9EE;
		text-align: center;
		height: 98rpx;
		border-radius: 12rpx;
		padding-bottom: 10rpx;
		width: 75rpx;

		view {
			padding-top: 19rpx;
			padding-bottom: 10rpx;
			color: #FF124E !important;
			text-align: center;
		}
	}

	.list-item_date {
		background: linear-gradient(180deg, #FF124E 27%, #FF6470 100%);
		// background-color: red;
		text-align: center;
		height: 98rpx;
		border-radius: 12rpx;
		padding-bottom: 10rpx;
		width: 75rpx;

		view {
			padding-top: 19rpx;
			padding-bottom: 10rpx;
			text-align: center;
		}
	}

	.item_date_after,
	.item_date {
		width: calc((100%/7) - 10rpx);
		border-radius: 12rpx;
	}

	.list-item {
		width: calc((100%/7) - 10rpx);
		border-radius: 12rpx;
		opacity: 0.5;
	}

	.list-item_ {
		// background: linear-gradient(180deg, #FF124E 27%, #FF6470 100%);
		background: linear-gradient(180deg, rgba(255, 18, 78, 0.5) 27%, rgba(255, 100, 112, 0.5) 100%);
		text-align: center;
		height: 98rpx;
		border-radius: 12rpx;
		padding-bottom: 10rpx;
		width: 75rpx;

		view {
			padding-top: 19rpx;
			padding-bottom: 10rpx;
			text-align: center;
		}
	}

	.qiand {
		width: calc(100% - 80rpx);
		border-radius: 24rpx;
		margin: auto;
		margin-top: 20rpx;
		background-color: #FFFFFF;
		padding-top: 20rpx;
		padding: 25rpx 20rpx 25rpx 20rpx;
	}

	.signinlist {
		display: flex;
		justify-content: space-between;
	}

	.signinTitle {
		padding-left: 30rpx;
	}

	.signinbox_ {
		border-radius: 32rpx;
		background: #FFFFFF;
		box-shadow: 0rpx 5rpx 1rpx 0rpx #FEFFFF;
		width: calc(100% - 60rpx);
		padding: 40rpx 0;
		margin: auto;
		margin-top: 50rpx;
	}

	.signinbox {
		border-radius: 32rpx;
		background: linear-gradient(90deg, #FFF2F1 0%, #FFF9E6 100%);
		box-shadow: 0rpx 5rpx 1rpx 0rpx #FEFFFF;
		width: calc(100% - 60rpx);
		padding: 40rpx 0;
		margin: auto;
		margin-top: 50rpx;

	}

	.viptop {
		// position: relative;
		// top: 154rpx;
		// left: 54rpx;
		padding-bottom: 30rpx;
	}

	.backimg {
		width: 100%;
		// position: fixed;
		height: 529rpx;
	}

	.u-navbar {
		position: absolute;
		top: 0;
		left: 0;
		width: 100%;
		// z-index: 0;
		/* 确保 navbar 在下层 */
	}

	:deep().u-navbar__content {
		background-color: transparent !important;
	}

	:deep().u-navbar__content__title {
		color: #FFFFFF !important;
	}
</style>