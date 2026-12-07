/*
 * SmartThings API
 * # Overview  This is the reference documentation for the SmartThings API.  The SmartThings API, a RESTful API, provides a method for your integration to communicate with the SmartThings Platform. The API is the core of the platform. It is used to control devices, create Automations, manage Locations, retrieve user and device information; if you want to communicate with the SmartThings platform, you’ll be using the SmartThings API. All responses are sent as [JSON](http://www.json.org/).  The SmartThings API consists of several endpoints, including Rules, Locations, Devices, and more. Even though each of these endpoints are not standalone APIs, you may hear them referred to as such. For example, the Rules API is used to build Automations.  # Authentication  Before using the SmartThings API, you’ll need to obtain an Authorization Token. All SmartThings resources are protected with [OAuth 2.0 Bearer Tokens](https://tools.ietf.org/html/rfc6750#section-2.1) sent on the request as an `Authorization: Bearer <TOKEN>` header. Operations require specific OAuth scopes that specify the exact permissions authorized by the user.  ## Authorization token types  There are two types of tokens:   * SmartApp tokens   * Personal access tokens (PAT).  ### SmartApp tokens  SmartApp tokens are used to communicate between third-party integrations, or SmartApps, and the SmartThings API. When a SmartApp is called by the SmartThings platform, it is sent an authorization token that can be used to interact with the SmartThings API.  ### Personal access tokens  Personal access tokens are used to authorize interaction with the API for non-SmartApp use cases. When creating personal access tokens, you can specifiy the permissions granted to the token. These permissions define the OAuth2 scopes for the personal access token.  Personal access tokens can be created and managed on the [personal access tokens page](https://account.smartthings.com/tokens).  ## OAuth2 scopes  Operations may be protected by one or more OAuth security schemes, which specify the required permissions. Each scope for a given scheme is required. If multiple schemes are specified (uncommon), you may use either scheme.  SmartApp token scopes are derived from the permissions requested by the SmartApp and granted by the end-user during installation. Personal access token scopes are associated with the specific permissions authorized when the token is created.  Scopes are generally in the form `permission:entity-type:entity-id`.  **An `*` used for the `entity-id` specifies that the permission may be applied to all entities that the token type has access to, or may be replaced with a specific ID.**  For more information about authorization and permissions, visit the [Authorization section](https://developer.smartthings.com/docs/getting-started/authorization-and-permissions) in the SmartThings documentation.  <!-- ReDoc-Inject: <security-definitions> -->  # Errors  The SmartThings API uses conventional HTTP response codes to indicate the success or failure of a request.  In general:  * A `2XX` response code indicates success * A `4XX` response code indicates an error given the inputs for the request * A `5XX` response code indicates a failure on the SmartThings platform  API errors will contain a JSON response body with more information about the error:  ```json {   \"requestId\": \"031fec1a-f19f-470a-a7da-710569082846\"   \"error\": {     \"code\": \"ConstraintViolationError\",     \"message\": \"Validation errors occurred while process your request.\",     \"details\": [       { \"code\": \"PatternError\", \"target\": \"latitude\", \"message\": \"Invalid format.\" },       { \"code\": \"SizeError\", \"target\": \"name\", \"message\": \"Too small.\" },       { \"code\": \"SizeError\", \"target\": \"description\", \"message\": \"Too big.\" }     ]   } } ```  ## Error Response Body  The error response attributes are:  | Property | Type | Required | Description | | --- | --- | --- | --- | | requestId | String | No | A request identifier that can be used to correlate an error to additional logging on the SmartThings servers. | error | Error | **Yes** | The Error object, documented below.  ## Error Object  The Error object contains the following attributes:  | Property | Type | Required | Description | | --- | --- | --- | --- | | code | String | **Yes** | A SmartThings-defined error code that serves as a more specific indicator of the error than the HTTP error code specified in the response. See [SmartThings Error Codes](#section/Errors/SmartThings-Error-Codes) for more information. | message | String | **Yes** | A description of the error, intended to aid debugging of error responses. | target | String | No | The target of the error. For example, this could be the name of the property that caused the error. | details | Error[] | No | An array of Error objects that typically represent distinct, related errors that occurred during the request. As an optional attribute, this may be null or an empty array.  ## Standard HTTP Error Codes  The following table lists the most common HTTP error responses:  | Code | Name | Description | | --- | --- | --- | | 400 | Bad Request | The client has issued an invalid request. This is commonly used to specify validation errors in a request payload. | 401 | Unauthorized | Authorization for the API is required, but the request has not been authenticated. | 403 | Forbidden | The request has been authenticated but does not have appropriate permissions, or a requested resource is not found. | 404 | Not Found | The requested path does not exist. | 406 | Not Acceptable | The client has requested a MIME type via the Accept header for a value not supported by the server. | 415 | Unsupported Media Type | The client has defined a contentType header that is not supported by the server. | 422 | Unprocessable Entity | The client has made a valid request, but the server cannot process it. This is often used for APIs for which certain limits have been exceeded. | 429 | Too Many Requests | The client has exceeded the number of requests allowed for a given time window. | 500 | Internal Server Error | An unexpected error on the SmartThings servers has occurred. These errors are generally rare. | 501 | Not Implemented | The client request was valid and understood by the server, but the requested feature has yet to be implemented. These errors are generally rare.  ## SmartThings Error Codes  SmartThings specifies several standard custom error codes. These provide more information than the standard HTTP error response codes. The following table lists the standard SmartThings error codes and their descriptions:  | Code | Typical HTTP Status Codes | Description | | --- | --- | --- | | PatternError | 400, 422 | The client has provided input that does not match the expected pattern. | ConstraintViolationError | 422 | The client has provided input that has violated one or more constraints. | NotNullError | 422 | The client has provided a null input for a field that is required to be non-null. | NullError | 422 | The client has provided an input for a field that is required to be null. | NotEmptyError | 422 | The client has provided an empty input for a field that is required to be non-empty. | SizeError | 400, 422 | The client has provided a value that does not meet size restrictions. | Unexpected Error | 500 | A non-recoverable error condition has occurred. A problem occurred on the SmartThings server that is no fault of the client. | UnprocessableEntityError | 422 | The client has sent a malformed request body. | TooManyRequestError | 429 | The client issued too many requests too quickly. | LimitError | 422 | The client has exceeded certain limits an API enforces. | UnsupportedOperationError | 400, 422 | The client has issued a request to a feature that currently isn't supported by the SmartThings platform. These errors are generally rare.  ## Custom Error Codes  An API may define its own error codes where appropriate. Custom error codes are documented in each API endpoint's documentation section.  # Warnings The SmartThings API issues warning messages via standard HTTP Warning headers. These messages do not represent a request failure, but provide additional information that the requester might want to act upon. For example, a warning will be issued if you are using an old API version.  # API Versions  The SmartThings API supports both path and header-based versioning. The following are equivalent:  - https://api.smartthings.com/v1/locations - https://api.smartthings.com/locations with header `Accept: application/vnd.smartthings+json;v=1`  Currently, only version 1 is available.  # Paging  Operations that return a list of objects return a paginated response. The `_links` object contains the items returned, and links to the next and previous result page, if applicable.  ```json {   \"items\": [     {       \"locationId\": \"6b3d1909-1e1c-43ec-adc2-5f941de4fbf9\",       \"name\": \"Home\"     },     {       \"locationId\": \"6b3d1909-1e1c-43ec-adc2-5f94d6g4fbf9\",       \"name\": \"Work\"     }     ....   ],   \"_links\": {     \"next\": {       \"href\": \"https://api.smartthings.com/v1/locations?page=3\"     },     \"previous\": {       \"href\": \"https://api.smartthings.com/v1/locations?page=1\"     }   } } ```  # Allowed Permissions  The response payload to a request for a SmartThings entity (e.g. a location or a device) may contain an `allowed` list property.  This list contains strings called **action identifiers** (such as `w:locations`) that provide information about what actions are permitted by the user's token on that entity at the time the request was processed.  The action identifiers are defined in the API documentation for the 200 response of the particular endpoint queried. For each documented action identifier (e.g. `w:locations`), you will find a description of the user action (e.g. \"edit the name of the location\") associated with that identifier. The endpoint documentation will contain a complete list of the action identifiers that may appear in the allowed list property.  If the `allowed` list property is present in the response payload: * the user action documented for an action identifier present in the list is permitted for the user on the entity at the time the request is processed * the user action documented for an action identifier **not** present in the list is **not** permitted to the user on the entity at the time the request is processed  If the `allowed` list property is **not** present or has a `null` value in the response payload, then the response provides **no information** about any user actions being permissible except that the user has permission to view the returned entity.  The response provides **no information** about the permissibility of user actions that are not specifically mentioned in the documentation for the particular endpoint.  The table below is a high-level guide to interpreting action identifiers.  It does not indicate that any given endpoint will document or return any of the action identifiers listed below. Remember that the endpoint API documentation is the final source of truth for interpreting action identifiers in a response payload.  | Action Identifier Format | Examples | Meaning | | --- | --- | --- | | `w:grant:`\\<grant type> | `w:grant:share` on a location payload | User may **bestow** the grant type on the entity to another user (e.g. through an invitation.) | | `r:`\\<child type> | `r:devices` on a location payload | User may **list and view** child type entities of the returned entity.  NOTE: there may be finer-grained controls on the child type entities. | | `l:`\\<child type> | `l:devices` on a location payload | User may **list and summarize** child type entities of the returned entity.  NOTE: there may be finer-grained controls on the child type entities.  This is weaker than `r:`\\<child type> and rarely used. | | `w:`\\<child type> | `w:devices` on a location payload | User may **create** entities of the child type as children of the returned entity. | | `x:`\\<child type> | `x:devices` on a location payload | User may **execute commands** on child type entities of the returned entity.  NOTE: there may be finer-grained controls on the child type entities. | | `r:`\\<entity type> | `r:locations` on a location payload | This will only be returned in a list/summary response and only in a case when the list/summary is designed not to show all the details of the entity. | | `w:`\\<entity type> | `w:locations` on a location payload<br/>`w:devices` on a device payload | User may **edit** specifically-documented properties of the returned entity. | | `x:`\\<entity type> | `x:devices` on a device payload | user may **execute commands** on the returned entity.  NOTE: there may be finer-grained controls on the children of the entity. | | `d:`\\<entity type> | `d:locations` on a location payload | User may **delete** the returned entity. | | `r:`\\<entity type>`:`\\<attribute group> | `r:locations:currentmode` on a location payload | User may **view** the specified (and clearly-documented) attribute or attribute group of the returned entity. | | `w:`\\<entity type>`:`\\<attribute group> | `w:locations:geo` on a location payload | User may **edit** the specified (and clearly-documented) attribute or attribute group of the returned entity. | | `x:`\\<entity type>`:`\\<attribute group> | `x:devices:switch` on a device payload | User may **execute commands** on the specified (and clearly-documented) attribute or attribute group of the returned entity. |  # Localization  Some SmartThings APIs support localization. Specific information regarding localization endpoints are documented in the API itself. However, the following applies to all endpoints that support localization.  ## Fallback Patterns  When making a request with the `Accept-Language` header, the following fallback pattern is observed: 1. Response will be translated with exact locale tag. 2. If a translation does not exist for the requested language or region, English (en) will be returned. 3. If the requested language exists, but the translation does not exist for the requested region: The requested language will be returned.   e.g. for zh-HK which is (Chinese)-(Hong Kong), if the region translation for Hong Kong did not exist, Chinese would be returned.  ## Accept-Language Header The format of the `Accept-Language` header follows what is defined in [RFC 7231, section 5.3.5](https://tools.ietf.org/html/rfc7231#section-5.3.5)  ## Content-Language The `Content-Language` header should be set on the response from the server to indicate which translation was given back to the client. The absense of the header indicates that the server did not recieve a request with the `Accept-Language` header set. 
 *
 * The version of the OpenAPI document: 1.0-PREVIEW
 * 
 *
 * NOTE: This class is auto generated by OpenAPI Generator (https://openapi-generator.tech).
 * https://openapi-generator.tech
 * Do not edit the class manually.
 */


