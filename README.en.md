# Itxinfei Review — Redis practice scaffold (itxinfei-review)

> Website: <https://itxinfei-review.pages.dev/> | Repository: <https://gitee.com/itxinfei/itxinfei-review>

[中文](README.md) · English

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

## Key numbers (static snapshot, 2026-12-15)

| Metric | Value |
| --- | --- |
| Java source files | 66 files, 2,522 lines |
| Controllers | 9 |
| Entities / mappers / service implementations | 10 / 10 / 10 |
| Redis scenarios implemented end-to-end | 1 (SMS login + shared token session) |
| MySQL tables | 11 |
| Seed data | 1,034 INSERT statements, 1,284-line SQL script |
| Demo pages | 5 static HTML pages |

## Tech stack

Java 25, Spring Boot 4.0.10, MyBatis-Plus, MySQL (schema `hmdp`), Redis (Lettuce pool), Maven. Server port 8081.

## Run locally

1. Create MySQL database `hmdp` and import `src/main/resources/db/hmdp.sql`.
2. Start Redis at `127.0.0.1:6379` (adjust `src/main/resources/application.yaml` if needed).
3. Run `mvn spring-boot:run` and open <http://localhost:8081>.

## Scope and limits

- Only the SMS login Redis chain is implemented; the other scenarios are skeletons and design notes, not working logic.
- `POST /voucher-order/seckill/{id}` currently returns a failure message and cannot place orders.
- No front-end project is bundled; demo pages are static mocks.
- Not production-audited or load-tested.

## License

Apache License 2.0 — see [LICENSE](LICENSE).

## Contact

Questions, bug reports, cooperation and commercial licensing — reach me directly:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 · scan to follow
  <img src="docs/心飞为你飞.jpg" alt="Xinfei WeChat official account QR code" width="160">
- Gitee: [gitee.com/itxinfei/itxinfei-review](https://gitee.com/itxinfei/itxinfei-review) · GitHub: [github.com/itxinfei/itxinfei-review](https://github.com/itxinfei/itxinfei-review)
