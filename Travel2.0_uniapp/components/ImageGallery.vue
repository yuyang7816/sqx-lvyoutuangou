<template>
	<view class="image-gallery" :style="{ height: galleryHeight }">
		<template v-if="images.length === 1">
			<image :src="images[0]" mode="aspectFill" style="width: 100%; height: 100%;"
				@click="previewImageItem(images,0)" />
		</template>
		<template v-else-if="images.length === 2">
			<image :src="images[0]" mode="aspectFill" style="width: 100%; height: 49.5%;"
				@click="previewImageItem(images,0)" />
			<image :src="images[1]" mode="aspectFill" style="width: 100%; height: 49.5%;"
				@click="previewImageItem(images,1)" />
		</template>
		<!-- images.length === 3 -->
		<template v-else-if="images.length === 3">
			<image :src="images[0]" mode="aspectFill" style="width:49.5%;height: 100%;"
				@click="previewImageItem(images, 0)" />
			<view class="thumbnails" style="width: 50%;margin-left: auto;justify-content: space-around;">
				<image v-for="(img, idx) in images.slice(1)" :key="idx" :src="img" mode="aspectFill"
					style="width:100%;height: 49.5%;" @click="previewImageItem(images, idx + 1)" />
			</view>
		</template>

		<!-- images.length === 4 -->
		<template v-else-if="images.length === 4">
			<image :src="images[0]" mode="aspectFill" style="width:calc(100% - 129px);height: 100%;"
				@click="previewImageItem(images, 0)" />
			<view class="thumbnails" style="width: 128px;margin-left: auto;justify-content: space-around;">
				<image v-for="(img, idx) in images.slice(1)" :key="idx" :src="img" mode="aspectFill"
					style="width:128px;height: 125px;" @click="previewImageItem(images, idx + 1)" />
			</view>
		</template>

		<!-- images.length === 5 -->
		<template v-else-if="images.length === 5">
			<image :src="images[0]" mode="aspectFill" style="width:calc(100% - 130px);height: 50%;"
				@click="previewImageItem(images, 0)" />
			<image :src="images[1]" mode="aspectFill" style="width:128px;height: 50%;margin-left: auto;"
				@click="previewImageItem(images, 1)" />
			<view class="flex justify-between" :style="{ width:'100%', height: '50%' }">
				<image v-for="(img, idx) in images.slice(2)" :key="idx" :src="img" mode="aspectFill"
					style="width:129px;height: 99%;margin-top: auto;" @click="previewImageItem(images, idx + 2)" />
			</view>
		</template>

		<!-- images.length >= 6 -->
		<template v-else-if="images.length >= 6">
			<image :src="images[0]" mode="aspectFill" style="width:calc(100% - 130px);height: calc(100% - 130px);"
				@click="previewImageItem(images, 0)" />
			<view class="thumbnails"
				style="width: 129px;height: calc(100% - 130px);margin-left: auto;justify-content: space-between;">
				<image v-for="(img, idx) in images.slice(1, 3)" :key="idx" :src="img" mode="aspectFill"
					style="width: 128px;height: 124.5px;" @click="previewImageItem(images, idx + 1)" />
			</view>
			<view class="flex justify-between" :style="{ width:'100%', height: '50%' }">
				<image v-for="(img, idx) in images.slice(3, 6)" :key="idx" :src="img" mode="aspectFill"
					style="width:129px;height: 99%;margin-top: auto;" @click="previewImageItem(images, idx + 3)" />
			</view>
		</template>
	</view>
</template>

<script setup>
	import {
		ref
	} from 'vue';
	const props = defineProps({
		images: {
			type: Array,
			default: () => []
		}
	});
	const previewImageItem = (urls, index) => {
		uni.previewImage({
			current: urls[index], // 当前显示图片的http链接
			urls: urls, // 需要预览的图片http链接列表
		});
	}
	// template上面的previewImageItem方法, 在循环images数组带.slice(2) 的时候, index会重复, 功能是点击那个图片显示那个图片, 但urls都是images数组
	const galleryHeight = ref('380px');
</script>

<style scoped>
	.image-gallery {
		width: 100%;
		display: flex;
		flex-wrap: wrap;
	}

	.thumbnails {
		display: flex;
		flex-direction: column;
	}
</style>