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
import com.smartthings.model.Action;
import com.smartthings.model.BetweenCondition;
import com.smartthings.model.ChangesCondition;
import com.smartthings.model.Condition;
import com.smartthings.model.EqualsCondition;
import com.smartthings.model.GreaterThanCondition;
import com.smartthings.model.GreaterThanOrEqualsCondition;
import com.smartthings.model.IfActionSequence;
import com.smartthings.model.LessThanCondition;
import com.smartthings.model.LessThanOrEqualsCondition;
import com.smartthings.model.RemainsCondition;
import com.smartthings.model.WasCondition;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * IfAction
 */
@JsonPropertyOrder({
  IfAction.JSON_PROPERTY_AND,
  IfAction.JSON_PROPERTY_OR,
  IfAction.JSON_PROPERTY_NOT,
  IfAction.JSON_PROPERTY_EQUALS,
  IfAction.JSON_PROPERTY_GREATER_THAN,
  IfAction.JSON_PROPERTY_GREATER_THAN_OR_EQUALS,
  IfAction.JSON_PROPERTY_LESS_THAN,
  IfAction.JSON_PROPERTY_LESS_THAN_OR_EQUALS,
  IfAction.JSON_PROPERTY_BETWEEN,
  IfAction.JSON_PROPERTY_CHANGES,
  IfAction.JSON_PROPERTY_REMAINS,
  IfAction.JSON_PROPERTY_WAS,
  IfAction.JSON_PROPERTY_THEN,
  IfAction.JSON_PROPERTY_ELSE,
  IfAction.JSON_PROPERTY_SEQUENCE
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class IfAction {
  public static final String JSON_PROPERTY_AND = "and";
  @jakarta.annotation.Nullable
  private List<Condition> and = new ArrayList<>();

  public static final String JSON_PROPERTY_OR = "or";
  @jakarta.annotation.Nullable
  private List<Condition> or = new ArrayList<>();

  public static final String JSON_PROPERTY_NOT = "not";
  @jakarta.annotation.Nullable
  private Condition not;

  public static final String JSON_PROPERTY_EQUALS = "equals";
  @jakarta.annotation.Nullable
  private EqualsCondition equals;

  public static final String JSON_PROPERTY_GREATER_THAN = "greaterThan";
  @jakarta.annotation.Nullable
  private GreaterThanCondition greaterThan;

  public static final String JSON_PROPERTY_GREATER_THAN_OR_EQUALS = "greaterThanOrEquals";
  @jakarta.annotation.Nullable
  private GreaterThanOrEqualsCondition greaterThanOrEquals;

  public static final String JSON_PROPERTY_LESS_THAN = "lessThan";
  @jakarta.annotation.Nullable
  private LessThanCondition lessThan;

  public static final String JSON_PROPERTY_LESS_THAN_OR_EQUALS = "lessThanOrEquals";
  @jakarta.annotation.Nullable
  private LessThanOrEqualsCondition lessThanOrEquals;

  public static final String JSON_PROPERTY_BETWEEN = "between";
  @jakarta.annotation.Nullable
  private BetweenCondition between;

  public static final String JSON_PROPERTY_CHANGES = "changes";
  @jakarta.annotation.Nullable
  private ChangesCondition changes;

  public static final String JSON_PROPERTY_REMAINS = "remains";
  @jakarta.annotation.Nullable
  private RemainsCondition remains;

  public static final String JSON_PROPERTY_WAS = "was";
  @jakarta.annotation.Nullable
  private WasCondition was;

  public static final String JSON_PROPERTY_THEN = "then";
  @jakarta.annotation.Nullable
  private List<Action> then = new ArrayList<>();

  public static final String JSON_PROPERTY_ELSE = "else";
  @jakarta.annotation.Nullable
  private List<Action> _else = new ArrayList<>();

  public static final String JSON_PROPERTY_SEQUENCE = "sequence";
  @jakarta.annotation.Nullable
  private IfActionSequence sequence;

  public IfAction() { 
  }

  public IfAction and(@jakarta.annotation.Nullable List<Condition> and) {
    this.and = and;
    return this;
  }

  public IfAction addAndItem(Condition andItem) {
    if (this.and == null) {
      this.and = new ArrayList<>();
    }
    this.and.add(andItem);
    return this;
  }

  /**
   * Get and
   * @return and
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_AND, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Condition> getAnd() {
    return and;
  }


  @JsonProperty(value = JSON_PROPERTY_AND, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAnd(@jakarta.annotation.Nullable List<Condition> and) {
    this.and = and;
  }


  public IfAction or(@jakarta.annotation.Nullable List<Condition> or) {
    this.or = or;
    return this;
  }

  public IfAction addOrItem(Condition orItem) {
    if (this.or == null) {
      this.or = new ArrayList<>();
    }
    this.or.add(orItem);
    return this;
  }

  /**
   * Get or
   * @return or
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_OR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Condition> getOr() {
    return or;
  }


  @JsonProperty(value = JSON_PROPERTY_OR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setOr(@jakarta.annotation.Nullable List<Condition> or) {
    this.or = or;
  }


  public IfAction not(@jakarta.annotation.Nullable Condition not) {
    this.not = not;
    return this;
  }

  /**
   * Get not
   * @return not
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_NOT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Condition getNot() {
    return not;
  }


  @JsonProperty(value = JSON_PROPERTY_NOT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setNot(@jakarta.annotation.Nullable Condition not) {
    this.not = not;
  }


  public IfAction equals(@jakarta.annotation.Nullable EqualsCondition equals) {
    this.equals = equals;
    return this;
  }

  /**
   * Get equals
   * @return equals
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_EQUALS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public EqualsCondition getEquals() {
    return equals;
  }


  @JsonProperty(value = JSON_PROPERTY_EQUALS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEquals(@jakarta.annotation.Nullable EqualsCondition equals) {
    this.equals = equals;
  }


  public IfAction greaterThan(@jakarta.annotation.Nullable GreaterThanCondition greaterThan) {
    this.greaterThan = greaterThan;
    return this;
  }

  /**
   * Get greaterThan
   * @return greaterThan
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_GREATER_THAN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GreaterThanCondition getGreaterThan() {
    return greaterThan;
  }


  @JsonProperty(value = JSON_PROPERTY_GREATER_THAN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setGreaterThan(@jakarta.annotation.Nullable GreaterThanCondition greaterThan) {
    this.greaterThan = greaterThan;
  }


  public IfAction greaterThanOrEquals(@jakarta.annotation.Nullable GreaterThanOrEqualsCondition greaterThanOrEquals) {
    this.greaterThanOrEquals = greaterThanOrEquals;
    return this;
  }

  /**
   * Get greaterThanOrEquals
   * @return greaterThanOrEquals
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_GREATER_THAN_OR_EQUALS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GreaterThanOrEqualsCondition getGreaterThanOrEquals() {
    return greaterThanOrEquals;
  }


  @JsonProperty(value = JSON_PROPERTY_GREATER_THAN_OR_EQUALS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setGreaterThanOrEquals(@jakarta.annotation.Nullable GreaterThanOrEqualsCondition greaterThanOrEquals) {
    this.greaterThanOrEquals = greaterThanOrEquals;
  }


  public IfAction lessThan(@jakarta.annotation.Nullable LessThanCondition lessThan) {
    this.lessThan = lessThan;
    return this;
  }

  /**
   * Get lessThan
   * @return lessThan
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LESS_THAN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LessThanCondition getLessThan() {
    return lessThan;
  }


  @JsonProperty(value = JSON_PROPERTY_LESS_THAN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLessThan(@jakarta.annotation.Nullable LessThanCondition lessThan) {
    this.lessThan = lessThan;
  }


  public IfAction lessThanOrEquals(@jakarta.annotation.Nullable LessThanOrEqualsCondition lessThanOrEquals) {
    this.lessThanOrEquals = lessThanOrEquals;
    return this;
  }

  /**
   * Get lessThanOrEquals
   * @return lessThanOrEquals
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LESS_THAN_OR_EQUALS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LessThanOrEqualsCondition getLessThanOrEquals() {
    return lessThanOrEquals;
  }


  @JsonProperty(value = JSON_PROPERTY_LESS_THAN_OR_EQUALS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLessThanOrEquals(@jakarta.annotation.Nullable LessThanOrEqualsCondition lessThanOrEquals) {
    this.lessThanOrEquals = lessThanOrEquals;
  }


  public IfAction between(@jakarta.annotation.Nullable BetweenCondition between) {
    this.between = between;
    return this;
  }

  /**
   * Get between
   * @return between
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_BETWEEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public BetweenCondition getBetween() {
    return between;
  }


  @JsonProperty(value = JSON_PROPERTY_BETWEEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setBetween(@jakarta.annotation.Nullable BetweenCondition between) {
    this.between = between;
  }


  public IfAction changes(@jakarta.annotation.Nullable ChangesCondition changes) {
    this.changes = changes;
    return this;
  }

  /**
   * Get changes
   * @return changes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CHANGES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ChangesCondition getChanges() {
    return changes;
  }


  @JsonProperty(value = JSON_PROPERTY_CHANGES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setChanges(@jakarta.annotation.Nullable ChangesCondition changes) {
    this.changes = changes;
  }


  public IfAction remains(@jakarta.annotation.Nullable RemainsCondition remains) {
    this.remains = remains;
    return this;
  }

  /**
   * Get remains
   * @return remains
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_REMAINS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RemainsCondition getRemains() {
    return remains;
  }


  @JsonProperty(value = JSON_PROPERTY_REMAINS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRemains(@jakarta.annotation.Nullable RemainsCondition remains) {
    this.remains = remains;
  }


  public IfAction was(@jakarta.annotation.Nullable WasCondition was) {
    this.was = was;
    return this;
  }

  /**
   * Get was
   * @return was
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_WAS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WasCondition getWas() {
    return was;
  }


  @JsonProperty(value = JSON_PROPERTY_WAS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWas(@jakarta.annotation.Nullable WasCondition was) {
    this.was = was;
  }


  public IfAction then(@jakarta.annotation.Nullable List<Action> then) {
    this.then = then;
    return this;
  }

  public IfAction addThenItem(Action thenItem) {
    if (this.then == null) {
      this.then = new ArrayList<>();
    }
    this.then.add(thenItem);
    return this;
  }

  /**
   * Get then
   * @return then
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_THEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Action> getThen() {
    return then;
  }


  @JsonProperty(value = JSON_PROPERTY_THEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setThen(@jakarta.annotation.Nullable List<Action> then) {
    this.then = then;
  }


  public IfAction _else(@jakarta.annotation.Nullable List<Action> _else) {
    this._else = _else;
    return this;
  }

  public IfAction addElseItem(Action _elseItem) {
    if (this._else == null) {
      this._else = new ArrayList<>();
    }
    this._else.add(_elseItem);
    return this;
  }

  /**
   * Get _else
   * @return _else
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ELSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Action> getElse() {
    return _else;
  }


  @JsonProperty(value = JSON_PROPERTY_ELSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setElse(@jakarta.annotation.Nullable List<Action> _else) {
    this._else = _else;
  }


  public IfAction sequence(@jakarta.annotation.Nullable IfActionSequence sequence) {
    this.sequence = sequence;
    return this;
  }

  /**
   * Get sequence
   * @return sequence
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SEQUENCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IfActionSequence getSequence() {
    return sequence;
  }


  @JsonProperty(value = JSON_PROPERTY_SEQUENCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSequence(@jakarta.annotation.Nullable IfActionSequence sequence) {
    this.sequence = sequence;
  }


  /**
   * Return true if this IfAction object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IfAction ifAction = (IfAction) o;
    return Objects.equals(this.and, ifAction.and) &&
        Objects.equals(this.or, ifAction.or) &&
        Objects.equals(this.not, ifAction.not) &&
        Objects.equals(this.equals, ifAction.equals) &&
        Objects.equals(this.greaterThan, ifAction.greaterThan) &&
        Objects.equals(this.greaterThanOrEquals, ifAction.greaterThanOrEquals) &&
        Objects.equals(this.lessThan, ifAction.lessThan) &&
        Objects.equals(this.lessThanOrEquals, ifAction.lessThanOrEquals) &&
        Objects.equals(this.between, ifAction.between) &&
        Objects.equals(this.changes, ifAction.changes) &&
        Objects.equals(this.remains, ifAction.remains) &&
        Objects.equals(this.was, ifAction.was) &&
        Objects.equals(this.then, ifAction.then) &&
        Objects.equals(this._else, ifAction._else) &&
        Objects.equals(this.sequence, ifAction.sequence);
  }

  @Override
  public int hashCode() {
    return Objects.hash(and, or, not, equals, greaterThan, greaterThanOrEquals, lessThan, lessThanOrEquals, between, changes, remains, was, then, _else, sequence);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IfAction {\n");
    sb.append("    and: ").append(toIndentedString(and)).append("\n");
    sb.append("    or: ").append(toIndentedString(or)).append("\n");
    sb.append("    not: ").append(toIndentedString(not)).append("\n");
    sb.append("    equals: ").append(toIndentedString(equals)).append("\n");
    sb.append("    greaterThan: ").append(toIndentedString(greaterThan)).append("\n");
    sb.append("    greaterThanOrEquals: ").append(toIndentedString(greaterThanOrEquals)).append("\n");
    sb.append("    lessThan: ").append(toIndentedString(lessThan)).append("\n");
    sb.append("    lessThanOrEquals: ").append(toIndentedString(lessThanOrEquals)).append("\n");
    sb.append("    between: ").append(toIndentedString(between)).append("\n");
    sb.append("    changes: ").append(toIndentedString(changes)).append("\n");
    sb.append("    remains: ").append(toIndentedString(remains)).append("\n");
    sb.append("    was: ").append(toIndentedString(was)).append("\n");
    sb.append("    then: ").append(toIndentedString(then)).append("\n");
    sb.append("    _else: ").append(toIndentedString(_else)).append("\n");
    sb.append("    sequence: ").append(toIndentedString(sequence)).append("\n");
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

