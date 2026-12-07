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
import com.smartthings.model.AlternativeItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 * SliderWithAvailableSize
 */
@JsonPropertyOrder({
  SliderWithAvailableSize.JSON_PROPERTY_RANGE,
  SliderWithAvailableSize.JSON_PROPERTY_STEP,
  SliderWithAvailableSize.JSON_PROPERTY_UNIT,
  SliderWithAvailableSize.JSON_PROPERTY_SUPPORTED_VALUES,
  SliderWithAvailableSize.JSON_PROPERTY_ALTERNATIVES,
  SliderWithAvailableSize.JSON_PROPERTY_COMMAND,
  SliderWithAvailableSize.JSON_PROPERTY_ARGUMENT_TYPE,
  SliderWithAvailableSize.JSON_PROPERTY_VALUE,
  SliderWithAvailableSize.JSON_PROPERTY_VALUE_TYPE,
  SliderWithAvailableSize.JSON_PROPERTY_AVAILABLE_SIZES
})
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.27.0")
public class SliderWithAvailableSize {
  public static final String JSON_PROPERTY_RANGE = "range";
  @jakarta.annotation.Nonnull
  private List<Double> range = new ArrayList<>();

  public static final String JSON_PROPERTY_STEP = "step";
  @jakarta.annotation.Nullable
  private Double step = 1d;

  public static final String JSON_PROPERTY_UNIT = "unit";
  @jakarta.annotation.Nullable
  private String unit;

  public static final String JSON_PROPERTY_SUPPORTED_VALUES = "supportedValues";
  @jakarta.annotation.Nullable
  private String supportedValues;

  public static final String JSON_PROPERTY_ALTERNATIVES = "alternatives";
  @jakarta.annotation.Nullable
  private List<AlternativeItem> alternatives = new ArrayList<>();

  public static final String JSON_PROPERTY_COMMAND = "command";
  @jakarta.annotation.Nonnull
  private String command;

  public static final String JSON_PROPERTY_ARGUMENT_TYPE = "argumentType";
  @jakarta.annotation.Nullable
  private String argumentType;

  public static final String JSON_PROPERTY_VALUE = "value";
  @jakarta.annotation.Nullable
  private String value;

  public static final String JSON_PROPERTY_VALUE_TYPE = "valueType";
  @jakarta.annotation.Nullable
  private String valueType;

  /**
   * Gets or Sets availableSizes
   */
  public enum AvailableSizesEnum {
    _4X1(String.valueOf("4x1")),
    
    _4X2(String.valueOf("4x2"));

    private String value;

