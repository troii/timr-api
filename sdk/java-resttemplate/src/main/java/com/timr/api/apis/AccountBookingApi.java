package com.timr.api.apis;

import com.timr.api.ApiClient;
import com.timr.api.BaseApi;

import com.timr.api.models.AccountBookingType;
import com.timr.api.models.AccountBookingsPage;
import com.timr.api.models.AccountBookingsSortColumn;
import com.timr.api.models.Error;
import java.time.LocalDate;
import com.timr.api.models.SortDirection;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@SuppressWarnings("doclint:missing")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen")
@Component("com.timr.api.apis.AccountBookingApi")
public class AccountBookingApi extends BaseApi {

    public AccountBookingApi() {
        super(new ApiClient());
    }

    @Autowired
    public AccountBookingApi(ApiClient apiClient) {
        super(apiClient);
    }

    /**
     * get time accounts bookings
     * Retrieves all time account bookings which are authorized to the calling entity
     * <p><b>200</b> - search results matching criteria
     * <p><b>400</b> - Bad Request
     * @param types pass one or more time account booking type to retrieve only entries having this type (optional)
     * @param users pass one or more user ids to restrict entries based on the user they are associated to (optional)
     * @param bookingDateFrom pass booking_date_from to show all time account bookings having their booking date on or after defined day (optional)
     * @param bookingDateTo pass booking_date_to to show all time account bookings having their booking date entered on or before defined day (optional)
     * @param pageToken Token for retrieving the next page. This token is provided in the response of the previous page as next_page_token (optional)
     * @param limit optionally, pass a value to change the maximum number of entries returned in a single page (at max 500). (optional, default to 20)
     * @param sortDirection optionally, pass a direction in which the entries returned will be sorted in (optional, default to asc)
     * @param sortBy  (optional)
     * @return AccountBookingsPage
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AccountBookingsPage fetchAccountBookings(@jakarta.annotation.Nullable List<AccountBookingType> types, @jakarta.annotation.Nullable List<String> users, @jakarta.annotation.Nullable LocalDate bookingDateFrom, @jakarta.annotation.Nullable LocalDate bookingDateTo, @jakarta.annotation.Nullable String pageToken, @jakarta.annotation.Nullable Integer limit, @jakarta.annotation.Nullable SortDirection sortDirection, @jakarta.annotation.Nullable AccountBookingsSortColumn sortBy) throws RestClientException {
        return fetchAccountBookingsWithHttpInfo(types, users, bookingDateFrom, bookingDateTo, pageToken, limit, sortDirection, sortBy).getBody();
    }

    /**
     * get time accounts bookings
     * Retrieves all time account bookings which are authorized to the calling entity
     * <p><b>200</b> - search results matching criteria
     * <p><b>400</b> - Bad Request
     * @param types pass one or more time account booking type to retrieve only entries having this type (optional)
     * @param users pass one or more user ids to restrict entries based on the user they are associated to (optional)
     * @param bookingDateFrom pass booking_date_from to show all time account bookings having their booking date on or after defined day (optional)
     * @param bookingDateTo pass booking_date_to to show all time account bookings having their booking date entered on or before defined day (optional)
     * @param pageToken Token for retrieving the next page. This token is provided in the response of the previous page as next_page_token (optional)
     * @param limit optionally, pass a value to change the maximum number of entries returned in a single page (at max 500). (optional, default to 20)
     * @param sortDirection optionally, pass a direction in which the entries returned will be sorted in (optional, default to asc)
     * @param sortBy  (optional)
     * @return ResponseEntity&lt;AccountBookingsPage&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AccountBookingsPage> fetchAccountBookingsWithHttpInfo(@jakarta.annotation.Nullable List<AccountBookingType> types, @jakarta.annotation.Nullable List<String> users, @jakarta.annotation.Nullable LocalDate bookingDateFrom, @jakarta.annotation.Nullable LocalDate bookingDateTo, @jakarta.annotation.Nullable String pageToken, @jakarta.annotation.Nullable Integer limit, @jakarta.annotation.Nullable SortDirection sortDirection, @jakarta.annotation.Nullable AccountBookingsSortColumn sortBy) throws RestClientException {
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<>();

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
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<AccountBookingsPage> localReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/account-bookings", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, null, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }

    @Override
    public <T> ResponseEntity<T> invokeAPI(String url, HttpMethod method, Object request, ParameterizedTypeReference<T> returnType) throws RestClientException {
        String localVarPath = url.replace(apiClient.getBasePath(), "");

        final Map<String, Object> uriVariables = new HashMap<>();
        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/json", "application/problem+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        return apiClient.invokeAPI(localVarPath, method, uriVariables, localVarQueryParams, request, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, returnType);
    }
}
