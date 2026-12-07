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
import com.smartthings.model.ServiceCapabilityDataWeatherCloudCeiling;
import com.smartthings.model.ServiceCapabilityDataWeatherCloudCoverPhrase;
import com.smartthings.model.ServiceCapabilityDataWeatherConditionState;
import com.smartthings.model.ServiceCapabilityDataWeatherDailyOr24hMaxTemperature;
import com.smartthings.model.ServiceCapabilityDataWeatherDailyOr24hMinTemperature;
import com.smartthings.model.ServiceCapabilityDataWeatherIconCode;
import com.smartthings.model.ServiceCapabilityDataWeatherRelativeHumidity;
import com.smartthings.model.ServiceCapabilityDataWeatherSunriseTimeLocal;
import com.smartthings.model.ServiceCapabilityDataWeatherSunsetTimeLocal;
import com.smartthings.model.ServiceCapabilityDataWeatherTemperature;
import com.smartthings.model.ServiceCapabilityDataWeatherTemperatureFeelsLike;
import com.smartthings.model.ServiceCapabilityDataWeatherUvDescription;
import com.smartthings.model.ServiceCapabilityDataWeatherUvIndex;
import com.smartthings.model.ServiceCapabilityDataWeatherVisibility;
import com.smartthings.model.ServiceCapabilityDataWeatherWeatherDetailUrl;
import com.smartthings.model.ServiceCapabilityDataWeatherWindDirection;
import com.smartthings.model.ServiceCapabilityDataWeatherWindDirectionCardinal;
import com.smartthings.model.ServiceCapabilityDataWeatherWindGust;
import com.smartthings.model.ServiceCapabilityDataWeatherWindSpeed;
import com.smartthings.model.ServiceCapabilityDataWeatherWxPhraseLong;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * ServiceCapabilityDataWeather
 */
