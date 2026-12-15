package com.timr.api.apis;

import com.timr.api.ApiClient;

import com.timr.api.models.AccountBookingType;
import com.timr.api.models.AccountBookingsPage;
import com.timr.api.models.AccountBookingsSortColumn;
import com.timr.api.models.Error;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;
import com.timr.api.models.SortDirection;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Arrays;
import java.util.stream.Collectors;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient.ResponseSpec;
import org.springframework.web.client.RestClientResponseException;

@SuppressWarnings("doclint:missing")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen")
public class AccountBookingApi {
    private ApiClient apiClient;

    public AccountBookingApi() {
        this(new ApiClient());
    }

    public AccountBookingApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * get time accounts bookings
     * Retrieves all time account bookings which are authorized to the calling entity
     * <p><b>200</b> - search results matching criteria
     * <p><b>400</b> - Bad Request
     * @param types pass one or more time account booking type to retrieve only entries having this type
     * @param users pass one or more user ids to restrict entries based on the user they are associated to
     * @param bookingDateFrom pass booking_date_from to show all time account bookings having their booking date on or after defined day
     * @param bookingDateTo pass booking_date_to to show all time account bookings having their booking date entered on or before defined day
     * @param pageToken Token for retrieving the next page. This token is provided in the response of the previous page as next_page_token
     * @param limit optionally, pass a value to change the maximum number of entries returned in a single page (at max 500).
     * @param sortDirection optionally, pass a direction in which the entries returned will be sorted in
     * @param sortBy The sortBy parameter
     * @return AccountBookingsPage
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec fetchAccountBookingsRequestCreation(@Nullable List<AccountBookingType> types, @Nullable List<String> users, @Nullable LocalDate bookingDateFrom, @Nullable LocalDate bookingDateTo, @Nullable String pageToken, @Nullable Integer limit, @Nullable SortDirection sortDirection, @Nullable AccountBookingsSortColumn sortBy) throws RestClientResponseException {
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<>();

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "types", types));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "users", users));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "booking_date_from", bookingDateFrom));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "booking_date_to", bookingDateTo));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "page_token", pageToken));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort_direction", sortDirection));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort_by", sortBy));

        final String[] localVarAccepts = { 
            "application/json", "application/problem+json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<AccountBookingsPage> localVarReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/account-bookings", HttpMethod.GET, pathParams, localVarQueryParams, null, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * get time accounts bookings
     * Retrieves all time account bookings which are authorized to the calling entity
     * <p><b>200</b> - search results matching criteria
     * <p><b>400</b> - Bad Request
     * @param types pass one or more time account booking type to retrieve only entries having this type
     * @param users pass one or more user ids to restrict entries based on the user they are associated to
     * @param bookingDateFrom pass booking_date_from to show all time account bookings having their booking date on or after defined day
     * @param bookingDateTo pass booking_date_to to show all time account bookings having their booking date entered on or before defined day
     * @param pageToken Token for retrieving the next page. This token is provided in the response of the previous page as next_page_token
     * @param limit optionally, pass a value to change the maximum number of entries returned in a single page (at max 500).
     * @param sortDirection optionally, pass a direction in which the entries returned will be sorted in
     * @param sortBy The sortBy parameter
     * @return AccountBookingsPage
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public AccountBookingsPage fetchAccountBookings(@Nullable List<AccountBookingType> types, @Nullable List<String> users, @Nullable LocalDate bookingDateFrom, @Nullable LocalDate bookingDateTo, @Nullable String pageToken, @Nullable Integer limit, @Nullable SortDirection sortDirection, @Nullable AccountBookingsSortColumn sortBy) throws RestClientResponseException {
        ParameterizedTypeReference<AccountBookingsPage> localVarReturnType = new ParameterizedTypeReference<>() {};
        return fetchAccountBookingsRequestCreation(types, users, bookingDateFrom, bookingDateTo, pageToken, limit, sortDirection, sortBy).body(localVarReturnType);
    }

    /**
     * get time accounts bookings
     * Retrieves all time account bookings which are authorized to the calling entity
     * <p><b>200</b> - search results matching criteria
     * <p><b>400</b> - Bad Request
     * @param types pass one or more time account booking type to retrieve only entries having this type
     * @param users pass one or more user ids to restrict entries based on the user they are associated to
     * @param bookingDateFrom pass booking_date_from to show all time account bookings having their booking date on or after defined day
     * @param bookingDateTo pass booking_date_to to show all time account bookings having their booking date entered on or before defined day
     * @param pageToken Token for retrieving the next page. This token is provided in the response of the previous page as next_page_token
     * @param limit optionally, pass a value to change the maximum number of entries returned in a single page (at max 500).
     * @param sortDirection optionally, pass a direction in which the entries returned will be sorted in
     * @param sortBy The sortBy parameter
     * @return ResponseEntity&lt;AccountBookingsPage&gt;
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AccountBookingsPage> fetchAccountBookingsWithHttpInfo(@Nullable List<AccountBookingType> types, @Nullable List<String> users, @Nullable LocalDate bookingDateFrom, @Nullable LocalDate bookingDateTo, @Nullable String pageToken, @Nullable Integer limit, @Nullable SortDirection sortDirection, @Nullable AccountBookingsSortColumn sortBy) throws RestClientResponseException {
        ParameterizedTypeReference<AccountBookingsPage> localVarReturnType = new ParameterizedTypeReference<>() {};
        return fetchAccountBookingsRequestCreation(types, users, bookingDateFrom, bookingDateTo, pageToken, limit, sortDirection, sortBy).toEntity(localVarReturnType);
    }

    /**
     * get time accounts bookings
     * Retrieves all time account bookings which are authorized to the calling entity
     * <p><b>200</b> - search results matching criteria
     * <p><b>400</b> - Bad Request
     * @param types pass one or more time account booking type to retrieve only entries having this type
     * @param users pass one or more user ids to restrict entries based on the user they are associated to
     * @param bookingDateFrom pass booking_date_from to show all time account bookings having their booking date on or after defined day
     * @param bookingDateTo pass booking_date_to to show all time account bookings having their booking date entered on or before defined day
     * @param pageToken Token for retrieving the next page. This token is provided in the response of the previous page as next_page_token
     * @param limit optionally, pass a value to change the maximum number of entries returned in a single page (at max 500).
     * @param sortDirection optionally, pass a direction in which the entries returned will be sorted in
     * @param sortBy The sortBy parameter
     * @return ResponseSpec
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec fetchAccountBookingsWithResponseSpec(@Nullable List<AccountBookingType> types, @Nullable List<String> users, @Nullable LocalDate bookingDateFrom, @Nullable LocalDate bookingDateTo, @Nullable String pageToken, @Nullable Integer limit, @Nullable SortDirection sortDirection, @Nullable AccountBookingsSortColumn sortBy) throws RestClientResponseException {
        return fetchAccountBookingsRequestCreation(types, users, bookingDateFrom, bookingDateTo, pageToken, limit, sortDirection, sortBy);
    }
}
