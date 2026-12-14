# 心飞点评

商户点评与探店平台，单体 Spring Boot 应用。一套业务覆盖 Redis 的典型实战场景：共享登录态、缓存治理、优惠券秒杀、地理检索、签到与排行榜。

- 官网：<https://itxinfei-review.pages.dev/>
- 演示：管理端 <https://itxinfei-review.pages.dev/demo/admin/login.html> ｜ 客户端 <https://itxinfei-review.pages.dev/demo/app/login.html>（访问码 `itxinfei`，账号 `admin / 123456`，租户 `DEMO`）
- 仓库：<https://gitee.com/itxinfei/itxinfei-review> · <https://github.com/itxinfei/itxinfei-review>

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

| 模块 | 关键实现 |
| --- | --- |
| 短信登录 | Redis 共享 session，登录态存 token，拦截器统一校验 |
| 商户查询 | 缓存穿透 / 击穿 / 雪崩处理，逻辑过期 + 互斥锁重建 |
| 优惠券秒杀 | Lua 脚本扣减库存、分布式锁、异步下单 |
| 附近商户 | Redis GEO 按经纬度距离检索 |
| 探店笔记 | 点赞用 List 实时排行，SortedSet 做点赞榜 |
| 好友关注 | Set 交集求共同关注 |
| 用户签到 | BitMap 按月统计 |
| UV 统计 | HyperLogLog 去重计数 |

控制器与模块的对应关系：`ShopController`（商户）、`ShopTypeController`（商户分类）、`VoucherController`（优惠券）、`VoucherOrderController`（订单）、`BlogController` + `BlogCommentsController`（探店笔记与评论）、`FollowController`（关注）、`UserController`（登录与签到）、`UploadController`（图片上传）。

## 本地启动

1. MySQL 建库 `hmdp`，导入 `src/main/resources/db/hmdp.sql`
2. 启动 Redis（默认 `127.0.0.1:6379`），按需修改 `src/main/resources/application.yaml`
3. `mvn spring-boot:run`，服务地址 <http://localhost:8081>
4. 演示前端是 `docs/demo/` 下的静态页，浏览器直接打开，无需 npm 构建

## 图片上传

上传目录不再写死本机路径，由配置项 `review.upload.image-dir` 控制，默认 `./uploads/imgs`（相对应用工作目录，启动时自动创建，已在 `.gitignore` 中排除）。

应用同时注册了 `/imgs/**` 静态映射指向该目录，上传后的图片可直接通过 `http://localhost:8081/imgs/blogs/...` 访问，不再依赖外部 nginx。生产环境把该配置指到挂载卷即可。

## 已知问题

- 仓库未附带前端工程，演示页为静态 mock；真实前端需另行对接接口。
- 默认端口 `8081` 与货柜管理后台前端的 Vite 开发端口相同，同时启动时需改其中一个。

## 说明

课程原文笔记（3783 行、117 张配图）与 Windows 版 nginx 运行目录已移出本仓库，不再随仓库分发。需要查阅原教程，见本地归档 `D:\MyCode\_archive-removed-20261214\review-course-notes-20261214\`。

![公众号](docs/心飞为你飞.jpg)