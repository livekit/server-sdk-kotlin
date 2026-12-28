# server-sdk-kotlin

## 0.18.0

### Minor Changes

- Add participant attributes, include headers, max call duration, Krisp, media config, To user override and destination to CreateSipParticipant options, and headers to TransferSipParticipant options. - [#191](https://github.com/livekit/server-sdk-kotlin/pull/191) ([@Darshak03](https://github.com/Darshak03))
- Add room preset, tags, auto egress, replay and agent dispatches to createRoom, and participant tracks to updateSubscriptions. - [#200](https://github.com/livekit/server-sdk-kotlin/pull/200) ([@Darshak03](https://github.com/Darshak03))
- Add media config to SIP trunk create and update options, include headers to the trunk create options, from host to the outbound trunk options, and auth realm to UpdateSipInboundTrunk options. - [#192](https://github.com/livekit/server-sdk-kotlin/pull/192) ([@Darshak03](https://github.com/Darshak03))
- Add participant metadata and enabled to createIngress and updateIngress. - [#201](https://github.com/livekit/server-sdk-kotlin/pull/201) ([@Darshak03](https://github.com/Darshak03))
- Add ID, number and trunk filters and pagination to the SIP list methods. - [#194](https://github.com/livekit/server-sdk-kotlin/pull/194) ([@Darshak03](https://github.com/Darshak03))
- Add webhooks to the source-specific egress start methods. - [#190](https://github.com/livekit/server-sdk-kotlin/pull/190) ([@Darshak03](https://github.com/Darshak03))
- Add participant kind, canManageAgentSession and canSubscribeMetrics video grants, and inference, observability, agent, agent endpoint, agent thread and agent database grants to AccessToken. - [#203](https://github.com/livekit/server-sdk-kotlin/pull/203) ([@Darshak03](https://github.com/Darshak03))
- Add inbound numbers, numbers, media config and Krisp to SIP dispatch rule create options, attributes and media config to update options, and noRandomness to individual dispatch rules. - [#193](https://github.com/livekit/server-sdk-kotlin/pull/193) ([@Darshak03](https://github.com/Darshak03))
- Add attributes to createDispatch. - [#202](https://github.com/livekit/server-sdk-kotlin/pull/202) ([@Darshak03](https://github.com/Darshak03))

### Patch Changes

- Redact the Authorization header when request logging is on. - [#211](https://github.com/livekit/server-sdk-kotlin/pull/211) ([@kyle-livekit](https://github.com/kyle-livekit))
- Update protocol, and generate exposure/options.proto, which the egress and SIP protos now import. - [#209](https://github.com/livekit/server-sdk-kotlin/pull/209) ([@rektdeckard](https://github.com/rektdeckard))

## 0.17.1

### Patch Changes

- WebhookReceiver accepts an optional `leewaySeconds` constructor parameter to tolerate clock skew when verifying webhook tokens. The default changes from 0 to 60 seconds to align with the other LiveKit server SDKs. Pass `leewaySeconds = 0` to keep the previous strict behavior. - [#182](https://github.com/livekit/server-sdk-kotlin/pull/182) ([@csh0034](https://github.com/csh0034))

## 0.17.0

### Minor Changes

- Add custom SIP headers to CreateSipParticipant options. - [#176](https://github.com/livekit/server-sdk-kotlin/pull/176) ([@piotr-dydycz-whirly](https://github.com/piotr-dydycz-whirly))

- Preserve base paths in server API URLs - [#178](https://github.com/livekit/server-sdk-kotlin/pull/178) ([@piotr-dydycz-whirly](https://github.com/piotr-dydycz-whirly))

## 0.16.0

### Minor Changes

- Update protocol: `startEgress` accepts the new `EncodingOptionsPreset.PASSTHROUGH` to skip transcoding for a single-track `MediaSource`. Removes the unused `UpdateEgressRequest` message. - [#173](https://github.com/livekit/server-sdk-kotlin/pull/173) ([@frostbyte73](https://github.com/frostbyte73))

## 0.15.1

### Patch Changes

- Update com.auth0:java-jwt to 4.6.0 and com.fasterxml.jackson.core:jackson-databind to 2.22.2 - [#172](https://github.com/livekit/server-sdk-kotlin/pull/172) ([@davidliu](https://github.com/davidliu))

  There were vulnerabilities found effective previous versions of jackson-databind. This update
  resolves those.

  See:
  CVE-2026-54515
  CVE-2026-59889

- WebhookReceiver requires the JWT exp claim. java-jwt accepts a signed token with no expiry unless presence is required. - [#170](https://github.com/livekit/server-sdk-kotlin/pull/170) ([@SashaMIT](https://github.com/SashaMIT))

## 0.15.0

### Minor Changes

- Add a unified `startEgress` method to `EgressServiceClient` that calls the v2 `Egress.StartEgress` RPC. - [#167](https://github.com/livekit/server-sdk-kotlin/pull/167) ([@frostbyte73](https://github.com/frostbyte73))

## 0.14.0

### Minor Changes

- LiveKitAPI entrypoint, ability to use a token instead of api key/secret - [#164](https://github.com/livekit/server-sdk-kotlin/pull/164) ([@davidzhao](https://github.com/davidzhao))

## 0.13.1

### Patch Changes

- add automatic API failover for LK Cloud - [#162](https://github.com/livekit/server-sdk-kotlin/pull/162) ([@davidzhao](https://github.com/davidzhao))

## 0.13.0

### Minor Changes

- Update agent dispatch and connector clients for new proto fields: `restartPolicy` on `createDispatch`, `disconnectReason` on `disconnectWhatsAppCall`, `waitUntilAnswered` on `acceptWhatsAppCall`, and `ringingTimeout` on `WhatsAppCallOptions` - [#157](https://github.com/livekit/server-sdk-kotlin/pull/157) ([@anunaym14](https://github.com/anunaym14))

## 0.12.1

### Patch Changes

- Update "com.auth0:java-jwt" to version 4.5.1 - [#153](https://github.com/livekit/server-sdk-kotlin/pull/153) ([@jmini](https://github.com/jmini))

## 0.12.0

### Minor Changes

- Add attributes, roomPreset, and roomConfig to CreateSipDispatchRuleOptions - [#145](https://github.com/livekit/server-sdk-kotlin/pull/145) ([@davidliu](https://github.com/davidliu))

## 0.11.1

### Patch Changes

- Remove duplicate google protos - [#141](https://github.com/livekit/server-sdk-kotlin/pull/141) ([@davidliu](https://github.com/davidliu))

## 0.11.0

### Minor Changes

- Update Kotlin to 2.3.0 - [#137](https://github.com/livekit/server-sdk-kotlin/pull/137) ([@davidliu](https://github.com/davidliu))

- Update Retrofit to 3.0.0 - [#137](https://github.com/livekit/server-sdk-kotlin/pull/137) ([@davidliu](https://github.com/davidliu))

- Added ConnectorService for connecting to external communication platforms - [#135](https://github.com/livekit/server-sdk-kotlin/pull/135) ([@anunaym14](https://github.com/anunaym14))

- Update OkHttp to 5.3.2 - [#137](https://github.com/livekit/server-sdk-kotlin/pull/137) ([@davidliu](https://github.com/davidliu))

- Update Java compilation target to Java 17 - [#137](https://github.com/livekit/server-sdk-kotlin/pull/137) ([@davidliu](https://github.com/davidliu))

## 0.10.1

### Patch Changes

- Properly set rule id when updating dispatch rule - [#131](https://github.com/livekit/server-sdk-kotlin/pull/131) ([@davidliu](https://github.com/davidliu))

- Add missing headers for SipService call - [#129](https://github.com/livekit/server-sdk-kotlin/pull/129) ([@davidliu](https://github.com/davidliu))

## 0.10.0

### Minor Changes

- RoomService: MoveParticipant API - [#120](https://github.com/livekit/server-sdk-kotlin/pull/120) ([@anunaym14](https://github.com/anunaym14))

- SIP Update APIs, Sync mode, Egress audio mixing - [#117](https://github.com/livekit/server-sdk-kotlin/pull/117) ([@anunaym14](https://github.com/anunaym14))

- RoomService: implement forward participant api - [#115](https://github.com/livekit/server-sdk-kotlin/pull/115) ([@anunaym14](https://github.com/anunaym14))

### Patch Changes

- Add support for destination_country in outbound trunks - [#123](https://github.com/livekit/server-sdk-kotlin/pull/123) ([@biglittlebigben](https://github.com/biglittlebigben))

- Support array values in AccessToken's roomConfiguration - [#121](https://github.com/livekit/server-sdk-kotlin/pull/121) ([@bcherry](https://github.com/bcherry))

- Remove the redundant `jti` claim from JWT tokens generated by - [#124](https://github.com/livekit/server-sdk-kotlin/pull/124) ([@ByeongUkChoi](https://github.com/ByeongUkChoi))
  `AccessToken.toJwt()` to align with the LiveKit CLI and other Server SDKs.

- ### Kotlin - [#119](https://github.com/livekit/server-sdk-kotlin/pull/119) ([@ericsanjaya](https://github.com/ericsanjaya))

  - **Update to Kotlin 1.9.25**
    Upgraded to the latest patch version for better stability and compatibility with newer tools.
    _Reference_: [Kotlin 1.9.25 Release Notes](https://kotlinlang.org/docs/whatsnew1920.html)

  ***

  ### Protobuf

  - **Update `protobufVersion` to 4.29.4**
    Ensures compatibility with the MySQL JDBC connector.
    _Note_: Previous versions had compatibility issues when working with certain database drivers.

  ***

  ### Retrofit

  - **Update `com.squareup.retrofit2:retrofit` to 2.11.0**
  - **Update `com.squareup.retrofit2:converter-protobuf` to 2.11.0**
    Fixes vulnerabilities reported in older versions of Retrofit.
    _Reference_: [Retrofit 2.11.0 Changelog](https://github.com/square/retrofit/blob/master/CHANGELOG.md)
    _Security Advisory_: - [CVE-2023-2976](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2023-2976) - [CVE-2022-24329](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2022-24329) - [CVE-2020-8908](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2020-8908) - [CVE-2020-29582](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2020-29582) - [CVE-2020-15250](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2020-15250)

  ***

  ### Auth0 Java JWT

  - **Update `com.auth0:java-jwt` to 4.5.0**
    Addresses security issues in earlier releases and includes bug fixes.
    _Reference_: [java-jwt GitHub Releases](https://github.com/auth0/java-jwt/releases)

  ***

## 0.9.0

### Minor Changes

- Implement AgentDispatchService - [#113](https://github.com/livekit/server-sdk-kotlin/pull/113) ([@akkawell](https://github.com/akkawell))

### Patch Changes

- Fix: updateIngress incorrectly sets participantIdentity to null - [#108](https://github.com/livekit/server-sdk-kotlin/pull/108) ([@juancarmore](https://github.com/juancarmore))

## 0.8.5

### Patch Changes

- Update protobufVersion to 3.25.6 - [#103](https://github.com/livekit/server-sdk-kotlin/pull/103) ([@jmini](https://github.com/jmini))

- Add ability to set room configuration on access token - [#105](https://github.com/livekit/server-sdk-kotlin/pull/105) ([@davidliu](https://github.com/davidliu))

## 0.8.4

### Patch Changes

- Update protocol and add nonce to SendDataRequest - [#97](https://github.com/livekit/server-sdk-kotlin/pull/97) ([@lukasIO](https://github.com/lukasIO))

## 0.8.3

### Patch Changes

- Implement transferSipParticipant - [#91](https://github.com/livekit/server-sdk-kotlin/pull/91) ([@biglittlebigben](https://github.com/biglittlebigben))

## 0.8.2

### Patch Changes

- Fix clone function for transformed calls - [#87](https://github.com/livekit/server-sdk-kotlin/pull/87) ([@davidliu](https://github.com/davidliu))

- Fix deleteSipDispatchRule - [#87](https://github.com/livekit/server-sdk-kotlin/pull/87) ([@davidliu](https://github.com/davidliu))

## 0.8.1

### Patch Changes

- Implement transferSipParticipant - [#83](https://github.com/livekit/server-sdk-kotlin/pull/83) ([@biglittlebigben](https://github.com/biglittlebigben))

## 0.8.0

### Minor Changes

- Implement SIP Service client - [#79](https://github.com/livekit/server-sdk-kotlin/pull/79) ([@davidliu](https://github.com/davidliu))

## 0.7.0

### Minor Changes

- Allow updating participant attributes with updateParticipant - [#77](https://github.com/livekit/server-sdk-kotlin/pull/77) ([@davidliu](https://github.com/davidliu))
