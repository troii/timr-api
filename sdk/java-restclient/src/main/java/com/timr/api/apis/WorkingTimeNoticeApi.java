package com.timr.api.apis;

import com.timr.api.ApiClient;

import com.timr.api.models.Error;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;
import java.time.OffsetDateTime;
import com.timr.api.models.SortDirection;
import java.net.URI;
import com.timr.api.models.WorkingTimeNotice;
import com.timr.api.models.WorkingTimeNoticeCreate;
import com.timr.api.models.WorkingTimeNoticePage;
import com.timr.api.models.WorkingTimeNoticeUpdate;
import com.timr.api.models.WorkingTimeNoticesSortColumn;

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
public class WorkingTimeNoticeApi {
    private ApiClient apiClient;

    public WorkingTimeNoticeApi() {
        this(new ApiClient());
    }

    public WorkingTimeNoticeApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Create a Working Time Notice
     * Creates a Working Time Notice from the data in the request body. Users can create notices for themselves if the Working Time Type allows it, team leaders and administrators for the users they are responsible for. Working Time Types whose notices have to be requested are rejected, as are archived ones. Requires the Working Time Notices feature. 
     * <p><b>201</b> - The created Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Content
     * @param workingTimeNoticeCreate Working Time Notice entity
     * @return WorkingTimeNotice
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec createWorkingTimeNoticeRequestCreation(WorkingTimeNoticeCreate workingTimeNoticeCreate) throws RestClientResponseException {
        // verify the required parameter 'workingTimeNoticeCreate' is set
        if (workingTimeNoticeCreate == null) {
            throw new RestClientResponseException("Missing the required parameter 'workingTimeNoticeCreate' when calling createWorkingTimeNotice", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<>();

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/json", "application/problem+json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<WorkingTimeNotice> localVarReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices", HttpMethod.POST, pathParams, localVarQueryParams, workingTimeNoticeCreate, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Create a Working Time Notice
     * Creates a Working Time Notice from the data in the request body. Users can create notices for themselves if the Working Time Type allows it, team leaders and administrators for the users they are responsible for. Working Time Types whose notices have to be requested are rejected, as are archived ones. Requires the Working Time Notices feature. 
     * <p><b>201</b> - The created Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Content
     * @param workingTimeNoticeCreate Working Time Notice entity
     * @return WorkingTimeNotice
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public WorkingTimeNotice createWorkingTimeNotice(WorkingTimeNoticeCreate workingTimeNoticeCreate) throws RestClientResponseException {
        ParameterizedTypeReference<WorkingTimeNotice> localVarReturnType = new ParameterizedTypeReference<>() {};
        return createWorkingTimeNoticeRequestCreation(workingTimeNoticeCreate).body(localVarReturnType);
    }

    /**
     * Create a Working Time Notice
     * Creates a Working Time Notice from the data in the request body. Users can create notices for themselves if the Working Time Type allows it, team leaders and administrators for the users they are responsible for. Working Time Types whose notices have to be requested are rejected, as are archived ones. Requires the Working Time Notices feature. 
     * <p><b>201</b> - The created Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Content
     * @param workingTimeNoticeCreate Working Time Notice entity
     * @return ResponseEntity&lt;WorkingTimeNotice&gt;
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WorkingTimeNotice> createWorkingTimeNoticeWithHttpInfo(WorkingTimeNoticeCreate workingTimeNoticeCreate) throws RestClientResponseException {
        ParameterizedTypeReference<WorkingTimeNotice> localVarReturnType = new ParameterizedTypeReference<>() {};
        return createWorkingTimeNoticeRequestCreation(workingTimeNoticeCreate).toEntity(localVarReturnType);
    }

    /**
     * Create a Working Time Notice
     * Creates a Working Time Notice from the data in the request body. Users can create notices for themselves if the Working Time Type allows it, team leaders and administrators for the users they are responsible for. Working Time Types whose notices have to be requested are rejected, as are archived ones. Requires the Working Time Notices feature. 
     * <p><b>201</b> - The created Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Content
     * @param workingTimeNoticeCreate Working Time Notice entity
     * @return ResponseSpec
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec createWorkingTimeNoticeWithResponseSpec(WorkingTimeNoticeCreate workingTimeNoticeCreate) throws RestClientResponseException {
        return createWorkingTimeNoticeRequestCreation(workingTimeNoticeCreate);
    }

    /**
     * Delete a Working Time Notice
     * Deletes the Working Time Notice. Notices created from an approved notice request can only be deleted through their request. Requires the Working Time Notices feature. 
     * <p><b>204</b> - Deleted. No content is returned.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice.
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec deleteWorkingTimeNoticeRequestCreation(String id) throws RestClientResponseException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new RestClientResponseException("Missing the required parameter 'id' when calling deleteWorkingTimeNotice", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<>();

        pathParams.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/problem+json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices/{id}", HttpMethod.DELETE, pathParams, localVarQueryParams, null, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Delete a Working Time Notice
     * Deletes the Working Time Notice. Notices created from an approved notice request can only be deleted through their request. Requires the Working Time Notices feature. 
     * <p><b>204</b> - Deleted. No content is returned.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice.
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public void deleteWorkingTimeNotice(String id) throws RestClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<>() {};
        deleteWorkingTimeNoticeRequestCreation(id).body(localVarReturnType);
    }

    /**
     * Delete a Working Time Notice
     * Deletes the Working Time Notice. Notices created from an approved notice request can only be deleted through their request. Requires the Working Time Notices feature. 
     * <p><b>204</b> - Deleted. No content is returned.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice.
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteWorkingTimeNoticeWithHttpInfo(String id) throws RestClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<>() {};
        return deleteWorkingTimeNoticeRequestCreation(id).toEntity(localVarReturnType);
    }

    /**
     * Delete a Working Time Notice
     * Deletes the Working Time Notice. Notices created from an approved notice request can only be deleted through their request. Requires the Working Time Notices feature. 
     * <p><b>204</b> - Deleted. No content is returned.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice.
     * @return ResponseSpec
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec deleteWorkingTimeNoticeWithResponseSpec(String id) throws RestClientResponseException {
        return deleteWorkingTimeNoticeRequestCreation(id);
    }

    /**
     * List Working Time Notices
     * Lists the Working Time Notices the authenticated user or API token can access. Requires the Working Time Notices feature. 
     * <p><b>200</b> - Page of Working Time Notices.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * @param from Only return Working Time Notices that cover any part of this day or a later day.
     * @param to Only return Working Time Notices that cover any part of this day or an earlier day.
     * @param lastModifiedAfter Only return entries modified after this instant.
     * @param workingTimeTypes Only return entries of these Working Time Types.
     * @param users Only return entries belonging to these users.
     * @param pageToken Token identifying the page to return. Take it from the &#39;next_page_token&#39; field of the previous response.
     * @param limit Maximum number of entries per page. Values above 500 are capped at 500.
     * @param sortDirection Direction to sort the entries in.
     * @param sortBy Property to sort the entries by.
     * @return WorkingTimeNoticePage
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec fetchWorkingTimeNoticesRequestCreation(@Nullable LocalDate from, @Nullable LocalDate to, @Nullable OffsetDateTime lastModifiedAfter, @Nullable List<String> workingTimeTypes, @Nullable List<String> users, @Nullable String pageToken, @Nullable Integer limit, @Nullable SortDirection sortDirection, @Nullable WorkingTimeNoticesSortColumn sortBy) throws RestClientResponseException {
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<>();

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "to", to));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "last_modified_after", lastModifiedAfter));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "working_time_types", workingTimeTypes));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "users", users));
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

        ParameterizedTypeReference<WorkingTimeNoticePage> localVarReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices", HttpMethod.GET, pathParams, localVarQueryParams, null, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * List Working Time Notices
     * Lists the Working Time Notices the authenticated user or API token can access. Requires the Working Time Notices feature. 
     * <p><b>200</b> - Page of Working Time Notices.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * @param from Only return Working Time Notices that cover any part of this day or a later day.
     * @param to Only return Working Time Notices that cover any part of this day or an earlier day.
     * @param lastModifiedAfter Only return entries modified after this instant.
     * @param workingTimeTypes Only return entries of these Working Time Types.
     * @param users Only return entries belonging to these users.
     * @param pageToken Token identifying the page to return. Take it from the &#39;next_page_token&#39; field of the previous response.
     * @param limit Maximum number of entries per page. Values above 500 are capped at 500.
     * @param sortDirection Direction to sort the entries in.
     * @param sortBy Property to sort the entries by.
     * @return WorkingTimeNoticePage
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public WorkingTimeNoticePage fetchWorkingTimeNotices(@Nullable LocalDate from, @Nullable LocalDate to, @Nullable OffsetDateTime lastModifiedAfter, @Nullable List<String> workingTimeTypes, @Nullable List<String> users, @Nullable String pageToken, @Nullable Integer limit, @Nullable SortDirection sortDirection, @Nullable WorkingTimeNoticesSortColumn sortBy) throws RestClientResponseException {
        ParameterizedTypeReference<WorkingTimeNoticePage> localVarReturnType = new ParameterizedTypeReference<>() {};
        return fetchWorkingTimeNoticesRequestCreation(from, to, lastModifiedAfter, workingTimeTypes, users, pageToken, limit, sortDirection, sortBy).body(localVarReturnType);
    }

    /**
     * List Working Time Notices
     * Lists the Working Time Notices the authenticated user or API token can access. Requires the Working Time Notices feature. 
     * <p><b>200</b> - Page of Working Time Notices.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * @param from Only return Working Time Notices that cover any part of this day or a later day.
     * @param to Only return Working Time Notices that cover any part of this day or an earlier day.
     * @param lastModifiedAfter Only return entries modified after this instant.
     * @param workingTimeTypes Only return entries of these Working Time Types.
     * @param users Only return entries belonging to these users.
     * @param pageToken Token identifying the page to return. Take it from the &#39;next_page_token&#39; field of the previous response.
     * @param limit Maximum number of entries per page. Values above 500 are capped at 500.
     * @param sortDirection Direction to sort the entries in.
     * @param sortBy Property to sort the entries by.
     * @return ResponseEntity&lt;WorkingTimeNoticePage&gt;
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WorkingTimeNoticePage> fetchWorkingTimeNoticesWithHttpInfo(@Nullable LocalDate from, @Nullable LocalDate to, @Nullable OffsetDateTime lastModifiedAfter, @Nullable List<String> workingTimeTypes, @Nullable List<String> users, @Nullable String pageToken, @Nullable Integer limit, @Nullable SortDirection sortDirection, @Nullable WorkingTimeNoticesSortColumn sortBy) throws RestClientResponseException {
        ParameterizedTypeReference<WorkingTimeNoticePage> localVarReturnType = new ParameterizedTypeReference<>() {};
        return fetchWorkingTimeNoticesRequestCreation(from, to, lastModifiedAfter, workingTimeTypes, users, pageToken, limit, sortDirection, sortBy).toEntity(localVarReturnType);
    }

    /**
     * List Working Time Notices
     * Lists the Working Time Notices the authenticated user or API token can access. Requires the Working Time Notices feature. 
     * <p><b>200</b> - Page of Working Time Notices.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * @param from Only return Working Time Notices that cover any part of this day or a later day.
     * @param to Only return Working Time Notices that cover any part of this day or an earlier day.
     * @param lastModifiedAfter Only return entries modified after this instant.
     * @param workingTimeTypes Only return entries of these Working Time Types.
     * @param users Only return entries belonging to these users.
     * @param pageToken Token identifying the page to return. Take it from the &#39;next_page_token&#39; field of the previous response.
     * @param limit Maximum number of entries per page. Values above 500 are capped at 500.
     * @param sortDirection Direction to sort the entries in.
     * @param sortBy Property to sort the entries by.
     * @return ResponseSpec
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec fetchWorkingTimeNoticesWithResponseSpec(@Nullable LocalDate from, @Nullable LocalDate to, @Nullable OffsetDateTime lastModifiedAfter, @Nullable List<String> workingTimeTypes, @Nullable List<String> users, @Nullable String pageToken, @Nullable Integer limit, @Nullable SortDirection sortDirection, @Nullable WorkingTimeNoticesSortColumn sortBy) throws RestClientResponseException {
        return fetchWorkingTimeNoticesRequestCreation(from, to, lastModifiedAfter, workingTimeTypes, users, pageToken, limit, sortDirection, sortBy);
    }

    /**
     * Get a Working Time Notice
     * Returns a single Working Time Notice by its ID. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The requested Working Time Notice.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id ID of the Working Time Notice.
     * @return WorkingTimeNotice
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getWorkingTimeNoticeRequestCreation(String id) throws RestClientResponseException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new RestClientResponseException("Missing the required parameter 'id' when calling getWorkingTimeNotice", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<>();

        pathParams.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/json", "application/problem+json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<WorkingTimeNotice> localVarReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices/{id}", HttpMethod.GET, pathParams, localVarQueryParams, null, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Get a Working Time Notice
     * Returns a single Working Time Notice by its ID. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The requested Working Time Notice.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id ID of the Working Time Notice.
     * @return WorkingTimeNotice
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public WorkingTimeNotice getWorkingTimeNotice(String id) throws RestClientResponseException {
        ParameterizedTypeReference<WorkingTimeNotice> localVarReturnType = new ParameterizedTypeReference<>() {};
        return getWorkingTimeNoticeRequestCreation(id).body(localVarReturnType);
    }

    /**
     * Get a Working Time Notice
     * Returns a single Working Time Notice by its ID. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The requested Working Time Notice.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id ID of the Working Time Notice.
     * @return ResponseEntity&lt;WorkingTimeNotice&gt;
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WorkingTimeNotice> getWorkingTimeNoticeWithHttpInfo(String id) throws RestClientResponseException {
        ParameterizedTypeReference<WorkingTimeNotice> localVarReturnType = new ParameterizedTypeReference<>() {};
        return getWorkingTimeNoticeRequestCreation(id).toEntity(localVarReturnType);
    }

    /**
     * Get a Working Time Notice
     * Returns a single Working Time Notice by its ID. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The requested Working Time Notice.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id ID of the Working Time Notice.
     * @return ResponseSpec
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getWorkingTimeNoticeWithResponseSpec(String id) throws RestClientResponseException {
        return getWorkingTimeNoticeRequestCreation(id);
    }

    /**
     * Update a Working Time Notice
     * Updates the Working Time Notice with the fields present in the request body. Fields that are omitted stay unchanged. The user of a notice cannot be changed. Notices created from an approved notice request can only be changed through their request. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The updated Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice.
     * @param workingTimeNoticeUpdate Working Time Notice entity
     * @return WorkingTimeNotice
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec updateWorkingTimeNoticeRequestCreation(String id, WorkingTimeNoticeUpdate workingTimeNoticeUpdate) throws RestClientResponseException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new RestClientResponseException("Missing the required parameter 'id' when calling updateWorkingTimeNotice", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'workingTimeNoticeUpdate' is set
        if (workingTimeNoticeUpdate == null) {
            throw new RestClientResponseException("Missing the required parameter 'workingTimeNoticeUpdate' when calling updateWorkingTimeNotice", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<>();

        pathParams.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/json", "application/problem+json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<WorkingTimeNotice> localVarReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices/{id}", HttpMethod.PATCH, pathParams, localVarQueryParams, workingTimeNoticeUpdate, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Update a Working Time Notice
     * Updates the Working Time Notice with the fields present in the request body. Fields that are omitted stay unchanged. The user of a notice cannot be changed. Notices created from an approved notice request can only be changed through their request. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The updated Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice.
     * @param workingTimeNoticeUpdate Working Time Notice entity
     * @return WorkingTimeNotice
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public WorkingTimeNotice updateWorkingTimeNotice(String id, WorkingTimeNoticeUpdate workingTimeNoticeUpdate) throws RestClientResponseException {
        ParameterizedTypeReference<WorkingTimeNotice> localVarReturnType = new ParameterizedTypeReference<>() {};
        return updateWorkingTimeNoticeRequestCreation(id, workingTimeNoticeUpdate).body(localVarReturnType);
    }

    /**
     * Update a Working Time Notice
     * Updates the Working Time Notice with the fields present in the request body. Fields that are omitted stay unchanged. The user of a notice cannot be changed. Notices created from an approved notice request can only be changed through their request. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The updated Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice.
     * @param workingTimeNoticeUpdate Working Time Notice entity
     * @return ResponseEntity&lt;WorkingTimeNotice&gt;
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WorkingTimeNotice> updateWorkingTimeNoticeWithHttpInfo(String id, WorkingTimeNoticeUpdate workingTimeNoticeUpdate) throws RestClientResponseException {
        ParameterizedTypeReference<WorkingTimeNotice> localVarReturnType = new ParameterizedTypeReference<>() {};
        return updateWorkingTimeNoticeRequestCreation(id, workingTimeNoticeUpdate).toEntity(localVarReturnType);
    }

    /**
     * Update a Working Time Notice
     * Updates the Working Time Notice with the fields present in the request body. Fields that are omitted stay unchanged. The user of a notice cannot be changed. Notices created from an approved notice request can only be changed through their request. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The updated Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice.
     * @param workingTimeNoticeUpdate Working Time Notice entity
     * @return ResponseSpec
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec updateWorkingTimeNoticeWithResponseSpec(String id, WorkingTimeNoticeUpdate workingTimeNoticeUpdate) throws RestClientResponseException {
        return updateWorkingTimeNoticeRequestCreation(id, workingTimeNoticeUpdate);
    }
}
