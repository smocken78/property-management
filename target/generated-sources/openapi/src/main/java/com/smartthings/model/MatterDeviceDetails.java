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
import com.smartthings.model.FingerprintType;
import com.smartthings.model.MatterEndpoint;
import com.smartthings.model.MatterListeningType;
import com.smartthings.model.MatterNetworkInterface;
import com.smartthings.model.MatterVersion;
import com.smartthings.model.ProvisioningState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * Device Profile information for Matter devices. This field will be empty if the device type is not MATTER.
 */
@JsonPropertyOrder({
  MatterDeviceDetails.JSON_PROPERTY_DRIVER_ID,
  MatterDeviceDetails.JSON_PROPERTY_HUB_ID,
  MatterDeviceDetails.JSON_PROPERTY_PROVISIONING_STATE,
  MatterDeviceDetails.JSON_PROPERTY_NETWORK_ID,
  MatterDeviceDetails.JSON_PROPERTY_EXECUTING_LOCALLY,
  MatterDeviceDetails.JSON_PROPERTY_UNIQUE_ID,
  MatterDeviceDetails.JSON_PROPERTY_VENDOR_ID,
  MatterDeviceDetails.JSON_PROPERTY_PRODUCT_ID,
  MatterDeviceDetails.JSON_PROPERTY_SERIAL_NUMBER,
  MatterDeviceDetails.JSON_PROPERTY_LISTENING_TYPE,
  MatterDeviceDetails.JSON_PROPERTY_SUPPORTED_NETWORK_INTERFACES,
  MatterDeviceDetails.JSON_PROPERTY_VERSION,
  MatterDeviceDetails.JSON_PROPERTY_ENDPOINTS,
  MatterDeviceDetails.JSON_PROPERTY_SYNC_DRIVERS,
  MatterDeviceDetails.JSON_PROPERTY_FINGERPRINT_TYPE,
  MatterDeviceDetails.JSON_PROPERTY_FINGERPRINT_ID
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class MatterDeviceDetails {
  public static final String JSON_PROPERTY_DRIVER_ID = "driverId";
  @jakarta.annotation.Nullable
  private String driverId;

  public static final String JSON_PROPERTY_HUB_ID = "hubId";
  @jakarta.annotation.Nullable
  private String hubId;

  public static final String JSON_PROPERTY_PROVISIONING_STATE = "provisioningState";
  @jakarta.annotation.Nullable
  private ProvisioningState provisioningState;

  public static final String JSON_PROPERTY_NETWORK_ID = "networkId";
  @jakarta.annotation.Nullable
  private String networkId;

  public static final String JSON_PROPERTY_EXECUTING_LOCALLY = "executingLocally";
  @jakarta.annotation.Nullable
  private Boolean executingLocally;

  public static final String JSON_PROPERTY_UNIQUE_ID = "uniqueId";
  @jakarta.annotation.Nullable
  private String uniqueId;

  public static final String JSON_PROPERTY_VENDOR_ID = "vendorId";
  @jakarta.annotation.Nullable
  private Integer vendorId;

  public static final String JSON_PROPERTY_PRODUCT_ID = "productId";
  @jakarta.annotation.Nullable
  private Integer productId;

  public static final String JSON_PROPERTY_SERIAL_NUMBER = "serialNumber";
  @jakarta.annotation.Nullable
  private String serialNumber;

  public static final String JSON_PROPERTY_LISTENING_TYPE = "listeningType";
  @jakarta.annotation.Nullable
  private MatterListeningType listeningType;

  public static final String JSON_PROPERTY_SUPPORTED_NETWORK_INTERFACES = "supportedNetworkInterfaces";
  @jakarta.annotation.Nullable
  private List<MatterNetworkInterface> supportedNetworkInterfaces = new ArrayList<>();

  public static final String JSON_PROPERTY_VERSION = "version";
  @jakarta.annotation.Nullable
  private MatterVersion version;

  public static final String JSON_PROPERTY_ENDPOINTS = "endpoints";
  @jakarta.annotation.Nullable
  private List<MatterEndpoint> endpoints = new ArrayList<>();

  public static final String JSON_PROPERTY_SYNC_DRIVERS = "syncDrivers";
  @jakarta.annotation.Nullable
  private Boolean syncDrivers;

  public static final String JSON_PROPERTY_FINGERPRINT_TYPE = "fingerprintType";
  @jakarta.annotation.Nullable
  private FingerprintType fingerprintType;

  public static final String JSON_PROPERTY_FINGERPRINT_ID = "fingerprintId";
  @jakarta.annotation.Nullable
  private String fingerprintId;

  public MatterDeviceDetails() { 
  }

  public MatterDeviceDetails driverId(@jakarta.annotation.Nullable String driverId) {
    this.driverId = driverId;
    return this;
  }

  /**
   * The ID of the Sprocket driver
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


  public MatterDeviceDetails hubId(@jakarta.annotation.Nullable String hubId) {
    this.hubId = hubId;
    return this;
  }

  /**
   * The hub that the device is connected to.
   * @return hubId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HUB_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getHubId() {
    return hubId;
  }


  @JsonProperty(value = JSON_PROPERTY_HUB_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHubId(@jakarta.annotation.Nullable String hubId) {
    this.hubId = hubId;
  }


  public MatterDeviceDetails provisioningState(@jakarta.annotation.Nullable ProvisioningState provisioningState) {
    this.provisioningState = provisioningState;
    return this;
  }

  /**
   * Get provisioningState
   * @return provisioningState
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PROVISIONING_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ProvisioningState getProvisioningState() {
    return provisioningState;
  }


  @JsonProperty(value = JSON_PROPERTY_PROVISIONING_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProvisioningState(@jakarta.annotation.Nullable ProvisioningState provisioningState) {
    this.provisioningState = provisioningState;
  }


  public MatterDeviceDetails networkId(@jakarta.annotation.Nullable String networkId) {
    this.networkId = networkId;
    return this;
  }

  /**
   * The network-specific identifier of the device on the network
   * @return networkId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_NETWORK_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getNetworkId() {
    return networkId;
  }


  @JsonProperty(value = JSON_PROPERTY_NETWORK_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setNetworkId(@jakarta.annotation.Nullable String networkId) {
    this.networkId = networkId;
  }


  public MatterDeviceDetails executingLocally(@jakarta.annotation.Nullable Boolean executingLocally) {
    this.executingLocally = executingLocally;
    return this;
  }

  /**
   * True if the device is executing locally on the hub
   * @return executingLocally
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_EXECUTING_LOCALLY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getExecutingLocally() {
    return executingLocally;
  }


  @JsonProperty(value = JSON_PROPERTY_EXECUTING_LOCALLY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setExecutingLocally(@jakarta.annotation.Nullable Boolean executingLocally) {
    this.executingLocally = executingLocally;
  }


  public MatterDeviceDetails uniqueId(@jakarta.annotation.Nullable String uniqueId) {
    this.uniqueId = uniqueId;
    return this;
  }

  /**
   * Vendor-supplied unique identifier. Optional.
   * @return uniqueId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_UNIQUE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUniqueId() {
    return uniqueId;
  }


  @JsonProperty(value = JSON_PROPERTY_UNIQUE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUniqueId(@jakarta.annotation.Nullable String uniqueId) {
    this.uniqueId = uniqueId;
  }


  public MatterDeviceDetails vendorId(@jakarta.annotation.Nullable Integer vendorId) {
    this.vendorId = vendorId;
    return this;
  }

  /**
   * 16-bit vendor id. Optional.
   * @return vendorId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VENDOR_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getVendorId() {
    return vendorId;
  }


  @JsonProperty(value = JSON_PROPERTY_VENDOR_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVendorId(@jakarta.annotation.Nullable Integer vendorId) {
    this.vendorId = vendorId;
  }


  public MatterDeviceDetails productId(@jakarta.annotation.Nullable Integer productId) {
    this.productId = productId;
    return this;
  }

  /**
   * 16-bit product id. Optional.
   * @return productId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRODUCT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getProductId() {
    return productId;
  }


  @JsonProperty(value = JSON_PROPERTY_PRODUCT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProductId(@jakarta.annotation.Nullable Integer productId) {
    this.productId = productId;
  }


  public MatterDeviceDetails serialNumber(@jakarta.annotation.Nullable String serialNumber) {
    this.serialNumber = serialNumber;
    return this;
  }

  /**
   * Device&#39;s serial number. Optional.
   * @return serialNumber
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SERIAL_NUMBER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSerialNumber() {
    return serialNumber;
  }


  @JsonProperty(value = JSON_PROPERTY_SERIAL_NUMBER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSerialNumber(@jakarta.annotation.Nullable String serialNumber) {
    this.serialNumber = serialNumber;
  }


  public MatterDeviceDetails listeningType(@jakarta.annotation.Nullable MatterListeningType listeningType) {
    this.listeningType = listeningType;
    return this;
  }

  /**
   * Get listeningType
   * @return listeningType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LISTENING_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MatterListeningType getListeningType() {
    return listeningType;
  }


  @JsonProperty(value = JSON_PROPERTY_LISTENING_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setListeningType(@jakarta.annotation.Nullable MatterListeningType listeningType) {
    this.listeningType = listeningType;
  }


  public MatterDeviceDetails supportedNetworkInterfaces(@jakarta.annotation.Nullable List<MatterNetworkInterface> supportedNetworkInterfaces) {
    this.supportedNetworkInterfaces = supportedNetworkInterfaces;
    return this;
  }

  public MatterDeviceDetails addSupportedNetworkInterfacesItem(MatterNetworkInterface supportedNetworkInterfacesItem) {
    if (this.supportedNetworkInterfaces == null) {
      this.supportedNetworkInterfaces = new ArrayList<>();
    }
    this.supportedNetworkInterfaces.add(supportedNetworkInterfacesItem);
    return this;
  }

  /**
   * List of network interfaces. Optional.
   * @return supportedNetworkInterfaces
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SUPPORTED_NETWORK_INTERFACES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<MatterNetworkInterface> getSupportedNetworkInterfaces() {
    return supportedNetworkInterfaces;
  }


  @JsonProperty(value = JSON_PROPERTY_SUPPORTED_NETWORK_INTERFACES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSupportedNetworkInterfaces(@jakarta.annotation.Nullable List<MatterNetworkInterface> supportedNetworkInterfaces) {
    this.supportedNetworkInterfaces = supportedNetworkInterfaces;
  }


  public MatterDeviceDetails version(@jakarta.annotation.Nullable MatterVersion version) {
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
  public MatterVersion getVersion() {
    return version;
  }


  @JsonProperty(value = JSON_PROPERTY_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVersion(@jakarta.annotation.Nullable MatterVersion version) {
    this.version = version;
  }


  public MatterDeviceDetails endpoints(@jakarta.annotation.Nullable List<MatterEndpoint> endpoints) {
    this.endpoints = endpoints;
    return this;
  }

  public MatterDeviceDetails addEndpointsItem(MatterEndpoint endpointsItem) {
    if (this.endpoints == null) {
      this.endpoints = new ArrayList<>();
    }
    this.endpoints.add(endpointsItem);
    return this;
  }

  /**
   * Available Matter endpoints
   * @return endpoints
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ENDPOINTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<MatterEndpoint> getEndpoints() {
    return endpoints;
  }


  @JsonProperty(value = JSON_PROPERTY_ENDPOINTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEndpoints(@jakarta.annotation.Nullable List<MatterEndpoint> endpoints) {
    this.endpoints = endpoints;
  }


  public MatterDeviceDetails syncDrivers(@jakarta.annotation.Nullable Boolean syncDrivers) {
    this.syncDrivers = syncDrivers;
    return this;
  }

  /**
   * Determines whether or not to sync the child device&#39;s driver from its parent. Default is true.
   * @return syncDrivers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SYNC_DRIVERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getSyncDrivers() {
    return syncDrivers;
  }


  @JsonProperty(value = JSON_PROPERTY_SYNC_DRIVERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSyncDrivers(@jakarta.annotation.Nullable Boolean syncDrivers) {
    this.syncDrivers = syncDrivers;
  }


  public MatterDeviceDetails fingerprintType(@jakarta.annotation.Nullable FingerprintType fingerprintType) {
    this.fingerprintType = fingerprintType;
    return this;
  }

  /**
   * Get fingerprintType
   * @return fingerprintType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_FINGERPRINT_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public FingerprintType getFingerprintType() {
    return fingerprintType;
  }


  @JsonProperty(value = JSON_PROPERTY_FINGERPRINT_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFingerprintType(@jakarta.annotation.Nullable FingerprintType fingerprintType) {
    this.fingerprintType = fingerprintType;
  }


  public MatterDeviceDetails fingerprintId(@jakarta.annotation.Nullable String fingerprintId) {
    this.fingerprintId = fingerprintId;
    return this;
  }

  /**
   * The identifier for the respective fingerprint, unique per driver
   * @return fingerprintId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_FINGERPRINT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFingerprintId() {
    return fingerprintId;
  }


  @JsonProperty(value = JSON_PROPERTY_FINGERPRINT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFingerprintId(@jakarta.annotation.Nullable String fingerprintId) {
    this.fingerprintId = fingerprintId;
  }


  /**
   * Return true if this MatterDeviceDetails object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MatterDeviceDetails matterDeviceDetails = (MatterDeviceDetails) o;
    return Objects.equals(this.driverId, matterDeviceDetails.driverId) &&
        Objects.equals(this.hubId, matterDeviceDetails.hubId) &&
        Objects.equals(this.provisioningState, matterDeviceDetails.provisioningState) &&
        Objects.equals(this.networkId, matterDeviceDetails.networkId) &&
        Objects.equals(this.executingLocally, matterDeviceDetails.executingLocally) &&
        Objects.equals(this.uniqueId, matterDeviceDetails.uniqueId) &&
        Objects.equals(this.vendorId, matterDeviceDetails.vendorId) &&
        Objects.equals(this.productId, matterDeviceDetails.productId) &&
        Objects.equals(this.serialNumber, matterDeviceDetails.serialNumber) &&
        Objects.equals(this.listeningType, matterDeviceDetails.listeningType) &&
        Objects.equals(this.supportedNetworkInterfaces, matterDeviceDetails.supportedNetworkInterfaces) &&
        Objects.equals(this.version, matterDeviceDetails.version) &&
        Objects.equals(this.endpoints, matterDeviceDetails.endpoints) &&
        Objects.equals(this.syncDrivers, matterDeviceDetails.syncDrivers) &&
        Objects.equals(this.fingerprintType, matterDeviceDetails.fingerprintType) &&
        Objects.equals(this.fingerprintId, matterDeviceDetails.fingerprintId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(driverId, hubId, provisioningState, networkId, executingLocally, uniqueId, vendorId, productId, serialNumber, listeningType, supportedNetworkInterfaces, version, endpoints, syncDrivers, fingerprintType, fingerprintId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MatterDeviceDetails {\n");
    sb.append("    driverId: ").append(toIndentedString(driverId)).append("\n");
    sb.append("    hubId: ").append(toIndentedString(hubId)).append("\n");
    sb.append("    provisioningState: ").append(toIndentedString(provisioningState)).append("\n");
    sb.append("    networkId: ").append(toIndentedString(networkId)).append("\n");
    sb.append("    executingLocally: ").append(toIndentedString(executingLocally)).append("\n");
    sb.append("    uniqueId: ").append(toIndentedString(uniqueId)).append("\n");
    sb.append("    vendorId: ").append(toIndentedString(vendorId)).append("\n");
    sb.append("    productId: ").append(toIndentedString(productId)).append("\n");
    sb.append("    serialNumber: ").append(toIndentedString(serialNumber)).append("\n");
    sb.append("    listeningType: ").append(toIndentedString(listeningType)).append("\n");
    sb.append("    supportedNetworkInterfaces: ").append(toIndentedString(supportedNetworkInterfaces)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    endpoints: ").append(toIndentedString(endpoints)).append("\n");
    sb.append("    syncDrivers: ").append(toIndentedString(syncDrivers)).append("\n");
    sb.append("    fingerprintType: ").append(toIndentedString(fingerprintType)).append("\n");
    sb.append("    fingerprintId: ").append(toIndentedString(fingerprintId)).append("\n");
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

