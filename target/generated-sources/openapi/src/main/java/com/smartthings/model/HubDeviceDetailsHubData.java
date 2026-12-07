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
import com.smartthings.model.AvailabilityCharacteristic;
import com.smartthings.model.EdgeDriverSupportedEndpointApps;
import com.smartthings.model.HubDeviceDetailsHubDataHub2hubSupportMatrix;
import com.smartthings.model.MatterCommissionerSupport;
import com.smartthings.model.RepeaterReachabilityCharacteristic;
import com.smartthings.model.ZigbeeOta;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * HubDeviceDetailsHubData
 */
@JsonPropertyOrder({
  HubDeviceDetailsHubData.JSON_PROPERTY_SERIAL_NUMBER,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_STATIC_DSK,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_S2,
  HubDeviceDetailsHubData.JSON_PROPERTY_HARDWARE_TYPE,
  HubDeviceDetailsHubData.JSON_PROPERTY_HARDWARE_ID,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_FIRMWARE,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE3,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_OTA,
  HubDeviceDetailsHubData.JSON_PROPERTY_OTA_ENABLE,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_UNSECURE_REJOIN,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_REQUIRES_EXTERNAL_HARDWARE,
  HubDeviceDetailsHubData.JSON_PROPERTY_THREAD_REQUIRES_EXTERNAL_HARDWARE,
  HubDeviceDetailsHubData.JSON_PROPERTY_FAILOVER_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_PRIMARY_SUPPORT_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_SECONDARY_SUPPORT_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_THREAD_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_LAN_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_MATTER_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_LOCAL_VIRTUAL_DEVICE_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_CHILD_DEVICE_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_EDGE_DRIVERS_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_HUB_REPLACE_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_HUB_LOCAL_API_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_HUB_LOCAL_API_JWK_OFFLINE_RETENTION_SECONDS,
  HubDeviceDetailsHubData.JSON_PROPERTY_EDGE_DRIVER_SUPPORTED_ENDPOINT_APPS,
  HubDeviceDetailsHubData.JSON_PROPERTY_REPEATER_REACHABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_MANUAL_FIRMWARE_UPDATE_SUPPORTED,
  HubDeviceDetailsHubData.JSON_PROPERTY_MATTER_RENDEZVOUS_HEDGE_SUPPORTED,
  HubDeviceDetailsHubData.JSON_PROPERTY_MATTER_COMMISSIONER_SUPPORT,
  HubDeviceDetailsHubData.JSON_PROPERTY_MATTER_SOFTWARE_COMPONENT_VERSION,
  HubDeviceDetailsHubData.JSON_PROPERTY_MATTER_DEVICE_DIAGNOSTICS_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_DEVICE_DIAGNOSTICS_AVAILABILITY,
  HubDeviceDetailsHubData.JSON_PROPERTY_HEDGE_TLS_CERTIFICATE,
  HubDeviceDetailsHubData.JSON_PROPERTY_HUB2HUB_SUPPORT_MATRIX,
  HubDeviceDetailsHubData.JSON_PROPERTY_PRIMARY_HUB_DEVICE_ID,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_CHANNEL,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_PAN_ID,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_EUI,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_NODE_I_D,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_NODE_I_D,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_HOME_I_D,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_SUC_I_D,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_VERSION,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_REGION,
  HubDeviceDetailsHubData.JSON_PROPERTY_MAC_ADDRESS,
  HubDeviceDetailsHubData.JSON_PROPERTY_LOCAL_I_P,
  HubDeviceDetailsHubData.JSON_PROPERTY_WIFI_SSID,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_RADIO_FUNCTIONAL,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_RADIO_FUNCTIONAL,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_RADIO_ENABLED,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_RADIO_ENABLED,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZIGBEE_RADIO_DETECTED,
  HubDeviceDetailsHubData.JSON_PROPERTY_ZWAVE_RADIO_DETECTED,
  HubDeviceDetailsHubData.JSON_PROPERTY_ENROLLMENT_CHANNEL
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class HubDeviceDetailsHubData {
  public static final String JSON_PROPERTY_SERIAL_NUMBER = "serialNumber";
  @jakarta.annotation.Nullable
  private String serialNumber;

  public static final String JSON_PROPERTY_ZWAVE_STATIC_DSK = "zwaveStaticDsk";
  @jakarta.annotation.Nullable
  private String zwaveStaticDsk;

  public static final String JSON_PROPERTY_ZWAVE_S2 = "zwaveS2";
  @jakarta.annotation.Nonnull
  private Boolean zwaveS2;

  public static final String JSON_PROPERTY_HARDWARE_TYPE = "hardwareType";
  @jakarta.annotation.Nonnull
  private String hardwareType;

  public static final String JSON_PROPERTY_HARDWARE_ID = "hardwareId";
  @jakarta.annotation.Nullable
  private String hardwareId;

  public static final String JSON_PROPERTY_ZIGBEE_FIRMWARE = "zigbeeFirmware";
  @jakarta.annotation.Nullable
  private String zigbeeFirmware;

  public static final String JSON_PROPERTY_ZIGBEE3 = "zigbee3";
  @jakarta.annotation.Nonnull
  private Boolean zigbee3;

  public static final String JSON_PROPERTY_ZIGBEE_OTA = "zigbeeOta";
  @jakarta.annotation.Nullable
  private ZigbeeOta zigbeeOta = ZigbeeOta.DISABLED;

  public static final String JSON_PROPERTY_OTA_ENABLE = "otaEnable";
  @jakarta.annotation.Nullable
  private String otaEnable;

  public static final String JSON_PROPERTY_ZIGBEE_UNSECURE_REJOIN = "zigbeeUnsecureRejoin";
  @jakarta.annotation.Nonnull
  private Boolean zigbeeUnsecureRejoin;

  public static final String JSON_PROPERTY_ZIGBEE_REQUIRES_EXTERNAL_HARDWARE = "zigbeeRequiresExternalHardware";
  @jakarta.annotation.Nullable
  private Boolean zigbeeRequiresExternalHardware;

  public static final String JSON_PROPERTY_THREAD_REQUIRES_EXTERNAL_HARDWARE = "threadRequiresExternalHardware";
  @jakarta.annotation.Nullable
  private Boolean threadRequiresExternalHardware;

  public static final String JSON_PROPERTY_FAILOVER_AVAILABILITY = "failoverAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic failoverAvailability;

  public static final String JSON_PROPERTY_PRIMARY_SUPPORT_AVAILABILITY = "primarySupportAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic primarySupportAvailability;

  public static final String JSON_PROPERTY_SECONDARY_SUPPORT_AVAILABILITY = "secondarySupportAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic secondarySupportAvailability;

  public static final String JSON_PROPERTY_ZIGBEE_AVAILABILITY = "zigbeeAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic zigbeeAvailability;

  public static final String JSON_PROPERTY_ZWAVE_AVAILABILITY = "zwaveAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic zwaveAvailability;

  public static final String JSON_PROPERTY_THREAD_AVAILABILITY = "threadAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic threadAvailability;

  public static final String JSON_PROPERTY_LAN_AVAILABILITY = "lanAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic lanAvailability;

  public static final String JSON_PROPERTY_MATTER_AVAILABILITY = "matterAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic matterAvailability;

  public static final String JSON_PROPERTY_LOCAL_VIRTUAL_DEVICE_AVAILABILITY = "localVirtualDeviceAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic localVirtualDeviceAvailability;

  public static final String JSON_PROPERTY_CHILD_DEVICE_AVAILABILITY = "childDeviceAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic childDeviceAvailability;

  public static final String JSON_PROPERTY_EDGE_DRIVERS_AVAILABILITY = "edgeDriversAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic edgeDriversAvailability;

  public static final String JSON_PROPERTY_HUB_REPLACE_AVAILABILITY = "hubReplaceAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic hubReplaceAvailability;

  public static final String JSON_PROPERTY_HUB_LOCAL_API_AVAILABILITY = "hubLocalApiAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic hubLocalApiAvailability;

  public static final String JSON_PROPERTY_HUB_LOCAL_API_JWK_OFFLINE_RETENTION_SECONDS = "hubLocalApiJwkOfflineRetentionSeconds";
  @jakarta.annotation.Nullable
  private Integer hubLocalApiJwkOfflineRetentionSeconds;

  public static final String JSON_PROPERTY_EDGE_DRIVER_SUPPORTED_ENDPOINT_APPS = "edgeDriverSupportedEndpointApps";
  @jakarta.annotation.Nullable
  private EdgeDriverSupportedEndpointApps edgeDriverSupportedEndpointApps;

  public static final String JSON_PROPERTY_REPEATER_REACHABILITY = "repeaterReachability";
  @jakarta.annotation.Nullable
  private RepeaterReachabilityCharacteristic repeaterReachability;

  public static final String JSON_PROPERTY_ZIGBEE_MANUAL_FIRMWARE_UPDATE_SUPPORTED = "zigbeeManualFirmwareUpdateSupported";
  @jakarta.annotation.Nullable
  private Boolean zigbeeManualFirmwareUpdateSupported;

  public static final String JSON_PROPERTY_MATTER_RENDEZVOUS_HEDGE_SUPPORTED = "matterRendezvousHedgeSupported";
  @jakarta.annotation.Nullable
  private Boolean matterRendezvousHedgeSupported;

  public static final String JSON_PROPERTY_MATTER_COMMISSIONER_SUPPORT = "matterCommissionerSupport";
  @jakarta.annotation.Nullable
  private MatterCommissionerSupport matterCommissionerSupport;

  public static final String JSON_PROPERTY_MATTER_SOFTWARE_COMPONENT_VERSION = "matterSoftwareComponentVersion";
  @jakarta.annotation.Nullable
  private String matterSoftwareComponentVersion;

  public static final String JSON_PROPERTY_MATTER_DEVICE_DIAGNOSTICS_AVAILABILITY = "matterDeviceDiagnosticsAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic matterDeviceDiagnosticsAvailability;

  public static final String JSON_PROPERTY_ZIGBEE_DEVICE_DIAGNOSTICS_AVAILABILITY = "zigbeeDeviceDiagnosticsAvailability";
  @jakarta.annotation.Nullable
  private AvailabilityCharacteristic zigbeeDeviceDiagnosticsAvailability;

  public static final String JSON_PROPERTY_HEDGE_TLS_CERTIFICATE = "hedgeTlsCertificate";
  @jakarta.annotation.Nullable
  private String hedgeTlsCertificate;

  public static final String JSON_PROPERTY_HUB2HUB_SUPPORT_MATRIX = "hub2hubSupportMatrix";
  @jakarta.annotation.Nullable
  private HubDeviceDetailsHubDataHub2hubSupportMatrix hub2hubSupportMatrix;

  public static final String JSON_PROPERTY_PRIMARY_HUB_DEVICE_ID = "primaryHubDeviceId";
  @jakarta.annotation.Nullable
  private String primaryHubDeviceId;

  public static final String JSON_PROPERTY_ZIGBEE_CHANNEL = "zigbeeChannel";
  @jakarta.annotation.Nullable
  private String zigbeeChannel;

  public static final String JSON_PROPERTY_ZIGBEE_PAN_ID = "zigbeePanId";
  @jakarta.annotation.Nullable
  private String zigbeePanId;

  public static final String JSON_PROPERTY_ZIGBEE_EUI = "zigbeeEui";
  @jakarta.annotation.Nullable
  private String zigbeeEui;

  public static final String JSON_PROPERTY_ZIGBEE_NODE_I_D = "zigbeeNodeID";
  @jakarta.annotation.Nullable
  private String zigbeeNodeID;

  public static final String JSON_PROPERTY_ZWAVE_NODE_I_D = "zwaveNodeID";
  @jakarta.annotation.Nullable
  private String zwaveNodeID;

  public static final String JSON_PROPERTY_ZWAVE_HOME_I_D = "zwaveHomeID";
  @jakarta.annotation.Nullable
  private String zwaveHomeID;

  public static final String JSON_PROPERTY_ZWAVE_SUC_I_D = "zwaveSucID";
  @jakarta.annotation.Nullable
  private String zwaveSucID;

  public static final String JSON_PROPERTY_ZWAVE_VERSION = "zwaveVersion";
  @jakarta.annotation.Nullable
  private String zwaveVersion;

  public static final String JSON_PROPERTY_ZWAVE_REGION = "zwaveRegion";
  @jakarta.annotation.Nullable
  private String zwaveRegion;

  public static final String JSON_PROPERTY_MAC_ADDRESS = "macAddress";
  @jakarta.annotation.Nullable
  private String macAddress;

  public static final String JSON_PROPERTY_LOCAL_I_P = "localIP";
  @jakarta.annotation.Nullable
  private String localIP;

  public static final String JSON_PROPERTY_WIFI_SSID = "wifiSsid";
  @jakarta.annotation.Nullable
  private String wifiSsid;

  public static final String JSON_PROPERTY_ZIGBEE_RADIO_FUNCTIONAL = "zigbeeRadioFunctional";
  @jakarta.annotation.Nullable
  private Boolean zigbeeRadioFunctional;

  public static final String JSON_PROPERTY_ZWAVE_RADIO_FUNCTIONAL = "zwaveRadioFunctional";
  @jakarta.annotation.Nullable
  private Boolean zwaveRadioFunctional;

  public static final String JSON_PROPERTY_ZIGBEE_RADIO_ENABLED = "zigbeeRadioEnabled";
  @jakarta.annotation.Nullable
  private Boolean zigbeeRadioEnabled;

  public static final String JSON_PROPERTY_ZWAVE_RADIO_ENABLED = "zwaveRadioEnabled";
  @jakarta.annotation.Nullable
  private Boolean zwaveRadioEnabled;

  public static final String JSON_PROPERTY_ZIGBEE_RADIO_DETECTED = "zigbeeRadioDetected";
  @jakarta.annotation.Nullable
  private Boolean zigbeeRadioDetected;

  public static final String JSON_PROPERTY_ZWAVE_RADIO_DETECTED = "zwaveRadioDetected";
  @jakarta.annotation.Nullable
  private Boolean zwaveRadioDetected;

  /**
   * Enrollment channel.
   */
  public enum EnrollmentChannelEnum {
    PUBLIC(String.valueOf("PUBLIC")),
    
    BETA(String.valueOf("BETA"));

    private String value;

    EnrollmentChannelEnum(String value) {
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
    public static EnrollmentChannelEnum fromValue(String value) {
      for (EnrollmentChannelEnum b : EnrollmentChannelEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  public static final String JSON_PROPERTY_ENROLLMENT_CHANNEL = "enrollmentChannel";
  @jakarta.annotation.Nullable
  private EnrollmentChannelEnum enrollmentChannel;

  public HubDeviceDetailsHubData() { 
  }

  public HubDeviceDetailsHubData serialNumber(@jakarta.annotation.Nullable String serialNumber) {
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


  public HubDeviceDetailsHubData zwaveStaticDsk(@jakarta.annotation.Nullable String zwaveStaticDsk) {
    this.zwaveStaticDsk = zwaveStaticDsk;
    return this;
  }

  /**
   * Zwave static DSK for the hub.
   * @return zwaveStaticDsk
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_STATIC_DSK, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZwaveStaticDsk() {
    return zwaveStaticDsk;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_STATIC_DSK, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveStaticDsk(@jakarta.annotation.Nullable String zwaveStaticDsk) {
    this.zwaveStaticDsk = zwaveStaticDsk;
  }


  public HubDeviceDetailsHubData zwaveS2(@jakarta.annotation.Nonnull Boolean zwaveS2) {
    this.zwaveS2 = zwaveS2;
    return this;
  }

  /**
   * Whether zwaveS2 is enabled for this hub.
   * @return zwaveS2
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_S2, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getZwaveS2() {
    return zwaveS2;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_S2, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setZwaveS2(@jakarta.annotation.Nonnull Boolean zwaveS2) {
    this.zwaveS2 = zwaveS2;
  }


  public HubDeviceDetailsHubData hardwareType(@jakarta.annotation.Nonnull String hardwareType) {
    this.hardwareType = hardwareType;
    return this;
  }

  /**
   * The hardwareType for this hub
   * @return hardwareType
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_HARDWARE_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getHardwareType() {
    return hardwareType;
  }


  @JsonProperty(value = JSON_PROPERTY_HARDWARE_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setHardwareType(@jakarta.annotation.Nonnull String hardwareType) {
    this.hardwareType = hardwareType;
  }


  public HubDeviceDetailsHubData hardwareId(@jakarta.annotation.Nullable String hardwareId) {
    this.hardwareId = hardwareId;
    return this;
  }

  /**
   * The hub&#39;s hardware ID
   * @return hardwareId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HARDWARE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getHardwareId() {
    return hardwareId;
  }


  @JsonProperty(value = JSON_PROPERTY_HARDWARE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHardwareId(@jakarta.annotation.Nullable String hardwareId) {
    this.hardwareId = hardwareId;
  }


  public HubDeviceDetailsHubData zigbeeFirmware(@jakarta.annotation.Nullable String zigbeeFirmware) {
    this.zigbeeFirmware = zigbeeFirmware;
    return this;
  }

  /**
   * The Zigbee firmware version for this hub
   * @return zigbeeFirmware
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_FIRMWARE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZigbeeFirmware() {
    return zigbeeFirmware;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_FIRMWARE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeFirmware(@jakarta.annotation.Nullable String zigbeeFirmware) {
    this.zigbeeFirmware = zigbeeFirmware;
  }


  public HubDeviceDetailsHubData zigbee3(@jakarta.annotation.Nonnull Boolean zigbee3) {
    this.zigbee3 = zigbee3;
    return this;
  }

  /**
   * Whether the hub supports zigbee3
   * @return zigbee3
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE3, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getZigbee3() {
    return zigbee3;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE3, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setZigbee3(@jakarta.annotation.Nonnull Boolean zigbee3) {
    this.zigbee3 = zigbee3;
  }


  public HubDeviceDetailsHubData zigbeeOta(@jakarta.annotation.Nullable ZigbeeOta zigbeeOta) {
    this.zigbeeOta = zigbeeOta;
    return this;
  }

  /**
   * Get zigbeeOta
   * @return zigbeeOta
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_OTA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ZigbeeOta getZigbeeOta() {
    return zigbeeOta;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_OTA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeOta(@jakarta.annotation.Nullable ZigbeeOta zigbeeOta) {
    this.zigbeeOta = zigbeeOta;
  }


  public HubDeviceDetailsHubData otaEnable(@jakarta.annotation.Nullable String otaEnable) {
    this.otaEnable = otaEnable;
    return this;
  }

  /**
   * Indicates if Zigbee OTA is enabled.
   * @return otaEnable
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_OTA_ENABLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getOtaEnable() {
    return otaEnable;
  }


  @JsonProperty(value = JSON_PROPERTY_OTA_ENABLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setOtaEnable(@jakarta.annotation.Nullable String otaEnable) {
    this.otaEnable = otaEnable;
  }


  public HubDeviceDetailsHubData zigbeeUnsecureRejoin(@jakarta.annotation.Nonnull Boolean zigbeeUnsecureRejoin) {
    this.zigbeeUnsecureRejoin = zigbeeUnsecureRejoin;
    return this;
  }

  /**
   * Whether the hub allows zigbee unsecure rejoin
   * @return zigbeeUnsecureRejoin
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_UNSECURE_REJOIN, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getZigbeeUnsecureRejoin() {
    return zigbeeUnsecureRejoin;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_UNSECURE_REJOIN, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setZigbeeUnsecureRejoin(@jakarta.annotation.Nonnull Boolean zigbeeUnsecureRejoin) {
    this.zigbeeUnsecureRejoin = zigbeeUnsecureRejoin;
  }


  public HubDeviceDetailsHubData zigbeeRequiresExternalHardware(@jakarta.annotation.Nullable Boolean zigbeeRequiresExternalHardware) {
    this.zigbeeRequiresExternalHardware = zigbeeRequiresExternalHardware;
    return this;
  }

  /**
   * Whether the hub requires external hardware to support zigbee devices
   * @return zigbeeRequiresExternalHardware
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_REQUIRES_EXTERNAL_HARDWARE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getZigbeeRequiresExternalHardware() {
    return zigbeeRequiresExternalHardware;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_REQUIRES_EXTERNAL_HARDWARE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeRequiresExternalHardware(@jakarta.annotation.Nullable Boolean zigbeeRequiresExternalHardware) {
    this.zigbeeRequiresExternalHardware = zigbeeRequiresExternalHardware;
  }


  public HubDeviceDetailsHubData threadRequiresExternalHardware(@jakarta.annotation.Nullable Boolean threadRequiresExternalHardware) {
    this.threadRequiresExternalHardware = threadRequiresExternalHardware;
    return this;
  }

  /**
   * Whether the hub requires external hardware to support thread devices
   * @return threadRequiresExternalHardware
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_THREAD_REQUIRES_EXTERNAL_HARDWARE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getThreadRequiresExternalHardware() {
    return threadRequiresExternalHardware;
  }


  @JsonProperty(value = JSON_PROPERTY_THREAD_REQUIRES_EXTERNAL_HARDWARE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setThreadRequiresExternalHardware(@jakarta.annotation.Nullable Boolean threadRequiresExternalHardware) {
    this.threadRequiresExternalHardware = threadRequiresExternalHardware;
  }


  public HubDeviceDetailsHubData failoverAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic failoverAvailability) {
    this.failoverAvailability = failoverAvailability;
    return this;
  }

  /**
   * Get failoverAvailability
   * @return failoverAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_FAILOVER_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getFailoverAvailability() {
    return failoverAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_FAILOVER_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFailoverAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic failoverAvailability) {
    this.failoverAvailability = failoverAvailability;
  }


  public HubDeviceDetailsHubData primarySupportAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic primarySupportAvailability) {
    this.primarySupportAvailability = primarySupportAvailability;
    return this;
  }

  /**
   * Get primarySupportAvailability
   * @return primarySupportAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRIMARY_SUPPORT_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getPrimarySupportAvailability() {
    return primarySupportAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_PRIMARY_SUPPORT_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrimarySupportAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic primarySupportAvailability) {
    this.primarySupportAvailability = primarySupportAvailability;
  }


  public HubDeviceDetailsHubData secondarySupportAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic secondarySupportAvailability) {
    this.secondarySupportAvailability = secondarySupportAvailability;
    return this;
  }

  /**
   * Get secondarySupportAvailability
   * @return secondarySupportAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SECONDARY_SUPPORT_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getSecondarySupportAvailability() {
    return secondarySupportAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_SECONDARY_SUPPORT_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSecondarySupportAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic secondarySupportAvailability) {
    this.secondarySupportAvailability = secondarySupportAvailability;
  }


  public HubDeviceDetailsHubData zigbeeAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic zigbeeAvailability) {
    this.zigbeeAvailability = zigbeeAvailability;
    return this;
  }

  /**
   * Get zigbeeAvailability
   * @return zigbeeAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getZigbeeAvailability() {
    return zigbeeAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic zigbeeAvailability) {
    this.zigbeeAvailability = zigbeeAvailability;
  }


  public HubDeviceDetailsHubData zwaveAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic zwaveAvailability) {
    this.zwaveAvailability = zwaveAvailability;
    return this;
  }

  /**
   * Get zwaveAvailability
   * @return zwaveAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getZwaveAvailability() {
    return zwaveAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic zwaveAvailability) {
    this.zwaveAvailability = zwaveAvailability;
  }


  public HubDeviceDetailsHubData threadAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic threadAvailability) {
    this.threadAvailability = threadAvailability;
    return this;
  }

  /**
   * Get threadAvailability
   * @return threadAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_THREAD_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getThreadAvailability() {
    return threadAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_THREAD_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setThreadAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic threadAvailability) {
    this.threadAvailability = threadAvailability;
  }


  public HubDeviceDetailsHubData lanAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic lanAvailability) {
    this.lanAvailability = lanAvailability;
    return this;
  }

  /**
   * Get lanAvailability
   * @return lanAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LAN_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getLanAvailability() {
    return lanAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_LAN_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLanAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic lanAvailability) {
    this.lanAvailability = lanAvailability;
  }


  public HubDeviceDetailsHubData matterAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic matterAvailability) {
    this.matterAvailability = matterAvailability;
    return this;
  }

  /**
   * Get matterAvailability
   * @return matterAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MATTER_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getMatterAvailability() {
    return matterAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_MATTER_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMatterAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic matterAvailability) {
    this.matterAvailability = matterAvailability;
  }


  public HubDeviceDetailsHubData localVirtualDeviceAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic localVirtualDeviceAvailability) {
    this.localVirtualDeviceAvailability = localVirtualDeviceAvailability;
    return this;
  }

  /**
   * Get localVirtualDeviceAvailability
   * @return localVirtualDeviceAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LOCAL_VIRTUAL_DEVICE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getLocalVirtualDeviceAvailability() {
    return localVirtualDeviceAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_LOCAL_VIRTUAL_DEVICE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLocalVirtualDeviceAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic localVirtualDeviceAvailability) {
    this.localVirtualDeviceAvailability = localVirtualDeviceAvailability;
  }


  public HubDeviceDetailsHubData childDeviceAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic childDeviceAvailability) {
    this.childDeviceAvailability = childDeviceAvailability;
    return this;
  }

  /**
   * Get childDeviceAvailability
   * @return childDeviceAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CHILD_DEVICE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getChildDeviceAvailability() {
    return childDeviceAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_CHILD_DEVICE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setChildDeviceAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic childDeviceAvailability) {
    this.childDeviceAvailability = childDeviceAvailability;
  }


  public HubDeviceDetailsHubData edgeDriversAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic edgeDriversAvailability) {
    this.edgeDriversAvailability = edgeDriversAvailability;
    return this;
  }

  /**
   * Get edgeDriversAvailability
   * @return edgeDriversAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_EDGE_DRIVERS_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getEdgeDriversAvailability() {
    return edgeDriversAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_EDGE_DRIVERS_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEdgeDriversAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic edgeDriversAvailability) {
    this.edgeDriversAvailability = edgeDriversAvailability;
  }


  public HubDeviceDetailsHubData hubReplaceAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic hubReplaceAvailability) {
    this.hubReplaceAvailability = hubReplaceAvailability;
    return this;
  }

  /**
   * Get hubReplaceAvailability
   * @return hubReplaceAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HUB_REPLACE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getHubReplaceAvailability() {
    return hubReplaceAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_HUB_REPLACE_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHubReplaceAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic hubReplaceAvailability) {
    this.hubReplaceAvailability = hubReplaceAvailability;
  }


  public HubDeviceDetailsHubData hubLocalApiAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic hubLocalApiAvailability) {
    this.hubLocalApiAvailability = hubLocalApiAvailability;
    return this;
  }

  /**
   * Get hubLocalApiAvailability
   * @return hubLocalApiAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HUB_LOCAL_API_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getHubLocalApiAvailability() {
    return hubLocalApiAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_HUB_LOCAL_API_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHubLocalApiAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic hubLocalApiAvailability) {
    this.hubLocalApiAvailability = hubLocalApiAvailability;
  }


  public HubDeviceDetailsHubData hubLocalApiJwkOfflineRetentionSeconds(@jakarta.annotation.Nullable Integer hubLocalApiJwkOfflineRetentionSeconds) {
    this.hubLocalApiJwkOfflineRetentionSeconds = hubLocalApiJwkOfflineRetentionSeconds;
    return this;
  }

  /**
   * Target minimum duration, in seconds, that a previously-fetched cloud-issued JWK should remain acceptable for Hub local API JWT verification while the Hub is offline. The Hub refreshes JWKs ahead of expiry to aim for this much offline runway under normal operation. Not a guarantee — if the Hub has never successfully fetched a JWK (e.g. it goes offline immediately after registration, or during a cloud incident), offline JWT verification may be unavailable entirely.
   * @return hubLocalApiJwkOfflineRetentionSeconds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HUB_LOCAL_API_JWK_OFFLINE_RETENTION_SECONDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getHubLocalApiJwkOfflineRetentionSeconds() {
    return hubLocalApiJwkOfflineRetentionSeconds;
  }


  @JsonProperty(value = JSON_PROPERTY_HUB_LOCAL_API_JWK_OFFLINE_RETENTION_SECONDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHubLocalApiJwkOfflineRetentionSeconds(@jakarta.annotation.Nullable Integer hubLocalApiJwkOfflineRetentionSeconds) {
    this.hubLocalApiJwkOfflineRetentionSeconds = hubLocalApiJwkOfflineRetentionSeconds;
  }


  public HubDeviceDetailsHubData edgeDriverSupportedEndpointApps(@jakarta.annotation.Nullable EdgeDriverSupportedEndpointApps edgeDriverSupportedEndpointApps) {
    this.edgeDriverSupportedEndpointApps = edgeDriverSupportedEndpointApps;
    return this;
  }

  /**
   * Get edgeDriverSupportedEndpointApps
   * @return edgeDriverSupportedEndpointApps
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_EDGE_DRIVER_SUPPORTED_ENDPOINT_APPS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public EdgeDriverSupportedEndpointApps getEdgeDriverSupportedEndpointApps() {
    return edgeDriverSupportedEndpointApps;
  }


  @JsonProperty(value = JSON_PROPERTY_EDGE_DRIVER_SUPPORTED_ENDPOINT_APPS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEdgeDriverSupportedEndpointApps(@jakarta.annotation.Nullable EdgeDriverSupportedEndpointApps edgeDriverSupportedEndpointApps) {
    this.edgeDriverSupportedEndpointApps = edgeDriverSupportedEndpointApps;
  }


  public HubDeviceDetailsHubData repeaterReachability(@jakarta.annotation.Nullable RepeaterReachabilityCharacteristic repeaterReachability) {
    this.repeaterReachability = repeaterReachability;
    return this;
  }

  /**
   * Get repeaterReachability
   * @return repeaterReachability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_REPEATER_REACHABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RepeaterReachabilityCharacteristic getRepeaterReachability() {
    return repeaterReachability;
  }


  @JsonProperty(value = JSON_PROPERTY_REPEATER_REACHABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRepeaterReachability(@jakarta.annotation.Nullable RepeaterReachabilityCharacteristic repeaterReachability) {
    this.repeaterReachability = repeaterReachability;
  }


  public HubDeviceDetailsHubData zigbeeManualFirmwareUpdateSupported(@jakarta.annotation.Nullable Boolean zigbeeManualFirmwareUpdateSupported) {
    this.zigbeeManualFirmwareUpdateSupported = zigbeeManualFirmwareUpdateSupported;
    return this;
  }

  /**
   * True if the hub supports manual firmware updates of Zigbee devices when automatic updates are disabled.
   * @return zigbeeManualFirmwareUpdateSupported
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_MANUAL_FIRMWARE_UPDATE_SUPPORTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getZigbeeManualFirmwareUpdateSupported() {
    return zigbeeManualFirmwareUpdateSupported;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_MANUAL_FIRMWARE_UPDATE_SUPPORTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeManualFirmwareUpdateSupported(@jakarta.annotation.Nullable Boolean zigbeeManualFirmwareUpdateSupported) {
    this.zigbeeManualFirmwareUpdateSupported = zigbeeManualFirmwareUpdateSupported;
  }


  public HubDeviceDetailsHubData matterRendezvousHedgeSupported(@jakarta.annotation.Nullable Boolean matterRendezvousHedgeSupported) {
    this.matterRendezvousHedgeSupported = matterRendezvousHedgeSupported;
    return this;
  }

  /**
   * Value indicating support of matter rendezvous request over hedge on the hub
   * @return matterRendezvousHedgeSupported
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MATTER_RENDEZVOUS_HEDGE_SUPPORTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getMatterRendezvousHedgeSupported() {
    return matterRendezvousHedgeSupported;
  }


  @JsonProperty(value = JSON_PROPERTY_MATTER_RENDEZVOUS_HEDGE_SUPPORTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMatterRendezvousHedgeSupported(@jakarta.annotation.Nullable Boolean matterRendezvousHedgeSupported) {
    this.matterRendezvousHedgeSupported = matterRendezvousHedgeSupported;
  }


  public HubDeviceDetailsHubData matterCommissionerSupport(@jakarta.annotation.Nullable MatterCommissionerSupport matterCommissionerSupport) {
    this.matterCommissionerSupport = matterCommissionerSupport;
    return this;
  }

  /**
   * Get matterCommissionerSupport
   * @return matterCommissionerSupport
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MATTER_COMMISSIONER_SUPPORT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MatterCommissionerSupport getMatterCommissionerSupport() {
    return matterCommissionerSupport;
  }


  @JsonProperty(value = JSON_PROPERTY_MATTER_COMMISSIONER_SUPPORT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMatterCommissionerSupport(@jakarta.annotation.Nullable MatterCommissionerSupport matterCommissionerSupport) {
    this.matterCommissionerSupport = matterCommissionerSupport;
  }


  public HubDeviceDetailsHubData matterSoftwareComponentVersion(@jakarta.annotation.Nullable String matterSoftwareComponentVersion) {
    this.matterSoftwareComponentVersion = matterSoftwareComponentVersion;
    return this;
  }

  /**
   * The Matter software component version based on SDK version
   * @return matterSoftwareComponentVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MATTER_SOFTWARE_COMPONENT_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMatterSoftwareComponentVersion() {
    return matterSoftwareComponentVersion;
  }


  @JsonProperty(value = JSON_PROPERTY_MATTER_SOFTWARE_COMPONENT_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMatterSoftwareComponentVersion(@jakarta.annotation.Nullable String matterSoftwareComponentVersion) {
    this.matterSoftwareComponentVersion = matterSoftwareComponentVersion;
  }


  public HubDeviceDetailsHubData matterDeviceDiagnosticsAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic matterDeviceDiagnosticsAvailability) {
    this.matterDeviceDiagnosticsAvailability = matterDeviceDiagnosticsAvailability;
    return this;
  }

  /**
   * Get matterDeviceDiagnosticsAvailability
   * @return matterDeviceDiagnosticsAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MATTER_DEVICE_DIAGNOSTICS_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getMatterDeviceDiagnosticsAvailability() {
    return matterDeviceDiagnosticsAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_MATTER_DEVICE_DIAGNOSTICS_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMatterDeviceDiagnosticsAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic matterDeviceDiagnosticsAvailability) {
    this.matterDeviceDiagnosticsAvailability = matterDeviceDiagnosticsAvailability;
  }


  public HubDeviceDetailsHubData zigbeeDeviceDiagnosticsAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic zigbeeDeviceDiagnosticsAvailability) {
    this.zigbeeDeviceDiagnosticsAvailability = zigbeeDeviceDiagnosticsAvailability;
    return this;
  }

  /**
   * Get zigbeeDeviceDiagnosticsAvailability
   * @return zigbeeDeviceDiagnosticsAvailability
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_DEVICE_DIAGNOSTICS_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AvailabilityCharacteristic getZigbeeDeviceDiagnosticsAvailability() {
    return zigbeeDeviceDiagnosticsAvailability;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_DEVICE_DIAGNOSTICS_AVAILABILITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeDeviceDiagnosticsAvailability(@jakarta.annotation.Nullable AvailabilityCharacteristic zigbeeDeviceDiagnosticsAvailability) {
    this.zigbeeDeviceDiagnosticsAvailability = zigbeeDeviceDiagnosticsAvailability;
  }


  public HubDeviceDetailsHubData hedgeTlsCertificate(@jakarta.annotation.Nullable String hedgeTlsCertificate) {
    this.hedgeTlsCertificate = hedgeTlsCertificate;
    return this;
  }

  /**
   * A hub&#39;s self-signed certificate used for TLS connections on hedge endpoints with clients and other hubs
   * @return hedgeTlsCertificate
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HEDGE_TLS_CERTIFICATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getHedgeTlsCertificate() {
    return hedgeTlsCertificate;
  }


  @JsonProperty(value = JSON_PROPERTY_HEDGE_TLS_CERTIFICATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHedgeTlsCertificate(@jakarta.annotation.Nullable String hedgeTlsCertificate) {
    this.hedgeTlsCertificate = hedgeTlsCertificate;
  }


  public HubDeviceDetailsHubData hub2hubSupportMatrix(@jakarta.annotation.Nullable HubDeviceDetailsHubDataHub2hubSupportMatrix hub2hubSupportMatrix) {
    this.hub2hubSupportMatrix = hub2hubSupportMatrix;
    return this;
  }

  /**
   * Get hub2hubSupportMatrix
   * @return hub2hubSupportMatrix
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HUB2HUB_SUPPORT_MATRIX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public HubDeviceDetailsHubDataHub2hubSupportMatrix getHub2hubSupportMatrix() {
    return hub2hubSupportMatrix;
  }


  @JsonProperty(value = JSON_PROPERTY_HUB2HUB_SUPPORT_MATRIX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHub2hubSupportMatrix(@jakarta.annotation.Nullable HubDeviceDetailsHubDataHub2hubSupportMatrix hub2hubSupportMatrix) {
    this.hub2hubSupportMatrix = hub2hubSupportMatrix;
  }


  public HubDeviceDetailsHubData primaryHubDeviceId(@jakarta.annotation.Nullable String primaryHubDeviceId) {
    this.primaryHubDeviceId = primaryHubDeviceId;
    return this;
  }

  /**
   * The primary hub device id for this hub. Null/Empty if hub is not a repeater.
   * @return primaryHubDeviceId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PRIMARY_HUB_DEVICE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPrimaryHubDeviceId() {
    return primaryHubDeviceId;
  }


  @JsonProperty(value = JSON_PROPERTY_PRIMARY_HUB_DEVICE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrimaryHubDeviceId(@jakarta.annotation.Nullable String primaryHubDeviceId) {
    this.primaryHubDeviceId = primaryHubDeviceId;
  }


  public HubDeviceDetailsHubData zigbeeChannel(@jakarta.annotation.Nullable String zigbeeChannel) {
    this.zigbeeChannel = zigbeeChannel;
    return this;
  }

  /**
   * The Zigbee channel of the hub.
   * @return zigbeeChannel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_CHANNEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZigbeeChannel() {
    return zigbeeChannel;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_CHANNEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeChannel(@jakarta.annotation.Nullable String zigbeeChannel) {
    this.zigbeeChannel = zigbeeChannel;
  }


  public HubDeviceDetailsHubData zigbeePanId(@jakarta.annotation.Nullable String zigbeePanId) {
    this.zigbeePanId = zigbeePanId;
    return this;
  }

  /**
   * The Personal Area Network (PAN) id of the zigbee network the hub is on.
   * @return zigbeePanId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_PAN_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZigbeePanId() {
    return zigbeePanId;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_PAN_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeePanId(@jakarta.annotation.Nullable String zigbeePanId) {
    this.zigbeePanId = zigbeePanId;
  }


  public HubDeviceDetailsHubData zigbeeEui(@jakarta.annotation.Nullable String zigbeeEui) {
    this.zigbeeEui = zigbeeEui;
    return this;
  }

  /**
   * The unique identifier for this manufactured hub.
   * @return zigbeeEui
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_EUI, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZigbeeEui() {
    return zigbeeEui;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_EUI, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeEui(@jakarta.annotation.Nullable String zigbeeEui) {
    this.zigbeeEui = zigbeeEui;
  }


  public HubDeviceDetailsHubData zigbeeNodeID(@jakarta.annotation.Nullable String zigbeeNodeID) {
    this.zigbeeNodeID = zigbeeNodeID;
    return this;
  }

  /**
   * The short address of a node in Zigbee network.
   * @return zigbeeNodeID
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_NODE_I_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZigbeeNodeID() {
    return zigbeeNodeID;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_NODE_I_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeNodeID(@jakarta.annotation.Nullable String zigbeeNodeID) {
    this.zigbeeNodeID = zigbeeNodeID;
  }


  public HubDeviceDetailsHubData zwaveNodeID(@jakarta.annotation.Nullable String zwaveNodeID) {
    this.zwaveNodeID = zwaveNodeID;
    return this;
  }

  /**
   * The address of a single node in the network
   * @return zwaveNodeID
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_NODE_I_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZwaveNodeID() {
    return zwaveNodeID;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_NODE_I_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveNodeID(@jakarta.annotation.Nullable String zwaveNodeID) {
    this.zwaveNodeID = zwaveNodeID;
  }


  public HubDeviceDetailsHubData zwaveHomeID(@jakarta.annotation.Nullable String zwaveHomeID) {
    this.zwaveHomeID = zwaveHomeID;
    return this;
  }

  /**
   * The common identification of all nodes belonging to one logical Z-Wave network
   * @return zwaveHomeID
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_HOME_I_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZwaveHomeID() {
    return zwaveHomeID;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_HOME_I_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveHomeID(@jakarta.annotation.Nullable String zwaveHomeID) {
    this.zwaveHomeID = zwaveHomeID;
  }


  public HubDeviceDetailsHubData zwaveSucID(@jakarta.annotation.Nullable String zwaveSucID) {
    this.zwaveSucID = zwaveSucID;
    return this;
  }

  /**
   * Get zwaveSucID
   * @return zwaveSucID
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_SUC_I_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZwaveSucID() {
    return zwaveSucID;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_SUC_I_D, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveSucID(@jakarta.annotation.Nullable String zwaveSucID) {
    this.zwaveSucID = zwaveSucID;
  }


  public HubDeviceDetailsHubData zwaveVersion(@jakarta.annotation.Nullable String zwaveVersion) {
    this.zwaveVersion = zwaveVersion;
    return this;
  }

  /**
   * Get zwaveVersion
   * @return zwaveVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZwaveVersion() {
    return zwaveVersion;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveVersion(@jakarta.annotation.Nullable String zwaveVersion) {
    this.zwaveVersion = zwaveVersion;
  }


  public HubDeviceDetailsHubData zwaveRegion(@jakarta.annotation.Nullable String zwaveRegion) {
    this.zwaveRegion = zwaveRegion;
    return this;
  }

  /**
   * The global region this zwave radio is operating in.
   * @return zwaveRegion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getZwaveRegion() {
    return zwaveRegion;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveRegion(@jakarta.annotation.Nullable String zwaveRegion) {
    this.zwaveRegion = zwaveRegion;
  }


  public HubDeviceDetailsHubData macAddress(@jakarta.annotation.Nullable String macAddress) {
    this.macAddress = macAddress;
    return this;
  }

  /**
   * MAC address of the hubs network interface.
   * @return macAddress
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MAC_ADDRESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMacAddress() {
    return macAddress;
  }


  @JsonProperty(value = JSON_PROPERTY_MAC_ADDRESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMacAddress(@jakarta.annotation.Nullable String macAddress) {
    this.macAddress = macAddress;
  }


  public HubDeviceDetailsHubData localIP(@jakarta.annotation.Nullable String localIP) {
    this.localIP = localIP;
    return this;
  }

  /**
   * IP address of the hub.
   * @return localIP
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LOCAL_I_P, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLocalIP() {
    return localIP;
  }


  @JsonProperty(value = JSON_PROPERTY_LOCAL_I_P, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLocalIP(@jakarta.annotation.Nullable String localIP) {
    this.localIP = localIP;
  }


  public HubDeviceDetailsHubData wifiSsid(@jakarta.annotation.Nullable String wifiSsid) {
    this.wifiSsid = wifiSsid;
    return this;
  }

  /**
   * WiFi SSID.
   * @return wifiSsid
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WIFI_SSID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getWifiSsid() {
    return wifiSsid;
  }


  @JsonProperty(value = JSON_PROPERTY_WIFI_SSID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWifiSsid(@jakarta.annotation.Nullable String wifiSsid) {
    this.wifiSsid = wifiSsid;
  }


  public HubDeviceDetailsHubData zigbeeRadioFunctional(@jakarta.annotation.Nullable Boolean zigbeeRadioFunctional) {
    this.zigbeeRadioFunctional = zigbeeRadioFunctional;
    return this;
  }

  /**
   * Whether the hub is zigbee radio functional.
   * @return zigbeeRadioFunctional
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_RADIO_FUNCTIONAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getZigbeeRadioFunctional() {
    return zigbeeRadioFunctional;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_RADIO_FUNCTIONAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeRadioFunctional(@jakarta.annotation.Nullable Boolean zigbeeRadioFunctional) {
    this.zigbeeRadioFunctional = zigbeeRadioFunctional;
  }


  public HubDeviceDetailsHubData zwaveRadioFunctional(@jakarta.annotation.Nullable Boolean zwaveRadioFunctional) {
    this.zwaveRadioFunctional = zwaveRadioFunctional;
    return this;
  }

  /**
   * Whether the hub is zwave radio functional.
   * @return zwaveRadioFunctional
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_RADIO_FUNCTIONAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getZwaveRadioFunctional() {
    return zwaveRadioFunctional;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_RADIO_FUNCTIONAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveRadioFunctional(@jakarta.annotation.Nullable Boolean zwaveRadioFunctional) {
    this.zwaveRadioFunctional = zwaveRadioFunctional;
  }


  public HubDeviceDetailsHubData zigbeeRadioEnabled(@jakarta.annotation.Nullable Boolean zigbeeRadioEnabled) {
    this.zigbeeRadioEnabled = zigbeeRadioEnabled;
    return this;
  }

  /**
   * Whether the hub is enabling zigbee radio.
   * @return zigbeeRadioEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_RADIO_ENABLED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getZigbeeRadioEnabled() {
    return zigbeeRadioEnabled;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_RADIO_ENABLED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeRadioEnabled(@jakarta.annotation.Nullable Boolean zigbeeRadioEnabled) {
    this.zigbeeRadioEnabled = zigbeeRadioEnabled;
  }


  public HubDeviceDetailsHubData zwaveRadioEnabled(@jakarta.annotation.Nullable Boolean zwaveRadioEnabled) {
    this.zwaveRadioEnabled = zwaveRadioEnabled;
    return this;
  }

  /**
   * Whether the hub is enabling zwave radio.
   * @return zwaveRadioEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_RADIO_ENABLED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getZwaveRadioEnabled() {
    return zwaveRadioEnabled;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_RADIO_ENABLED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveRadioEnabled(@jakarta.annotation.Nullable Boolean zwaveRadioEnabled) {
    this.zwaveRadioEnabled = zwaveRadioEnabled;
  }


  public HubDeviceDetailsHubData zigbeeRadioDetected(@jakarta.annotation.Nullable Boolean zigbeeRadioDetected) {
    this.zigbeeRadioDetected = zigbeeRadioDetected;
    return this;
  }

  /**
   * Whether the hub detected zigbee radio.
   * @return zigbeeRadioDetected
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_RADIO_DETECTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getZigbeeRadioDetected() {
    return zigbeeRadioDetected;
  }


  @JsonProperty(value = JSON_PROPERTY_ZIGBEE_RADIO_DETECTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZigbeeRadioDetected(@jakarta.annotation.Nullable Boolean zigbeeRadioDetected) {
    this.zigbeeRadioDetected = zigbeeRadioDetected;
  }


  public HubDeviceDetailsHubData zwaveRadioDetected(@jakarta.annotation.Nullable Boolean zwaveRadioDetected) {
    this.zwaveRadioDetected = zwaveRadioDetected;
    return this;
  }

  /**
   * Whether the hub detected zwave radio.
   * @return zwaveRadioDetected
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ZWAVE_RADIO_DETECTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getZwaveRadioDetected() {
    return zwaveRadioDetected;
  }


  @JsonProperty(value = JSON_PROPERTY_ZWAVE_RADIO_DETECTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setZwaveRadioDetected(@jakarta.annotation.Nullable Boolean zwaveRadioDetected) {
    this.zwaveRadioDetected = zwaveRadioDetected;
  }


  public HubDeviceDetailsHubData enrollmentChannel(@jakarta.annotation.Nullable EnrollmentChannelEnum enrollmentChannel) {
    this.enrollmentChannel = enrollmentChannel;
    return this;
  }

  /**
   * Enrollment channel.
   * @return enrollmentChannel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ENROLLMENT_CHANNEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public EnrollmentChannelEnum getEnrollmentChannel() {
    return enrollmentChannel;
  }


  @JsonProperty(value = JSON_PROPERTY_ENROLLMENT_CHANNEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEnrollmentChannel(@jakarta.annotation.Nullable EnrollmentChannelEnum enrollmentChannel) {
    this.enrollmentChannel = enrollmentChannel;
  }


  /**
   * Return true if this HubDeviceDetails_hubData object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HubDeviceDetailsHubData hubDeviceDetailsHubData = (HubDeviceDetailsHubData) o;
    return Objects.equals(this.serialNumber, hubDeviceDetailsHubData.serialNumber) &&
        Objects.equals(this.zwaveStaticDsk, hubDeviceDetailsHubData.zwaveStaticDsk) &&
        Objects.equals(this.zwaveS2, hubDeviceDetailsHubData.zwaveS2) &&
        Objects.equals(this.hardwareType, hubDeviceDetailsHubData.hardwareType) &&
        Objects.equals(this.hardwareId, hubDeviceDetailsHubData.hardwareId) &&
        Objects.equals(this.zigbeeFirmware, hubDeviceDetailsHubData.zigbeeFirmware) &&
        Objects.equals(this.zigbee3, hubDeviceDetailsHubData.zigbee3) &&
        Objects.equals(this.zigbeeOta, hubDeviceDetailsHubData.zigbeeOta) &&
        Objects.equals(this.otaEnable, hubDeviceDetailsHubData.otaEnable) &&
        Objects.equals(this.zigbeeUnsecureRejoin, hubDeviceDetailsHubData.zigbeeUnsecureRejoin) &&
        Objects.equals(this.zigbeeRequiresExternalHardware, hubDeviceDetailsHubData.zigbeeRequiresExternalHardware) &&
        Objects.equals(this.threadRequiresExternalHardware, hubDeviceDetailsHubData.threadRequiresExternalHardware) &&
        Objects.equals(this.failoverAvailability, hubDeviceDetailsHubData.failoverAvailability) &&
        Objects.equals(this.primarySupportAvailability, hubDeviceDetailsHubData.primarySupportAvailability) &&
        Objects.equals(this.secondarySupportAvailability, hubDeviceDetailsHubData.secondarySupportAvailability) &&
        Objects.equals(this.zigbeeAvailability, hubDeviceDetailsHubData.zigbeeAvailability) &&
        Objects.equals(this.zwaveAvailability, hubDeviceDetailsHubData.zwaveAvailability) &&
        Objects.equals(this.threadAvailability, hubDeviceDetailsHubData.threadAvailability) &&
        Objects.equals(this.lanAvailability, hubDeviceDetailsHubData.lanAvailability) &&
        Objects.equals(this.matterAvailability, hubDeviceDetailsHubData.matterAvailability) &&
        Objects.equals(this.localVirtualDeviceAvailability, hubDeviceDetailsHubData.localVirtualDeviceAvailability) &&
        Objects.equals(this.childDeviceAvailability, hubDeviceDetailsHubData.childDeviceAvailability) &&
        Objects.equals(this.edgeDriversAvailability, hubDeviceDetailsHubData.edgeDriversAvailability) &&
        Objects.equals(this.hubReplaceAvailability, hubDeviceDetailsHubData.hubReplaceAvailability) &&
        Objects.equals(this.hubLocalApiAvailability, hubDeviceDetailsHubData.hubLocalApiAvailability) &&
        Objects.equals(this.hubLocalApiJwkOfflineRetentionSeconds, hubDeviceDetailsHubData.hubLocalApiJwkOfflineRetentionSeconds) &&
        Objects.equals(this.edgeDriverSupportedEndpointApps, hubDeviceDetailsHubData.edgeDriverSupportedEndpointApps) &&
        Objects.equals(this.repeaterReachability, hubDeviceDetailsHubData.repeaterReachability) &&
        Objects.equals(this.zigbeeManualFirmwareUpdateSupported, hubDeviceDetailsHubData.zigbeeManualFirmwareUpdateSupported) &&
        Objects.equals(this.matterRendezvousHedgeSupported, hubDeviceDetailsHubData.matterRendezvousHedgeSupported) &&
        Objects.equals(this.matterCommissionerSupport, hubDeviceDetailsHubData.matterCommissionerSupport) &&
        Objects.equals(this.matterSoftwareComponentVersion, hubDeviceDetailsHubData.matterSoftwareComponentVersion) &&
        Objects.equals(this.matterDeviceDiagnosticsAvailability, hubDeviceDetailsHubData.matterDeviceDiagnosticsAvailability) &&
        Objects.equals(this.zigbeeDeviceDiagnosticsAvailability, hubDeviceDetailsHubData.zigbeeDeviceDiagnosticsAvailability) &&
        Objects.equals(this.hedgeTlsCertificate, hubDeviceDetailsHubData.hedgeTlsCertificate) &&
        Objects.equals(this.hub2hubSupportMatrix, hubDeviceDetailsHubData.hub2hubSupportMatrix) &&
        Objects.equals(this.primaryHubDeviceId, hubDeviceDetailsHubData.primaryHubDeviceId) &&
        Objects.equals(this.zigbeeChannel, hubDeviceDetailsHubData.zigbeeChannel) &&
        Objects.equals(this.zigbeePanId, hubDeviceDetailsHubData.zigbeePanId) &&
        Objects.equals(this.zigbeeEui, hubDeviceDetailsHubData.zigbeeEui) &&
        Objects.equals(this.zigbeeNodeID, hubDeviceDetailsHubData.zigbeeNodeID) &&
        Objects.equals(this.zwaveNodeID, hubDeviceDetailsHubData.zwaveNodeID) &&
        Objects.equals(this.zwaveHomeID, hubDeviceDetailsHubData.zwaveHomeID) &&
        Objects.equals(this.zwaveSucID, hubDeviceDetailsHubData.zwaveSucID) &&
        Objects.equals(this.zwaveVersion, hubDeviceDetailsHubData.zwaveVersion) &&
        Objects.equals(this.zwaveRegion, hubDeviceDetailsHubData.zwaveRegion) &&
        Objects.equals(this.macAddress, hubDeviceDetailsHubData.macAddress) &&
        Objects.equals(this.localIP, hubDeviceDetailsHubData.localIP) &&
        Objects.equals(this.wifiSsid, hubDeviceDetailsHubData.wifiSsid) &&
        Objects.equals(this.zigbeeRadioFunctional, hubDeviceDetailsHubData.zigbeeRadioFunctional) &&
        Objects.equals(this.zwaveRadioFunctional, hubDeviceDetailsHubData.zwaveRadioFunctional) &&
        Objects.equals(this.zigbeeRadioEnabled, hubDeviceDetailsHubData.zigbeeRadioEnabled) &&
        Objects.equals(this.zwaveRadioEnabled, hubDeviceDetailsHubData.zwaveRadioEnabled) &&
        Objects.equals(this.zigbeeRadioDetected, hubDeviceDetailsHubData.zigbeeRadioDetected) &&
        Objects.equals(this.zwaveRadioDetected, hubDeviceDetailsHubData.zwaveRadioDetected) &&
        Objects.equals(this.enrollmentChannel, hubDeviceDetailsHubData.enrollmentChannel);
  }

  @Override
  public int hashCode() {
    return Objects.hash(serialNumber, zwaveStaticDsk, zwaveS2, hardwareType, hardwareId, zigbeeFirmware, zigbee3, zigbeeOta, otaEnable, zigbeeUnsecureRejoin, zigbeeRequiresExternalHardware, threadRequiresExternalHardware, failoverAvailability, primarySupportAvailability, secondarySupportAvailability, zigbeeAvailability, zwaveAvailability, threadAvailability, lanAvailability, matterAvailability, localVirtualDeviceAvailability, childDeviceAvailability, edgeDriversAvailability, hubReplaceAvailability, hubLocalApiAvailability, hubLocalApiJwkOfflineRetentionSeconds, edgeDriverSupportedEndpointApps, repeaterReachability, zigbeeManualFirmwareUpdateSupported, matterRendezvousHedgeSupported, matterCommissionerSupport, matterSoftwareComponentVersion, matterDeviceDiagnosticsAvailability, zigbeeDeviceDiagnosticsAvailability, hedgeTlsCertificate, hub2hubSupportMatrix, primaryHubDeviceId, zigbeeChannel, zigbeePanId, zigbeeEui, zigbeeNodeID, zwaveNodeID, zwaveHomeID, zwaveSucID, zwaveVersion, zwaveRegion, macAddress, localIP, wifiSsid, zigbeeRadioFunctional, zwaveRadioFunctional, zigbeeRadioEnabled, zwaveRadioEnabled, zigbeeRadioDetected, zwaveRadioDetected, enrollmentChannel);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HubDeviceDetailsHubData {\n");
    sb.append("    serialNumber: ").append(toIndentedString(serialNumber)).append("\n");
    sb.append("    zwaveStaticDsk: ").append(toIndentedString(zwaveStaticDsk)).append("\n");
    sb.append("    zwaveS2: ").append(toIndentedString(zwaveS2)).append("\n");
    sb.append("    hardwareType: ").append(toIndentedString(hardwareType)).append("\n");
    sb.append("    hardwareId: ").append(toIndentedString(hardwareId)).append("\n");
    sb.append("    zigbeeFirmware: ").append(toIndentedString(zigbeeFirmware)).append("\n");
    sb.append("    zigbee3: ").append(toIndentedString(zigbee3)).append("\n");
    sb.append("    zigbeeOta: ").append(toIndentedString(zigbeeOta)).append("\n");
    sb.append("    otaEnable: ").append(toIndentedString(otaEnable)).append("\n");
    sb.append("    zigbeeUnsecureRejoin: ").append(toIndentedString(zigbeeUnsecureRejoin)).append("\n");
    sb.append("    zigbeeRequiresExternalHardware: ").append(toIndentedString(zigbeeRequiresExternalHardware)).append("\n");
    sb.append("    threadRequiresExternalHardware: ").append(toIndentedString(threadRequiresExternalHardware)).append("\n");
    sb.append("    failoverAvailability: ").append(toIndentedString(failoverAvailability)).append("\n");
    sb.append("    primarySupportAvailability: ").append(toIndentedString(primarySupportAvailability)).append("\n");
    sb.append("    secondarySupportAvailability: ").append(toIndentedString(secondarySupportAvailability)).append("\n");
    sb.append("    zigbeeAvailability: ").append(toIndentedString(zigbeeAvailability)).append("\n");
    sb.append("    zwaveAvailability: ").append(toIndentedString(zwaveAvailability)).append("\n");
    sb.append("    threadAvailability: ").append(toIndentedString(threadAvailability)).append("\n");
    sb.append("    lanAvailability: ").append(toIndentedString(lanAvailability)).append("\n");
    sb.append("    matterAvailability: ").append(toIndentedString(matterAvailability)).append("\n");
    sb.append("    localVirtualDeviceAvailability: ").append(toIndentedString(localVirtualDeviceAvailability)).append("\n");
    sb.append("    childDeviceAvailability: ").append(toIndentedString(childDeviceAvailability)).append("\n");
    sb.append("    edgeDriversAvailability: ").append(toIndentedString(edgeDriversAvailability)).append("\n");
    sb.append("    hubReplaceAvailability: ").append(toIndentedString(hubReplaceAvailability)).append("\n");
    sb.append("    hubLocalApiAvailability: ").append(toIndentedString(hubLocalApiAvailability)).append("\n");
    sb.append("    hubLocalApiJwkOfflineRetentionSeconds: ").append(toIndentedString(hubLocalApiJwkOfflineRetentionSeconds)).append("\n");
    sb.append("    edgeDriverSupportedEndpointApps: ").append(toIndentedString(edgeDriverSupportedEndpointApps)).append("\n");
    sb.append("    repeaterReachability: ").append(toIndentedString(repeaterReachability)).append("\n");
    sb.append("    zigbeeManualFirmwareUpdateSupported: ").append(toIndentedString(zigbeeManualFirmwareUpdateSupported)).append("\n");
    sb.append("    matterRendezvousHedgeSupported: ").append(toIndentedString(matterRendezvousHedgeSupported)).append("\n");
    sb.append("    matterCommissionerSupport: ").append(toIndentedString(matterCommissionerSupport)).append("\n");
    sb.append("    matterSoftwareComponentVersion: ").append(toIndentedString(matterSoftwareComponentVersion)).append("\n");
    sb.append("    matterDeviceDiagnosticsAvailability: ").append(toIndentedString(matterDeviceDiagnosticsAvailability)).append("\n");
    sb.append("    zigbeeDeviceDiagnosticsAvailability: ").append(toIndentedString(zigbeeDeviceDiagnosticsAvailability)).append("\n");
    sb.append("    hedgeTlsCertificate: ").append(toIndentedString(hedgeTlsCertificate)).append("\n");
    sb.append("    hub2hubSupportMatrix: ").append(toIndentedString(hub2hubSupportMatrix)).append("\n");
    sb.append("    primaryHubDeviceId: ").append(toIndentedString(primaryHubDeviceId)).append("\n");
    sb.append("    zigbeeChannel: ").append(toIndentedString(zigbeeChannel)).append("\n");
    sb.append("    zigbeePanId: ").append(toIndentedString(zigbeePanId)).append("\n");
    sb.append("    zigbeeEui: ").append(toIndentedString(zigbeeEui)).append("\n");
    sb.append("    zigbeeNodeID: ").append(toIndentedString(zigbeeNodeID)).append("\n");
    sb.append("    zwaveNodeID: ").append(toIndentedString(zwaveNodeID)).append("\n");
    sb.append("    zwaveHomeID: ").append(toIndentedString(zwaveHomeID)).append("\n");
    sb.append("    zwaveSucID: ").append(toIndentedString(zwaveSucID)).append("\n");
    sb.append("    zwaveVersion: ").append(toIndentedString(zwaveVersion)).append("\n");
    sb.append("    zwaveRegion: ").append(toIndentedString(zwaveRegion)).append("\n");
    sb.append("    macAddress: ").append(toIndentedString(macAddress)).append("\n");
    sb.append("    localIP: ").append(toIndentedString(localIP)).append("\n");
    sb.append("    wifiSsid: ").append(toIndentedString(wifiSsid)).append("\n");
    sb.append("    zigbeeRadioFunctional: ").append(toIndentedString(zigbeeRadioFunctional)).append("\n");
    sb.append("    zwaveRadioFunctional: ").append(toIndentedString(zwaveRadioFunctional)).append("\n");
    sb.append("    zigbeeRadioEnabled: ").append(toIndentedString(zigbeeRadioEnabled)).append("\n");
    sb.append("    zwaveRadioEnabled: ").append(toIndentedString(zwaveRadioEnabled)).append("\n");
    sb.append("    zigbeeRadioDetected: ").append(toIndentedString(zigbeeRadioDetected)).append("\n");
    sb.append("    zwaveRadioDetected: ").append(toIndentedString(zwaveRadioDetected)).append("\n");
    sb.append("    enrollmentChannel: ").append(toIndentedString(enrollmentChannel)).append("\n");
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

