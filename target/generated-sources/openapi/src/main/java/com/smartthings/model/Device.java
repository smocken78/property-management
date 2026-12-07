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
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.smartthings.model.AppDeviceDetails;
import com.smartthings.model.BleD2DDeviceDetails;
import com.smartthings.model.DeviceComponent;
import com.smartthings.model.DeviceIntegrationType;
import com.smartthings.model.DeviceProfileReference;
import com.smartthings.model.DeviceRelationship;
import com.smartthings.model.DthDeviceDetails;
import com.smartthings.model.EdgeChildDeviceDetails;
import com.smartthings.model.ExecutionContext;
import com.smartthings.model.GroupDeviceDetails;
import com.smartthings.model.HubDeviceDetails;
import com.smartthings.model.IdLessHealthState;
import com.smartthings.model.IndoorMap;
import com.smartthings.model.IrDeviceDetails;
import com.smartthings.model.LanDeviceDetails;
import com.smartthings.model.MatterDeviceDetails;
import com.smartthings.model.MqttDeviceDetails;
import com.smartthings.model.OcfDeviceDetails;
import com.smartthings.model.ViperDeviceDetails;
import com.smartthings.model.VirtualDeviceDetails;
import com.smartthings.model.ZigbeeDeviceDetails;
import com.smartthings.model.ZwaveDeviceDetails;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * Device
 */