package com.smartthings.model;

import java.util.Objects;
import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonValue;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount10Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount11Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount12Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount1Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount2Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount3Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount4Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount5Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount6Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount7Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount8Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Amount9Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index10Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index11Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index12Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index1Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index2Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index3Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index4Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index5Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index6Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index7Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index8Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm10Index9Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount10Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount11Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount12Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount1Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount2Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount3Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount4Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount5Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount6Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount7Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount8Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Amount9Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index10Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index11Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index12Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index1Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index2Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index3Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index4Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index5Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index6Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index7Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index8Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityForecastPm25Index9Hour;
import com.smartthings.model.ServiceCapabilityDataAirQualityVendor;
import com.smartthings.model.ServiceCapabilityDataAirQualityVersion;
import com.smartthings.model.ServiceCapabilityDataAlertInnerLastUpdateTime;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * ServiceCapabilityDataAirQualityForecast
 */
@JsonPropertyOrder({
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_LAST_UPDATE_TIME,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_VENDOR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_VERSION,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX1_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX2_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX3_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX4_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX5_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX6_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX7_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX8_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX9_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX10_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX11_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_INDEX12_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT1_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT2_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT3_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT4_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT5_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT6_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT7_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT8_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT9_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT10_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT11_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM10_AMOUNT12_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX1_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX2_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX3_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX4_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX5_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX6_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX7_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX8_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX9_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX10_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX11_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_INDEX12_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT1_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT2_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT3_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT4_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT5_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT6_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT7_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT8_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT9_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT10_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT11_HOUR,
  ServiceCapabilityDataAirQualityForecast.JSON_PROPERTY_PM25_AMOUNT12_HOUR
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class ServiceCapabilityDataAirQualityForecast {
  public static final String JSON_PROPERTY_LAST_UPDATE_TIME = "lastUpdateTime";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAlertInnerLastUpdateTime lastUpdateTime;

  public static final String JSON_PROPERTY_VENDOR = "vendor";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityVendor vendor;

  public static final String JSON_PROPERTY_VERSION = "version";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityVersion version;

  public static final String JSON_PROPERTY_PM10_INDEX1_HOUR = "pm10Index1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index1Hour pm10Index1Hour;

  public static final String JSON_PROPERTY_PM10_INDEX2_HOUR = "pm10Index2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index2Hour pm10Index2Hour;

  public static final String JSON_PROPERTY_PM10_INDEX3_HOUR = "pm10Index3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index3Hour pm10Index3Hour;

  public static final String JSON_PROPERTY_PM10_INDEX4_HOUR = "pm10Index4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index4Hour pm10Index4Hour;

  public static final String JSON_PROPERTY_PM10_INDEX5_HOUR = "pm10Index5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index5Hour pm10Index5Hour;

  public static final String JSON_PROPERTY_PM10_INDEX6_HOUR = "pm10Index6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index6Hour pm10Index6Hour;

  public static final String JSON_PROPERTY_PM10_INDEX7_HOUR = "pm10Index7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index7Hour pm10Index7Hour;

  public static final String JSON_PROPERTY_PM10_INDEX8_HOUR = "pm10Index8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index8Hour pm10Index8Hour;

  public static final String JSON_PROPERTY_PM10_INDEX9_HOUR = "pm10Index9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index9Hour pm10Index9Hour;

  public static final String JSON_PROPERTY_PM10_INDEX10_HOUR = "pm10Index10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index10Hour pm10Index10Hour;

  public static final String JSON_PROPERTY_PM10_INDEX11_HOUR = "pm10Index11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index11Hour pm10Index11Hour;

  public static final String JSON_PROPERTY_PM10_INDEX12_HOUR = "pm10Index12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Index12Hour pm10Index12Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT1_HOUR = "pm10Amount1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount1Hour pm10Amount1Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT2_HOUR = "pm10Amount2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount2Hour pm10Amount2Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT3_HOUR = "pm10Amount3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount3Hour pm10Amount3Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT4_HOUR = "pm10Amount4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount4Hour pm10Amount4Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT5_HOUR = "pm10Amount5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount5Hour pm10Amount5Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT6_HOUR = "pm10Amount6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount6Hour pm10Amount6Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT7_HOUR = "pm10Amount7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount7Hour pm10Amount7Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT8_HOUR = "pm10Amount8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount8Hour pm10Amount8Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT9_HOUR = "pm10Amount9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount9Hour pm10Amount9Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT10_HOUR = "pm10Amount10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount10Hour pm10Amount10Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT11_HOUR = "pm10Amount11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount11Hour pm10Amount11Hour;

  public static final String JSON_PROPERTY_PM10_AMOUNT12_HOUR = "pm10Amount12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm10Amount12Hour pm10Amount12Hour;

  public static final String JSON_PROPERTY_PM25_INDEX1_HOUR = "pm25Index1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index1Hour pm25Index1Hour;

  public static final String JSON_PROPERTY_PM25_INDEX2_HOUR = "pm25Index2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index2Hour pm25Index2Hour;

  public static final String JSON_PROPERTY_PM25_INDEX3_HOUR = "pm25Index3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index3Hour pm25Index3Hour;

  public static final String JSON_PROPERTY_PM25_INDEX4_HOUR = "pm25Index4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index4Hour pm25Index4Hour;

  public static final String JSON_PROPERTY_PM25_INDEX5_HOUR = "pm25Index5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index5Hour pm25Index5Hour;

  public static final String JSON_PROPERTY_PM25_INDEX6_HOUR = "pm25Index6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index6Hour pm25Index6Hour;

  public static final String JSON_PROPERTY_PM25_INDEX7_HOUR = "pm25Index7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index7Hour pm25Index7Hour;

  public static final String JSON_PROPERTY_PM25_INDEX8_HOUR = "pm25Index8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index8Hour pm25Index8Hour;

  public static final String JSON_PROPERTY_PM25_INDEX9_HOUR = "pm25Index9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index9Hour pm25Index9Hour;

  public static final String JSON_PROPERTY_PM25_INDEX10_HOUR = "pm25Index10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index10Hour pm25Index10Hour;

  public static final String JSON_PROPERTY_PM25_INDEX11_HOUR = "pm25Index11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index11Hour pm25Index11Hour;

  public static final String JSON_PROPERTY_PM25_INDEX12_HOUR = "pm25Index12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Index12Hour pm25Index12Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT1_HOUR = "pm25Amount1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount1Hour pm25Amount1Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT2_HOUR = "pm25Amount2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount2Hour pm25Amount2Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT3_HOUR = "pm25Amount3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount3Hour pm25Amount3Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT4_HOUR = "pm25Amount4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount4Hour pm25Amount4Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT5_HOUR = "pm25Amount5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount5Hour pm25Amount5Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT6_HOUR = "pm25Amount6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount6Hour pm25Amount6Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT7_HOUR = "pm25Amount7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount7Hour pm25Amount7Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT8_HOUR = "pm25Amount8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount8Hour pm25Amount8Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT9_HOUR = "pm25Amount9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount9Hour pm25Amount9Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT10_HOUR = "pm25Amount10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount10Hour pm25Amount10Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT11_HOUR = "pm25Amount11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount11Hour pm25Amount11Hour;

  public static final String JSON_PROPERTY_PM25_AMOUNT12_HOUR = "pm25Amount12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityForecastPm25Amount12Hour pm25Amount12Hour;

  public ServiceCapabilityDataAirQualityForecast() { 
  }

  public ServiceCapabilityDataAirQualityForecast lastUpdateTime(@jakarta.annotation.Nullable ServiceCapabilityDataAlertInnerLastUpdateTime lastUpdateTime) {
    this.lastUpdateTime = lastUpdateTime;
    return this;
  }

  /**
   * Get lastUpdateTime
   * @return lastUpdateTime
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LAST_UPDATE_TIME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAlertInnerLastUpdateTime getLastUpdateTime() {
    return lastUpdateTime;
  }


  @JsonProperty(value = JSON_PROPERTY_LAST_UPDATE_TIME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLastUpdateTime(@jakarta.annotation.Nullable ServiceCapabilityDataAlertInnerLastUpdateTime lastUpdateTime) {
    this.lastUpdateTime = lastUpdateTime;
  }


  public ServiceCapabilityDataAirQualityForecast vendor(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVendor vendor) {
    this.vendor = vendor;
    return this;
  }

  /**
   * Get vendor
   * @return vendor
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VENDOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityVendor getVendor() {
    return vendor;
  }


  @JsonProperty(value = JSON_PROPERTY_VENDOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVendor(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVendor vendor) {
    this.vendor = vendor;
  }


  public ServiceCapabilityDataAirQualityForecast version(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVersion version) {
    this.version = version;
    return this;
  }

  /**
   * Get version
   * @return version
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityVersion getVersion() {
    return version;
  }


  @JsonProperty(value = JSON_PROPERTY_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVersion(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVersion version) {
    this.version = version;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index1Hour pm10Index1Hour) {
    this.pm10Index1Hour = pm10Index1Hour;
    return this;
  }

  /**
   * Get pm10Index1Hour
   * @return pm10Index1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index1Hour getPm10Index1Hour() {
    return pm10Index1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index1Hour pm10Index1Hour) {
    this.pm10Index1Hour = pm10Index1Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index2Hour pm10Index2Hour) {
    this.pm10Index2Hour = pm10Index2Hour;
    return this;
  }

  /**
   * Get pm10Index2Hour
   * @return pm10Index2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index2Hour getPm10Index2Hour() {
    return pm10Index2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index2Hour pm10Index2Hour) {
    this.pm10Index2Hour = pm10Index2Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index3Hour pm10Index3Hour) {
    this.pm10Index3Hour = pm10Index3Hour;
    return this;
  }

  /**
   * Get pm10Index3Hour
   * @return pm10Index3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index3Hour getPm10Index3Hour() {
    return pm10Index3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index3Hour pm10Index3Hour) {
    this.pm10Index3Hour = pm10Index3Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index4Hour pm10Index4Hour) {
    this.pm10Index4Hour = pm10Index4Hour;
    return this;
  }

  /**
   * Get pm10Index4Hour
   * @return pm10Index4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index4Hour getPm10Index4Hour() {
    return pm10Index4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index4Hour pm10Index4Hour) {
    this.pm10Index4Hour = pm10Index4Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index5Hour pm10Index5Hour) {
    this.pm10Index5Hour = pm10Index5Hour;
    return this;
  }

  /**
   * Get pm10Index5Hour
   * @return pm10Index5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index5Hour getPm10Index5Hour() {
    return pm10Index5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index5Hour pm10Index5Hour) {
    this.pm10Index5Hour = pm10Index5Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index6Hour pm10Index6Hour) {
    this.pm10Index6Hour = pm10Index6Hour;
    return this;
  }

  /**
   * Get pm10Index6Hour
   * @return pm10Index6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index6Hour getPm10Index6Hour() {
    return pm10Index6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index6Hour pm10Index6Hour) {
    this.pm10Index6Hour = pm10Index6Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index7Hour pm10Index7Hour) {
    this.pm10Index7Hour = pm10Index7Hour;
    return this;
  }

  /**
   * Get pm10Index7Hour
   * @return pm10Index7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index7Hour getPm10Index7Hour() {
    return pm10Index7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index7Hour pm10Index7Hour) {
    this.pm10Index7Hour = pm10Index7Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index8Hour pm10Index8Hour) {
    this.pm10Index8Hour = pm10Index8Hour;
    return this;
  }

  /**
   * Get pm10Index8Hour
   * @return pm10Index8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index8Hour getPm10Index8Hour() {
    return pm10Index8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index8Hour pm10Index8Hour) {
    this.pm10Index8Hour = pm10Index8Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index9Hour pm10Index9Hour) {
    this.pm10Index9Hour = pm10Index9Hour;
    return this;
  }

  /**
   * Get pm10Index9Hour
   * @return pm10Index9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index9Hour getPm10Index9Hour() {
    return pm10Index9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index9Hour pm10Index9Hour) {
    this.pm10Index9Hour = pm10Index9Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index10Hour pm10Index10Hour) {
    this.pm10Index10Hour = pm10Index10Hour;
    return this;
  }

  /**
   * Get pm10Index10Hour
   * @return pm10Index10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index10Hour getPm10Index10Hour() {
    return pm10Index10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index10Hour pm10Index10Hour) {
    this.pm10Index10Hour = pm10Index10Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index11Hour pm10Index11Hour) {
    this.pm10Index11Hour = pm10Index11Hour;
    return this;
  }

  /**
   * Get pm10Index11Hour
   * @return pm10Index11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index11Hour getPm10Index11Hour() {
    return pm10Index11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index11Hour pm10Index11Hour) {
    this.pm10Index11Hour = pm10Index11Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Index12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index12Hour pm10Index12Hour) {
    this.pm10Index12Hour = pm10Index12Hour;
    return this;
  }

  /**
   * Get pm10Index12Hour
   * @return pm10Index12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Index12Hour getPm10Index12Hour() {
    return pm10Index12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Index12Hour pm10Index12Hour) {
    this.pm10Index12Hour = pm10Index12Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount1Hour pm10Amount1Hour) {
    this.pm10Amount1Hour = pm10Amount1Hour;
    return this;
  }

  /**
   * Get pm10Amount1Hour
   * @return pm10Amount1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount1Hour getPm10Amount1Hour() {
    return pm10Amount1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount1Hour pm10Amount1Hour) {
    this.pm10Amount1Hour = pm10Amount1Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount2Hour pm10Amount2Hour) {
    this.pm10Amount2Hour = pm10Amount2Hour;
    return this;
  }

  /**
   * Get pm10Amount2Hour
   * @return pm10Amount2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount2Hour getPm10Amount2Hour() {
    return pm10Amount2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount2Hour pm10Amount2Hour) {
    this.pm10Amount2Hour = pm10Amount2Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount3Hour pm10Amount3Hour) {
    this.pm10Amount3Hour = pm10Amount3Hour;
    return this;
  }

  /**
   * Get pm10Amount3Hour
   * @return pm10Amount3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount3Hour getPm10Amount3Hour() {
    return pm10Amount3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount3Hour pm10Amount3Hour) {
    this.pm10Amount3Hour = pm10Amount3Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount4Hour pm10Amount4Hour) {
    this.pm10Amount4Hour = pm10Amount4Hour;
    return this;
  }

  /**
   * Get pm10Amount4Hour
   * @return pm10Amount4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount4Hour getPm10Amount4Hour() {
    return pm10Amount4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount4Hour pm10Amount4Hour) {
    this.pm10Amount4Hour = pm10Amount4Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount5Hour pm10Amount5Hour) {
    this.pm10Amount5Hour = pm10Amount5Hour;
    return this;
  }

  /**
   * Get pm10Amount5Hour
   * @return pm10Amount5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount5Hour getPm10Amount5Hour() {
    return pm10Amount5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount5Hour pm10Amount5Hour) {
    this.pm10Amount5Hour = pm10Amount5Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount6Hour pm10Amount6Hour) {
    this.pm10Amount6Hour = pm10Amount6Hour;
    return this;
  }

  /**
   * Get pm10Amount6Hour
   * @return pm10Amount6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount6Hour getPm10Amount6Hour() {
    return pm10Amount6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount6Hour pm10Amount6Hour) {
    this.pm10Amount6Hour = pm10Amount6Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount7Hour pm10Amount7Hour) {
    this.pm10Amount7Hour = pm10Amount7Hour;
    return this;
  }

  /**
   * Get pm10Amount7Hour
   * @return pm10Amount7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount7Hour getPm10Amount7Hour() {
    return pm10Amount7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount7Hour pm10Amount7Hour) {
    this.pm10Amount7Hour = pm10Amount7Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount8Hour pm10Amount8Hour) {
    this.pm10Amount8Hour = pm10Amount8Hour;
    return this;
  }

  /**
   * Get pm10Amount8Hour
   * @return pm10Amount8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount8Hour getPm10Amount8Hour() {
    return pm10Amount8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount8Hour pm10Amount8Hour) {
    this.pm10Amount8Hour = pm10Amount8Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount9Hour pm10Amount9Hour) {
    this.pm10Amount9Hour = pm10Amount9Hour;
    return this;
  }

  /**
   * Get pm10Amount9Hour
   * @return pm10Amount9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount9Hour getPm10Amount9Hour() {
    return pm10Amount9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount9Hour pm10Amount9Hour) {
    this.pm10Amount9Hour = pm10Amount9Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount10Hour pm10Amount10Hour) {
    this.pm10Amount10Hour = pm10Amount10Hour;
    return this;
  }

  /**
   * Get pm10Amount10Hour
   * @return pm10Amount10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount10Hour getPm10Amount10Hour() {
    return pm10Amount10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount10Hour pm10Amount10Hour) {
    this.pm10Amount10Hour = pm10Amount10Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount11Hour pm10Amount11Hour) {
    this.pm10Amount11Hour = pm10Amount11Hour;
    return this;
  }

  /**
   * Get pm10Amount11Hour
   * @return pm10Amount11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount11Hour getPm10Amount11Hour() {
    return pm10Amount11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount11Hour pm10Amount11Hour) {
    this.pm10Amount11Hour = pm10Amount11Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm10Amount12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount12Hour pm10Amount12Hour) {
    this.pm10Amount12Hour = pm10Amount12Hour;
    return this;
  }

  /**
   * Get pm10Amount12Hour
   * @return pm10Amount12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm10Amount12Hour getPm10Amount12Hour() {
    return pm10Amount12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm10Amount12Hour pm10Amount12Hour) {
    this.pm10Amount12Hour = pm10Amount12Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index1Hour pm25Index1Hour) {
    this.pm25Index1Hour = pm25Index1Hour;
    return this;
  }

  /**
   * Get pm25Index1Hour
   * @return pm25Index1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index1Hour getPm25Index1Hour() {
    return pm25Index1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index1Hour pm25Index1Hour) {
    this.pm25Index1Hour = pm25Index1Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index2Hour pm25Index2Hour) {
    this.pm25Index2Hour = pm25Index2Hour;
    return this;
  }

  /**
   * Get pm25Index2Hour
   * @return pm25Index2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index2Hour getPm25Index2Hour() {
    return pm25Index2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index2Hour pm25Index2Hour) {
    this.pm25Index2Hour = pm25Index2Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index3Hour pm25Index3Hour) {
    this.pm25Index3Hour = pm25Index3Hour;
    return this;
  }

  /**
   * Get pm25Index3Hour
   * @return pm25Index3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index3Hour getPm25Index3Hour() {
    return pm25Index3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index3Hour pm25Index3Hour) {
    this.pm25Index3Hour = pm25Index3Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index4Hour pm25Index4Hour) {
    this.pm25Index4Hour = pm25Index4Hour;
    return this;
  }

  /**
   * Get pm25Index4Hour
   * @return pm25Index4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index4Hour getPm25Index4Hour() {
    return pm25Index4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index4Hour pm25Index4Hour) {
    this.pm25Index4Hour = pm25Index4Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index5Hour pm25Index5Hour) {
    this.pm25Index5Hour = pm25Index5Hour;
    return this;
  }

  /**
   * Get pm25Index5Hour
   * @return pm25Index5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index5Hour getPm25Index5Hour() {
    return pm25Index5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index5Hour pm25Index5Hour) {
    this.pm25Index5Hour = pm25Index5Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index6Hour pm25Index6Hour) {
    this.pm25Index6Hour = pm25Index6Hour;
    return this;
  }

  /**
   * Get pm25Index6Hour
   * @return pm25Index6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index6Hour getPm25Index6Hour() {
    return pm25Index6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index6Hour pm25Index6Hour) {
    this.pm25Index6Hour = pm25Index6Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index7Hour pm25Index7Hour) {
    this.pm25Index7Hour = pm25Index7Hour;
    return this;
  }

  /**
   * Get pm25Index7Hour
   * @return pm25Index7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index7Hour getPm25Index7Hour() {
    return pm25Index7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index7Hour pm25Index7Hour) {
    this.pm25Index7Hour = pm25Index7Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index8Hour pm25Index8Hour) {
    this.pm25Index8Hour = pm25Index8Hour;
    return this;
  }

  /**
   * Get pm25Index8Hour
   * @return pm25Index8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index8Hour getPm25Index8Hour() {
    return pm25Index8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index8Hour pm25Index8Hour) {
    this.pm25Index8Hour = pm25Index8Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index9Hour pm25Index9Hour) {
    this.pm25Index9Hour = pm25Index9Hour;
    return this;
  }

  /**
   * Get pm25Index9Hour
   * @return pm25Index9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index9Hour getPm25Index9Hour() {
    return pm25Index9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index9Hour pm25Index9Hour) {
    this.pm25Index9Hour = pm25Index9Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index10Hour pm25Index10Hour) {
    this.pm25Index10Hour = pm25Index10Hour;
    return this;
  }

  /**
   * Get pm25Index10Hour
   * @return pm25Index10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index10Hour getPm25Index10Hour() {
    return pm25Index10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index10Hour pm25Index10Hour) {
    this.pm25Index10Hour = pm25Index10Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index11Hour pm25Index11Hour) {
    this.pm25Index11Hour = pm25Index11Hour;
    return this;
  }

  /**
   * Get pm25Index11Hour
   * @return pm25Index11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index11Hour getPm25Index11Hour() {
    return pm25Index11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index11Hour pm25Index11Hour) {
    this.pm25Index11Hour = pm25Index11Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Index12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index12Hour pm25Index12Hour) {
    this.pm25Index12Hour = pm25Index12Hour;
    return this;
  }

  /**
   * Get pm25Index12Hour
   * @return pm25Index12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Index12Hour getPm25Index12Hour() {
    return pm25Index12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Index12Hour pm25Index12Hour) {
    this.pm25Index12Hour = pm25Index12Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount1Hour pm25Amount1Hour) {
    this.pm25Amount1Hour = pm25Amount1Hour;
    return this;
  }

  /**
   * Get pm25Amount1Hour
   * @return pm25Amount1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount1Hour getPm25Amount1Hour() {
    return pm25Amount1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount1Hour pm25Amount1Hour) {
    this.pm25Amount1Hour = pm25Amount1Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount2Hour pm25Amount2Hour) {
    this.pm25Amount2Hour = pm25Amount2Hour;
    return this;
  }

  /**
   * Get pm25Amount2Hour
   * @return pm25Amount2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount2Hour getPm25Amount2Hour() {
    return pm25Amount2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount2Hour pm25Amount2Hour) {
    this.pm25Amount2Hour = pm25Amount2Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount3Hour pm25Amount3Hour) {
    this.pm25Amount3Hour = pm25Amount3Hour;
    return this;
  }

  /**
   * Get pm25Amount3Hour
   * @return pm25Amount3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount3Hour getPm25Amount3Hour() {
    return pm25Amount3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount3Hour pm25Amount3Hour) {
    this.pm25Amount3Hour = pm25Amount3Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount4Hour pm25Amount4Hour) {
    this.pm25Amount4Hour = pm25Amount4Hour;
    return this;
  }

  /**
   * Get pm25Amount4Hour
   * @return pm25Amount4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount4Hour getPm25Amount4Hour() {
    return pm25Amount4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount4Hour pm25Amount4Hour) {
    this.pm25Amount4Hour = pm25Amount4Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount5Hour pm25Amount5Hour) {
    this.pm25Amount5Hour = pm25Amount5Hour;
    return this;
  }

  /**
   * Get pm25Amount5Hour
   * @return pm25Amount5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount5Hour getPm25Amount5Hour() {
    return pm25Amount5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount5Hour pm25Amount5Hour) {
    this.pm25Amount5Hour = pm25Amount5Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount6Hour pm25Amount6Hour) {
    this.pm25Amount6Hour = pm25Amount6Hour;
    return this;
  }

  /**
   * Get pm25Amount6Hour
   * @return pm25Amount6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount6Hour getPm25Amount6Hour() {
    return pm25Amount6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount6Hour pm25Amount6Hour) {
    this.pm25Amount6Hour = pm25Amount6Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount7Hour pm25Amount7Hour) {
    this.pm25Amount7Hour = pm25Amount7Hour;
    return this;
  }

  /**
   * Get pm25Amount7Hour
   * @return pm25Amount7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount7Hour getPm25Amount7Hour() {
    return pm25Amount7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount7Hour pm25Amount7Hour) {
    this.pm25Amount7Hour = pm25Amount7Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount8Hour pm25Amount8Hour) {
    this.pm25Amount8Hour = pm25Amount8Hour;
    return this;
  }

  /**
   * Get pm25Amount8Hour
   * @return pm25Amount8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount8Hour getPm25Amount8Hour() {
    return pm25Amount8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount8Hour pm25Amount8Hour) {
    this.pm25Amount8Hour = pm25Amount8Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount9Hour pm25Amount9Hour) {
    this.pm25Amount9Hour = pm25Amount9Hour;
    return this;
  }

  /**
   * Get pm25Amount9Hour
   * @return pm25Amount9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount9Hour getPm25Amount9Hour() {
    return pm25Amount9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount9Hour pm25Amount9Hour) {
    this.pm25Amount9Hour = pm25Amount9Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount10Hour pm25Amount10Hour) {
    this.pm25Amount10Hour = pm25Amount10Hour;
    return this;
  }

  /**
   * Get pm25Amount10Hour
   * @return pm25Amount10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount10Hour getPm25Amount10Hour() {
    return pm25Amount10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount10Hour pm25Amount10Hour) {
    this.pm25Amount10Hour = pm25Amount10Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount11Hour pm25Amount11Hour) {
    this.pm25Amount11Hour = pm25Amount11Hour;
    return this;
  }

  /**
   * Get pm25Amount11Hour
   * @return pm25Amount11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount11Hour getPm25Amount11Hour() {
    return pm25Amount11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount11Hour pm25Amount11Hour) {
    this.pm25Amount11Hour = pm25Amount11Hour;
  }


  public ServiceCapabilityDataAirQualityForecast pm25Amount12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount12Hour pm25Amount12Hour) {
    this.pm25Amount12Hour = pm25Amount12Hour;
    return this;
  }

  /**
   * Get pm25Amount12Hour
   * @return pm25Amount12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityForecastPm25Amount12Hour getPm25Amount12Hour() {
    return pm25Amount12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityForecastPm25Amount12Hour pm25Amount12Hour) {
    this.pm25Amount12Hour = pm25Amount12Hour;
  }


  /**
   * Return true if this ServiceCapabilityData_airQualityForecast object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ServiceCapabilityDataAirQualityForecast serviceCapabilityDataAirQualityForecast = (ServiceCapabilityDataAirQualityForecast) o;
    return Objects.equals(this.lastUpdateTime, serviceCapabilityDataAirQualityForecast.lastUpdateTime) &&
        Objects.equals(this.vendor, serviceCapabilityDataAirQualityForecast.vendor) &&
        Objects.equals(this.version, serviceCapabilityDataAirQualityForecast.version) &&
        Objects.equals(this.pm10Index1Hour, serviceCapabilityDataAirQualityForecast.pm10Index1Hour) &&
        Objects.equals(this.pm10Index2Hour, serviceCapabilityDataAirQualityForecast.pm10Index2Hour) &&
        Objects.equals(this.pm10Index3Hour, serviceCapabilityDataAirQualityForecast.pm10Index3Hour) &&
        Objects.equals(this.pm10Index4Hour, serviceCapabilityDataAirQualityForecast.pm10Index4Hour) &&
        Objects.equals(this.pm10Index5Hour, serviceCapabilityDataAirQualityForecast.pm10Index5Hour) &&
        Objects.equals(this.pm10Index6Hour, serviceCapabilityDataAirQualityForecast.pm10Index6Hour) &&
        Objects.equals(this.pm10Index7Hour, serviceCapabilityDataAirQualityForecast.pm10Index7Hour) &&
        Objects.equals(this.pm10Index8Hour, serviceCapabilityDataAirQualityForecast.pm10Index8Hour) &&
        Objects.equals(this.pm10Index9Hour, serviceCapabilityDataAirQualityForecast.pm10Index9Hour) &&
        Objects.equals(this.pm10Index10Hour, serviceCapabilityDataAirQualityForecast.pm10Index10Hour) &&
        Objects.equals(this.pm10Index11Hour, serviceCapabilityDataAirQualityForecast.pm10Index11Hour) &&
        Objects.equals(this.pm10Index12Hour, serviceCapabilityDataAirQualityForecast.pm10Index12Hour) &&
        Objects.equals(this.pm10Amount1Hour, serviceCapabilityDataAirQualityForecast.pm10Amount1Hour) &&
        Objects.equals(this.pm10Amount2Hour, serviceCapabilityDataAirQualityForecast.pm10Amount2Hour) &&
        Objects.equals(this.pm10Amount3Hour, serviceCapabilityDataAirQualityForecast.pm10Amount3Hour) &&
        Objects.equals(this.pm10Amount4Hour, serviceCapabilityDataAirQualityForecast.pm10Amount4Hour) &&
        Objects.equals(this.pm10Amount5Hour, serviceCapabilityDataAirQualityForecast.pm10Amount5Hour) &&
        Objects.equals(this.pm10Amount6Hour, serviceCapabilityDataAirQualityForecast.pm10Amount6Hour) &&
        Objects.equals(this.pm10Amount7Hour, serviceCapabilityDataAirQualityForecast.pm10Amount7Hour) &&
        Objects.equals(this.pm10Amount8Hour, serviceCapabilityDataAirQualityForecast.pm10Amount8Hour) &&
        Objects.equals(this.pm10Amount9Hour, serviceCapabilityDataAirQualityForecast.pm10Amount9Hour) &&
        Objects.equals(this.pm10Amount10Hour, serviceCapabilityDataAirQualityForecast.pm10Amount10Hour) &&
        Objects.equals(this.pm10Amount11Hour, serviceCapabilityDataAirQualityForecast.pm10Amount11Hour) &&
        Objects.equals(this.pm10Amount12Hour, serviceCapabilityDataAirQualityForecast.pm10Amount12Hour) &&
        Objects.equals(this.pm25Index1Hour, serviceCapabilityDataAirQualityForecast.pm25Index1Hour) &&
        Objects.equals(this.pm25Index2Hour, serviceCapabilityDataAirQualityForecast.pm25Index2Hour) &&
        Objects.equals(this.pm25Index3Hour, serviceCapabilityDataAirQualityForecast.pm25Index3Hour) &&
        Objects.equals(this.pm25Index4Hour, serviceCapabilityDataAirQualityForecast.pm25Index4Hour) &&
        Objects.equals(this.pm25Index5Hour, serviceCapabilityDataAirQualityForecast.pm25Index5Hour) &&
        Objects.equals(this.pm25Index6Hour, serviceCapabilityDataAirQualityForecast.pm25Index6Hour) &&
        Objects.equals(this.pm25Index7Hour, serviceCapabilityDataAirQualityForecast.pm25Index7Hour) &&
        Objects.equals(this.pm25Index8Hour, serviceCapabilityDataAirQualityForecast.pm25Index8Hour) &&
        Objects.equals(this.pm25Index9Hour, serviceCapabilityDataAirQualityForecast.pm25Index9Hour) &&
        Objects.equals(this.pm25Index10Hour, serviceCapabilityDataAirQualityForecast.pm25Index10Hour) &&
        Objects.equals(this.pm25Index11Hour, serviceCapabilityDataAirQualityForecast.pm25Index11Hour) &&
        Objects.equals(this.pm25Index12Hour, serviceCapabilityDataAirQualityForecast.pm25Index12Hour) &&
        Objects.equals(this.pm25Amount1Hour, serviceCapabilityDataAirQualityForecast.pm25Amount1Hour) &&
        Objects.equals(this.pm25Amount2Hour, serviceCapabilityDataAirQualityForecast.pm25Amount2Hour) &&
        Objects.equals(this.pm25Amount3Hour, serviceCapabilityDataAirQualityForecast.pm25Amount3Hour) &&
        Objects.equals(this.pm25Amount4Hour, serviceCapabilityDataAirQualityForecast.pm25Amount4Hour) &&
        Objects.equals(this.pm25Amount5Hour, serviceCapabilityDataAirQualityForecast.pm25Amount5Hour) &&
        Objects.equals(this.pm25Amount6Hour, serviceCapabilityDataAirQualityForecast.pm25Amount6Hour) &&
        Objects.equals(this.pm25Amount7Hour, serviceCapabilityDataAirQualityForecast.pm25Amount7Hour) &&
        Objects.equals(this.pm25Amount8Hour, serviceCapabilityDataAirQualityForecast.pm25Amount8Hour) &&
        Objects.equals(this.pm25Amount9Hour, serviceCapabilityDataAirQualityForecast.pm25Amount9Hour) &&
        Objects.equals(this.pm25Amount10Hour, serviceCapabilityDataAirQualityForecast.pm25Amount10Hour) &&
        Objects.equals(this.pm25Amount11Hour, serviceCapabilityDataAirQualityForecast.pm25Amount11Hour) &&
        Objects.equals(this.pm25Amount12Hour, serviceCapabilityDataAirQualityForecast.pm25Amount12Hour);
  }

  @Override
  public int hashCode() {
    return Objects.hash(lastUpdateTime, vendor, version, pm10Index1Hour, pm10Index2Hour, pm10Index3Hour, pm10Index4Hour, pm10Index5Hour, pm10Index6Hour, pm10Index7Hour, pm10Index8Hour, pm10Index9Hour, pm10Index10Hour, pm10Index11Hour, pm10Index12Hour, pm10Amount1Hour, pm10Amount2Hour, pm10Amount3Hour, pm10Amount4Hour, pm10Amount5Hour, pm10Amount6Hour, pm10Amount7Hour, pm10Amount8Hour, pm10Amount9Hour, pm10Amount10Hour, pm10Amount11Hour, pm10Amount12Hour, pm25Index1Hour, pm25Index2Hour, pm25Index3Hour, pm25Index4Hour, pm25Index5Hour, pm25Index6Hour, pm25Index7Hour, pm25Index8Hour, pm25Index9Hour, pm25Index10Hour, pm25Index11Hour, pm25Index12Hour, pm25Amount1Hour, pm25Amount2Hour, pm25Amount3Hour, pm25Amount4Hour, pm25Amount5Hour, pm25Amount6Hour, pm25Amount7Hour, pm25Amount8Hour, pm25Amount9Hour, pm25Amount10Hour, pm25Amount11Hour, pm25Amount12Hour);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ServiceCapabilityDataAirQualityForecast {\n");
    sb.append("    lastUpdateTime: ").append(toIndentedString(lastUpdateTime)).append("\n");
    sb.append("    vendor: ").append(toIndentedString(vendor)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    pm10Index1Hour: ").append(toIndentedString(pm10Index1Hour)).append("\n");
    sb.append("    pm10Index2Hour: ").append(toIndentedString(pm10Index2Hour)).append("\n");
    sb.append("    pm10Index3Hour: ").append(toIndentedString(pm10Index3Hour)).append("\n");
    sb.append("    pm10Index4Hour: ").append(toIndentedString(pm10Index4Hour)).append("\n");
    sb.append("    pm10Index5Hour: ").append(toIndentedString(pm10Index5Hour)).append("\n");
    sb.append("    pm10Index6Hour: ").append(toIndentedString(pm10Index6Hour)).append("\n");
    sb.append("    pm10Index7Hour: ").append(toIndentedString(pm10Index7Hour)).append("\n");
    sb.append("    pm10Index8Hour: ").append(toIndentedString(pm10Index8Hour)).append("\n");
    sb.append("    pm10Index9Hour: ").append(toIndentedString(pm10Index9Hour)).append("\n");
    sb.append("    pm10Index10Hour: ").append(toIndentedString(pm10Index10Hour)).append("\n");
    sb.append("    pm10Index11Hour: ").append(toIndentedString(pm10Index11Hour)).append("\n");
    sb.append("    pm10Index12Hour: ").append(toIndentedString(pm10Index12Hour)).append("\n");
    sb.append("    pm10Amount1Hour: ").append(toIndentedString(pm10Amount1Hour)).append("\n");
    sb.append("    pm10Amount2Hour: ").append(toIndentedString(pm10Amount2Hour)).append("\n");
    sb.append("    pm10Amount3Hour: ").append(toIndentedString(pm10Amount3Hour)).append("\n");
    sb.append("    pm10Amount4Hour: ").append(toIndentedString(pm10Amount4Hour)).append("\n");
    sb.append("    pm10Amount5Hour: ").append(toIndentedString(pm10Amount5Hour)).append("\n");
    sb.append("    pm10Amount6Hour: ").append(toIndentedString(pm10Amount6Hour)).append("\n");
    sb.append("    pm10Amount7Hour: ").append(toIndentedString(pm10Amount7Hour)).append("\n");
    sb.append("    pm10Amount8Hour: ").append(toIndentedString(pm10Amount8Hour)).append("\n");
    sb.append("    pm10Amount9Hour: ").append(toIndentedString(pm10Amount9Hour)).append("\n");
    sb.append("    pm10Amount10Hour: ").append(toIndentedString(pm10Amount10Hour)).append("\n");
    sb.append("    pm10Amount11Hour: ").append(toIndentedString(pm10Amount11Hour)).append("\n");
    sb.append("    pm10Amount12Hour: ").append(toIndentedString(pm10Amount12Hour)).append("\n");
    sb.append("    pm25Index1Hour: ").append(toIndentedString(pm25Index1Hour)).append("\n");
    sb.append("    pm25Index2Hour: ").append(toIndentedString(pm25Index2Hour)).append("\n");
    sb.append("    pm25Index3Hour: ").append(toIndentedString(pm25Index3Hour)).append("\n");
    sb.append("    pm25Index4Hour: ").append(toIndentedString(pm25Index4Hour)).append("\n");
    sb.append("    pm25Index5Hour: ").append(toIndentedString(pm25Index5Hour)).append("\n");
    sb.append("    pm25Index6Hour: ").append(toIndentedString(pm25Index6Hour)).append("\n");
    sb.append("    pm25Index7Hour: ").append(toIndentedString(pm25Index7Hour)).append("\n");
    sb.append("    pm25Index8Hour: ").append(toIndentedString(pm25Index8Hour)).append("\n");
    sb.append("    pm25Index9Hour: ").append(toIndentedString(pm25Index9Hour)).append("\n");
    sb.append("    pm25Index10Hour: ").append(toIndentedString(pm25Index10Hour)).append("\n");
    sb.append("    pm25Index11Hour: ").append(toIndentedString(pm25Index11Hour)).append("\n");
    sb.append("    pm25Index12Hour: ").append(toIndentedString(pm25Index12Hour)).append("\n");
    sb.append("    pm25Amount1Hour: ").append(toIndentedString(pm25Amount1Hour)).append("\n");
    sb.append("    pm25Amount2Hour: ").append(toIndentedString(pm25Amount2Hour)).append("\n");
    sb.append("    pm25Amount3Hour: ").append(toIndentedString(pm25Amount3Hour)).append("\n");
    sb.append("    pm25Amount4Hour: ").append(toIndentedString(pm25Amount4Hour)).append("\n");
    sb.append("    pm25Amount5Hour: ").append(toIndentedString(pm25Amount5Hour)).append("\n");
    sb.append("    pm25Amount6Hour: ").append(toIndentedString(pm25Amount6Hour)).append("\n");
    sb.append("    pm25Amount7Hour: ").append(toIndentedString(pm25Amount7Hour)).append("\n");
    sb.append("    pm25Amount8Hour: ").append(toIndentedString(pm25Amount8Hour)).append("\n");
    sb.append("    pm25Amount9Hour: ").append(toIndentedString(pm25Amount9Hour)).append("\n");
    sb.append("    pm25Amount10Hour: ").append(toIndentedString(pm25Amount10Hour)).append("\n");
    sb.append("    pm25Amount11Hour: ").append(toIndentedString(pm25Amount11Hour)).append("\n");
    sb.append("    pm25Amount12Hour: ").append(toIndentedString(pm25Amount12Hour)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

