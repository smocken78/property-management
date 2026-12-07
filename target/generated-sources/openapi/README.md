# openapi-java-client

SmartThings API

- API version: 1.0-PREVIEW

- Generator version: 7.27.0

# Overview

This is the reference documentation for the SmartThings API.

The SmartThings API, a RESTful API, provides a method for your integration to communicate with the SmartThings Platform. The API is the core of the platform. It is used to control devices, create Automations, manage Locations, retrieve user and device information; if you want to communicate with the SmartThings platform, you’ll be using the SmartThings API. All responses are sent as [JSON](http://www.json.org/).

The SmartThings API consists of several endpoints, including Rules, Locations, Devices, and more. Even though each of these endpoints are not standalone APIs, you may hear them referred to as such. For example, the Rules API is used to build Automations.

# Authentication

Before using the SmartThings API, you’ll need to obtain an Authorization Token. All SmartThings resources are protected with [OAuth 2.0 Bearer Tokens](https://tools.ietf.org/html/rfc6750#section-2.1) sent on the request as an `Authorization: Bearer <TOKEN>` header. Operations require specific OAuth scopes that specify the exact permissions authorized by the user.

## Authorization token types

There are two types of tokens:
  * SmartApp tokens
  * Personal access tokens (PAT).

### SmartApp tokens

SmartApp tokens are used to communicate between third-party integrations, or SmartApps, and the SmartThings API.
When a SmartApp is called by the SmartThings platform, it is sent an authorization token that can be used to interact with the SmartThings API.

### Personal access tokens

Personal access tokens are used to authorize interaction with the API for non-SmartApp use cases. When creating personal access tokens, you can specifiy the permissions granted to the token. These permissions define the OAuth2 scopes for the personal access token.

Personal access tokens can be created and managed on the [personal access tokens page](https://account.smartthings.com/tokens).

## OAuth2 scopes

Operations may be protected by one or more OAuth security schemes, which specify the required permissions.
Each scope for a given scheme is required.
If multiple schemes are specified (uncommon), you may use either scheme.

SmartApp token scopes are derived from the permissions requested by the SmartApp and granted by the end-user during installation.
Personal access token scopes are associated with the specific permissions authorized when the token is created.

Scopes are generally in the form `permission:entity-type:entity-id`.

**An `*` used for the `entity-id` specifies that the permission may be applied to all entities that the token type has access to, or may be replaced with a specific ID.**

For more information about authorization and permissions, visit the [Authorization section](https://developer.smartthings.com/docs/getting-started/authorization-and-permissions) in the SmartThings documentation.

<!-- ReDoc-Inject: <security-definitions> -->

# Errors

The SmartThings API uses conventional HTTP response codes to indicate the success or failure of a request.

In general:

* A `2XX` response code indicates success
* A `4XX` response code indicates an error given the inputs for the request
* A `5XX` response code indicates a failure on the SmartThings platform

API errors will contain a JSON response body with more information about the error:

```json
{
  \"requestId\": \"031fec1a-f19f-470a-a7da-710569082846\"
  \"error\": {
    \"code\": \"ConstraintViolationError\",
    \"message\": \"Validation errors occurred while process your request.\",
    \"details\": [
      { \"code\": \"PatternError\", \"target\": \"latitude\", \"message\": \"Invalid format.\" },
      { \"code\": \"SizeError\", \"target\": \"name\", \"message\": \"Too small.\" },
      { \"code\": \"SizeError\", \"target\": \"description\", \"message\": \"Too big.\" }
    ]
  }
}
```

## Error Response Body

The error response attributes are:

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| requestId | String | No | A request identifier that can be used to correlate an error to additional logging on the SmartThings servers.
| error | Error | **Yes** | The Error object, documented below.

## Error Object

The Error object contains the following attributes:

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| code | String | **Yes** | A SmartThings-defined error code that serves as a more specific indicator of the error than the HTTP error code specified in the response. See [SmartThings Error Codes](#section/Errors/SmartThings-Error-Codes) for more information.
| message | String | **Yes** | A description of the error, intended to aid debugging of error responses.
| target | String | No | The target of the error. For example, this could be the name of the property that caused the error.
| details | Error[] | No | An array of Error objects that typically represent distinct, related errors that occurred during the request. As an optional attribute, this may be null or an empty array.

## Standard HTTP Error Codes

The following table lists the most common HTTP error responses:

| Code | Name | Description |
| --- | --- | --- |
| 400 | Bad Request | The client has issued an invalid request. This is commonly used to specify validation errors in a request payload.
| 401 | Unauthorized | Authorization for the API is required, but the request has not been authenticated.
| 403 | Forbidden | The request has been authenticated but does not have appropriate permissions, or a requested resource is not found.
| 404 | Not Found | The requested path does not exist.
| 406 | Not Acceptable | The client has requested a MIME type via the Accept header for a value not supported by the server.
| 415 | Unsupported Media Type | The client has defined a contentType header that is not supported by the server.
| 422 | Unprocessable Entity | The client has made a valid request, but the server cannot process it. This is often used for APIs for which certain limits have been exceeded.
| 429 | Too Many Requests | The client has exceeded the number of requests allowed for a given time window.
| 500 | Internal Server Error | An unexpected error on the SmartThings servers has occurred. These errors are generally rare.
| 501 | Not Implemented | The client request was valid and understood by the server, but the requested feature has yet to be implemented. These errors are generally rare.

## SmartThings Error Codes

SmartThings specifies several standard custom error codes.
These provide more information than the standard HTTP error response codes.
The following table lists the standard SmartThings error codes and their descriptions:

| Code | Typical HTTP Status Codes | Description |
| --- | --- | --- |
| PatternError | 400, 422 | The client has provided input that does not match the expected pattern.
| ConstraintViolationError | 422 | The client has provided input that has violated one or more constraints.
| NotNullError | 422 | The client has provided a null input for a field that is required to be non-null.
| NullError | 422 | The client has provided an input for a field that is required to be null.
| NotEmptyError | 422 | The client has provided an empty input for a field that is required to be non-empty.
| SizeError | 400, 422 | The client has provided a value that does not meet size restrictions.
| Unexpected Error | 500 | A non-recoverable error condition has occurred. A problem occurred on the SmartThings server that is no fault of the client.
| UnprocessableEntityError | 422 | The client has sent a malformed request body.
| TooManyRequestError | 429 | The client issued too many requests too quickly.
| LimitError | 422 | The client has exceeded certain limits an API enforces.
| UnsupportedOperationError | 400, 422 | The client has issued a request to a feature that currently isn't supported by the SmartThings platform. These errors are generally rare.

## Custom Error Codes

An API may define its own error codes where appropriate.
Custom error codes are documented in each API endpoint's documentation section.

# Warnings
The SmartThings API issues warning messages via standard HTTP Warning headers. These messages do not represent a request failure, but provide additional information that the requester might want to act upon.
For example, a warning will be issued if you are using an old API version.

# API Versions

The SmartThings API supports both path and header-based versioning.
The following are equivalent:

- https://api.smartthings.com/v1/locations
- https://api.smartthings.com/locations with header `Accept: application/vnd.smartthings+json;v=1`

Currently, only version 1 is available.

# Paging

Operations that return a list of objects return a paginated response.
The `_links` object contains the items returned, and links to the next and previous result page, if applicable.

```json
{
  \"items\": [
    {
      \"locationId\": \"6b3d1909-1e1c-43ec-adc2-5f941de4fbf9\",
      \"name\": \"Home\"
    },
    {
      \"locationId\": \"6b3d1909-1e1c-43ec-adc2-5f94d6g4fbf9\",
      \"name\": \"Work\"
    }
    ....
  ],
  \"_links\": {
    \"next\": {
      \"href\": \"https://api.smartthings.com/v1/locations?page=3\"
    },
    \"previous\": {
      \"href\": \"https://api.smartthings.com/v1/locations?page=1\"
    }
  }
}
```

# Allowed Permissions

The response payload to a request for a SmartThings entity (e.g. a location or a device) may contain an
`allowed` list property.  This list contains strings called **action identifiers** (such as `w:locations`)
that provide information about what actions are permitted by the user's token on that entity at the time the request was
processed.

The action identifiers are defined in the API documentation for the 200 response of the particular endpoint queried.
For each documented action identifier (e.g. `w:locations`), you will find a description of the user action
(e.g. \"edit the name of the location\") associated with that identifier. The endpoint documentation will contain a
complete list of the action identifiers that may appear in the allowed list property.

If the `allowed` list property is present in the response payload:
* the user action documented for an action identifier present in the list is permitted for the user on the entity at the time the request is processed
* the user action documented for an action identifier **not** present in the list is **not** permitted to the user on the entity at the time the request is processed

If the `allowed` list property is **not** present or has a `null` value in the response payload, then the response provides **no information**
about any user actions being permissible except that the user has permission to view the returned entity.

The response provides **no information** about the permissibility of user actions that are not specifically mentioned
in the documentation for the particular endpoint.

The table below is a high-level guide to interpreting action identifiers.  It does not indicate
that any given endpoint will document or return any of the action identifiers listed below.
Remember that the endpoint API documentation is the final source of truth for interpreting action identifiers in a response payload.

| Action Identifier Format | Examples | Meaning |
| --- | --- | --- |
| `w:grant:`\\<grant type> | `w:grant:share` on a location payload | User may **bestow** the grant type on the entity to another user (e.g. through an invitation.) |
| `r:`\\<child type> | `r:devices` on a location payload | User may **list and view** child type entities of the returned entity.  NOTE: there may be finer-grained controls on the child type entities. |
| `l:`\\<child type> | `l:devices` on a location payload | User may **list and summarize** child type entities of the returned entity.  NOTE: there may be finer-grained controls on the child type entities.  This is weaker than `r:`\\<child type> and rarely used. |
| `w:`\\<child type> | `w:devices` on a location payload | User may **create** entities of the child type as children of the returned entity. |
| `x:`\\<child type> | `x:devices` on a location payload | User may **execute commands** on child type entities of the returned entity.  NOTE: there may be finer-grained controls on the child type entities. |
| `r:`\\<entity type> | `r:locations` on a location payload | This will only be returned in a list/summary response and only in a case when the list/summary is designed not to show all the details of the entity. |
| `w:`\\<entity type> | `w:locations` on a location payload<br/>`w:devices` on a device payload | User may **edit** specifically-documented properties of the returned entity. |
| `x:`\\<entity type> | `x:devices` on a device payload | user may **execute commands** on the returned entity.  NOTE: there may be finer-grained controls on the children of the entity. |
| `d:`\\<entity type> | `d:locations` on a location payload | User may **delete** the returned entity. |
| `r:`\\<entity type>`:`\\<attribute group> | `r:locations:currentmode` on a location payload | User may **view** the specified (and clearly-documented) attribute or attribute group of the returned entity. |
| `w:`\\<entity type>`:`\\<attribute group> | `w:locations:geo` on a location payload | User may **edit** the specified (and clearly-documented) attribute or attribute group of the returned entity. |
| `x:`\\<entity type>`:`\\<attribute group> | `x:devices:switch` on a device payload | User may **execute commands** on the specified (and clearly-documented) attribute or attribute group of the returned entity. |

# Localization

Some SmartThings APIs support localization.
Specific information regarding localization endpoints are documented in the API itself.
However, the following applies to all endpoints that support localization.

## Fallback Patterns

When making a request with the `Accept-Language` header, the following fallback pattern is observed:
1. Response will be translated with exact locale tag.
2. If a translation does not exist for the requested language or region, English (en) will be returned.
3. If the requested language exists, but the translation does not exist for the requested region: The requested language will be returned.
  e.g. for zh-HK which is (Chinese)-(Hong Kong), if the region translation for Hong Kong did not exist, Chinese would be returned.

## Accept-Language Header
The format of the `Accept-Language` header follows what is defined in [RFC 7231, section 5.3.5](https://tools.ietf.org/html/rfc7231#section-5.3.5)

## Content-Language
The `Content-Language` header should be set on the response from the server to indicate which translation was given back to the client.
The absense of the header indicates that the server did not recieve a request with the `Accept-Language` header set.



*Automatically generated by the [OpenAPI Generator](https://openapi-generator.tech)*

## Requirements

Building the API client library requires:

1. Java 11+
2. Maven/Gradle

## Installation

To install the API client library to your local Maven repository, simply execute:

```shell
mvn clean install
```

To deploy it to a remote Maven repository instead, configure the settings of the repository and execute:

```shell
mvn clean deploy
```

Refer to the [OSSRH Guide](http://central.sonatype.org/pages/ossrh-guide.html) for more information.

### Maven users

Add this dependency to your project's POM:

```xml
<dependency>
  <groupId>org.openapitools</groupId>
  <artifactId>openapi-java-client</artifactId>
  <version>1.0-PREVIEW</version>
  <scope>compile</scope>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
compile "org.openapitools:openapi-java-client:1.0-PREVIEW"
```

### Others

At first generate the JAR by executing:

```shell
mvn clean package
```

Then manually install the following JARs:

- `target/openapi-java-client-1.0-PREVIEW.jar`
- `target/lib/*.jar`

## Getting Started

Please follow the [installation](#installation) instruction and execute the following Java code:

```java

```

## Documentation for API Endpoints

All URIs are relative to *https://api.smartthings.com/v1*

Class | Method | HTTP request | Description
------------ | ------------- | ------------- | -------------


## Documentation for Models

 - [AcceptSchemaAppInviteResponse](docs/AcceptSchemaAppInviteResponse.md)
 - [Action](docs/Action.md)
 - [ActionExecutionResult](docs/ActionExecutionResult.md)
 - [ActionItem](docs/ActionItem.md)
 - [ActionListItem](docs/ActionListItem.md)
 - [ActionSequence](docs/ActionSequence.md)
 - [ActionsArrayItem](docs/ActionsArrayItem.md)
 - [AlternativeItem](docs/AlternativeItem.md)
 - [ApiOnly](docs/ApiOnly.md)
 - [App](docs/App.md)
 - [AppClassification](docs/AppClassification.md)
 - [AppDeviceDetails](docs/AppDeviceDetails.md)
 - [AppOAuth](docs/AppOAuth.md)
 - [AppSubscription](docs/AppSubscription.md)
 - [AppTargetStatus](docs/AppTargetStatus.md)
 - [AppType](docs/AppType.md)
 - [AppUISettings](docs/AppUISettings.md)
 - [Argument](docs/Argument.md)
 - [ArgumentsForInvokeButton](docs/ArgumentsForInvokeButton.md)
 - [ArmState](docs/ArmState.md)
 - [ArrayOperand](docs/ArrayOperand.md)
 - [AttributeProperties](docs/AttributeProperties.md)
 - [AttributePropertiesData](docs/AttributePropertiesData.md)
 - [AttributePropertiesUnit](docs/AttributePropertiesUnit.md)
 - [AttributeSchema](docs/AttributeSchema.md)
 - [AttributeState](docs/AttributeState.md)
 - [AttributeValue](docs/AttributeValue.md)
 - [Automation](docs/Automation.md)
 - [AutomationAction](docs/AutomationAction.md)
 - [AutomationCondition](docs/AutomationCondition.md)
 - [AutomationForCapability](docs/AutomationForCapability.md)
 - [AutomationForCapabilityActionsInner](docs/AutomationForCapabilityActionsInner.md)
 - [AutomationForCapabilityConditionsInner](docs/AutomationForCapabilityConditionsInner.md)
 - [AutomationListItem](docs/AutomationListItem.md)
 - [AvailabilityCharacteristic](docs/AvailabilityCharacteristic.md)
 - [BaseCapabilityReference](docs/BaseCapabilityReference.md)
 - [BasicChannel](docs/BasicChannel.md)
 - [BasicCondition](docs/BasicCondition.md)
 - [BasicPlusActionsInner](docs/BasicPlusActionsInner.md)
 - [BasicPlusCamera](docs/BasicPlusCamera.md)
 - [BasicPlusCameraImage](docs/BasicPlusCameraImage.md)
 - [BasicPlusCameraOverlayIconsInner](docs/BasicPlusCameraOverlayIconsInner.md)
 - [BasicPlusItem](docs/BasicPlusItem.md)
 - [BasicPlusItemBase](docs/BasicPlusItemBase.md)
 - [BasicPlusItemForPresentation](docs/BasicPlusItemForPresentation.md)
 - [BasicPlusLight](docs/BasicPlusLight.md)
 - [BasicPlusLightColorControl](docs/BasicPlusLightColorControl.md)
 - [BasicPlusLightColorControlColor](docs/BasicPlusLightColorControlColor.md)
 - [BasicPlusProgressBarsBarItem](docs/BasicPlusProgressBarsBarItem.md)
 - [BasicPlusProgressBarsInner](docs/BasicPlusProgressBarsInner.md)
 - [BasicPlusProgressBarsStateItem](docs/BasicPlusProgressBarsStateItem.md)
 - [BasicPlusStateBoardColors](docs/BasicPlusStateBoardColors.md)
 - [BasicPlusStateBoardItem](docs/BasicPlusStateBoardItem.md)
 - [BasicPlusTv](docs/BasicPlusTv.md)
 - [BasicPlusTvChannel](docs/BasicPlusTvChannel.md)
 - [BasicPlusTvChannelCommand](docs/BasicPlusTvChannelCommand.md)
 - [BasicPlusTvDirectionalPad](docs/BasicPlusTvDirectionalPad.md)
 - [BasicPlusTvDirectionalPadCommand](docs/BasicPlusTvDirectionalPadCommand.md)
 - [BasicPlusTvVolume](docs/BasicPlusTvVolume.md)
 - [BasicPlusTvVolumeCommand](docs/BasicPlusTvVolumeCommand.md)
 - [BehaviorAbnormalExecutionResult](docs/BehaviorAbnormalExecutionResult.md)
 - [BetweenCondition](docs/BetweenCondition.md)
 - [BleD2DDeviceDetails](docs/BleD2DDeviceDetails.md)
 - [ButtonForTv](docs/ButtonForTv.md)
 - [Capability](docs/Capability.md)
 - [CapabilityAttribute](docs/CapabilityAttribute.md)
 - [CapabilityAttributeEnumCommandsInner](docs/CapabilityAttributeEnumCommandsInner.md)
 - [CapabilityCommand](docs/CapabilityCommand.md)
 - [CapabilityConfiguration](docs/CapabilityConfiguration.md)
 - [CapabilityConfigurationValue](docs/CapabilityConfigurationValue.md)
 - [CapabilityKey](docs/CapabilityKey.md)
 - [CapabilityKeyWithComponent](docs/CapabilityKeyWithComponent.md)
 - [CapabilityLocaleLocalizations](docs/CapabilityLocaleLocalizations.md)
 - [CapabilityLocalization](docs/CapabilityLocalization.md)
 - [CapabilityLocalizationAttributesValue](docs/CapabilityLocalizationAttributesValue.md)
 - [CapabilityLocalizationAttributesValueI18nValueValue](docs/CapabilityLocalizationAttributesValueI18nValueValue.md)
 - [CapabilityLocalizationCommandsValue](docs/CapabilityLocalizationCommandsValue.md)
 - [CapabilityLocalizationCommandsValueArgumentsValue](docs/CapabilityLocalizationCommandsValueArgumentsValue.md)
 - [CapabilityLocalizationCommandsValueArgumentsValueI18nValue](docs/CapabilityLocalizationCommandsValueArgumentsValueI18nValue.md)
 - [CapabilityPresentation](docs/CapabilityPresentation.md)
 - [CapabilityPresentationForPUT](docs/CapabilityPresentationForPUT.md)
 - [CapabilityReference](docs/CapabilityReference.md)
 - [CapabilityReferenceRequest](docs/CapabilityReferenceRequest.md)
 - [CapabilitySubscriptionDetail](docs/CapabilitySubscriptionDetail.md)
 - [CapabilitySummary](docs/CapabilitySummary.md)
 - [CapabilityValue](docs/CapabilityValue.md)
 - [CapabilityValueForDashboardState](docs/CapabilityValueForDashboardState.md)
 - [CapabilityValueForPanel](docs/CapabilityValueForPanel.md)
 - [CapabilityValueOptions](docs/CapabilityValueOptions.md)
 - [ChangeModeRequest](docs/ChangeModeRequest.md)
 - [ChangesCondition](docs/ChangesCondition.md)
 - [ChannelType](docs/ChannelType.md)
 - [CheckSchemaAppInviteAcceptanceResponse](docs/CheckSchemaAppInviteAcceptanceResponse.md)
 - [Clusters](docs/Clusters.md)
 - [CommandAction](docs/CommandAction.md)
 - [CommandActionExecutionResult](docs/CommandActionExecutionResult.md)
 - [CommandClasses](docs/CommandClasses.md)
 - [CommandExecutionResult](docs/CommandExecutionResult.md)
 - [CommandMapping](docs/CommandMapping.md)
 - [CommandMappings](docs/CommandMappings.md)
 - [CommandResult](docs/CommandResult.md)
 - [CommandSequence](docs/CommandSequence.md)
 - [CommandStatus](docs/CommandStatus.md)
 - [CommandsForInvokeButton](docs/CommandsForInvokeButton.md)
 - [CommandsForInvokeButtonCommand](docs/CommandsForInvokeButtonCommand.md)
 - [CommandsForInvokeButtonCommandConfirmation](docs/CommandsForInvokeButtonCommandConfirmation.md)
 - [Condition](docs/Condition.md)
 - [ConditionAggregationMode](docs/ConditionAggregationMode.md)
 - [ConfigEntry](docs/ConfigEntry.md)
 - [ConvertedTTS](docs/ConvertedTTS.md)
 - [CreateCapabilityPresentationRequest](docs/CreateCapabilityPresentationRequest.md)
 - [CreateCapabilityRequest](docs/CreateCapabilityRequest.md)
 - [CreateDeviceConfigRequest](docs/CreateDeviceConfigRequest.md)
 - [CreateDeviceConfigWithProfileIdRequest](docs/CreateDeviceConfigWithProfileIdRequest.md)
 - [CreateDeviceProfileRequest](docs/CreateDeviceProfileRequest.md)
 - [CreateInstalledAppEventsRequest](docs/CreateInstalledAppEventsRequest.md)
 - [CreateLocationRequest](docs/CreateLocationRequest.md)
 - [CreateLocationResponse](docs/CreateLocationResponse.md)
 - [CreateModeRequest](docs/CreateModeRequest.md)
 - [CreateModeResponse](docs/CreateModeResponse.md)
 - [CreateOrUpdateApiOnlyRequest](docs/CreateOrUpdateApiOnlyRequest.md)
 - [CreateProfileDeviceConfigRequest](docs/CreateProfileDeviceConfigRequest.md)
 - [CreateProfileDeviceConfigRequestAutomation](docs/CreateProfileDeviceConfigRequestAutomation.md)
 - [CreateProfileDeviceConfigRequestDashboard](docs/CreateProfileDeviceConfigRequestDashboard.md)
 - [CreateRoomRequest](docs/CreateRoomRequest.md)
 - [CreateRoomResponse](docs/CreateRoomResponse.md)
 - [CreateRoomResponseIndoorMap](docs/CreateRoomResponseIndoorMap.md)
 - [CreateSchemaAppInviteRequest](docs/CreateSchemaAppInviteRequest.md)
 - [CreateSchemaAppInviteResponse](docs/CreateSchemaAppInviteResponse.md)
 - [CreateSmartAppRequest](docs/CreateSmartAppRequest.md)
 - [CreateSmartAppResponse](docs/CreateSmartAppResponse.md)
 - [Creator](docs/Creator.md)
 - [CronSchedule](docs/CronSchedule.md)
 - [Dashboard](docs/Dashboard.md)
 - [DashboardCardLifecycle](docs/DashboardCardLifecycle.md)
 - [DashboardForCapability](docs/DashboardForCapability.md)
 - [DateOperand](docs/DateOperand.md)
 - [DateReference](docs/DateReference.md)
 - [DateTimeOperand](docs/DateTimeOperand.md)
 - [DayOfWeek](docs/DayOfWeek.md)
 - [DeleteInstalledAppResponse](docs/DeleteInstalledAppResponse.md)
 - [DescriptionItem](docs/DescriptionItem.md)
 - [DescriptionsInAutomation](docs/DescriptionsInAutomation.md)
 - [DetailViewForCapabilityInner](docs/DetailViewForCapabilityInner.md)
 - [DetailViewItem](docs/DetailViewItem.md)
 - [DetailViewListItem](docs/DetailViewListItem.md)
 - [DetailedChannel](docs/DetailedChannel.md)
 - [Device](docs/Device.md)
 - [DeviceCapabilityReference](docs/DeviceCapabilityReference.md)
 - [DeviceCapabilityStatus](docs/DeviceCapabilityStatus.md)
 - [DeviceCategory](docs/DeviceCategory.md)
 - [DeviceCommand](docs/DeviceCommand.md)
 - [DeviceCommandsRequest](docs/DeviceCommandsRequest.md)
 - [DeviceCommandsResponse](docs/DeviceCommandsResponse.md)
 - [DeviceComponent](docs/DeviceComponent.md)
 - [DeviceComponentRequest](docs/DeviceComponentRequest.md)
 - [DeviceConfig](docs/DeviceConfig.md)
 - [DeviceConfigEntry](docs/DeviceConfigEntry.md)
 - [DeviceConfigEntryBase](docs/DeviceConfigEntryBase.md)
 - [DeviceConfigEntryForDashboardAction](docs/DeviceConfigEntryForDashboardAction.md)
 - [DeviceConfigEntryForDashboardState](docs/DeviceConfigEntryForDashboardState.md)
 - [DeviceConfigEntryForDetailView](docs/DeviceConfigEntryForDetailView.md)
 - [DeviceConfigType](docs/DeviceConfigType.md)
 - [DeviceConfiguration](docs/DeviceConfiguration.md)
 - [DeviceConfigurationAutomation](docs/DeviceConfigurationAutomation.md)
 - [DeviceEventsRequest](docs/DeviceEventsRequest.md)
 - [DeviceGroupType](docs/DeviceGroupType.md)
 - [DeviceHealthDetail](docs/DeviceHealthDetail.md)
 - [DeviceHealthState](docs/DeviceHealthState.md)
 - [DeviceInstallRequest](docs/DeviceInstallRequest.md)
 - [DeviceInstallRequestApp](docs/DeviceInstallRequestApp.md)
 - [DeviceIntegrationProfileKey](docs/DeviceIntegrationProfileKey.md)
 - [DeviceIntegrationType](docs/DeviceIntegrationType.md)
 - [DeviceLifecycleDetail](docs/DeviceLifecycleDetail.md)
 - [DeviceNetworkSecurityLevel](docs/DeviceNetworkSecurityLevel.md)
 - [DeviceOperand](docs/DeviceOperand.md)
 - [DevicePresentation](docs/DevicePresentation.md)
 - [DevicePresentationBody](docs/DevicePresentationBody.md)
 - [DevicePresentationKey](docs/DevicePresentationKey.md)
 - [DeviceProfileBase](docs/DeviceProfileBase.md)
 - [DeviceProfileMigrationStatus](docs/DeviceProfileMigrationStatus.md)
 - [DeviceProfileReference](docs/DeviceProfileReference.md)
 - [DeviceProfileResponse](docs/DeviceProfileResponse.md)
 - [DeviceProfileStatus](docs/DeviceProfileStatus.md)
 - [DeviceRelationship](docs/DeviceRelationship.md)
 - [DeviceRestriction](docs/DeviceRestriction.md)
 - [DeviceResults](docs/DeviceResults.md)
 - [DeviceStateEvent](docs/DeviceStateEvent.md)
 - [DeviceStatus](docs/DeviceStatus.md)
 - [DeviceStatusHealthState](docs/DeviceStatusHealthState.md)
 - [DeviceSubscriptionDetail](docs/DeviceSubscriptionDetail.md)
 - [DossierDevicePresentation](docs/DossierDevicePresentation.md)
 - [DpInfoInner](docs/DpInfoInner.md)
 - [DpInfoInnerArgumentsInner](docs/DpInfoInnerArgumentsInner.md)
 - [DpInfosInner](docs/DpInfosInner.md)
 - [Driver](docs/Driver.md)
 - [DriverChannel](docs/DriverChannel.md)
 - [DriverFingerprint](docs/DriverFingerprint.md)
 - [DriverPermission](docs/DriverPermission.md)
 - [DriverRevision](docs/DriverRevision.md)
 - [DthDeviceDetails](docs/DthDeviceDetails.md)
 - [DynamicListForAutomationAction](docs/DynamicListForAutomationAction.md)
 - [DynamicListForAutomationCondition](docs/DynamicListForAutomationCondition.md)
 - [EdgeChildDeviceDetails](docs/EdgeChildDeviceDetails.md)
 - [EdgeDeviceUpdateRequest](docs/EdgeDeviceUpdateRequest.md)
 - [EdgeDriverSupportedEndpointApps](docs/EdgeDriverSupportedEndpointApps.md)
 - [EdgeDriverSupportedEndpointAppsAppsInner](docs/EdgeDriverSupportedEndpointAppsAppsInner.md)
 - [EmbeddedDeviceConfiguration](docs/EmbeddedDeviceConfiguration.md)
 - [EmptyForPanelItem](docs/EmptyForPanelItem.md)
 - [EmptyWithAvailableSize](docs/EmptyWithAvailableSize.md)
 - [EndpointApp](docs/EndpointApp.md)
 - [EnumSliderForAutomationCondition](docs/EnumSliderForAutomationCondition.md)
 - [EnumSliderForAutomationConditionSupportedOperatorsInner](docs/EnumSliderForAutomationConditionSupportedOperatorsInner.md)
 - [EqualsCondition](docs/EqualsCondition.md)
 - [Error](docs/Error.md)
 - [ErrorResponse](docs/ErrorResponse.md)
 - [EveryAction](docs/EveryAction.md)
 - [ExcludeItemsAttributesInner](docs/ExcludeItemsAttributesInner.md)
 - [ExcludeItemsCommandsInner](docs/ExcludeItemsCommandsInner.md)
 - [ExcludedActionItem](docs/ExcludedActionItem.md)
 - [ExcludedActionItemExcludeInner](docs/ExcludedActionItemExcludeInner.md)
 - [ExcludedActionItemId](docs/ExcludedActionItemId.md)
 - [ExcludedConditionItem](docs/ExcludedConditionItem.md)
 - [ExcludedConditionItemExcludeInner](docs/ExcludedConditionItemExcludeInner.md)
 - [ExcludedConditionItemId](docs/ExcludedConditionItemId.md)
 - [ExcludedDeviceActionConfigEntry](docs/ExcludedDeviceActionConfigEntry.md)
 - [ExcludedDeviceConditionConfigEntry](docs/ExcludedDeviceConditionConfigEntry.md)
 - [ExecutionContext](docs/ExecutionContext.md)
 - [ExecutionResult](docs/ExecutionResult.md)
 - [FingerprintType](docs/FingerprintType.md)
 - [FormatInfoInner](docs/FormatInfoInner.md)
 - [FormatInfoInnerRemainingTime](docs/FormatInfoInnerRemainingTime.md)
 - [FormatInfoInnerTime](docs/FormatInfoInnerTime.md)
 - [GenerateAppOAuthRequest](docs/GenerateAppOAuthRequest.md)
 - [GenerateAppOAuthResponse](docs/GenerateAppOAuthResponse.md)
 - [GenerateStOauthBody](docs/GenerateStOauthBody.md)
 - [GetAppSettingsResponse](docs/GetAppSettingsResponse.md)
 - [GetTagsResponse](docs/GetTagsResponse.md)
 - [GreaterThanCondition](docs/GreaterThanCondition.md)
 - [GreaterThanOrEqualsCondition](docs/GreaterThanOrEqualsCondition.md)
 - [GroupDeviceDetails](docs/GroupDeviceDetails.md)
 - [GroupDeviceDetailsDevicesInner](docs/GroupDeviceDetailsDevicesInner.md)
 - [GroupVisibleConditions](docs/GroupVisibleConditions.md)
 - [HealthState](docs/HealthState.md)
 - [HubDeviceDetails](docs/HubDeviceDetails.md)
 - [HubDeviceDetailsHubData](docs/HubDeviceDetailsHubData.md)
 - [HubDeviceDetailsHubDataHub2hubSupportMatrix](docs/HubDeviceDetailsHubDataHub2hubSupportMatrix.md)
 - [HubDeviceDetailsHubDataHub2hubSupportMatrixCapabilitiesInner](docs/HubDeviceDetailsHubDataHub2hubSupportMatrixCapabilitiesInner.md)
 - [HubDriver](docs/HubDriver.md)
 - [HubDriverChannel](docs/HubDriverChannel.md)
 - [HubHealthDetail](docs/HubHealthDetail.md)
 - [IconImage](docs/IconImage.md)
 - [IconsInner](docs/IconsInner.md)
 - [IconsInnerBadgeInner](docs/IconsInnerBadgeInner.md)
 - [IconsInnerProductKeysInner](docs/IconsInnerProductKeysInner.md)
 - [IdLessHealthState](docs/IdLessHealthState.md)
 - [IfAction](docs/IfAction.md)
 - [IfActionExecutionResult](docs/IfActionExecutionResult.md)
 - [IfActionSequence](docs/IfActionSequence.md)
 - [IfExecutionResult](docs/IfExecutionResult.md)
 - [IndoorMap](docs/IndoorMap.md)
 - [InstallConfiguration](docs/InstallConfiguration.md)
 - [InstallConfigurationDetail](docs/InstallConfigurationDetail.md)
 - [InstallConfigurationStatus](docs/InstallConfigurationStatus.md)
 - [InstallDriverRequest](docs/InstallDriverRequest.md)
 - [InstalledApp](docs/InstalledApp.md)
 - [InstalledAppAliasCoordinateBody](docs/InstalledAppAliasCoordinateBody.md)
 - [InstalledAppIconImage](docs/InstalledAppIconImage.md)
 - [InstalledAppLifecycleError](docs/InstalledAppLifecycleError.md)
 - [InstalledAppStatus](docs/InstalledAppStatus.md)
 - [InstalledAppType](docs/InstalledAppType.md)
 - [InstalledAppUi](docs/InstalledAppUi.md)
 - [InstalledDriver](docs/InstalledDriver.md)
 - [Interval](docs/Interval.md)
 - [IntervalUnit](docs/IntervalUnit.md)
 - [InvokeButton](docs/InvokeButton.md)
 - [InvokeButtonForPanelItem](docs/InvokeButtonForPanelItem.md)
 - [InvokeButtonWithAvailableSize](docs/InvokeButtonWithAvailableSize.md)
 - [IrDeviceDetails](docs/IrDeviceDetails.md)
 - [Isa](docs/Isa.md)
 - [IsaResults](docs/IsaResults.md)
 - [LambdaSmartApp](docs/LambdaSmartApp.md)
 - [LanDeviceDetails](docs/LanDeviceDetails.md)
 - [LanguageItem](docs/LanguageItem.md)
 - [LaunchPluginRequest](docs/LaunchPluginRequest.md)
 - [LaunchPluginResponse](docs/LaunchPluginResponse.md)
 - [LessThanCondition](docs/LessThanCondition.md)
 - [LessThanOrEqualsCondition](docs/LessThanOrEqualsCondition.md)
 - [LimitAction](docs/LimitAction.md)
 - [Link](docs/Link.md)
 - [Links](docs/Links.md)
 - [ListBase](docs/ListBase.md)
 - [ListForArgument](docs/ListForArgument.md)
 - [ListForAutomationAction](docs/ListForAutomationAction.md)
 - [ListForAutomationCondition](docs/ListForAutomationCondition.md)
 - [ListForDetailView](docs/ListForDetailView.md)
 - [ListForDetailViewCommand](docs/ListForDetailViewCommand.md)
 - [ListForDetailViewState](docs/ListForDetailViewState.md)
 - [ListForInvokeButtonArgument](docs/ListForInvokeButtonArgument.md)
 - [ListForPanelItem](docs/ListForPanelItem.md)
 - [ListWithAvailableSize](docs/ListWithAvailableSize.md)
 - [LocaleReference](docs/LocaleReference.md)
 - [Location](docs/Location.md)
 - [LocationAction](docs/LocationAction.md)
 - [LocationActionExecutionResult](docs/LocationActionExecutionResult.md)
 - [LocationAttribute](docs/LocationAttribute.md)
 - [LocationIsa](docs/LocationIsa.md)
 - [LocationOperand](docs/LocationOperand.md)
 - [LocationParent](docs/LocationParent.md)
 - [LocationParentTypes](docs/LocationParentTypes.md)
 - [MatterCommissionerSupport](docs/MatterCommissionerSupport.md)
 - [MatterDeviceDetails](docs/MatterDeviceDetails.md)
 - [MatterEndpoint](docs/MatterEndpoint.md)
 - [MatterEndpointDeviceType](docs/MatterEndpointDeviceType.md)
 - [MatterListeningType](docs/MatterListeningType.md)
 - [MatterNetworkInterface](docs/MatterNetworkInterface.md)
 - [MatterVersion](docs/MatterVersion.md)
 - [MessageConfig](docs/MessageConfig.md)
 - [Mode](docs/Mode.md)
 - [ModeConfig](docs/ModeConfig.md)
 - [ModeSubscriptionDetail](docs/ModeSubscriptionDetail.md)
 - [ModelSwitch](docs/ModelSwitch.md)
 - [ModesResponse](docs/ModesResponse.md)
 - [MqttDeviceDetails](docs/MqttDeviceDetails.md)
 - [MultiArgCommand](docs/MultiArgCommand.md)
 - [MultiArgCommandArgumentsInner](docs/MultiArgCommandArgumentsInner.md)
 - [Notice](docs/Notice.md)
 - [NoticeAction](docs/NoticeAction.md)
 - [NoticeCode](docs/NoticeCode.md)
 - [NumberField](docs/NumberField.md)
 - [NumberFieldForArgument](docs/NumberFieldForArgument.md)
 - [NumberFieldForAutomationAction](docs/NumberFieldForAutomationAction.md)
 - [NumberFieldForAutomationCondition](docs/NumberFieldForAutomationCondition.md)
 - [NumberPickerForAutomationAction](docs/NumberPickerForAutomationAction.md)
 - [NumberPickerForAutomationCondition](docs/NumberPickerForAutomationCondition.md)
 - [OcfDeviceDetails](docs/OcfDeviceDetails.md)
 - [OnDeleteEnum](docs/OnDeleteEnum.md)
 - [OnLocationMoveEnum](docs/OnLocationMoveEnum.md)
 - [OnOwnershipTransferEnum](docs/OnOwnershipTransferEnum.md)
 - [OnceSchedule](docs/OnceSchedule.md)
 - [Operand](docs/Operand.md)
 - [OperandAggregationMode](docs/OperandAggregationMode.md)
 - [Operator](docs/Operator.md)
 - [OperatorForVisibleConditions](docs/OperatorForVisibleConditions.md)
 - [OrganizationIdApp](docs/OrganizationIdApp.md)
 - [Owner](docs/Owner.md)
 - [PagedApp](docs/PagedApp.md)
 - [PagedApps](docs/PagedApps.md)
 - [PagedCapabilities](docs/PagedCapabilities.md)
 - [PagedDetailedChannels](docs/PagedDetailedChannels.md)
 - [PagedDeviceProfiles](docs/PagedDeviceProfiles.md)
 - [PagedDevices](docs/PagedDevices.md)
 - [PagedDriver](docs/PagedDriver.md)
 - [PagedDriverChannels](docs/PagedDriverChannels.md)
 - [PagedDrivers](docs/PagedDrivers.md)
 - [PagedInstallConfigurations](docs/PagedInstallConfigurations.md)
 - [PagedInstalledApps](docs/PagedInstalledApps.md)
 - [PagedLocation](docs/PagedLocation.md)
 - [PagedLocations](docs/PagedLocations.md)
 - [PagedPreferences](docs/PagedPreferences.md)
 - [PagedRooms](docs/PagedRooms.md)
 - [PagedRules](docs/PagedRules.md)
 - [PagedSchedules](docs/PagedSchedules.md)
 - [PagedSubscriptions](docs/PagedSubscriptions.md)
 - [PanelForDeviceConfig](docs/PanelForDeviceConfig.md)
 - [PanelForDeviceConfigItemsInner](docs/PanelForDeviceConfigItemsInner.md)
 - [PanelForDeviceConfigItemsInnerInline](docs/PanelForDeviceConfigItemsInnerInline.md)
 - [PanelForDevicePresentation](docs/PanelForDevicePresentation.md)
 - [PanelForDevicePresentationItemsInner](docs/PanelForDevicePresentationItemsInner.md)
 - [PanelItemForCapability](docs/PanelItemForCapability.md)
 - [PatchChannel](docs/PatchChannel.md)
 - [PatchItem](docs/PatchItem.md)
 - [PatchLocationRequest](docs/PatchLocationRequest.md)
 - [PatchLocationRequestLatitude](docs/PatchLocationRequestLatitude.md)
 - [PatchLocationRequestLongitude](docs/PatchLocationRequestLongitude.md)
 - [PatchLocationRequestRegionRadius](docs/PatchLocationRequestRegionRadius.md)
 - [PatchTagsRequest](docs/PatchTagsRequest.md)
 - [PatchTagsResponse](docs/PatchTagsResponse.md)
 - [PermissionConfig](docs/PermissionConfig.md)
 - [PlayPause](docs/PlayPause.md)
 - [PlayPauseAllOfState](docs/PlayPauseAllOfState.md)
 - [PlayPauseCommand](docs/PlayPauseCommand.md)
 - [PlayPauseCommandCommand](docs/PlayPauseCommandCommand.md)
 - [PlayStop](docs/PlayStop.md)
 - [PlayStopAllOfState](docs/PlayStopAllOfState.md)
 - [PlayStopCommand](docs/PlayStopCommand.md)
 - [PlayStopCommandCommand](docs/PlayStopCommandCommand.md)
 - [PlayedText](docs/PlayedText.md)
 - [PlaytextBody](docs/PlaytextBody.md)
 - [PoCodes](docs/PoCodes.md)
 - [PostEndpointApp](docs/PostEndpointApp.md)
 - [PostReceipt](docs/PostReceipt.md)
 - [PreferenceLocaleLocalizations](docs/PreferenceLocaleLocalizations.md)
 - [PreferenceLocalization](docs/PreferenceLocalization.md)
 - [PreferenceLocalizationOptionsValue](docs/PreferenceLocalizationOptionsValue.md)
 - [PreferenceRequest](docs/PreferenceRequest.md)
 - [PreferenceRequestDefinition](docs/PreferenceRequestDefinition.md)
 - [PreferenceResponse](docs/PreferenceResponse.md)
 - [PreferenceType](docs/PreferenceType.md)
 - [PresentationItemWithValue](docs/PresentationItemWithValue.md)
 - [PresentationSettings](docs/PresentationSettings.md)
 - [PresentationSettingsForDevicePresentation](docs/PresentationSettingsForDevicePresentation.md)
 - [PresentationSettingsTemperatureConversionsInner](docs/PresentationSettingsTemperatureConversionsInner.md)
 - [PrincipalType](docs/PrincipalType.md)
 - [ProvisioningState](docs/ProvisioningState.md)
 - [PublicDeviceConfiguration](docs/PublicDeviceConfiguration.md)
 - [PushButton](docs/PushButton.md)
 - [PushButtonForPanelItem](docs/PushButtonForPanelItem.md)
 - [PushButtonWithAvailableSize](docs/PushButtonWithAvailableSize.md)
 - [PushButtonWithIcon](docs/PushButtonWithIcon.md)
 - [RelationshipTypeEnum](docs/RelationshipTypeEnum.md)
 - [RemainsCondition](docs/RemainsCondition.md)
 - [RepeaterReachabilityCharacteristic](docs/RepeaterReachabilityCharacteristic.md)
 - [Restriction](docs/Restriction.md)
 - [Room](docs/Room.md)
 - [RoomConfig](docs/RoomConfig.md)
 - [Rule](docs/Rule.md)
 - [RuleExecutionResponse](docs/RuleExecutionResponse.md)
 - [RuleRequest](docs/RuleRequest.md)
 - [SceneAction](docs/SceneAction.md)
 - [SceneArgument](docs/SceneArgument.md)
 - [SceneCapability](docs/SceneCapability.md)
 - [SceneCommand](docs/SceneCommand.md)
 - [SceneComponent](docs/SceneComponent.md)
 - [SceneConfig](docs/SceneConfig.md)
 - [SceneDeviceGroupRequest](docs/SceneDeviceGroupRequest.md)
 - [SceneDeviceRequest](docs/SceneDeviceRequest.md)
 - [SceneLifecycleDetail](docs/SceneLifecycleDetail.md)
 - [SceneModeRequest](docs/SceneModeRequest.md)
 - [ScenePagedResult](docs/ScenePagedResult.md)
 - [SceneSleepRequest](docs/SceneSleepRequest.md)
 - [SceneSummary](docs/SceneSummary.md)
 - [Schedule](docs/Schedule.md)
 - [ScheduleRequest](docs/ScheduleRequest.md)
 - [SchemaAppInvite](docs/SchemaAppInvite.md)
 - [SchemaInvitePage](docs/SchemaInvitePage.md)
 - [SecurityArmStateDetail](docs/SecurityArmStateDetail.md)
 - [SecurityState](docs/SecurityState.md)
 - [Sequence](docs/Sequence.md)
 - [ServiceCapabilityData](docs/ServiceCapabilityData.md)
 - [ServiceCapabilityDataAirQuality](docs/ServiceCapabilityDataAirQuality.md)
 - [ServiceCapabilityDataAirQualityAirQualityIndex](docs/ServiceCapabilityDataAirQualityAirQualityIndex.md)
 - [ServiceCapabilityDataAirQualityCoAmount](docs/ServiceCapabilityDataAirQualityCoAmount.md)
 - [ServiceCapabilityDataAirQualityCoIndex](docs/ServiceCapabilityDataAirQualityCoIndex.md)
 - [ServiceCapabilityDataAirQualityForecast](docs/ServiceCapabilityDataAirQualityForecast.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount10Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount10Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount11Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount11Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount12Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount12Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount1Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount1Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount2Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount2Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount3Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount3Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount4Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount4Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount5Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount5Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount6Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount6Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount7Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount7Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount8Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount8Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Amount9Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Amount9Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index10Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index10Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index11Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index11Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index12Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index12Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index1Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index1Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index2Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index2Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index3Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index3Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index4Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index4Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index5Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index5Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index6Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index6Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index7Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index7Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index8Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index8Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm10Index9Hour](docs/ServiceCapabilityDataAirQualityForecastPm10Index9Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount10Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount10Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount11Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount11Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount12Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount12Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount1Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount1Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount2Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount2Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount3Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount3Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount4Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount4Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount5Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount5Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount6Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount6Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount7Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount7Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount8Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount8Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Amount9Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Amount9Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index10Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index10Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index11Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index11Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index12Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index12Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index1Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index1Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index2Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index2Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index3Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index3Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index4Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index4Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index5Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index5Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index6Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index6Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index7Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index7Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index8Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index8Hour.md)
 - [ServiceCapabilityDataAirQualityForecastPm25Index9Hour](docs/ServiceCapabilityDataAirQualityForecastPm25Index9Hour.md)
 - [ServiceCapabilityDataAirQualityNo2Amount](docs/ServiceCapabilityDataAirQualityNo2Amount.md)
 - [ServiceCapabilityDataAirQualityNo2Index](docs/ServiceCapabilityDataAirQualityNo2Index.md)
 - [ServiceCapabilityDataAirQualityO3Amount](docs/ServiceCapabilityDataAirQualityO3Amount.md)
 - [ServiceCapabilityDataAirQualityO3Index](docs/ServiceCapabilityDataAirQualityO3Index.md)
 - [ServiceCapabilityDataAirQualityPm10Amount](docs/ServiceCapabilityDataAirQualityPm10Amount.md)
 - [ServiceCapabilityDataAirQualityPm10Index](docs/ServiceCapabilityDataAirQualityPm10Index.md)
 - [ServiceCapabilityDataAirQualityPm25Amount](docs/ServiceCapabilityDataAirQualityPm25Amount.md)
 - [ServiceCapabilityDataAirQualityPm25Index](docs/ServiceCapabilityDataAirQualityPm25Index.md)
 - [ServiceCapabilityDataAirQualitySo2Amount](docs/ServiceCapabilityDataAirQualitySo2Amount.md)
 - [ServiceCapabilityDataAirQualitySo2Index](docs/ServiceCapabilityDataAirQualitySo2Index.md)
 - [ServiceCapabilityDataAirQualityVendor](docs/ServiceCapabilityDataAirQualityVendor.md)
 - [ServiceCapabilityDataAirQualityVersion](docs/ServiceCapabilityDataAirQualityVersion.md)
 - [ServiceCapabilityDataAlertInner](docs/ServiceCapabilityDataAlertInner.md)
 - [ServiceCapabilityDataAlertInnerExpireTime](docs/ServiceCapabilityDataAlertInnerExpireTime.md)
 - [ServiceCapabilityDataAlertInnerHeadlineText](docs/ServiceCapabilityDataAlertInnerHeadlineText.md)
 - [ServiceCapabilityDataAlertInnerIssueTime](docs/ServiceCapabilityDataAlertInnerIssueTime.md)
 - [ServiceCapabilityDataAlertInnerLastUpdateTime](docs/ServiceCapabilityDataAlertInnerLastUpdateTime.md)
 - [ServiceCapabilityDataAlertInnerMessageType](docs/ServiceCapabilityDataAlertInnerMessageType.md)
 - [ServiceCapabilityDataAlertInnerSeverity](docs/ServiceCapabilityDataAlertInnerSeverity.md)
 - [ServiceCapabilityDataForecast](docs/ServiceCapabilityDataForecast.md)
 - [ServiceCapabilityDataForecastPrecip10Hour](docs/ServiceCapabilityDataForecastPrecip10Hour.md)
 - [ServiceCapabilityDataForecastPrecip11Hour](docs/ServiceCapabilityDataForecastPrecip11Hour.md)
 - [ServiceCapabilityDataForecastPrecip12Hour](docs/ServiceCapabilityDataForecastPrecip12Hour.md)
 - [ServiceCapabilityDataForecastPrecip1Hour](docs/ServiceCapabilityDataForecastPrecip1Hour.md)
 - [ServiceCapabilityDataForecastPrecip24Hour](docs/ServiceCapabilityDataForecastPrecip24Hour.md)
 - [ServiceCapabilityDataForecastPrecip2Hour](docs/ServiceCapabilityDataForecastPrecip2Hour.md)
 - [ServiceCapabilityDataForecastPrecip3Hour](docs/ServiceCapabilityDataForecastPrecip3Hour.md)
 - [ServiceCapabilityDataForecastPrecip4Hour](docs/ServiceCapabilityDataForecastPrecip4Hour.md)
 - [ServiceCapabilityDataForecastPrecip5Hour](docs/ServiceCapabilityDataForecastPrecip5Hour.md)
 - [ServiceCapabilityDataForecastPrecip6Hour](docs/ServiceCapabilityDataForecastPrecip6Hour.md)
 - [ServiceCapabilityDataForecastPrecip7Hour](docs/ServiceCapabilityDataForecastPrecip7Hour.md)
 - [ServiceCapabilityDataForecastPrecip8Hour](docs/ServiceCapabilityDataForecastPrecip8Hour.md)
 - [ServiceCapabilityDataForecastPrecip9Hour](docs/ServiceCapabilityDataForecastPrecip9Hour.md)
 - [ServiceCapabilityDataForecastPrecipMax1Hour](docs/ServiceCapabilityDataForecastPrecipMax1Hour.md)
 - [ServiceCapabilityDataForecastPrecipMax4Hour](docs/ServiceCapabilityDataForecastPrecipMax4Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin10Hour](docs/ServiceCapabilityDataForecastPrecipMin10Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin11Hour](docs/ServiceCapabilityDataForecastPrecipMin11Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin12Hour](docs/ServiceCapabilityDataForecastPrecipMin12Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin1Hour](docs/ServiceCapabilityDataForecastPrecipMin1Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin2Hour](docs/ServiceCapabilityDataForecastPrecipMin2Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin3Hour](docs/ServiceCapabilityDataForecastPrecipMin3Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin4Hour](docs/ServiceCapabilityDataForecastPrecipMin4Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin5Hour](docs/ServiceCapabilityDataForecastPrecipMin5Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin6Hour](docs/ServiceCapabilityDataForecastPrecipMin6Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin7Hour](docs/ServiceCapabilityDataForecastPrecipMin7Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin8Hour](docs/ServiceCapabilityDataForecastPrecipMin8Hour.md)
 - [ServiceCapabilityDataForecastPrecipMin9Hour](docs/ServiceCapabilityDataForecastPrecipMin9Hour.md)
 - [ServiceCapabilityDataForecastSnow10Hour](docs/ServiceCapabilityDataForecastSnow10Hour.md)
 - [ServiceCapabilityDataForecastSnow11Hour](docs/ServiceCapabilityDataForecastSnow11Hour.md)
 - [ServiceCapabilityDataForecastSnow12Hour](docs/ServiceCapabilityDataForecastSnow12Hour.md)
 - [ServiceCapabilityDataForecastSnow1Hour](docs/ServiceCapabilityDataForecastSnow1Hour.md)
 - [ServiceCapabilityDataForecastSnow24Hour](docs/ServiceCapabilityDataForecastSnow24Hour.md)
 - [ServiceCapabilityDataForecastSnow2Hour](docs/ServiceCapabilityDataForecastSnow2Hour.md)
 - [ServiceCapabilityDataForecastSnow3Hour](docs/ServiceCapabilityDataForecastSnow3Hour.md)
 - [ServiceCapabilityDataForecastSnow4Hour](docs/ServiceCapabilityDataForecastSnow4Hour.md)
 - [ServiceCapabilityDataForecastSnow5Hour](docs/ServiceCapabilityDataForecastSnow5Hour.md)
 - [ServiceCapabilityDataForecastSnow6Hour](docs/ServiceCapabilityDataForecastSnow6Hour.md)
 - [ServiceCapabilityDataForecastSnow7Hour](docs/ServiceCapabilityDataForecastSnow7Hour.md)
 - [ServiceCapabilityDataForecastSnow8Hour](docs/ServiceCapabilityDataForecastSnow8Hour.md)
 - [ServiceCapabilityDataForecastSnow9Hour](docs/ServiceCapabilityDataForecastSnow9Hour.md)
 - [ServiceCapabilityDataForecastSnowMax10Hour](docs/ServiceCapabilityDataForecastSnowMax10Hour.md)
 - [ServiceCapabilityDataForecastSnowMax11Hour](docs/ServiceCapabilityDataForecastSnowMax11Hour.md)
 - [ServiceCapabilityDataForecastSnowMax12Hour](docs/ServiceCapabilityDataForecastSnowMax12Hour.md)
 - [ServiceCapabilityDataForecastSnowMax1Hour](docs/ServiceCapabilityDataForecastSnowMax1Hour.md)
 - [ServiceCapabilityDataForecastSnowMax2Hour](docs/ServiceCapabilityDataForecastSnowMax2Hour.md)
 - [ServiceCapabilityDataForecastSnowMax3Hour](docs/ServiceCapabilityDataForecastSnowMax3Hour.md)
 - [ServiceCapabilityDataForecastSnowMax4Hour](docs/ServiceCapabilityDataForecastSnowMax4Hour.md)
 - [ServiceCapabilityDataForecastSnowMax5Hour](docs/ServiceCapabilityDataForecastSnowMax5Hour.md)
 - [ServiceCapabilityDataForecastSnowMax6Hour](docs/ServiceCapabilityDataForecastSnowMax6Hour.md)
 - [ServiceCapabilityDataForecastSnowMax7Hour](docs/ServiceCapabilityDataForecastSnowMax7Hour.md)
 - [ServiceCapabilityDataForecastSnowMax8Hour](docs/ServiceCapabilityDataForecastSnowMax8Hour.md)
 - [ServiceCapabilityDataForecastSnowMax9Hour](docs/ServiceCapabilityDataForecastSnowMax9Hour.md)
 - [ServiceCapabilityDataForecastSnowMin10Hour](docs/ServiceCapabilityDataForecastSnowMin10Hour.md)
 - [ServiceCapabilityDataForecastSnowMin11Hour](docs/ServiceCapabilityDataForecastSnowMin11Hour.md)
 - [ServiceCapabilityDataForecastSnowMin12Hour](docs/ServiceCapabilityDataForecastSnowMin12Hour.md)
 - [ServiceCapabilityDataForecastSnowMin1Hour](docs/ServiceCapabilityDataForecastSnowMin1Hour.md)
 - [ServiceCapabilityDataForecastSnowMin2Hour](docs/ServiceCapabilityDataForecastSnowMin2Hour.md)
 - [ServiceCapabilityDataForecastSnowMin3Hour](docs/ServiceCapabilityDataForecastSnowMin3Hour.md)
 - [ServiceCapabilityDataForecastSnowMin4Hour](docs/ServiceCapabilityDataForecastSnowMin4Hour.md)
 - [ServiceCapabilityDataForecastSnowMin5Hour](docs/ServiceCapabilityDataForecastSnowMin5Hour.md)
 - [ServiceCapabilityDataForecastSnowMin6Hour](docs/ServiceCapabilityDataForecastSnowMin6Hour.md)
 - [ServiceCapabilityDataForecastSnowMin7Hour](docs/ServiceCapabilityDataForecastSnowMin7Hour.md)
 - [ServiceCapabilityDataForecastSnowMin8Hour](docs/ServiceCapabilityDataForecastSnowMin8Hour.md)
 - [ServiceCapabilityDataForecastSnowMin9Hour](docs/ServiceCapabilityDataForecastSnowMin9Hour.md)
 - [ServiceCapabilityDataForecastTemperature1Hour](docs/ServiceCapabilityDataForecastTemperature1Hour.md)
 - [ServiceCapabilityDataWeather](docs/ServiceCapabilityDataWeather.md)
 - [ServiceCapabilityDataWeatherCloudCeiling](docs/ServiceCapabilityDataWeatherCloudCeiling.md)
 - [ServiceCapabilityDataWeatherCloudCoverPhrase](docs/ServiceCapabilityDataWeatherCloudCoverPhrase.md)
 - [ServiceCapabilityDataWeatherConditionState](docs/ServiceCapabilityDataWeatherConditionState.md)
 - [ServiceCapabilityDataWeatherDailyOr24hMaxTemperature](docs/ServiceCapabilityDataWeatherDailyOr24hMaxTemperature.md)
 - [ServiceCapabilityDataWeatherDailyOr24hMinTemperature](docs/ServiceCapabilityDataWeatherDailyOr24hMinTemperature.md)
 - [ServiceCapabilityDataWeatherIconCode](docs/ServiceCapabilityDataWeatherIconCode.md)
 - [ServiceCapabilityDataWeatherRelativeHumidity](docs/ServiceCapabilityDataWeatherRelativeHumidity.md)
 - [ServiceCapabilityDataWeatherSunriseTimeLocal](docs/ServiceCapabilityDataWeatherSunriseTimeLocal.md)
 - [ServiceCapabilityDataWeatherSunsetTimeLocal](docs/ServiceCapabilityDataWeatherSunsetTimeLocal.md)
 - [ServiceCapabilityDataWeatherTemperature](docs/ServiceCapabilityDataWeatherTemperature.md)
 - [ServiceCapabilityDataWeatherTemperatureFeelsLike](docs/ServiceCapabilityDataWeatherTemperatureFeelsLike.md)
 - [ServiceCapabilityDataWeatherUvDescription](docs/ServiceCapabilityDataWeatherUvDescription.md)
 - [ServiceCapabilityDataWeatherUvIndex](docs/ServiceCapabilityDataWeatherUvIndex.md)
 - [ServiceCapabilityDataWeatherVisibility](docs/ServiceCapabilityDataWeatherVisibility.md)
 - [ServiceCapabilityDataWeatherWeatherDetailUrl](docs/ServiceCapabilityDataWeatherWeatherDetailUrl.md)
 - [ServiceCapabilityDataWeatherWindDirection](docs/ServiceCapabilityDataWeatherWindDirection.md)
 - [ServiceCapabilityDataWeatherWindDirectionCardinal](docs/ServiceCapabilityDataWeatherWindDirectionCardinal.md)
 - [ServiceCapabilityDataWeatherWindGust](docs/ServiceCapabilityDataWeatherWindGust.md)
 - [ServiceCapabilityDataWeatherWindSpeed](docs/ServiceCapabilityDataWeatherWindSpeed.md)
 - [ServiceCapabilityDataWeatherWxPhraseLong](docs/ServiceCapabilityDataWeatherWxPhraseLong.md)
 - [ServiceDeleteSubscription](docs/ServiceDeleteSubscription.md)
 - [ServiceLocationInfo](docs/ServiceLocationInfo.md)
 - [ServiceLocationInfoSubscriptionsInner](docs/ServiceLocationInfoSubscriptionsInner.md)
 - [ServiceNewSubscription](docs/ServiceNewSubscription.md)
 - [ServiceSubscriptionBody](docs/ServiceSubscriptionBody.md)
 - [SignatureType](docs/SignatureType.md)
 - [SimpleCondition](docs/SimpleCondition.md)
 - [SizeForPanelItem](docs/SizeForPanelItem.md)
 - [SleepAction](docs/SleepAction.md)
 - [SleepActionExecutionResult](docs/SleepActionExecutionResult.md)
 - [SliderBase](docs/SliderBase.md)
 - [SliderCommandRequired](docs/SliderCommandRequired.md)
 - [SliderForArgument](docs/SliderForArgument.md)
 - [SliderForAutomationAction](docs/SliderForAutomationAction.md)
 - [SliderForAutomationCondition](docs/SliderForAutomationCondition.md)
 - [SliderForLight](docs/SliderForLight.md)
 - [SliderForPanelItem](docs/SliderForPanelItem.md)
 - [SliderType](docs/SliderType.md)
 - [SliderWithAvailableSize](docs/SliderWithAvailableSize.md)
 - [SmartApp](docs/SmartApp.md)
 - [SmartAppDashboardCardEventRequest](docs/SmartAppDashboardCardEventRequest.md)
 - [SmartAppEventRequest](docs/SmartAppEventRequest.md)
 - [SmartAppPrincipalType](docs/SmartAppPrincipalType.md)
 - [SmartAppType](docs/SmartAppType.md)
 - [StandardCondition](docs/StandardCondition.md)
 - [StandardResponse](docs/StandardResponse.md)
 - [StandbyPowerSwitch](docs/StandbyPowerSwitch.md)
 - [StandbyPowerSwitchForDashboard](docs/StandbyPowerSwitchForDashboard.md)
 - [State](docs/State.md)
 - [StateForPanelItem](docs/StateForPanelItem.md)
 - [StateInvokeButtonArgument](docs/StateInvokeButtonArgument.md)
 - [StateItem](docs/StateItem.md)
 - [StateWithAvailableSize](docs/StateWithAvailableSize.md)
 - [StatelessPowerToggleForDashboard](docs/StatelessPowerToggleForDashboard.md)
 - [StatesArrayItem](docs/StatesArrayItem.md)
 - [Stepper](docs/Stepper.md)
 - [StepperForPanelItem](docs/StepperForPanelItem.md)
 - [StepperWithAvailableSize](docs/StepperWithAvailableSize.md)
 - [StepperWithState](docs/StepperWithState.md)
 - [StepperWithStateAllOfState](docs/StepperWithStateAllOfState.md)
 - [StepperWithoutValue](docs/StepperWithoutValue.md)
 - [StepperWithoutValueCommand](docs/StepperWithoutValueCommand.md)
 - [StringConfig](docs/StringConfig.md)
 - [Subscription](docs/Subscription.md)
 - [SubscriptionDelete](docs/SubscriptionDelete.md)
 - [SubscriptionRequest](docs/SubscriptionRequest.md)
 - [SubscriptionSource](docs/SubscriptionSource.md)
 - [SupportedValuesForDynamicList](docs/SupportedValuesForDynamicList.md)
 - [SupportedValuesForDynamicListValueMap](docs/SupportedValuesForDynamicListValueMap.md)
 - [SwitchCommand](docs/SwitchCommand.md)
 - [SwitchCommandCommand](docs/SwitchCommandCommand.md)
 - [SwitchForDashboard](docs/SwitchForDashboard.md)
 - [SwitchState](docs/SwitchState.md)
 - [SwitchStateForDashboard](docs/SwitchStateForDashboard.md)
 - [SwitchStateForDashboardState](docs/SwitchStateForDashboardState.md)
 - [SwitchStateState](docs/SwitchStateState.md)
 - [TTSBody](docs/TTSBody.md)
 - [TTSInfo](docs/TTSInfo.md)
 - [TTSInfoVoicesInner](docs/TTSInfoVoicesInner.md)
 - [TemperatureConversionsItemForDevicePresentation](docs/TemperatureConversionsItemForDevicePresentation.md)
 - [TextButton](docs/TextButton.md)
 - [TextButtonButtonsInner](docs/TextButtonButtonsInner.md)
 - [TextField](docs/TextField.md)
 - [TextFieldForArgument](docs/TextFieldForArgument.md)
 - [TextFieldForAutomationAction](docs/TextFieldForAutomationAction.md)
 - [TextFieldForAutomationCondition](docs/TextFieldForAutomationCondition.md)
 - [TimeOperand](docs/TimeOperand.md)
 - [TimeReference](docs/TimeReference.md)
 - [ToggleAction](docs/ToggleAction.md)
 - [ToggleSwitch](docs/ToggleSwitch.md)
 - [ToggleSwitchForDashboard](docs/ToggleSwitchForDashboard.md)
 - [TriggerMode](docs/TriggerMode.md)
 - [UpdateAppInstallMetadataRequest](docs/UpdateAppInstallMetadataRequest.md)
 - [UpdateAppInstallMetadataResponse](docs/UpdateAppInstallMetadataResponse.md)
 - [UpdateAppOAuthRequest](docs/UpdateAppOAuthRequest.md)
 - [UpdateAppSettingsRequest](docs/UpdateAppSettingsRequest.md)
 - [UpdateAppSettingsResponse](docs/UpdateAppSettingsResponse.md)
 - [UpdateCapabilityRequest](docs/UpdateCapabilityRequest.md)
 - [UpdateCustomCapabilityPresentationRequest](docs/UpdateCustomCapabilityPresentationRequest.md)
 - [UpdateDeviceComponent](docs/UpdateDeviceComponent.md)
 - [UpdateDeviceProfileRequest](docs/UpdateDeviceProfileRequest.md)
 - [UpdateDeviceRequest](docs/UpdateDeviceRequest.md)
 - [UpdateDriverChannel](docs/UpdateDriverChannel.md)
 - [UpdateLocationRequest](docs/UpdateLocationRequest.md)
 - [UpdateLocationResponse](docs/UpdateLocationResponse.md)
 - [UpdateModeRequest](docs/UpdateModeRequest.md)
 - [UpdateModeResponse](docs/UpdateModeResponse.md)
 - [UpdateRoomRequest](docs/UpdateRoomRequest.md)
 - [UpdateRoomRequestIndoorMap](docs/UpdateRoomRequestIndoorMap.md)
 - [UpdateRoomResponse](docs/UpdateRoomResponse.md)
 - [UpdateSignatureTypeRequest](docs/UpdateSignatureTypeRequest.md)
 - [UpdateSmartAppRequest](docs/UpdateSmartAppRequest.md)
 - [UpdateTagsRequest](docs/UpdateTagsRequest.md)
 - [UpdateTagsResponse](docs/UpdateTagsResponse.md)
 - [UserIdApp](docs/UserIdApp.md)
 - [ViperAppLinks](docs/ViperAppLinks.md)
 - [ViperDeviceDetails](docs/ViperDeviceDetails.md)
 - [VirtualDeviceDetails](docs/VirtualDeviceDetails.md)
 - [VisibleCondition](docs/VisibleCondition.md)
 - [VisibleConditionBase](docs/VisibleConditionBase.md)
 - [VisibleConditionForColorItem](docs/VisibleConditionForColorItem.md)
 - [VisibleConditionForColorItemReferTo](docs/VisibleConditionForColorItemReferTo.md)
 - [VisibleConditionForDashboardState](docs/VisibleConditionForDashboardState.md)
 - [VisibleConditionForDetailView](docs/VisibleConditionForDetailView.md)
 - [VisibleConditionsWithOperator](docs/VisibleConditionsWithOperator.md)
 - [WasCondition](docs/WasCondition.md)
 - [WebhookSmartApp](docs/WebhookSmartApp.md)
 - [ZWaveGenericFingerprint](docs/ZWaveGenericFingerprint.md)
 - [ZWaveManufacturerFingerprint](docs/ZWaveManufacturerFingerprint.md)
 - [ZigbeeDeviceDetails](docs/ZigbeeDeviceDetails.md)
 - [ZigbeeGenericFingerprint](docs/ZigbeeGenericFingerprint.md)
 - [ZigbeeManufacturerFingerprint](docs/ZigbeeManufacturerFingerprint.md)
 - [ZigbeeOta](docs/ZigbeeOta.md)
 - [ZwaveDeviceDetails](docs/ZwaveDeviceDetails.md)


<a id="documentation-for-authorization"></a>
## Documentation for Authorization


Authentication schemes defined for the API:
<a id="Bearer"></a>
### Bearer


- **Type**: OAuth
- **Flow**: implicit
- **Authorization URL**: https://auth-global.api.smartthings.com
- **Scopes**: 
  - mobile: A user token
  - service: A service token
  - r:installedapps:*: Read details about installed SmartApps, such as which Devices have been configured for the installation.  For SmartApp tokens, the scope is restricted to the Location where the SmartApp is installed. For personal access tokens, the scope is limited to the account associated with the token. 
  - l:installedapps: View a list of installed SmartApps.  For SmartApp tokens, the scope is restricted to the Location where the SmartApp is installed. For personal access tokens, the scope is limited to the account associated with the token. 
  - w:installedapps:*: Create, update, or delete installed SmartApps.  For SmartApp tokens, the scope is restricted to the Location where the SmartApp is installed. For personal access tokens, the scope is limited to the account associated with the token. 
  - l:devices: View a list of Devices.  For SmartApp tokens, the scope is restricted to the Location where the SmartApp is installed. For personal access tokens, the scope is limited to the account associated with the token. 
  - r:devices:*: Read details about a Device, including Device attribute state.  For SmartApp tokens, the scope is restricted to the Location where the SmartApp is installed. For personal access tokens, the scope is limited to the account associated with the token. This scope is required to create subscriptions. 
  - w:devices:*: Update details such as the Device name, or delete a Device.  For SmartApp tokens, the scope is restricted to the Location where the SmartApp is installed. For personal access tokens, the scope is limited to the account associated with the token. 
  - x:devices:*: Execute commands on a Device.  For SmartApp tokens, the scope is restricted to the Location where the SmartApp is installed. For personal access tokens, the scope is limited to the account associated with the token. 
  - r:deviceprofiles: View details of Device Profiles associated with the account.  Only applicable for personal access tokens. 
  - w:deviceprofiles: Create, update, or delete Device Profiles.  Only applicable to personal access tokens. The Device Profile must be owned by the same account associated with the token. 
  - i:deviceprofiles: Create Devices of the type associated with the Device Profile. Only applicable for SmartApp tokens, and is requires the Device Profile and the SmartApp have the same account owner.
  - r:rules:*: Read details about a Rule. For personal access tokens, the scope is limited to the account associated with the token. 
  - w:rules:*: Create, update or delete a Rule.  For personal access tokens, the scope is limited to the account associated with the token. 
  - x:rules:*: Execute a Rule.  For personal access tokens, the scope is limited to the account associated with the token. 
  - r:scenes:*: Read details about a Scene. For personal access tokens, the scope is limited to the account associated with the token. 
  - x:scenes:*: Execute a Scene.  For personal access tokens, the scope is limited to the account associated with the token. 
  - r:schedules: Read details of scheduled executions.  For SmartApp tokens, the scope is restricted to the installed SmartApp. For personal access tokens, the scope is limited to the account associated with the token. 
  - w:schedules: Create, update, or delete schedules.  For SmartApp tokens, the scope is restricted to the installed SmartApp. For personal access tokens, the scope is limited to the account associated with the token. 
  - l:locations: View a list of Locations.  Only applicable for personal access tokens. Scope is limited to the account associated with the token. 
  - r:locations:*: Read details of a Location, such as geocoordinates and temperature scale.  For SmartApp tokens, the scope is restricted to the installed SmartApp. For personal access tokens, the scope is limited to the account associated with the token. 
  - w:locations:*: Create, update, and delete Locations.  Only applicable for personal access tokens. Scope is limited to the account associated with the token. 
  - r:customcapability: List capabilities in a namespace.  For SmartApp tokens, the scope is restricted to the installed SmartApp. For personal access tokens, the scope is limited to the account associated with the token. 
  - w:customcapability: Write capabilities and namespaces.  For SmartApp tokens, the scope is restricted to the installed SmartApp. For personal access tokens, the scope is limited to the account associated with the token. 
  - r:hubs: Read Hubs
  - x:locations:*: Execute Mode changes on a Location 
  - r:security:locations:*:armstate: Read arm state in the given Location
  - service:stdcp:backend: For internal use only
  - r:devices: This scope is currently in BETA
  - r:service:locations:modes: For internal use only
  - r:customcapabilities:*: Deprecated; do not use.
  - w:customcapabilities:*: Deprecated; do not use.
  - service:duplo:customcapability: For internal use only
  - r:hubs:*: Read details about a hub, including hub state.  For personal access tokens, the scope is limited to the account associated with the token. 
  - w:hubs:*: Claim a new hub to your SmartThings account, update hub configuration, or delete a hub from your account.  For personal access tokens, the scope is limited to the account associated with the token. 
  - r:drivers:*: Read Lua drivers (SmartThings Edge Drivers) stored on a hub.  For personal access tokens, the scope is limited to the account associated with the token. 
  - w:drivers:*: Create, update, and delete Lua drivers (SmartThings Edge Drivers) stored on a hub.  For personal access tokens, the scope is limited to the account associated with the token. 
  - r:channels:*: Read SmartThings Edge Driver channels.  For personal access tokens, the scope is limited to the account associated with the token. 
  - w:channels:*: Read and update SmartThings Edge Driver channels.  For personal access tokens, the scope is limited to the account associated with the token. 
  - r:invitations: Read Schema app invitations associated with the auth token&#39;s principal.
  - w:invitations: Write Schema app invitations associated with the auth token&#39;s principal.

<a id="Basic"></a>
### Basic


- **Type**: HTTP basic authentication


## Recommendation

It's recommended to create an instance of `ApiClient` per thread in a multithreaded environment to avoid any potential issues.
However, the instances of the api clients created from the `ApiClient` are thread-safe and can be re-used.

## Author


