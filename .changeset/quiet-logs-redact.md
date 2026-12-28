---
"server-sdk-kotlin": patch
---

Redact the Authorization header when request logging is on, and sign room, egress, ingress and agent dispatch requests with 10-minute tokens instead of 6-hour ones.
