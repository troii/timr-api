package com.timr.api

import com.google.gson.JsonParseException
import com.google.gson.JsonParser
import com.timr.api.apis.AccountBookingApi
import com.timr.api.apis.UserApi
import com.timr.api.infrastructure.ApiClient
import com.timr.api.infrastructure.Serializer
import com.timr.api.models.AccountBooking
import com.timr.api.models.AccountBookingType
import com.timr.api.models.AccountsBalance
import com.timr.api.models.AccountsInitialization
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.nio.file.Files
import java.nio.file.Path

class ApiSmokeTest {

    private lateinit var server: MockWebServer

    @BeforeEach
    fun startServer() {
        server = MockWebServer()
        server.start()
        ApiClient.accessToken = "token-abc"
    }

    @AfterEach
    fun stopServer() {
        ApiClient.accessToken = null
        server.shutdown()
    }

    @Test
    fun `authenticated request reaches the endpoint and decodes its response`() = runBlocking {
        server.enqueue(
            MockResponse()
                .setResponseCode(200)
                .addHeader("Content-Type", "application/json")
                .setBody(Files.readString(Path.of("..", "test-fixtures", "user.json")))
        )

        val user = UserApi(server.url("/").toString()).getUser("user123")

        assertEquals("user123", user.id)
        assertEquals("John Doe", user.fullname)

        val request = server.takeRequest()
        assertEquals("GET", request.method)
        assertEquals("/users/user123", request.path)
        assertEquals("Bearer token-abc", request.getHeader("Authorization")?.trim())
    }

    @Test
    fun `booking response dispatches on booking type and preserves aliases`() = runBlocking {
        val fixture = Files.readString(Path.of("..", "test-fixtures", "account-bookings.json"))
        server.enqueue(MockResponse().addHeader("Content-Type", "application/json").setBody(fixture))

        val page = AccountBookingApi(server.url("/").toString()).fetchAccountBookings()

        assertEquals(4, page.data.size)
        val (balance, initialization, reEntry, userEntry) = page.data
        assertEquals(3, assertInstanceOf(AccountsBalance::class.java, balance).workFromHomeDaysFull)
        assertEquals(AccountBookingType.INITIALIZATION, assertInstanceOf(AccountsInitialization::class.java, initialization).bookingType)
        assertEquals(AccountBookingType.RE_ENTRY, assertInstanceOf(AccountsInitialization::class.java, reEntry).bookingType)
        assertEquals(AccountBookingType.USER_ENTRY, assertInstanceOf(AccountsInitialization::class.java, userEntry).bookingType)

        val encoded = Serializer.gson.toJson(page)
        val bookingTypes = JsonParser.parseString(encoded).asJsonObject.getAsJsonArray("data").map {
            it.asJsonObject.get("booking_type").asString
        }
        assertEquals(listOf("balance", "initialization", "re_entry", "user_entry"), bookingTypes)
    }

    @Test
    fun `booking decoder rejects invalid booking types`() {
        val gson = Serializer.gson
        for (input in listOf("{}", """{"booking_type":"future_booking"}""", """{"booking_type":17}""")) {
            assertThrows(JsonParseException::class.java) { gson.fromJson(input, AccountBooking::class.java) }
        }
    }
}
