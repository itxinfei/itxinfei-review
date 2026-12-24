<p align="center"><img src="docs/brand/banner.png" alt="心飞点评 · ITXINFEI REVIEW" width="100%"/></p>

<h1 align="center">心飞点评 · itxinfei-review</h1>

<p align="center">
  <b>商户点评与探店平台教学型 Spring Boot 单体：运营后台 / 用户端 / 商户端三端演示</b><br/>
  Spring Boot 4.0.10 · JDK 25 · MyBatis-Plus · Redis + Redisson · Apache-2.0 开源
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-review/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-review/demo/admin/"><b>🖥️ 运营后台</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-review/demo/app/"><b>📱 用户端</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-review/demo/merchant/"><b>💼 商户端</b></a>
</p>

<p align="center">
  <b>Cloudflare Pages</b>　
  <a href="https://itxinfei-review.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-review.pages.dev/demo/admin/"><b>🖥️ 运营后台</b></a> ·
  <a href="https://itxinfei-review.pages.dev/demo/app/"><b>📱 用户端</b></a> ·
  <a href="https://itxinfei-review.pages.dev/demo/merchant/"><b>💼 商户端</b></a>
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
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.10-6DB33F.svg?logo=springboot&logoColor=white" alt="Spring Boot 4.0.10"/>
  <img src="https://img.shields.io/badge/JDK-25-orange.svg?logo=openjdk&logoColor=white" alt="JDK 25"/>
  <img src="https://img.shields.io/badge/MyBatis--Plus-3.5.x-blue.svg" alt="MyBatis-Plus"/>
  <img src="https://img.shields.io/badge/license-Apache--2.0-blue.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>在线演示为静态页面 mock，仅展示界面与交互，不连接真实后端；入口访问码 <code>itxinfei</code>，演示账号 <code>admin / 123456</code>（演示站内置，含 DEMO 租户标识），各端登录页直接点「登录」即可。完整后端需按「快速启动」本地运行。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

心飞点评（itxinfei-review）是一个**商户点评与探店方向的教学型 Spring Boot 单体应用**，围绕探店笔记、商户评价、商家回复与评分排行组织业务，配套运营后台、用户端、商户端三端静态演示。后端采用 Spring Boot 4.0.10 + JDK 25 + MyBatis-Plus + Redis，已跑通短信验证码登录与基于 Redis 的 token 共享会话；缓存防穿透 / 防击穿 / 防雪崩、优惠券秒杀等高并发场景保留为学习骨架与扩展位。

| 维度 | 说明 |
| --- | --- |
| 定位 | 点评 / 探店教学单体，适合学习 Spring Boot + Redis + MyBatis-Plus 与二次开发 |
| 后端 | 单模块工程（根 POM 无聚合模块），启动类 `DpApplication`，服务端口 **8081** |
| 数据 | MySQL（`hmdp.sql` 教学种子库，11 张表、约 1034 条 INSERT）+ Redis（验证码 / 会话 / 缓存扩展） |
| 前端 | 仓库**不含独立前端工程**，`docs/demo/` 为 admin / app / merchant 三端静态演示 |
| 开源 | Apache-2.0，可自由使用、修改与商用 |

> 本仓为教学 / 演示项目：部分高并发与交易能力尚未完整实现（详见「边界与限制」），不承诺开箱用于生产点评平台。

## 三条主线

1. **用户与登录主线**：短信验证码存入 Redis（约 2 分钟 TTL），登录成功后生成 token 写入 Redis Hash，拦截器统一校验并续期，实现多端共享会话（`UserServiceImpl`、`RefreshTokenInterceptor`、`MvcConfig`）。
2. **点评与商户主线**：商户、探店笔记、用户评价、商家回复与评分排行等核心领域（约 9 个 Controller、10 个 Mapper），由 MyBatis-Plus 访问 MySQL。
3. **高并发扩展主线（学习骨架）**：热门商户缓存的布隆过滤 / 逻辑过期 / 互斥锁方案、优惠券秒杀的 Lua 原子扣减 + 分布式锁 + 异步下单，表结构与实体已预留，当前为扩展位、未完整落地。

## 关键数字

