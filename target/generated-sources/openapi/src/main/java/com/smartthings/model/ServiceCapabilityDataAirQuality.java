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
import com.smartthings.model.ServiceCapabilityDataAirQualityAirQualityIndex;
import com.smartthings.model.ServiceCapabilityDataAirQualityCoAmount;
import com.smartthings.model.ServiceCapabilityDataAirQualityCoIndex;
import com.smartthings.model.ServiceCapabilityDataAirQualityNo2Amount;
import com.smartthings.model.ServiceCapabilityDataAirQualityNo2Index;
import com.smartthings.model.ServiceCapabilityDataAirQualityO3Amount;
import com.smartthings.model.ServiceCapabilityDataAirQualityO3Index;
import com.smartthings.model.ServiceCapabilityDataAirQualityPm10Amount;
import com.smartthings.model.ServiceCapabilityDataAirQualityPm10Index;
import com.smartthings.model.ServiceCapabilityDataAirQualityPm25Amount;
import com.smartthings.model.ServiceCapabilityDataAirQualityPm25Index;
import com.smartthings.model.ServiceCapabilityDataAirQualitySo2Amount;
import com.smartthings.model.ServiceCapabilityDataAirQualitySo2Index;
import com.smartthings.model.ServiceCapabilityDataAirQualityVendor;
import com.smartthings.model.ServiceCapabilityDataAirQualityVersion;
import com.smartthings.model.ServiceCapabilityDataAlertInnerLastUpdateTime;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * ServiceCapabilityDataAirQuality
 */
