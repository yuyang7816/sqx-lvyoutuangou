<script setup>
	import {
		getCurrentInstance
	} from 'vue';
	const {
		proxy
	} = getCurrentInstance();
	import {
		onLaunch,
		onShow,
		onHide
	} from '@dcloudio/uni-app';

	onLaunch(() => {
		// #ifdef APP-PLUS
		let clientid = plus.push.getClientInfo().clientid;
		let userId = uni.getStorageSync('userId');
		if (userId) {
			let data = {
				userId: userId,
				clientId: clientid,
			}
			console.log(data,'datadatadata')
			proxy.$http.postJson('/app/user/update', data).then(
				res => {
					console.log(res, "updateClientId")
				});
		}
		//#endif
		//企业微信客服链接
		proxy.$http.get('/app/common/type/320').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefu', res.data.value)
			}
		})
		//企业微信客服appid
		proxy.$http.get('/app/common	/type/321').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuAppId', res.data.value)
			}
		})
		//客服类型  322
		proxy.$http.get('/app/common/type/322').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('SelKeFu', res.data.value)
			}
		})
		//客服电话  323
		proxy.$http.get('/app/common/type/323').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuPhone', res.data.value)
			}
		})
		//客服二维码
		proxy.$http.get('/app/common/type/1').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuImg', res.data.value)
			}
		})
		//客服微信号
		proxy.$http.get('/app/common/type/436').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuWx', res.data.value)
			}
		})
	});
	onShow(() => {
		console.log('onShow')
	});
	onHide(() => {
		console.log('onHide')
	});
</script>

<style lang="scss">
	/*每个页面公共css */
	//uview-plus公共样式
	@import "@/uni_modules/uview-plus/index.scss";
	//自定义公共样式
	@import "@/static/css/main.css";
	@import "@/style/main.scss";
	@import "@/static/css/common.css";
	@import "@/static/css/simplepro.css";

	page {
		background-color: #F5F7FF;
	}

	// 三个首页配置
	// 1	下周活动
	// 2	暑期嗨玩
	// 3	热门推荐
	// 4	当季热品
	// 5	热门推荐
	// 6	环游世界
	// 7	海岛度假
	// 8	暑期游玩
	// 111	下周活动----只有这一个配置
	// 211	暑期111
	// 212	暑期222
	// 311	川西自驾
	// 312	西藏秘境
	// 313	云南环线
	// 314	新疆自驾
	// 315	青海湖行
	// 316	甘南探秘
	// 317	稻城亚丁
	// 9	出境游
	// 911	法国
	// 912	意大利
	// 913	西班牙
	// 914	荷兰
	// 915	奥地利
	// 916	匈牙利
	// 917	加拿大
	// 918	日本
	// 919	南非
	// 920	悉尼
	// 921	俄罗斯
	// 922	苏格兰
</style>