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
import com.smartthings.model.InstalledAppIconImage;
import com.smartthings.model.InstalledAppStatus;
import com.smartthings.model.InstalledAppType;
import com.smartthings.model.InstalledAppUi;
import com.smartthings.model.Notice;
import com.smartthings.model.Owner;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * InstalledApp
 */
@JsonPropertyOrder({
  InstalledApp.JSON_PROPERTY_INSTALLED_APP_ID,
  InstalledApp.JSON_PROPERTY_INSTALLED_APP_TYPE,
  InstalledApp.JSON_PROPERTY_INSTALLED_APP_STATUS,
  InstalledApp.JSON_PROPERTY_DISPLAY_NAME,
  InstalledApp.JSON_PROPERTY_APP_ID,
  InstalledApp.JSON_PROPERTY_REFERENCE_ID,
  InstalledApp.JSON_PROPERTY_LOCATION_ID,
  InstalledApp.JSON_PROPERTY_OWNER,
  InstalledApp.JSON_PROPERTY_NOTICES,
  InstalledApp.JSON_PROPERTY_CREATED_DATE,
  InstalledApp.JSON_PROPERTY_LAST_UPDATED_DATE,
  InstalledApp.JSON_PROPERTY_UI,
  InstalledApp.JSON_PROPERTY_ICON_IMAGE,
  InstalledApp.JSON_PROPERTY_CLASSIFICATIONS,
  InstalledApp.JSON_PROPERTY_PRINCIPAL_TYPE,
  InstalledApp.JSON_PROPERTY_RESTRICTION_TIER,
  InstalledApp.JSON_PROPERTY_SINGLE_INSTANCE,
  InstalledApp.JSON_PROPERTY_ALLOWED
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class InstalledApp {
  public static final String JSON_PROPERTY_INSTALLED_APP_ID = "installedAppId";
  @jakarta.annotation.Nonnull
  private UUID installedAppId;

  public static final String JSON_PROPERTY_INSTALLED_APP_TYPE = "installedAppType";
  @jakarta.annotation.Nonnull
  private InstalledAppType installedAppType;

  public static final String JSON_PROPERTY_INSTALLED_APP_STATUS = "installedAppStatus";
  @jakarta.annotation.Nonnull
  private InstalledAppStatus installedAppStatus;

  public static final String JSON_PROPERTY_DISPLAY_NAME = "displayName";
  @jakarta.annotation.Nullable
  private String displayName;

  public static final String JSON_PROPERTY_APP_ID = "appId";
  @jakarta.annotation.Nonnull
  private String appId;

  public static final String JSON_PROPERTY_REFERENCE_ID = "referenceId";
  @jakarta.annotation.Nullable
  private String referenceId;

  public static final String JSON_PROPERTY_LOCATION_ID = "locationId";
  @jakarta.annotation.Nullable
  private UUID locationId;

  public static final String JSON_PROPERTY_OWNER = "owner";
  @jakarta.annotation.Nonnull
  private Owner owner;

  public static final String JSON_PROPERTY_NOTICES = "notices";
  @jakarta.annotation.Nonnull
  private List<Notice> notices = new ArrayList<>();

  public static final String JSON_PROPERTY_CREATED_DATE = "createdDate";
  @jakarta.annotation.Nonnull
  private OffsetDateTime createdDate;

  public static final String JSON_PROPERTY_LAST_UPDATED_DATE = "lastUpdatedDate";
  @jakarta.annotation.Nonnull
  private OffsetDateTime lastUpdatedDate;

  public static final String JSON_PROPERTY_UI = "ui";
  @jakarta.annotation.Nullable
  private InstalledAppUi ui;

  public static final String JSON_PROPERTY_ICON_IMAGE = "iconImage";
  @jakarta.annotation.Nullable
  private InstalledAppIconImage iconImage;

  /**
   * An App maybe associated to many classifications.  A classification drives how the integration is presented to the user in the SmartThings mobile clients.  These classifications include: * AUTOMATION - Denotes an integration that should display under the \&quot;Automation\&quot; tab in mobile clients. * SERVICE - Denotes an integration that is classified as a \&quot;Service\&quot;. * DEVICE - Denotes an integration that should display under the \&quot;Device\&quot; tab in mobile clients. * CONNECTED_SERVICE - Denotes an integration that should display under the \&quot;Connected Services\&quot; menu in mobile clients. * HIDDEN - Denotes an integration that should not display in mobile clients * LABS - Denotes an ingration that should display under the \&quot;Labs\&quot; menu in the modile clients. 
   */
  public enum ClassificationsEnum {
    AUTOMATION(String.valueOf("AUTOMATION")),
    
    SERVICE(String.valueOf("SERVICE")),
    
    DEVICE(String.valueOf("DEVICE")),
    
    CONNECTED_SERVICE(String.valueOf("CONNECTED_SERVICE")),
    
    HIDDEN(String.valueOf("HIDDEN")),
    
    LABS(String.valueOf("LABS"));

    private String value;

    ClassificationsEnum(String value) {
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
    public static ClassificationsEnum fromValue(String value) {
      for (ClassificationsEnum b : ClassificationsEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  public static final String JSON_PROPERTY_CLASSIFICATIONS = "classifications";
  @jakarta.annotation.Nonnull
  private List<ClassificationsEnum> classifications = new ArrayList<>();

  /**
   * Denotes the principal type to be used with the app.  Default is LOCATION.
   */
  public enum PrincipalTypeEnum {
    LOCATION(String.valueOf("LOCATION")),
    
    USER_LEVEL(String.valueOf("USER_LEVEL")),
    
    ACCOUNT_LEVEL(String.valueOf("ACCOUNT_LEVEL"));

    private String value;

    PrincipalTypeEnum(String value) {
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
    public static PrincipalTypeEnum fromValue(String value) {
      for (PrincipalTypeEnum b : PrincipalTypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  public static final String JSON_PROPERTY_PRINCIPAL_TYPE = "principalType";
  @jakarta.annotation.Nonnull
  private PrincipalTypeEnum principalType;

  public static final String JSON_PROPERTY_RESTRICTION_TIER = "restrictionTier";
  @jakarta.annotation.Nullable
  private Integer restrictionTier;

  public static final String JSON_PROPERTY_SINGLE_INSTANCE = "singleInstance";
  @jakarta.annotation.Nonnull
  private Boolean singleInstance = false;

  public static final String JSON_PROPERTY_ALLOWED = "allowed";
  @jakarta.annotation.Nullable
  private List<String> allowed = new ArrayList<>();

  public InstalledApp() { 
  }

  public InstalledApp installedAppId(@jakarta.annotation.Nonnull UUID installedAppId) {
    this.installedAppId = installedAppId;
    return this;
  }

  /**
   * The ID of the installed app.
   * @return installedAppId
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_INSTALLED_APP_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getInstalledAppId() {
    return installedAppId;
  }


  @JsonProperty(value = JSON_PROPERTY_INSTALLED_APP_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setInstalledAppId(@jakarta.annotation.Nonnull UUID installedAppId) {
    this.installedAppId = installedAppId;
  }


  public InstalledApp installedAppType(@jakarta.annotation.Nonnull InstalledAppType installedAppType) {
    this.installedAppType = installedAppType;
    return this;
  }

  /**
   * Get installedAppType
   * @return installedAppType
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_INSTALLED_APP_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public InstalledAppType getInstalledAppType() {
    return installedAppType;
  }


  @JsonProperty(value = JSON_PROPERTY_INSTALLED_APP_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setInstalledAppType(@jakarta.annotation.Nonnull InstalledAppType installedAppType) {
    this.installedAppType = installedAppType;
  }


  public InstalledApp installedAppStatus(@jakarta.annotation.Nonnull InstalledAppStatus installedAppStatus) {
    this.installedAppStatus = installedAppStatus;
    return this;
  }

  /**
   * Get installedAppStatus
   * @return installedAppStatus
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_INSTALLED_APP_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public InstalledAppStatus getInstalledAppStatus() {
    return installedAppStatus;
  }


  @JsonProperty(value = JSON_PROPERTY_INSTALLED_APP_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setInstalledAppStatus(@jakarta.annotation.Nonnull InstalledAppStatus installedAppStatus) {
    this.installedAppStatus = installedAppStatus;
  }


  public InstalledApp displayName(@jakarta.annotation.Nullable String displayName) {
    this.displayName = displayName;
    return this;
  }

  /**
   * A user defined name for the installed app. May be null.
   * @return displayName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DISPLAY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDisplayName() {
    return displayName;
  }


  @JsonProperty(value = JSON_PROPERTY_DISPLAY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDisplayName(@jakarta.annotation.Nullable String displayName) {
    this.displayName = displayName;
  }


  public InstalledApp appId(@jakarta.annotation.Nonnull String appId) {
    this.appId = appId;
    return this;
  }

  /**
   * The ID of the app.
   * @return appId
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_APP_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getAppId() {
    return appId;
  }


  @JsonProperty(value = JSON_PROPERTY_APP_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAppId(@jakarta.annotation.Nonnull String appId) {
    this.appId = appId;
  }


  public InstalledApp referenceId(@jakarta.annotation.Nullable String referenceId) {
    this.referenceId = referenceId;
    return this;
  }

  /**
   * A reference to an upstream system.  For example, Behaviors would reference the behaviorId. May be null. 
   * @return referenceId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_REFERENCE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getReferenceId() {
    return referenceId;
  }


  @JsonProperty(value = JSON_PROPERTY_REFERENCE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setReferenceId(@jakarta.annotation.Nullable String referenceId) {
    this.referenceId = referenceId;
  }


  public InstalledApp locationId(@jakarta.annotation.Nullable UUID locationId) {
    this.locationId = locationId;
    return this;
  }

  /**
   * The ID of the location to which the installed app may belong.
   * @return locationId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LOCATION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getLocationId() {
    return locationId;
  }


  @JsonProperty(value = JSON_PROPERTY_LOCATION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLocationId(@jakarta.annotation.Nullable UUID locationId) {
    this.locationId = locationId;
  }


  public InstalledApp owner(@jakarta.annotation.Nonnull Owner owner) {
    this.owner = owner;
    return this;
  }

  /**
   * Get owner
   * @return owner
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_OWNER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Owner getOwner() {
    return owner;
  }


  @JsonProperty(value = JSON_PROPERTY_OWNER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOwner(@jakarta.annotation.Nonnull Owner owner) {
    this.owner = owner;
  }


  public InstalledApp notices(@jakarta.annotation.Nonnull List<Notice> notices) {
    this.notices = notices;
    return this;
  }

  public InstalledApp addNoticesItem(Notice noticesItem) {
    if (this.notices == null) {
      this.notices = new ArrayList<>();
    }
    this.notices.add(noticesItem);
    return this;
  }

  /**
   * Get notices
   * @return notices
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_NOTICES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<Notice> getNotices() {
    return notices;
  }


  @JsonProperty(value = JSON_PROPERTY_NOTICES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setNotices(@jakarta.annotation.Nonnull List<Notice> notices) {
    this.notices = notices;
  }


  public InstalledApp createdDate(@jakarta.annotation.Nonnull OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * A UTC ISO-8601 Date-Time String
   * @return createdDate
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_CREATED_DATE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }


  @JsonProperty(value = JSON_PROPERTY_CREATED_DATE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCreatedDate(@jakarta.annotation.Nonnull OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public InstalledApp lastUpdatedDate(@jakarta.annotation.Nonnull OffsetDateTime lastUpdatedDate) {
    this.lastUpdatedDate = lastUpdatedDate;
    return this;
  }

  /**
   * A UTC ISO-8601 Date-Time String
   * @return lastUpdatedDate
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_LAST_UPDATED_DATE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getLastUpdatedDate() {
    return lastUpdatedDate;
  }


  @JsonProperty(value = JSON_PROPERTY_LAST_UPDATED_DATE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setLastUpdatedDate(@jakarta.annotation.Nonnull OffsetDateTime lastUpdatedDate) {
    this.lastUpdatedDate = lastUpdatedDate;
  }


  public InstalledApp ui(@jakarta.annotation.Nullable InstalledAppUi ui) {
    this.ui = ui;
    return this;
  }

  /**
   * Get ui
   * @return ui
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_UI, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public InstalledAppUi getUi() {
    return ui;
  }


  @JsonProperty(value = JSON_PROPERTY_UI, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUi(@jakarta.annotation.Nullable InstalledAppUi ui) {
    this.ui = ui;
  }


  public InstalledApp iconImage(@jakarta.annotation.Nullable InstalledAppIconImage iconImage) {
    this.iconImage = iconImage;
    return this;
  }

  /**
   * Get iconImage
   * @return iconImage
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ICON_IMAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public InstalledAppIconImage getIconImage() {
    return iconImage;
  }


  @JsonProperty(value = JSON_PROPERTY_ICON_IMAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIconImage(@jakarta.annotation.Nullable InstalledAppIconImage iconImage) {
    this.iconImage = iconImage;
  }


  public InstalledApp classifications(@jakarta.annotation.Nonnull List<ClassificationsEnum> classifications) {
    this.classifications = classifications;
    return this;
  }

  public InstalledApp addClassificationsItem(ClassificationsEnum classificationsItem) {
    if (this.classifications == null) {
      this.classifications = new ArrayList<>();
    }
    this.classifications.add(classificationsItem);
    return this;
  }

  /**
   * An App maybe associated to many classifications.  A classification drives how the integration is presented to the user in the SmartThings mobile clients.  These classifications include: * AUTOMATION - Denotes an integration that should display under the \&quot;Automation\&quot; tab in mobile clients. * SERVICE - Denotes an integration that is classified as a \&quot;Service\&quot;. * DEVICE - Denotes an integration that should display under the \&quot;Device\&quot; tab in mobile clients. * CONNECTED_SERVICE - Denotes an integration that should display under the \&quot;Connected Services\&quot; menu in mobile clients. * HIDDEN - Denotes an integration that should not display in mobile clients * LABS - Denotes an ingration that should display under the \&quot;Labs\&quot; menu in the modile clients. 
   * @return classifications
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_CLASSIFICATIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ClassificationsEnum> getClassifications() {
    return classifications;
  }


  @JsonProperty(value = JSON_PROPERTY_CLASSIFICATIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setClassifications(@jakarta.annotation.Nonnull List<ClassificationsEnum> classifications) {
    this.classifications = classifications;
  }


  public InstalledApp principalType(@jakarta.annotation.Nonnull PrincipalTypeEnum principalType) {
    this.principalType = principalType;
    return this;
  }

  /**
   * Denotes the principal type to be used with the app.  Default is LOCATION.
   * @return principalType
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_PRINCIPAL_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public PrincipalTypeEnum getPrincipalType() {
    return principalType;
  }


  @JsonProperty(value = JSON_PROPERTY_PRINCIPAL_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPrincipalType(@jakarta.annotation.Nonnull PrincipalTypeEnum principalType) {
    this.principalType = principalType;
  }


  public InstalledApp restrictionTier(@jakarta.annotation.Nullable Integer restrictionTier) {
    this.restrictionTier = restrictionTier;
    return this;
  }

  /**
   * Restriction tier of the install, if any.
   * @return restrictionTier
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_RESTRICTION_TIER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getRestrictionTier() {
    return restrictionTier;
  }


  @JsonProperty(value = JSON_PROPERTY_RESTRICTION_TIER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRestrictionTier(@jakarta.annotation.Nullable Integer restrictionTier) {
    this.restrictionTier = restrictionTier;
  }


  public InstalledApp singleInstance(@jakarta.annotation.Nonnull Boolean singleInstance) {
    this.singleInstance = singleInstance;
    return this;
  }

  /**
   * Inform the installation systems that the associated app can only be installed once within a user&#39;s account. 
   * @return singleInstance
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_SINGLE_INSTANCE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getSingleInstance() {
    return singleInstance;
  }


  @JsonProperty(value = JSON_PROPERTY_SINGLE_INSTANCE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSingleInstance(@jakarta.annotation.Nonnull Boolean singleInstance) {
    this.singleInstance = singleInstance;
  }


  public InstalledApp allowed(@jakarta.annotation.Nullable List<String> allowed) {
    this.allowed = allowed;
    return this;
  }

  public InstalledApp addAllowedItem(String allowedItem) {
    if (this.allowed == null) {
      this.allowed = new ArrayList<>();
    }
    this.allowed.add(allowedItem);
    return this;
  }

  /**
   * List of client-facing action identifiers that are currently permitted for the user. If the value of this property is not null, then any action not included in the list value of the property is currently prohibited for the user. If the value of this property is null (or absent), then no permission-related information is being provided. &lt;ul&gt; &lt;li&gt;&#x60;\&quot;w:installedapps\&quot;&#x60; -- the user has update permissions on the installed app&lt;/li&gt; &lt;li&gt;&#x60;\&quot;d:installedapps\&quot;&#x60; -- the user has delete permissions on the installed app&lt;/li&gt; &lt;/ul&gt; 
   * @return allowed
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ALLOWED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getAllowed() {
    return allowed;
  }


  @JsonProperty(value = JSON_PROPERTY_ALLOWED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAllowed(@jakarta.annotation.Nullable List<String> allowed) {
    this.allowed = allowed;
  }


  /**
   * Return true if this InstalledApp object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InstalledApp installedApp = (InstalledApp) o;
    return Objects.equals(this.installedAppId, installedApp.installedAppId) &&
        Objects.equals(this.installedAppType, installedApp.installedAppType) &&
        Objects.equals(this.installedAppStatus, installedApp.installedAppStatus) &&
        Objects.equals(this.displayName, installedApp.displayName) &&
        Objects.equals(this.appId, installedApp.appId) &&
        Objects.equals(this.referenceId, installedApp.referenceId) &&
        Objects.equals(this.locationId, installedApp.locationId) &&
        Objects.equals(this.owner, installedApp.owner) &&
        Objects.equals(this.notices, installedApp.notices) &&
        Objects.equals(this.createdDate, installedApp.createdDate) &&
        Objects.equals(this.lastUpdatedDate, installedApp.lastUpdatedDate) &&
        Objects.equals(this.ui, installedApp.ui) &&
        Objects.equals(this.iconImage, installedApp.iconImage) &&
        Objects.equals(this.classifications, installedApp.classifications) &&
        Objects.equals(this.principalType, installedApp.principalType) &&
        Objects.equals(this.restrictionTier, installedApp.restrictionTier) &&
        Objects.equals(this.singleInstance, installedApp.singleInstance) &&
        Objects.equals(this.allowed, installedApp.allowed);
  }

  @Override
  public int hashCode() {
    return Objects.hash(installedAppId, installedAppType, installedAppStatus, displayName, appId, referenceId, locationId, owner, notices, createdDate, lastUpdatedDate, ui, iconImage, classifications, principalType, restrictionTier, singleInstance, allowed);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InstalledApp {\n");
    sb.append("    installedAppId: ").append(toIndentedString(installedAppId)).append("\n");
    sb.append("    installedAppType: ").append(toIndentedString(installedAppType)).append("\n");
    sb.append("    installedAppStatus: ").append(toIndentedString(installedAppStatus)).append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    appId: ").append(toIndentedString(appId)).append("\n");
    sb.append("    referenceId: ").append(toIndentedString(referenceId)).append("\n");
    sb.append("    locationId: ").append(toIndentedString(locationId)).append("\n");
    sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
    sb.append("    notices: ").append(toIndentedString(notices)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    lastUpdatedDate: ").append(toIndentedString(lastUpdatedDate)).append("\n");
    sb.append("    ui: ").append(toIndentedString(ui)).append("\n");
    sb.append("    iconImage: ").append(toIndentedString(iconImage)).append("\n");
    sb.append("    classifications: ").append(toIndentedString(classifications)).append("\n");
    sb.append("    principalType: ").append(toIndentedString(principalType)).append("\n");
    sb.append("    restrictionTier: ").append(toIndentedString(restrictionTier)).append("\n");
    sb.append("    singleInstance: ").append(toIndentedString(singleInstance)).append("\n");
    sb.append("    allowed: ").append(toIndentedString(allowed)).append("\n");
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

