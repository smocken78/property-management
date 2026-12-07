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
import com.smartthings.model.ViperAppLinks;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * EndpointApp
 */
@JsonPropertyOrder({
  EndpointApp.JSON_PROPERTY_APP_NAME,
  EndpointApp.JSON_PROPERTY_PARTNER_NAME,
  EndpointApp.JSON_PROPERTY_O_AUTH_AUTHORIZATION_URL,
  EndpointApp.JSON_PROPERTY_LAMBDA_ARN,
  EndpointApp.JSON_PROPERTY_LAMBDA_ARN_E_U,
  EndpointApp.JSON_PROPERTY_LAMBDA_ARN_A_P,
  EndpointApp.JSON_PROPERTY_LAMBDA_ARN_C_N,
  EndpointApp.JSON_PROPERTY_ICON,
  EndpointApp.JSON_PROPERTY_ICON2X,
  EndpointApp.JSON_PROPERTY_ICON3X,
  EndpointApp.JSON_PROPERTY_ENDPOINT_APP_ID,
  EndpointApp.JSON_PROPERTY_O_AUTH_CLIENT_ID,
  EndpointApp.JSON_PROPERTY_O_AUTH_CLIENT_SECRET,
  EndpointApp.JSON_PROPERTY_O_AUTH_TOKEN_URL,
  EndpointApp.JSON_PROPERTY_ORGANIZATION_ID,
  EndpointApp.JSON_PROPERTY_O_AUTH_SCOPE,
  EndpointApp.JSON_PROPERTY_USER_ID,
  EndpointApp.JSON_PROPERTY_HOSTING_TYPE,
  EndpointApp.JSON_PROPERTY_SCHEMA_TYPE,
  EndpointApp.JSON_PROPERTY_WEBHOOK_URL,
  EndpointApp.JSON_PROPERTY_CERTIFICATION_STATUS,
  EndpointApp.JSON_PROPERTY_USER_EMAIL,
  EndpointApp.JSON_PROPERTY_VIPER_APP_LINKS
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class EndpointApp {
  public static final String JSON_PROPERTY_APP_NAME = "appName";
  @jakarta.annotation.Nullable
  private String appName;

  public static final String JSON_PROPERTY_PARTNER_NAME = "partnerName";
  @jakarta.annotation.Nullable
  private String partnerName;

  public static final String JSON_PROPERTY_O_AUTH_AUTHORIZATION_URL = "oAuthAuthorizationUrl";
  @jakarta.annotation.Nullable
  private String oAuthAuthorizationUrl;

  public static final String JSON_PROPERTY_LAMBDA_ARN = "lambdaArn";
  @jakarta.annotation.Nullable
  private String lambdaArn;

  public static final String JSON_PROPERTY_LAMBDA_ARN_E_U = "lambdaArnEU";
  @jakarta.annotation.Nullable
  private String lambdaArnEU;

  public static final String JSON_PROPERTY_LAMBDA_ARN_A_P = "lambdaArnAP";
  @jakarta.annotation.Nullable
  private String lambdaArnAP;

  public static final String JSON_PROPERTY_LAMBDA_ARN_C_N = "lambdaArnCN";
  @jakarta.annotation.Nullable
  private String lambdaArnCN;

  public static final String JSON_PROPERTY_ICON = "icon";
  @jakarta.annotation.Nullable
  private String icon;

  public static final String JSON_PROPERTY_ICON2X = "icon2x";
  @jakarta.annotation.Nullable
  private String icon2x;

  public static final String JSON_PROPERTY_ICON3X = "icon3x";
  @jakarta.annotation.Nullable
  private String icon3x;

  public static final String JSON_PROPERTY_ENDPOINT_APP_ID = "endpointAppId";
  @jakarta.annotation.Nullable
  private String endpointAppId;

  public static final String JSON_PROPERTY_O_AUTH_CLIENT_ID = "oAuthClientId";
  @jakarta.annotation.Nullable
  private String oAuthClientId;

  public static final String JSON_PROPERTY_O_AUTH_CLIENT_SECRET = "oAuthClientSecret";
  @jakarta.annotation.Nullable
  private String oAuthClientSecret;

  public static final String JSON_PROPERTY_O_AUTH_TOKEN_URL = "oAuthTokenUrl";
  @jakarta.annotation.Nullable
  private String oAuthTokenUrl;

  public static final String JSON_PROPERTY_ORGANIZATION_ID = "organizationId";
  @jakarta.annotation.Nullable
  private String organizationId;

  public static final String JSON_PROPERTY_O_AUTH_SCOPE = "oAuthScope";
  @jakarta.annotation.Nullable
  private String oAuthScope;

  public static final String JSON_PROPERTY_USER_ID = "userId";
  @jakarta.annotation.Nullable
  private String userId;

  public static final String JSON_PROPERTY_HOSTING_TYPE = "hostingType";
  @jakarta.annotation.Nullable
  private String hostingType;

  public static final String JSON_PROPERTY_SCHEMA_TYPE = "schemaType";
  @jakarta.annotation.Nullable
  private String schemaType;

  public static final String JSON_PROPERTY_WEBHOOK_URL = "webhookUrl";
  @jakarta.annotation.Nullable
  private String webhookUrl;

  public static final String JSON_PROPERTY_CERTIFICATION_STATUS = "certificationStatus";
  @jakarta.annotation.Nullable
  private String certificationStatus;

  public static final String JSON_PROPERTY_USER_EMAIL = "userEmail";
  @jakarta.annotation.Nullable
  private String userEmail;

  public static final String JSON_PROPERTY_VIPER_APP_LINKS = "viperAppLinks";
  @jakarta.annotation.Nullable
  private ViperAppLinks viperAppLinks;

  public EndpointApp() { 
  }

  public EndpointApp appName(@jakarta.annotation.Nullable String appName) {
    this.appName = appName;
    return this;
  }

  /**
   * The name of the SmartThings Schema integration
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


  public EndpointApp partnerName(@jakarta.annotation.Nullable String partnerName) {
    this.partnerName = partnerName;
    return this;
  }

  /**
   * The name of the brand or organization associated with this Schema integration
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


  public EndpointApp oAuthAuthorizationUrl(@jakarta.annotation.Nullable String oAuthAuthorizationUrl) {
    this.oAuthAuthorizationUrl = oAuthAuthorizationUrl;
    return this;
  }

  /**
   * OAuth authorization url provided by the associated OAuth application
   * @return oAuthAuthorizationUrl
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_O_AUTH_AUTHORIZATION_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getoAuthAuthorizationUrl() {
    return oAuthAuthorizationUrl;
  }


  @JsonProperty(value = JSON_PROPERTY_O_AUTH_AUTHORIZATION_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setoAuthAuthorizationUrl(@jakarta.annotation.Nullable String oAuthAuthorizationUrl) {
    this.oAuthAuthorizationUrl = oAuthAuthorizationUrl;
  }


  public EndpointApp lambdaArn(@jakarta.annotation.Nullable String lambdaArn) {
    this.lambdaArn = lambdaArn;
    return this;
  }

  /**
   * Lambda ARN of the associated Cloud Connector in the US region
   * @return lambdaArn
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LAMBDA_ARN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLambdaArn() {
    return lambdaArn;
  }


  @JsonProperty(value = JSON_PROPERTY_LAMBDA_ARN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLambdaArn(@jakarta.annotation.Nullable String lambdaArn) {
    this.lambdaArn = lambdaArn;
  }


  public EndpointApp lambdaArnEU(@jakarta.annotation.Nullable String lambdaArnEU) {
    this.lambdaArnEU = lambdaArnEU;
    return this;
  }

  /**
   * Lambda ARN for the EU region
   * @return lambdaArnEU
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LAMBDA_ARN_E_U, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLambdaArnEU() {
    return lambdaArnEU;
  }


  @JsonProperty(value = JSON_PROPERTY_LAMBDA_ARN_E_U, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLambdaArnEU(@jakarta.annotation.Nullable String lambdaArnEU) {
    this.lambdaArnEU = lambdaArnEU;
  }


  public EndpointApp lambdaArnAP(@jakarta.annotation.Nullable String lambdaArnAP) {
    this.lambdaArnAP = lambdaArnAP;
    return this;
  }

  /**
   * Lambda ARN for the AP region
   * @return lambdaArnAP
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LAMBDA_ARN_A_P, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLambdaArnAP() {
    return lambdaArnAP;
  }


  @JsonProperty(value = JSON_PROPERTY_LAMBDA_ARN_A_P, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLambdaArnAP(@jakarta.annotation.Nullable String lambdaArnAP) {
    this.lambdaArnAP = lambdaArnAP;
  }


  public EndpointApp lambdaArnCN(@jakarta.annotation.Nullable String lambdaArnCN) {
    this.lambdaArnCN = lambdaArnCN;
    return this;
  }

  /**
   * Lambda ARN for the CN region
   * @return lambdaArnCN
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LAMBDA_ARN_C_N, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLambdaArnCN() {
    return lambdaArnCN;
  }


  @JsonProperty(value = JSON_PROPERTY_LAMBDA_ARN_C_N, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLambdaArnCN(@jakarta.annotation.Nullable String lambdaArnCN) {
    this.lambdaArnCN = lambdaArnCN;
  }


  public EndpointApp icon(@jakarta.annotation.Nullable String icon) {
    this.icon = icon;
    return this;
  }

  /**
   * The URL of the integration icon. This icon is displayed to end users.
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


  public EndpointApp icon2x(@jakarta.annotation.Nullable String icon2x) {
    this.icon2x = icon2x;
    return this;
  }

  /**
   * The URL of the integration icon @ 2x dimensions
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


  public EndpointApp icon3x(@jakarta.annotation.Nullable String icon3x) {
    this.icon3x = icon3x;
    return this;
  }

  /**
   * The URL of the integration icon @ 3x dimensions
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


  public EndpointApp endpointAppId(@jakarta.annotation.Nullable String endpointAppId) {
    this.endpointAppId = endpointAppId;
    return this;
  }

  /**
   * The endpoint app ID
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


  public EndpointApp oAuthClientId(@jakarta.annotation.Nullable String oAuthClientId) {
    this.oAuthClientId = oAuthClientId;
    return this;
  }

  /**
   * The Client ID for the associated OAuth client
   * @return oAuthClientId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_O_AUTH_CLIENT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getoAuthClientId() {
    return oAuthClientId;
  }


  @JsonProperty(value = JSON_PROPERTY_O_AUTH_CLIENT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setoAuthClientId(@jakarta.annotation.Nullable String oAuthClientId) {
    this.oAuthClientId = oAuthClientId;
  }


  public EndpointApp oAuthClientSecret(@jakarta.annotation.Nullable String oAuthClientSecret) {
    this.oAuthClientSecret = oAuthClientSecret;
    return this;
  }

  /**
   * The associated OAuth app Client Secret
   * @return oAuthClientSecret
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_O_AUTH_CLIENT_SECRET, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getoAuthClientSecret() {
    return oAuthClientSecret;
  }


  @JsonProperty(value = JSON_PROPERTY_O_AUTH_CLIENT_SECRET, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setoAuthClientSecret(@jakarta.annotation.Nullable String oAuthClientSecret) {
    this.oAuthClientSecret = oAuthClientSecret;
  }


  public EndpointApp oAuthTokenUrl(@jakarta.annotation.Nullable String oAuthTokenUrl) {
    this.oAuthTokenUrl = oAuthTokenUrl;
    return this;
  }

  /**
   * The OAuth token refresh URL of the associated OAuth client
   * @return oAuthTokenUrl
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_O_AUTH_TOKEN_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getoAuthTokenUrl() {
    return oAuthTokenUrl;
  }


  @JsonProperty(value = JSON_PROPERTY_O_AUTH_TOKEN_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setoAuthTokenUrl(@jakarta.annotation.Nullable String oAuthTokenUrl) {
    this.oAuthTokenUrl = oAuthTokenUrl;
  }


  public EndpointApp organizationId(@jakarta.annotation.Nullable String organizationId) {
    this.organizationId = organizationId;
    return this;
  }

  /**
   * The organization ID of this Schema integration
   * @return organizationId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ORGANIZATION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getOrganizationId() {
    return organizationId;
  }


  @JsonProperty(value = JSON_PROPERTY_ORGANIZATION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setOrganizationId(@jakarta.annotation.Nullable String organizationId) {
    this.organizationId = organizationId;
  }


  public EndpointApp oAuthScope(@jakarta.annotation.Nullable String oAuthScope) {
    this.oAuthScope = oAuthScope;
    return this;
  }

  /**
   * The OAuth client scope.
   * @return oAuthScope
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_O_AUTH_SCOPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getoAuthScope() {
    return oAuthScope;
  }


  @JsonProperty(value = JSON_PROPERTY_O_AUTH_SCOPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setoAuthScope(@jakarta.annotation.Nullable String oAuthScope) {
    this.oAuthScope = oAuthScope;
  }


  public EndpointApp userId(@jakarta.annotation.Nullable String userId) {
    this.userId = userId;
    return this;
  }

  /**
   * The associated user ID
   * @return userId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUserId() {
    return userId;
  }


  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUserId(@jakarta.annotation.Nullable String userId) {
    this.userId = userId;
  }


  public EndpointApp hostingType(@jakarta.annotation.Nullable String hostingType) {
    this.hostingType = hostingType;
    return this;
  }

  /**
   * Possible values - \&quot;lambda\&quot; or \&quot;webhook\&quot;
   * @return hostingType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HOSTING_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getHostingType() {
    return hostingType;
  }


  @JsonProperty(value = JSON_PROPERTY_HOSTING_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHostingType(@jakarta.annotation.Nullable String hostingType) {
    this.hostingType = hostingType;
  }


  public EndpointApp schemaType(@jakarta.annotation.Nullable String schemaType) {
    this.schemaType = schemaType;
    return this;
  }

  /**
   * Possible values - \&quot;alexa-schema\&quot;, \&quot;st-schema\&quot;, \&quot;google-schema\&quot;
   * @return schemaType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SCHEMA_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSchemaType() {
    return schemaType;
  }


  @JsonProperty(value = JSON_PROPERTY_SCHEMA_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSchemaType(@jakarta.annotation.Nullable String schemaType) {
    this.schemaType = schemaType;
  }


  public EndpointApp webhookUrl(@jakarta.annotation.Nullable String webhookUrl) {
    this.webhookUrl = webhookUrl;
    return this;
  }

  /**
   * Webhook URL where this Schema integration receives events.
   * @return webhookUrl
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WEBHOOK_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getWebhookUrl() {
    return webhookUrl;
  }


  @JsonProperty(value = JSON_PROPERTY_WEBHOOK_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWebhookUrl(@jakarta.annotation.Nullable String webhookUrl) {
    this.webhookUrl = webhookUrl;
  }


  public EndpointApp certificationStatus(@jakarta.annotation.Nullable String certificationStatus) {
    this.certificationStatus = certificationStatus;
    return this;
  }

  /**
   * Possible values - \&quot;\&quot;, \&quot;cst\&quot;, \&quot;wwst\&quot;, \&quot;review\&quot;
   * @return certificationStatus
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CERTIFICATION_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCertificationStatus() {
    return certificationStatus;
  }


  @JsonProperty(value = JSON_PROPERTY_CERTIFICATION_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCertificationStatus(@jakarta.annotation.Nullable String certificationStatus) {
    this.certificationStatus = certificationStatus;
  }


  public EndpointApp userEmail(@jakarta.annotation.Nullable String userEmail) {
    this.userEmail = userEmail;
    return this;
  }

  /**
   * The email associated with this Schema integration.
   * @return userEmail
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_USER_EMAIL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUserEmail() {
    return userEmail;
  }


  @JsonProperty(value = JSON_PROPERTY_USER_EMAIL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUserEmail(@jakarta.annotation.Nullable String userEmail) {
    this.userEmail = userEmail;
  }


  public EndpointApp viperAppLinks(@jakarta.annotation.Nullable ViperAppLinks viperAppLinks) {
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


  /**
   * Return true if this EndpointApp object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EndpointApp endpointApp = (EndpointApp) o;
    return Objects.equals(this.appName, endpointApp.appName) &&
        Objects.equals(this.partnerName, endpointApp.partnerName) &&
        Objects.equals(this.oAuthAuthorizationUrl, endpointApp.oAuthAuthorizationUrl) &&
        Objects.equals(this.lambdaArn, endpointApp.lambdaArn) &&
        Objects.equals(this.lambdaArnEU, endpointApp.lambdaArnEU) &&
        Objects.equals(this.lambdaArnAP, endpointApp.lambdaArnAP) &&
        Objects.equals(this.lambdaArnCN, endpointApp.lambdaArnCN) &&
        Objects.equals(this.icon, endpointApp.icon) &&
        Objects.equals(this.icon2x, endpointApp.icon2x) &&
        Objects.equals(this.icon3x, endpointApp.icon3x) &&
        Objects.equals(this.endpointAppId, endpointApp.endpointAppId) &&
        Objects.equals(this.oAuthClientId, endpointApp.oAuthClientId) &&
        Objects.equals(this.oAuthClientSecret, endpointApp.oAuthClientSecret) &&
        Objects.equals(this.oAuthTokenUrl, endpointApp.oAuthTokenUrl) &&
        Objects.equals(this.organizationId, endpointApp.organizationId) &&
        Objects.equals(this.oAuthScope, endpointApp.oAuthScope) &&
        Objects.equals(this.userId, endpointApp.userId) &&
        Objects.equals(this.hostingType, endpointApp.hostingType) &&
        Objects.equals(this.schemaType, endpointApp.schemaType) &&
        Objects.equals(this.webhookUrl, endpointApp.webhookUrl) &&
        Objects.equals(this.certificationStatus, endpointApp.certificationStatus) &&
        Objects.equals(this.userEmail, endpointApp.userEmail) &&
        Objects.equals(this.viperAppLinks, endpointApp.viperAppLinks);
  }

  @Override
  public int hashCode() {
    return Objects.hash(appName, partnerName, oAuthAuthorizationUrl, lambdaArn, lambdaArnEU, lambdaArnAP, lambdaArnCN, icon, icon2x, icon3x, endpointAppId, oAuthClientId, oAuthClientSecret, oAuthTokenUrl, organizationId, oAuthScope, userId, hostingType, schemaType, webhookUrl, certificationStatus, userEmail, viperAppLinks);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EndpointApp {\n");
    sb.append("    appName: ").append(toIndentedString(appName)).append("\n");
    sb.append("    partnerName: ").append(toIndentedString(partnerName)).append("\n");
    sb.append("    oAuthAuthorizationUrl: ").append(toIndentedString(oAuthAuthorizationUrl)).append("\n");
    sb.append("    lambdaArn: ").append(toIndentedString(lambdaArn)).append("\n");
    sb.append("    lambdaArnEU: ").append(toIndentedString(lambdaArnEU)).append("\n");
    sb.append("    lambdaArnAP: ").append(toIndentedString(lambdaArnAP)).append("\n");
    sb.append("    lambdaArnCN: ").append(toIndentedString(lambdaArnCN)).append("\n");
    sb.append("    icon: ").append(toIndentedString(icon)).append("\n");
    sb.append("    icon2x: ").append(toIndentedString(icon2x)).append("\n");
    sb.append("    icon3x: ").append(toIndentedString(icon3x)).append("\n");
    sb.append("    endpointAppId: ").append(toIndentedString(endpointAppId)).append("\n");
    sb.append("    oAuthClientId: ").append(toIndentedString(oAuthClientId)).append("\n");
    sb.append("    oAuthClientSecret: ").append(toIndentedString(oAuthClientSecret)).append("\n");
    sb.append("    oAuthTokenUrl: ").append(toIndentedString(oAuthTokenUrl)).append("\n");
    sb.append("    organizationId: ").append(toIndentedString(organizationId)).append("\n");
    sb.append("    oAuthScope: ").append(toIndentedString(oAuthScope)).append("\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    hostingType: ").append(toIndentedString(hostingType)).append("\n");
    sb.append("    schemaType: ").append(toIndentedString(schemaType)).append("\n");
    sb.append("    webhookUrl: ").append(toIndentedString(webhookUrl)).append("\n");
    sb.append("    certificationStatus: ").append(toIndentedString(certificationStatus)).append("\n");
    sb.append("    userEmail: ").append(toIndentedString(userEmail)).append("\n");
    sb.append("    viperAppLinks: ").append(toIndentedString(viperAppLinks)).append("\n");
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