@JsonPropertyOrder({
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_LAST_UPDATE_TIME,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_VENDOR,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_VERSION,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_AIR_QUALITY_INDEX,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_O3_AMOUNT,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_O3_INDEX,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_NO2_AMOUNT,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_NO2_INDEX,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_SO2_AMOUNT,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_SO2_INDEX,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_CO_AMOUNT,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_CO_INDEX,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_PM10_AMOUNT,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_PM10_INDEX,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_PM25_AMOUNT,
  ServiceCapabilityDataAirQuality.JSON_PROPERTY_PM25_INDEX
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class ServiceCapabilityDataAirQuality {
  public static final String JSON_PROPERTY_LAST_UPDATE_TIME = "lastUpdateTime";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAlertInnerLastUpdateTime lastUpdateTime;

  public static final String JSON_PROPERTY_VENDOR = "vendor";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityVendor vendor;

  public static final String JSON_PROPERTY_VERSION = "version";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityVersion version;

  public static final String JSON_PROPERTY_AIR_QUALITY_INDEX = "airQualityIndex";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityAirQualityIndex airQualityIndex;

  public static final String JSON_PROPERTY_O3_AMOUNT = "o3Amount";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityO3Amount o3Amount;

  public static final String JSON_PROPERTY_O3_INDEX = "o3Index";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityO3Index o3Index;

  public static final String JSON_PROPERTY_NO2_AMOUNT = "no2Amount";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityNo2Amount no2Amount;

  public static final String JSON_PROPERTY_NO2_INDEX = "no2Index";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityNo2Index no2Index;

  public static final String JSON_PROPERTY_SO2_AMOUNT = "so2Amount";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualitySo2Amount so2Amount;

  public static final String JSON_PROPERTY_SO2_INDEX = "so2Index";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualitySo2Index so2Index;

  public static final String JSON_PROPERTY_CO_AMOUNT = "coAmount";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityCoAmount coAmount;

  public static final String JSON_PROPERTY_CO_INDEX = "coIndex";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityCoIndex coIndex;

  public static final String JSON_PROPERTY_PM10_AMOUNT = "pm10Amount";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityPm10Amount pm10Amount;

  public static final String JSON_PROPERTY_PM10_INDEX = "pm10Index";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityPm10Index pm10Index;

  public static final String JSON_PROPERTY_PM25_AMOUNT = "pm25Amount";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityPm25Amount pm25Amount;

  public static final String JSON_PROPERTY_PM25_INDEX = "pm25Index";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityPm25Index pm25Index;

  public ServiceCapabilityDataAirQuality() { 
  }

  public ServiceCapabilityDataAirQuality lastUpdateTime(@jakarta.annotation.Nullable ServiceCapabilityDataAlertInnerLastUpdateTime lastUpdateTime) {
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


  public ServiceCapabilityDataAirQuality vendor(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVendor vendor) {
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


  public ServiceCapabilityDataAirQuality version(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVersion version) {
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


  public ServiceCapabilityDataAirQuality airQualityIndex(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityAirQualityIndex airQualityIndex) {
    this.airQualityIndex = airQualityIndex;
    return this;
  }

  /**
   * Get airQualityIndex
   * @return airQualityIndex
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_AIR_QUALITY_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityAirQualityIndex getAirQualityIndex() {
    return airQualityIndex;
  }


  @JsonProperty(value = JSON_PROPERTY_AIR_QUALITY_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAirQualityIndex(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityAirQualityIndex airQualityIndex) {
    this.airQualityIndex = airQualityIndex;
  }


  public ServiceCapabilityDataAirQuality o3Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityO3Amount o3Amount) {
    this.o3Amount = o3Amount;
    return this;
  }

  /**
   * Get o3Amount
   * @return o3Amount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_O3_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityO3Amount getO3Amount() {
    return o3Amount;
  }


  @JsonProperty(value = JSON_PROPERTY_O3_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setO3Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityO3Amount o3Amount) {
    this.o3Amount = o3Amount;
  }


  public ServiceCapabilityDataAirQuality o3Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityO3Index o3Index) {
    this.o3Index = o3Index;
    return this;
  }

  /**
   * Get o3Index
   * @return o3Index
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_O3_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityO3Index getO3Index() {
    return o3Index;
  }


  @JsonProperty(value = JSON_PROPERTY_O3_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setO3Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityO3Index o3Index) {
    this.o3Index = o3Index;
  }


  public ServiceCapabilityDataAirQuality no2Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityNo2Amount no2Amount) {
    this.no2Amount = no2Amount;
    return this;
  }

  /**
   * Get no2Amount
   * @return no2Amount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_NO2_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityNo2Amount getNo2Amount() {
    return no2Amount;
  }


  @JsonProperty(value = JSON_PROPERTY_NO2_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setNo2Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityNo2Amount no2Amount) {
    this.no2Amount = no2Amount;
  }


  public ServiceCapabilityDataAirQuality no2Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityNo2Index no2Index) {
    this.no2Index = no2Index;
    return this;
  }

  /**
   * Get no2Index
   * @return no2Index
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_NO2_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityNo2Index getNo2Index() {
    return no2Index;
  }


  @JsonProperty(value = JSON_PROPERTY_NO2_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setNo2Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityNo2Index no2Index) {
    this.no2Index = no2Index;
  }


  public ServiceCapabilityDataAirQuality so2Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualitySo2Amount so2Amount) {
    this.so2Amount = so2Amount;
    return this;
  }

  /**
   * Get so2Amount
   * @return so2Amount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SO2_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualitySo2Amount getSo2Amount() {
    return so2Amount;
  }


  @JsonProperty(value = JSON_PROPERTY_SO2_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSo2Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualitySo2Amount so2Amount) {
    this.so2Amount = so2Amount;
  }


  public ServiceCapabilityDataAirQuality so2Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualitySo2Index so2Index) {
    this.so2Index = so2Index;
    return this;
  }

  /**
   * Get so2Index
   * @return so2Index
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SO2_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualitySo2Index getSo2Index() {
    return so2Index;
  }


  @JsonProperty(value = JSON_PROPERTY_SO2_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSo2Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualitySo2Index so2Index) {
    this.so2Index = so2Index;
  }


  public ServiceCapabilityDataAirQuality coAmount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityCoAmount coAmount) {
    this.coAmount = coAmount;
    return this;
  }

  /**
   * Get coAmount
   * @return coAmount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CO_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityCoAmount getCoAmount() {
    return coAmount;
  }


  @JsonProperty(value = JSON_PROPERTY_CO_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCoAmount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityCoAmount coAmount) {
    this.coAmount = coAmount;
  }


  public ServiceCapabilityDataAirQuality coIndex(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityCoIndex coIndex) {
    this.coIndex = coIndex;
    return this;
  }

  /**
   * Get coIndex
   * @return coIndex
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CO_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityCoIndex getCoIndex() {
    return coIndex;
  }


  @JsonProperty(value = JSON_PROPERTY_CO_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCoIndex(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityCoIndex coIndex) {
    this.coIndex = coIndex;
  }


  public ServiceCapabilityDataAirQuality pm10Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityPm10Amount pm10Amount) {
    this.pm10Amount = pm10Amount;
    return this;
  }

  /**
   * Get pm10Amount
   * @return pm10Amount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityPm10Amount getPm10Amount() {
    return pm10Amount;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityPm10Amount pm10Amount) {
    this.pm10Amount = pm10Amount;
  }


  public ServiceCapabilityDataAirQuality pm10Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityPm10Index pm10Index) {
    this.pm10Index = pm10Index;
    return this;
  }

  /**
   * Get pm10Index
   * @return pm10Index
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityPm10Index getPm10Index() {
    return pm10Index;
  }


  @JsonProperty(value = JSON_PROPERTY_PM10_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm10Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityPm10Index pm10Index) {
    this.pm10Index = pm10Index;
  }


  public ServiceCapabilityDataAirQuality pm25Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityPm25Amount pm25Amount) {
    this.pm25Amount = pm25Amount;
    return this;
  }

  /**
   * Get pm25Amount
   * @return pm25Amount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityPm25Amount getPm25Amount() {
    return pm25Amount;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Amount(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityPm25Amount pm25Amount) {
    this.pm25Amount = pm25Amount;
  }


  public ServiceCapabilityDataAirQuality pm25Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityPm25Index pm25Index) {
    this.pm25Index = pm25Index;
    return this;
  }

  /**
   * Get pm25Index
   * @return pm25Index
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataAirQualityPm25Index getPm25Index() {
    return pm25Index;
  }


  @JsonProperty(value = JSON_PROPERTY_PM25_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPm25Index(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityPm25Index pm25Index) {
    this.pm25Index = pm25Index;
  }


  /**
   * Return true if this ServiceCapabilityData_airQuality object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ServiceCapabilityDataAirQuality serviceCapabilityDataAirQuality = (ServiceCapabilityDataAirQuality) o;
    return Objects.equals(this.lastUpdateTime, serviceCapabilityDataAirQuality.lastUpdateTime) &&
        Objects.equals(this.vendor, serviceCapabilityDataAirQuality.vendor) &&
        Objects.equals(this.version, serviceCapabilityDataAirQuality.version) &&
        Objects.equals(this.airQualityIndex, serviceCapabilityDataAirQuality.airQualityIndex) &&
        Objects.equals(this.o3Amount, serviceCapabilityDataAirQuality.o3Amount) &&
        Objects.equals(this.o3Index, serviceCapabilityDataAirQuality.o3Index) &&
        Objects.equals(this.no2Amount, serviceCapabilityDataAirQuality.no2Amount) &&
        Objects.equals(this.no2Index, serviceCapabilityDataAirQuality.no2Index) &&
        Objects.equals(this.so2Amount, serviceCapabilityDataAirQuality.so2Amount) &&
        Objects.equals(this.so2Index, serviceCapabilityDataAirQuality.so2Index) &&
        Objects.equals(this.coAmount, serviceCapabilityDataAirQuality.coAmount) &&
        Objects.equals(this.coIndex, serviceCapabilityDataAirQuality.coIndex) &&
        Objects.equals(this.pm10Amount, serviceCapabilityDataAirQuality.pm10Amount) &&
        Objects.equals(this.pm10Index, serviceCapabilityDataAirQuality.pm10Index) &&
        Objects.equals(this.pm25Amount, serviceCapabilityDataAirQuality.pm25Amount) &&
        Objects.equals(this.pm25Index, serviceCapabilityDataAirQuality.pm25Index);
  }

  @Override
  public int hashCode() {
    return Objects.hash(lastUpdateTime, vendor, version, airQualityIndex, o3Amount, o3Index, no2Amount, no2Index, so2Amount, so2Index, coAmount, coIndex, pm10Amount, pm10Index, pm25Amount, pm25Index);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ServiceCapabilityDataAirQuality {\n");
    sb.append("    lastUpdateTime: ").append(toIndentedString(lastUpdateTime)).append("\n");
    sb.append("    vendor: ").append(toIndentedString(vendor)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    airQualityIndex: ").append(toIndentedString(airQualityIndex)).append("\n");
    sb.append("    o3Amount: ").append(toIndentedString(o3Amount)).append("\n");
    sb.append("    o3Index: ").append(toIndentedString(o3Index)).append("\n");
    sb.append("    no2Amount: ").append(toIndentedString(no2Amount)).append("\n");
    sb.append("    no2Index: ").append(toIndentedString(no2Index)).append("\n");
    sb.append("    so2Amount: ").append(toIndentedString(so2Amount)).append("\n");
    sb.append("    so2Index: ").append(toIndentedString(so2Index)).append("\n");
    sb.append("    coAmount: ").append(toIndentedString(coAmount)).append("\n");
    sb.append("    coIndex: ").append(toIndentedString(coIndex)).append("\n");
    sb.append("    pm10Amount: ").append(toIndentedString(pm10Amount)).append("\n");
    sb.append("    pm10Index: ").append(toIndentedString(pm10Index)).append("\n");
    sb.append("    pm25Amount: ").append(toIndentedString(pm25Amount)).append("\n");
    sb.append("    pm25Index: ").append(toIndentedString(pm25Index)).append("\n");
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

