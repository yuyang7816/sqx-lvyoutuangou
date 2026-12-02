<template>
    <div class="login-view">
        <div class="img-bg img-bg-1">
            <el-image class="img" :src="dataContainer.img.img_2" fit="cover" />
        </div>
        <div class="container">
            <div class="left">
                <el-carousel :interval="7000" arrow="never">
                    <el-carousel-item>
                        <div class="item">
                            <el-image class="img" :src="dataContainer.img.img_7" fit="contain" />
                        </div>
                    </el-carousel-item>
                </el-carousel>
            </div>
            <div class="right">
                <div class="container">
                    <div class="title">省钱旅游团购系统</div>

                    <div class="input-container">
                        <el-input clearable @input="
                            () => {
                                toTrim(dataContainer.form, 'username');
                                palindrome(dataContainer.form, 'username');
                            }
                        " placeholder="账号" @keyup.enter="onLogin" v-model="dataContainer.form.username" />
                    </div>
                    <div class="input-container">
                        <el-input type="password" clearable @keyup.enter="onLogin" show-password placeholder="密码"
                            @input="
                                () => {
                                    toTrim(dataContainer.form, 'password');
                                }
                            " v-model="dataContainer.form.password" />
                    </div>
                    <div class="input-container code">
                        <el-input v-model="dataContainer.form.captcha" placeholder="验证码" clearable
                            @keyup.enter="onLogin">
                        </el-input>
                        <el-image class="img" :src="dataContainer.img.img_3" fit="fill" @click="captchaImgS" />
                    </div>
                    <div class="bt-list">
                        <el-button class="login-bt" v-if="!dataContainer.form.idU" :loading="dataContainer.loading"
                            @click="onLogin">
                            登 录
                        </el-button>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>
<script>
/**
 * 登录页面
 *  */
import axios from 'axios';
import { defineComponent, reactive, getCurrentInstance } from 'vue';
import publicApi from '@/http/public.js';
import userApi from '@/http/user.js';
import http from '@/http/request.js';
import { messageSuccess, messageError } from '@/action/messagePrompt';
import { useRoute, useRouter } from 'vue-router';
import { throttleFn_1 as throttleFn } from '@/common/debounceAndThrottle';
import { verifiedData } from '@/common/verifiedTools';
import { Select, ArrowRightBold, SemiSelect } from '@element-plus/icons-vue';
import { userDataStore } from '@/store/user';
import { getTypeOf } from '@/common/otherTools';
import img_2 from '@/assets/login-imgs/login-bg.svg';
import img_3 from '@/assets/login-imgs/code.svg';
import img_4 from '@/assets/login-imgs/login-bg-1.svg';
import img_5 from '@/assets/login-imgs/login-bg-2.svg';
import img_6 from '@/assets/login-imgs/login-bg-3.svg';
import img_7 from '@/assets/login-imgs/login-bg-4.png';

