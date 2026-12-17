<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI REVIEW · merchant review platform" width="100%"/></p>

<h1 align="center">ITXINFEI Review</h1>

<p align="center">
  <b>A teaching-oriented merchant review &amp; shop-discovery monolith: admin console, user app and merchant portal as three clients, covering shop notes, reviews, merchant replies and rating rankings</b><br/>
  Spring Boot 4.0.10 + JDK 25 + MyBatis-Plus + Redis; SMS-code login with a shared token session is implemented, while other Redis scenarios remain learning skeletons
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-review/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-review/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-review/demo/app/"><b>📱 User App Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-review/demo/merchant/"><b>💼 Merchant Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-review.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-review.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-review.pages.dev/demo/app/"><b>📱 User App Demo</b></a> ·
  <a href="https://itxinfei-review.pages.dev/demo/merchant/"><b>💼 Merchant Demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-review" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-review" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-review/releases">Releases</a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>Demo sites use static mock data and do not connect to a real backend. Entry access code is <code>itxinfei</code> (same on Cloudflare and GitHub Pages); the demo account <code>admin / 123456</code> (tenant <code>DEMO</code>) is prefilled on every client login page — just click Sign in. Deploy the full backend locally following Run locally. GitHub Pages is the backup mirror.</sub></p>

---

## What is it

A teaching-oriented merchant review / shop-discovery monolith built with Spring Boot. It ships a complete data model, SQL seed script and CRUD skeleton, and implements one Redis chain end-to-end: SMS-code login with a shared token session. The remaining Redis scenarios (cache penetration/breakdown/avalanche, coupon flash sale, GEO search, check-in, UV counting, like ranking) are kept as module skeletons and design notes for learners to implement.

## Feature status

| Feature | Redis technique | Current status |
| --- | --- | --- |
| SMS login | Verification code + token stored in Redis, refreshed by an interceptor | Implemented |
| Merchant query | id / category / name queries | Implemented; cache governance is an extension slot |
| Coupons | Add normal voucher, add flash-sale voucher with stock row, list by shop | Implemented |
| Flash-sale order | Lua + distributed lock + async order | Route skeleton only; returns a failure message |
| Blog / notes | Publish, my notes, hot notes, like via DB counter | Basic version implemented; Redis ranking is an extension slot |
| Nearby merchants / check-in / UV | GEO, BitMap, HyperLogLog | Design-only extension slots |
| Image upload | Local dated directories, configurable path | Implemented |

## Tech stack

Java 25, Spring Boot 4.0.10, MyBatis-Plus, MySQL (schema `hmdp`), Redis (Lettuce pool), Maven. Server port `8081`.

## Key numbers

Static snapshot measured on 2026-12-15 (excluding `target/archive/node_modules`), not benchmark data:

- **66** Java source files (2,522 lines under `src/main/java`), **9** controllers
- **10 / 10 / 10** entities / mappers / service implementations
- **11** MySQL tables in `src/main/resources/db/hmdp.sql`; **1,034** seed INSERT statements (1,284-line SQL script)
- **1** Redis scenario implemented end-to-end (SMS login + shared token session)
- **3** static demo clients under `docs/demo` (admin / user app / merchant)
- Baseline: **JDK 25 / Spring Boot 4.0.10 / MyBatis-Plus / Redis / MySQL**, Apache-2.0

## Run locally

1. Create MySQL database `hmdp` and import `src/main/resources/db/hmdp.sql`.
2. Start Redis at `127.0.0.1:6379` (adjust `src/main/resources/application.yaml` if needed).
3. Run `mvn spring-boot:run` and open <http://localhost:8081>.
4. The demo front end is static pages under `docs/demo/`; open them in a browser directly, no npm build required.

## Image upload

Uploads are written to a date-partitioned local directory controlled by `review.upload.image-dir` (default `./uploads/imgs`, created automatically and excluded in `.gitignore`). The app maps `/imgs/**` to that directory, so uploaded images are served at `http://localhost:8081/imgs/blogs/...` without an external Nginx; point the config at a mounted volume in production.

## Screenshots

> Real screenshots of the bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15, unretouched.

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="Admin console · Dashboard" width="100%">
</div>

<p align="center"><sub>Admin console · Dashboard</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="Admin console · Merchant list" width="100%">
</div>

<p align="center"><sub>Admin console · Merchant list</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-01.png" alt="Merchant console · Store overview" width="100%">
</div>

<p align="center"><sub>Merchant console · Store overview</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-02.png" alt="Merchant console · Reviews and replies" width="100%">
</div>

<p align="center"><sub>Merchant console · Reviews and replies</sub></p>

## Limits

- Only the SMS login Redis chain is implemented; the other scenarios are skeletons and design notes, not working logic.
- `POST /voucher-order/seckill/{id}` currently returns a failure message and cannot place orders.
- No frontend project is bundled; demo pages are static mocks.
- Default port `8081` collides with the admin frontend Vite dev port; change one when running both.
- Not production-audited or load-tested; the Redis scenarios are a learning path, not production-ready configuration.

## License

Apache-2.0, see [LICENSE](LICENSE).

## Contact

Technical questions, bug reports, cooperation and commercial licensing:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 · scan to follow
  <img src="docs/心飞为你飞.jpg" alt="ITXINFEI WeChat official account QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)

## Note

The original course notes (3,783 lines, 117 images) and the Windows Nginx runtime directory have been removed from this repository and are no longer distributed.
