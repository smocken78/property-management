package org.mocken.http.connections;

import java.net.InetSocketAddress;
import java.net.ProxySelector;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.mocken.configuration.ConfigurationHolder3;

public class GenericHttpClient {
	
	private GenericHttpClient() {
	}

	private static class SmartThingsAPIHttpClientHolder {
		private final static ExecutorService executor = Executors.newFixedThreadPool(ConfigurationHolder3.getConfiguration().getInt("services.smartthings-api.pool_size", 10));
		private static final String proxHost = ConfigurationHolder3.getConfiguration().getString("services.smartthings-api.proxyHost","127.0.0.1");
		private static final int proxyPort = ConfigurationHolder3.getConfiguration().getInt("services.smartthings-api.proxyPort",-1);
		private static final boolean useProxy = ConfigurationHolder3.getConfiguration().getBoolean("services.smartthings-api.useProxy",false);
		private static final long connetionTimeout = ConfigurationHolder3.getConfiguration().getLong("services.smartthings-api.connectionTimeout", 2500);
		private static final HttpClient INSTANCE = createHttpClient(executor,connetionTimeout,useProxy,proxHost,proxyPort);
		
		public static void shutdown() {
			executor.shutdown();
		}
	}

	public static HttpClient getSmartThingsClient() {
		return SmartThingsAPIHttpClientHolder.INSTANCE;
	}
	
	private static HttpClient createHttpClient(ExecutorService executor,long connetionTimeout, boolean useProxy, String proxHost,int proxyPort) {
		HttpClient.Builder _httpClientBuilder = HttpClient.newBuilder();
		_httpClientBuilder.executor(executor);
		_httpClientBuilder.connectTimeout(Duration.ofMillis(connetionTimeout));
		_httpClientBuilder.followRedirects(Redirect.NEVER);
		if (useProxy) {
			InetSocketAddress proxy = new InetSocketAddress(proxHost,proxyPort); 
			_httpClientBuilder.proxy(ProxySelector.of(proxy));
		}
		
		return _httpClientBuilder
				.build();
	}

	public static void destroy() {
		SmartThingsAPIHttpClientHolder.shutdown();
	}
}