以下为 2026-12-19 对当前工作区的结构统计（非压测数据）：

- **后端结构**：单模块 Maven 工程（根 POM 无 `<module>` 聚合）；约 **67 个 Java 文件**、**1 个启动类**（`com.itxinfei.review.DpApplication`）、约 **9 个 Controller**、**10 个 Mapper**。
- **运行端口**：`application.yaml` 中 `server.port=8081`，应用名 `itxinfei-review`；MySQL 驱动 `com.mysql.cj.jdbc.Driver`，Redis 默认端口 6379。
- **数据脚本**：仓库内 `hmdp.sql` 含 **11 张表的 CREATE TABLE** 与约 **1034 条 INSERT**（教学种子数据，可直接导入体验）。
- **前端形态**：**0 个 package.json**（无独立 Vue / React 工程）；`docs/demo/` 含 **admin / app / merchant** 三端静态演示，`docs/screenshots/` 附 **4 张**截图，`docs/paid/` 附商业交付方案。
- **编译验证**：2026-12-19 在本机 JDK 25 环境执行 `mvn -DskipTests compile` **EXIT=0**（Lombok `Unsafe` 警告为无害提示）。
- **许可**：Apache-2.0（见 [LICENSE](LICENSE)）。

## 为什么选它

- **单体轻量、易上手**：单模块工程、67 个 Java 文件，适合快速读懂一个点评类后端的分层结构与登录会话实现。
- **现代技术基线**：Spring Boot 4.0.10 + JDK 25 + MyBatis-Plus + Redis + Redisson + Hutool，依赖与版本贴近当前主流教学栈。
- **登录会话已跑通**：短信验证码、Redis token、拦截器校验续期形成闭环，可作为多端共享登录态的参考实现。
- **预留高并发学习点**：缓存三大问题（穿透 / 击穿 / 雪崩）与优惠券秒杀的表结构、实体与方案已预留，便于在教学基础上继续实现。
- **三端演示便于展示**：运营后台、用户端、商户端均有静态演示站，访问码 + 演示账号即可快速理解产品形态。
- **可商用开源**：Apache-2.0 协议允许自由使用、修改与商用；定制开发与交付支持见「开源版与商业交付」。

## 界面预览

仓库自带截图位于 [docs/screenshots/](docs/screenshots/)（共 4 张，文件名以仓库实际文件为准），覆盖运营后台、用户端与商户端等主要界面。

在线静态演示（访问码 `itxinfei`，`admin / 123456`）：

