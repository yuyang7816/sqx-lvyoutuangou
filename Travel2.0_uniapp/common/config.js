// 线上演示（勿把含生产密钥的配置提交到公开仓库时可保持注释）
// const ROOTPATH = "https://ly2.xianmaxiong.com/sqx_fast";
// const ROOTPATHSC = "https://ly2.xianmaxiong.com/sqx_fast";

// 本地联调（开源默认）
const ROOTPATH = "http://127.0.0.1:9196/sqx_fast";
const ROOTPATH3 = "ws://127.0.0.1:9196/sqx_fast/";
const ROOTPATHSC = "http://127.0.0.1:9196/sqx_fast";

const config = {
	APIHOST: ROOTPATH,
	WSHOST1: ROOTPATH3,
	UPLOAD: ROOTPATHSC
};
export default config;