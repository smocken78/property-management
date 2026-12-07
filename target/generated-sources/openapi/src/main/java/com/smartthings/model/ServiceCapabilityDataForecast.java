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
import com.smartthings.model.ServiceCapabilityDataAirQualityVendor;
import com.smartthings.model.ServiceCapabilityDataAirQualityVersion;
import com.smartthings.model.ServiceCapabilityDataAlertInnerLastUpdateTime;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip10Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip11Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip12Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip1Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip24Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip2Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip3Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip4Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip5Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip6Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip7Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip8Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecip9Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMax1Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMax4Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin10Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin11Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin12Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin1Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin2Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin3Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin4Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin5Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin6Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin7Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin8Hour;
import com.smartthings.model.ServiceCapabilityDataForecastPrecipMin9Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow10Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow11Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow12Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow1Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow24Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow2Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow3Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow4Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow5Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow6Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow7Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow8Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnow9Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax10Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax11Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax12Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax1Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax2Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax3Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax4Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax5Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax6Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax7Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax8Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMax9Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin10Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin11Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin12Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin1Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin2Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin3Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin4Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin5Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin6Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin7Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin8Hour;
import com.smartthings.model.ServiceCapabilityDataForecastSnowMin9Hour;
import com.smartthings.model.ServiceCapabilityDataForecastTemperature1Hour;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * ServiceCapabilityDataForecast
 */
