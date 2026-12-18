<p align="center"><img src="docs/brand/banner.png" alt="心飞点评 · ITXINFEI REVIEW" width="100%"/></p>

<h1 align="center">心飞点评</h1>

<p align="center">
  <b>商户点评与探店平台教学型 Spring Boot 单体：运营后台 / 用户端 / 商户端三端，探店笔记、商户评价、商家回复与评分排行</b><br/>
  Spring Boot 4.0.10 + JDK 25 + MyBatis-Plus + Redis，短信验证码登录与 token 共享会话已跑通，其余 Redis 场景保留学习骨架
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-review/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-review/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-review/demo/app/"><b>📱 用户端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-review/demo/merchant/"><b>💼 商户端演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-review.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-review.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-review.pages.dev/demo/app/"><b>📱 用户端演示</b></a> ·
  <a href="https://itxinfei-review.pages.dev/demo/merchant/"><b>💼 商户端演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-review" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-review" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-review/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-review/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-review/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-review/members"><img src="https://gitee.com/itxinfei/itxinfei-review/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="docs/badges/jdk.svg" alt="Java 25"/>
  <img src="docs/badges/spring-boot.svg" alt="Spring Boot 4.0.10"/>
  <img src="docs/badges/license.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / 123456</code>（租户 <code>DEMO</code>）已预填，各端登录页直接点「登录」即可。完整后端需按「本地启动」部署。GitHub Pages 为备用镜像。</sub></p>

---

## 60 秒看懂：痛点 → 系统怎么解

| 你关心的 | 心飞点评的设计思路 | 当前代码状态 |
| --- | --- | --- |
| 多台服务之间登录态怎么共享 | 短信验证码存 Redis（2 分钟 TTL），登录后生成 token 写 Redis Hash，拦截器统一校验并续期 | **已实现**：`UserServiceImpl`、`RefreshTokenInterceptor`、`MvcConfig` |
| 热门商户查询把数据库压垮 | 布隆过滤防穿透 + 逻辑过期防击穿 + 互斥锁重建防雪崩 | 扩展位：`ShopController` 当前直接查库，尚未接入缓存 |
| 优惠券秒杀出现超卖 | Lua 脚本原子扣减库存 + 分布式锁 + 异步下单 | 扩展位：表结构与 `SeckillVoucher` / `VoucherOrder` 实体已就绪，`VoucherOrderController` 下单接口当前直接返回失败提示 |
| 「附近商户」怎么做 | Redis GEO 按经纬度做距离检索与范围查询 | 扩展位：商户表有经纬度字段，检索逻辑尚未实现 |
| 探店笔记点赞排行榜怎么做 | List 存实时点赞、SortedSet 做点赞榜，签到用 BitMap、UV 用 HyperLogLog 去重 | 扩展位：点赞目前是对 `blog.liked` 字段自增，Redis 版排行/签到/UV 尚未实现 |
| 想找一套 Redis 综合实战脚手架 | 实体、Mapper、建表脚本、控制器路由齐全，已跑通短信登录这一条 Redis 链路，其余场景可按 README 思路逐段落地 | 见「关键数字」与下方功能模块状态表 |

## 技术栈

| 组件 | 版本 / 说明 |
| --- | --- |
| Spring Boot | 4.0.10（`spring-boot-starter-parent`） |
| JDK | 25 |
| MySQL | 库名 `hmdp`，建库脚本 `src/main/resources/db/hmdp.sql` |
| Redis | 单机 6379，Lettuce 连接池（max-active 10） |
| ORM | MyBatis-Plus，别名包 `com.itxinfei.review.entity` |
| 服务端口 | 8081 |

## 功能模块

| 模块 | 关键实现 | 代码状态 |
| --- | --- | --- |
| 短信登录 | 验证码存 Redis（2 分钟），登录态存 token（Redis Hash + 续期），拦截器统一校验 | 已实现 |
| 商户查询 | 按 id / 分类分页 / 名称分页的基础 CRUD | 已实现；缓存穿透 / 击穿 / 雪崩治理为扩展位 |
| 商户分类 | 分类列表查询 | 已实现 |
| 优惠券 | 普通券新增、秒杀券新增（同时写 `seckill_voucher` 库存）、按商户查券列表 | 已实现 |
| 优惠券秒杀下单 | — | 仅路由骨架，调用返回失败提示 |
| 探店笔记 | 发布笔记、我的笔记、热门笔记（按 `liked` 排序）；点赞为数据库字段自增 | 基础版已实现；Redis 点赞榜为扩展位 |
| 探店评论 / 好友关注 | 仅控制器路由，无业务方法 | 骨架 |
| 用户签到 / UV 统计 | 预留设计（BitMap / HyperLogLog） | 扩展位 |
| 图片上传 | 按日期分目录写入本地目录，`review.upload.image-dir` 可配 | 已实现 |

