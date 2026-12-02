<template>
	<view class="">
		<view class="content">
			<view class="flex justify-between align-center fbbox" @click="addTime"
				v-if="!travelTimePeriodInfo.startTime&&!travelTimePeriodInfo.endTime">
				<view class="f28">添加旅游时间</view>

				<view class="flex">
					<view class="f28 input" style="color: gray;" @click="showDateFun('开始')">选择开始时间</view>
					<view class="f28 input" style="color: gray;">&nbsp;-&nbsp;</view>
					<view class="f28 input" style="color: gray;" @click="showDateFun('结束')">选择结束时间</view>
				</view>

			</view>
			<view class="flex align-center justify-start fbbox" @click="addTime" v-else>
				<view class="f28 input" style=" font-weight: 500;"
					:style="{color:travelTimePeriodInfo.startTime?'#000000':'gray'}" @click="showDateFun('开始')">
					{{travelTimePeriodInfo.startTime?travelTimePeriodInfo.startTime.slice(5,16).replace(/-/g, '.'):'选择开始时间'}}
				</view>
				<view class="f28 input" style="color: #000000; font-weight: 500;">&nbsp;- &nbsp;</view>
				<view class="f28 input" style=" font-weight: 500;" @click="showDateFun('结束')"
					:style="{color:travelTimePeriodInfo.endTime?'#000000':'gray'}">
					{{travelTimePeriodInfo.endTime?travelTimePeriodInfo.endTime.slice(5,16).replace(/-/g, '.'):'选择结束时间'}}
				</view>
			</view>
			<view class="flex justify-between align-center fbbox" @click="addDate()"
				v-if="(dateQjContList.length != travelTimePeriodInfo.daysNumber)&&travelTimePeriodInfo.daysNumber > 0">
				<view class="f28 input" style="color: #000000; font-weight: 500;">
					添加行程</view>
				<image src="/static/image/index/xial.png" mode="" style="width: 32rpx;height: 32rpx;">
				</image>
			</view>
			<view class="" v-if="(dateQjContList.length === 0||isShowTk==true)&&dateQjContIndex == null">
				<up-transition :show="travelJourneyInfo.tipsShow" mode="fade-up">
					<view class="trip" style="width:100%;margin: auto;margin: 20rpx 0;">
						<view class="padding">
							<view class=" flex align-center justify-between" style="padding-bottom: 18rpx;">
								<view class="f28 c33 text-bold trip-title" style="padding: 0;">添加行程</view>
								<image src="/static/image/index/up.png" mode="" style="width: 32rpx;height: 32rpx;"
									@click="closeContInfo()">
								</image>
							</view>
							<input type="text" placeholder="例如：第1天/武汉-孔明" class="f28 inputxc" v-model="travelJourneyInfo.journey" />
							<view class="margin-top-sm">
								<scroll-view class="scroll-view_H" scroll-x="true">
									<image src="/static/image/mdd/addphone.png" mode=""
										style="width: 150rpx;height: 150rpx;margin-right: 10rpx;"
										v-if="travelJourneyInfo.scenicSpotImg.length <= 8"
										@click="upImg('行程',travelJourneyInfo.scenicSpotImg)">
									</image>
									<view v-for="(image,imgIndex) in travelJourneyInfo.scenicSpotImg"
										style="	position: relative;display: inline-block;padding-top: 20rpx;">
										<image :src="image" mode="aspectFill"
											style="width: 150rpx;height: 150rpx;margin-right: 20rpx;border-radius: 12rpx;">
										</image>
										<view style="z-index: 9;position: absolute;top: 8rpx;right: 15rpx;"
											@click="delImg(travelJourneyInfo.scenicSpotImg,index)">
											<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
										</view>
									</view>

								</scroll-view>

							</view>
						</view>
						<view class="padding" style="padding-top: 0;">
							<view class="f28 c33 text-bold trip-title">添加行程景点</view>
							<input type="text" placeholder="例如：后头山-乌拉姆山..." class="f28 inputxc"
								v-model="travelJourneyInfo.scenicSpot" />
						</view>
						<view class="padding" style="padding: 0 30rpx;">
							<view class="f28 c33 text-bold trip-title">添加具体行程</view>
						</view>
						<view class="" style="padding: 0 30rpx 30rpx 30rpx;margin-top: 20rpx;">
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/tips.png" mode=""
									style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">上午</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;margin-left: 8rpx;height: 380rpx;"></view>
								<view class="margin-top-sm tipsCont" ref="tipsCont">
									<up-textarea placeholder="请输入详细的行程内容" border="none" autoHeight :maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"
										v-model="travelJourneyInfo.forenoon"></up-textarea>
									<scroll-view class="scroll-view_H" scroll-x="true">
										<view class="flex">
											<view class="addimage" style="margin-right: 10rpx;"
												v-if="travelJourneyInfo.forenoonImg.length <= 8"
												@click="upImg('上午',travelJourneyInfo.forenoonImg)">
												<image src="/static/image/my/addimage.png" mode=""
													style="width: 54rpx;height: 47rpx;margin-top: 40rpx;"></image>
												<view class="f20">添加图片</view>
											</view>
											<view style="width: calc(100% - 170rpx);display: flex;">
												<view v-for="(item,index) in travelJourneyInfo.forenoonImg"
													style="	position: relative;padding-top: 20rpx;margin-right: 10rpx;" class="trip-image">
													<image :src="item" mode="aspectFill" class="trip-image" style="margin-right: 10rpx;">
													</image>
													<view style="z-index: 9;position: absolute;top: 8rpx;right: -10rpx;"
														@click="delImg(travelJourneyInfo.forenoonImg,index)">
														<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
													</view>
												</view>
											</view>
										</view>
									</scroll-view>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/tips.png" mode=""
									style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">下午</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;height: 380rpx;margin-left: 8rpx;"></view>
								<view class="margin-top-sm tipsCont" style="height: max-content;" ref="tipsCont">
									<up-textarea placeholder="请输入详细的行程内容" border="none" autoHeight :maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"
										v-model="travelJourneyInfo.afternoon"></up-textarea>
									<scroll-view class="scroll-view_H" scroll-x="true">
										<view class="flex">
											<view class="addimage" style="margin-right: 10rpx;display: inline-block;"
												v-if="travelJourneyInfo.afternoonImg.length <= 8"
												@click="upImg('下午',travelJourneyInfo.afternoonImg)">
												<image src="/static/image/my/addimage.png" mode=""
													style="width: 54rpx;height: 47rpx;margin-top: 40rpx;"></image>
												<view class="f20">添加图片</view>
											</view>
											<view style="width: calc(100% - 170rpx);display: flex;">
												<view v-for="(item,index) in travelJourneyInfo.afternoonImg"
													style="	position: relative;padding-top: 20rpx;margin-right: 10rpx;" class="trip-image">
													<image :src="item" mode="aspectFill" class="trip-image" style="margin-right: 10rpx;">
													</image>
													<view style="z-index: 9;position: absolute;top: 8rpx;right: -10rpx;"
														@click="delImg(travelJourneyInfo.afternoonImg,index)">
														<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
													</view>
												</view>
											</view>
										</view>
									</scroll-view>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/tips.png" mode=""
									style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">Tips</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;height: 230rpx;margin-left: 8rpx;"></view>
								<view class="margin-top-sm tipsCont" style="height: max-content;">
									<up-textarea v-model="travelJourneyInfo.tips" placeholder="请输入需要补充说明的内容" border="none" autoHeight
										:maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"></up-textarea>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/cy.png" mode="" style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">餐饮</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;height: 230rpx;margin-left: 8rpx;"></view>
								<view class="margin-top-sm tipsCont" style="height: max-content;">
									<up-textarea v-model="travelJourneyInfo.repast" placeholder="请输入餐饮安排的详细内容" border="none" autoHeight
										:maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"></up-textarea>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/zs.png" mode="" style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">住宿</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;height: 230rpx;margin-left: 8rpx;"></view>
								<view class="margin-top-sm tipsCont" style="height: max-content;">
									<up-textarea v-model="travelJourneyInfo.hotel" placeholder="请输入住宿的详细内容" border="none" autoHeight
										:maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"></up-textarea>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/jt.png" mode="" style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">交通</view>
							</view>
							<view class="flex align-center">
								<view class="margin-top-sm tipsCont" style="height: max-content;margin-left: 30rpx;">
									<up-textarea v-model="travelJourneyInfo.transportation" placeholder="请输入交通的详情内容" border="none"
										autoHeight :maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"></up-textarea>
								</view>
							</view>
							<view style="border: 1rpx solid #E6E6E6;margin-top: 50rpx;width: 100%;"></view>
							<view class="saveBtn" @click="saveItem()">保存</view>
						</view>
					</view>
				</up-transition>
			</view>
			<view class="" v-for="item,index in dateQjContList">
				<view class="fbbox" v-if="dateQjContIndex != index">
					<view class="flex align-center justify-between" style="width: 100%;">
						<view class="text-bold text-cut" style="width: 90%;">{{item.journey||''}}</view>
						<image src="/static/image/index/xial.png" mode="" style="width: 32rpx;height: 32rpx;"
							@click="openContInfo(item,index)">
						</image>
					</view>
					<view class="f26 c99 padding-top-xs">{{item.scenicSpot||''}}</view>
					<view class="margin-top-sm">
						<scroll-view class="scroll-view_H" scroll-x="true">
							<image :src="image" mode="aspectFill" class="trip-image margin-right-xs"
								v-for="(image,imgIndex) in item.scenicSpotImg">
							</image>
						</scroll-view>
					</view>
					<view class="BtnFooter" @click="delJourney(item,index)">删除</view>
				</view>

				<up-transition :show="travelJourneyInfo.tipsShow" mode="fade-up" v-if="dateQjContIndex == index">
					<view class="trip" style="width:100%;margin: auto;margin: 20rpx 0;">
						<view class="padding">
							<view class=" flex align-center justify-between" style="padding-bottom: 18rpx;">
								<view class="f28 c33 text-bold trip-title" style="padding: 0;">添加行程</view>
								<image src="/static/image/index/up.png" mode="" style="width: 32rpx;height: 32rpx;"
									@click="closeContInfo()">
								</image>
							</view>
							<input type="text" placeholder="例如：第1天/武汉-孔明" class="f28 inputxc" v-model="travelJourneyInfo.journey" />
							<view class="margin-top-sm">
								<scroll-view class="scroll-view_H" scroll-x="true">
									<image src="/static/image/mdd/addphone.png" mode=""
										style="width: 150rpx;height: 150rpx;margin-right: 10rpx;"
										v-if="travelJourneyInfo.scenicSpotImg.length <= 8"
										@click="upImg('行程',travelJourneyInfo.scenicSpotImg)">
									</image>
									<view v-for="(image,imgIndex) in travelJourneyInfo.scenicSpotImg"
										style="	position: relative;display: inline-block;padding-top: 20rpx;">
										<image :src="image" mode="aspectFill"
											style="width: 150rpx;height: 150rpx;margin-right: 20rpx;border-radius: 12rpx;">
										</image>
										<view style="z-index: 9;position: absolute;top: 8rpx;right: 15rpx;"
											@click="delImg(travelJourneyInfo.scenicSpotImg,index)">
											<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
										</view>
									</view>
								</scroll-view>
							</view>
						</view>
						<view class="padding" style="padding-top: 0;">
							<view class="f28 c33 text-bold trip-title">添加行程景点</view>
							<input type="text" placeholder="例如：后头山-乌拉姆山..." class="f28 inputxc"
								v-model="travelJourneyInfo.scenicSpot" />
						</view>
						<view class="padding" style="padding: 0 30rpx;">
							<view class="f28 c33 text-bold trip-title">添加具体行程</view>
						</view>
						<view class="" style="padding: 0 30rpx 30rpx 30rpx;margin-top: 20rpx;">
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/tips.png" mode=""
									style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">上午</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;margin-left: 8rpx;height: 380rpx;"></view>
								<view class="margin-top-sm tipsCont" ref="tipsCont">
									<up-textarea placeholder="请输入详细的行程内容" border="none" autoHeight :maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"
										v-model="travelJourneyInfo.forenoon"></up-textarea>
									<scroll-view class="scroll-view_H" scroll-x="true">
										<view class="flex">
											<view class="addimage" style="margin-right: 10rpx;display: inline-block;"
												v-if="travelJourneyInfo.forenoonImg.length <= 8"
												@click="upImg('上午',travelJourneyInfo.forenoonImg)">
												<image src="/static/image/my/addimage.png" mode=""
													style="width: 54rpx;height: 47rpx;margin-top: 40rpx;"></image>
												<view class="f20">添加图片</view>
											</view>
											<view style="width: calc(100% - 170rpx);display: flex;">
												<view v-for="(item,index) in travelJourneyInfo.forenoonImg"
													style="	position: relative;padding-top: 20rpx;margin-right: 10rpx;" class="trip-image">
													<image :src="item" mode="aspectFill" class="trip-image" style="margin-right: 10rpx;">
													</image>
													<view style="z-index: 9;position: absolute;top: 8rpx;right: -10rpx;"
														@click="delImg(travelJourneyInfo.forenoonImg,index)">
														<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
													</view>
												</view>
											</view>
										</view>
									</scroll-view>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/tips.png" mode=""
									style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">下午</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;height: 380rpx;margin-left: 8rpx;"></view>
								<view class="margin-top-sm tipsCont" style="height: max-content;" ref="tipsCont">
									<up-textarea placeholder="请输入详细的行程内容" border="none" autoHeight :maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"
										v-model="travelJourneyInfo.afternoon"></up-textarea>
									<scroll-view class="scroll-view_H" scroll-x="true">
										<view class="flex">
											<view class="addimage" style="margin-right: 10rpx;display: inline-block;"
												v-if="travelJourneyInfo.afternoonImg.length <= 8"
												@click="upImg('下午',travelJourneyInfo.afternoonImg)">
												<image src="/static/image/my/addimage.png" mode=""
													style="width: 54rpx;height: 47rpx;margin-top: 40rpx;"></image>
												<view class="f20">添加图片</view>
											</view>
											<view style="width: calc(100% - 170rpx);display: flex;">
												<view v-for="(item,index) in travelJourneyInfo.afternoonImg"
													style="	position: relative;padding-top: 20rpx;margin-right: 10rpx;" class="trip-image">
													<image :src="item" mode="aspectFill" class="trip-image" style="margin-right: 10rpx;">
													</image>
													<view style="z-index: 9;position: absolute;top: 8rpx;right: -10rpx;"
														@click="delImg(travelJourneyInfo.afternoonImg,index)">
														<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
													</view>
												</view>
											</view>
										</view>
									</scroll-view>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/tips.png" mode=""
									style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">Tips</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;height: 230rpx;margin-left: 8rpx;"></view>
								<view class="margin-top-sm tipsCont" style="height: max-content;">
									<up-textarea v-model="travelJourneyInfo.tips" placeholder="请输入需要补充说明的内容" border="none" autoHeight
										:maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"></up-textarea>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/cy.png" mode="" style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">餐饮</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;height: 230rpx;margin-left: 8rpx;"></view>
								<view class="margin-top-sm tipsCont" style="height: max-content;">
									<up-textarea v-model="travelJourneyInfo.repast" placeholder="请输入餐饮安排的详细内容" border="none" autoHeight
										:maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"></up-textarea>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/zs.png" mode="" style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">住宿</view>
							</view>
							<view class="flex align-center">
								<view style="border: 1rpx solid #E6E6E6;margin-right: 20rpx;height: 230rpx;margin-left: 8rpx;"></view>
								<view class="margin-top-sm tipsCont" style="height: max-content;">
									<up-textarea v-model="travelJourneyInfo.hotel" placeholder="请输入住宿的详细内容" border="none" autoHeight
										:maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"></up-textarea>
								</view>
							</view>
							<view class="flex align-center" style="margin-top: 20rpx;">
								<image src="/static/image/index/jt.png" mode="" style="width: 24rpx;height: 24rpx;margin-right: 10rpx;">
								</image>
								<view class="f28 text-bold">交通</view>
							</view>
							<view class="flex align-center">
								<view class="margin-top-sm tipsCont" style="height: max-content;margin-left: 30rpx;">
									<up-textarea v-model="travelJourneyInfo.transportation" placeholder="请输入交通的详情内容" border="none"
										autoHeight :maxlength="-1"
										style="margin-left: -10rpx;width:calc(100% - 30rpx);background: #F2F2F2;"></up-textarea>
								</view>
							</view>
							<view style="border: 1rpx solid #E6E6E6;margin-top: 50rpx;width: 100%;"></view>
							<view class="saveBtn" @click="saveItem()">保存</view>
						</view>
					</view>
				</up-transition>
			</view>
			<!-- 结束 -->






		</view>
		<view class="cjBtn" @click="goNext">确认</view>
		<!-- <up-calendar :show="showDate" @close="dateclose" mode="range" @confirm="confirm" :minDate="minDate"></up-calendar> -->
		<up-datetime-picker :show="showDate" :title="'选择'+typeTitle+'时间'" v-model="value1" mode="datetime"
			@cancel="showDate = false" @confirm="confirm" :minDate="minDate"></up-datetime-picker>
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
	import index from '../../uni_modules/uview-plus';
	const travelTimePeriodInfo = reactive({
		startTime: '',
		endTime: ''
	});
	// 添加团游每天内容
	const travelJourneyInfo = reactive({
		tipsShow: false,
		scenicSpotImg: [],
		scenicSpot: '',
		forenoon: '',
		forenoonImg: '',
		afternoon: '',
		afternoonImg: '',
		tips: '',
		repast: '',
		hotel: '',
		transportation: ''
	});
	const typeTitle = ref('开始')
	// 选择时间
	const showDateFun = (type) => {
		if (type == '开始') {
			typeTitle.value = '开始'
		} else {
			typeTitle.value = '结束'
		}
	};

	const delImg = (detailImg, index, type) => {
		detailImg.splice(index, 1)
	};

	const value1 = ref(Date.now());
	const getInfo = () => {
		let data = {
			baseInfoId: baseInfoId.value
		};
		uni.showLoading({
			title: '加载中...'
		});
		proxy.$http.get('/app/baseInfo/info', data).then(res => {
			uni.hideLoading();
			if (res.code == 0) {
				let dateList = [];
				res.data.travelTimePeriodVoList.forEach(item => {
					item.travelTimePeriodList.forEach(option => {
						if (timePeriodId.value == option.id) {
							dateQjContList.splice(0, dateQjContList.length, ...option.travelJourneyList);

							dateList = getDatesInRange(option.startTime, option.endTime);
							const grouped = groupByStartMonthForDisplay(option.startTime, option.endTime, dateList);

							if (grouped.length > 0) {
								Object.assign(travelTimePeriodInfo, grouped[0]);
							}
						}
					});
				});

				// 处理图片
				dateQjContList.forEach(item => {
					item.afternoonImg = (item.afternoonImg || '').split(',').filter(s => s);
					item.forenoonImg = (item.forenoonImg || '').split(',').filter(s => s);
					item.scenicSpotImg = (item.scenicSpotImg || '').split(',').filter(s => s);
				});

				travelTimePeriodInfo.daysNumber = travelTimePeriodInfo.daysList?.length || 0;
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				});
			}
		});
	};

	const groupByStartMonthForDisplay = (startTimeStr, endTimeStr, naturalDaysArray) => {
		const start = new Date(startTimeStr);
		const end = new Date(endTimeStr);
		if (isNaN(start) || isNaN(end) || !Array.isArray(naturalDaysArray)) {
			return [];
		}
		const daysOfWeek = ['周日', '周一', '周二', '周三', '周四', '周五', '周六'];
		return [{
			month: start.getMonth() + 1,
			startTime: startTimeStr,
			startText: daysOfWeek[start.getDay()],
			endTime: endTimeStr,
			endText: daysOfWeek[end.getDay()],
			daysList: naturalDaysArray, // 存自然日数组
		}];
	};

	const getDatesInRange = (startStr, endStr) => {
		const start = new Date(startStr.split(' ')[0]); // 只取日期部分 'YYYY-MM-DD'
		const end = new Date(endStr.split(' ')[0]);
		const dates = [];

		if (isNaN(start) || isNaN(end)) return [];

		for (let d = new Date(start); d <= end; d.setDate(d.getDate() + 1)) {
			dates.push(
				`${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
			);
		}
		return dates;
	};

	// 删除单个行程
	const delJourney = (item) => {
		console.log(item, "itemitem")
		uni.showModal({
			title: '提示',
			content: '确认删除当前行程吗？',
			success: function(res) {
				if (res.confirm) {
					if (baseInfoId.value) {
						let data = {
							id: item.id
						}
						uni.showLoading({
							title: '删除中...'
						})
						proxy.$http.get('/app/journey/delete?id=1', data).then(res => {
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
					} else {
						dateQjContList.splice(index, 1)
					}

				}
			}
		})
	};

	const minDate = ref('');
	const getDate = () => {
		const timestamp = new Date().getTime(); // 毫秒时间戳
		minDate.value = timestamp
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
		qrCode: ''
	})
	// 团游日期区间
	const tyDateInfo = reactive({});


	// 展示所选指定团游
	const dateQjContIndex = ref(null);
	const openContInfo = (item, index) => {
		Object.assign(travelJourneyInfo, item)
		item.tipsShow = true
		travelJourneyInfo.tipsShow = true
		dateQjContIndex.value = index
		console.log(travelJourneyInfo, "travelJourneyInfo")
	};
	// 关闭展示内容
	const closeContInfo = (item) => {
		Object.keys(travelJourneyInfo).forEach(key => {
			delete travelJourneyInfo[key]
		})
		dateQjContIndex.value = null
		console.log(travelJourneyInfo, "travelJourneyInfo")
	};

	// 行程时间和具体行程内容
	const allTimeAndXcListMsg = reactive({});
	const goNext = () => {
		if (!travelTimePeriodInfo.startTime || !travelTimePeriodInfo.endTime) {
			uni.showToast({
				title: "请添加旅游时间",
				icon: 'none',
				duration: 2000
			})
			return
		}
		console.log(travelTimePeriodInfo.daysNumber, "dateQjContListdateQjContList")
		if (dateQjContList.length != travelTimePeriodInfo.daysNumber || dateQjContList.length == 0) {
			uni.showToast({
				title: "当前时间段天数和行程不符，请检查",
				icon: 'none',
				duration: 2000
			})
			return
		}
		travelTimePeriodInfo.startTime = travelTimePeriodInfo.startTime
		travelTimePeriodInfo.endTime = travelTimePeriodInfo.endTime
		Object.assign(allTimeAndXcListMsg, {
			travelTimePeriodInfo: travelTimePeriodInfo,
			dateQjContList: dateQjContList
		})
		uni.setStorageSync('allTimeAndXcListMsg', allTimeAndXcListMsg)
		uni.removeStorageSync('allDateList')
		uni.navigateBack()
	};
	// 判断数组对象中的字段是否有值
	const allFieldsHaveValues = (array) => {
		// 遍历数组中的每个对象
		for (let obj of array) {
			for (let key in obj) {
				if (!obj[key] && typeof obj[key] !== 'boolean') {
					return false;
				}
				if (typeof obj[key] === 'object' && obj[key] !== null) {
					if (Array.isArray(obj[key])) {
						if (!obj[key].every(item => item)) {
							return false;
						}
					} else {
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
	const timePeriodId = ref('');
	const travelTimePeriodList = reactive([]);
	// 保存团游行程
	const saveItem = (detail, index) => {
		console.log(showDateContInfo, 'showDateContInfo')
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

		if (baseInfoId.value) {
			uni.showLoading({
				title: '提交中...',
				icon: 'none'
			})
			let dataInfo = travelJourneyInfo;
			delete dataInfo.flag
			delete dataInfo.tipsShow
			dataInfo.afternoonImg = dataInfo.afternoonImg.toString()
			dataInfo.scenicSpotImg = dataInfo.scenicSpotImg.toString()
			dataInfo.forenoonImg = dataInfo.forenoonImg.toString()
			let url = ''
			console.log(dataInfo, "dataInfodataInfo")
			if (dateQjContList.length == travelTimePeriodInfo.daysNumber) {
				if (addTimeType.value == 'update') {
					dataInfo.baseInfoId = baseInfoId.value
					dataInfo.timePeriodId = timePeriodId.value
					url = '/app/journey/update'
				}
			} else {
				if (dateQjContList.length != travelTimePeriodInfo.daysNumber || addTimeType.value == 'add') {
					dataInfo.baseInfoId = baseInfoId.value
					dataInfo.timePeriodId = timePeriodId.value
					url = '/app/journey/save'
				}
			}

			proxy.$http.postJson(url, dataInfo).then(res => {
				if (res.code == 0) {
					uni.showToast({
						title: '提交成功',
						icon: 'none'
					})
					if (baseInfoId.value) {
						setTimeout(() => {
							getInfo()
						}, 1000)
					} else {
						dateQjContList.push(travelJourneyInfo)
					}
					isShowTk.value = false
				} else {
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
		} else { // return
			// debugger
			let listObj = dateQjContList;
			const newItem = {}
			// debugger
			// 判断数组中是否有相同的flag
			let isFlagFound = dateQjContList.some(element => element
				.flag === travelJourneyInfo.flag);;
			if (isFlagFound == true) {
				// 有相同的flag找到并替换
				for (let i = 0; i < dateQjContList.length; i++) {
					if (dateQjContList[i].flag === travelJourneyInfo.flag) {
						dateQjContList.splice(i, 1, travelJourneyInfo);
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
				dateQjContList.push(newItem);
			}
			travelTimePeriodList.map(item => {
				if (item.endTime == showDateContInfo.endTime && item.startTime == showDateContInfo.startTime) {
					item.travelJourneyList.push(newItem)
				}
			})
			travelJourneyInfo.tipsShow = false
			Object.assign(travelJourneyInfo, {})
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
	//团游日期区间
	const selMonth = ref('');

	const confirm = (e) => {
		const timestamp = e.value;
		// 转换时间格式
		const selectedDateTimeStr = timestampToDateTimeStr(timestamp); // '2025-12-26 14:30'
		const selectedDateStr = timestampToDateStr(timestamp); // '2025-12-26'

		showDate.value = false;
		const existingEndTimeStr = travelTimePeriodInfo.endTime; // 可能为 undefined

		if (typeTitle.value === '开始') {
			// 不能小于等于当前时间
			if (timestamp <= Date.now()) {
				uni.showToast({
					title: '旅游开始时间必须大于当前时间',
					icon: 'none'
				});
				return;
			}

			// 如果已有结束时间，新开始时间必须 < 结束时间
			if (existingEndTimeStr) {
				const newStart = new Date(selectedDateTimeStr);
				const existingEnd = new Date(existingEndTimeStr);
				if (newStart >= existingEnd) {
					uni.showToast({
						title: '开始时间必须早于已选的结束时间',
						icon: 'none'
					});
					return;
				}
			}

			// 只传入开始时间（因为结束还没选）
			const timePointsForStart = [selectedDateTimeStr];
			if (selDateIsHas(timePointsForStart, allDateList)) {
				uni.showToast({
					title: '所选开始时间与已有行程冲突，请重新选择',
					icon: 'none'
				});
				return;
			}
			travelTimePeriodInfo.startTime = selectedDateTimeStr;
			return;
		}

		//结束判断
		if (typeTitle.value === '结束') {
			const startTimeStr = travelTimePeriodInfo.startTime;
			if (!startTimeStr) {
				uni.showToast({
					title: '请先选择开始时间',
					icon: 'none'
				});
				return;
			}

			const startDateObj = new Date(startTimeStr);
			const endDateObj = new Date(selectedDateTimeStr);

			if (endDateObj <= startDateObj) {
				uni.showToast({
					title: '结束时间必须晚于开始时间',
					icon: 'none'
				});
				return;
			}

			// 检查开始和结束两个时间点
			const timePoints = [startTimeStr, selectedDateTimeStr];
			if (selDateIsHas(timePoints, allDateList)) {
				uni.showToast({
					title: '所选时间与已有行程冲突，请重新选择',
					icon: 'none'
				});
				return;
			}


			const naturalDays = getDatesInRange(startTimeStr, selectedDateTimeStr);
			const grouped = groupByStartMonthForDisplay(startTimeStr, selectedDateTimeStr, naturalDays);
			const displayItem = grouped[0];

			// 完整的时间段信息
			Object.assign(travelTimePeriodInfo, {
				startTime: startTimeStr,
				endTime: selectedDateTimeStr,
				daysNumber: naturalDays.length,
				tyDate: [displayItem]
			});

			console.log(travelTimePeriodInfo, "travelTimePeriodInfo");

			// 如果有 baseInfoId，准备提交
			if (baseInfoId.value) {
				const submitData = {
					baseInfoId: baseInfoId.value,
					startTime: travelTimePeriodInfo.startTime,
					endTime: travelTimePeriodInfo.endTime,
					status: 1
				};

				let url = '/app/timePeriod/save';
				if (timePeriodId.value && addTimeType.value === 'update') {
					url = '/app/timePeriod/update';
					submitData.id = timePeriodId.value;
					uni.showModal({
						title: '提示',
						content: '确认修改行程日期吗?',
						success: (res) => {
							if (res.confirm) {
								doSubmit(url, submitData, addTimeType.value);
							}
						}
					});
				} else {
					doSubmit(url, submitData, addTimeType.value);
				}
			}
		}
	};

	// 提交
	const doSubmit = (url, data, type) => {
		proxy.$http.postJson(url, data).then(ret => {
			if (ret.code === 0) {
				if (data.id) {
					// 修改成功
					selMonth.value = '';
					getInfo();
				} else {
					// 新增成功
					timePeriodId.value = ret.data.id;
				}
			} else {
				uni.showToast({
					title: ret.msg,
					icon: 'none',
					duration: 3000
				});
			}
		});
	};


	// 时间戳 → YYYY-MM-DD HH:mm（本地）
	const timestampToDateTimeStr = (ts) => {
		const d = new Date(ts);
		if (isNaN(d)) return '';
		return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')} ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')}:00`;
	};

	// 时间戳 → YYYY-MM-DD（仅日期，用于天数计算）
	const timestampToDateStr = (ts) => {
		const d = new Date(ts);
		if (isNaN(d)) return '';
		return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`;
	};

	const selDateIsHas = (timePoints, allDateList) => {
		if (!Array.isArray(timePoints) || timePoints.length === 0 || !Array.isArray(allDateList)) {
			return false;
		}
		const targetTime = timePoints[0];
		for (const item of allDateList) {
			// 确保 item.startTime 存在且是字符串
			if (typeof item?.startTime === 'string' && item.startTime === targetTime) {
				return true;
			}
		}
		return false;
	};

	// 修改已选团游日期
	const showDateContInfo = reactive({}); //点击修改的日期内容
	const dateQjContList = reactive([]);
	const isShowTk = ref(false);
	const addDate = () => {
		if (!travelTimePeriodInfo.startTime || !travelTimePeriodInfo.endTime) {
			uni.showToast({
				title: "请选择旅游时间",
				icon: 'none',
				duration: 2000
			})
			return
		}
		if (dateQjContList.length >= travelTimePeriodInfo.daysNumber) {
			uni.showToast({
				title: "当前时间段行程已添加完成",
				icon: 'none',
				duration: 2000
			})
			return
		}
		console.log(travelTimePeriodInfo, "dddddddddd")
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
		// addXcIndex.value = index
		isShowTk.value = true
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
	const addTimeType = ref('');
	onLoad(option => {
		console.log('2222222222222', )
		if (option.baseInfoId) {
			baseInfoId.value = option.baseInfoId
			getInfo()
		}
		if (option.type) {
			addTimeType.value = option.type
		}
		if (option.timePeriodId) {
			timePeriodId.value = option.timePeriodId
		}
	});
	const allDateList = reactive([]);
	const timeFlag = ref('');
	onShow(() => {
		if (uni.getStorageSync('allTimeAndXcListMsgUpdate')) {
			let allTimeAndXcListMsg = uni.getStorageSync('allTimeAndXcListMsgUpdate')
			Object.assign(travelTimePeriodInfo, allTimeAndXcListMsg.tyDate[0])
			travelTimePeriodInfo.daysNumber = allTimeAndXcListMsg.daysNumber
			travelTimePeriodInfo.isUpdateIndex = allTimeAndXcListMsg.isUpdateIndex
			travelTimePeriodInfo.isUpdate = allTimeAndXcListMsg.isUpdate
			dateQjContList.splice(0, dateQjContList.length, ...allTimeAndXcListMsg.dateQjContList)
			console.log(travelTimePeriodInfo, "travelTimePeriodInfo")
			uni.removeStorageSync('allTimeAndXcListMsgUpdate')
		}
		if (uni.getStorageSync('allDateList')) {
			allDateList.splice(0, allDateList.length, ...uni.getStorageSync('allDateList'))
		}
		getDate()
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
		width: 100rpx;
		height: 55rpx;
		font-size: 24rpx;
		line-height: 55rpx;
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
		margin-top: 20rpx;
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