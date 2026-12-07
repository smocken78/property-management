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
import com.smartthings.model.AppClassification;
import com.smartthings.model.AppType;
import com.smartthings.model.AppUISettings;
import com.smartthings.model.IconImage;
import com.smartthings.model.LambdaSmartApp;
import com.smartthings.model.Owner;
import com.smartthings.model.PrincipalType;
import com.smartthings.model.WebhookSmartApp;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * App
 */
@JsonPropertyOrder({
  App.JSON_PROPERTY_APP_NAME,
  App.JSON_PROPERTY_APP_ID,
  App.JSON_PROPERTY_APP_TYPE,
  App.JSON_PROPERTY_PRINCIPAL_TYPE,
  App.JSON_PROPERTY_CLASSIFICATIONS,
  App.JSON_PROPERTY_DISPLAY_NAME,
  App.JSON_PROPERTY_DESCRIPTION,
  App.JSON_PROPERTY_SINGLE_INSTANCE,
  App.JSON_PROPERTY_ICON_IMAGE,
  App.JSON_PROPERTY_INSTALL_METADATA,
  App.JSON_PROPERTY_OWNER,
  App.JSON_PROPERTY_CREATED_DATE,
  App.JSON_PROPERTY_LAST_UPDATED_DATE,
  App.JSON_PROPERTY_LAMBDA_SMART_APP,
  App.JSON_PROPERTY_WEBHOOK_SMART_APP,
  App.JSON_PROPERTY_UI
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class App {
  public static final String JSON_PROPERTY_APP_NAME = "appName";
  @jakarta.annotation.Nullable
  private String appName;

  public static final String JSON_PROPERTY_APP_ID = "appId";
  @jakarta.annotation.Nullable
  private UUID appId;

  public static final String JSON_PROPERTY_APP_TYPE = "appType";
  @jakarta.annotation.Nullable
  private AppType appType;

  public static final String JSON_PROPERTY_PRINCIPAL_TYPE = "principalType";
  @jakarta.annotation.Nullable
  private PrincipalType principalType;

  public static final String JSON_PROPERTY_CLASSIFICATIONS = "classifications";
  @jakarta.annotation.Nullable
  private List<AppClassification> classifications = new ArrayList<>();

  public static final String JSON_PROPERTY_DISPLAY_NAME = "displayName";
  @jakarta.annotation.Nullable
  private String displayName;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  @jakarta.annotation.Nullable
  private String description;

  public static final String JSON_PROPERTY_SINGLE_INSTANCE = "singleInstance";
  @jakarta.annotation.Nullable
  private Boolean singleInstance = false;

  public static final String JSON_PROPERTY_ICON_IMAGE = "iconImage";
  @jakarta.annotation.Nullable
  private IconImage iconImage;

  public static final String JSON_PROPERTY_INSTALL_METADATA = "installMetadata";
  @jakarta.annotation.Nullable
  private Map<String, String> installMetadata = new HashMap<>();

  public static final String JSON_PROPERTY_OWNER = "owner";
  @jakarta.annotation.Nullable
  private Owner owner;

  public static final String JSON_PROPERTY_CREATED_DATE = "createdDate";
  @jakarta.annotation.Nullable
  private OffsetDateTime createdDate;

  public static final String JSON_PROPERTY_LAST_UPDATED_DATE = "lastUpdatedDate";
  @jakarta.annotation.Nullable
  private OffsetDateTime lastUpdatedDate;

  public static final String JSON_PROPERTY_LAMBDA_SMART_APP = "lambdaSmartApp";
  @jakarta.annotation.Nullable
  private LambdaSmartApp lambdaSmartApp;

  public static final String JSON_PROPERTY_WEBHOOK_SMART_APP = "webhookSmartApp";
  @jakarta.annotation.Nullable
  private WebhookSmartApp webhookSmartApp;

  public static final String JSON_PROPERTY_UI = "ui";
  @jakarta.annotation.Nullable
  private AppUISettings ui;

  public App() { 
  }

  public App appName(@jakarta.annotation.Nullable String appName) {
    this.appName = appName;
    return this;
  }

  /**
   * A user defined unique identifier for an app.  It is alpha-numeric, may contain dashes, underscores, periods, and be less then 250 characters long.  It must be unique within your account. 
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


  public App appId(@jakarta.annotation.Nullable UUID appId) {
    this.appId = appId;
    return this;
  }

  /**
   * A globally unique identifier for an app.
   * @return appId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_APP_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getAppId() {
    return appId;
  }


  @JsonProperty(value = JSON_PROPERTY_APP_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAppId(@jakarta.annotation.Nullable UUID appId) {
    this.appId = appId;
  }


  public App appType(@jakarta.annotation.Nullable AppType appType) {
    this.appType = appType;
    return this;
  }

  /**
   * Get appType
   * @return appType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_APP_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AppType getAppType() {
    return appType;
  }


  @JsonProperty(value = JSON_PROPERTY_APP_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAppType(@jakarta.annotation.Nullable AppType appType) {
    this.appType = appType;
  }


  public App principalType(@jakarta.annotation.Nullable PrincipalType principalType) {
    this.principalType = principalType;
    return this;
  }

  /**
   * Get principalType
   * @return principalType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRINCIPAL_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public PrincipalType getPrincipalType() {
    return principalType;
  }


  @JsonProperty(value = JSON_PROPERTY_PRINCIPAL_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrincipalType(@jakarta.annotation.Nullable PrincipalType principalType) {
    this.principalType = principalType;
  }


  public App classifications(@jakarta.annotation.Nullable List<AppClassification> classifications) {
    this.classifications = classifications;
    return this;
  }

  public App addClassificationsItem(AppClassification classificationsItem) {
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
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CLASSIFICATIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AppClassification> getClassifications() {
    return classifications;
  }


  @JsonProperty(value = JSON_PROPERTY_CLASSIFICATIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setClassifications(@jakarta.annotation.Nullable List<AppClassification> classifications) {
    this.classifications = classifications;
  }


  public App displayName(@jakarta.annotation.Nullable String displayName) {
    this.displayName = displayName;
    return this;
  }

  /**
   * A default display name for an app. 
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


  public App description(@jakarta.annotation.Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * A default description for an app. 
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }


  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDescription(@jakarta.annotation.Nullable String description) {
    this.description = description;
  }


  public App singleInstance(@jakarta.annotation.Nullable Boolean singleInstance) {
    this.singleInstance = singleInstance;
    return this;
  }

  /**
   * Inform the installation systems that a particular app can only be installed once within a user&#39;s account. 
   * @return singleInstance
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SINGLE_INSTANCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getSingleInstance() {
    return singleInstance;
  }


  @JsonProperty(value = JSON_PROPERTY_SINGLE_INSTANCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSingleInstance(@jakarta.annotation.Nullable Boolean singleInstance) {
    this.singleInstance = singleInstance;
  }


  public App iconImage(@jakarta.annotation.Nullable IconImage iconImage) {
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
  public IconImage getIconImage() {
    return iconImage;
  }


  @JsonProperty(value = JSON_PROPERTY_ICON_IMAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIconImage(@jakarta.annotation.Nullable IconImage iconImage) {
    this.iconImage = iconImage;
  }


  public App installMetadata(@jakarta.annotation.Nullable Map<String, String> installMetadata) {
    this.installMetadata = installMetadata;
    return this;
  }

  public App putInstallMetadataItem(String key, String installMetadataItem) {
    if (this.installMetadata == null) {
      this.installMetadata = new HashMap<>();
    }
    this.installMetadata.put(key, installMetadataItem);
    return this;
  }

  /**
   * System generated metadata that impacts eligibility requirements around installing an App.
   * @return installMetadata
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_INSTALL_METADATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, String> getInstallMetadata() {
    return installMetadata;
  }


  @JsonProperty(value = JSON_PROPERTY_INSTALL_METADATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setInstallMetadata(@jakarta.annotation.Nullable Map<String, String> installMetadata) {
    this.installMetadata = installMetadata;
  }


  public App owner(@jakarta.annotation.Nullable Owner owner) {
    this.owner = owner;
    return this;
  }

  /**
   * Get owner
   * @return owner
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_OWNER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Owner getOwner() {
    return owner;
  }


  @JsonProperty(value = JSON_PROPERTY_OWNER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setOwner(@jakarta.annotation.Nullable Owner owner) {
    this.owner = owner;
  }


  public App createdDate(@jakarta.annotation.Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * A UTC ISO-8601 Date-Time String
   * @return createdDate
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CREATED_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }


  @JsonProperty(value = JSON_PROPERTY_CREATED_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCreatedDate(@jakarta.annotation.Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public App lastUpdatedDate(@jakarta.annotation.Nullable OffsetDateTime lastUpdatedDate) {
    this.lastUpdatedDate = lastUpdatedDate;
    return this;
  }

  /**
   * A UTC ISO-8601 Date-Time String
   * @return lastUpdatedDate
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LAST_UPDATED_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getLastUpdatedDate() {
    return lastUpdatedDate;
  }


  @JsonProperty(value = JSON_PROPERTY_LAST_UPDATED_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLastUpdatedDate(@jakarta.annotation.Nullable OffsetDateTime lastUpdatedDate) {
    this.lastUpdatedDate = lastUpdatedDate;
  }


  public App lambdaSmartApp(@jakarta.annotation.Nullable LambdaSmartApp lambdaSmartApp) {
    this.lambdaSmartApp = lambdaSmartApp;
    return this;
  }

  /**
   * Get lambdaSmartApp
   * @return lambdaSmartApp
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LAMBDA_SMART_APP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LambdaSmartApp getLambdaSmartApp() {
    return lambdaSmartApp;
  }


  @JsonProperty(value = JSON_PROPERTY_LAMBDA_SMART_APP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLambdaSmartApp(@jakarta.annotation.Nullable LambdaSmartApp lambdaSmartApp) {
    this.lambdaSmartApp = lambdaSmartApp;
  }


  public App webhookSmartApp(@jakarta.annotation.Nullable WebhookSmartApp webhookSmartApp) {
    this.webhookSmartApp = webhookSmartApp;
    return this;
  }

  /**
   * Get webhookSmartApp
   * @return webhookSmartApp
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WEBHOOK_SMART_APP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WebhookSmartApp getWebhookSmartApp() {
    return webhookSmartApp;
  }


  @JsonProperty(value = JSON_PROPERTY_WEBHOOK_SMART_APP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWebhookSmartApp(@jakarta.annotation.Nullable WebhookSmartApp webhookSmartApp) {
    this.webhookSmartApp = webhookSmartApp;
  }


  public App ui(@jakarta.annotation.Nullable AppUISettings ui) {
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
  public AppUISettings getUi() {
    return ui;
  }


  @JsonProperty(value = JSON_PROPERTY_UI, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUi(@jakarta.annotation.Nullable AppUISettings ui) {
    this.ui = ui;
  }


  /**
   * Return true if this App object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    App app = (App) o;
    return Objects.equals(this.appName, app.appName) &&
        Objects.equals(this.appId, app.appId) &&
        Objects.equals(this.appType, app.appType) &&
        Objects.equals(this.principalType, app.principalType) &&
        Objects.equals(this.classifications, app.classifications) &&
        Objects.equals(this.displayName, app.displayName) &&
        Objects.equals(this.description, app.description) &&
        Objects.equals(this.singleInstance, app.singleInstance) &&
        Objects.equals(this.iconImage, app.iconImage) &&
        Objects.equals(this.installMetadata, app.installMetadata) &&
        Objects.equals(this.owner, app.owner) &&
        Objects.equals(this.createdDate, app.createdDate) &&
        Objects.equals(this.lastUpdatedDate, app.lastUpdatedDate) &&
        Objects.equals(this.lambdaSmartApp, app.lambdaSmartApp) &&
        Objects.equals(this.webhookSmartApp, app.webhookSmartApp) &&
        Objects.equals(this.ui, app.ui);
  }

  @Override
  public int hashCode() {
    return Objects.hash(appName, appId, appType, principalType, classifications, displayName, description, singleInstance, iconImage, installMetadata, owner, createdDate, lastUpdatedDate, lambdaSmartApp, webhookSmartApp, ui);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class App {\n");
    sb.append("    appName: ").append(toIndentedString(appName)).append("\n");
    sb.append("    appId: ").append(toIndentedString(appId)).append("\n");
    sb.append("    appType: ").append(toIndentedString(appType)).append("\n");
    sb.append("    principalType: ").append(toIndentedString(principalType)).append("\n");
    sb.append("    classifications: ").append(toIndentedString(classifications)).append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    singleInstance: ").append(toIndentedString(singleInstance)).append("\n");
    sb.append("    iconImage: ").append(toIndentedString(iconImage)).append("\n");
    sb.append("    installMetadata: ").append(toIndentedString(installMetadata)).append("\n");
    sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    lastUpdatedDate: ").append(toIndentedString(lastUpdatedDate)).append("\n");
    sb.append("    lambdaSmartApp: ").append(toIndentedString(lambdaSmartApp)).append("\n");
    sb.append("    webhookSmartApp: ").append(toIndentedString(webhookSmartApp)).append("\n");
    sb.append("    ui: ").append(toIndentedString(ui)).append("\n");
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