@JsonPropertyOrder({
  ServiceCapabilityDataForecast.JSON_PROPERTY_LAST_UPDATE_TIME,
  ServiceCapabilityDataForecast.JSON_PROPERTY_VENDOR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_VERSION,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP1_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN1_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX1_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP2_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN2_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX2_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP3_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN3_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX3_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP4_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN4_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX4_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP5_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN5_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX5_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP6_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN6_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX6_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP7_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN7_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX7_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP8_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN8_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX8_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP9_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN9_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX9_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP10_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN10_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX10_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP11_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN11_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX11_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP12_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MIN12_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP_MAX12_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_PRECIP24_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW1_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN1_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX1_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW2_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN2_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX2_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW3_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN3_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX3_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW4_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN4_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX4_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW5_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN5_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX5_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW6_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN6_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX6_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW7_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN7_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX7_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW8_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN8_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX8_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW9_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN9_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX9_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW10_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN10_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX10_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW11_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN11_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX11_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW12_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MIN12_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW_MAX12_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_SNOW24_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE1_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE2_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE3_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE4_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE5_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE6_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE7_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE8_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE9_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE10_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE11_HOUR,
  ServiceCapabilityDataForecast.JSON_PROPERTY_TEMPERATURE12_HOUR
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class ServiceCapabilityDataForecast {
  public static final String JSON_PROPERTY_LAST_UPDATE_TIME = "lastUpdateTime";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAlertInnerLastUpdateTime lastUpdateTime;

  public static final String JSON_PROPERTY_VENDOR = "vendor";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityVendor vendor;

  public static final String JSON_PROPERTY_VERSION = "version";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityVersion version;

  public static final String JSON_PROPERTY_PRECIP1_HOUR = "precip1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip1Hour precip1Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN1_HOUR = "precipMin1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin1Hour precipMin1Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX1_HOUR = "precipMax1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMax1Hour precipMax1Hour;

  public static final String JSON_PROPERTY_PRECIP2_HOUR = "precip2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip2Hour precip2Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN2_HOUR = "precipMin2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin2Hour precipMin2Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX2_HOUR = "precipMax2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin2Hour precipMax2Hour;

  public static final String JSON_PROPERTY_PRECIP3_HOUR = "precip3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip3Hour precip3Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN3_HOUR = "precipMin3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin3Hour precipMin3Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX3_HOUR = "precipMax3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin3Hour precipMax3Hour;

  public static final String JSON_PROPERTY_PRECIP4_HOUR = "precip4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip4Hour precip4Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN4_HOUR = "precipMin4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin4Hour precipMin4Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX4_HOUR = "precipMax4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMax4Hour precipMax4Hour;

  public static final String JSON_PROPERTY_PRECIP5_HOUR = "precip5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip5Hour precip5Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN5_HOUR = "precipMin5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin5Hour precipMin5Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX5_HOUR = "precipMax5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin5Hour precipMax5Hour;

  public static final String JSON_PROPERTY_PRECIP6_HOUR = "precip6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip6Hour precip6Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN6_HOUR = "precipMin6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin6Hour precipMin6Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX6_HOUR = "precipMax6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin6Hour precipMax6Hour;

  public static final String JSON_PROPERTY_PRECIP7_HOUR = "precip7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip7Hour precip7Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN7_HOUR = "precipMin7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin7Hour precipMin7Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX7_HOUR = "precipMax7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin7Hour precipMax7Hour;

  public static final String JSON_PROPERTY_PRECIP8_HOUR = "precip8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip8Hour precip8Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN8_HOUR = "precipMin8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin8Hour precipMin8Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX8_HOUR = "precipMax8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin8Hour precipMax8Hour;

  public static final String JSON_PROPERTY_PRECIP9_HOUR = "precip9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip9Hour precip9Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN9_HOUR = "precipMin9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin9Hour precipMin9Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX9_HOUR = "precipMax9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin9Hour precipMax9Hour;

  public static final String JSON_PROPERTY_PRECIP10_HOUR = "precip10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip10Hour precip10Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN10_HOUR = "precipMin10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin10Hour precipMin10Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX10_HOUR = "precipMax10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin10Hour precipMax10Hour;

  public static final String JSON_PROPERTY_PRECIP11_HOUR = "precip11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip11Hour precip11Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN11_HOUR = "precipMin11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin11Hour precipMin11Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX11_HOUR = "precipMax11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin11Hour precipMax11Hour;

  public static final String JSON_PROPERTY_PRECIP12_HOUR = "precip12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip12Hour precip12Hour;

  public static final String JSON_PROPERTY_PRECIP_MIN12_HOUR = "precipMin12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin12Hour precipMin12Hour;

  public static final String JSON_PROPERTY_PRECIP_MAX12_HOUR = "precipMax12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecipMin12Hour precipMax12Hour;

  public static final String JSON_PROPERTY_PRECIP24_HOUR = "precip24Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastPrecip24Hour precip24Hour;

  public static final String JSON_PROPERTY_SNOW1_HOUR = "snow1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow1Hour snow1Hour;

  public static final String JSON_PROPERTY_SNOW_MIN1_HOUR = "snowMin1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin1Hour snowMin1Hour;

  public static final String JSON_PROPERTY_SNOW_MAX1_HOUR = "snowMax1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax1Hour snowMax1Hour;

  public static final String JSON_PROPERTY_SNOW2_HOUR = "snow2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow2Hour snow2Hour;

  public static final String JSON_PROPERTY_SNOW_MIN2_HOUR = "snowMin2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin2Hour snowMin2Hour;

  public static final String JSON_PROPERTY_SNOW_MAX2_HOUR = "snowMax2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax2Hour snowMax2Hour;

  public static final String JSON_PROPERTY_SNOW3_HOUR = "snow3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow3Hour snow3Hour;

  public static final String JSON_PROPERTY_SNOW_MIN3_HOUR = "snowMin3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin3Hour snowMin3Hour;

  public static final String JSON_PROPERTY_SNOW_MAX3_HOUR = "snowMax3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax3Hour snowMax3Hour;

  public static final String JSON_PROPERTY_SNOW4_HOUR = "snow4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow4Hour snow4Hour;

  public static final String JSON_PROPERTY_SNOW_MIN4_HOUR = "snowMin4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin4Hour snowMin4Hour;

  public static final String JSON_PROPERTY_SNOW_MAX4_HOUR = "snowMax4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax4Hour snowMax4Hour;

  public static final String JSON_PROPERTY_SNOW5_HOUR = "snow5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow5Hour snow5Hour;

  public static final String JSON_PROPERTY_SNOW_MIN5_HOUR = "snowMin5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin5Hour snowMin5Hour;

  public static final String JSON_PROPERTY_SNOW_MAX5_HOUR = "snowMax5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax5Hour snowMax5Hour;

  public static final String JSON_PROPERTY_SNOW6_HOUR = "snow6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow6Hour snow6Hour;

  public static final String JSON_PROPERTY_SNOW_MIN6_HOUR = "snowMin6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin6Hour snowMin6Hour;

  public static final String JSON_PROPERTY_SNOW_MAX6_HOUR = "snowMax6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax6Hour snowMax6Hour;

  public static final String JSON_PROPERTY_SNOW7_HOUR = "snow7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow7Hour snow7Hour;

  public static final String JSON_PROPERTY_SNOW_MIN7_HOUR = "snowMin7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin7Hour snowMin7Hour;

  public static final String JSON_PROPERTY_SNOW_MAX7_HOUR = "snowMax7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax7Hour snowMax7Hour;

  public static final String JSON_PROPERTY_SNOW8_HOUR = "snow8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow8Hour snow8Hour;

  public static final String JSON_PROPERTY_SNOW_MIN8_HOUR = "snowMin8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin8Hour snowMin8Hour;

  public static final String JSON_PROPERTY_SNOW_MAX8_HOUR = "snowMax8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax8Hour snowMax8Hour;

  public static final String JSON_PROPERTY_SNOW9_HOUR = "snow9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow9Hour snow9Hour;

  public static final String JSON_PROPERTY_SNOW_MIN9_HOUR = "snowMin9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin9Hour snowMin9Hour;

  public static final String JSON_PROPERTY_SNOW_MAX9_HOUR = "snowMax9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax9Hour snowMax9Hour;

  public static final String JSON_PROPERTY_SNOW10_HOUR = "snow10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow10Hour snow10Hour;

  public static final String JSON_PROPERTY_SNOW_MIN10_HOUR = "snowMin10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin10Hour snowMin10Hour;

  public static final String JSON_PROPERTY_SNOW_MAX10_HOUR = "snowMax10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax10Hour snowMax10Hour;

  public static final String JSON_PROPERTY_SNOW11_HOUR = "snow11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow11Hour snow11Hour;

  public static final String JSON_PROPERTY_SNOW_MIN11_HOUR = "snowMin11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin11Hour snowMin11Hour;

  public static final String JSON_PROPERTY_SNOW_MAX11_HOUR = "snowMax11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax11Hour snowMax11Hour;

  public static final String JSON_PROPERTY_SNOW12_HOUR = "snow12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow12Hour snow12Hour;

  public static final String JSON_PROPERTY_SNOW_MIN12_HOUR = "snowMin12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMin12Hour snowMin12Hour;

  public static final String JSON_PROPERTY_SNOW_MAX12_HOUR = "snowMax12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnowMax12Hour snowMax12Hour;

  public static final String JSON_PROPERTY_SNOW24_HOUR = "snow24Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastSnow24Hour snow24Hour;

  public static final String JSON_PROPERTY_TEMPERATURE1_HOUR = "temperature1Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature1Hour;

  public static final String JSON_PROPERTY_TEMPERATURE2_HOUR = "temperature2Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature2Hour;

  public static final String JSON_PROPERTY_TEMPERATURE3_HOUR = "temperature3Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature3Hour;

  public static final String JSON_PROPERTY_TEMPERATURE4_HOUR = "temperature4Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature4Hour;

  public static final String JSON_PROPERTY_TEMPERATURE5_HOUR = "temperature5Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature5Hour;

  public static final String JSON_PROPERTY_TEMPERATURE6_HOUR = "temperature6Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature6Hour;

  public static final String JSON_PROPERTY_TEMPERATURE7_HOUR = "temperature7Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature7Hour;

  public static final String JSON_PROPERTY_TEMPERATURE8_HOUR = "temperature8Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature8Hour;

  public static final String JSON_PROPERTY_TEMPERATURE9_HOUR = "temperature9Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature9Hour;

  public static final String JSON_PROPERTY_TEMPERATURE10_HOUR = "temperature10Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature10Hour;

  public static final String JSON_PROPERTY_TEMPERATURE11_HOUR = "temperature11Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature11Hour;

  public static final String JSON_PROPERTY_TEMPERATURE12_HOUR = "temperature12Hour";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataForecastTemperature1Hour temperature12Hour;

  public ServiceCapabilityDataForecast() { 
  }

  public ServiceCapabilityDataForecast lastUpdateTime(@jakarta.annotation.Nullable ServiceCapabilityDataAlertInnerLastUpdateTime lastUpdateTime) {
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


  public ServiceCapabilityDataForecast vendor(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVendor vendor) {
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


  public ServiceCapabilityDataForecast version(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVersion version) {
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


  public ServiceCapabilityDataForecast precip1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip1Hour precip1Hour) {
    this.precip1Hour = precip1Hour;
    return this;
  }

  /**
   * Get precip1Hour
   * @return precip1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip1Hour getPrecip1Hour() {
    return precip1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip1Hour precip1Hour) {
    this.precip1Hour = precip1Hour;
  }


  public ServiceCapabilityDataForecast precipMin1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin1Hour precipMin1Hour) {
    this.precipMin1Hour = precipMin1Hour;
    return this;
  }

  /**
   * Get precipMin1Hour
   * @return precipMin1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin1Hour getPrecipMin1Hour() {
    return precipMin1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin1Hour precipMin1Hour) {
    this.precipMin1Hour = precipMin1Hour;
  }


  public ServiceCapabilityDataForecast precipMax1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMax1Hour precipMax1Hour) {
    this.precipMax1Hour = precipMax1Hour;
    return this;
  }

  /**
   * Get precipMax1Hour
   * @return precipMax1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMax1Hour getPrecipMax1Hour() {
    return precipMax1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMax1Hour precipMax1Hour) {
    this.precipMax1Hour = precipMax1Hour;
  }


  public ServiceCapabilityDataForecast precip2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip2Hour precip2Hour) {
    this.precip2Hour = precip2Hour;
    return this;
  }

  /**
   * Get precip2Hour
   * @return precip2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip2Hour getPrecip2Hour() {
    return precip2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip2Hour precip2Hour) {
    this.precip2Hour = precip2Hour;
  }


  public ServiceCapabilityDataForecast precipMin2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin2Hour precipMin2Hour) {
    this.precipMin2Hour = precipMin2Hour;
    return this;
  }

  /**
   * Get precipMin2Hour
   * @return precipMin2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin2Hour getPrecipMin2Hour() {
    return precipMin2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin2Hour precipMin2Hour) {
    this.precipMin2Hour = precipMin2Hour;
  }


  public ServiceCapabilityDataForecast precipMax2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin2Hour precipMax2Hour) {
    this.precipMax2Hour = precipMax2Hour;
    return this;
  }

  /**
   * Get precipMax2Hour
   * @return precipMax2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin2Hour getPrecipMax2Hour() {
    return precipMax2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin2Hour precipMax2Hour) {
    this.precipMax2Hour = precipMax2Hour;
  }


  public ServiceCapabilityDataForecast precip3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip3Hour precip3Hour) {
    this.precip3Hour = precip3Hour;
    return this;
  }

  /**
   * Get precip3Hour
   * @return precip3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip3Hour getPrecip3Hour() {
    return precip3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip3Hour precip3Hour) {
    this.precip3Hour = precip3Hour;
  }


  public ServiceCapabilityDataForecast precipMin3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin3Hour precipMin3Hour) {
    this.precipMin3Hour = precipMin3Hour;
    return this;
  }

  /**
   * Get precipMin3Hour
   * @return precipMin3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin3Hour getPrecipMin3Hour() {
    return precipMin3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin3Hour precipMin3Hour) {
    this.precipMin3Hour = precipMin3Hour;
  }


  public ServiceCapabilityDataForecast precipMax3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin3Hour precipMax3Hour) {
    this.precipMax3Hour = precipMax3Hour;
    return this;
  }

  /**
   * Get precipMax3Hour
   * @return precipMax3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin3Hour getPrecipMax3Hour() {
    return precipMax3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin3Hour precipMax3Hour) {
    this.precipMax3Hour = precipMax3Hour;
  }


  public ServiceCapabilityDataForecast precip4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip4Hour precip4Hour) {
    this.precip4Hour = precip4Hour;
    return this;
  }

  /**
   * Get precip4Hour
   * @return precip4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip4Hour getPrecip4Hour() {
    return precip4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip4Hour precip4Hour) {
    this.precip4Hour = precip4Hour;
  }


  public ServiceCapabilityDataForecast precipMin4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin4Hour precipMin4Hour) {
    this.precipMin4Hour = precipMin4Hour;
    return this;
  }

  /**
   * Get precipMin4Hour
   * @return precipMin4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin4Hour getPrecipMin4Hour() {
    return precipMin4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin4Hour precipMin4Hour) {
    this.precipMin4Hour = precipMin4Hour;
  }


  public ServiceCapabilityDataForecast precipMax4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMax4Hour precipMax4Hour) {
    this.precipMax4Hour = precipMax4Hour;
    return this;
  }

  /**
   * Get precipMax4Hour
   * @return precipMax4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMax4Hour getPrecipMax4Hour() {
    return precipMax4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMax4Hour precipMax4Hour) {
    this.precipMax4Hour = precipMax4Hour;
  }


  public ServiceCapabilityDataForecast precip5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip5Hour precip5Hour) {
    this.precip5Hour = precip5Hour;
    return this;
  }

  /**
   * Get precip5Hour
   * @return precip5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip5Hour getPrecip5Hour() {
    return precip5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip5Hour precip5Hour) {
    this.precip5Hour = precip5Hour;
  }


  public ServiceCapabilityDataForecast precipMin5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin5Hour precipMin5Hour) {
    this.precipMin5Hour = precipMin5Hour;
    return this;
  }

  /**
   * Get precipMin5Hour
   * @return precipMin5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin5Hour getPrecipMin5Hour() {
    return precipMin5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin5Hour precipMin5Hour) {
    this.precipMin5Hour = precipMin5Hour;
  }


  public ServiceCapabilityDataForecast precipMax5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin5Hour precipMax5Hour) {
    this.precipMax5Hour = precipMax5Hour;
    return this;
  }

  /**
   * Get precipMax5Hour
   * @return precipMax5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin5Hour getPrecipMax5Hour() {
    return precipMax5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin5Hour precipMax5Hour) {
    this.precipMax5Hour = precipMax5Hour;
  }


  public ServiceCapabilityDataForecast precip6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip6Hour precip6Hour) {
    this.precip6Hour = precip6Hour;
    return this;
  }

  /**
   * Get precip6Hour
   * @return precip6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip6Hour getPrecip6Hour() {
    return precip6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip6Hour precip6Hour) {
    this.precip6Hour = precip6Hour;
  }


  public ServiceCapabilityDataForecast precipMin6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin6Hour precipMin6Hour) {
    this.precipMin6Hour = precipMin6Hour;
    return this;
  }

  /**
   * Get precipMin6Hour
   * @return precipMin6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin6Hour getPrecipMin6Hour() {
    return precipMin6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin6Hour precipMin6Hour) {
    this.precipMin6Hour = precipMin6Hour;
  }


  public ServiceCapabilityDataForecast precipMax6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin6Hour precipMax6Hour) {
    this.precipMax6Hour = precipMax6Hour;
    return this;
  }

  /**
   * Get precipMax6Hour
   * @return precipMax6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin6Hour getPrecipMax6Hour() {
    return precipMax6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin6Hour precipMax6Hour) {
    this.precipMax6Hour = precipMax6Hour;
  }


  public ServiceCapabilityDataForecast precip7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip7Hour precip7Hour) {
    this.precip7Hour = precip7Hour;
    return this;
  }

  /**
   * Get precip7Hour
   * @return precip7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip7Hour getPrecip7Hour() {
    return precip7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip7Hour precip7Hour) {
    this.precip7Hour = precip7Hour;
  }


  public ServiceCapabilityDataForecast precipMin7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin7Hour precipMin7Hour) {
    this.precipMin7Hour = precipMin7Hour;
    return this;
  }

  /**
   * Get precipMin7Hour
   * @return precipMin7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin7Hour getPrecipMin7Hour() {
    return precipMin7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin7Hour precipMin7Hour) {
    this.precipMin7Hour = precipMin7Hour;
  }


  public ServiceCapabilityDataForecast precipMax7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin7Hour precipMax7Hour) {
    this.precipMax7Hour = precipMax7Hour;
    return this;
  }

  /**
   * Get precipMax7Hour
   * @return precipMax7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin7Hour getPrecipMax7Hour() {
    return precipMax7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin7Hour precipMax7Hour) {
    this.precipMax7Hour = precipMax7Hour;
  }


  public ServiceCapabilityDataForecast precip8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip8Hour precip8Hour) {
    this.precip8Hour = precip8Hour;
    return this;
  }

  /**
   * Get precip8Hour
   * @return precip8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip8Hour getPrecip8Hour() {
    return precip8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip8Hour precip8Hour) {
    this.precip8Hour = precip8Hour;
  }


  public ServiceCapabilityDataForecast precipMin8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin8Hour precipMin8Hour) {
    this.precipMin8Hour = precipMin8Hour;
    return this;
  }

  /**
   * Get precipMin8Hour
   * @return precipMin8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin8Hour getPrecipMin8Hour() {
    return precipMin8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin8Hour precipMin8Hour) {
    this.precipMin8Hour = precipMin8Hour;
  }


  public ServiceCapabilityDataForecast precipMax8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin8Hour precipMax8Hour) {
    this.precipMax8Hour = precipMax8Hour;
    return this;
  }

  /**
   * Get precipMax8Hour
   * @return precipMax8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin8Hour getPrecipMax8Hour() {
    return precipMax8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin8Hour precipMax8Hour) {
    this.precipMax8Hour = precipMax8Hour;
  }


  public ServiceCapabilityDataForecast precip9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip9Hour precip9Hour) {
    this.precip9Hour = precip9Hour;
    return this;
  }

  /**
   * Get precip9Hour
   * @return precip9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip9Hour getPrecip9Hour() {
    return precip9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip9Hour precip9Hour) {
    this.precip9Hour = precip9Hour;
  }


  public ServiceCapabilityDataForecast precipMin9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin9Hour precipMin9Hour) {
    this.precipMin9Hour = precipMin9Hour;
    return this;
  }

  /**
   * Get precipMin9Hour
   * @return precipMin9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin9Hour getPrecipMin9Hour() {
    return precipMin9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin9Hour precipMin9Hour) {
    this.precipMin9Hour = precipMin9Hour;
  }


  public ServiceCapabilityDataForecast precipMax9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin9Hour precipMax9Hour) {
    this.precipMax9Hour = precipMax9Hour;
    return this;
  }

  /**
   * Get precipMax9Hour
   * @return precipMax9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin9Hour getPrecipMax9Hour() {
    return precipMax9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin9Hour precipMax9Hour) {
    this.precipMax9Hour = precipMax9Hour;
  }


  public ServiceCapabilityDataForecast precip10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip10Hour precip10Hour) {
    this.precip10Hour = precip10Hour;
    return this;
  }

  /**
   * Get precip10Hour
   * @return precip10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip10Hour getPrecip10Hour() {
    return precip10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip10Hour precip10Hour) {
    this.precip10Hour = precip10Hour;
  }


  public ServiceCapabilityDataForecast precipMin10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin10Hour precipMin10Hour) {
    this.precipMin10Hour = precipMin10Hour;
    return this;
  }

  /**
   * Get precipMin10Hour
   * @return precipMin10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin10Hour getPrecipMin10Hour() {
    return precipMin10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin10Hour precipMin10Hour) {
    this.precipMin10Hour = precipMin10Hour;
  }


  public ServiceCapabilityDataForecast precipMax10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin10Hour precipMax10Hour) {
    this.precipMax10Hour = precipMax10Hour;
    return this;
  }

  /**
   * Get precipMax10Hour
   * @return precipMax10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin10Hour getPrecipMax10Hour() {
    return precipMax10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin10Hour precipMax10Hour) {
    this.precipMax10Hour = precipMax10Hour;
  }


  public ServiceCapabilityDataForecast precip11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip11Hour precip11Hour) {
    this.precip11Hour = precip11Hour;
    return this;
  }

  /**
   * Get precip11Hour
   * @return precip11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip11Hour getPrecip11Hour() {
    return precip11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip11Hour precip11Hour) {
    this.precip11Hour = precip11Hour;
  }


  public ServiceCapabilityDataForecast precipMin11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin11Hour precipMin11Hour) {
    this.precipMin11Hour = precipMin11Hour;
    return this;
  }

  /**
   * Get precipMin11Hour
   * @return precipMin11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin11Hour getPrecipMin11Hour() {
    return precipMin11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin11Hour precipMin11Hour) {
    this.precipMin11Hour = precipMin11Hour;
  }


  public ServiceCapabilityDataForecast precipMax11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin11Hour precipMax11Hour) {
    this.precipMax11Hour = precipMax11Hour;
    return this;
  }

  /**
   * Get precipMax11Hour
   * @return precipMax11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin11Hour getPrecipMax11Hour() {
    return precipMax11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin11Hour precipMax11Hour) {
    this.precipMax11Hour = precipMax11Hour;
  }


  public ServiceCapabilityDataForecast precip12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip12Hour precip12Hour) {
    this.precip12Hour = precip12Hour;
    return this;
  }

  /**
   * Get precip12Hour
   * @return precip12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip12Hour getPrecip12Hour() {
    return precip12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip12Hour precip12Hour) {
    this.precip12Hour = precip12Hour;
  }


  public ServiceCapabilityDataForecast precipMin12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin12Hour precipMin12Hour) {
    this.precipMin12Hour = precipMin12Hour;
    return this;
  }

  /**
   * Get precipMin12Hour
   * @return precipMin12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin12Hour getPrecipMin12Hour() {
    return precipMin12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MIN12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMin12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin12Hour precipMin12Hour) {
    this.precipMin12Hour = precipMin12Hour;
  }


  public ServiceCapabilityDataForecast precipMax12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin12Hour precipMax12Hour) {
    this.precipMax12Hour = precipMax12Hour;
    return this;
  }

  /**
   * Get precipMax12Hour
   * @return precipMax12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecipMin12Hour getPrecipMax12Hour() {
    return precipMax12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP_MAX12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecipMax12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecipMin12Hour precipMax12Hour) {
    this.precipMax12Hour = precipMax12Hour;
  }


  public ServiceCapabilityDataForecast precip24Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip24Hour precip24Hour) {
    this.precip24Hour = precip24Hour;
    return this;
  }

  /**
   * Get precip24Hour
   * @return precip24Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRECIP24_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastPrecip24Hour getPrecip24Hour() {
    return precip24Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_PRECIP24_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrecip24Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastPrecip24Hour precip24Hour) {
    this.precip24Hour = precip24Hour;
  }


  public ServiceCapabilityDataForecast snow1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow1Hour snow1Hour) {
    this.snow1Hour = snow1Hour;
    return this;
  }

  /**
   * Get snow1Hour
   * @return snow1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow1Hour getSnow1Hour() {
    return snow1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow1Hour snow1Hour) {
    this.snow1Hour = snow1Hour;
  }


  public ServiceCapabilityDataForecast snowMin1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin1Hour snowMin1Hour) {
    this.snowMin1Hour = snowMin1Hour;
    return this;
  }

  /**
   * Get snowMin1Hour
   * @return snowMin1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin1Hour getSnowMin1Hour() {
    return snowMin1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin1Hour snowMin1Hour) {
    this.snowMin1Hour = snowMin1Hour;
  }


  public ServiceCapabilityDataForecast snowMax1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax1Hour snowMax1Hour) {
    this.snowMax1Hour = snowMax1Hour;
    return this;
  }

  /**
   * Get snowMax1Hour
   * @return snowMax1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax1Hour getSnowMax1Hour() {
    return snowMax1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax1Hour snowMax1Hour) {
    this.snowMax1Hour = snowMax1Hour;
  }


  public ServiceCapabilityDataForecast snow2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow2Hour snow2Hour) {
    this.snow2Hour = snow2Hour;
    return this;
  }

  /**
   * Get snow2Hour
   * @return snow2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow2Hour getSnow2Hour() {
    return snow2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow2Hour snow2Hour) {
    this.snow2Hour = snow2Hour;
  }


  public ServiceCapabilityDataForecast snowMin2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin2Hour snowMin2Hour) {
    this.snowMin2Hour = snowMin2Hour;
    return this;
  }

  /**
   * Get snowMin2Hour
   * @return snowMin2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin2Hour getSnowMin2Hour() {
    return snowMin2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin2Hour snowMin2Hour) {
    this.snowMin2Hour = snowMin2Hour;
  }


  public ServiceCapabilityDataForecast snowMax2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax2Hour snowMax2Hour) {
    this.snowMax2Hour = snowMax2Hour;
    return this;
  }

  /**
   * Get snowMax2Hour
   * @return snowMax2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax2Hour getSnowMax2Hour() {
    return snowMax2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax2Hour snowMax2Hour) {
    this.snowMax2Hour = snowMax2Hour;
  }


  public ServiceCapabilityDataForecast snow3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow3Hour snow3Hour) {
    this.snow3Hour = snow3Hour;
    return this;
  }

  /**
   * Get snow3Hour
   * @return snow3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow3Hour getSnow3Hour() {
    return snow3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow3Hour snow3Hour) {
    this.snow3Hour = snow3Hour;
  }


  public ServiceCapabilityDataForecast snowMin3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin3Hour snowMin3Hour) {
    this.snowMin3Hour = snowMin3Hour;
    return this;
  }

  /**
   * Get snowMin3Hour
   * @return snowMin3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin3Hour getSnowMin3Hour() {
    return snowMin3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin3Hour snowMin3Hour) {
    this.snowMin3Hour = snowMin3Hour;
  }


  public ServiceCapabilityDataForecast snowMax3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax3Hour snowMax3Hour) {
    this.snowMax3Hour = snowMax3Hour;
    return this;
  }

  /**
   * Get snowMax3Hour
   * @return snowMax3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax3Hour getSnowMax3Hour() {
    return snowMax3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax3Hour snowMax3Hour) {
    this.snowMax3Hour = snowMax3Hour;
  }


  public ServiceCapabilityDataForecast snow4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow4Hour snow4Hour) {
    this.snow4Hour = snow4Hour;
    return this;
  }

  /**
   * Get snow4Hour
   * @return snow4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow4Hour getSnow4Hour() {
    return snow4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow4Hour snow4Hour) {
    this.snow4Hour = snow4Hour;
  }


  public ServiceCapabilityDataForecast snowMin4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin4Hour snowMin4Hour) {
    this.snowMin4Hour = snowMin4Hour;
    return this;
  }

  /**
   * Get snowMin4Hour
   * @return snowMin4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin4Hour getSnowMin4Hour() {
    return snowMin4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin4Hour snowMin4Hour) {
    this.snowMin4Hour = snowMin4Hour;
  }


  public ServiceCapabilityDataForecast snowMax4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax4Hour snowMax4Hour) {
    this.snowMax4Hour = snowMax4Hour;
    return this;
  }

  /**
   * Get snowMax4Hour
   * @return snowMax4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax4Hour getSnowMax4Hour() {
    return snowMax4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax4Hour snowMax4Hour) {
    this.snowMax4Hour = snowMax4Hour;
  }


  public ServiceCapabilityDataForecast snow5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow5Hour snow5Hour) {
    this.snow5Hour = snow5Hour;
    return this;
  }

  /**
   * Get snow5Hour
   * @return snow5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow5Hour getSnow5Hour() {
    return snow5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow5Hour snow5Hour) {
    this.snow5Hour = snow5Hour;
  }


  public ServiceCapabilityDataForecast snowMin5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin5Hour snowMin5Hour) {
    this.snowMin5Hour = snowMin5Hour;
    return this;
  }

  /**
   * Get snowMin5Hour
   * @return snowMin5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin5Hour getSnowMin5Hour() {
    return snowMin5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin5Hour snowMin5Hour) {
    this.snowMin5Hour = snowMin5Hour;
  }


  public ServiceCapabilityDataForecast snowMax5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax5Hour snowMax5Hour) {
    this.snowMax5Hour = snowMax5Hour;
    return this;
  }

  /**
   * Get snowMax5Hour
   * @return snowMax5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax5Hour getSnowMax5Hour() {
    return snowMax5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax5Hour snowMax5Hour) {
    this.snowMax5Hour = snowMax5Hour;
  }


  public ServiceCapabilityDataForecast snow6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow6Hour snow6Hour) {
    this.snow6Hour = snow6Hour;
    return this;
  }

  /**
   * Get snow6Hour
   * @return snow6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow6Hour getSnow6Hour() {
    return snow6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow6Hour snow6Hour) {
    this.snow6Hour = snow6Hour;
  }


  public ServiceCapabilityDataForecast snowMin6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin6Hour snowMin6Hour) {
    this.snowMin6Hour = snowMin6Hour;
    return this;
  }

  /**
   * Get snowMin6Hour
   * @return snowMin6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin6Hour getSnowMin6Hour() {
    return snowMin6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin6Hour snowMin6Hour) {
    this.snowMin6Hour = snowMin6Hour;
  }


  public ServiceCapabilityDataForecast snowMax6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax6Hour snowMax6Hour) {
    this.snowMax6Hour = snowMax6Hour;
    return this;
  }

  /**
   * Get snowMax6Hour
   * @return snowMax6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax6Hour getSnowMax6Hour() {
    return snowMax6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax6Hour snowMax6Hour) {
    this.snowMax6Hour = snowMax6Hour;
  }


  public ServiceCapabilityDataForecast snow7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow7Hour snow7Hour) {
    this.snow7Hour = snow7Hour;
    return this;
  }

  /**
   * Get snow7Hour
   * @return snow7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow7Hour getSnow7Hour() {
    return snow7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow7Hour snow7Hour) {
    this.snow7Hour = snow7Hour;
  }


  public ServiceCapabilityDataForecast snowMin7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin7Hour snowMin7Hour) {
    this.snowMin7Hour = snowMin7Hour;
    return this;
  }

  /**
   * Get snowMin7Hour
   * @return snowMin7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin7Hour getSnowMin7Hour() {
    return snowMin7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin7Hour snowMin7Hour) {
    this.snowMin7Hour = snowMin7Hour;
  }


  public ServiceCapabilityDataForecast snowMax7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax7Hour snowMax7Hour) {
    this.snowMax7Hour = snowMax7Hour;
    return this;
  }

  /**
   * Get snowMax7Hour
   * @return snowMax7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax7Hour getSnowMax7Hour() {
    return snowMax7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax7Hour snowMax7Hour) {
    this.snowMax7Hour = snowMax7Hour;
  }


  public ServiceCapabilityDataForecast snow8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow8Hour snow8Hour) {
    this.snow8Hour = snow8Hour;
    return this;
  }

  /**
   * Get snow8Hour
   * @return snow8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow8Hour getSnow8Hour() {
    return snow8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow8Hour snow8Hour) {
    this.snow8Hour = snow8Hour;
  }


  public ServiceCapabilityDataForecast snowMin8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin8Hour snowMin8Hour) {
    this.snowMin8Hour = snowMin8Hour;
    return this;
  }

  /**
   * Get snowMin8Hour
   * @return snowMin8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin8Hour getSnowMin8Hour() {
    return snowMin8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin8Hour snowMin8Hour) {
    this.snowMin8Hour = snowMin8Hour;
  }


  public ServiceCapabilityDataForecast snowMax8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax8Hour snowMax8Hour) {
    this.snowMax8Hour = snowMax8Hour;
    return this;
  }

  /**
   * Get snowMax8Hour
   * @return snowMax8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax8Hour getSnowMax8Hour() {
    return snowMax8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax8Hour snowMax8Hour) {
    this.snowMax8Hour = snowMax8Hour;
  }


  public ServiceCapabilityDataForecast snow9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow9Hour snow9Hour) {
    this.snow9Hour = snow9Hour;
    return this;
  }

  /**
   * Get snow9Hour
   * @return snow9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow9Hour getSnow9Hour() {
    return snow9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow9Hour snow9Hour) {
    this.snow9Hour = snow9Hour;
  }


  public ServiceCapabilityDataForecast snowMin9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin9Hour snowMin9Hour) {
    this.snowMin9Hour = snowMin9Hour;
    return this;
  }

  /**
   * Get snowMin9Hour
   * @return snowMin9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin9Hour getSnowMin9Hour() {
    return snowMin9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin9Hour snowMin9Hour) {
    this.snowMin9Hour = snowMin9Hour;
  }


  public ServiceCapabilityDataForecast snowMax9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax9Hour snowMax9Hour) {
    this.snowMax9Hour = snowMax9Hour;
    return this;
  }

  /**
   * Get snowMax9Hour
   * @return snowMax9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax9Hour getSnowMax9Hour() {
    return snowMax9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax9Hour snowMax9Hour) {
    this.snowMax9Hour = snowMax9Hour;
  }


  public ServiceCapabilityDataForecast snow10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow10Hour snow10Hour) {
    this.snow10Hour = snow10Hour;
    return this;
  }

  /**
   * Get snow10Hour
   * @return snow10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow10Hour getSnow10Hour() {
    return snow10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow10Hour snow10Hour) {
    this.snow10Hour = snow10Hour;
  }


  public ServiceCapabilityDataForecast snowMin10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin10Hour snowMin10Hour) {
    this.snowMin10Hour = snowMin10Hour;
    return this;
  }

  /**
   * Get snowMin10Hour
   * @return snowMin10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin10Hour getSnowMin10Hour() {
    return snowMin10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin10Hour snowMin10Hour) {
    this.snowMin10Hour = snowMin10Hour;
  }


  public ServiceCapabilityDataForecast snowMax10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax10Hour snowMax10Hour) {
    this.snowMax10Hour = snowMax10Hour;
    return this;
  }

  /**
   * Get snowMax10Hour
   * @return snowMax10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax10Hour getSnowMax10Hour() {
    return snowMax10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax10Hour snowMax10Hour) {
    this.snowMax10Hour = snowMax10Hour;
  }


  public ServiceCapabilityDataForecast snow11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow11Hour snow11Hour) {
    this.snow11Hour = snow11Hour;
    return this;
  }

  /**
   * Get snow11Hour
   * @return snow11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow11Hour getSnow11Hour() {
    return snow11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow11Hour snow11Hour) {
    this.snow11Hour = snow11Hour;
  }


  public ServiceCapabilityDataForecast snowMin11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin11Hour snowMin11Hour) {
    this.snowMin11Hour = snowMin11Hour;
    return this;
  }

  /**
   * Get snowMin11Hour
   * @return snowMin11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin11Hour getSnowMin11Hour() {
    return snowMin11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin11Hour snowMin11Hour) {
    this.snowMin11Hour = snowMin11Hour;
  }


  public ServiceCapabilityDataForecast snowMax11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax11Hour snowMax11Hour) {
    this.snowMax11Hour = snowMax11Hour;
    return this;
  }

  /**
   * Get snowMax11Hour
   * @return snowMax11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax11Hour getSnowMax11Hour() {
    return snowMax11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax11Hour snowMax11Hour) {
    this.snowMax11Hour = snowMax11Hour;
  }


  public ServiceCapabilityDataForecast snow12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow12Hour snow12Hour) {
    this.snow12Hour = snow12Hour;
    return this;
  }

  /**
   * Get snow12Hour
   * @return snow12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow12Hour getSnow12Hour() {
    return snow12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow12Hour snow12Hour) {
    this.snow12Hour = snow12Hour;
  }


  public ServiceCapabilityDataForecast snowMin12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin12Hour snowMin12Hour) {
    this.snowMin12Hour = snowMin12Hour;
    return this;
  }

  /**
   * Get snowMin12Hour
   * @return snowMin12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMin12Hour getSnowMin12Hour() {
    return snowMin12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MIN12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMin12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMin12Hour snowMin12Hour) {
    this.snowMin12Hour = snowMin12Hour;
  }


  public ServiceCapabilityDataForecast snowMax12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax12Hour snowMax12Hour) {
    this.snowMax12Hour = snowMax12Hour;
    return this;
  }

  /**
   * Get snowMax12Hour
   * @return snowMax12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnowMax12Hour getSnowMax12Hour() {
    return snowMax12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW_MAX12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnowMax12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnowMax12Hour snowMax12Hour) {
    this.snowMax12Hour = snowMax12Hour;
  }


  public ServiceCapabilityDataForecast snow24Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow24Hour snow24Hour) {
    this.snow24Hour = snow24Hour;
    return this;
  }

  /**
   * Get snow24Hour
   * @return snow24Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SNOW24_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastSnow24Hour getSnow24Hour() {
    return snow24Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_SNOW24_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSnow24Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastSnow24Hour snow24Hour) {
    this.snow24Hour = snow24Hour;
  }


  public ServiceCapabilityDataForecast temperature1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature1Hour) {
    this.temperature1Hour = temperature1Hour;
    return this;
  }

  /**
   * Get temperature1Hour
   * @return temperature1Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature1Hour() {
    return temperature1Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE1_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature1Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature1Hour) {
    this.temperature1Hour = temperature1Hour;
  }


  public ServiceCapabilityDataForecast temperature2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature2Hour) {
    this.temperature2Hour = temperature2Hour;
    return this;
  }

  /**
   * Get temperature2Hour
   * @return temperature2Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature2Hour() {
    return temperature2Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE2_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature2Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature2Hour) {
    this.temperature2Hour = temperature2Hour;
  }


  public ServiceCapabilityDataForecast temperature3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature3Hour) {
    this.temperature3Hour = temperature3Hour;
    return this;
  }

  /**
   * Get temperature3Hour
   * @return temperature3Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature3Hour() {
    return temperature3Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE3_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature3Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature3Hour) {
    this.temperature3Hour = temperature3Hour;
  }


  public ServiceCapabilityDataForecast temperature4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature4Hour) {
    this.temperature4Hour = temperature4Hour;
    return this;
  }

  /**
   * Get temperature4Hour
   * @return temperature4Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature4Hour() {
    return temperature4Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE4_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature4Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature4Hour) {
    this.temperature4Hour = temperature4Hour;
  }


  public ServiceCapabilityDataForecast temperature5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature5Hour) {
    this.temperature5Hour = temperature5Hour;
    return this;
  }

  /**
   * Get temperature5Hour
   * @return temperature5Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature5Hour() {
    return temperature5Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE5_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature5Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature5Hour) {
    this.temperature5Hour = temperature5Hour;
  }


  public ServiceCapabilityDataForecast temperature6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature6Hour) {
    this.temperature6Hour = temperature6Hour;
    return this;
  }

  /**
   * Get temperature6Hour
   * @return temperature6Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature6Hour() {
    return temperature6Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE6_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature6Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature6Hour) {
    this.temperature6Hour = temperature6Hour;
  }


  public ServiceCapabilityDataForecast temperature7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature7Hour) {
    this.temperature7Hour = temperature7Hour;
    return this;
  }

  /**
   * Get temperature7Hour
   * @return temperature7Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature7Hour() {
    return temperature7Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE7_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature7Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature7Hour) {
    this.temperature7Hour = temperature7Hour;
  }


  public ServiceCapabilityDataForecast temperature8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature8Hour) {
    this.temperature8Hour = temperature8Hour;
    return this;
  }

  /**
   * Get temperature8Hour
   * @return temperature8Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature8Hour() {
    return temperature8Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE8_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature8Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature8Hour) {
    this.temperature8Hour = temperature8Hour;
  }


  public ServiceCapabilityDataForecast temperature9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature9Hour) {
    this.temperature9Hour = temperature9Hour;
    return this;
  }

  /**
   * Get temperature9Hour
   * @return temperature9Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature9Hour() {
    return temperature9Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE9_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature9Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature9Hour) {
    this.temperature9Hour = temperature9Hour;
  }


  public ServiceCapabilityDataForecast temperature10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature10Hour) {
    this.temperature10Hour = temperature10Hour;
    return this;
  }

  /**
   * Get temperature10Hour
   * @return temperature10Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature10Hour() {
    return temperature10Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE10_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature10Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature10Hour) {
    this.temperature10Hour = temperature10Hour;
  }


  public ServiceCapabilityDataForecast temperature11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature11Hour) {
    this.temperature11Hour = temperature11Hour;
    return this;
  }

  /**
   * Get temperature11Hour
   * @return temperature11Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature11Hour() {
    return temperature11Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE11_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature11Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature11Hour) {
    this.temperature11Hour = temperature11Hour;
  }


  public ServiceCapabilityDataForecast temperature12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature12Hour) {
    this.temperature12Hour = temperature12Hour;
    return this;
  }

  /**
   * Get temperature12Hour
   * @return temperature12Hour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataForecastTemperature1Hour getTemperature12Hour() {
    return temperature12Hour;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE12_HOUR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature12Hour(@jakarta.annotation.Nullable ServiceCapabilityDataForecastTemperature1Hour temperature12Hour) {
    this.temperature12Hour = temperature12Hour;
  }


  /**
   * Return true if this ServiceCapabilityData_forecast object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ServiceCapabilityDataForecast serviceCapabilityDataForecast = (ServiceCapabilityDataForecast) o;
    return Objects.equals(this.lastUpdateTime, serviceCapabilityDataForecast.lastUpdateTime) &&
        Objects.equals(this.vendor, serviceCapabilityDataForecast.vendor) &&
        Objects.equals(this.version, serviceCapabilityDataForecast.version) &&
        Objects.equals(this.precip1Hour, serviceCapabilityDataForecast.precip1Hour) &&
        Objects.equals(this.precipMin1Hour, serviceCapabilityDataForecast.precipMin1Hour) &&
        Objects.equals(this.precipMax1Hour, serviceCapabilityDataForecast.precipMax1Hour) &&
        Objects.equals(this.precip2Hour, serviceCapabilityDataForecast.precip2Hour) &&
        Objects.equals(this.precipMin2Hour, serviceCapabilityDataForecast.precipMin2Hour) &&
        Objects.equals(this.precipMax2Hour, serviceCapabilityDataForecast.precipMax2Hour) &&
        Objects.equals(this.precip3Hour, serviceCapabilityDataForecast.precip3Hour) &&
        Objects.equals(this.precipMin3Hour, serviceCapabilityDataForecast.precipMin3Hour) &&
        Objects.equals(this.precipMax3Hour, serviceCapabilityDataForecast.precipMax3Hour) &&
        Objects.equals(this.precip4Hour, serviceCapabilityDataForecast.precip4Hour) &&
        Objects.equals(this.precipMin4Hour, serviceCapabilityDataForecast.precipMin4Hour) &&
        Objects.equals(this.precipMax4Hour, serviceCapabilityDataForecast.precipMax4Hour) &&
        Objects.equals(this.precip5Hour, serviceCapabilityDataForecast.precip5Hour) &&
        Objects.equals(this.precipMin5Hour, serviceCapabilityDataForecast.precipMin5Hour) &&
        Objects.equals(this.precipMax5Hour, serviceCapabilityDataForecast.precipMax5Hour) &&
        Objects.equals(this.precip6Hour, serviceCapabilityDataForecast.precip6Hour) &&
        Objects.equals(this.precipMin6Hour, serviceCapabilityDataForecast.precipMin6Hour) &&
        Objects.equals(this.precipMax6Hour, serviceCapabilityDataForecast.precipMax6Hour) &&
        Objects.equals(this.precip7Hour, serviceCapabilityDataForecast.precip7Hour) &&
        Objects.equals(this.precipMin7Hour, serviceCapabilityDataForecast.precipMin7Hour) &&
        Objects.equals(this.precipMax7Hour, serviceCapabilityDataForecast.precipMax7Hour) &&
        Objects.equals(this.precip8Hour, serviceCapabilityDataForecast.precip8Hour) &&
        Objects.equals(this.precipMin8Hour, serviceCapabilityDataForecast.precipMin8Hour) &&
        Objects.equals(this.precipMax8Hour, serviceCapabilityDataForecast.precipMax8Hour) &&
        Objects.equals(this.precip9Hour, serviceCapabilityDataForecast.precip9Hour) &&
        Objects.equals(this.precipMin9Hour, serviceCapabilityDataForecast.precipMin9Hour) &&
        Objects.equals(this.precipMax9Hour, serviceCapabilityDataForecast.precipMax9Hour) &&
        Objects.equals(this.precip10Hour, serviceCapabilityDataForecast.precip10Hour) &&
        Objects.equals(this.precipMin10Hour, serviceCapabilityDataForecast.precipMin10Hour) &&
        Objects.equals(this.precipMax10Hour, serviceCapabilityDataForecast.precipMax10Hour) &&
        Objects.equals(this.precip11Hour, serviceCapabilityDataForecast.precip11Hour) &&
        Objects.equals(this.precipMin11Hour, serviceCapabilityDataForecast.precipMin11Hour) &&
        Objects.equals(this.precipMax11Hour, serviceCapabilityDataForecast.precipMax11Hour) &&
        Objects.equals(this.precip12Hour, serviceCapabilityDataForecast.precip12Hour) &&
        Objects.equals(this.precipMin12Hour, serviceCapabilityDataForecast.precipMin12Hour) &&
        Objects.equals(this.precipMax12Hour, serviceCapabilityDataForecast.precipMax12Hour) &&
        Objects.equals(this.precip24Hour, serviceCapabilityDataForecast.precip24Hour) &&
        Objects.equals(this.snow1Hour, serviceCapabilityDataForecast.snow1Hour) &&
        Objects.equals(this.snowMin1Hour, serviceCapabilityDataForecast.snowMin1Hour) &&
        Objects.equals(this.snowMax1Hour, serviceCapabilityDataForecast.snowMax1Hour) &&
        Objects.equals(this.snow2Hour, serviceCapabilityDataForecast.snow2Hour) &&
        Objects.equals(this.snowMin2Hour, serviceCapabilityDataForecast.snowMin2Hour) &&
        Objects.equals(this.snowMax2Hour, serviceCapabilityDataForecast.snowMax2Hour) &&
        Objects.equals(this.snow3Hour, serviceCapabilityDataForecast.snow3Hour) &&
        Objects.equals(this.snowMin3Hour, serviceCapabilityDataForecast.snowMin3Hour) &&
        Objects.equals(this.snowMax3Hour, serviceCapabilityDataForecast.snowMax3Hour) &&
        Objects.equals(this.snow4Hour, serviceCapabilityDataForecast.snow4Hour) &&
        Objects.equals(this.snowMin4Hour, serviceCapabilityDataForecast.snowMin4Hour) &&
        Objects.equals(this.snowMax4Hour, serviceCapabilityDataForecast.snowMax4Hour) &&
        Objects.equals(this.snow5Hour, serviceCapabilityDataForecast.snow5Hour) &&
        Objects.equals(this.snowMin5Hour, serviceCapabilityDataForecast.snowMin5Hour) &&
        Objects.equals(this.snowMax5Hour, serviceCapabilityDataForecast.snowMax5Hour) &&
        Objects.equals(this.snow6Hour, serviceCapabilityDataForecast.snow6Hour) &&
        Objects.equals(this.snowMin6Hour, serviceCapabilityDataForecast.snowMin6Hour) &&
        Objects.equals(this.snowMax6Hour, serviceCapabilityDataForecast.snowMax6Hour) &&
        Objects.equals(this.snow7Hour, serviceCapabilityDataForecast.snow7Hour) &&
        Objects.equals(this.snowMin7Hour, serviceCapabilityDataForecast.snowMin7Hour) &&
        Objects.equals(this.snowMax7Hour, serviceCapabilityDataForecast.snowMax7Hour) &&
        Objects.equals(this.snow8Hour, serviceCapabilityDataForecast.snow8Hour) &&
        Objects.equals(this.snowMin8Hour, serviceCapabilityDataForecast.snowMin8Hour) &&
        Objects.equals(this.snowMax8Hour, serviceCapabilityDataForecast.snowMax8Hour) &&
        Objects.equals(this.snow9Hour, serviceCapabilityDataForecast.snow9Hour) &&
        Objects.equals(this.snowMin9Hour, serviceCapabilityDataForecast.snowMin9Hour) &&
        Objects.equals(this.snowMax9Hour, serviceCapabilityDataForecast.snowMax9Hour) &&
        Objects.equals(this.snow10Hour, serviceCapabilityDataForecast.snow10Hour) &&
        Objects.equals(this.snowMin10Hour, serviceCapabilityDataForecast.snowMin10Hour) &&
        Objects.equals(this.snowMax10Hour, serviceCapabilityDataForecast.snowMax10Hour) &&
        Objects.equals(this.snow11Hour, serviceCapabilityDataForecast.snow11Hour) &&
        Objects.equals(this.snowMin11Hour, serviceCapabilityDataForecast.snowMin11Hour) &&
        Objects.equals(this.snowMax11Hour, serviceCapabilityDataForecast.snowMax11Hour) &&
        Objects.equals(this.snow12Hour, serviceCapabilityDataForecast.snow12Hour) &&
        Objects.equals(this.snowMin12Hour, serviceCapabilityDataForecast.snowMin12Hour) &&
        Objects.equals(this.snowMax12Hour, serviceCapabilityDataForecast.snowMax12Hour) &&
        Objects.equals(this.snow24Hour, serviceCapabilityDataForecast.snow24Hour) &&
        Objects.equals(this.temperature1Hour, serviceCapabilityDataForecast.temperature1Hour) &&
        Objects.equals(this.temperature2Hour, serviceCapabilityDataForecast.temperature2Hour) &&
        Objects.equals(this.temperature3Hour, serviceCapabilityDataForecast.temperature3Hour) &&
        Objects.equals(this.temperature4Hour, serviceCapabilityDataForecast.temperature4Hour) &&
        Objects.equals(this.temperature5Hour, serviceCapabilityDataForecast.temperature5Hour) &&
        Objects.equals(this.temperature6Hour, serviceCapabilityDataForecast.temperature6Hour) &&
        Objects.equals(this.temperature7Hour, serviceCapabilityDataForecast.temperature7Hour) &&
        Objects.equals(this.temperature8Hour, serviceCapabilityDataForecast.temperature8Hour) &&
        Objects.equals(this.temperature9Hour, serviceCapabilityDataForecast.temperature9Hour) &&
        Objects.equals(this.temperature10Hour, serviceCapabilityDataForecast.temperature10Hour) &&
        Objects.equals(this.temperature11Hour, serviceCapabilityDataForecast.temperature11Hour) &&
        Objects.equals(this.temperature12Hour, serviceCapabilityDataForecast.temperature12Hour);
  }

  @Override
  public int hashCode() {
    return Objects.hash(lastUpdateTime, vendor, version, precip1Hour, precipMin1Hour, precipMax1Hour, precip2Hour, precipMin2Hour, precipMax2Hour, precip3Hour, precipMin3Hour, precipMax3Hour, precip4Hour, precipMin4Hour, precipMax4Hour, precip5Hour, precipMin5Hour, precipMax5Hour, precip6Hour, precipMin6Hour, precipMax6Hour, precip7Hour, precipMin7Hour, precipMax7Hour, precip8Hour, precipMin8Hour, precipMax8Hour, precip9Hour, precipMin9Hour, precipMax9Hour, precip10Hour, precipMin10Hour, precipMax10Hour, precip11Hour, precipMin11Hour, precipMax11Hour, precip12Hour, precipMin12Hour, precipMax12Hour, precip24Hour, snow1Hour, snowMin1Hour, snowMax1Hour, snow2Hour, snowMin2Hour, snowMax2Hour, snow3Hour, snowMin3Hour, snowMax3Hour, snow4Hour, snowMin4Hour, snowMax4Hour, snow5Hour, snowMin5Hour, snowMax5Hour, snow6Hour, snowMin6Hour, snowMax6Hour, snow7Hour, snowMin7Hour, snowMax7Hour, snow8Hour, snowMin8Hour, snowMax8Hour, snow9Hour, snowMin9Hour, snowMax9Hour, snow10Hour, snowMin10Hour, snowMax10Hour, snow11Hour, snowMin11Hour, snowMax11Hour, snow12Hour, snowMin12Hour, snowMax12Hour, snow24Hour, temperature1Hour, temperature2Hour, temperature3Hour, temperature4Hour, temperature5Hour, temperature6Hour, temperature7Hour, temperature8Hour, temperature9Hour, temperature10Hour, temperature11Hour, temperature12Hour);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ServiceCapabilityDataForecast {\n");
    sb.append("    lastUpdateTime: ").append(toIndentedString(lastUpdateTime)).append("\n");
    sb.append("    vendor: ").append(toIndentedString(vendor)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    precip1Hour: ").append(toIndentedString(precip1Hour)).append("\n");
    sb.append("    precipMin1Hour: ").append(toIndentedString(precipMin1Hour)).append("\n");
    sb.append("    precipMax1Hour: ").append(toIndentedString(precipMax1Hour)).append("\n");
    sb.append("    precip2Hour: ").append(toIndentedString(precip2Hour)).append("\n");
    sb.append("    precipMin2Hour: ").append(toIndentedString(precipMin2Hour)).append("\n");
    sb.append("    precipMax2Hour: ").append(toIndentedString(precipMax2Hour)).append("\n");
    sb.append("    precip3Hour: ").append(toIndentedString(precip3Hour)).append("\n");
    sb.append("    precipMin3Hour: ").append(toIndentedString(precipMin3Hour)).append("\n");
    sb.append("    precipMax3Hour: ").append(toIndentedString(precipMax3Hour)).append("\n");
    sb.append("    precip4Hour: ").append(toIndentedString(precip4Hour)).append("\n");
    sb.append("    precipMin4Hour: ").append(toIndentedString(precipMin4Hour)).append("\n");
    sb.append("    precipMax4Hour: ").append(toIndentedString(precipMax4Hour)).append("\n");
    sb.append("    precip5Hour: ").append(toIndentedString(precip5Hour)).append("\n");
    sb.append("    precipMin5Hour: ").append(toIndentedString(precipMin5Hour)).append("\n");
    sb.append("    precipMax5Hour: ").append(toIndentedString(precipMax5Hour)).append("\n");
    sb.append("    precip6Hour: ").append(toIndentedString(precip6Hour)).append("\n");
    sb.append("    precipMin6Hour: ").append(toIndentedString(precipMin6Hour)).append("\n");
    sb.append("    precipMax6Hour: ").append(toIndentedString(precipMax6Hour)).append("\n");
    sb.append("    precip7Hour: ").append(toIndentedString(precip7Hour)).append("\n");
    sb.append("    precipMin7Hour: ").append(toIndentedString(precipMin7Hour)).append("\n");
    sb.append("    precipMax7Hour: ").append(toIndentedString(precipMax7Hour)).append("\n");
    sb.append("    precip8Hour: ").append(toIndentedString(precip8Hour)).append("\n");
    sb.append("    precipMin8Hour: ").append(toIndentedString(precipMin8Hour)).append("\n");
    sb.append("    precipMax8Hour: ").append(toIndentedString(precipMax8Hour)).append("\n");
    sb.append("    precip9Hour: ").append(toIndentedString(precip9Hour)).append("\n");
    sb.append("    precipMin9Hour: ").append(toIndentedString(precipMin9Hour)).append("\n");
    sb.append("    precipMax9Hour: ").append(toIndentedString(precipMax9Hour)).append("\n");
    sb.append("    precip10Hour: ").append(toIndentedString(precip10Hour)).append("\n");
    sb.append("    precipMin10Hour: ").append(toIndentedString(precipMin10Hour)).append("\n");
    sb.append("    precipMax10Hour: ").append(toIndentedString(precipMax10Hour)).append("\n");
    sb.append("    precip11Hour: ").append(toIndentedString(precip11Hour)).append("\n");
    sb.append("    precipMin11Hour: ").append(toIndentedString(precipMin11Hour)).append("\n");
    sb.append("    precipMax11Hour: ").append(toIndentedString(precipMax11Hour)).append("\n");
    sb.append("    precip12Hour: ").append(toIndentedString(precip12Hour)).append("\n");
    sb.append("    precipMin12Hour: ").append(toIndentedString(precipMin12Hour)).append("\n");
    sb.append("    precipMax12Hour: ").append(toIndentedString(precipMax12Hour)).append("\n");
    sb.append("    precip24Hour: ").append(toIndentedString(precip24Hour)).append("\n");
    sb.append("    snow1Hour: ").append(toIndentedString(snow1Hour)).append("\n");
    sb.append("    snowMin1Hour: ").append(toIndentedString(snowMin1Hour)).append("\n");
    sb.append("    snowMax1Hour: ").append(toIndentedString(snowMax1Hour)).append("\n");
    sb.append("    snow2Hour: ").append(toIndentedString(snow2Hour)).append("\n");
    sb.append("    snowMin2Hour: ").append(toIndentedString(snowMin2Hour)).append("\n");
    sb.append("    snowMax2Hour: ").append(toIndentedString(snowMax2Hour)).append("\n");
    sb.append("    snow3Hour: ").append(toIndentedString(snow3Hour)).append("\n");
    sb.append("    snowMin3Hour: ").append(toIndentedString(snowMin3Hour)).append("\n");
    sb.append("    snowMax3Hour: ").append(toIndentedString(snowMax3Hour)).append("\n");
    sb.append("    snow4Hour: ").append(toIndentedString(snow4Hour)).append("\n");
    sb.append("    snowMin4Hour: ").append(toIndentedString(snowMin4Hour)).append("\n");
    sb.append("    snowMax4Hour: ").append(toIndentedString(snowMax4Hour)).append("\n");
    sb.append("    snow5Hour: ").append(toIndentedString(snow5Hour)).append("\n");
    sb.append("    snowMin5Hour: ").append(toIndentedString(snowMin5Hour)).append("\n");
    sb.append("    snowMax5Hour: ").append(toIndentedString(snowMax5Hour)).append("\n");
    sb.append("    snow6Hour: ").append(toIndentedString(snow6Hour)).append("\n");
    sb.append("    snowMin6Hour: ").append(toIndentedString(snowMin6Hour)).append("\n");
    sb.append("    snowMax6Hour: ").append(toIndentedString(snowMax6Hour)).append("\n");
    sb.append("    snow7Hour: ").append(toIndentedString(snow7Hour)).append("\n");
    sb.append("    snowMin7Hour: ").append(toIndentedString(snowMin7Hour)).append("\n");
    sb.append("    snowMax7Hour: ").append(toIndentedString(snowMax7Hour)).append("\n");
    sb.append("    snow8Hour: ").append(toIndentedString(snow8Hour)).append("\n");
    sb.append("    snowMin8Hour: ").append(toIndentedString(snowMin8Hour)).append("\n");
    sb.append("    snowMax8Hour: ").append(toIndentedString(snowMax8Hour)).append("\n");
    sb.append("    snow9Hour: ").append(toIndentedString(snow9Hour)).append("\n");
    sb.append("    snowMin9Hour: ").append(toIndentedString(snowMin9Hour)).append("\n");
    sb.append("    snowMax9Hour: ").append(toIndentedString(snowMax9Hour)).append("\n");
    sb.append("    snow10Hour: ").append(toIndentedString(snow10Hour)).append("\n");
    sb.append("    snowMin10Hour: ").append(toIndentedString(snowMin10Hour)).append("\n");
    sb.append("    snowMax10Hour: ").append(toIndentedString(snowMax10Hour)).append("\n");
    sb.append("    snow11Hour: ").append(toIndentedString(snow11Hour)).append("\n");
    sb.append("    snowMin11Hour: ").append(toIndentedString(snowMin11Hour)).append("\n");
    sb.append("    snowMax11Hour: ").append(toIndentedString(snowMax11Hour)).append("\n");
    sb.append("    snow12Hour: ").append(toIndentedString(snow12Hour)).append("\n");
    sb.append("    snowMin12Hour: ").append(toIndentedString(snowMin12Hour)).append("\n");
    sb.append("    snowMax12Hour: ").append(toIndentedString(snowMax12Hour)).append("\n");
    sb.append("    snow24Hour: ").append(toIndentedString(snow24Hour)).append("\n");
    sb.append("    temperature1Hour: ").append(toIndentedString(temperature1Hour)).append("\n");
    sb.append("    temperature2Hour: ").append(toIndentedString(temperature2Hour)).append("\n");
    sb.append("    temperature3Hour: ").append(toIndentedString(temperature3Hour)).append("\n");
    sb.append("    temperature4Hour: ").append(toIndentedString(temperature4Hour)).append("\n");
    sb.append("    temperature5Hour: ").append(toIndentedString(temperature5Hour)).append("\n");
    sb.append("    temperature6Hour: ").append(toIndentedString(temperature6Hour)).append("\n");
    sb.append("    temperature7Hour: ").append(toIndentedString(temperature7Hour)).append("\n");
    sb.append("    temperature8Hour: ").append(toIndentedString(temperature8Hour)).append("\n");
    sb.append("    temperature9Hour: ").append(toIndentedString(temperature9Hour)).append("\n");
    sb.append("    temperature10Hour: ").append(toIndentedString(temperature10Hour)).append("\n");
    sb.append("    temperature11Hour: ").append(toIndentedString(temperature11Hour)).append("\n");
    sb.append("    temperature12Hour: ").append(toIndentedString(temperature12Hour)).append("\n");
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

