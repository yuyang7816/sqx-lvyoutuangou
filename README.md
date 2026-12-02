<div align="center">

# **省钱兄 JAVA 旅游团购系统全套开源（JAVA + Uni-app + Vue）**

**服务端 · 管理端 · 用户端**

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)
[![JDK](https://img.shields.io/badge/JDK-1.8-orange.svg)](docs/服务端-功能说明.md)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.11-6DB33F.svg)](docs/服务端-功能说明.md)
[![Vue](https://img.shields.io/badge/Vue-3.5-42b883.svg)](Travel2.0_admin/package.json)
[![uni-app](https://img.shields.io/badge/uni--app-用户端-2b9939.svg)](Travel2.0_uniapp/manifest.json)

八年沉淀，分批次开源由 AI 辅助开发的系统源码。  
开源为生态，服务才是根基。欢迎各位开发者一同交流。

</div>

---
⭐ 如果觉得项目不错，请点击右上角 Star 收藏支持！您的 Star 是我们持续开源迭代的最大动力！

## **1. 项目简介**

**省钱兄旅游团购系统全套开源**是一套面向 **周边游、国内精品游、出境游、目的地团购与团队定制** 场景的 **旅游电商平台**，内置 **首页推荐与分类、目的地精选、线路/商品详情与预约报名、商家与企业中心、订单与支付、会员 VIP、钱包与提现、优惠券与签到积分、邀请团队、动态与社交、好物馆周边商城、在线客服与消息** 等能力，采用前后端分离架构，**服务端、管理端与 C 端用户应用** 源码完整开放。

服务端基于 **Spring Boot 2.6.11**（**Java 8**）与 **MyBatis-Plus** 构建，采用多模块单体工程，负责 REST 接口、定时任务、数据库访问，以及短信、对象存储、支付、WebSocket、文件上传等外部能力。  
管理端基于 **Vue 3 + Element Plus + Vite** 开发，供平台运营在电脑浏览器中维护 **旅游商品与分类、目的地与城市、商家与订单、用户与认证、会员与营销、财务与系统配置、装修与内容** 等。  
用户端基于 **uni-app（Vue）** 开发，应用名「**旅游团购**」，覆盖 **H5** 与微信小程序：浏览线路、选目的地与出境专题、下单报名、企业/团队定制、钱包与 VIP 等。底部导航为 **首页 · 目的地 · 出境游 · 我的**。


- **官方网站开源计划**：[https://www.xiansqx.com](https://www.xiansqx.com)
- **开源计划**：[https://opensource.xiansqx.cn](https://opensource.xiansqx.cn)
- **官方文档**：[功能说明与运行教程](docs/服务端-运行教程.md)
- **Gitee 仓库**：[https://gitee.com/maxiaodong1996/sqx-lvyoutuangou.git](https://gitee.com/maxiaodong1996/sqx-lvyoutuangou.git)
- **GitHub 仓库**：[https://github.com/yuyang7816/sqx-lvyoutuangou.git](https://github.com/yuyang7816/sqx-lvyoutuangou.git)


## **2. 移动端界面预览**

<div align="center">

<table>
<tr>
<td align="center" style="padding:4px 6px;"><img src="https://tu.mianyazuju.com/2026/11/18/ec556392-6c6c-4264-8ffd-81ba9d42c1ae.png" width="148" alt="首页" style="display:block;border-radius:6px;" /><br/>首页</td>
<td align="center" style="padding:4px 6px;"><img src="https://tu.mianyazuju.com/2026/11/18/dbf25565-a582-4917-b537-6a5613df2de6.png" width="148" alt="目的地" style="display:block;border-radius:6px;" /><br/>目的地</td>
<td align="center" style="padding:4px 6px;"><img src="https://tu.mianyazuju.com/2026/11/18/d09fd50d-1995-49c7-8a8f-eb6463abf796.png" width="148" alt="出境游" style="display:block;border-radius:6px;" /><br/>出境游</td>
<td align="center" style="padding:4px 6px;"><img src="https://tu.mianyazuju.com/2026/11/18/4e3e6fb7-1bc2-4379-a28d-33cd20a09c53.png" width="148" alt="线路详情" style="display:block;border-radius:6px;" /><br/>线路详情</td>
<td align="center" style="padding:4px 6px;"><img src="https://tu.mianyazuju.com/2026/11/18/78d3baef-2c3d-4c89-9b27-3574f56b07d1.png" width="148" alt="我的" style="display:block;border-radius:6px;" /><br/>我的</td>
</tr>
</table>

</div>

## **3. 开源说明**

> **【省钱兄科技｜开源计划启动】**
>
> 八年沉淀，我们将分批次开源全套由 AI 辅助开发的系统源码。  
> 本项目采用 **Apache 2.0** 许可协议，源码供学习、技术研究、商业使用、二次开发与参考使用。  
> **开源为生态，服务才是根基；** 欢迎各位开发者一同交流。

## **4. 快速开始**

建议顺序：**先服务端，再管理端，最后用户端。** 管理端和移动端都要等服务端已经启动，才能登录和加载数据。

**说明：** 仓库里**不包含** `node_modules`（体积大、随系统生成）。克隆或下载后，在 **`Travel2.0_admin`**、**`Travel2.0_uniapp`** 目录下按需执行 `npm install`。详细步骤见下方与 [docs](docs/管理端-运行教程.md) 中的运行教程。

### **4.1 服务端**

安装 **JDK 8**、**Maven 3.8+**、**MySQL 8**。新建数据库（示例库名 **`travel`**，与 `application-dev.yml` 示例一致），导入 [`Travel2.0_server/db/travel.sql`](Travel2.0_server/db/travel.sql)。本地连接信息在 **`Travel2.0_server/sqx-admin/src/main/resources/application-dev.yml`** 中配置，**JDBC 里的库名须与建库名相同**。

默认配置文件 [`application.yml`](Travel2.0_server/sqx-admin/src/main/resources/application.yml) 中默认 **端口 9196**，上下文路径 **`/sqx_fast`**。请按本机环境修改 `spring.profiles` 与数据源账号密码。

在 `Travel2.0_server` 目录执行 Maven 打包后，运行 **`com.sqx.SqxApplication`**（入口模块 `sqx-admin`）。控制台出现 Spring Boot 启动完成及 **「初始化系统配置...」** 日志即表示启动完成。接口文档（Knife4j / SpringDoc）：`http://127.0.0.1:9196/sqx_fast/doc.html`。

Redis 在 `application.yml` 中可按需开启（`spring.redis.open`）。若打开 Redis 缓存，请同步修改 `spring.redis` 段。

更完整的模块划分与接口约定见 [服务端功能说明](docs/服务端-功能说明.md) 与 [`Travel2.0_server/README.md`](Travel2.0_server/README.md)。

### **4.2 管理端**

安装 **Node.js**（建议 18+ LTS）。进入 `Travel2.0_admin` 目录，**首次运行前**安装依赖并启动：

```bash
cd Travel2.0_admin
npm install
npm run dev
```

开发站点默认端口 **8087**（见 `vite.config.js`）。请将 `.env.development` 中的 `VITE_APP_baseApiURL` 指向本机服务端（`http://127.0.0.1:9196/sqx_fast/`），或通过 Vite `server.proxy` 联调。

演示管理端账号：`admin` / `123456`（以库中数据为准）。登录页名称为「**省钱旅游团购系统**」。

### **4.3 用户端（C 端）**

**HBuilderX（推荐）：** 打开 `Travel2.0_uniapp` 目录，运行到浏览器或微信开发者工具。应用名称是「**旅游团购**」，底部为 **首页 · 目的地 · 出境游 · 我的**。

**依赖安装（样式异常时）：**

```bash
cd Travel2.0_uniapp
npm install
```

开发时请确认 [`Travel2.0_uniapp/common/config.js`](Travel2.0_uniapp/common/config.js) 中的接口地址指向本机或已部署的服务端（线上演示为 `https://ly2.xianmaxiong.com/sqx_fast`）。本地联调可改为 `http://127.0.0.1:9196/sqx_fast`。

用户端账号以导入的 `travel.sql` 为准。

短信、微信、支付、对象存储、地图等密钥需自行申请，并在管理端相关配置页填写。

## **5. 文档**

| 想做的事 | 打开哪一份 |
|---|---|
| 把服务端跑起来 | [服务端运行教程](docs/服务端-运行教程.md) |
| 看服务端能做什么 | [服务端功能说明](docs/服务端-功能说明.md) |
| 把管理端跑起来 | [管理端运行教程](docs/管理端-运行教程.md) |
| 看管理端能做什么 | [管理端功能说明](docs/管理端-功能说明.md) |
| 把用户端跑起来 | [用户端运行教程](docs/用户端-运行教程.md) |
| 看用户端能做什么 | [用户端功能说明](docs/用户端-功能说明.md) |

## **6. 目录结构**

仓库根目录只放三端代码、说明和协议。编译出来的 `target`、`dist`、`unpackage`、`node_modules` 是运行时生成的，不需要提交。

### **6.1 仓库根目录**

| 路径 | 是什么 |
|---|---|
| `Travel2.0_server` | **服务端**。接口、权限、支付、消息、旅游业务 |
| `Travel2.0_admin` | **管理端**。平台运营在电脑浏览器里打开的后台 |
| `Travel2.0_uniapp` | **用户端（C 端）**。首页、目的地、出境游、订单与个人中心 |
| `docs` | 功能说明、运行教程与说明配图 |
| `LICENSE` | Apache License 2.0 全文 |

### **6.2 服务端 `Travel2.0_server`**

| 路径 | 是什么 |
|---|---|
| `sqx-admin/src/main/java/com/sqx/SqxApplication.java` | 启动入口（`sqx-admin` 模块） |
| `sqx-modules/sqx-travel` | 旅游核心业务：线路商品、目的地、订单、商家、活动等 |
| `sqx-modules/sqx-system` | 系统模块：登录、配置、文件等 |
| `sqx-domain` | 实体、Mapper 与仓储 |
| `sqx-admin/src/main/resources` | `application.yml`、`application-dev.yml` 等 |
| `db/travel.sql` | 数据库脚本（开源已脱敏），见 [`db/README.md`](Travel2.0_server/db/README.md) |

### **6.3 管理端 `Travel2.0_admin`**

| 路径 | 是什么 |
|---|---|
| `src/views/system/redirect` | 数据中心 / 运营看板 |
| `src/views/system/groupPurchase` | 旅游商品、分类、商家、订单 |
| `src/views/system/newTagPage` | 目的地、城市、用户、消息、发票等 |
| `src/views/system/campus` | 优惠券、积分、VIP 权益 |
| `src/views/system/orderCenter` | 订单中心 |
| `src/views/system/fitmentList` | 首页装修 |
| `src/views/exampleViews` | 用户、角色、菜单等系统管理示例 |
| `src/http/request.js` | 请求封装与接口前缀 |
| `vite.config.js` | 开发端口、代理配置 |

### **6.4 用户端 `Travel2.0_uniapp`**

| 路径 | 是什么 |
|---|---|
| `pages/index` | 首页：分类、推荐、搜索、城市 |
| `pages/destination` | 目的地列表与详情 |
| `pages/outboundTravel` | 出境游专题 |
| `pages/my` | 我的：订单、会员、钱包、团队与工具 |
| `subpackage/business` | 商家中心、发布线路、企业相关 |
| `subpackage/order` | 下单与支付 |
| `subpackage/activity` | 活动报名、评价、定制 |
| `subpackage/shop` | 好物馆 / 周边商城 |
| `my` | VIP、钱包、设置、邀请、客服等子包 |
| `pages/public` | 登录、注册、找回密码 |
| `common/config.js` | 接口地址 |
| `pages.json` | 页面路由与底部导航 |
| `manifest.json` | 应用名称「旅游团购」、小程序与 H5 配置 |

界面组件使用 **uView Plus**，覆盖线路浏览、预约报名、支付、会员、商城与 IM 等完整 C 端流程。

## **7. 核心特性与技术栈**

### **7.1 核心特性**

· **首页推荐、线路分类、活动 Banner 与热门目的地**  
· **目的地精选、城市切换与搜索**  
· **出境游专题与多国目的地展示**  
· **旅游线路详情：价格、集合点、出行日期、行程定制入口**  
· **在线报名下单、订单状态（待付款/待出行/待评价等）**  
· **商家入驻与企业中心、线路发布与管理**  
· **团队定制、邀请好友与分销团队**  
· **VIP 会员、钱包余额、提现、优惠券与签到积分**  
· **好物馆周边商城、动态与社交互动（关注/收藏）**  
· **实名认证、在线客服、消息中心**  
· **管理端商品/目的地/订单/用户/营销/装修/系统配置**  
· **图片上传至对象存储或本机（`POST /sqx_fast/file/upload`）**

业务细节见 [服务端功能说明](docs/服务端-功能说明.md) 与 Knife4j `doc.html`。  
图片上传接口：`POST /sqx_fast/file/upload`，表单字段 `file`（已匿名放行，无需登录）。

版本以仓库里的配置文件为准。没写死版本号的，按上文快速开始安装对应大版本即可。

### **7.2 服务端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 语言 | **Java** | **1.8** | 整个服务端 |
| 框架 | **Spring Boot** | **2.6.11** | 提供网页接口，默认端口 `9196`，路径 `/sqx_fast` |
| 持久化 | **MyBatis-Plus** | 随工程 | 读写 MySQL |
| 构建 | **Maven** | 3.8 及以上 | 下载依赖、编译、启动 |
| 数据库 | **MySQL** | 8.0 及以上 | 业务数据，脚本见 `db/travel.sql` |
| 连接池 | **Druid** | 随工程 | 管理数据库连接 |
| 缓存 | **Redis** | 可选 | 登录态、缓存等 |
| 接口文档 | **Knife4j / SpringDoc** | 随工程 | 浏览器打开 `doc.html` |
| 安全 | **Shiro + JWT** | 随工程 | 管理端与 App 认证 |
| 对象存储 | 本地 / **阿里云 OSS** 等 | 随工程 | 封面、相册、聊天图等 |
| 支付 | 微信、支付宝等 | 随工程 | 订单、会员。密钥需自行申请 |
| 实时 | **WebSocket** | 随工程 | 客服与聊天 |

### **7.3 管理端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 运行环境 | **Node.js** | 18+ 推荐 | 安装依赖、启动开发网站 |
| 页面框架 | **Vue** | **3.5** | 后台每一个页面 |
| 构建 | **Vite** | **5.4** | 开发时热更新，默认端口 `8087` |
| 界面组件 | **Element Plus** | **2.8** | 表格、表单、弹窗、菜单 |
| 页面跳转 | **Vue Router** | **4.x** | 登录页、看板和各业务页的地址 |
| 状态 | **Pinia** | **2.x** | 记住登录等信息 |
| 请求 | **Axios** | **1.7** | 把操作发给服务端 |

### **7.4 用户端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 框架 | **uni-app** | Vue 语法 | 同一套页面可运行到浏览器、微信小程序、App |
| 开发工具 | **HBuilderX** 或 CLI | 正式版 | 编译并运行 |
| 界面组件 | **uView Plus** | 随工程 | 按钮、表单、轮播、弹窗等 |
| 浏览器预览 | H5 | 以控制台为准 | 电脑上看用户端 |
| 微信小程序 | 微信开发者工具 | 可选 | 需自己的小程序 AppId |

## **8. 开源与安全说明**

本仓库为**对外开源**版本，已对敏感信息做过处理，提交前请自查：

| 类型 | 处理方式 |
|---|---|
| 生产数据库账号 | `application-prod.yml` 仅为占位，真实配置请用本机私有文件或 `application-prod.yml.example` 复制后填写 |
| JWT 密钥 | `application.yml` 中为占位字符串，**上线前必须修改** |
| `db/travel.sql` | 已删除 `sys_log`、清空 `common_info` 内支付/短信/OSS 等密钥；详见 `Travel2.0_server/db/README.md` |
| 管理端 / 用户端默认接口 | 指向 `127.0.0.1:9196`，勿把含内网 IP、生产域名的私有配置提交到 Git |

若你曾在公开仓库误提交过密码，请**立即轮换**数据库、微信、支付宝、OSS 等全部密钥。

## **9. 开源协议**

<div align="center">

本仓库使用 **Apache License 2.0**

全文见 [LICENSE](LICENSE)

</div>

## **10. 社区与支持**

运行、二次开发或商务合作，可以联系 **省钱兄科技**。

使用过程中如果接口起不来、页面打不开，先按本文 **4. 快速开始** 和 `docs` 里的运行教程排查。短信、微信、支付、对象存储等密钥需要自行申请，并在管理端系统配置中填写。仍解决不了时，可通过官方渠道说明你的环境和报错。

当前项目正在测试中，如遇到 BUG，可自行修复或者留言反馈，我们将第一时间进行版本迭代。  
欢迎一起交流学习。开源是把源码开放出来，具体落地、定制和长期维护仍由服务来承接。

<div align="center">

<img src="https://tu.mianyazuju.com/2026/11/18/9740a7b2-c829-4e90-bc83-f787b2b5eeac.jpg" alt="省钱兄科技二维码" width="220" />

**省钱兄科技**

</div>