@JsonPropertyOrder({
  ServiceCapabilityDataWeather.JSON_PROPERTY_LAST_UPDATE_TIME,
  ServiceCapabilityDataWeather.JSON_PROPERTY_VENDOR,
  ServiceCapabilityDataWeather.JSON_PROPERTY_VERSION,
  ServiceCapabilityDataWeather.JSON_PROPERTY_CLOUD_CEILING,
  ServiceCapabilityDataWeather.JSON_PROPERTY_CLOUD_COVER_PHRASE,
  ServiceCapabilityDataWeather.JSON_PROPERTY_ICON_CODE,
  ServiceCapabilityDataWeather.JSON_PROPERTY_CONDITION_STATE,
  ServiceCapabilityDataWeather.JSON_PROPERTY_RELATIVE_HUMIDITY,
  ServiceCapabilityDataWeather.JSON_PROPERTY_SUNRISE_TIME_LOCAL,
  ServiceCapabilityDataWeather.JSON_PROPERTY_SUNSET_TIME_LOCAL,
  ServiceCapabilityDataWeather.JSON_PROPERTY_TEMPERATURE,
  ServiceCapabilityDataWeather.JSON_PROPERTY_TEMPERATURE_FEELS_LIKE,
  ServiceCapabilityDataWeather.JSON_PROPERTY_DAILY_OR24H_MIN_TEMPERATURE,
  ServiceCapabilityDataWeather.JSON_PROPERTY_DAILY_OR24H_MAX_TEMPERATURE,
  ServiceCapabilityDataWeather.JSON_PROPERTY_UV_DESCRIPTION,
  ServiceCapabilityDataWeather.JSON_PROPERTY_UV_INDEX,
  ServiceCapabilityDataWeather.JSON_PROPERTY_VISIBILITY,
  ServiceCapabilityDataWeather.JSON_PROPERTY_WEATHER_DETAIL_URL,
  ServiceCapabilityDataWeather.JSON_PROPERTY_WIND_DIRECTION,
  ServiceCapabilityDataWeather.JSON_PROPERTY_WIND_DIRECTION_CARDINAL,
  ServiceCapabilityDataWeather.JSON_PROPERTY_WIND_GUST,
  ServiceCapabilityDataWeather.JSON_PROPERTY_WIND_SPEED,
  ServiceCapabilityDataWeather.JSON_PROPERTY_WX_PHRASE_LONG
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class ServiceCapabilityDataWeather {
  public static final String JSON_PROPERTY_LAST_UPDATE_TIME = "lastUpdateTime";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAlertInnerLastUpdateTime lastUpdateTime;

  public static final String JSON_PROPERTY_VENDOR = "vendor";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityVendor vendor;

  public static final String JSON_PROPERTY_VERSION = "version";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataAirQualityVersion version;

  public static final String JSON_PROPERTY_CLOUD_CEILING = "cloudCeiling";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherCloudCeiling cloudCeiling;

  public static final String JSON_PROPERTY_CLOUD_COVER_PHRASE = "cloudCoverPhrase";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherCloudCoverPhrase cloudCoverPhrase;

  public static final String JSON_PROPERTY_ICON_CODE = "iconCode";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherIconCode iconCode;

  public static final String JSON_PROPERTY_CONDITION_STATE = "conditionState";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherConditionState conditionState;

  public static final String JSON_PROPERTY_RELATIVE_HUMIDITY = "relativeHumidity";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherRelativeHumidity relativeHumidity;

  public static final String JSON_PROPERTY_SUNRISE_TIME_LOCAL = "sunriseTimeLocal";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherSunriseTimeLocal sunriseTimeLocal;

  public static final String JSON_PROPERTY_SUNSET_TIME_LOCAL = "sunsetTimeLocal";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherSunsetTimeLocal sunsetTimeLocal;

  public static final String JSON_PROPERTY_TEMPERATURE = "temperature";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherTemperature temperature;

  public static final String JSON_PROPERTY_TEMPERATURE_FEELS_LIKE = "temperatureFeelsLike";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherTemperatureFeelsLike temperatureFeelsLike;

  public static final String JSON_PROPERTY_DAILY_OR24H_MIN_TEMPERATURE = "dailyOr24hMinTemperature";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherDailyOr24hMinTemperature dailyOr24hMinTemperature;

  public static final String JSON_PROPERTY_DAILY_OR24H_MAX_TEMPERATURE = "dailyOr24hMaxTemperature";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherDailyOr24hMaxTemperature dailyOr24hMaxTemperature;

  public static final String JSON_PROPERTY_UV_DESCRIPTION = "uvDescription";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherUvDescription uvDescription;

  public static final String JSON_PROPERTY_UV_INDEX = "uvIndex";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherUvIndex uvIndex;

  public static final String JSON_PROPERTY_VISIBILITY = "visibility";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherVisibility visibility;

  public static final String JSON_PROPERTY_WEATHER_DETAIL_URL = "weatherDetailUrl";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherWeatherDetailUrl weatherDetailUrl;

  public static final String JSON_PROPERTY_WIND_DIRECTION = "windDirection";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherWindDirection windDirection;

  public static final String JSON_PROPERTY_WIND_DIRECTION_CARDINAL = "windDirectionCardinal";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherWindDirectionCardinal windDirectionCardinal;

  public static final String JSON_PROPERTY_WIND_GUST = "windGust";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherWindGust windGust;

  public static final String JSON_PROPERTY_WIND_SPEED = "windSpeed";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherWindSpeed windSpeed;

  public static final String JSON_PROPERTY_WX_PHRASE_LONG = "wxPhraseLong";
  @jakarta.annotation.Nullable
  private ServiceCapabilityDataWeatherWxPhraseLong wxPhraseLong;

  public ServiceCapabilityDataWeather() { 
  }

  public ServiceCapabilityDataWeather lastUpdateTime(@jakarta.annotation.Nullable ServiceCapabilityDataAlertInnerLastUpdateTime lastUpdateTime) {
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


  public ServiceCapabilityDataWeather vendor(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVendor vendor) {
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


  public ServiceCapabilityDataWeather version(@jakarta.annotation.Nullable ServiceCapabilityDataAirQualityVersion version) {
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


  public ServiceCapabilityDataWeather cloudCeiling(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherCloudCeiling cloudCeiling) {
    this.cloudCeiling = cloudCeiling;
    return this;
  }

  /**
   * Get cloudCeiling
   * @return cloudCeiling
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CLOUD_CEILING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherCloudCeiling getCloudCeiling() {
    return cloudCeiling;
  }


  @JsonProperty(value = JSON_PROPERTY_CLOUD_CEILING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCloudCeiling(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherCloudCeiling cloudCeiling) {
    this.cloudCeiling = cloudCeiling;
  }


  public ServiceCapabilityDataWeather cloudCoverPhrase(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherCloudCoverPhrase cloudCoverPhrase) {
    this.cloudCoverPhrase = cloudCoverPhrase;
    return this;
  }

  /**
   * Get cloudCoverPhrase
   * @return cloudCoverPhrase
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CLOUD_COVER_PHRASE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherCloudCoverPhrase getCloudCoverPhrase() {
    return cloudCoverPhrase;
  }


  @JsonProperty(value = JSON_PROPERTY_CLOUD_COVER_PHRASE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCloudCoverPhrase(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherCloudCoverPhrase cloudCoverPhrase) {
    this.cloudCoverPhrase = cloudCoverPhrase;
  }


  public ServiceCapabilityDataWeather iconCode(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherIconCode iconCode) {
    this.iconCode = iconCode;
    return this;
  }

  /**
   * Get iconCode
   * @return iconCode
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ICON_CODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherIconCode getIconCode() {
    return iconCode;
  }


  @JsonProperty(value = JSON_PROPERTY_ICON_CODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIconCode(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherIconCode iconCode) {
    this.iconCode = iconCode;
  }


  public ServiceCapabilityDataWeather conditionState(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherConditionState conditionState) {
    this.conditionState = conditionState;
    return this;
  }

  /**
   * Get conditionState
   * @return conditionState
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CONDITION_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherConditionState getConditionState() {
    return conditionState;
  }


  @JsonProperty(value = JSON_PROPERTY_CONDITION_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setConditionState(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherConditionState conditionState) {
    this.conditionState = conditionState;
  }


  public ServiceCapabilityDataWeather relativeHumidity(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherRelativeHumidity relativeHumidity) {
    this.relativeHumidity = relativeHumidity;
    return this;
  }

  /**
   * Get relativeHumidity
   * @return relativeHumidity
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_RELATIVE_HUMIDITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherRelativeHumidity getRelativeHumidity() {
    return relativeHumidity;
  }


  @JsonProperty(value = JSON_PROPERTY_RELATIVE_HUMIDITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRelativeHumidity(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherRelativeHumidity relativeHumidity) {
    this.relativeHumidity = relativeHumidity;
  }


  public ServiceCapabilityDataWeather sunriseTimeLocal(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherSunriseTimeLocal sunriseTimeLocal) {
    this.sunriseTimeLocal = sunriseTimeLocal;
    return this;
  }

  /**
   * Get sunriseTimeLocal
   * @return sunriseTimeLocal
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SUNRISE_TIME_LOCAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherSunriseTimeLocal getSunriseTimeLocal() {
    return sunriseTimeLocal;
  }


  @JsonProperty(value = JSON_PROPERTY_SUNRISE_TIME_LOCAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSunriseTimeLocal(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherSunriseTimeLocal sunriseTimeLocal) {
    this.sunriseTimeLocal = sunriseTimeLocal;
  }


  public ServiceCapabilityDataWeather sunsetTimeLocal(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherSunsetTimeLocal sunsetTimeLocal) {
    this.sunsetTimeLocal = sunsetTimeLocal;
    return this;
  }

  /**
   * Get sunsetTimeLocal
   * @return sunsetTimeLocal
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SUNSET_TIME_LOCAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherSunsetTimeLocal getSunsetTimeLocal() {
    return sunsetTimeLocal;
  }


  @JsonProperty(value = JSON_PROPERTY_SUNSET_TIME_LOCAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSunsetTimeLocal(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherSunsetTimeLocal sunsetTimeLocal) {
    this.sunsetTimeLocal = sunsetTimeLocal;
  }


  public ServiceCapabilityDataWeather temperature(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherTemperature temperature) {
    this.temperature = temperature;
    return this;
  }

  /**
   * Get temperature
   * @return temperature
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherTemperature getTemperature() {
    return temperature;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperature(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherTemperature temperature) {
    this.temperature = temperature;
  }


  public ServiceCapabilityDataWeather temperatureFeelsLike(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherTemperatureFeelsLike temperatureFeelsLike) {
    this.temperatureFeelsLike = temperatureFeelsLike;
    return this;
  }

  /**
   * Get temperatureFeelsLike
   * @return temperatureFeelsLike
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE_FEELS_LIKE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherTemperatureFeelsLike getTemperatureFeelsLike() {
    return temperatureFeelsLike;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPERATURE_FEELS_LIKE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemperatureFeelsLike(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherTemperatureFeelsLike temperatureFeelsLike) {
    this.temperatureFeelsLike = temperatureFeelsLike;
  }


  public ServiceCapabilityDataWeather dailyOr24hMinTemperature(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherDailyOr24hMinTemperature dailyOr24hMinTemperature) {
    this.dailyOr24hMinTemperature = dailyOr24hMinTemperature;
    return this;
  }

  /**
   * Get dailyOr24hMinTemperature
   * @return dailyOr24hMinTemperature
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DAILY_OR24H_MIN_TEMPERATURE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherDailyOr24hMinTemperature getDailyOr24hMinTemperature() {
    return dailyOr24hMinTemperature;
  }


  @JsonProperty(value = JSON_PROPERTY_DAILY_OR24H_MIN_TEMPERATURE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDailyOr24hMinTemperature(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherDailyOr24hMinTemperature dailyOr24hMinTemperature) {
    this.dailyOr24hMinTemperature = dailyOr24hMinTemperature;
  }


  public ServiceCapabilityDataWeather dailyOr24hMaxTemperature(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherDailyOr24hMaxTemperature dailyOr24hMaxTemperature) {
    this.dailyOr24hMaxTemperature = dailyOr24hMaxTemperature;
    return this;
  }

  /**
   * Get dailyOr24hMaxTemperature
   * @return dailyOr24hMaxTemperature
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DAILY_OR24H_MAX_TEMPERATURE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherDailyOr24hMaxTemperature getDailyOr24hMaxTemperature() {
    return dailyOr24hMaxTemperature;
  }


  @JsonProperty(value = JSON_PROPERTY_DAILY_OR24H_MAX_TEMPERATURE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDailyOr24hMaxTemperature(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherDailyOr24hMaxTemperature dailyOr24hMaxTemperature) {
    this.dailyOr24hMaxTemperature = dailyOr24hMaxTemperature;
  }


  public ServiceCapabilityDataWeather uvDescription(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherUvDescription uvDescription) {
    this.uvDescription = uvDescription;
    return this;
  }

  /**
   * Get uvDescription
   * @return uvDescription
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_UV_DESCRIPTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherUvDescription getUvDescription() {
    return uvDescription;
  }


  @JsonProperty(value = JSON_PROPERTY_UV_DESCRIPTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUvDescription(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherUvDescription uvDescription) {
    this.uvDescription = uvDescription;
  }


  public ServiceCapabilityDataWeather uvIndex(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherUvIndex uvIndex) {
    this.uvIndex = uvIndex;
    return this;
  }

  /**
   * Get uvIndex
   * @return uvIndex
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_UV_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherUvIndex getUvIndex() {
    return uvIndex;
  }


  @JsonProperty(value = JSON_PROPERTY_UV_INDEX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUvIndex(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherUvIndex uvIndex) {
    this.uvIndex = uvIndex;
  }


  public ServiceCapabilityDataWeather visibility(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherVisibility visibility) {
    this.visibility = visibility;
    return this;
  }

  /**
   * Get visibility
   * @return visibility
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VISIBILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherVisibility getVisibility() {
    return visibility;
  }


  @JsonProperty(value = JSON_PROPERTY_VISIBILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVisibility(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherVisibility visibility) {
    this.visibility = visibility;
  }


  public ServiceCapabilityDataWeather weatherDetailUrl(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWeatherDetailUrl weatherDetailUrl) {
    this.weatherDetailUrl = weatherDetailUrl;
    return this;
  }

  /**
   * Get weatherDetailUrl
   * @return weatherDetailUrl
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WEATHER_DETAIL_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherWeatherDetailUrl getWeatherDetailUrl() {
    return weatherDetailUrl;
  }


  @JsonProperty(value = JSON_PROPERTY_WEATHER_DETAIL_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWeatherDetailUrl(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWeatherDetailUrl weatherDetailUrl) {
    this.weatherDetailUrl = weatherDetailUrl;
  }


  public ServiceCapabilityDataWeather windDirection(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWindDirection windDirection) {
    this.windDirection = windDirection;
    return this;
  }

  /**
   * Get windDirection
   * @return windDirection
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WIND_DIRECTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherWindDirection getWindDirection() {
    return windDirection;
  }


  @JsonProperty(value = JSON_PROPERTY_WIND_DIRECTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWindDirection(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWindDirection windDirection) {
    this.windDirection = windDirection;
  }


  public ServiceCapabilityDataWeather windDirectionCardinal(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWindDirectionCardinal windDirectionCardinal) {
    this.windDirectionCardinal = windDirectionCardinal;
    return this;
  }

  /**
   * Get windDirectionCardinal
   * @return windDirectionCardinal
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WIND_DIRECTION_CARDINAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherWindDirectionCardinal getWindDirectionCardinal() {
    return windDirectionCardinal;
  }


  @JsonProperty(value = JSON_PROPERTY_WIND_DIRECTION_CARDINAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWindDirectionCardinal(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWindDirectionCardinal windDirectionCardinal) {
    this.windDirectionCardinal = windDirectionCardinal;
  }


  public ServiceCapabilityDataWeather windGust(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWindGust windGust) {
    this.windGust = windGust;
    return this;
  }

  /**
   * Get windGust
   * @return windGust
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WIND_GUST, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherWindGust getWindGust() {
    return windGust;
  }


  @JsonProperty(value = JSON_PROPERTY_WIND_GUST, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWindGust(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWindGust windGust) {
    this.windGust = windGust;
  }


  public ServiceCapabilityDataWeather windSpeed(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWindSpeed windSpeed) {
    this.windSpeed = windSpeed;
    return this;
  }

  /**
   * Get windSpeed
   * @return windSpeed
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WIND_SPEED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherWindSpeed getWindSpeed() {
    return windSpeed;
  }


  @JsonProperty(value = JSON_PROPERTY_WIND_SPEED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWindSpeed(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWindSpeed windSpeed) {
    this.windSpeed = windSpeed;
  }


  public ServiceCapabilityDataWeather wxPhraseLong(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWxPhraseLong wxPhraseLong) {
    this.wxPhraseLong = wxPhraseLong;
    return this;
  }

  /**
   * Get wxPhraseLong
   * @return wxPhraseLong
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WX_PHRASE_LONG, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ServiceCapabilityDataWeatherWxPhraseLong getWxPhraseLong() {
    return wxPhraseLong;
  }


  @JsonProperty(value = JSON_PROPERTY_WX_PHRASE_LONG, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWxPhraseLong(@jakarta.annotation.Nullable ServiceCapabilityDataWeatherWxPhraseLong wxPhraseLong) {
    this.wxPhraseLong = wxPhraseLong;
  }


  /**
   * Return true if this ServiceCapabilityData_weather object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ServiceCapabilityDataWeather serviceCapabilityDataWeather = (ServiceCapabilityDataWeather) o;
    return Objects.equals(this.lastUpdateTime, serviceCapabilityDataWeather.lastUpdateTime) &&
        Objects.equals(this.vendor, serviceCapabilityDataWeather.vendor) &&
        Objects.equals(this.version, serviceCapabilityDataWeather.version) &&
        Objects.equals(this.cloudCeiling, serviceCapabilityDataWeather.cloudCeiling) &&
        Objects.equals(this.cloudCoverPhrase, serviceCapabilityDataWeather.cloudCoverPhrase) &&
        Objects.equals(this.iconCode, serviceCapabilityDataWeather.iconCode) &&
        Objects.equals(this.conditionState, serviceCapabilityDataWeather.conditionState) &&
        Objects.equals(this.relativeHumidity, serviceCapabilityDataWeather.relativeHumidity) &&
        Objects.equals(this.sunriseTimeLocal, serviceCapabilityDataWeather.sunriseTimeLocal) &&
        Objects.equals(this.sunsetTimeLocal, serviceCapabilityDataWeather.sunsetTimeLocal) &&
        Objects.equals(this.temperature, serviceCapabilityDataWeather.temperature) &&
        Objects.equals(this.temperatureFeelsLike, serviceCapabilityDataWeather.temperatureFeelsLike) &&
        Objects.equals(this.dailyOr24hMinTemperature, serviceCapabilityDataWeather.dailyOr24hMinTemperature) &&
        Objects.equals(this.dailyOr24hMaxTemperature, serviceCapabilityDataWeather.dailyOr24hMaxTemperature) &&
        Objects.equals(this.uvDescription, serviceCapabilityDataWeather.uvDescription) &&
        Objects.equals(this.uvIndex, serviceCapabilityDataWeather.uvIndex) &&
        Objects.equals(this.visibility, serviceCapabilityDataWeather.visibility) &&
        Objects.equals(this.weatherDetailUrl, serviceCapabilityDataWeather.weatherDetailUrl) &&
        Objects.equals(this.windDirection, serviceCapabilityDataWeather.windDirection) &&
        Objects.equals(this.windDirectionCardinal, serviceCapabilityDataWeather.windDirectionCardinal) &&
        Objects.equals(this.windGust, serviceCapabilityDataWeather.windGust) &&
        Objects.equals(this.windSpeed, serviceCapabilityDataWeather.windSpeed) &&
        Objects.equals(this.wxPhraseLong, serviceCapabilityDataWeather.wxPhraseLong);
  }

  @Override
  public int hashCode() {
    return Objects.hash(lastUpdateTime, vendor, version, cloudCeiling, cloudCoverPhrase, iconCode, conditionState, relativeHumidity, sunriseTimeLocal, sunsetTimeLocal, temperature, temperatureFeelsLike, dailyOr24hMinTemperature, dailyOr24hMaxTemperature, uvDescription, uvIndex, visibility, weatherDetailUrl, windDirection, windDirectionCardinal, windGust, windSpeed, wxPhraseLong);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ServiceCapabilityDataWeather {\n");
    sb.append("    lastUpdateTime: ").append(toIndentedString(lastUpdateTime)).append("\n");
    sb.append("    vendor: ").append(toIndentedString(vendor)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    cloudCeiling: ").append(toIndentedString(cloudCeiling)).append("\n");
    sb.append("    cloudCoverPhrase: ").append(toIndentedString(cloudCoverPhrase)).append("\n");
    sb.append("    iconCode: ").append(toIndentedString(iconCode)).append("\n");
    sb.append("    conditionState: ").append(toIndentedString(conditionState)).append("\n");
    sb.append("    relativeHumidity: ").append(toIndentedString(relativeHumidity)).append("\n");
    sb.append("    sunriseTimeLocal: ").append(toIndentedString(sunriseTimeLocal)).append("\n");
    sb.append("    sunsetTimeLocal: ").append(toIndentedString(sunsetTimeLocal)).append("\n");
    sb.append("    temperature: ").append(toIndentedString(temperature)).append("\n");
    sb.append("    temperatureFeelsLike: ").append(toIndentedString(temperatureFeelsLike)).append("\n");
    sb.append("    dailyOr24hMinTemperature: ").append(toIndentedString(dailyOr24hMinTemperature)).append("\n");
    sb.append("    dailyOr24hMaxTemperature: ").append(toIndentedString(dailyOr24hMaxTemperature)).append("\n");
    sb.append("    uvDescription: ").append(toIndentedString(uvDescription)).append("\n");
    sb.append("    uvIndex: ").append(toIndentedString(uvIndex)).append("\n");
    sb.append("    visibility: ").append(toIndentedString(visibility)).append("\n");
    sb.append("    weatherDetailUrl: ").append(toIndentedString(weatherDetailUrl)).append("\n");
    sb.append("    windDirection: ").append(toIndentedString(windDirection)).append("\n");
    sb.append("    windDirectionCardinal: ").append(toIndentedString(windDirectionCardinal)).append("\n");
    sb.append("    windGust: ").append(toIndentedString(windGust)).append("\n");
    sb.append("    windSpeed: ").append(toIndentedString(windSpeed)).append("\n");
    sb.append("    wxPhraseLong: ").append(toIndentedString(wxPhraseLong)).append("\n");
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

