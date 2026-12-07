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
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * BleD2DDeviceDetails
 */
@JsonPropertyOrder({
  BleD2DDeviceDetails.JSON_PROPERTY_ENCRYPTION_KEY,
  BleD2DDeviceDetails.JSON_PROPERTY_CIPHER,
  BleD2DDeviceDetails.JSON_PROPERTY_GATT_CIPHER,
  BleD2DDeviceDetails.JSON_PROPERTY_ADVERTISING_ID,
  BleD2DDeviceDetails.JSON_PROPERTY_IDENTIFIER,
  BleD2DDeviceDetails.JSON_PROPERTY_CONFIGURATION_VERSION,
  BleD2DDeviceDetails.JSON_PROPERTY_CONFIGURATION_URL,
  BleD2DDeviceDetails.JSON_PROPERTY_BLE_DEVICE_TYPE,
  BleD2DDeviceDetails.JSON_PROPERTY_METADATA
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class BleD2DDeviceDetails {
  public static final String JSON_PROPERTY_ENCRYPTION_KEY = "encryptionKey";
  @jakarta.annotation.Nullable
  private String encryptionKey;

  public static final String JSON_PROPERTY_CIPHER = "cipher";
  @jakarta.annotation.Nullable
  private String cipher;

  public static final String JSON_PROPERTY_GATT_CIPHER = "gattCipher";
  @jakarta.annotation.Nullable
  private String gattCipher;

  public static final String JSON_PROPERTY_ADVERTISING_ID = "advertisingId";
  @jakarta.annotation.Nullable
  private String advertisingId;

  public static final String JSON_PROPERTY_IDENTIFIER = "identifier";
  @jakarta.annotation.Nullable
  private String identifier;

  public static final String JSON_PROPERTY_CONFIGURATION_VERSION = "configurationVersion";
  @jakarta.annotation.Nullable
  private String configurationVersion;

  public static final String JSON_PROPERTY_CONFIGURATION_URL = "configurationUrl";
  @jakarta.annotation.Nullable
  private String configurationUrl;

  public static final String JSON_PROPERTY_BLE_DEVICE_TYPE = "bleDeviceType";
  @jakarta.annotation.Nullable
  private String bleDeviceType;

  public static final String JSON_PROPERTY_METADATA = "metadata";
  @jakarta.annotation.Nullable
  private Object metadata;

  public BleD2DDeviceDetails() { 
  }

  public BleD2DDeviceDetails encryptionKey(@jakarta.annotation.Nullable String encryptionKey) {
    this.encryptionKey = encryptionKey;
    return this;
  }

  /**
   * Security encryption key.
   * @return encryptionKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ENCRYPTION_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEncryptionKey() {
    return encryptionKey;
  }


  @JsonProperty(value = JSON_PROPERTY_ENCRYPTION_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEncryptionKey(@jakarta.annotation.Nullable String encryptionKey) {
    this.encryptionKey = encryptionKey;
  }


  public BleD2DDeviceDetails cipher(@jakarta.annotation.Nullable String cipher) {
    this.cipher = cipher;
    return this;
  }

  /**
   * Encryption Algorithm method.
   * @return cipher
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CIPHER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCipher() {
    return cipher;
  }


  @JsonProperty(value = JSON_PROPERTY_CIPHER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCipher(@jakarta.annotation.Nullable String cipher) {
    this.cipher = cipher;
  }


  public BleD2DDeviceDetails gattCipher(@jakarta.annotation.Nullable String gattCipher) {
    this.gattCipher = gattCipher;
    return this;
  }

  /**
   * Encryption Algorithm method in gatt communication.
   * @return gattCipher
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_GATT_CIPHER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getGattCipher() {
    return gattCipher;
  }


  @JsonProperty(value = JSON_PROPERTY_GATT_CIPHER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setGattCipher(@jakarta.annotation.Nullable String gattCipher) {
    this.gattCipher = gattCipher;
  }


  public BleD2DDeviceDetails advertisingId(@jakarta.annotation.Nullable String advertisingId) {
    this.advertisingId = advertisingId;
    return this;
  }

  /**
   * BLE Advertising Id.
   * @return advertisingId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ADVERTISING_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAdvertisingId() {
    return advertisingId;
  }


  @JsonProperty(value = JSON_PROPERTY_ADVERTISING_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAdvertisingId(@jakarta.annotation.Nullable String advertisingId) {
    this.advertisingId = advertisingId;
  }


  public BleD2DDeviceDetails identifier(@jakarta.annotation.Nullable String identifier) {
    this.identifier = identifier;
    return this;
  }

  /**
   * Unique device identifier.
   * @return identifier
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_IDENTIFIER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIdentifier() {
    return identifier;
  }


  @JsonProperty(value = JSON_PROPERTY_IDENTIFIER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIdentifier(@jakarta.annotation.Nullable String identifier) {
    this.identifier = identifier;
  }


  public BleD2DDeviceDetails configurationVersion(@jakarta.annotation.Nullable String configurationVersion) {
    this.configurationVersion = configurationVersion;
    return this;
  }

  /**
   * Get configurationVersion
   * @return configurationVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CONFIGURATION_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getConfigurationVersion() {
    return configurationVersion;
  }


  @JsonProperty(value = JSON_PROPERTY_CONFIGURATION_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setConfigurationVersion(@jakarta.annotation.Nullable String configurationVersion) {
    this.configurationVersion = configurationVersion;
  }


  public BleD2DDeviceDetails configurationUrl(@jakarta.annotation.Nullable String configurationUrl) {
    this.configurationUrl = configurationUrl;
    return this;
  }

  /**
   * Get configurationUrl
   * @return configurationUrl
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CONFIGURATION_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getConfigurationUrl() {
    return configurationUrl;
  }


  @JsonProperty(value = JSON_PROPERTY_CONFIGURATION_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setConfigurationUrl(@jakarta.annotation.Nullable String configurationUrl) {
    this.configurationUrl = configurationUrl;
  }


  public BleD2DDeviceDetails bleDeviceType(@jakarta.annotation.Nullable String bleDeviceType) {
    this.bleDeviceType = bleDeviceType;
    return this;
  }

  /**
   * Specific device type to identify the type of BLE device
   * @return bleDeviceType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_BLE_DEVICE_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getBleDeviceType() {
    return bleDeviceType;
  }


  @JsonProperty(value = JSON_PROPERTY_BLE_DEVICE_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setBleDeviceType(@jakarta.annotation.Nullable String bleDeviceType) {
    this.bleDeviceType = bleDeviceType;
  }


  public BleD2DDeviceDetails metadata(@jakarta.annotation.Nullable Object metadata) {
    this.metadata = metadata;
    return this;
  }

  /**
   * Get metadata
   * @return metadata
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_METADATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Object getMetadata() {
    return metadata;
  }


  @JsonProperty(value = JSON_PROPERTY_METADATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMetadata(@jakarta.annotation.Nullable Object metadata) {
    this.metadata = metadata;
  }


  /**
   * Return true if this BleD2DDeviceDetails object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BleD2DDeviceDetails bleD2DDeviceDetails = (BleD2DDeviceDetails) o;
    return Objects.equals(this.encryptionKey, bleD2DDeviceDetails.encryptionKey) &&
        Objects.equals(this.cipher, bleD2DDeviceDetails.cipher) &&
        Objects.equals(this.gattCipher, bleD2DDeviceDetails.gattCipher) &&
        Objects.equals(this.advertisingId, bleD2DDeviceDetails.advertisingId) &&
        Objects.equals(this.identifier, bleD2DDeviceDetails.identifier) &&
        Objects.equals(this.configurationVersion, bleD2DDeviceDetails.configurationVersion) &&
        Objects.equals(this.configurationUrl, bleD2DDeviceDetails.configurationUrl) &&
        Objects.equals(this.bleDeviceType, bleD2DDeviceDetails.bleDeviceType) &&
        Objects.equals(this.metadata, bleD2DDeviceDetails.metadata);
  }

  @Override
  public int hashCode() {
    return Objects.hash(encryptionKey, cipher, gattCipher, advertisingId, identifier, configurationVersion, configurationUrl, bleDeviceType, metadata);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BleD2DDeviceDetails {\n");
    sb.append("    encryptionKey: ").append(toIndentedString(encryptionKey)).append("\n");
    sb.append("    cipher: ").append(toIndentedString(cipher)).append("\n");
    sb.append("    gattCipher: ").append(toIndentedString(gattCipher)).append("\n");
    sb.append("    advertisingId: ").append(toIndentedString(advertisingId)).append("\n");
    sb.append("    identifier: ").append(toIndentedString(identifier)).append("\n");
    sb.append("    configurationVersion: ").append(toIndentedString(configurationVersion)).append("\n");
    sb.append("    configurationUrl: ").append(toIndentedString(configurationUrl)).append("\n");
    sb.append("    bleDeviceType: ").append(toIndentedString(bleDeviceType)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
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

