package org.mocken.http.rest.smartthings;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mocken.configuration.ConfigurationHolder3;
import org.mocken.exception.SmartThingsLoginException;
import org.mocken.http.connections.GenericHttpClient;
import org.mocken.stopwatch.StopWatch;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.smartthings.model.Device;
import com.smartthings.model.DeviceResults;
import com.smartthings.model.DeviceStatus;
import com.smartthings.model.DeviceStatusHealthState;
import com.smartthings.model.Location;
import com.smartthings.model.PagedLocations;


import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

public class SmartThingsRequest {
	
	private static final String host = ConfigurationHolder3.getConfiguration().getString("services.smartthings-api.host", "https://api.smartthings.com");
	private static final String clientId = ConfigurationHolder3.getConfiguration().getString("services.smartthings-api.client_id", null);
	private static final String clientSecret = ConfigurationHolder3.getConfiguration().getString("services.smartthings-api.client_secret", null);
	private String pat = ConfigurationHolder3.getConfiguration().getString("services.smartthings-api.personal_access_token", "42ae08c5-4c0a-4513-adf1-31795fb9b7cd");
	private static final ObjectMapper MAPPER = new ObjectMapper();
	private static final JsonMapper JSON_MAPPER_V2 = new JsonMapper();
	private static ObjectNode loginNode = null;
	private final int readTimeout = ConfigurationHolder3.getConfiguration().getInt("services.smartthings-api.readTimeout", 5000); 
	private final Logger logger = LogManager.getLogger(this.getClass());
	
	
	private void doLogin() throws SmartThingsLoginException {
		
		if (pat != null) {
			loginNode = MAPPER.createObjectNode();
			loginNode.put("expires_at",System.currentTimeMillis()+864000L);
			loginNode.put("token_type","Bearer");
			loginNode.put("access_token",pat);
			return;			
		}
		
		if (clientId == null || clientId.isBlank() || clientSecret == null || clientSecret.isBlank())
			throw new SmartThingsLoginException("No authorization header set");
		
		String body = "grant_type=client_credentials&client_secret="+URLEncoder.encode(clientSecret,StandardCharsets.UTF_8)
						+"&client_id="+URLEncoder.encode(clientId,StandardCharsets.UTF_8)
						+"&resource="+URLEncoder.encode(host,StandardCharsets.UTF_8);

		try {
			HttpRequest.Builder _httpRequestBuilder = HttpRequest.newBuilder(URI.create(host + "/v1/oauth/token"));
			
			_httpRequestBuilder.timeout(Duration.ofMillis(readTimeout));
			_httpRequestBuilder.setHeader("Content-Type", "application/x-www-form-urlencoded");
			_httpRequestBuilder.setHeader("Accept", "application/json; charset=UTF-8");
			
			_httpRequestBuilder.POST(BodyPublishers.ofString(body));
			HttpRequest _httpRequest = _httpRequestBuilder.build();
			
			HttpResponse<String> response =  GenericHttpClient.getSmartThingsClient().send(_httpRequest, BodyHandlers.ofString());
			
			if (response.statusCode() == 200) {
				loginNode = MAPPER.readTree(response.body()).asObject();
				loginNode.put("expires_at",System.currentTimeMillis()-60000 + loginNode.get("expires_in").asLong()*1000);
			}
			else {
				throw new SmartThingsLoginException("Could not login responss from auth service was HTTP: " + response.statusCode() + 
						"response body: " +response.body()!=null?response.body():"NULL");
			}
			
		}
		catch (Exception e) {
			throw new SmartThingsLoginException(e.getMessage());
			
		}
		
	}
	
	public String executeHttpCall(String path) throws SmartThingsLoginException {
		StopWatch stopWatch = new StopWatch();
		String s = null;
		if (loginNode == null || loginNode.get("expires_at").asLong() < System.currentTimeMillis())
			doLogin();
		
		try {
			
			HttpRequest.Builder _httpRequestBuilder = HttpRequest.newBuilder(URI.create(host + path));
			
			_httpRequestBuilder.timeout(Duration.ofMillis(readTimeout));
			_httpRequestBuilder.setHeader("Authorization", loginNode.get("token_type").asString() + " " + loginNode.get("access_token").asString());
						
		
			_httpRequestBuilder.GET();
			HttpRequest _httpRequest = _httpRequestBuilder.build();
			
			
			HttpResponse<String> response =  GenericHttpClient.getSmartThingsClient().send(_httpRequest, BodyHandlers.ofString());

			if (response.statusCode() != 200 && response.statusCode() != 201 ) {
				throw new Exception("HTTP Status: " + response.statusCode());
			}
			
			s = response.body();
		
		}
		catch (Exception e) {
			logger.error("",e);
		}
		
		logger.debug("Calling {} took {} msec",path,stopWatch.getElapsedTimeInMS());
		return s;

	}
	
	public PagedLocations getLocations() throws SmartThingsLoginException, JsonMappingException, JsonProcessingException {		
		return JSON_MAPPER_V2.readValue(executeHttpCall("/v1/locations"), PagedLocations.class);
	}
	
	public Location getLocation(String locationId) throws SmartThingsLoginException, JsonMappingException, JsonProcessingException {
		
		return JSON_MAPPER_V2.readValue(executeHttpCall("/v1/locations/"+locationId), Location.class);
		
	}
	
	public DeviceResults getDevivesForLocation(String locationId) throws SmartThingsLoginException, JsonMappingException, JsonProcessingException {
		
		return JSON_MAPPER_V2.readValue(executeHttpCall("/v1/devices?locationId=" +locationId), DeviceResults.class);

	}
	
	public Device getDevice(String deviceId) throws SmartThingsLoginException, JsonMappingException, JsonProcessingException {
		
		return JSON_MAPPER_V2.readValue(executeHttpCall("/v1/devices/" +deviceId), Device.class);

	}
	
	public DeviceStatus DeviceStatus(String deviceId) throws SmartThingsLoginException, JsonMappingException, JsonProcessingException {
		
		return JSON_MAPPER_V2.readValue(executeHttpCall("/v1/devices/" +deviceId + "/status"), DeviceStatus.class);

	}
	
	public DeviceStatusHealthState getDeviceHealth(String deviceId) throws SmartThingsLoginException, JsonMappingException, JsonProcessingException {
		
		return JSON_MAPPER_V2.readValue(executeHttpCall("/v1/devices/" +deviceId + "/status"), DeviceStatusHealthState.class);

	}
}