@JsonPropertyOrder({
  Device.JSON_PROPERTY_DEVICE_ID,
  Device.JSON_PROPERTY_NAME,
  Device.JSON_PROPERTY_LABEL,
  Device.JSON_PROPERTY_MANUFACTURER_NAME,
  Device.JSON_PROPERTY_PRESENTATION_ID,
  Device.JSON_PROPERTY_DEVICE_MANUFACTURER_CODE,
  Device.JSON_PROPERTY_LOCATION_ID,
  Device.JSON_PROPERTY_OWNER_ID,
  Device.JSON_PROPERTY_ROOM_ID,
  Device.JSON_PROPERTY_DEVICE_TYPE_ID,
  Device.JSON_PROPERTY_DEVICE_TYPE_NAME,
  Device.JSON_PROPERTY_DEVICE_NETWORK_TYPE,
  Device.JSON_PROPERTY_PRODUCT_ID,
  Device.JSON_PROPERTY_BRAND_ID,
  Device.JSON_PROPERTY_COMPONENTS,
  Device.JSON_PROPERTY_CREATE_TIME,
  Device.JSON_PROPERTY_HEALTH_STATE,
  Device.JSON_PROPERTY_PARENT_DEVICE_ID,
  Device.JSON_PROPERTY_CHILD_DEVICES,
  Device.JSON_PROPERTY_PROFILE,
  Device.JSON_PROPERTY_APP,
  Device.JSON_PROPERTY_BLE,
  Device.JSON_PROPERTY_BLE_D2_D,
  Device.JSON_PROPERTY_DTH,
  Device.JSON_PROPERTY_LAN,
  Device.JSON_PROPERTY_ZIGBEE,
  Device.JSON_PROPERTY_ZWAVE,
  Device.JSON_PROPERTY_MATTER,
  Device.JSON_PROPERTY_HUB,
  Device.JSON_PROPERTY_EDGE_CHILD,
  Device.JSON_PROPERTY_IR,
  Device.JSON_PROPERTY_IR_OCF,
  Device.JSON_PROPERTY_OCF,
  Device.JSON_PROPERTY_VIPER,
  Device.JSON_PROPERTY_GROUP,
  Device.JSON_PROPERTY_VIRTUAL,
  Device.JSON_PROPERTY_MQTT,
  Device.JSON_PROPERTY_TYPE,
  Device.JSON_PROPERTY_RESTRICTION_TIER,
  Device.JSON_PROPERTY_ALLOWED,
  Device.JSON_PROPERTY_INDOOR_MAP,
  Device.JSON_PROPERTY_EXECUTION_CONTEXT,
  Device.JSON_PROPERTY_RELATIONSHIPS
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class Device {
  public static final String JSON_PROPERTY_DEVICE_ID = "deviceId";
  @jakarta.annotation.Nonnull
  private String deviceId;

  public static final String JSON_PROPERTY_NAME = "name";
  @jakarta.annotation.Nullable
  private String name;

  public static final String JSON_PROPERTY_LABEL = "label";
  @jakarta.annotation.Nullable
  private String label;

  public static final String JSON_PROPERTY_MANUFACTURER_NAME = "manufacturerName";
  @jakarta.annotation.Nonnull
  private String manufacturerName;

  public static final String JSON_PROPERTY_PRESENTATION_ID = "presentationId";
  @jakarta.annotation.Nonnull
  private String presentationId;

  public static final String JSON_PROPERTY_DEVICE_MANUFACTURER_CODE = "deviceManufacturerCode";
  @jakarta.annotation.Nullable
  private String deviceManufacturerCode;

  public static final String JSON_PROPERTY_LOCATION_ID = "locationId";
  @jakarta.annotation.Nullable
  private String locationId;

  public static final String JSON_PROPERTY_OWNER_ID = "ownerId";
  @jakarta.annotation.Nullable
  private String ownerId;

  public static final String JSON_PROPERTY_ROOM_ID = "roomId";
  @jakarta.annotation.Nullable
  private String roomId;

  public static final String JSON_PROPERTY_DEVICE_TYPE_ID = "deviceTypeId";
  @jakarta.annotation.Nullable
  private String deviceTypeId;

  public static final String JSON_PROPERTY_DEVICE_TYPE_NAME = "deviceTypeName";
  @jakarta.annotation.Nullable
  private String deviceTypeName;

  public static final String JSON_PROPERTY_DEVICE_NETWORK_TYPE = "deviceNetworkType";
  @jakarta.annotation.Nullable
  private String deviceNetworkType;

  public static final String JSON_PROPERTY_PRODUCT_ID = "productId";
  @jakarta.annotation.Nullable
  private String productId;

  public static final String JSON_PROPERTY_BRAND_ID = "brandId";
  @jakarta.annotation.Nullable
  private String brandId;

  public static final String JSON_PROPERTY_COMPONENTS = "components";
  @jakarta.annotation.Nullable
  private List<DeviceComponent> components = new ArrayList<>();

  public static final String JSON_PROPERTY_CREATE_TIME = "createTime";
  @jakarta.annotation.Nullable
  private String createTime;

  public static final String JSON_PROPERTY_HEALTH_STATE = "healthState";
  @jakarta.annotation.Nullable
  private IdLessHealthState healthState;

  public static final String JSON_PROPERTY_PARENT_DEVICE_ID = "parentDeviceId";
  @jakarta.annotation.Nullable
  private String parentDeviceId;

  public static final String JSON_PROPERTY_CHILD_DEVICES = "childDevices";
  @jakarta.annotation.Nullable
  private List<Device> childDevices = new ArrayList<>();

  public static final String JSON_PROPERTY_PROFILE = "profile";
  @jakarta.annotation.Nullable
  private DeviceProfileReference profile;

  public static final String JSON_PROPERTY_APP = "app";
  @jakarta.annotation.Nullable
  private AppDeviceDetails app;

  public static final String JSON_PROPERTY_BLE = "ble";
  @jakarta.annotation.Nullable
  private Object ble;

  public static final String JSON_PROPERTY_BLE_D2_D = "bleD2D";
  @jakarta.annotation.Nullable
  private BleD2DDeviceDetails bleD2D;

  public static final String JSON_PROPERTY_DTH = "dth";
  @jakarta.annotation.Nullable
  private DthDeviceDetails dth;

  public static final String JSON_PROPERTY_LAN = "lan";
  @jakarta.annotation.Nullable
  private LanDeviceDetails lan;

  public static final String JSON_PROPERTY_ZIGBEE = "zigbee";
  @jakarta.annotation.Nullable
  private ZigbeeDeviceDetails zigbee;

  public static final String JSON_PROPERTY_ZWAVE = "zwave";
  @jakarta.annotation.Nullable
  private ZwaveDeviceDetails zwave;

  public static final String JSON_PROPERTY_MATTER = "matter";
  @jakarta.annotation.Nullable
  private MatterDeviceDetails matter;

  public static final String JSON_PROPERTY_HUB = "hub";
  @jakarta.annotation.Nullable
  private HubDeviceDetails hub;

  public static final String JSON_PROPERTY_EDGE_CHILD = "edgeChild";
  @jakarta.annotation.Nullable
  private EdgeChildDeviceDetails edgeChild;

  public static final String JSON_PROPERTY_IR = "ir";
  @jakarta.annotation.Nullable
  private IrDeviceDetails ir;

  public static final String JSON_PROPERTY_IR_OCF = "irOcf";
  @jakarta.annotation.Nullable
  private IrDeviceDetails irOcf;

  public static final String JSON_PROPERTY_OCF = "ocf";
  @jakarta.annotation.Nullable
  private OcfDeviceDetails ocf;

  public static final String JSON_PROPERTY_VIPER = "viper";
  @jakarta.annotation.Nullable
  private ViperDeviceDetails viper;

  public static final String JSON_PROPERTY_GROUP = "group";
  @jakarta.annotation.Nullable
  private GroupDeviceDetails group;

  public static final String JSON_PROPERTY_VIRTUAL = "virtual";
  @jakarta.annotation.Nullable
  private VirtualDeviceDetails virtual;

  public static final String JSON_PROPERTY_MQTT = "mqtt";
  @jakarta.annotation.Nullable
  private MqttDeviceDetails mqtt;

  public static final String JSON_PROPERTY_TYPE = "type";
  @jakarta.annotation.Nonnull
  private DeviceIntegrationType type = DeviceIntegrationType.DTH;

  public static final String JSON_PROPERTY_RESTRICTION_TIER = "restrictionTier";
  @jakarta.annotation.Nonnull
  private Integer restrictionTier;

  public static final String JSON_PROPERTY_ALLOWED = "allowed";
  @jakarta.annotation.Nullable
  private Set<String> allowed = new LinkedHashSet<>();

  public static final String JSON_PROPERTY_INDOOR_MAP = "indoorMap";
  @jakarta.annotation.Nullable
  private IndoorMap indoorMap;

  public static final String JSON_PROPERTY_EXECUTION_CONTEXT = "executionContext";
  @jakarta.annotation.Nullable
  private ExecutionContext executionContext = ExecutionContext.CLOUD;

  public static final String JSON_PROPERTY_RELATIONSHIPS = "relationships";
  @jakarta.annotation.Nullable
  private List<DeviceRelationship> relationships = new ArrayList<>();

  public Device() { 
  }

  public Device deviceId(@jakarta.annotation.Nonnull String deviceId) {
    this.deviceId = deviceId;
    return this;
  }

  /**
   * The identifier for the device instance.
   * @return deviceId
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DEVICE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDeviceId() {
    return deviceId;
  }


  @JsonProperty(value = JSON_PROPERTY_DEVICE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDeviceId(@jakarta.annotation.Nonnull String deviceId) {
    this.deviceId = deviceId;
  }


  public Device name(@jakarta.annotation.Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * The name that the device integration (Device Handler or SmartApp) defines for the device.
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setName(@jakarta.annotation.Nullable String name) {
    this.name = name;
  }


  public Device label(@jakarta.annotation.Nullable String label) {
    this.label = label;
    return this;
  }

  /**
   * The name that a user chooses for the device. This defaults to the same value as name.
   * @return label
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LABEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLabel() {
    return label;
  }


  @JsonProperty(value = JSON_PROPERTY_LABEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLabel(@jakarta.annotation.Nullable String label) {
    this.label = label;
  }


  public Device manufacturerName(@jakarta.annotation.Nonnull String manufacturerName) {
    this.manufacturerName = manufacturerName;
    return this;
  }

  /**
   * The device manufacturer name.
   * @return manufacturerName
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_MANUFACTURER_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getManufacturerName() {
    return manufacturerName;
  }


  @JsonProperty(value = JSON_PROPERTY_MANUFACTURER_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setManufacturerName(@jakarta.annotation.Nonnull String manufacturerName) {
    this.manufacturerName = manufacturerName;
  }


  public Device presentationId(@jakarta.annotation.Nonnull String presentationId) {
    this.presentationId = presentationId;
    return this;
  }

  /**
   * A non-unique id that is used to help drive UI information.
   * @return presentationId
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_PRESENTATION_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPresentationId() {
    return presentationId;
  }


  @JsonProperty(value = JSON_PROPERTY_PRESENTATION_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPresentationId(@jakarta.annotation.Nonnull String presentationId) {
    this.presentationId = presentationId;
  }


  public Device deviceManufacturerCode(@jakarta.annotation.Nullable String deviceManufacturerCode) {
    this.deviceManufacturerCode = deviceManufacturerCode;
    return this;
  }

  /**
   * The device manufacturer code.
   * @return deviceManufacturerCode
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DEVICE_MANUFACTURER_CODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDeviceManufacturerCode() {
    return deviceManufacturerCode;
  }


  @JsonProperty(value = JSON_PROPERTY_DEVICE_MANUFACTURER_CODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDeviceManufacturerCode(@jakarta.annotation.Nullable String deviceManufacturerCode) {
    this.deviceManufacturerCode = deviceManufacturerCode;
  }


  public Device locationId(@jakarta.annotation.Nullable String locationId) {
    this.locationId = locationId;
    return this;
  }

  /**
   * The ID of the location with which the device is associated.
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


  public Device ownerId(@jakarta.annotation.Nullable String ownerId) {
    this.ownerId = ownerId;
    return this;
  }

  /**
   * The identifier for the owner of the device instance.
   * @return ownerId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_OWNER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getOwnerId() {
    return ownerId;
  }


  @JsonProperty(value = JSON_PROPERTY_OWNER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setOwnerId(@jakarta.annotation.Nullable String ownerId) {
    this.ownerId = ownerId;
  }


  public Device roomId(@jakarta.annotation.Nullable String roomId) {
    this.roomId = roomId;
    return this;
  }

  /**
   * The ID of the room with which the device is associated. If the device is not associated with any room, this field will be null.
   * @return roomId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ROOM_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRoomId() {
    return roomId;
  }


  @JsonProperty(value = JSON_PROPERTY_ROOM_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRoomId(@jakarta.annotation.Nullable String roomId) {
    this.roomId = roomId;
  }


  public Device deviceTypeId(@jakarta.annotation.Nullable String deviceTypeId) {
    this.deviceTypeId = deviceTypeId;
    return this;
  }

  /**
   * Deprecated please look under \&quot;dth\&quot;.
   * @return deviceTypeId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DEVICE_TYPE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDeviceTypeId() {
    return deviceTypeId;
  }


  @JsonProperty(value = JSON_PROPERTY_DEVICE_TYPE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDeviceTypeId(@jakarta.annotation.Nullable String deviceTypeId) {
    this.deviceTypeId = deviceTypeId;
  }


  public Device deviceTypeName(@jakarta.annotation.Nullable String deviceTypeName) {
    this.deviceTypeName = deviceTypeName;
    return this;
  }

  /**
   * Deprecated please look under \&quot;dth\&quot;.
   * @return deviceTypeName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DEVICE_TYPE_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDeviceTypeName() {
    return deviceTypeName;
  }


  @JsonProperty(value = JSON_PROPERTY_DEVICE_TYPE_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDeviceTypeName(@jakarta.annotation.Nullable String deviceTypeName) {
    this.deviceTypeName = deviceTypeName;
  }


  public Device deviceNetworkType(@jakarta.annotation.Nullable String deviceNetworkType) {
    this.deviceNetworkType = deviceNetworkType;
    return this;
  }

  /**
   * Deprecated please look under \&quot;dth\&quot;.
   * @return deviceNetworkType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DEVICE_NETWORK_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDeviceNetworkType() {
    return deviceNetworkType;
  }


  @JsonProperty(value = JSON_PROPERTY_DEVICE_NETWORK_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDeviceNetworkType(@jakarta.annotation.Nullable String deviceNetworkType) {
    this.deviceNetworkType = deviceNetworkType;
  }


  public Device productId(@jakarta.annotation.Nullable String productId) {
    this.productId = productId;
    return this;
  }

  /**
   * The device&#39;s product ID. If the device is not associated with any product, this field will be null.
   * @return productId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRODUCT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getProductId() {
    return productId;
  }


  @JsonProperty(value = JSON_PROPERTY_PRODUCT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProductId(@jakarta.annotation.Nullable String productId) {
    this.productId = productId;
  }


  public Device brandId(@jakarta.annotation.Nullable String brandId) {
    this.brandId = brandId;
    return this;
  }

  /**
   * The device&#39;s brand ID. If the device is not associated with any brand, this field will be null.
   * @return brandId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_BRAND_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getBrandId() {
    return brandId;
  }


  @JsonProperty(value = JSON_PROPERTY_BRAND_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setBrandId(@jakarta.annotation.Nullable String brandId) {
    this.brandId = brandId;
  }


  public Device components(@jakarta.annotation.Nullable List<DeviceComponent> components) {
    this.components = components;
    return this;
  }

  public Device addComponentsItem(DeviceComponent componentsItem) {
    if (this.components == null) {
      this.components = new ArrayList<>();
    }
    this.components.add(componentsItem);
    return this;
  }

  /**
   * The IDs of all components on the device.
   * @return components
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_COMPONENTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<DeviceComponent> getComponents() {
    return components;
  }


  @JsonProperty(value = JSON_PROPERTY_COMPONENTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setComponents(@jakarta.annotation.Nullable List<DeviceComponent> components) {
    this.components = components;
  }


  public Device createTime(@jakarta.annotation.Nullable String createTime) {
    this.createTime = createTime;
    return this;
  }

  /**
   * The time when the device was created at.
   * @return createTime
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CREATE_TIME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCreateTime() {
    return createTime;
  }


  @JsonProperty(value = JSON_PROPERTY_CREATE_TIME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCreateTime(@jakarta.annotation.Nullable String createTime) {
    this.createTime = createTime;
  }


  public Device healthState(@jakarta.annotation.Nullable IdLessHealthState healthState) {
    this.healthState = healthState;
    return this;
  }

  /**
   * Get healthState
   * @return healthState
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HEALTH_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IdLessHealthState getHealthState() {
    return healthState;
  }


  @JsonProperty(value = JSON_PROPERTY_HEALTH_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHealthState(@jakarta.annotation.Nullable IdLessHealthState healthState) {
    this.healthState = healthState;
  }


  public Device parentDeviceId(@jakarta.annotation.Nullable String parentDeviceId) {
    this.parentDeviceId = parentDeviceId;
    return this;
  }

  /**
   * The id of the Parent device.
   * @return parentDeviceId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PARENT_DEVICE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getParentDeviceId() {
    return parentDeviceId;
  }


  @JsonProperty(value = JSON_PROPERTY_PARENT_DEVICE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setParentDeviceId(@jakarta.annotation.Nullable String parentDeviceId) {
    this.parentDeviceId = parentDeviceId;
  }


  public Device childDevices(@jakarta.annotation.Nullable List<Device> childDevices) {
    this.childDevices = childDevices;
    return this;
  }

  public Device addChildDevicesItem(Device childDevicesItem) {
    if (this.childDevices == null) {
      this.childDevices = new ArrayList<>();
    }
    this.childDevices.add(childDevicesItem);
    return this;
  }

  /**
   * Device details for all child devices of the device.
   * @return childDevices
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CHILD_DEVICES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Device> getChildDevices() {
    return childDevices;
  }


  @JsonProperty(value = JSON_PROPERTY_CHILD_DEVICES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setChildDevices(@jakarta.annotation.Nullable List<Device> childDevices) {
    this.childDevices = childDevices;
  }


  public Device profile(@jakarta.annotation.Nullable DeviceProfileReference profile) {
    this.profile = profile;
    return this;
  }

  /**
   * Get profile
   * @return profile
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PROFILE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public DeviceProfileReference getProfile() {
    return profile;
  }


  @JsonProperty(value = JSON_PROPERTY_PROFILE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProfile(@jakarta.annotation.Nullable DeviceProfileReference profile) {
    this.profile = profile;
  }


  public Device app(@jakarta.annotation.Nullable AppDeviceDetails app) {
    this.app = app;
    return this;
  }

  /**
   * Get app
   * @return app
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_APP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AppDeviceDetails getApp() {
    return app;
  }


  @JsonProperty(value = JSON_PROPERTY_APP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setApp(@jakarta.annotation.Nullable AppDeviceDetails app) {
    this.app = app;
  }


  public Device ble(@jakarta.annotation.Nullable Object ble) {
    this.ble = ble;
    return this;
  }

  /**
   * Get ble
   * @return ble
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_BLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Object getBle() {
    return ble;
  }


  @JsonProperty(value = JSON_PROPERTY_BLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setBle(@jakarta.annotation.Nullable Object ble) {
    this.ble = ble;
  }


  public Device bleD2D(@jakarta.annotation.Nullable BleD2DDeviceDetails bleD2D) {
    this.bleD2D = bleD2D;
    return this;
  }

  /**
   * Get bleD2D
   * @return bleD2D
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_BLE_D2_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public BleD2DDeviceDetails getBleD2D() {
    return bleD2D;
  }


  @JsonProperty(value = JSON_PROPERTY_BLE_D2_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setBleD2D(@jakarta.annotation.Nullable BleD2DDeviceDetails bleD2D) {
    this.bleD2D = bleD2D;
  }


  public Device dth(@jakarta.annotation.Nullable DthDeviceDetails dth) {
    this.dth = dth;
    return this;
  }

  /**
   * Get dth
   * @return dth
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DTH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public DthDeviceDetails getDth() {
    return dth;
  }


  @JsonProperty(value = JSON_PROPERTY_DTH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDth(@jakarta.annotation.Nullable DthDeviceDetails dth) {
    this.dth = dth;
  }


  public Device lan(@jakarta.annotation.Nullable LanDeviceDetails lan) {
    this.lan = lan;
    return this;
  }

  /**
   * Get lan
   * @return lan
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LAN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LanDeviceDetails getLan() {
    return lan;
  }


  @JsonProperty(value = JSON_PROPERTY_LAN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLan(@jakarta.annotation.Nullable LanDeviceDetails lan) {
    this.lan = lan;
  }


  public Device zigbee(@jakarta.annotation.Nullable ZigbeeDeviceDetails zigbee) {
    this.zigbee = zigbee;
    return this;
  }

  /**
   * Get zigbee
   * @return zigbee
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ZigbeeDeviceDetails getZigbee() {
    return zigbee;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbee(@jakarta.annotation.Nullable ZigbeeDeviceDetails zigbee) {
    this.zigbee = zigbee;
  }


  public Device zwave(@jakarta.annotation.Nullable ZwaveDeviceDetails zwave) {
    this.zwave = zwave;
    return this;
  }

  /**
   * Get zwave
   * @return zwave
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ZwaveDeviceDetails getZwave() {
    return zwave;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwave(@jakarta.annotation.Nullable ZwaveDeviceDetails zwave) {
    this.zwave = zwave;
  }


  public Device matter(@jakarta.annotation.Nullable MatterDeviceDetails matter) {
    this.matter = matter;
    return this;
  }

  /**
   * Get matter
   * @return matter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MATTER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MatterDeviceDetails getMatter() {
    return matter;
  }


  @JsonProperty(value = JSON_PROPERTY_MATTER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMatter(@jakarta.annotation.Nullable MatterDeviceDetails matter) {
    this.matter = matter;
  }


  public Device hub(@jakarta.annotation.Nullable HubDeviceDetails hub) {
    this.hub = hub;
    return this;
  }

  /**
   * Get hub
   * @return hub
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HUB, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public HubDeviceDetails getHub() {
    return hub;
  }


  @JsonProperty(value = JSON_PROPERTY_HUB, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHub(@jakarta.annotation.Nullable HubDeviceDetails hub) {
    this.hub = hub;
  }


  public Device edgeChild(@jakarta.annotation.Nullable EdgeChildDeviceDetails edgeChild) {
    this.edgeChild = edgeChild;
    return this;
  }

  /**
   * Get edgeChild
   * @return edgeChild
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_EDGE_CHILD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public EdgeChildDeviceDetails getEdgeChild() {
    return edgeChild;
  }


  @JsonProperty(value = JSON_PROPERTY_EDGE_CHILD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEdgeChild(@jakarta.annotation.Nullable EdgeChildDeviceDetails edgeChild) {
    this.edgeChild = edgeChild;
  }


  public Device ir(@jakarta.annotation.Nullable IrDeviceDetails ir) {
    this.ir = ir;
    return this;
  }

  /**
   * Get ir
   * @return ir
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_IR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IrDeviceDetails getIr() {
    return ir;
  }


  @JsonProperty(value = JSON_PROPERTY_IR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIr(@jakarta.annotation.Nullable IrDeviceDetails ir) {
    this.ir = ir;
  }


  public Device irOcf(@jakarta.annotation.Nullable IrDeviceDetails irOcf) {
    this.irOcf = irOcf;
    return this;
  }

  /**
   * Get irOcf
   * @return irOcf
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_IR_OCF, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IrDeviceDetails getIrOcf() {
    return irOcf;
  }


  @JsonProperty(value = JSON_PROPERTY_IR_OCF, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIrOcf(@jakarta.annotation.Nullable IrDeviceDetails irOcf) {
    this.irOcf = irOcf;
  }


  public Device ocf(@jakarta.annotation.Nullable OcfDeviceDetails ocf) {
    this.ocf = ocf;
    return this;
  }

  /**
   * Get ocf
   * @return ocf
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_OCF, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OcfDeviceDetails getOcf() {
    return ocf;
  }


  @JsonProperty(value = JSON_PROPERTY_OCF, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setOcf(@jakarta.annotation.Nullable OcfDeviceDetails ocf) {
    this.ocf = ocf;
  }


  public Device viper(@jakarta.annotation.Nullable ViperDeviceDetails viper) {
    this.viper = viper;
    return this;
  }

  /**
   * Get viper
   * @return viper
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VIPER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ViperDeviceDetails getViper() {
    return viper;
  }


  @JsonProperty(value = JSON_PROPERTY_VIPER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setViper(@jakarta.annotation.Nullable ViperDeviceDetails viper) {
    this.viper = viper;
  }


  public Device group(@jakarta.annotation.Nullable GroupDeviceDetails group) {
    this.group = group;
    return this;
  }

  /**
   * Get group
   * @return group
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_GROUP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GroupDeviceDetails getGroup() {
    return group;
  }


  @JsonProperty(value = JSON_PROPERTY_GROUP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setGroup(@jakarta.annotation.Nullable GroupDeviceDetails group) {
    this.group = group;
  }


  public Device virtual(@jakarta.annotation.Nullable VirtualDeviceDetails virtual) {
    this.virtual = virtual;
    return this;
  }

  /**
   * Get virtual
   * @return virtual
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VIRTUAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public VirtualDeviceDetails getVirtual() {
    return virtual;
  }


  @JsonProperty(value = JSON_PROPERTY_VIRTUAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVirtual(@jakarta.annotation.Nullable VirtualDeviceDetails virtual) {
    this.virtual = virtual;
  }


  public Device mqtt(@jakarta.annotation.Nullable MqttDeviceDetails mqtt) {
    this.mqtt = mqtt;
    return this;
  }

  /**
   * Get mqtt
   * @return mqtt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MQTT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MqttDeviceDetails getMqtt() {
    return mqtt;
  }


  @JsonProperty(value = JSON_PROPERTY_MQTT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMqtt(@jakarta.annotation.Nullable MqttDeviceDetails mqtt) {
    this.mqtt = mqtt;
  }


  public Device type(@jakarta.annotation.Nonnull DeviceIntegrationType type) {
    this.type = type;
    return this;
  }

  /**
   * Get type
   * @return type
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeviceIntegrationType getType() {
    return type;
  }


  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setType(@jakarta.annotation.Nonnull DeviceIntegrationType type) {
    this.type = type;
  }


  public Device restrictionTier(@jakarta.annotation.Nonnull Integer restrictionTier) {
    this.restrictionTier = restrictionTier;
    return this;
  }

  /**
   * Restriction tier of the device, if any.
   * @return restrictionTier
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RESTRICTION_TIER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Integer getRestrictionTier() {
    return restrictionTier;
  }


  @JsonProperty(value = JSON_PROPERTY_RESTRICTION_TIER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRestrictionTier(@jakarta.annotation.Nonnull Integer restrictionTier) {
    this.restrictionTier = restrictionTier;
  }


  public Device allowed(@jakarta.annotation.Nullable Set<String> allowed) {
    this.allowed = allowed;
    return this;
  }

  public Device addAllowedItem(String allowedItem) {
    if (this.allowed == null) {
      this.allowed = new LinkedHashSet<>();
    }
    this.allowed.add(allowedItem);
    return this;
  }

  /**
   * List of client-facing action identifiers that are currently permitted for the user. If the value of this property is not null, then any action not included in the list value of the property is currently prohibited for the user. If the value of this property is null (or absent), then no permission-related information is being provided.   &lt;ul&gt;   &lt;li&gt; w:devices - the user can change device details   &lt;li&gt; w:devices:locationId - the user can move the device from a location   &lt;li&gt; w:devices:roomId - the user can move or remove the device from a room   &lt;li&gt; x:devices - the user can execute commands on the device   &lt;li&gt; d:devices - the user can uninstall the device   &lt;/ul&gt; 
   * @return allowed
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ALLOWED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Set<String> getAllowed() {
    return allowed;
  }


  @JsonDeserialize(as = LinkedHashSet.class)
  @JsonProperty(value = JSON_PROPERTY_ALLOWED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAllowed(@jakarta.annotation.Nullable Set<String> allowed) {
    this.allowed = allowed;
  }


  public Device indoorMap(@jakarta.annotation.Nullable IndoorMap indoorMap) {
    this.indoorMap = indoorMap;
    return this;
  }

  /**
   * Get indoorMap
   * @return indoorMap
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_INDOOR_MAP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IndoorMap getIndoorMap() {
    return indoorMap;
  }


  @JsonProperty(value = JSON_PROPERTY_INDOOR_MAP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIndoorMap(@jakarta.annotation.Nullable IndoorMap indoorMap) {
    this.indoorMap = indoorMap;
  }


  public Device executionContext(@jakarta.annotation.Nullable ExecutionContext executionContext) {
    this.executionContext = executionContext;
    return this;
  }

  /**
   * Get executionContext
   * @return executionContext
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_EXECUTION_CONTEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ExecutionContext getExecutionContext() {
    return executionContext;
  }


  @JsonProperty(value = JSON_PROPERTY_EXECUTION_CONTEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setExecutionContext(@jakarta.annotation.Nullable ExecutionContext executionContext) {
    this.executionContext = executionContext;
  }


  public Device relationships(@jakarta.annotation.Nullable List<DeviceRelationship> relationships) {
    this.relationships = relationships;
    return this;
  }

  public Device addRelationshipsItem(DeviceRelationship relationshipsItem) {
    if (this.relationships == null) {
      this.relationships = new ArrayList<>();
    }
    this.relationships.add(relationshipsItem);
    return this;
  }

  /**
   * Set of relationships to other devices. These devices behave in a coordinated fashion as described by the properties of the relationship. 
   * @return relationships
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_RELATIONSHIPS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<DeviceRelationship> getRelationships() {
    return relationships;
  }


  @JsonProperty(value = JSON_PROPERTY_RELATIONSHIPS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRelationships(@jakarta.annotation.Nullable List<DeviceRelationship> relationships) {
    this.relationships = relationships;
  }


  /**
   * Return true if this Device object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Device device = (Device) o;
    return Objects.equals(this.deviceId, device.deviceId) &&
        Objects.equals(this.name, device.name) &&
        Objects.equals(this.label, device.label) &&
        Objects.equals(this.manufacturerName, device.manufacturerName) &&
        Objects.equals(this.presentationId, device.presentationId) &&
        Objects.equals(this.deviceManufacturerCode, device.deviceManufacturerCode) &&
        Objects.equals(this.locationId, device.locationId) &&
        Objects.equals(this.ownerId, device.ownerId) &&
        Objects.equals(this.roomId, device.roomId) &&
        Objects.equals(this.deviceTypeId, device.deviceTypeId) &&
        Objects.equals(this.deviceTypeName, device.deviceTypeName) &&
        Objects.equals(this.deviceNetworkType, device.deviceNetworkType) &&
        Objects.equals(this.productId, device.productId) &&
        Objects.equals(this.brandId, device.brandId) &&
        Objects.equals(this.components, device.components) &&
        Objects.equals(this.createTime, device.createTime) &&
        Objects.equals(this.healthState, device.healthState) &&
        Objects.equals(this.parentDeviceId, device.parentDeviceId) &&
        Objects.equals(this.childDevices, device.childDevices) &&
        Objects.equals(this.profile, device.profile) &&
        Objects.equals(this.app, device.app) &&
        Objects.equals(this.ble, device.ble) &&
        Objects.equals(this.bleD2D, device.bleD2D) &&
        Objects.equals(this.dth, device.dth) &&
        Objects.equals(this.lan, device.lan) &&
        Objects.equals(this.zigbee, device.zigbee) &&
        Objects.equals(this.zwave, device.zwave) &&
        Objects.equals(this.matter, device.matter) &&
        Objects.equals(this.hub, device.hub) &&
        Objects.equals(this.edgeChild, device.edgeChild) &&
        Objects.equals(this.ir, device.ir) &&
        Objects.equals(this.irOcf, device.irOcf) &&
        Objects.equals(this.ocf, device.ocf) &&
        Objects.equals(this.viper, device.viper) &&
        Objects.equals(this.group, device.group) &&
        Objects.equals(this.virtual, device.virtual) &&
        Objects.equals(this.mqtt, device.mqtt) &&
        Objects.equals(this.type, device.type) &&
        Objects.equals(this.restrictionTier, device.restrictionTier) &&
        Objects.equals(this.allowed, device.allowed) &&
        Objects.equals(this.indoorMap, device.indoorMap) &&
        Objects.equals(this.executionContext, device.executionContext) &&
        Objects.equals(this.relationships, device.relationships);
  }

  @Override
  public int hashCode() {
    return Objects.hash(deviceId, name, label, manufacturerName, presentationId, deviceManufacturerCode, locationId, ownerId, roomId, deviceTypeId, deviceTypeName, deviceNetworkType, productId, brandId, components, createTime, healthState, parentDeviceId, childDevices, profile, app, ble, bleD2D, dth, lan, zigbee, zwave, matter, hub, edgeChild, ir, irOcf, ocf, viper, group, virtual, mqtt, type, restrictionTier, allowed, indoorMap, executionContext, relationships);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Device {\n");
    sb.append("    deviceId: ").append(toIndentedString(deviceId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
    sb.append("    manufacturerName: ").append(toIndentedString(manufacturerName)).append("\n");
    sb.append("    presentationId: ").append(toIndentedString(presentationId)).append("\n");
    sb.append("    deviceManufacturerCode: ").append(toIndentedString(deviceManufacturerCode)).append("\n");
    sb.append("    locationId: ").append(toIndentedString(locationId)).append("\n");
    sb.append("    ownerId: ").append(toIndentedString(ownerId)).append("\n");
    sb.append("    roomId: ").append(toIndentedString(roomId)).append("\n");
    sb.append("    deviceTypeId: ").append(toIndentedString(deviceTypeId)).append("\n");
    sb.append("    deviceTypeName: ").append(toIndentedString(deviceTypeName)).append("\n");
    sb.append("    deviceNetworkType: ").append(toIndentedString(deviceNetworkType)).append("\n");
    sb.append("    productId: ").append(toIndentedString(productId)).append("\n");
    sb.append("    brandId: ").append(toIndentedString(brandId)).append("\n");
    sb.append("    components: ").append(toIndentedString(components)).append("\n");
    sb.append("    createTime: ").append(toIndentedString(createTime)).append("\n");
    sb.append("    healthState: ").append(toIndentedString(healthState)).append("\n");
    sb.append("    parentDeviceId: ").append(toIndentedString(parentDeviceId)).append("\n");
    sb.append("    childDevices: ").append(toIndentedString(childDevices)).append("\n");
    sb.append("    profile: ").append(toIndentedString(profile)).append("\n");
    sb.append("    app: ").append(toIndentedString(app)).append("\n");
    sb.append("    ble: ").append(toIndentedString(ble)).append("\n");
    sb.append("    bleD2D: ").append(toIndentedString(bleD2D)).append("\n");
    sb.append("    dth: ").append(toIndentedString(dth)).append("\n");
    sb.append("    lan: ").append(toIndentedString(lan)).append("\n");
    sb.append("    zigbee: ").append(toIndentedString(zigbee)).append("\n");
    sb.append("    zwave: ").append(toIndentedString(zwave)).append("\n");
    sb.append("    matter: ").append(toIndentedString(matter)).append("\n");
    sb.append("    hub: ").append(toIndentedString(hub)).append("\n");
    sb.append("    edgeChild: ").append(toIndentedString(edgeChild)).append("\n");
    sb.append("    ir: ").append(toIndentedString(ir)).append("\n");
    sb.append("    irOcf: ").append(toIndentedString(irOcf)).append("\n");
    sb.append("    ocf: ").append(toIndentedString(ocf)).append("\n");
    sb.append("    viper: ").append(toIndentedString(viper)).append("\n");
    sb.append("    group: ").append(toIndentedString(group)).append("\n");
    sb.append("    virtual: ").append(toIndentedString(virtual)).append("\n");
    sb.append("    mqtt: ").append(toIndentedString(mqtt)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    restrictionTier: ").append(toIndentedString(restrictionTier)).append("\n");
    sb.append("    allowed: ").append(toIndentedString(allowed)).append("\n");
    sb.append("    indoorMap: ").append(toIndentedString(indoorMap)).append("\n");
    sb.append("    executionContext: ").append(toIndentedString(executionContext)).append("\n");
    sb.append("    relationships: ").append(toIndentedString(relationships)).append("\n");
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

