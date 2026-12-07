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
import com.smartthings.model.ListForDetailView;
import com.smartthings.model.ModelSwitch;
import com.smartthings.model.MultiArgCommand;
import com.smartthings.model.NumberField;
import com.smartthings.model.PlayPause;
import com.smartthings.model.PlayStop;
import com.smartthings.model.PushButton;
import com.smartthings.model.SliderType;
import com.smartthings.model.StandbyPowerSwitch;
import com.smartthings.model.State;
import com.smartthings.model.Stepper;
import com.smartthings.model.TextButton;
import com.smartthings.model.TextField;
import com.smartthings.model.ToggleSwitch;
import com.smartthings.model.VisibleConditionForDetailView;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * DetailViewListItem
 */
@JsonPropertyOrder({
  DetailViewListItem.JSON_PROPERTY_CAPABILITY,
  DetailViewListItem.JSON_PROPERTY_VERSION,
  DetailViewListItem.JSON_PROPERTY_LABEL,
  DetailViewListItem.JSON_PROPERTY_DISPLAY_TYPE,
  DetailViewListItem.JSON_PROPERTY_TOGGLE_SWITCH,
  DetailViewListItem.JSON_PROPERTY_STANDBY_POWER_SWITCH,
  DetailViewListItem.JSON_PROPERTY_SWITCH,
  DetailViewListItem.JSON_PROPERTY_SLIDER,
  DetailViewListItem.JSON_PROPERTY_PUSH_BUTTON,
  DetailViewListItem.JSON_PROPERTY_TEXT_BUTTON,
  DetailViewListItem.JSON_PROPERTY_PLAY_PAUSE,
  DetailViewListItem.JSON_PROPERTY_PLAY_STOP,
  DetailViewListItem.JSON_PROPERTY_LIST,
  DetailViewListItem.JSON_PROPERTY_TEXT_FIELD,
  DetailViewListItem.JSON_PROPERTY_NUMBER_FIELD,
  DetailViewListItem.JSON_PROPERTY_STEPPER,
  DetailViewListItem.JSON_PROPERTY_STATE,
  DetailViewListItem.JSON_PROPERTY_MULTI_ARG_COMMAND,
  DetailViewListItem.JSON_PROPERTY_COMPONENT,
  DetailViewListItem.JSON_PROPERTY_VISIBLE_CONDITION
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class DetailViewListItem {
  public static final String JSON_PROPERTY_CAPABILITY = "capability";
  @jakarta.annotation.Nonnull
  private String capability;

  public static final String JSON_PROPERTY_VERSION = "version";
  @jakarta.annotation.Nullable
  private Integer version = 1;

  public static final String JSON_PROPERTY_LABEL = "label";
  @jakarta.annotation.Nonnull
  private String label;

  /**
   * To specify the type of UI component to display this action or state. The corresponding field must also be included. For example, if you specify \&quot;switch\&quot; here, you must also include the \&quot;switch\&quot; key and its object definition for this action or state.
   */
  public enum DisplayTypeEnum {
    TOGGLE_SWITCH(String.valueOf("toggleSwitch")),
    
    STANDBY_POWER_SWITCH(String.valueOf("standbyPowerSwitch")),
    
    SWITCH(String.valueOf("switch")),
    
    SLIDER(String.valueOf("slider")),
    
    PUSH_BUTTON(String.valueOf("pushButton")),
    
    TEXT_BUTTON(String.valueOf("textButton")),
    
    PLAY_PAUSE(String.valueOf("playPause")),
    
    PLAY_STOP(String.valueOf("playStop")),
    
    LIST(String.valueOf("list")),
    
    TEXT_FIELD(String.valueOf("textField")),
    
    NUMBER_FIELD(String.valueOf("numberField")),
    
    STEPPER(String.valueOf("stepper")),
    
    STATE(String.valueOf("state")),
    
    MULTI_ARG_COMMAND(String.valueOf("multiArgCommand"));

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

  public static final String JSON_PROPERTY_TOGGLE_SWITCH = "toggleSwitch";
  @jakarta.annotation.Nullable
  private ToggleSwitch toggleSwitch;

  public static final String JSON_PROPERTY_STANDBY_POWER_SWITCH = "standbyPowerSwitch";
  @jakarta.annotation.Nullable
  private StandbyPowerSwitch standbyPowerSwitch;

  public static final String JSON_PROPERTY_SWITCH = "switch";
  @jakarta.annotation.Nullable
  private ModelSwitch _switch;

  public static final String JSON_PROPERTY_SLIDER = "slider";
  @jakarta.annotation.Nullable
  private SliderType slider;

  public static final String JSON_PROPERTY_PUSH_BUTTON = "pushButton";
  @jakarta.annotation.Nullable
  private PushButton pushButton;

  public static final String JSON_PROPERTY_TEXT_BUTTON = "textButton";
  @jakarta.annotation.Nullable
  private TextButton textButton;

  public static final String JSON_PROPERTY_PLAY_PAUSE = "playPause";
  @jakarta.annotation.Nullable
  private PlayPause playPause;

  public static final String JSON_PROPERTY_PLAY_STOP = "playStop";
  @jakarta.annotation.Nullable
  private PlayStop playStop;

  public static final String JSON_PROPERTY_LIST = "list";
  @jakarta.annotation.Nullable
  private ListForDetailView _list;

  public static final String JSON_PROPERTY_TEXT_FIELD = "textField";
  @jakarta.annotation.Nullable
  private TextField textField;

  public static final String JSON_PROPERTY_NUMBER_FIELD = "numberField";
  @jakarta.annotation.Nullable
  private NumberField numberField;

  public static final String JSON_PROPERTY_STEPPER = "stepper";
  @jakarta.annotation.Nullable
  private Stepper stepper;

  public static final String JSON_PROPERTY_STATE = "state";
  @jakarta.annotation.Nullable
  private State state;

  public static final String JSON_PROPERTY_MULTI_ARG_COMMAND = "multiArgCommand";
  @jakarta.annotation.Nullable
  private MultiArgCommand multiArgCommand;

  public static final String JSON_PROPERTY_COMPONENT = "component";
  @jakarta.annotation.Nullable
  private String component = "main";

  public static final String JSON_PROPERTY_VISIBLE_CONDITION = "visibleCondition";
  @jakarta.annotation.Nullable
  private VisibleConditionForDetailView visibleCondition;

  public DetailViewListItem() { 
  }

  public DetailViewListItem capability(@jakarta.annotation.Nonnull String capability) {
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


  public DetailViewListItem version(@jakarta.annotation.Nullable Integer version) {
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


  public DetailViewListItem label(@jakarta.annotation.Nonnull String label) {
    this.label = label;
    return this;
  }

  /**
   * Get label
   * @return label
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_LABEL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getLabel() {
    return label;
  }


  @JsonProperty(value = JSON_PROPERTY_LABEL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setLabel(@jakarta.annotation.Nonnull String label) {
    this.label = label;
  }


  public DetailViewListItem displayType(@jakarta.annotation.Nonnull DisplayTypeEnum displayType) {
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


  public DetailViewListItem toggleSwitch(@jakarta.annotation.Nullable ToggleSwitch toggleSwitch) {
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
  public ToggleSwitch getToggleSwitch() {
    return toggleSwitch;
  }


  @JsonProperty(value = JSON_PROPERTY_TOGGLE_SWITCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setToggleSwitch(@jakarta.annotation.Nullable ToggleSwitch toggleSwitch) {
    this.toggleSwitch = toggleSwitch;
  }


  public DetailViewListItem standbyPowerSwitch(@jakarta.annotation.Nullable StandbyPowerSwitch standbyPowerSwitch) {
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
  public StandbyPowerSwitch getStandbyPowerSwitch() {
    return standbyPowerSwitch;
  }


  @JsonProperty(value = JSON_PROPERTY_STANDBY_POWER_SWITCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStandbyPowerSwitch(@jakarta.annotation.Nullable StandbyPowerSwitch standbyPowerSwitch) {
    this.standbyPowerSwitch = standbyPowerSwitch;
  }


  public DetailViewListItem _switch(@jakarta.annotation.Nullable ModelSwitch _switch) {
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
  public ModelSwitch getSwitch() {
    return _switch;
  }


  @JsonProperty(value = JSON_PROPERTY_SWITCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSwitch(@jakarta.annotation.Nullable ModelSwitch _switch) {
    this._switch = _switch;
  }


  public DetailViewListItem slider(@jakarta.annotation.Nullable SliderType slider) {
    this.slider = slider;
    return this;
  }

  /**
   * Get slider
   * @return slider
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SLIDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SliderType getSlider() {
    return slider;
  }


  @JsonProperty(value = JSON_PROPERTY_SLIDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSlider(@jakarta.annotation.Nullable SliderType slider) {
    this.slider = slider;
  }


  public DetailViewListItem pushButton(@jakarta.annotation.Nullable PushButton pushButton) {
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


  public DetailViewListItem textButton(@jakarta.annotation.Nullable TextButton textButton) {
    this.textButton = textButton;
    return this;
  }

  /**
   * Get textButton
   * @return textButton
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEXT_BUTTON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TextButton getTextButton() {
    return textButton;
  }


  @JsonProperty(value = JSON_PROPERTY_TEXT_BUTTON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTextButton(@jakarta.annotation.Nullable TextButton textButton) {
    this.textButton = textButton;
  }


  public DetailViewListItem playPause(@jakarta.annotation.Nullable PlayPause playPause) {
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


  public DetailViewListItem playStop(@jakarta.annotation.Nullable PlayStop playStop) {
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


  public DetailViewListItem _list(@jakarta.annotation.Nullable ListForDetailView _list) {
    this._list = _list;
    return this;
  }

  /**
   * Get _list
   * @return _list
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LIST, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ListForDetailView getList() {
    return _list;
  }


  @JsonProperty(value = JSON_PROPERTY_LIST, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setList(@jakarta.annotation.Nullable ListForDetailView _list) {
    this._list = _list;
  }


  public DetailViewListItem textField(@jakarta.annotation.Nullable TextField textField) {
    this.textField = textField;
    return this;
  }

  /**
   * Get textField
   * @return textField
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEXT_FIELD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TextField getTextField() {
    return textField;
  }


  @JsonProperty(value = JSON_PROPERTY_TEXT_FIELD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTextField(@jakarta.annotation.Nullable TextField textField) {
    this.textField = textField;
  }


  public DetailViewListItem numberField(@jakarta.annotation.Nullable NumberField numberField) {
    this.numberField = numberField;
    return this;
  }

  /**
   * Get numberField
   * @return numberField
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_NUMBER_FIELD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public NumberField getNumberField() {
    return numberField;
  }


  @JsonProperty(value = JSON_PROPERTY_NUMBER_FIELD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setNumberField(@jakarta.annotation.Nullable NumberField numberField) {
    this.numberField = numberField;
  }


  public DetailViewListItem stepper(@jakarta.annotation.Nullable Stepper stepper) {
    this.stepper = stepper;
    return this;
  }

  /**
   * Get stepper
   * @return stepper
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_STEPPER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Stepper getStepper() {
    return stepper;
  }


  @JsonProperty(value = JSON_PROPERTY_STEPPER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStepper(@jakarta.annotation.Nullable Stepper stepper) {
    this.stepper = stepper;
  }


  public DetailViewListItem state(@jakarta.annotation.Nullable State state) {
    this.state = state;
    return this;
  }

  /**
   * Get state
   * @return state
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public State getState() {
    return state;
  }


  @JsonProperty(value = JSON_PROPERTY_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setState(@jakarta.annotation.Nullable State state) {
    this.state = state;
  }


  public DetailViewListItem multiArgCommand(@jakarta.annotation.Nullable MultiArgCommand multiArgCommand) {
    this.multiArgCommand = multiArgCommand;
    return this;
  }

  /**
   * Get multiArgCommand
   * @return multiArgCommand
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MULTI_ARG_COMMAND, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MultiArgCommand getMultiArgCommand() {
    return multiArgCommand;
  }


  @JsonProperty(value = JSON_PROPERTY_MULTI_ARG_COMMAND, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMultiArgCommand(@jakarta.annotation.Nullable MultiArgCommand multiArgCommand) {
    this.multiArgCommand = multiArgCommand;
  }


  public DetailViewListItem component(@jakarta.annotation.Nullable String component) {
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


  public DetailViewListItem visibleCondition(@jakarta.annotation.Nullable VisibleConditionForDetailView visibleCondition) {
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
  public VisibleConditionForDetailView getVisibleCondition() {
    return visibleCondition;
  }


  @JsonProperty(value = JSON_PROPERTY_VISIBLE_CONDITION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVisibleCondition(@jakarta.annotation.Nullable VisibleConditionForDetailView visibleCondition) {
    this.visibleCondition = visibleCondition;
  }


  /**
   * Return true if this detailViewListItem object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DetailViewListItem detailViewListItem = (DetailViewListItem) o;
    return Objects.equals(this.capability, detailViewListItem.capability) &&
        Objects.equals(this.version, detailViewListItem.version) &&
        Objects.equals(this.label, detailViewListItem.label) &&
        Objects.equals(this.displayType, detailViewListItem.displayType) &&
        Objects.equals(this.toggleSwitch, detailViewListItem.toggleSwitch) &&
        Objects.equals(this.standbyPowerSwitch, detailViewListItem.standbyPowerSwitch) &&
        Objects.equals(this._switch, detailViewListItem._switch) &&
        Objects.equals(this.slider, detailViewListItem.slider) &&
        Objects.equals(this.pushButton, detailViewListItem.pushButton) &&
        Objects.equals(this.textButton, detailViewListItem.textButton) &&
        Objects.equals(this.playPause, detailViewListItem.playPause) &&
        Objects.equals(this.playStop, detailViewListItem.playStop) &&
        Objects.equals(this._list, detailViewListItem._list) &&
        Objects.equals(this.textField, detailViewListItem.textField) &&
        Objects.equals(this.numberField, detailViewListItem.numberField) &&
        Objects.equals(this.stepper, detailViewListItem.stepper) &&
        Objects.equals(this.state, detailViewListItem.state) &&
        Objects.equals(this.multiArgCommand, detailViewListItem.multiArgCommand) &&
        Objects.equals(this.component, detailViewListItem.component) &&
        Objects.equals(this.visibleCondition, detailViewListItem.visibleCondition);
  }

  @Override
  public int hashCode() {
    return Objects.hash(capability, version, label, displayType, toggleSwitch, standbyPowerSwitch, _switch, slider, pushButton, textButton, playPause, playStop, _list, textField, numberField, stepper, state, multiArgCommand, component, visibleCondition);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DetailViewListItem {\n");
    sb.append("    capability: ").append(toIndentedString(capability)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
    sb.append("    displayType: ").append(toIndentedString(displayType)).append("\n");
    sb.append("    toggleSwitch: ").append(toIndentedString(toggleSwitch)).append("\n");
    sb.append("    standbyPowerSwitch: ").append(toIndentedString(standbyPowerSwitch)).append("\n");
    sb.append("    _switch: ").append(toIndentedString(_switch)).append("\n");
    sb.append("    slider: ").append(toIndentedString(slider)).append("\n");
    sb.append("    pushButton: ").append(toIndentedString(pushButton)).append("\n");
    sb.append("    textButton: ").append(toIndentedString(textButton)).append("\n");
    sb.append("    playPause: ").append(toIndentedString(playPause)).append("\n");
    sb.append("    playStop: ").append(toIndentedString(playStop)).append("\n");
    sb.append("    _list: ").append(toIndentedString(_list)).append("\n");
    sb.append("    textField: ").append(toIndentedString(textField)).append("\n");
    sb.append("    numberField: ").append(toIndentedString(numberField)).append("\n");
    sb.append("    stepper: ").append(toIndentedString(stepper)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    multiArgCommand: ").append(toIndentedString(multiArgCommand)).append("\n");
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

