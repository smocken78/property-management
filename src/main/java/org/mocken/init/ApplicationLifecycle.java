package org.mocken.init;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mocken.configuration.ConfigurationHolder3;
import org.mocken.database.connectors.HikariDataSourceManager;
import org.mocken.jmxinfo.metric.GetMetrics;
import org.mocken.jmxinfo.metric.MonitoredItems;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Destroyed;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;

/**
 * Replaces InitializationServlet (a ServletContextListener).
 *
 * Uses the standard CDI application-scoped lifecycle events instead of a
 * framework-specific StartupEvent/ShutdownEvent, so this class is portable
 * between Helidon MP, Quarkus, or any other CDI/Weld-based MicroProfile
 * runtime without changes.
 *
 * Manual Jersey ResourceConfig / ServletContainer registration is no longer
 * needed: Helidon MP's JAX-RS support (Jersey) discovers all @Path-annotated
 * classes on the classpath automatically. JacksonMessageBodyWriter just
 * needs a @Provider annotation (jakarta.ws.rs.ext.Provider) to be picked up
 * the same way.
 */
@ApplicationScoped
public class ApplicationLifecycle {
	
	private static final Logger logger = LogManager.getLogger(ApplicationLifecycle.class);
    
    void onStart(@Observes @Initialized(ApplicationScoped.class) Object init) {
       
    	logger.info("Starting initialization process");
		
		try {
			HikariDataSourceManager.initializePools();
		}
		catch (Exception e) {
			logger.error("Initializing DataSources failed",e);
		}
		
		
		
		logger.info("Initalize cached JMX monitoring");
		new MonitoredItems(new HashMap<String, List<String>>(Map.of(
				"Catalina:port=.*,type=*",  List.of("maxConnections", "connectionCount"),
				"Catalina:name=*,type=*",  List.of("maxConnections", "connectionCount"),
				"Catalina:type=Server",  List.of("serverInfo"),
				"com.zaxxer.hikari:type=Pool*",  List.of("ActiveConnections", "IdleConnections", "MaximumPoolSize"),
				"java.lang:type=OperatingSystem", List.of("OpenFileDescriptorCount", "MaxFileDescriptorCount")
	
			))
		);
		GetMetrics.enablePeriodicCheck();
		logger.info("Cached JMX monitoring initialized");

		logger.info("Finished initialization process");
    	
    }

    void onStop(@Observes @Destroyed(ApplicationScoped.class) Object event) {
    	try {
    					
			HikariDataSourceManager.shutDownPools();
			ConfigurationHolder3.destroy();
			GetMetrics.destroy();
			LogManager.shutdown();
		}
		catch (Exception e) {
			logger.error("Error when shutting down application",e);
		}
    }
}