控制器与模块的对应关系：`ShopController`（商户）、`ShopTypeController`（商户分类）、`VoucherController`（优惠券）、`VoucherOrderController`（订单）、`BlogController` + `BlogCommentsController`（探店笔记与评论）、`FollowController`（关注）、`UserController`（登录与签到）、`UploadController`（图片上传）。

## 关键数字

> 以下数字为 2026-12-15 对仓库的静态统计，非压测数据；口径写在来源列，可自行复核。

| 指标 | 数值 | 来源 / 口径 |
| --- | --- | --- |
| Java 源文件 | 66 个，合计 2522 行 | `src/main/java` 下 `*.java` 文件数与行数统计 |
| 控制器 | 9 个 | `*Controller.java` 计数 |
| 实体类 / Mapper / ServiceImpl | 10 / 10 / 10 | `entity`、`mapper`、`service/impl` 目录计数 |
| 已落地的 Redis 场景 | 1 条链路：短信验证码 + token 共享会话 | 全仓仅 `UserServiceImpl`、`RefreshTokenInterceptor`、`MvcConfig` 引用 `StringRedisTemplate` |
| MySQL 表 | 11 张 | `src/main/resources/db/hmdp.sql` 中 `CREATE TABLE` 计数 |
| 初始化数据 | 1034 条 `INSERT`，SQL 共 1284 行 | 同上脚本统计 |
| Maven 依赖条目 | 17 条 `artifactId` | `pom.xml` |
| 演示静态页 | 5 个 HTML | `docs/demo` 目录计数 |

## 本地启动

1. MySQL 建库 `hmdp`，导入 `src/main/resources/db/hmdp.sql`
2. 启动 Redis（默认 `127.0.0.1:6379`），按需修改 `src/main/resources/application.yaml`
3. `mvn spring-boot:run`，服务地址 <http://localhost:8081>
4. 演示前端是 `docs/demo/` 下的静态页，浏览器直接打开，无需 npm 构建

## 图片上传

上传目录不再写死本机路径，由配置项 `review.upload.image-dir` 控制，默认 `./uploads/imgs`（相对应用工作目录，启动时自动创建，已在 `.gitignore` 中排除）。

应用同时注册了 `/imgs/**` 静态映射指向该目录，上传后的图片可直接通过 `http://localhost:8081/imgs/blogs/...` 访问，不再依赖外部 nginx。生产环境把该配置指到挂载卷即可。

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="运营后台 · 商户列表" width="100%">
</div>

<p align="center"><sub>运营后台 · 商户列表</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-01.png" alt="商户后台 · 门店概览" width="100%">
</div>

<p align="center"><sub>商户后台 · 门店概览</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-02.png" alt="商户后台 · 评价与回复" width="100%">

<p align="center"><sub>以上截图取自在线演示环境（全假数据，非生产实例）</sub></p>
</div>

<p align="center"><sub>商户后台 · 评价与回复</sub></p>

## 边界与限制

- **代码完成度有限**：当前真正跑通的 Redis 链路只有「短信验证码 + token 共享会话」；缓存治理、优惠券秒杀、GEO 附近商户、点赞榜、签到、UV 统计等场景只有实体 / 表结构 / 空 ServiceImpl 骨架或设计说明，尚未写成可用逻辑，引用前请以源码为准。
- 秒杀下单接口 `POST /voucher-order/seckill/{id}` 目前直接返回失败提示，不可用于下单。
- 仓库未附带前端工程，演示页为静态 mock；真实前端需另行对接接口。
- 默认端口 `8081` 与货柜管理后台前端的 Vite 开发端口相同，同时启动时需改其中一个。
- 项目用于 Redis 场景学习与参考，未做生产级安全审计与压测；上述场景描述是学习路线，不代表生产可用配置。
- 演示账号为 mock 数据，数据不落真实业务库。

## 联系

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞 · 扫码关注
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160">
- Gitee：[gitee.com/itxinfei/itxinfei-review](https://gitee.com/itxinfei/itxinfei-review) · GitHub：[github.com/itxinfei/itxinfei-review](https://github.com/itxinfei/itxinfei-review)

## 说明

课程原文笔记（3783 行、117 张配图）与 Windows 版 nginx 运行目录已移出本仓库，不再随仓库分发。需要查阅原教程，见本地归档 `D:\MyCode\_archive-removed-20261214\review-course-notes-20261214\`。

![公众号](docs/心飞为你飞.jpg)

## 商业交付方案

本仓源码以 Apache-2.0 协议开源，可自由修改与商用，不收授权费。若需要在此基础上部署上线、按你的业务改造，或由我方承担交付，请先看方案：

- [在线查看方案](docs/paid/商业交付方案-review.md)　|　[下载 Word 版](docs/paid/商业交付方案-review.docx)
- 咨询与报价：itxinfei@gmail.com
