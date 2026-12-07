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
import com.smartthings.model.DeviceResults;
import com.smartthings.model.ViperAppLinks;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * Isa
 */
@JsonPropertyOrder({
  Isa.JSON_PROPERTY_PAGE_TYPE,
  Isa.JSON_PROPERTY_ISA_ID,
  Isa.JSON_PROPERTY_ENDPOINT_APP_ID,
  Isa.JSON_PROPERTY_PARTNER_NAME,
  Isa.JSON_PROPERTY_APP_NAME,
  Isa.JSON_PROPERTY_ICON,
  Isa.JSON_PROPERTY_ICON2X,
  Isa.JSON_PROPERTY_ICON3X,
  Isa.JSON_PROPERTY_LOCATION_ID,
  Isa.JSON_PROPERTY_DEVICES,
  Isa.JSON_PROPERTY_O_AUTH_LINK,
  Isa.JSON_PROPERTY_VIPER_APP_LINKS,
  Isa.JSON_PROPERTY_PARTNER_S_T_CONNECTION,
  Isa.JSON_PROPERTY_ST_EULA_FILE_NAME,
  Isa.JSON_PROPERTY_ST_EULA_LOCKSMITH_KEY,
  Isa.JSON_PROPERTY_DRIVER_ID
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class Isa {
  public static final String JSON_PROPERTY_PAGE_TYPE = "pageType";
  @jakarta.annotation.Nullable
  private String pageType;

  public static final String JSON_PROPERTY_ISA_ID = "isaId";
  @jakarta.annotation.Nullable
  private String isaId;

  public static final String JSON_PROPERTY_ENDPOINT_APP_ID = "endpointAppId";
  @jakarta.annotation.Nullable
  private String endpointAppId;

  public static final String JSON_PROPERTY_PARTNER_NAME = "partnerName";
  @jakarta.annotation.Nullable
  private String partnerName;

  public static final String JSON_PROPERTY_APP_NAME = "appName";
  @jakarta.annotation.Nullable
  private String appName;

  public static final String JSON_PROPERTY_ICON = "icon";
  @jakarta.annotation.Nullable
  private String icon;

  public static final String JSON_PROPERTY_ICON2X = "icon2x";
  @jakarta.annotation.Nullable
  private String icon2x;

  public static final String JSON_PROPERTY_ICON3X = "icon3x";
  @jakarta.annotation.Nullable
  private String icon3x;

  public static final String JSON_PROPERTY_LOCATION_ID = "locationId";
  @jakarta.annotation.Nullable
  private String locationId;

  public static final String JSON_PROPERTY_DEVICES = "devices";
  @jakarta.annotation.Nullable
  private List<DeviceResults> devices = new ArrayList<>();

  public static final String JSON_PROPERTY_O_AUTH_LINK = "oAuthLink";
  @jakarta.annotation.Nullable
  private String oAuthLink;

  public static final String JSON_PROPERTY_VIPER_APP_LINKS = "viperAppLinks";
  @jakarta.annotation.Nullable
  private ViperAppLinks viperAppLinks;

  /**
   * connection status between partner and ST platform
   */
  public enum PartnerSTConnectionEnum {
    CONNECTED(String.valueOf("connected")),
    
    DISCONNECTED(String.valueOf("disconnected"));

    private String value;

    PartnerSTConnectionEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static PartnerSTConnectionEnum fromValue(String value) {
      for (PartnerSTConnectionEnum b : PartnerSTConnectionEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  public static final String JSON_PROPERTY_PARTNER_S_T_CONNECTION = "partnerSTConnection";
  @jakarta.annotation.Nullable
  private PartnerSTConnectionEnum partnerSTConnection;

  public static final String JSON_PROPERTY_ST_EULA_FILE_NAME = "stEulaFileName";
  @jakarta.annotation.Nullable
  private String stEulaFileName;

  public static final String JSON_PROPERTY_ST_EULA_LOCKSMITH_KEY = "stEulaLocksmithKey";
  @jakarta.annotation.Nullable
  private String stEulaLocksmithKey;

  public static final String JSON_PROPERTY_DRIVER_ID = "driverId";
  @jakarta.annotation.Nullable
  private String driverId;

  public Isa() { 
  }

  public Isa pageType(@jakarta.annotation.Nullable String pageType) {
    this.pageType = pageType;
    return this;
  }

  /**
   * Possible values - __requiresLogin__ or __loggedIn__. These two values determine what fields are returned in this response. If value is \&quot;requiresLogin\&quot;, \&quot;oAuthLink\&quot; is returned in the response. If value is \&quot;loggedIn\&quot;, isaId, partnerName, appName, devices and icons are returned. For both values, if the integration is LAN-hybrid, driverId is also returned.
   * @return pageType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PAGE_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPageType() {
    return pageType;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGE_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPageType(@jakarta.annotation.Nullable String pageType) {
    this.pageType = pageType;
  }


  public Isa isaId(@jakarta.annotation.Nullable String isaId) {
    this.isaId = isaId;
    return this;
  }

  /**
   * isaId (Installed App Id)
   * @return isaId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ISA_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIsaId() {
    return isaId;
  }


  @JsonProperty(value = JSON_PROPERTY_ISA_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIsaId(@jakarta.annotation.Nullable String isaId) {
    this.isaId = isaId;
  }


  public Isa endpointAppId(@jakarta.annotation.Nullable String endpointAppId) {
    this.endpointAppId = endpointAppId;
    return this;
  }

  /**
   * endpoint app id of the installed smart app
   * @return endpointAppId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ENDPOINT_APP_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEndpointAppId() {
    return endpointAppId;
  }


  @JsonProperty(value = JSON_PROPERTY_ENDPOINT_APP_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEndpointAppId(@jakarta.annotation.Nullable String endpointAppId) {
    this.endpointAppId = endpointAppId;
  }


  public Isa partnerName(@jakarta.annotation.Nullable String partnerName) {
    this.partnerName = partnerName;
    return this;
  }

  /**
   * partner or brand name eg LIFX Inc.
   * @return partnerName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PARTNER_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPartnerName() {
    return partnerName;
  }


  @JsonProperty(value = JSON_PROPERTY_PARTNER_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPartnerName(@jakarta.annotation.Nullable String partnerName) {
    this.partnerName = partnerName;
  }


  public Isa appName(@jakarta.annotation.Nullable String appName) {
    this.appName = appName;
    return this;
  }

  /**
   * Connector name. eg Lifx (Connect)
   * @return appName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_APP_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAppName() {
    return appName;
  }


  @JsonProperty(value = JSON_PROPERTY_APP_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAppName(@jakarta.annotation.Nullable String appName) {
    this.appName = appName;
  }


  public Isa icon(@jakarta.annotation.Nullable String icon) {
    this.icon = icon;
    return this;
  }

  /**
   * url of partner icon
   * @return icon
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ICON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIcon() {
    return icon;
  }


  @JsonProperty(value = JSON_PROPERTY_ICON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIcon(@jakarta.annotation.Nullable String icon) {
    this.icon = icon;
  }


  public Isa icon2x(@jakarta.annotation.Nullable String icon2x) {
    this.icon2x = icon2x;
    return this;
  }

  /**
   * url of partner icon in 2x dimensions
   * @return icon2x
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ICON2X, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIcon2x() {
    return icon2x;
  }


  @JsonProperty(value = JSON_PROPERTY_ICON2X, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIcon2x(@jakarta.annotation.Nullable String icon2x) {
    this.icon2x = icon2x;
  }


  public Isa icon3x(@jakarta.annotation.Nullable String icon3x) {
    this.icon3x = icon3x;
    return this;
  }

  /**
   * url of partner icon in 3x dimensions
   * @return icon3x
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ICON3X, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIcon3x() {
    return icon3x;
  }


  @JsonProperty(value = JSON_PROPERTY_ICON3X, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIcon3x(@jakarta.annotation.Nullable String icon3x) {
    this.icon3x = icon3x;
  }


  public Isa locationId(@jakarta.annotation.Nullable String locationId) {
    this.locationId = locationId;
    return this;
  }

  /**
   * location of the installed smart app
   * @return locationId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LOCATION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLocationId() {
    return locationId;
  }


  @JsonProperty(value = JSON_PROPERTY_LOCATION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLocationId(@jakarta.annotation.Nullable String locationId) {
    this.locationId = locationId;
  }


  public Isa devices(@jakarta.annotation.Nullable List<DeviceResults> devices) {
    this.devices = devices;
    return this;
  }

  public Isa addDevicesItem(DeviceResults devicesItem) {
    if (this.devices == null) {
      this.devices = new ArrayList<>();
    }
    this.devices.add(devicesItem);
    return this;
  }

  /**
   * Get devices
   * @return devices
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DEVICES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<DeviceResults> getDevices() {
    return devices;
  }


  @JsonProperty(value = JSON_PROPERTY_DEVICES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDevices(@jakarta.annotation.Nullable List<DeviceResults> devices) {
    this.devices = devices;
  }


  public Isa oAuthLink(@jakarta.annotation.Nullable String oAuthLink) {
    this.oAuthLink = oAuthLink;
    return this;
  }

  /**
   * generated oAuth link for the user to login to partner server. This will only be returned when the user is not logged in.
   * @return oAuthLink
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_O_AUTH_LINK, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getoAuthLink() {
    return oAuthLink;
  }


  @JsonProperty(value = JSON_PROPERTY_O_AUTH_LINK, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setoAuthLink(@jakarta.annotation.Nullable String oAuthLink) {
    this.oAuthLink = oAuthLink;
  }


  public Isa viperAppLinks(@jakarta.annotation.Nullable ViperAppLinks viperAppLinks) {
    this.viperAppLinks = viperAppLinks;
    return this;
  }

  /**
   * Get viperAppLinks
   * @return viperAppLinks
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VIPER_APP_LINKS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ViperAppLinks getViperAppLinks() {
    return viperAppLinks;
  }


  @JsonProperty(value = JSON_PROPERTY_VIPER_APP_LINKS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setViperAppLinks(@jakarta.annotation.Nullable ViperAppLinks viperAppLinks) {
    this.viperAppLinks = viperAppLinks;
  }


  public Isa partnerSTConnection(@jakarta.annotation.Nullable PartnerSTConnectionEnum partnerSTConnection) {
    this.partnerSTConnection = partnerSTConnection;
    return this;
  }

  /**
   * connection status between partner and ST platform
   * @return partnerSTConnection
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PARTNER_S_T_CONNECTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public PartnerSTConnectionEnum getPartnerSTConnection() {
    return partnerSTConnection;
  }


  @JsonProperty(value = JSON_PROPERTY_PARTNER_S_T_CONNECTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPartnerSTConnection(@jakarta.annotation.Nullable PartnerSTConnectionEnum partnerSTConnection) {
    this.partnerSTConnection = partnerSTConnection;
  }


  public Isa stEulaFileName(@jakarta.annotation.Nullable String stEulaFileName) {
    this.stEulaFileName = stEulaFileName;
    return this;
  }

  /**
   * file name for the EULA PII page
   * @return stEulaFileName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ST_EULA_FILE_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStEulaFileName() {
    return stEulaFileName;
  }


  @JsonProperty(value = JSON_PROPERTY_ST_EULA_FILE_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStEulaFileName(@jakarta.annotation.Nullable String stEulaFileName) {
    this.stEulaFileName = stEulaFileName;
  }


  public Isa stEulaLocksmithKey(@jakarta.annotation.Nullable String stEulaLocksmithKey) {
    this.stEulaLocksmithKey = stEulaLocksmithKey;
    return this;
  }

  /**
   * locksmith key for EULA
   * @return stEulaLocksmithKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ST_EULA_LOCKSMITH_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStEulaLocksmithKey() {
    return stEulaLocksmithKey;
  }


  @JsonProperty(value = JSON_PROPERTY_ST_EULA_LOCKSMITH_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStEulaLocksmithKey(@jakarta.annotation.Nullable String stEulaLocksmithKey) {
    this.stEulaLocksmithKey = stEulaLocksmithKey;
  }


  public Isa driverId(@jakarta.annotation.Nullable String driverId) {
    this.driverId = driverId;
    return this;
  }

  /**
   * Unique identifier of the driver. This field will only be returned for LAN-hybrid integrations.
   * @return driverId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DRIVER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDriverId() {
    return driverId;
  }


  @JsonProperty(value = JSON_PROPERTY_DRIVER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDriverId(@jakarta.annotation.Nullable String driverId) {
    this.driverId = driverId;
  }


  /**
   * Return true if this Isa object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Isa isa = (Isa) o;
    return Objects.equals(this.pageType, isa.pageType) &&
        Objects.equals(this.isaId, isa.isaId) &&
        Objects.equals(this.endpointAppId, isa.endpointAppId) &&
        Objects.equals(this.partnerName, isa.partnerName) &&
        Objects.equals(this.appName, isa.appName) &&
        Objects.equals(this.icon, isa.icon) &&
        Objects.equals(this.icon2x, isa.icon2x) &&
        Objects.equals(this.icon3x, isa.icon3x) &&
        Objects.equals(this.locationId, isa.locationId) &&
        Objects.equals(this.devices, isa.devices) &&
        Objects.equals(this.oAuthLink, isa.oAuthLink) &&
        Objects.equals(this.viperAppLinks, isa.viperAppLinks) &&
        Objects.equals(this.partnerSTConnection, isa.partnerSTConnection) &&
        Objects.equals(this.stEulaFileName, isa.stEulaFileName) &&
        Objects.equals(this.stEulaLocksmithKey, isa.stEulaLocksmithKey) &&
        Objects.equals(this.driverId, isa.driverId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageType, isaId, endpointAppId, partnerName, appName, icon, icon2x, icon3x, locationId, devices, oAuthLink, viperAppLinks, partnerSTConnection, stEulaFileName, stEulaLocksmithKey, driverId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Isa {\n");
    sb.append("    pageType: ").append(toIndentedString(pageType)).append("\n");
    sb.append("    isaId: ").append(toIndentedString(isaId)).append("\n");
    sb.append("    endpointAppId: ").append(toIndentedString(endpointAppId)).append("\n");
    sb.append("    partnerName: ").append(toIndentedString(partnerName)).append("\n");
    sb.append("    appName: ").append(toIndentedString(appName)).append("\n");
    sb.append("    icon: ").append(toIndentedString(icon)).append("\n");
    sb.append("    icon2x: ").append(toIndentedString(icon2x)).append("\n");
    sb.append("    icon3x: ").append(toIndentedString(icon3x)).append("\n");
    sb.append("    locationId: ").append(toIndentedString(locationId)).append("\n");
    sb.append("    devices: ").append(toIndentedString(devices)).append("\n");
    sb.append("    oAuthLink: ").append(toIndentedString(oAuthLink)).append("\n");
    sb.append("    viperAppLinks: ").append(toIndentedString(viperAppLinks)).append("\n");
    sb.append("    partnerSTConnection: ").append(toIndentedString(partnerSTConnection)).append("\n");
    sb.append("    stEulaFileName: ").append(toIndentedString(stEulaFileName)).append("\n");
    sb.append("    stEulaLocksmithKey: ").append(toIndentedString(stEulaLocksmithKey)).append("\n");
    sb.append("    driverId: ").append(toIndentedString(driverId)).append("\n");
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

