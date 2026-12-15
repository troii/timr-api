package com.timr.api;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.timr.api.models.AccountBooking;
import com.timr.api.models.AccountBookingType;
import com.timr.api.models.AccountBookingsPage;
import com.timr.api.models.AccountsBalance;
import com.timr.api.models.AccountsInitialization;
import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;

import java.nio.file.Path;
import java.time.OffsetDateTime;
import java.text.DateFormat;
import java.lang.reflect.Modifier;
import java.util.List;
import org.springframework.web.client.RestTemplate;

import tools.jackson.databind.exc.InvalidTypeIdException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ApiClientJackson3Test {

    private final tools.jackson.databind.json.JsonMapper mapper =
            ApiClient.createDefaultMapper(ApiClient.createDefaultDateFormat());

    @Test
    @SuppressWarnings("removal")
    void exposesRestTemplateOnlyThroughConstructorInjection() throws Exception {
        var mapperFactory = ApiClient.class.getDeclaredMethod("createDefaultMapper", DateFormat.class);
        var restTemplateConstructor = ApiClient.class.getDeclaredConstructor(RestTemplate.class);

        assertFalse(Modifier.isPublic(mapperFactory.getModifiers()));
        assertTrue(Modifier.isPublic(restTemplateConstructor.getModifiers()));
        assertThrows(NoSuchMethodException.class, () -> ApiClient.class.getMethod("getRestTemplate"));
    }

    @Test
    void preservesJsonNullableUndefinedNullAndValueStates() throws Exception {
        var undefined = mapper.readValue("{}", NullablePayload.class);
        var explicitNull = mapper.readValue("{\"value\":null}", NullablePayload.class);
        var present = mapper.readValue("{\"value\":\"timr\"}", NullablePayload.class);

        assertFalse(undefined.value.isPresent());
        assertTrue(explicitNull.value.isPresent());
        assertNull(explicitNull.value.get());
        assertEquals("timr", present.value.get());

        assertEquals("{}", mapper.writeValueAsString(undefined));
        assertEquals("{\"value\":null}", mapper.writeValueAsString(explicitNull));
        assertEquals("{\"value\":\"timr\"}", mapper.writeValueAsString(present));
    }

    @Test
    void preservesRfc3339OffsetWhenReadingAndWriting() throws Exception {
        var input = "2023-10-10T12:00:00.123+02:00";

        var payload = mapper.readValue("{\"value\":\"" + input + "\"}", DateTimePayload.class);

        assertEquals(OffsetDateTime.parse(input), payload.value);
        assertEquals("{\"value\":\"" + input + "\"}", mapper.writeValueAsString(payload));
    }

    @Test
    void decodesMixedAccountBookingsUsingBookingType() {
        var fixture = Path.of("../test-fixtures/account-bookings.json").toFile();
        var page = mapper.readValue(fixture, AccountBookingsPage.class);

        assertEquals(4, page.getData().size());
        var balance = assertInstanceOf(AccountsBalance.class, page.getData().get(0));
        assertEquals("b1", balance.getId());
        assertEquals(3, balance.getWorkFromHomeDaysFull());

        var expectedTypes = List.of(AccountBookingType.INITIALIZATION, AccountBookingType.RE_ENTRY, AccountBookingType.USER_ENTRY);
        var initializationBookings = page.getData().subList(1, 4)
                .stream()
                .map(booking -> assertInstanceOf(AccountsInitialization.class, booking))
                .toList();
        assertEquals(expectedTypes, initializationBookings.stream().map(AccountsInitialization::getBookingType).toList());
    }

    @Test
    void rejectsUnknownAccountBookingType() {
        var failure = assertThrows(InvalidTypeIdException.class, () -> mapper.readValue("""
                {"booking_type":"future_booking"}
                """, AccountBooking.class));
        assertEquals("future_booking", failure.getTypeId());
    }

    @Test
    void rejectsAccountBookingWithoutBookingType() {
        var failure = assertThrows(InvalidTypeIdException.class, () -> mapper.readValue("{}", AccountBooking.class));
        assertNull(failure.getTypeId());
    }

    static final class NullablePayload {
        @JsonProperty("value")
        public JsonNullable<String> value = JsonNullable.undefined();
    }

    static final class DateTimePayload {
        @JsonProperty("value")
        public OffsetDateTime value;
    }
}