    AvailableSizesEnum(String value) {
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
    public static AvailableSizesEnum fromValue(String value) {
      for (AvailableSizesEnum b : AvailableSizesEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  public static final String JSON_PROPERTY_AVAILABLE_SIZES = "availableSizes";
  @jakarta.annotation.Nullable
  private List<AvailableSizesEnum> availableSizes = new ArrayList<>();

  public SliderWithAvailableSize() { 
  }

  public SliderWithAvailableSize range(@jakarta.annotation.Nonnull List<Double> range) {
    this.range = range;
    return this;
  }

  public SliderWithAvailableSize addRangeItem(Double rangeItem) {
    if (this.range == null) {
      this.range = new ArrayList<>();
    }
    this.range.add(rangeItem);
    return this;
  }

  /**
   * The inclusive range of a numeric value or bounds of a string depending on the data type it is applied to.
   * @return range
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RANGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<Double> getRange() {
    return range;
  }


  @JsonProperty(value = JSON_PROPERTY_RANGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRange(@jakarta.annotation.Nonnull List<Double> range) {
    this.range = range;
  }


  public SliderWithAvailableSize step(@jakarta.annotation.Nullable Double step) {
    this.step = step;
    return this;
  }

  /**
   * The incremental step that increases or decreases for numeric values.
   * @return step
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_STEP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getStep() {
    return step;
  }


  @JsonProperty(value = JSON_PROPERTY_STEP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStep(@jakarta.annotation.Nullable Double step) {
    this.step = step;
  }


  public SliderWithAvailableSize unit(@jakarta.annotation.Nullable String unit) {
    this.unit = unit;
    return this;
  }

  /**
   * Unit value. Can be either a device state reference in the format &#x60;{attribute}.unit&#x60; (e.g., &#x60;level.unit&#x60;) or a literal unit value (e.g., &#x60;%&#x60;, &#x60;dB&#x60;).
   * @return unit
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_UNIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUnit() {
    return unit;
  }


  @JsonProperty(value = JSON_PROPERTY_UNIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUnit(@jakarta.annotation.Nullable String unit) {
    this.unit = unit;
  }


  public SliderWithAvailableSize supportedValues(@jakarta.annotation.Nullable String supportedValues) {
    this.supportedValues = supportedValues;
    return this;
  }

  /**
   * To specify an attribute path that has a dynamic numeric constraint. The constraint can be updated in real-time to reflect changing values and ranges.
   * @return supportedValues
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SUPPORTED_VALUES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSupportedValues() {
    return supportedValues;
  }


  @JsonProperty(value = JSON_PROPERTY_SUPPORTED_VALUES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSupportedValues(@jakarta.annotation.Nullable String supportedValues) {
    this.supportedValues = supportedValues;
  }


  public SliderWithAvailableSize alternatives(@jakarta.annotation.Nullable List<AlternativeItem> alternatives) {
    this.alternatives = alternatives;
    return this;
  }

  public SliderWithAvailableSize addAlternativesItem(AlternativeItem alternativesItem) {
    if (this.alternatives == null) {
      this.alternatives = new ArrayList<>();
    }
    this.alternatives.add(alternativesItem);
    return this;
  }

  /**
   * A collection of strings that can replace the attribute value in the &#x60;label&#x60; or &#x60;value&#x60; or &#x60;unit&#x60;. Must be human-readable for the UI client to display.
   * @return alternatives
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ALTERNATIVES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AlternativeItem> getAlternatives() {
    return alternatives;
  }


  @JsonProperty(value = JSON_PROPERTY_ALTERNATIVES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAlternatives(@jakarta.annotation.Nullable List<AlternativeItem> alternatives) {
    this.alternatives = alternatives;
  }


  public SliderWithAvailableSize command(@jakarta.annotation.Nonnull String command) {
    this.command = command;
    return this;
  }

  /**
   * The command which will send the value of the slider as an argument
   * @return command
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_COMMAND, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCommand() {
    return command;
  }


  @JsonProperty(value = JSON_PROPERTY_COMMAND, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCommand(@jakarta.annotation.Nonnull String command) {
    this.command = command;
  }


  public SliderWithAvailableSize argumentType(@jakarta.annotation.Nullable String argumentType) {
    this.argumentType = argumentType;
    return this;
  }

  /**
   * The data type of the &#x60;argument&#x60;. The data type is automatically assigned from the given capability definition.
   * @return argumentType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ARGUMENT_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getArgumentType() {
    return argumentType;
  }


  @JsonProperty(value = JSON_PROPERTY_ARGUMENT_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setArgumentType(@jakarta.annotation.Nullable String argumentType) {
    this.argumentType = argumentType;
  }


  public SliderWithAvailableSize value(@jakarta.annotation.Nullable String value) {
    this.value = value;
    return this;
  }

  /**
   * Notation which indicates the value of an attribute
   * @return value
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VALUE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getValue() {
    return value;
  }


  @JsonProperty(value = JSON_PROPERTY_VALUE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setValue(@jakarta.annotation.Nullable String value) {
    this.value = value;
  }


  public SliderWithAvailableSize valueType(@jakarta.annotation.Nullable String valueType) {
    this.valueType = valueType;
    return this;
  }

  /**
   * The data type of the &#x60;value&#x60;. The data type is automatically assigned from the given capability definition.
   * @return valueType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VALUE_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getValueType() {
    return valueType;
  }


  @JsonProperty(value = JSON_PROPERTY_VALUE_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setValueType(@jakarta.annotation.Nullable String valueType) {
    this.valueType = valueType;
  }


  public SliderWithAvailableSize availableSizes(@jakarta.annotation.Nullable List<AvailableSizesEnum> availableSizes) {
    this.availableSizes = availableSizes;
    return this;
  }

  public SliderWithAvailableSize addAvailableSizesItem(AvailableSizesEnum availableSizesItem) {
    if (this.availableSizes == null) {
      this.availableSizes = new ArrayList<>();
    }
    this.availableSizes.add(availableSizesItem);
    return this;
  }

  /**
   * To specify the available sizes of UI component to display this item in panel. The notation of &#x60;size&#x60; is the combination of width and height.(&#x60;width x height&#x60;) The range of width value is from 1 to 4 and height value is from 1 to 2. The bigger size value, the more space it occupies in the panel.
   * @return availableSizes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_AVAILABLE_SIZES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AvailableSizesEnum> getAvailableSizes() {
    return availableSizes;
  }


  @JsonProperty(value = JSON_PROPERTY_AVAILABLE_SIZES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAvailableSizes(@jakarta.annotation.Nullable List<AvailableSizesEnum> availableSizes) {
    this.availableSizes = availableSizes;
  }


  /**
   * Return true if this sliderWithAvailableSize object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SliderWithAvailableSize sliderWithAvailableSize = (SliderWithAvailableSize) o;
    return Objects.equals(this.range, sliderWithAvailableSize.range) &&
        Objects.equals(this.step, sliderWithAvailableSize.step) &&
        Objects.equals(this.unit, sliderWithAvailableSize.unit) &&
        Objects.equals(this.supportedValues, sliderWithAvailableSize.supportedValues) &&
        Objects.equals(this.alternatives, sliderWithAvailableSize.alternatives) &&
        Objects.equals(this.command, sliderWithAvailableSize.command) &&
        Objects.equals(this.argumentType, sliderWithAvailableSize.argumentType) &&
        Objects.equals(this.value, sliderWithAvailableSize.value) &&
        Objects.equals(this.valueType, sliderWithAvailableSize.valueType) &&
        Objects.equals(this.availableSizes, sliderWithAvailableSize.availableSizes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(range, step, unit, supportedValues, alternatives, command, argumentType, value, valueType, availableSizes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SliderWithAvailableSize {\n");
    sb.append("    range: ").append(toIndentedString(range)).append("\n");
    sb.append("    step: ").append(toIndentedString(step)).append("\n");
    sb.append("    unit: ").append(toIndentedString(unit)).append("\n");
    sb.append("    supportedValues: ").append(toIndentedString(supportedValues)).append("\n");
    sb.append("    alternatives: ").append(toIndentedString(alternatives)).append("\n");
    sb.append("    command: ").append(toIndentedString(command)).append("\n");
    sb.append("    argumentType: ").append(toIndentedString(argumentType)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
    sb.append("    valueType: ").append(toIndentedString(valueType)).append("\n");
    sb.append("    availableSizes: ").append(toIndentedString(availableSizes)).append("\n");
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

