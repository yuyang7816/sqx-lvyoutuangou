<template>
	<view class="">
		<view class="city-serach">
			<up-search placeholder="输入地址名称" v-model="shortName" shape="square" @search="searchaa" @clear="clearInput"
				:showAction="false"></up-search>
		</view>
		<view class="margin-tb-xl f28 c33 margin-left-xl" v-if="searchInfo.shortName" @click="selCityInfo(searchInfo)">
			{{searchInfo.shortName}}
		</view>
		<up-index-list :index-list="indexList" v-if="!searchInfo.shortName">
			<template v-for="(item, index) in groupedItems">
				<up-index-item>
					<up-index-anchor :text="indexList[index]"></up-index-anchor>
					<view class="list-cell" v-for="(cell, index) in item" @click="selCityInfo(cell)">
						{{type == 1?cell.shortName:cell.countryName}}&nbsp;&nbsp;<text v-if="type == 2">{{cell.englishName}}</text>
					</view>
				</up-index-item>
			</template>
		</up-index-list>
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
		onReady,
		onPageScroll
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();

	// 创建响应式数据  
	const indexList = reactive([]);
	const itemArr = reactive([]);
	const shortName = ref(''); //顶部搜索绑定值
	const groupedItems = reactive([]);
	// 搜索出来的城市信息
	const searchInfo = reactive({});
	// 国内1 国外2
	const type = ref(1);


	// 选择城市
	const selCityInfo = (cell) => {
		if (cell.shortName != '未搜索到该城市') {
			// cell
			uni.$emit('cityInfo', {
				...cell,
				pageText: pageText.value
			});
			uni.navigateBack()
		}
	};
	// 搜索
	const searchaa = (e) => {
		if (e) {
			proxy.$http.postT('/app/chinaArea/city', {
				shortName: e
			}).then(res => {
				if (res.code == 0) {
					if (res.data.length > 0) {
						Object.assign(searchInfo, res.data[0])
					} else {
						searchInfo.shortName = '未搜索到该城市'
					}
					console.log(searchInfo, "searchInfo")
				} else {
					uni.showToast({
						title: url.msg,
						icon: 'none',
						duration: 2000
					})
				}
			})
		} else {
			searchInfo.shortName = ''
		}
	};
	// 清除搜索框
	const clearInput = () => {
		searchInfo.shortName = ''
	};
	// 按照首字母整合数据
	// const groupByPinyinInitial = () => {
	// 	const map = {};
	// 	if (type.value == 1) {
	// 		itemArr.forEach(item => {
	// 			const firstLetter = item.pinyin.charAt(0).toUpperCase(); // 获取首字母并大写
	// 			if (!map[firstLetter]) {
	// 				map[firstLetter] = [];
	// 			}
	// 			map[firstLetter].push(item);
	// 		});
	// 	} else {
	// 		itemArr.forEach(item => {
	// 			const firstLetter = item.englishName.charAt(0).toUpperCase(); // 获取首字母并大写
	// 			if (!map[firstLetter]) {
	// 				map[firstLetter] = [];
	// 			}
	// 			map[firstLetter].push(item);
	// 		});
	// 	}
	// 	// 排序字母 A-Z
	// 	const sortedKeys = Object.keys(map).sort();
	// 	// 更新索引数组
	// 	indexList.splice(0, indexList.length, ...sortedKeys)
	// 	// 更新分组数据
	// 	groupedItems.splice(0, groupedItems.length, ...sortedKeys.map(key => map[key]))
	// };


	const groupByPinyinInitial = () => {
		const map = {};

		// 1. 遍历数据，按首字母分组
		itemArr.forEach(item => {
			// 根据 type 选择字段
			const text = type.value == 1 ? item.pinyin : item.englishName;
			const firstLetter = text?.charAt(0).toUpperCase(); // 安全取首字母

			// 过滤非法首字母（非字母）
			if (!firstLetter || !/[A-Z]/.test(firstLetter)) {
				// 可以归入 "#" 或其他类别
				const key = '#';
				if (!map[key]) map[key] = [];
				map[key].push(item);
				return;
			}

			if (!map[firstLetter]) {
				map[firstLetter] = [];
			}
			map[firstLetter].push(item);
		});

		// 2. 对每个分组内的数据按名称排序（拼音或英文）
		Object.keys(map).forEach(key => {
			map[key].sort((a, b) => {
				const nameA = (type.value == 1 ? a.pinyin : a.englishName).toUpperCase();
				const nameB = (type.value == 1 ? b.pinyin : b.englishName).toUpperCase();
				return nameA.localeCompare(nameB);
			});
		});

		// 3. 获取所有实际存在的字母键并排序
		const sortedKeys = Object.keys(map).sort();

		// 4. 更新索引列表（可选：使用完整 A-Z）
		const fullAlphabet = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'.split('');
		// indexList.splice(0, indexList.length, ...fullAlphabet);
		indexList.splice(0, indexList.length, ...sortedKeys);

		// 5. 更新分组数据（按 sortedKeys 顺序）
		groupedItems.splice(0, groupedItems.length, ...sortedKeys.map(key => map[key]));
		console.log(groupedItems, "groupedItems")
	};

	// 获取城市国内
	const getCitys = () => {
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postT('/app/chinaArea/city', {
			shortName: shortName.value
		}).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				itemArr.splice(0, itemArr.length, ...res.data)
				groupByPinyinInitial()
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}
	// 获取国外城市 
	const countryArea = () => {
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/countryArea/list', {
			countryName: shortName.value
		}).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				itemArr.splice(0, itemArr.length, ...res.data)
				groupByPinyinInitial()
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const pageText = ref('');
	onLoad(option => {
		type.value = option.type
		if (type.value == 1) {
			getCitys()
		} else {
			countryArea()
		}
		if (option.pageText) {
			pageText.value = option.pageText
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

	.city-serach {
		margin: 30rpx auto;
		width: calc(100% - 60rpx);
	}

	.list-cell {
		display: flex;
		box-sizing: border-box;
		width: 100%;
		padding: 10px 24rpx;
		overflow: hidden;
		color: #323233;
		font-size: 14px;
		line-height: 24px;
		background-color: #fff;
	}
</style>