- [运营后台（GitHub Pages）](https://itxinfei.github.io/itxinfei-review/demo/admin/) · [Cloudflare 镜像](https://itxinfei-review.pages.dev/demo/admin/)
- [用户端（GitHub Pages）](https://itxinfei.github.io/itxinfei-review/demo/app/) · [Cloudflare 镜像](https://itxinfei-review.pages.dev/demo/app/)
- [商户端（GitHub Pages）](https://itxinfei.github.io/itxinfei-review/demo/merchant/) · [Cloudflare 镜像](https://itxinfei-review.pages.dev/demo/merchant/)

> 在线演示为静态 mock，不连接真实后端、不读写数据库；完整功能以本地启动的 Spring Boot 服务为准。

## 系统架构

后端为**单模块分层单体**，无独立前端工程，演示站为纯静态页面。

```text
itxinfei-review/
├── pom.xml                         单模块 POM（Boot 4.0.10 / JDK 25 / MP / Redis / Redisson / Hutool）
├── src/main/java/com/itxinfei/review/
│   ├── DpApplication.java          启动类（端口 8081）
│   ├── controller/                 约 9 个 Controller
│   ├── service/、mapper/、entity/   业务服务、MyBatis-Plus Mapper 与实体
│   ├── config/、interceptor/       MVC 配置、登录拦截器与 token 刷新
│   └── utils/                      工具类（含 Redis / 短信等辅助能力）
├── src/main/resources/
│   ├── application.yaml            端口 8081、MySQL 与 Redis 连接配置
│   └── banner.txt
├── hmdp.sql                        教学种子库（11 表 / 约 1034 条 INSERT）
├── docs/
│   ├── demo/                       admin / app / merchant 三端静态演示
│   ├── screenshots/               界面截图
│   ├── paid/                       商业交付说明
│   └── brand/banner.png            项目 Banner
└── .github/workflows/              deploy-cf-pages.yml（演示站部署）
```

- **请求链路**：客户端请求经拦截器校验 Redis token，进入 Controller → Service → MyBatis-Plus Mapper 访问 MySQL；验证码与会话数据存 Redis。
- **缓存扩展位**：`ShopController` 当前直接查库，布隆过滤、逻辑过期、互斥锁等方案尚未接入；秒杀相关的 `SeckillVoucher` / `VoucherOrder` 实体与表已就绪，`VoucherOrderController` 下单接口当前直接返回失败提示，需自行补全 Lua 扣减、分布式锁与异步下单。
- **演示部署**：`docs/demo/` 为纯静态站，由 `.github/workflows/deploy-cf-pages.yml` 部署到 GitHub Pages / Cloudflare Pages。

## 技术栈

| 类别 | 选型（以 pom.xml 实际声明为准） |
| --- | --- |
| 后端框架 | Spring Boot **4.0.10**、JDK **25**、Spring Web |
| 持久层 | MyBatis-Plus、MySQL 驱动（`com.mysql.cj.jdbc.Driver`） |
| 缓存 / 锁 | Spring Data Redis、Redisson（分布式锁） |
| 工具库 | Hutool、Lombok |
| 配置 | `application.yaml`（端口 8081、MySQL、Redis） |
| 前端 | 无独立前端工程；`docs/demo/` 为静态 HTML / JS mock 演示 |
| 演示与部署 | GitHub Pages + Cloudflare Pages、GitHub Actions（仅演示站部署） |

> 本仓为单体工程，未引入 Spring Cloud / 注册中心 / 消息队列；如需微服务化或接入消息队列，应另行设计与改造。

## 快速启动

### 1. 准备中间件与数据库

- 启动 MySQL 与 Redis（Redis 默认端口 6379）。
- 创建数据库并导入仓库内的 `hmdp.sql`（含 11 张表与约 1034 条教学种子数据）。
- 按本机环境修改 `src/main/resources/application.yaml` 中的 MySQL 账号密码与 Redis 连接信息。

### 2. 编译与启动后端（端口 8081）

```bash
# 在仓库根目录执行（JDK 25、Maven 3.9+）
mvn -f pom.xml -DskipTests compile
mvn -f pom.xml -DskipTests spring-boot:run
```

启动类为 `com.itxinfei.review.DpApplication`，默认服务端口 **8081**；启动后可通过接口或配套演示页访问（静态演示不直接连接该后端）。

### 3. 访问在线演示（无需本地环境）

打开 [GitHub Pages 演示站](https://itxinfei.github.io/itxinfei-review/) 或 [Cloudflare 镜像](https://itxinfei-review.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / 123456` 查看运营后台、用户端与商户端的静态演示；在线页面不连接真实后端。

## 文档与资源

- [项目官网（GitHub Pages）](https://itxinfei.github.io/itxinfei-review/) · [Cloudflare 镜像](https://itxinfei-review.pages.dev/)
- [docs/demo/](docs/demo/)：admin / app / merchant 三端静态演示站源码。
- [docs/screenshots/](docs/screenshots/)：界面截图；[docs/paid/](docs/paid/)：商业交付说明。
- [README.en.md](README.en.md)：English README；[CHANGELOG.md](CHANGELOG.md)：版本变更。
- 仓库：[Gitee](https://gitee.com/itxinfei/itxinfei-review) · [GitHub](https://github.com/itxinfei/itxinfei-review) · [Releases](https://gitee.com/itxinfei/itxinfei-review/releases)。

## 边界与限制

- **教学 / 演示定位**：本仓为点评 / 探店方向的学习型单体（含点评类教学项目 `hmdp` 的整理与二次开发），用于学习 Spring Boot + Redis + MyBatis-Plus，不承诺开箱用于生产点评平台。
- **部分高并发能力未实现**：热门商户缓存的布隆过滤、逻辑过期、互斥锁重建尚未接入（`ShopController` 当前直接查库）；优惠券秒杀的 Lua 原子扣减、分布式锁与异步下单为扩展位，`VoucherOrderController` 下单接口当前直接返回失败提示，需自行补全。
- **无独立前端工程**：仓库仅含 `docs/demo/` 静态 mock 演示，不包含可构建的 Vue / React 前端；真实用户端 / 商户端 / 运营后台需另行开发或对接。
- **数据为教学种子**：`hmdp.sql` 中的商户、评价、笔记等均为演示数据，不代表真实商户或消费评价，不构成任何消费建议。
- **生产安全要求**：正式上线前需补齐接口鉴权与权限控制、参数校验、统一异常处理、事务与幂等、缓存与秒杀完整实现、自动化测试、部署编排、数据备份，以及手机号等个人信息的脱敏与合规处理。
- **无 SLA 承诺**：项目按 Apache-2.0 协议「原样」提供，不附带可用性、性能或兼容性保证；正式商用与交付请通过商业支持渠道确认。

## 开源版与商业交付

- 本仓源码以 **Apache-2.0** 协议开源（见 [LICENSE](LICENSE)），可自由使用、修改与商用。
- 若需要在开源版基础上提供**点评 / 探店系统定制、缓存与秒杀能力补全、前端开发、部署实施或整体交付**，可参考商业交付方案：
  - [在线查看方案](docs/paid/商业交付方案-review.md)　·　[下载 Word 版](docs/paid/商业交付方案-review.docx)
  - 咨询与报价：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)

## 授权与联系

- 开源协议：[Apache-2.0](LICENSE)。
- 作者：心飞为你飞（itxinfei）。
- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)
- 微信公众号「心飞为你飞」，扫码关注：

<p align="center">
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160">
</p>

## 常见问题（FAQ）

**1. 后端服务端口是多少？**
`application.yaml` 中配置为 **8081**，启动类为 `DpApplication`；如端口被占用，可修改 `server.port` 或通过启动参数覆盖。

**2. 启动报 MySQL 或 Redis 连接失败？**
请先启动 MySQL 与 Redis（6379），创建数据库并导入 `hmdp.sql`，再按本机账号密码修改 `application.yaml` 中的数据源与 Redis 配置。

**3. 为什么仓库里没有前端工程？**
本仓聚焦后端教学实现，`docs/demo/` 仅为静态演示站（mock 数据）；如需可运行的前端，需要基于接口另行开发 Vue / UniApp 等工程。

**4. 缓存穿透 / 击穿 / 雪崩和秒杀为什么没有生效？**
这些属于预留的学习扩展位：商户缓存当前直接查库，秒杀下单接口当前直接返回失败提示；表结构与实体（如 `SeckillVoucher`、`VoucherOrder`）已就绪，可按方案补全布隆过滤、逻辑过期、互斥锁、Lua 扣减与异步下单。

**5. 在线演示怎么进？**
访问 [GitHub Pages](https://itxinfei.github.io/itxinfei-review/) 或 [Cloudflare 镜像](https://itxinfei-review.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / 123456` 查看三端静态演示；在线页面不连接真实后端。

**6. 如何编译验证后端？**
在仓库根目录执行 `mvn -DskipTests compile`，2026-12-19 本机 JDK 25 环境验证 EXIT=0（Lombok 的 `Unsafe` 警告为无害提示）。

**7. `hmdp.sql` 是什么？**
它是随仓附带的教学种子库脚本，含 11 张表与约 1034 条 INSERT，导入后可快速获得演示数据；生产环境不应直接使用其中的示例账号与数据。

## 参与贡献

欢迎提交 Issue 与 Pull Request。提交前请阅读：

- [CONTRIBUTING.md](CONTRIBUTING.md)：贡献流程与提交规范；
- [SECURITY.md](SECURITY.md)：安全问题披露方式；
- [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md)：社区行为约定；
- [CHANGELOG.md](CHANGELOG.md)：版本变更记录；
- [AGENTS.md](AGENTS.md)：仓库结构与协作约定。

所有仓库主分支统一为 `master`；提交邮箱使用 `itxinfei@gmail.com`。提交前请确保后端 `mvn -DskipTests compile` 通过，并避免提交 `target/` 等构建产物。