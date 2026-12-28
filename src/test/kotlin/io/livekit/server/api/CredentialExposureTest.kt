/*
 * Copyright 2026 LiveKit, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.livekit.server.api

import com.auth0.jwt.JWT
import io.livekit.server.LiveKitAPI
import io.livekit.server.RoomServiceClient
import io.livekit.server.okhttp.OkHttpFactory
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import java.util.concurrent.TimeUnit
import java.util.logging.Handler
import java.util.logging.LogRecord
import java.util.logging.Logger
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CredentialExposureTest {
    @Test
    fun requestLoggingRedactsToken() {
        val logs = StringBuffer()
        val handler = object : Handler() {
            override fun publish(record: LogRecord) {
                logs.append(record.message).append('\n')
            }

            override fun flush() = Unit

            override fun close() = Unit
        }
        val logger = Logger.getLogger(OkHttpClient::class.java.name)
        logger.addHandler(handler)

        try {
            // Answers in place of a server, after the logging interceptor has run.
            val http = OkHttpFactory(logging = true) { builder ->
                builder.addInterceptor { chain ->
                    Response.Builder()
                        .request(chain.request())
                        .protocol(Protocol.HTTP_1_1)
                        .code(200)
                        .message("OK")
                        .body(ByteArray(0).toResponseBody())
                        .build()
                }
            }
            val call = RoomServiceClient.createClient("http://localhost:7880", "key", "secret", http).listRooms()
            val token = call.request().header("Authorization")!!.removePrefix("Bearer ")
            call.execute()

            assertContains(logs, "Authorization: ██")
            assertFalse(logs.contains(token))
        } finally {
            logger.removeHandler(handler)
        }
    }

    @Test
    fun requestTokensAreShortLived() {
        val api = LiveKitAPI.createClient("http://localhost:7880", "key", "secret", failover = false)
        val requests = mapOf(
            "room" to api.room.listRooms().request(),
            "egress" to api.egress.listEgress().request(),
            "ingress" to api.ingress.listIngress().request(),
            "sip" to api.sip.listSipInboundTrunk().request(),
            "agentDispatch" to api.agentDispatch.listDispatch("room").request(),
        )

        requests.forEach { (name, request) ->
            val token = request.header("Authorization")!!.removePrefix("Bearer ")
            val remaining = JWT.decode(token).expiresAt.time - System.currentTimeMillis()
            assertTrue(remaining <= TimeUnit.MINUTES.toMillis(10), "$name token is valid for $remaining ms")
        }
    }
}
