# Itxinfei Review — Redis in practice (itxinfei-review)

> Website: <https://itxinfei-review.pages.dev/> | Repository: <https://github.com/itxinfei/itxinfei-review>

[中文](README.md) · English

A local-services review app used as the vehicle for a Redis practice course. The Chinese README is the full course text (3,800+ lines, twelve chapters); this page is the project-level summary.

The app itself is a small merchant-and-coupon site: a front end on port 8080 behind Nginx, a backend on 8081.

## What the course builds, feature by feature

| Feature | Redis technique |
| --- | --- |
| SMS login | Shared session in Redis |
| Merchant query cache | Cache penetration, breakdown and avalanche — handled in code, not just in theory |
| Coupon flash sale | Counters plus Lua for atomic high-throughput operations |
| Distributed lock | Hand-rolled lock, then Redisson |
| Seckill optimisation | Asynchronous order creation, blocking the oversell at the queue |
| Nearby merchants | GEO hash |
| UV statistics | HyperLogLog-style counting |
| User check-in | BitMap |
| Follower feed | Sorted set timeline |

Message queues are covered in three forms (list, pub/sub, stream) alongside the lock chapters.

## Tech stack

Java, Spring Boot, MyBatis-Plus, MySQL, Redis, Lua, Nginx

Archived course practice — kept for reference, no longer updated. The full walkthrough, with commands and expected output, is in the [Chinese README](README.md).

## License

Apache License 2.0 — see [LICENSE](LICENSE).
## Contact

Questions, bug reports, cooperation and commercial licensing — reach me directly:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 · scan to follow
  <img src="docs/心飞为你飞.jpg" alt="Xinfei WeChat official account QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)