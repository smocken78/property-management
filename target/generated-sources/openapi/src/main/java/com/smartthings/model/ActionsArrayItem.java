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
import com.smartthings.model.PlayPause;
import com.smartthings.model.PlayStop;
import com.smartthings.model.PushButton;
import com.smartthings.model.StandbyPowerSwitchForDashboard;
import com.smartthings.model.StatelessPowerToggleForDashboard;
import com.smartthings.model.SwitchForDashboard;
import com.smartthings.model.ToggleSwitchForDashboard;
import com.smartthings.model.VisibleCondition;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * ActionsArrayItem
 */
@JsonPropertyOrder({
  ActionsArrayItem.JSON_PROPERTY_DISPLAY_TYPE,
  ActionsArrayItem.JSON_PROPERTY_PUSH_BUTTON,
  ActionsArrayItem.JSON_PROPERTY_TOGGLE_SWITCH,
  ActionsArrayItem.JSON_PROPERTY_SWITCH,
  ActionsArrayItem.JSON_PROPERTY_STANDBY_POWER_SWITCH,
  ActionsArrayItem.JSON_PROPERTY_STATELESS_POWER_TOGGLE,
  ActionsArrayItem.JSON_PROPERTY_PLAY_PAUSE,
  ActionsArrayItem.JSON_PROPERTY_PLAY_STOP,
  ActionsArrayItem.JSON_PROPERTY_GROUP,
  ActionsArrayItem.JSON_PROPERTY_CAPABILITY,
  ActionsArrayItem.JSON_PROPERTY_VERSION,
  ActionsArrayItem.JSON_PROPERTY_COMPONENT,
  ActionsArrayItem.JSON_PROPERTY_VISIBLE_CONDITION
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class ActionsArrayItem {
  /**
   * To specify the type of UI component to display this action or state. The corresponding field must also be included. For example, if you specify \&quot;switch\&quot; here, you must also include the \&quot;switch\&quot; key and its object definition for this action or state.
   */
  public enum DisplayTypeEnum {
    PUSH_BUTTON(String.valueOf("pushButton")),
    
    TOGGLE_SWITCH(String.valueOf("toggleSwitch")),
    
    SWITCH(String.valueOf("switch")),
    
    STANDBY_POWER_SWITCH(String.valueOf("standbyPowerSwitch")),
    
    STATELESS_POWER_TOGGLE(String.valueOf("statelessPowerToggle")),
    
    PLAY_PAUSE(String.valueOf("playPause")),
    
    PLAY_STOP(String.valueOf("playStop"));

    private String value;

    DisplayTypeEnum(String value) {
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
    public static DisplayTypeEnum fromValue(String value) {
      for (DisplayTypeEnum b : DisplayTypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  public static final String JSON_PROPERTY_DISPLAY_TYPE = "displayType";
  @jakarta.annotation.Nonnull
  private DisplayTypeEnum displayType;

  public static final String JSON_PROPERTY_PUSH_BUTTON = "pushButton";
  @jakarta.annotation.Nullable
  private PushButton pushButton;

  public static final String JSON_PROPERTY_TOGGLE_SWITCH = "toggleSwitch";
  @jakarta.annotation.Nullable
  private ToggleSwitchForDashboard toggleSwitch;

  public static final String JSON_PROPERTY_SWITCH = "switch";
  @jakarta.annotation.Nullable
  private SwitchForDashboard _switch;

  public static final String JSON_PROPERTY_STANDBY_POWER_SWITCH = "standbyPowerSwitch";
  @jakarta.annotation.Nullable
  private StandbyPowerSwitchForDashboard standbyPowerSwitch;

  public static final String JSON_PROPERTY_STATELESS_POWER_TOGGLE = "statelessPowerToggle";
  @jakarta.annotation.Nullable
  private StatelessPowerToggleForDashboard statelessPowerToggle;

  public static final String JSON_PROPERTY_PLAY_PAUSE = "playPause";
  @jakarta.annotation.Nullable
  private PlayPause playPause;

  public static final String JSON_PROPERTY_PLAY_STOP = "playStop";
  @jakarta.annotation.Nullable
  private PlayStop playStop;

  public static final String JSON_PROPERTY_GROUP = "group";
  @jakarta.annotation.Nullable
  private String group = "main";

  public static final String JSON_PROPERTY_CAPABILITY = "capability";
  @jakarta.annotation.Nonnull
  private String capability;

  public static final String JSON_PROPERTY_VERSION = "version";
  @jakarta.annotation.Nullable
  private Integer version = 1;

  public static final String JSON_PROPERTY_COMPONENT = "component";
  @jakarta.annotation.Nullable
  private String component = "main";

  public static final String JSON_PROPERTY_VISIBLE_CONDITION = "visibleCondition";
  @jakarta.annotation.Nullable
  private VisibleCondition visibleCondition;

  public ActionsArrayItem() { 
  }

  public ActionsArrayItem displayType(@jakarta.annotation.Nonnull DisplayTypeEnum displayType) {
    this.displayType = displayType;
    return this;
  }

  /**
   * To specify the type of UI component to display this action or state. The corresponding field must also be included. For example, if you specify \&quot;switch\&quot; here, you must also include the \&quot;switch\&quot; key and its object definition for this action or state.
   * @return displayType
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DISPLAY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DisplayTypeEnum getDisplayType() {
    return displayType;
  }


  @JsonProperty(value = JSON_PROPERTY_DISPLAY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDisplayType(@jakarta.annotation.Nonnull DisplayTypeEnum displayType) {
    this.displayType = displayType;
  }


  public ActionsArrayItem pushButton(@jakarta.annotation.Nullable PushButton pushButton) {
    this.pushButton = pushButton;
    return this;
  }

  /**
   * Get pushButton
   * @return pushButton
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PUSH_BUTTON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public PushButton getPushButton() {
    return pushButton;
  }


  @JsonProperty(value = JSON_PROPERTY_PUSH_BUTTON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPushButton(@jakarta.annotation.Nullable PushButton pushButton) {
    this.pushButton = pushButton;
  }


  public ActionsArrayItem toggleSwitch(@jakarta.annotation.Nullable ToggleSwitchForDashboard toggleSwitch) {
    this.toggleSwitch = toggleSwitch;
    return this;
  }

  /**
   * Get toggleSwitch
   * @return toggleSwitch
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TOGGLE_SWITCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ToggleSwitchForDashboard getToggleSwitch() {
    return toggleSwitch;
  }


  @JsonProperty(value = JSON_PROPERTY_TOGGLE_SWITCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setToggleSwitch(@jakarta.annotation.Nullable ToggleSwitchForDashboard toggleSwitch) {
    this.toggleSwitch = toggleSwitch;
  }


  public ActionsArrayItem _switch(@jakarta.annotation.Nullable SwitchForDashboard _switch) {
    this._switch = _switch;
    return this;
  }

  /**
   * Get _switch
   * @return _switch
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SWITCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SwitchForDashboard getSwitch() {
    return _switch;
  }


  @JsonProperty(value = JSON_PROPERTY_SWITCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSwitch(@jakarta.annotation.Nullable SwitchForDashboard _switch) {
    this._switch = _switch;
  }


  public ActionsArrayItem standbyPowerSwitch(@jakarta.annotation.Nullable StandbyPowerSwitchForDashboard standbyPowerSwitch) {
    this.standbyPowerSwitch = standbyPowerSwitch;
    return this;
  }

  /**
   * Get standbyPowerSwitch
   * @return standbyPowerSwitch
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_STANDBY_POWER_SWITCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public StandbyPowerSwitchForDashboard getStandbyPowerSwitch() {
    return standbyPowerSwitch;
  }


  @JsonProperty(value = JSON_PROPERTY_STANDBY_POWER_SWITCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStandbyPowerSwitch(@jakarta.annotation.Nullable StandbyPowerSwitchForDashboard standbyPowerSwitch) {
    this.standbyPowerSwitch = standbyPowerSwitch;
  }


  public ActionsArrayItem statelessPowerToggle(@jakarta.annotation.Nullable StatelessPowerToggleForDashboard statelessPowerToggle) {
    this.statelessPowerToggle = statelessPowerToggle;
    return this;
  }

  /**
   * Get statelessPowerToggle
   * @return statelessPowerToggle
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_STATELESS_POWER_TOGGLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public StatelessPowerToggleForDashboard getStatelessPowerToggle() {
    return statelessPowerToggle;
  }


  @JsonProperty(value = JSON_PROPERTY_STATELESS_POWER_TOGGLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStatelessPowerToggle(@jakarta.annotation.Nullable StatelessPowerToggleForDashboard statelessPowerToggle) {
    this.statelessPowerToggle = statelessPowerToggle;
  }


  public ActionsArrayItem playPause(@jakarta.annotation.Nullable PlayPause playPause) {
    this.playPause = playPause;
    return this;
  }

  /**
   * Get playPause
   * @return playPause
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PLAY_PAUSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public PlayPause getPlayPause() {
    return playPause;
  }


  @JsonProperty(value = JSON_PROPERTY_PLAY_PAUSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPlayPause(@jakarta.annotation.Nullable PlayPause playPause) {
    this.playPause = playPause;
  }


  public ActionsArrayItem playStop(@jakarta.annotation.Nullable PlayStop playStop) {
    this.playStop = playStop;
    return this;
  }

  /**
   * Get playStop
   * @return playStop
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PLAY_STOP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public PlayStop getPlayStop() {
    return playStop;
  }


  @JsonProperty(value = JSON_PROPERTY_PLAY_STOP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPlayStop(@jakarta.annotation.Nullable PlayStop playStop) {
    this.playStop = playStop;
  }


  public ActionsArrayItem group(@jakarta.annotation.Nullable String group) {
    this.group = group;
    return this;
  }

  /**
   * The group name to which this belongs. Some complex devices can be shown grouped in the dashboard card. This is used for grouping states and actions in the dashboard.
   * @return group
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_GROUP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getGroup() {
    return group;
  }


  @JsonProperty(value = JSON_PROPERTY_GROUP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setGroup(@jakarta.annotation.Nullable String group) {
    this.group = group;
  }


  public ActionsArrayItem capability(@jakarta.annotation.Nonnull String capability) {
    this.capability = capability;
    return this;
  }

  /**
   * Get capability
   * @return capability
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_CAPABILITY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCapability() {
    return capability;
  }


  @JsonProperty(value = JSON_PROPERTY_CAPABILITY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCapability(@jakarta.annotation.Nonnull String capability) {
    this.capability = capability;
  }


  public ActionsArrayItem version(@jakarta.annotation.Nullable Integer version) {
    this.version = version;
    return this;
  }

  /**
   * The version number of the capability.
   * @return version
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getVersion() {
    return version;
  }


  @JsonProperty(value = JSON_PROPERTY_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVersion(@jakarta.annotation.Nullable Integer version) {
    this.version = version;
  }


  public ActionsArrayItem component(@jakarta.annotation.Nullable String component) {
    this.component = component;
    return this;
  }

  /**
   * Get component
   * @return component
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_COMPONENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getComponent() {
    return component;
  }


  @JsonProperty(value = JSON_PROPERTY_COMPONENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setComponent(@jakarta.annotation.Nullable String component) {
    this.component = component;
  }


  public ActionsArrayItem visibleCondition(@jakarta.annotation.Nullable VisibleCondition visibleCondition) {
    this.visibleCondition = visibleCondition;
    return this;
  }

  /**
   * Get visibleCondition
   * @return visibleCondition
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VISIBLE_CONDITION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public VisibleCondition getVisibleCondition() {
    return visibleCondition;
  }


  @JsonProperty(value = JSON_PROPERTY_VISIBLE_CONDITION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVisibleCondition(@jakarta.annotation.Nullable VisibleCondition visibleCondition) {
    this.visibleCondition = visibleCondition;
  }


  /**
   * Return true if this actionsArrayItem object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionsArrayItem actionsArrayItem = (ActionsArrayItem) o;
    return Objects.equals(this.displayType, actionsArrayItem.displayType) &&
        Objects.equals(this.pushButton, actionsArrayItem.pushButton) &&
        Objects.equals(this.toggleSwitch, actionsArrayItem.toggleSwitch) &&
        Objects.equals(this._switch, actionsArrayItem._switch) &&
        Objects.equals(this.standbyPowerSwitch, actionsArrayItem.standbyPowerSwitch) &&
        Objects.equals(this.statelessPowerToggle, actionsArrayItem.statelessPowerToggle) &&
        Objects.equals(this.playPause, actionsArrayItem.playPause) &&
        Objects.equals(this.playStop, actionsArrayItem.playStop) &&
        Objects.equals(this.group, actionsArrayItem.group) &&
        Objects.equals(this.capability, actionsArrayItem.capability) &&
        Objects.equals(this.version, actionsArrayItem.version) &&
        Objects.equals(this.component, actionsArrayItem.component) &&
        Objects.equals(this.visibleCondition, actionsArrayItem.visibleCondition);
  }

  @Override
  public int hashCode() {
    return Objects.hash(displayType, pushButton, toggleSwitch, _switch, standbyPowerSwitch, statelessPowerToggle, playPause, playStop, group, capability, version, component, visibleCondition);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionsArrayItem {\n");
    sb.append("    displayType: ").append(toIndentedString(displayType)).append("\n");
    sb.append("    pushButton: ").append(toIndentedString(pushButton)).append("\n");
    sb.append("    toggleSwitch: ").append(toIndentedString(toggleSwitch)).append("\n");
    sb.append("    _switch: ").append(toIndentedString(_switch)).append("\n");
    sb.append("    standbyPowerSwitch: ").append(toIndentedString(standbyPowerSwitch)).append("\n");
    sb.append("    statelessPowerToggle: ").append(toIndentedString(statelessPowerToggle)).append("\n");
    sb.append("    playPause: ").append(toIndentedString(playPause)).append("\n");
    sb.append("    playStop: ").append(toIndentedString(playStop)).append("\n");
    sb.append("    group: ").append(toIndentedString(group)).append("\n");
    sb.append("    capability: ").append(toIndentedString(capability)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    component: ").append(toIndentedString(component)).append("\n");
    sb.append("    visibleCondition: ").append(toIndentedString(visibleCondition)).append("\n");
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