export default defineComponent({
    name: 'LoginView',
    components: {
        Select,
        ArrowRightBold,
        SemiSelect,
        getCurrentInstance,
    },
    setup() {
        const proxy = getCurrentInstance();
        const userData = userDataStore();
        const router = useRouter();
        const route = useRoute();
        const dataContainer = reactive({
            name: import.meta.env.VITE_APP_name,
            form: {
                username: '',
                password: '',
                captcha: '',
                uuid: '',
            },
            loading: false,
            captchaSvg: '',
            captchaId: '',
            loading_1: false,
            img: {
                img_2,
                img_3,
                img_4,
                img_5,
                img_6,
                img_7,
            },
        });
        /** 验证信息 */
        function validBase(data) {
            const failData = verifiedData(data, {
                username: {
                    label: '',
                    validate(value, option) {
                        let label = 'username:账号';
                        var regex = /^[A-Za-z0-9-_]+$/;
                        if (!value && value !== 0) {
                            option.label = label + ' 不能为空';
                            return false;
                        }
                        if (getTypeOf(value) !== '[object String]') {
                            option.label = label + ' 必须是一个字符串';
                            return false;
                        }
                        if (value.length > 70) {
                            option.label = label + ' 字符长度长度超出70';
                            return false;
                        }
                        let isPass = regex.test(value);
                        if (!isPass) {
                            option.label = label + ' 只能是英文，数字，下划线，中划线';
                            return false;
                        }
                        return true;
                    },
                },
                password: {
                    label: '',
                    validate(value, option) {
                        let label = 'password:密码';
                        if (!value && value !== 0) {
                            option.label = label + ' 不能为空';
                            return false;
                        }
                        if (getTypeOf(value) !== '[object String]') {
                            option.label = label + ' 必须是一个字符串';
                            return false;
                        }
                        if (value.length > 300) {
                            option.label = label + ' 字符长度长度超出300';
                            return false;
                        }
                        return true;
                    },
                },
                captcha: {
                    label: '',
                    validate(value, option) {
                        let label = 'captcha:验证码';
                        if (!value && value !== 0) {
                            option.label = label + ' 不能为空';
                            return false;
                        }
                        if (getTypeOf(value) !== '[object String]') {
                            option.label = label + ' 必须是一个字符串';
                            return false;
                        }
                        if (value.length > 7) {
                            option.label = label + ' 字符长度长度超出7';
                            return false;
                        }
                        return true;
                    },
                },
            });
            return failData;
        }
        /** 获取验证码 */
        const getCaptcha = throttleFn(function () {
            if (dataContainer.loading_1) return;
            dataContainer.loading_1 = true;
            publicApi
                .getCaptcha()
                .then((res) => {
                    const data = res.data || {};
                    dataContainer.captchaId = data.id;
                    dataContainer.captchaSvg = data.svg;
                    dataContainer.form.captcha = '';
                })
                .catch(() => {
                    messageError('验证码获取失败');
                })
                .finally(() => {
                    dataContainer.loading_1 = false;
                });
        }, 700);
        getCaptcha();
        /** 登录操作 */
        const onLogin = throttleFn(function (otherParmas) {
            let routeParams = route.query || {};

            try {
                if (dataContainer.loading) return;
                const verifiedData = validBase(dataContainer.form);
                if (verifiedData) {
                    messageError('参数错误！' + verifiedData[0].label);
                    return;
                }
                dataContainer.loading = true;
                const params = {
                    ...dataContainer.form,
                    ...otherParmas,
                };
                params.captchaId = dataContainer.captchaId;
                http.post('sys/login', dataContainer.form, {
                    headers: {
                        'Content-Type': 'application/json'
                    }
                }).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        localStorage.setItem('token', res.data.token)
                        userData.setUserInfo({
                            token: res.data.token || '',
                        });
                        console.log(res.data.token)
                        // router.push('/')
                        messageSuccess('登录成功');
                        dataContainer.loading = false;
                        router.push({
                            path: '/home',
                        });
                        userStore()
                    } else {
                        dataContainer.loading = false;
                        messageError('登录失败：' + res.msg);
                        captchaImgS();
                    }
                })
            } catch {
            }
        }, 700);

        /** 去除首尾空格 */
        function toTrim(data, p) {
            let str = data[p];
            str = (str || '').replace(/^\s+|\s+$/g, '');
            data[p] = str;
        }
        /** 去除特殊符号 */
        function palindrome(data, p) {
            let str = data[p];
            str = (str || '').replace(
                /[`:~!#$%^&*() \+ =<>?"{}|, \/ ;' \\ [ \] ~！#￥%……&*（） \+ ={}|《》？：“”【】、；‘’，。、]/g,
                '',
            );
            data[p] = str;
        }

        /** 用户信息*/
        function userStore() {
            console.log('1111')
            http.get('sys/user/info', {
            }).then((res) => {
                console.log(res)
            })
        }
        /** 获取验证码*/
        function captchaImgS() {
            const uuid = userApi.getUUID()
            dataContainer.form.uuid = uuid
            // dataContainer.img.img_3 = http.adornUrl('captcha.jpg?uuid='+dataContainer.form.uuid)
            dataContainer.img.img_3 = 'http://192.168.0.117:9196/sqx_fast/captcha.jpg?uuid=' + dataContainer.form.uuid
            // dataContainer.img.img_3 = 'https://ly2admin.xianmaxiong.com/sqx_fast/captcha.jpg?uuid=' + dataContainer.form.uuid
            let data = {
                uuid: dataContainer.form.uuid
            }
            return
        }
        function arrayBufferToBase64(buffer) {
            var binary = ''
            var bytes = new Uint8Array(buffer)
            var len = bytes.byteLength
            for (var i = 0; i < len; i++) {
                binary += String.fromCharCode(bytes[i])
            }
            return window.btoa(binary)
        }
        captchaImgS();
        return {
            dataContainer,
            onLogin,
            getCaptcha,
            toTrim,
            palindrome,
            captchaImgS,
        };
    },
});
</script>



<style lang="scss" scoped>
.login-view {
    width: 100vw;
    height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
    padding: 15px;
    box-sizing: border-box;
    position: relative;

    >.img-bg {
        position: absolute;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        z-index: 1;
        pointer-events: none;
        display: flex;
        justify-content: center;
        align-items: center;

        >.img {
            width: 95%;
            height: 95%;
        }

        &.img-bg-1 {
            >.img {
                width: 100%;
                height: 100%;
            }
        }
    }

    >.container {
        position: relative;
        z-index: 2;
        display: flex;
        flex-direction: row;
        width: 100%;
        max-width: 900px;
        background-color: rgb(56, 56, 56);
        border-radius: 12px;
        overflow: hidden;
        box-shadow: 4px 4px 5px 0 rgba(0, 0, 0, 0.449);

        >.left {
            flex: 1 1 0;
            width: 0;
            background-color: #c6c6c6;

            :deep(.el-carousel) {
                width: 100%;
                height: 100%;

                .el-carousel__container {
                    width: 100%;
                    height: 100%;

                    .item {
                        width: 100%;
                        height: 100%;
                        display: flex;
                        flex-direction: column;
                        justify-content: center;
                        align-items: center;
                        position: relative;

                        >.img {
                            width: 100%;
                            max-width: 200px;
                            height: 100%;
                            max-height: 200px;
                            transform: scale(1.5) translateY(-40px);

                            &.img-1 {
                                transform: scale(1.7) translateY(-15px) translateX(-10px);
                            }

                            &.img-2 {
                                transform: scale(1.5) translateY(-30px);
                            }
                        }

                        >.title {
                            font-size: 20px;
                            color: #000000;
                            margin: 10px 0 0 0;
                            font-weight: bold;
                            position: absolute;
                            bottom: 80px;
                        }

                        >.content {
                            font-size: 15px;
                            color: #000000;
                            opacity: 0.7;
                            margin-top: 15px;
                            position: absolute;
                            bottom: 50px;
                        }
                    }
                }

                .el-carousel__indicators {
                    bottom: 10px;
                    --el-carousel-indicator-width: 40px;
                    --el-carousel-indicator-height: 7px;

                    .is-active {
                        .el-carousel__button {
                            width: 60px;
                            opacity: 1;
                        }
                    }

                    .el-carousel__button {
                        border-radius: 3px;
                        box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.204);
                        background-color: #0059b2;
                        background: linear-gradient(to right, #007fff, #0059b2);
                        opacity: 0.3;
                    }
                }
            }
        }

        >.right {
            flex: 1 1 0;
            width: 0;

            >.container {
                width: 100%;
                height: 100%;
                padding: 20px 30px;
                box-sizing: border-box;
                display: flex;
                flex-direction: column;
                align-items: center;

                >.title {
                    display: flex;
                    flex-direction: row;
                    justify-content: center;
                    font-size: 25px;
                    font-weight: bold;
                    background: -webkit-linear-gradient(120deg, #007fff 30%, #ededed);
                    -webkit-background-clip: text;
                    background-clip: text;
                    -webkit-text-fill-color: transparent;
                }

                >.other-login-bt {
                    display: flex;
                    flex-direction: row;
                    justify-content: center;
                    justify-content: center;
                    margin: 15px 0;

                    >.item {
                        border: 1px solid #ddd;
                        border-radius: 50%;
                        display: inline-flex;
                        justify-content: center;
                        align-items: center;
                        margin: 0 10px;
                        height: 40px;
                        width: 40px;
                        cursor: pointer;
                        box-shadow: inset 0 1px 4px #0000001f;
                    }
                }

                >.content-1 {
                    font-size: 13px;
                    display: flex;
                    flex-direction: row;
                    justify-content: center;
                    opacity: 0.8;
                }

                >.input-container {
                    width: 100%;
                    max-width: 300px;
                    display: flex;
                    justify-content: flex-start;
                    align-items: center;
                    background: #eee;
                    color: #000;
                    border: none;
                    padding: 0 15px;
                    margin: 20px 0 0 0;
                    border-radius: 5px;
                    height: 45px;
                    box-sizing: border-box;
                    transition: all 0.2s;
                    box-shadow: inset 0 1px 4px #0000001f;

                    &:focus-within {
                        box-shadow: inset 0 1px 4px #0000001f, 0 0 0 2px #007fff !important;
                    }

                    :deep(.el-input) {
                        flex: 1 1 0;
                        width: 0;
                        border: none;
                        box-shadow: none;
                        outline: none;
                        background-color: transparent;

                        .el-input__wrapper {
                            border: none;
                            box-shadow: none;
                            outline: none;
                            background-color: transparent;
                            padding: 0;

                            input {
                                font-size: 16px;
                                color: #000;
                            }
                        }

                        .el-input__suffix {
                            .el-icon {
                                font-size: 20px !important;
                                color: #3c3c3c !important;
                            }
                        }
                    }

                    &.code {
                        padding: 0 5px 0 15px;
                    }

                    >.img {
                        width: 100px;
                        height: calc(100% - 10px);
                        margin-left: 15px;
                        cursor: pointer;
                        border-radius: 5px;
                        border: 1px solid rgba(0, 0, 0, 0.156);
                    }
                }

                >.bt-list {
                    display: flex;
                    flex-direction: row;
                    justify-content: center;
                    margin: 20px 0;

                    :deep(.login-bt) {
                        border-radius: 999px;
                        border: none;
                        background: #007fff;
                        color: #fff;
                        font-size: 14px;
                        font-weight: bold;
                        padding: 12px 60px;
                        letter-spacing: 1px;
                        height: 45px;
                        background: linear-gradient(to right, #007fff, #0059b2);
                        box-shadow: 0 3px 3px -2px #0003, 0 3px 4px #00000024, 0 1px 8px #0000001f;
                    }
                }

                >.other {
                    font-size: 14px;
                    opacity: 0.5;
                    margin-top: 0;
                }
            }
        }
    }

    >.bottom {
        position: fixed;
        bottom: 15px;
        width: 100%;
        height: fit-content;
        display: flex;
        justify-content: center;
        align-items: center;
        font-size: 13px;
        color: white;
        z-index: 999;

        >* {
            margin: 0 15px;
        }
    }
}
</style>
