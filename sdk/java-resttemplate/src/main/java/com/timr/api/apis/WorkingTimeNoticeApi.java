package com.timr.api.apis;

import com.timr.api.ApiClient;
import com.timr.api.BaseApi;

import com.timr.api.models.Error;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import com.timr.api.models.SortDirection;
import java.net.URI;
import com.timr.api.models.WorkingTimeNotice;
import com.timr.api.models.WorkingTimeNoticeCreate;
import com.timr.api.models.WorkingTimeNoticePage;
import com.timr.api.models.WorkingTimeNoticeUpdate;
import com.timr.api.models.WorkingTimeNoticesSortColumn;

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
@Component("com.timr.api.apis.WorkingTimeNoticeApi")
public class WorkingTimeNoticeApi extends BaseApi {

    public WorkingTimeNoticeApi() {
        super(new ApiClient());
    }

    @Autowired
    public WorkingTimeNoticeApi(ApiClient apiClient) {
        super(apiClient);
    }

    /**
     * Create a Working Time Notice
     * Creates a Working Time Notice from the data in the request body. Users can create notices for themselves if the Working Time Type allows it, team leaders and administrators for the users they are responsible for. Working Time Types whose notices have to be requested are rejected, as are archived ones. Requires the Working Time Notices feature. 
     * <p><b>201</b> - The created Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Content
     * @param workingTimeNoticeCreate Working Time Notice entity (required)
     * @return WorkingTimeNotice
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public WorkingTimeNotice createWorkingTimeNotice(@jakarta.annotation.Nonnull WorkingTimeNoticeCreate workingTimeNoticeCreate) throws RestClientException {
        return createWorkingTimeNoticeWithHttpInfo(workingTimeNoticeCreate).getBody();
    }

    /**
     * Create a Working Time Notice
     * Creates a Working Time Notice from the data in the request body. Users can create notices for themselves if the Working Time Type allows it, team leaders and administrators for the users they are responsible for. Working Time Types whose notices have to be requested are rejected, as are archived ones. Requires the Working Time Notices feature. 
     * <p><b>201</b> - The created Working Time Notice.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Content
     * @param workingTimeNoticeCreate Working Time Notice entity (required)
     * @return ResponseEntity&lt;WorkingTimeNotice&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WorkingTimeNotice> createWorkingTimeNoticeWithHttpInfo(@jakarta.annotation.Nonnull WorkingTimeNoticeCreate workingTimeNoticeCreate) throws RestClientException {
        
        // verify the required parameter 'workingTimeNoticeCreate' is set
        if (workingTimeNoticeCreate == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'workingTimeNoticeCreate' when calling createWorkingTimeNotice");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/json", "application/problem+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<WorkingTimeNotice> localReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, workingTimeNoticeCreate, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete a Working Time Notice
     * Deletes the Working Time Notice. Notices created from an approved notice request can only be deleted through their request. Requires the Working Time Notices feature. 
     * <p><b>204</b> - Deleted. No content is returned.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteWorkingTimeNotice(@jakarta.annotation.Nonnull String id) throws RestClientException {
        deleteWorkingTimeNoticeWithHttpInfo(id);
    }

    /**
     * Delete a Working Time Notice
     * Deletes the Working Time Notice. Notices created from an approved notice request can only be deleted through their request. Requires the Working Time Notices feature. 
     * <p><b>204</b> - Deleted. No content is returned.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict
     * <p><b>422</b> - Unprocessable Content
     * @param id ID of the Working Time Notice. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteWorkingTimeNoticeWithHttpInfo(@jakarta.annotation.Nonnull String id) throws RestClientException {
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling deleteWorkingTimeNotice");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/problem+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices/{id}", HttpMethod.DELETE, uriVariables, localVarQueryParams, null, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * List Working Time Notices
     * Lists the Working Time Notices the authenticated user or API token can access. Requires the Working Time Notices feature. 
     * <p><b>200</b> - Page of Working Time Notices.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * @param from Only return Working Time Notices that cover any part of this day or a later day. (optional)
     * @param to Only return Working Time Notices that cover any part of this day or an earlier day. (optional)
     * @param lastModifiedAfter Only return entries modified after this instant. (optional)
     * @param workingTimeTypes Only return entries of these Working Time Types. (optional)
     * @param users Only return entries belonging to these users. (optional)
     * @param pageToken Token identifying the page to return. Take it from the &#39;next_page_token&#39; field of the previous response. (optional)
     * @param limit Maximum number of entries per page. Values above 500 are capped at 500. (optional, default to 20)
     * @param sortDirection Direction to sort the entries in. (optional, default to asc)
     * @param sortBy Property to sort the entries by. (optional, default to start)
     * @return WorkingTimeNoticePage
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public WorkingTimeNoticePage fetchWorkingTimeNotices(@jakarta.annotation.Nullable LocalDate from, @jakarta.annotation.Nullable LocalDate to, @jakarta.annotation.Nullable OffsetDateTime lastModifiedAfter, @jakarta.annotation.Nullable List<String> workingTimeTypes, @jakarta.annotation.Nullable List<String> users, @jakarta.annotation.Nullable String pageToken, @jakarta.annotation.Nullable Integer limit, @jakarta.annotation.Nullable SortDirection sortDirection, @jakarta.annotation.Nullable WorkingTimeNoticesSortColumn sortBy) throws RestClientException {
        return fetchWorkingTimeNoticesWithHttpInfo(from, to, lastModifiedAfter, workingTimeTypes, users, pageToken, limit, sortDirection, sortBy).getBody();
    }

    /**
     * List Working Time Notices
     * Lists the Working Time Notices the authenticated user or API token can access. Requires the Working Time Notices feature. 
     * <p><b>200</b> - Page of Working Time Notices.
     * <p><b>400</b> - Bad Request
     * <p><b>403</b> - Forbidden
     * @param from Only return Working Time Notices that cover any part of this day or a later day. (optional)
     * @param to Only return Working Time Notices that cover any part of this day or an earlier day. (optional)
     * @param lastModifiedAfter Only return entries modified after this instant. (optional)
     * @param workingTimeTypes Only return entries of these Working Time Types. (optional)
     * @param users Only return entries belonging to these users. (optional)
     * @param pageToken Token identifying the page to return. Take it from the &#39;next_page_token&#39; field of the previous response. (optional)
     * @param limit Maximum number of entries per page. Values above 500 are capped at 500. (optional, default to 20)
     * @param sortDirection Direction to sort the entries in. (optional, default to asc)
     * @param sortBy Property to sort the entries by. (optional, default to start)
     * @return ResponseEntity&lt;WorkingTimeNoticePage&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WorkingTimeNoticePage> fetchWorkingTimeNoticesWithHttpInfo(@jakarta.annotation.Nullable LocalDate from, @jakarta.annotation.Nullable LocalDate to, @jakarta.annotation.Nullable OffsetDateTime lastModifiedAfter, @jakarta.annotation.Nullable List<String> workingTimeTypes, @jakarta.annotation.Nullable List<String> users, @jakarta.annotation.Nullable String pageToken, @jakarta.annotation.Nullable Integer limit, @jakarta.annotation.Nullable SortDirection sortDirection, @jakarta.annotation.Nullable WorkingTimeNoticesSortColumn sortBy) throws RestClientException {
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<>();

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
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<WorkingTimeNoticePage> localReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, null, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a Working Time Notice
     * Returns a single Working Time Notice by its ID. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The requested Working Time Notice.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id ID of the Working Time Notice. (required)
     * @return WorkingTimeNotice
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public WorkingTimeNotice getWorkingTimeNotice(@jakarta.annotation.Nonnull String id) throws RestClientException {
        return getWorkingTimeNoticeWithHttpInfo(id).getBody();
    }

    /**
     * Get a Working Time Notice
     * Returns a single Working Time Notice by its ID. Requires the Working Time Notices feature. 
     * <p><b>200</b> - The requested Working Time Notice.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id ID of the Working Time Notice. (required)
     * @return ResponseEntity&lt;WorkingTimeNotice&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WorkingTimeNotice> getWorkingTimeNoticeWithHttpInfo(@jakarta.annotation.Nonnull String id) throws RestClientException {
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getWorkingTimeNotice");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<>();
        uriVariables.put("id", id);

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

        ParameterizedTypeReference<WorkingTimeNotice> localReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices/{id}", HttpMethod.GET, uriVariables, localVarQueryParams, null, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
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
     * @param id ID of the Working Time Notice. (required)
     * @param workingTimeNoticeUpdate Working Time Notice entity (required)
     * @return WorkingTimeNotice
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public WorkingTimeNotice updateWorkingTimeNotice(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull WorkingTimeNoticeUpdate workingTimeNoticeUpdate) throws RestClientException {
        return updateWorkingTimeNoticeWithHttpInfo(id, workingTimeNoticeUpdate).getBody();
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
     * @param id ID of the Working Time Notice. (required)
     * @param workingTimeNoticeUpdate Working Time Notice entity (required)
     * @return ResponseEntity&lt;WorkingTimeNotice&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WorkingTimeNotice> updateWorkingTimeNoticeWithHttpInfo(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull WorkingTimeNoticeUpdate workingTimeNoticeUpdate) throws RestClientException {
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling updateWorkingTimeNotice");
        }
        
        // verify the required parameter 'workingTimeNoticeUpdate' is set
        if (workingTimeNoticeUpdate == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'workingTimeNoticeUpdate' when calling updateWorkingTimeNotice");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/json", "application/problem+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        ParameterizedTypeReference<WorkingTimeNotice> localReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/working-time-notices/{id}", HttpMethod.PATCH, uriVariables, localVarQueryParams, workingTimeNoticeUpdate, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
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
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "OAuth2", "OAuth2" };

        return apiClient.invokeAPI(localVarPath, method, uriVariables, localVarQueryParams, request, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, returnType);
    }
}
