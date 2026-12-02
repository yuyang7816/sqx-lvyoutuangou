<template>
	<view>
		<!-- #ifndef H5 -->
		<up-navbar title="活动详情" :autoBack="true" :bgColor="bgColor"></up-navbar>
		<!-- #endif -->
		<up-swiper :list="baseInfo.imgUrl.split(',')" height="276" @click="previewImage"></up-swiper>
		<view class="activity-box">
			<view class="activity-price">
				<view class="price"><text class="f24 text-bold">￥</text><text
						class="text-bold">{{baseInfo.price || '0'}}</text><text class="f26 ccc">
						起</text></view>
				<view class="f26 c99">已售{{baseInfo.soldNum||'0'}}</view>
			</view>	
			<view class="activity-title">{{baseInfo.title||''}}</view>
			<view class="flex align-center justify-between box" v-if="images.length > 0">
				<view class="flex align-center">
					<image v-for="(src, index) in images" :key="index" :src="src" class="image-item"
						:style="{'transform':`translateX(${index !== 0? -50 * index+'%':'0'})`}">
					</image>
					<view class="f26" style="margin-left: -110rpx;">{{baseInfo.departurePlace}}</view>
				</view>
				<view class="flex align-center" v-if="baseInfo.number">
					<view class="f24 c99">共{{baseInfo.soldNum||'0'}}/{{baseInfo.number}}人</view>
					<image src="../../static/image/my/right.png" mode="" style="width: 13rpx;height: 17rpx;margin-left: 5rpx;">
					</image>
				</view>
			</view>
			<view class="container_cont_" style="border: 1px solid #F2EFE9;"></view>
			<view class="container_cont_ flex align-center"
				style="padding-top: 10rpx;width: calc(100% - 60rpx);margin: auto;">
				<view class="f28 c99 tag-left">集合</view>
				<view class="f26 c993">{{baseInfo.assemblyPlace}}</view>
			</view>
			<view class="container_cont_ flex align-center justify-between" v-if="ticketList.length > 0"
				@click="routeGo('/my/ticket/myList')" style="padding-top: 10rpx;width: calc(100% - 60rpx);margin: auto;">
				<view class="flex align-center" style="width: 100%;">
					<view class="f28 cf928 tag-left" style="width: 21%;">优惠</view>
					<view class="flex align-center" style="width: 100%;">
						<scroll-view class="scroll-view_H" scroll-x="true" style="width: 94%;">
							<view class="tag_" style="display: inline-block;margin-right: 15rpx;" v-for="item,index in ticketList"
								:key="index">
								{{item.couponName||''}}
							</view>
						</scroll-view>
						<image src="../../static/image/my/right.png" mode="" style="width: 13rpx;height: 17rpx;margin-left: 20rpx;">
						</image>
					</view>
				</view>
			</view>
			<view class="container_cont_ flex align-center justify-between"
				style="padding: 18rpx 0;width: calc(100% - 60rpx);margin: auto;">
				<view class="flex align-center">
					<view class="tag-left">
						<image src="../../static/image/index/sq.png" mode="" style="width: 80rpx;height: 25rpx;"></image>
					</view>
					<view class="f26">天数，行程，内容可定制</view>
				</view>
				<view class="" @click="routeGo('/subpackage/activity/customized')">
					<view class="dzbtn">去定制<up-icon name="arrow-right" color="#FFFFFF" size="12"></up-icon></view>
				</view>
			</view>
		</view>
		<view class="phone-box" v-if="Object.keys(firmInfo).length > 0">
			<view class="flex align-center" @click="routeGo('/subpackage/business/index?firmId='+firmInfo.firmId)">
				<image :src="userInfo.avatar?userInfo.avatar:'../../static/logo.png'" mode=""
					style="border-radius: 50%;width: 80rpx;height: 80rpx;display: block;margin-right: 20rpx;"></image>
				<view class="">
					<view class="f30">{{firmInfo.name}}</view>
					<view class="f24 c99">评分：{{firmInfo.rate||'4.96'}}({{firmInfo.rateNum||'0'}}人评)</view>
				</view>
			</view>
			<image src="/static/image/index/phone.png" mode="" style="width: 44rpx;height: 42rpx;" @click="callPhone"></image>
		</view>
		<view class="date-box">
			<view class="" v-if="monthList.length > 0">
				<up-tabs :list="monthList" :activeStyle="{ color: '#4CB6FF',fontSize: '28rpx',}" :scrollable="true"
					@click="changeMonth"></up-tabs>
				<view class="second-tab-swiper margin-top-sm" style="width: 100%;">
					<scroll-view class="scroll_tab" :scroll-x="true">
						<view class="maxCategory">
							<view class="maxCategory">
								<!-- :class="index == 1?'date-view_':'date-view'" -->
								<view class="" v-for="item,index in dateQjList.travelTimePeriodList" :key="index"
									@click="selDateQj(item,index)"
									:class="dateIndex == index&&(item.status == 1)?'date-view_':'date-view'">
									<view class="">
										<view class="c33 f22 flex align-center justify-between"
											style="width: calc(100% - 55rpx);margin: auto;padding-top: 20rpx;">
											<view class="">{{item.startText}}</view>
											<view class="">{{item.endText}}</view>
										</view>
										<view class="c33 f22 flex align-center justify-between"
											style="width: calc(100% - 55rpx);margin: auto;padding-top: 5rpx;padding-bottom: 15rpx;">
											<view class="">{{item.startTime.slice(5,10)}}</view>
											<view class=""> - </view>
											<view class="">{{item.endTime.slice(5,10)}}</view>
										</view>
									</view>
									<!-- 状态 1正常 2禁用 3成团人数已满 4已取消 -->
									<view class="c33 f22 text-center ym" v-if="item.status == 3">约满</view>
									<view class="c33 f22 text-center ym" v-if="item.status == 1">
										{{item.currNum <= 0?'预约':'剩余'+(Number(baseInfo.number) - Number(item.currNum))+'人'}}
									</view>
									<view class="c33 f22 text-center ym" v-if="item.status == 2||item.status == 4">不可预约</view>
								</view>
							</view>
						</view>
					</scroll-view>
				</view>
			</view>
		</view>
		<view class="date-box_">
			<up-tabs :list="activityList" :activeStyle="{ color: '#4CB6FF',fontSize: '28rpx',fontWeight:'bold'}"
				:inactiveStyle="{
			    color: '#606266',
			    fontSize: '26rpx'
			}" :scrollable="false" :current="activityIndex" @click="activityChange"></up-tabs>
		</view>
		<view v-if="activityIndex == 0"
			style="width: 100%;height: 1000rpx;background-color: #ffffff;padding-bottom: 30rpx;">
			<template v-if="baseInfo.detailImg&&baseInfo.detailImg.length > 0">
				<image :src="item" mode="aspectFill" style="width: 100%;height: 100%;"
					v-for="item,index in baseInfo.detailImg.split(',')" :key="index"
					@click="previewImageOther(baseInfo.detailImg.split(','),index)"></image>
			</template>
			<empty v-if="!baseInfo.detailImg" :contont="'暂无详情内容'"></empty>
		</view>
		<view class="" v-if="activityIndex == 1" style="width: 100%;background-color: #FFFFFF;padding-bottom: 30rpx;">
			<!-- 收起 -->
			<view class="trip" v-for="item,index in dateDayInfoList" :key="index">
				<view v-if="dateDayIndex != index">
					<view class="" style="padding: 30rpx;">
						<view class=" flex justify-between" style="align-items: baseline;">
							<view class="f34 c33 text-bold trip-title" style="width: calc(100% - 50rpx);">{{item.journey || ''}}
							</view>
							<view class="" style="width: 34rpx;height: 34rpx;margin-bottom: -5rpx;">
								<image src="/static/image/index/xial.png" mode="aspectFill" style="width: 100%;height: 100%;"
									@click="showDateDayInfo(item,index)"></image>
							</view>

						</view>
						<view class="f28 c66">{{item.scenicSpot || ''}}</view>
					</view>
					<view class="trip-image margin-bottom-sm">
						<scroll-view class="scroll-view_H" scroll-x="true">
							<image :src="img" mode="aspectFill" v-for="img,index in item.scenicSpotImg.split(',')" :key="index"
								style="border-radius: 24rpx;" @click="previewImageOther(item.scenicSpotImg.split(','),index)"></image>
						</scroll-view>
					</view>
				</view>
				<!-- 展示 -->
				<up-transition :show="tipsShow" mode="fade-up" v-if="dateDayIndex == index">
					<view class="trip" style="width:100%;margin: auto;margin-bottom: 20rpx;" v-if="tipsShow" ref="tripContainer">
						<view class="padding-top padding-lr">
							<view class=" flex justify-between" style="align-items: baseline;">
								<view class="f34 c33 text-bold trip-title" style="width: calc(100% - 50rpx);">
									{{dateDayInfo.journey || ''}}
								</view>
								<image src="/static/image/index/up.png" mode="" style="width: 34rpx;height: 33rpx;"
									@click="closeTipShow"></image>
							</view>
							<view class="f28 c66">{{dateDayInfo.scenicSpot || ''}}</view>
						</view>
						<view class="" style="padding: 0 30rpx 0rpx 30rpx;">
							<view class="trip-image" style="margin-top: 25rpx;padding: 0;">
								<scroll-view class="scroll-view_H" scroll-x="true">
									<image :src="img" mode="aspectFill" v-for="img,index in dateDayInfo.scenicSpotImg.split(',')"
										:key="index" style="border-radius: 24rpx;"
										@click="previewImageOther(dateDayInfo.scenicSpotImg.split(','),index)">
									</image>
								</scroll-view>
							</view>
						</view>
						<view class="" style="padding: 0 30rpx 30rpx 30rpx;margin-top: 20rpx;">
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/tips.png" mode=""
									style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">上午</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;margin-left: 8rpx;"
									:style="{height:sectionHeights.forenoon+'px'}"></view>
								<view class="margin-top-sm forenoon-box" style="height: max-content;width: 100%;" ref="forenoonRef">
									<view class="f24 c66">
										{{dateDayInfo.forenoon}}
									</view>
									<view class="trip-image" style="margin-top: 25rpx;padding: 0;">
										<scroll-view class="scroll-view_H" scroll-x="true">
											<image :src="img" mode="aspectFill" v-for="img,index in dateDayInfo.forenoonImg.split(',')"
												:key="index" style="border-radius: 24rpx;"
												@click="previewImageOther(dateDayInfo.forenoonImg.split(','),index)"></image>
										</scroll-view>
									</view>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/tips.png" mode=""
									style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">下午</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;margin-left: 8rpx;"
									:style="{height:sectionHeights.afternoon+'px'}"></view>
								<view class="margin-top-sm afternoon-box" style="height: max-content;width: 100%;" ref="afternoonRef">
									<view class="f24 c66">
										{{dateDayInfo.afternoon || ''}}
									</view>
									<view class="trip-image" style="margin-top: 25rpx;padding: 0;">
										<scroll-view class="scroll-view_H" scroll-x="true">
											<image :src="img" mode="aspectFill" v-for="img,index in dateDayInfo.afternoonImg.split(',')"
												:key="index" style="border-radius: 24rpx;"
												@click="previewImageOther(dateDayInfo.forenoonImg.split(','),index)"></image>
										</scroll-view>
									</view>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/tips.png" mode=""
									style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">Tips</view>
							</view>
							<view class="flex align-center margin-top-sm">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;margin-left: 8rpx;"
									:style="{height:sectionHeights.tips+'px'}"></view>
								<view class=" tips-box" style="height: max-content;" ref="tipsRef">
									<view class="f24 c66">
										{{dateDayInfo.tips || ''}}
									</view>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/cy.png" mode="" style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">餐饮</view>
							</view>
							<view class="flex align-center margin-top-sm">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;margin-left: 8rpx;"
									:style="{height:sectionHeights.cyHeight+'px'}"></view>
								<view class=" cyHeight-box" style="height: max-content;" ref="cyHeightRef">
									<view class="f24 c66">
										{{dateDayInfo.repast || ''}}
									</view>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/zs.png" mode="" style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">住宿</view>
							</view>
							<view class="flex align-center margin-top-sm">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;margin-left: 8rpx;"
									:style="{height:sectionHeights.zsHeight+'px'}"></view>
								<view class=" zsHeight-box" style="height: max-content;" ref="jtHeightRef">
									<view class="f24 c66">
										{{dateDayInfo.hotel || ''}}
									</view>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/jt.png" mode="" style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">交通</view>
							</view>
							<view class="flex align-center">
								<!-- <view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;height: 80rpx;margin-left: 8rpx;"></view> -->
								<view class="margin-top-sm tipsCont" style="height: max-content;margin-left: 30rpx;">
									<view class="f24 c66">
										{{dateDayInfo.transportation || ''}}
									</view>
								</view>
							</view>
						</view>
					</view>
				</up-transition>
			</view>

		</view>
		<view class="" v-if="activityIndex == 2" style="width: 100%;background-color: #FFFFFF;padding-bottom: 30rpx;">
			<view class="table">
				<view class="table-title">费用包含</view>
				<view class="flex" style="border-bottom:1px solid #CCCCCC ;" v-if="baseInfo.transportationExpenseDesc">
					<view class="f26 text-center table-name">交通</view>
					<view class="f24 c99 text-center table-cont">{{baseInfo.transportationExpenseDesc||''}}</view>
				</view>
				<view class="flex" style="border-bottom:1px solid #CCCCCC ;" v-if="baseInfo.hotelExpenseDesc">
					<view class="f26 text-center table-name">住宿</view>
					<view class="f24 c99 text-center table-cont">{{baseInfo.hotelExpenseDesc||''}}</view>
				</view>
				<view class="flex" style="border-bottom:1px solid #CCCCCC ;" v-if="baseInfo.repastExpenseDesc">
					<view class="f26 text-center table-name">餐食</view>
					<view class="f24 c99 text-center table-cont">{{baseInfo.repastExpenseDesc||''}}</view>
				</view>
				<view class="flex" v-if="baseInfo.ticket">
					<view class="f26 text-center table-name">景点门票
					</view>
					<view class="f24 c99 text-center table-cont">{{baseInfo.ticket||''}}</view>
				</view>
			</view>
			<view class="table" style="margin-top: 20rpx;" v-if="baseInfo.expenseExclude">
				<view class="table-title">费用不包含</view>
				<view class="flex" style="border-bottom:1px solid #CCCCCC ;">
					<view class="f26 text-center table-name">说明</view>
					<view class="f24 c99 text-center table-cont">
						{{baseInfo.expenseExclude||''}}
					</view>
				</view>
			</view>
			<view class="buyxz" v-if="baseInfo.note">
				<view class="f28 text-bold margin-bottom-xs">购买须知</view>
				<view class="f24 c99 buy-text">{{baseInfo.note||''}}</view>
			</view>
		</view>
		<view class="" v-if="activityIndex == 3" style="width: 100%;background-color: #FFFFFF;padding-bottom: 30rpx;">
			<view style="padding: 30rpx 30rpx;" v-if="commentList.length > 0">
				<view class="flex align-center justify-between"
					@click="routeGo('/pages/destination/commentList?baseInfoId='+baseInfoId)">
					<view class="f32 text-bold">用户点评({{commentList.length}})</view>
					<view class="f24 c99">
						查看更多<image src="/static/image/my/right.png" mode="" style="width: 8px;height: 15rpx;margin-left: 4rpx;">
						</image>
					</view>
				</view>
				<view class="" style="margin-top: 30rpx;" v-for="item in commentList">
					<view class="flex justify-between"
						@click="routeGo('/subpackage/destination/dynamicPage?userId='+item.userId)">
						<view class="flex align-center">
							<image :src="item.userEntity.avatar?item.userEntity.avatar:'../../static/logo.png'" mode=""
								style="width: 50rpx;height: 50rpx;border-radius: 4rpx;margin-right: 20rpx;">
							</image>
							<view class="f28">{{hideMiddleDigits(item.userEntity.userName)||'匿名'}}</view>
						</view>
						<view class="">
							<image src="/static/image/index/startl.png" mode="" style="width: 18rpx;height: 16rpx;margin-right: 5rpx;"
								v-for="item in item.starNum"></image>
							<image src="/static/image/index/starth.png" mode="" style="width: 18rpx;height: 16rpx;"
								v-for="item in (5 - item.starNum)">
							</image>
						</view>
					</view>
					<view class="f24 c99" style="padding: 15rpx 0 10rpx 70rpx;">{{item.content||''}}</view>
					<view class="pjImage">
						<image :src="img" mode="" style="width: 181rpx;height: 181rpx;" v-for="(img,index) in item.contentImgList"
							@click="previewImageOther(item.contentImgList,index)">
						</image>
					</view>
					<view class="f24 c99" style="padding: 0rpx 0 10rpx 70rpx;">{{item.createTime||''}}</view>
				</view>
			</view>
			<empty v-if="commentList.length==0" :contont="'暂无评价'"></empty>
		</view>
		<view style="height: 100rpx;"></view>
		<view class="footer">
			<!-- v-if="userId" -->
			<view class="flex justify-between" style="width: 20%;margin-left: 38rpx;">
				<view class="" style="width:100rpx;">
					<image src="/static/image/index/shoucang.png" mode="" style="width: 46rpx;height: 45rpx;"
						v-if="baseInfo.hasCollect == false" @click="collectBase"></image>
					<image src="/static/image/index/xingxing.png" mode="" style="width: 46rpx;height: 45rpx;"
						v-if="baseInfo.hasCollect == true" @click="collectBase"></image>
					<view class="f24 c99">收藏</view>
				</view>
				<!-- <view class="" @click="sharUrl()">
					<image src="/static/image/my/yq.png" mode="" style="width: 46rpx;height: 45rpx;"></image>
					<view class="f24 c99">分享</view>
				</view> -->
				<button open-type="share" class="" @click="sharUrl()" style="text-align: center;width:120rpx;">
					<image src="/static/image/my/yq.png" mode="" style="width: 46rpx;height: 45rpx;"></image>
					<text>分享</text>
				</button>
			</view>
			<view class="flex justify-between" style="width: 65%;margin-right: 38rpx;">
				<!-- <view class="btnjq" @click="userId?show = true:routeGo()">进群</view> -->
				<view class="btnbm" @click="nowsignup()">立即报名</view>
			</view>
		</view>
		<up-modal :show="show" title="群聊二维码" confirmText="点击下载" @confirm="confirmDownFile" @close="show = false"
			:closeOnClickOverlay="true">
			<view class="slot-content">
				<image :src="firmInfo.qrCode?firmInfo.qrCode:''" mode="aspectFit"></image>
			</view>
		</up-modal>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance,
		onMounted,
		nextTick,
		watch
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom,
		onReady,
		onPageScroll,
		onShareAppMessage,
		onShareTimeline,
		onUnload
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js';
	const {
		proxy
	} = getCurrentInstance();
	//顶部背景色
	const bgColor = ref('transparent');
	//详情下标
	const activityIndex = ref(0);
	//顶部轮播图
	const list1 = reactive([]);
	const images = ref([]);
	// 详情tab
	const activityList = ref([{
			name: '活动详情'
		}, {
			name: '行程与准备'
		},
		{
			name: '费用与须知'
		},
		{
			name: '用户评价'
		}
	]);
	const tipsCont1 = ref(null);
	// 计算内容展示高度
	const targetHeight1 = ref(0);
	const tipsShow = ref(false);
	// 团游id
	const baseInfoId = ref(null);
	// 团游信息
	const baseInfo = reactive({});
	// 评论列表
	const commentList = reactive([]);
	// 总行程月份
	const monthList = reactive([]);

	const tuiguang1 = ref('');
	const url = ref('');
	const myInvitationCode = ref('');
	const show = ref(false); //二维码弹窗



	onShareAppMessage(res => {
		return {
			path: shareMessage.value, //这是为了传参   onload(data){let id=data.id;} 
			title: baseInfo.title,
			imageUrl: baseInfo.imgUrl.split(',')[0]
		}
	});
	// 分享到朋友圈
	onShareTimeline(res => {
		return {
			path: shareMessage.value, //这是为了传参   onload(data){let id=data.id;} 
			title: baseInfo.title,
			imageUrl: baseInfo.imgUrl.split(',')[0]
		}
	});
	// 查看图片
	const previewImage = (index) => {
		let list1 = baseInfo.imgUrl.split(',')
		uni.previewImage({
			urls: list1,
			current: index
		})
	};
	//获取分享配置
	const getSharePage = () => {
		proxy.$http.getT('/app/common/type/276').then(res => {
			if (res.code === 0) {
				if (res.data && res.data.value) {
					tuiguang1.value = res.data.value;
				}
			}
		});
		proxy.$http.getT('/app/common/type/19').then(ress => {
			if (ress.code === 0) {
				if (ress.data && ress.data.value) {
					url.value = ress.data.value;
				} else {
					url.value = proxy.$publicYuMing() + '/?otherInviterCode=' + myInvitationCode.value;
				}
			}
		});
	};
	//分享
	const sharUrl = () => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		// #ifndef MP-WEIXIN
		let relationId = myInvitationCode.value;
		let modalContent = '';
		if (uni.getStorageSync('taskId')) {
			modalContent = tuiguang1.value + relationId + '\n' + url.value + '/subpackage/activity/activityDet?baseInfoId=' +
				baseInfo.id + '&otherInviterCode=' + relationId + '&taskId=' + uni.getStorageSync('taskId') + '&taskUserId=' +
				uni.getStorageSync('userId');
		} else {
			modalContent = tuiguang1.value + relationId + '\n' + url.value + '/subpackage/activity/activityDet?baseInfoId=' +
				baseInfo.id + '&otherInviterCode=' + relationId;
		}
		uni.showModal({
			title: '分享团游',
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
							// console.log('success');
							uni.showToast({
								title: '复制成功',
								icon: 'none'
							})
						}
					});
				}
			}
		});
		// #endif
	};
	// 查看图片
	const previewImageOther = (urls, index) => {
		uni.previewImage({
			urls: urls,
			current: index
		})
	};
	// 获取动态评论列表
	const getCommentList = () => {
		let id = Number(baseInfoId.value)
		let data = {
			targetId: id,
			page: 1,
			limit: 10,
			// userId: uni.getStorageSync('userId'),
			targetType: 2
		};
		proxy.$http.get('/app/comment/commentList', data).then(res => {
			if (res.code == 0) {
				commentList.splice(0, commentList.length, ...res.data.records.slice(0, 3));
				// console.log(commentList, "commentList")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 收藏/取消团游
	const collectBase = () => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		let data = {
			targetId: baseInfoId.value,
			collectType: 1,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.postJson('/app/collect/save', data).then(res => {
			if (res.code == 0) {
				setTimeout(() => {
					getBaseInfo()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	// 选择月份
	const changeMonth = (item) => {
		console.log(item, "itemitemitem")
		let selMonth = item.name;
		let neewList = [];
		const matched = baseInfo.travelTimePeriodVoList.find(sel => sel.date.slice(5, 7) + '月' === selMonth);
		if (matched) {
			Object.assign(dateQjList, matched)
			// 判断每个起始日期是周几
			dateQjList.travelTimePeriodList.map(item => {
				item.endText = getWeekdayFromDateTime(item.endTime)
				item.startText = getWeekdayFromDateTime(item.startTime)
			})
		}
		console.log(baseInfo.travelTimePeriodVoList[0].date.slice(5, 7), "matched")
		console.log(selMonth, "selMonth")
		if (matched.travelTimePeriodList.length > 0) {
			timePeriodId.value = matched.travelTimePeriodList[0].id
			Object.assign(timePeriodInfo, matched.travelTimePeriodList[0])
		}

		// console.log(timePeriodInfo, "timePeriodInfo")
	};
	// 选择旅游日期并获取当前日期区间的每天行程
	const dateIndex = ref(null);
	const dateDayInfoList = reactive([]);
	const timePeriodInfo = reactive({});
	const selDateQj = (item, index) => {
		if (item.status == 1) {
			dateIndex.value = index
			dateDayInfoList.splice(0, dateDayInfoList.length, ...item.travelJourneyList);
			// 更改旅游时间段id
			timePeriodId.value = item.id
			Object.assign(timePeriodInfo, item)
		} else {
			uni.showToast({
				title: '当前时间段不可选',
				icon: 'none'
			})
		}
	};

	// 关闭团游详情
	const closeTipShow = () => {
		tipsShow.value = !tipsShow.value
		dateDayIndex.value = null
	};
	// 展示所选当天行程
	const dateDayIndex = ref(null); //保存下标是展示哪个在收起的那部分就不展示
	const dateDayInfo = reactive({});
	const showDateDayInfo = (item, index) => {
		tipsShow.value = true
		Object.assign(dateDayInfo, item);
		dateDayIndex.value = index
		// 关键：等待过渡动画完成
		setTimeout(() => {
			calculateHeights();
		}, 350); // 略大于过渡时间
	};
	// 获取团游详情
	// 每月日期区间
	const dateQjList = reactive({});
	//用户所选的旅游时间断
	const timePeriodId = ref('');
	//任务id
	const taskId = ref('');
	const getBaseInfo = () => {
		let data = {
			baseInfoId: baseInfoId.value,
			userId: uni.getStorageSync('userId')
		};
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/baseInfo/info', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				Object.assign(baseInfo, res.data)
				// 团游月份列表
				let list = baseInfo.travelTimePeriodVoList.map(item => ({
					name: item.date.slice(5, 7) + '月'
				}));
				monthList.splice(0, monthList.length, ...list);
				// console.log(monthList,"monthListmonthList")
				// 获取初始日期区间
				Object.assign(dateQjList, baseInfo.travelTimePeriodVoList[0])


				// 判断每个起始日期是周几
				dateQjList.travelTimePeriodList.map(item => {
					item.endText = getWeekdayFromDateTime(item.endTime)
					item.startText = getWeekdayFromDateTime(item.startTime)
				})
				// 获取可选的时间段日期的下标
				dateIndex.value = dateQjList.travelTimePeriodList.findIndex(item => item.status === 1)
				// 每个日期区间(dateQjList)对应的行程
				dateDayInfoList.splice(0, dateDayInfoList.length, ...dateQjList.travelTimePeriodList[0]
					.travelJourneyList);
				// 设置初始旅游时间段id
				if(baseInfo.travelTimePeriodVoList[0].travelTimePeriodList[dateIndex.value]){
					timePeriodId.value = baseInfo.travelTimePeriodVoList[0].travelTimePeriodList[dateIndex.value].id
				}
				Object.assign(timePeriodInfo, baseInfo.travelTimePeriodVoList[0].travelTimePeriodList[dateIndex.value])
				console.log(dateQjList, "dateQjListdateQjList")
				if (uni.getStorageSync('userId')) {
					getCommentList()
					getRzDetail()
				}
				if (taskId.value) { //有任务id要掉完成接口
					completedTask()
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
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
	const getWeekdayFromDateTime = (dateTimeStr) => {
		// 将 '2025-07-31 00:00:00' 转换为 '2025-07-31T00:00:00' 标准ISO 8601格式
		const date = new Date(dateTimeStr.replace(' ', 'T'));
		const weekdays = ['周日', '周一', '周二', '周三', '周四', '周五', '周六'];
		const dayIndex = date.getDay();
		return weekdays[dayIndex];
	};
	// 详情tab点击
	const activityChange = (e) => {
		activityIndex.value = e.index
	};


	const targetHeights = reactive([]);
	const tipsContRefs = [];

	const updateHeights = () => {
		for (let i = 0; i < 5; i++) {
			tipsContRefs.push(ref(null));
		}
		tipsContRefs.forEach((tipRef, index) => {
			if (tipRef.value) {
				uni.createSelectorQuery().in(tipRef.value).select('.tipsCont').boundingClientRect(res => {
					if (res) {
						// Vue 3 中 reactive 数组可以直接修改
						targetHeights[index] = res.height;
					}
				}).exec();
			}
		});
		// console.log(tipsContRefs, "tipsContRefs")
		// console.log(targetHeights, "targetHeights")
	};
	//立即报名
	const nowsignup = () => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		if (Object.keys(timePeriodInfo).length > 0) {
			uni.navigateTo({
				url: '/subpackage/activity/signup?baseInfoId=' + baseInfo.id + '&timePeriodId=' + timePeriodId.value +
					'&timePeriodInfo=' + encodeURIComponent(JSON.stringify(timePeriodInfo))
			})
		} else {
			uni.showToast({
				title: '请选择预约日期',
				icon: 'none'
			})
		}

	};
	const routeGo = (url) => {
		if (!uni.getStorageSync('token')) {
			taskId.value ? uni.navigateTo({
				url: '/pages/public/login?taskId=' + taskId.value
			}) : uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.navigateTo({
			url: url
		})
	};
	// 获取用户优惠券列表
	const ticketList = reactive([]);
	const getList = () => {
		let data = {
			page: 1,
			limit: 3,
			userId: uni.getStorageSync('userId')
		};
		proxy.$http.get('/app/couponUser/list', data).then(res => {
			if (res.code == 0) {
				ticketList.splice(0, ticketList.length, ...res.data.records);
				// console.log(ticketList, "res.data.records")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 获取团游企业信息
	const firmInfo = reactive({});
	const userInfo = reactive({});
	const getRzDetail = () => {
		let data = {
			userId: baseInfo.publisherId
		};
		proxy.$http.get('/app/firm/getInfoByUserId', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				Object.assign(userInfo, res.data.userEntity)
				if (res.data && res.data.firmId) {
					let dataInfo = {
						firmId: res.data.firmId
					};
					proxy.$http.get('/app/firm/info', dataInfo).then(res => {
						if (res.code == 0) {
							Object.assign(firmInfo, res.data)
						}
					})
				}
			}
		})
	};
	// 联系团游企业
	const callPhone = () => {
		uni.makePhoneCall({
			phoneNumber: firmInfo.phone
		});
	};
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
	const confirmDownFile = () => {
		// #ifdef H5
		downloadImage(firmInfo.qrCode)
		// #endif
		// #ifndef H5
		uni.downloadFile({
			url: firmInfo.qrCode, //仅为示例，并非真实的资源
			success: (res) => {
				if (res.statusCode === 200) {
					// console.log(res, "ssssssssssssssss")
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
							// console.log(fail, "fail")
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
	// 查看图片
	// previewImage(url, index) {
	// 	let urls = url.split(',');
	// 	uni.previewImage({
	// 		current: urls[index], // 当前显示图片的http链接
	// 		urls: urls, // 需要预览的图片http链接列表
	// 	});
	// }





	const sectionHeights = ref({
		forenoon: 0,
		afternoon: 0,
		tips: 0,
		cyHeight: 0,
		zsHeight: 0,
		jtHeight: 0
	});
	const calculateHeights = () => { //动态获取团游详细信息内容高度
		const query = uni.createSelectorQuery();

		// 上午区块
		query.select('.forenoon-box').boundingClientRect(rect => {
			if (rect) {
				sectionHeights.value.forenoon = rect.height;
			}
		});

		// 下午区块
		query.select('.afternoon-box').boundingClientRect(rect => {
			if (rect) {
				sectionHeights.value.afternoon = rect.height;
				// console.log(rect, "rectrectrectrect")
			}
		});
		// 提示区块
		query.select('.tips-box').boundingClientRect(rect => {
			if (rect) {
				sectionHeights.value.tips = rect.height;
			}
		});
		// 餐饮区块
		query.select('.cyHeight-box').boundingClientRect(rect => {
			if (rect) {
				sectionHeights.value.cyHeight = rect.height;
			}
		});
		// 住宿区块
		query.select('.zsHeight-box').boundingClientRect(rect => {
			if (rect) {
				sectionHeights.value.zsHeight = rect.height;
				// console.log(rect, "rectrectrectrect")
			}
		});
		// 交通区块
		query.select('.jtHeight-box').boundingClientRect(rect => {
			if (rect) {
				sectionHeights.value.jtHeight = rect.height;
			}
		});
		query.exec();
	};


	// 监听数据变化
	// watch(() => dateDayInfo, calculateHeights, {
	// 	deep: true
	// });
	const userId = ref('');
	const shareMessage = ref('');
	onLoad(option => {
		if (uni.getStorageSync('token')) {
			myInvitationCode.value = uni.getStorageSync('myInvitationCode'); //自己的邀请码
			getList()
		}
		if (option.baseInfoId) {
			baseInfoId.value = option.baseInfoId
		}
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
		getSharePage()
		updateHeights();
		if (option.otherInviterCode) { //邀请人的邀请码
			uni.setStorageSync('otherInviterCode', option.otherInviterCode)
		}
		userId.value = uni.getStorageSync('userId')

		// #ifdef MP-WEIXIN
		// if (option.scene) {
		// 	const scene = decodeURIComponent(e.scene);
		// 	let ss = scene.split(',');
		// 	for (var i = 0; i < ss.length; i++) {
		// 		// console.log(ss[i])
		// 		if (i === 0) {
		// 			baseInfoId.value = ss[i];
		// 		} else if (i === 1) {
		// 			uni.setStorageSync('otherInviterCode', ss[i])
		// 		} else if (i === 2) {
		// 			uni.setStorageSync('taskId', ss[i])
		// 		} else if (i === 3) {
		// 			uni.setStorageSync('taskUserId', ss[i])
		// 		}
		// 	}
		// }
		if (taskId.value) {
			shareMessage.value = '/subpackage/activity/activityDet?baseInfoId=' + baseInfoId.value + '&otherInviterCode=' +
				myInvitationCode.value + '&taskId=' + uni.getStorageSync('taskId') + '&taskUserId=' +
				uni.getStorageSync('userId')
		} else {
			shareMessage.value = '/subpackage/activity/activityDet?baseInfoId=' + baseInfoId.value + '&otherInviterCode=' +
				myInvitationCode.value;
		}
		// #endif
	});
	onShow(() => {
		getBaseInfo()
		updateHeights()
	});
	onUnload(() => {
		uni.removeStorageSync('taskId')
	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
	onPageScroll((e) => {
		if (e.scrollTop <= 44) {
			bgColor.value = 'transparent'
		} else if (e.scrollTop > 44) {
			bgColor.value = '#FFFFFF'
		}
	});
</script>
<style lang="scss" scoped>
	page {
		background-color: #F2F2F2;
	}

	:deep() wx-button:after {
		border: none !important;
	}

	:deep() wx-button {
		background-color: transparent;
		font-size: 24rpx !important;
		color: #999999 !important;
		padding-right: 0 !important;
		line-height: 36.5rpx;
	}

	:deep() uni-button {
		background-color: transparent;
		font-size: 24rpx !important;
		color: #999999 !important;
		padding-right: 0 !important;
		line-height: 36rpx;
	}

	:deep() uni-button:after {
		border: none !important;
	}

	:deep() button {
		background-color: transparent !important;
	}

	.scroll-view_H {
		white-space: nowrap;
		width: 100%;
	}

	.tag-left {
		width: 120rpx;
		// border: solid 1rpx;
	}

	.btnjq {
		color: #37CC64;
		border: 1rpx #37CC64 solid;
		width: 200rpx;
		height: 72rpx;
		border-radius: 36rpx;
		font-size: 28rpx;
		text-align: center;
		line-height: 72rpx;
		margin-right: 20rpx;
	}

	.btnbm {
		color: #FFFFFF;
		background: linear-gradient(-90deg, #ADDEFF 0%, #4BB6FF 100%);
		width: 100%;
		height: 80rpx;
		border-radius: 80rpx;
		font-size: 28rpx;
		text-align: center;
		line-height: 80rpx;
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

	.pjImage {
		padding: 0 0 0rpx 70rpx;
		display: flex;
		flex-wrap: wrap;

		image {
			margin-right: 15rpx;
			margin-bottom: 20rpx;
		}
	}

	.pjImage image:nth-child(3n) {
		margin-right: 0 !important;
	}

	.buy-text {
		line-height: 40rpx;
	}

	.buyxz {
		padding: 29rpx 30rpx 82rpx 30rpx;
	}

	.table-name {
		width: 30%;
		border-right: 1px solid #CCCCCC;
		display: flex;
		justify-content: center;
		align-items: center;
		padding: 35rpx 0;
	}

	.table-cont {
		width: 70%;
		display: flex;
		justify-content: center;
		flex-direction: column;
		padding: 10rpx 5rpx;
	}

	.table {
		border-radius: 24rpx;
		border: solid 1rpx #CCCCCC;
		width: calc(100% - 60rpx);
		margin: auto;
		overflow: hidden;
	}

	.table-title {
		font-size: 28rpx;
		color: #232323;
		font-weight: bold;
		width: 100%;
		background-color: #F6F7FB;
		height: 85rpx;
		line-height: 85rpx;
		padding-left: 30rpx;
		border-bottom: solid 1rpx #CCCCCC;
	}

	.trip {
		background-color: #F6F6FF;
		border-radius: 24rpx;
		width: calc(100% - 50rpx);
		margin: auto;
	}

	.trip-image {
		padding: 0 30rpx 30rpx 30rpx;
		display: flex;
		justify-content: space-between;

		image {
			width: calc((100% / 2) - 10rpx);
			height: 160rpx;
			margin-right: 10rpx;
		}
	}

	.trip-title {
		padding: 0rpx 0 17rpx 0;
	}

	.maxCategory {
		display: flex;
		align-items: center;
	}

	.tab_text {
		position: absolute;
		bottom: 0;
		z-index: 1;
		color: #FFFFFF;
		left: 29rpx;
		top: 50rpx;
	}

	.tab_image {
		width: 250rpx;
		height: 380rpx;
	}

	.second-tab-swiper {}

	.tab_box {
		display: flex;
		background: linear-gradient(0deg, #F3FAFF 0%, #BFE5FF 100%);
		border-radius: 24rpx 24rpx 0rpx 0rpx;
		padding: 20rpx 30rpx 30rpx 30rpx;
		justify-content: space-between;
		text-align: center;
	}

	.scroll_tab {
		width: 100%;
	}

	.scroll_tab {
		width: 100%;
	}

	.date-view {
		border-radius: 15rpx;
		width: 200rpx;
		background-color: #F7F7F7;
		overflow: hidden;
		margin-right: 20rpx;

		.ym {
			background-color: #D9D9D9;
			line-height: 40rpx;
		}
	}

	.date-view_ {
		border-radius: 15rpx;
		width: 200rpx;
		background-color: #DFF2FF;
		overflow: hidden;
		margin-right: 20rpx;
		border: solid 1rpx #4CB6FF;

		.ym {
			background-color: #8ACFFF;
			line-height: 40rpx;
		}
	}

	.date-box {
		margin: 19rpx 0;
		background-color: #FFFFFF;
		padding: 0 20rpx 20rpx 20rpx;
	}

	.date-box_ {
		// margin: 19rpx 0;
		background-color: #FFFFFF;
		padding: 15rpx 20rpx;
	}

	.phone-box {
		width: calc(100% - 40rpx);
		margin: auto;
		margin: 19rpx 0;
		background-color: #FFFFFF;
		padding: 20rpx 20rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.dzbtn {
		background: linear-gradient(90deg, #4EE3D6 0%, #00C0FA 100%);
		width: 95rpx;
		height: 39rpx;
		color: #FFFFFF;
		border-radius: 20rpx;
		font-size: 22rpx;
		line-height: 39rpx;
		padding-left: 11rpx;
		display: flex;
		align-items: center;
	}

	.tag_ {
		border-radius: 20rpx;
		background-color: #FFEEEC;
		color: #F9284A;
		font-size: 22rpx;
		width: max-content;
		height: 40rpx;
		line-height: 40rpx;
		padding: 0 16rpx;
	}

	.activity-box {
		border-radius: 30rpx 30rpx 0rpx 0rpx;
		background: #FFFFFF;
		width: 100%;
		margin-top: -7%;
		position: relative;
	}

	.price {
		color: #FF3333;
		font-size: 50rpx;
	}

	.activity-price {
		padding: 10rpx 30rpx 15rpx 30rpx;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.activity-title {
		font-size: 34rpx;
		color: #333333;
		font-weight: 600;
		width: calc(100% - 60rpx);
		margin: auto;
		padding-bottom: 20rpx;
	}

	.box {
		width: calc(100% - 60rpx);
		margin: 30rpx auto;
	}

	.u-navbar {
		position: absolute;
		top: 0;
		left: 0;
		width: 100%;
		// z-index: 0;
		/* 确保 navbar 在下层 */
	}

	// :deep().u-navbar__content {
	// 	background-color: transparent !important;
	// }

	.image-wrapper {
		// position: relative;
		// display: inline-block;
	}

	.image-item {
		width: 50rpx;
		height: 50rpx;
		border-radius: 50%;
	}

	// .image-item:nth-child(n + 2) {
	// 	transform: translateX(-50%);
	// }

	// :deep().u-tabs__wrapper__nav__line {
	// 	background-color: transparent !important;
	// }
</style>