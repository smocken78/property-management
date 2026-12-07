package org.mocken.main;

import org.eclipse.microprofile.openapi.annotations.enums.SecuritySchemeType;
import org.eclipse.microprofile.openapi.annotations.security.SecurityScheme;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Fixes the base path for every JAX-RS resource in this application to
 * "/api-v2", regardless of what individual @Path values look like - e.g.
 * Email2JsonResource's @Path("/email/{uuid}") resolves to
 * "/api-v2/email/{uuid}".
 *
 * No explicit getClasses() override: @Path is a CDI bean-defining
 * annotation, so Helidon MP's ServerCdiExtension discovers all @Path
 * resource beans on the classpath itself and attaches them to this
 * Application, since it's the only one present. @ApplicationScoped is
 * required here - without it, @ApplicationPath alone is not a bean-defining
 * annotation in Helidon 4 and this class would be silently ignored
 * (helidon-io/helidon#8502).
 *
 * If this ever needs to host more than one Application (e.g. a second one
 * on a different path), auto-discovery becomes ambiguous and you'll want
 * to go back to an explicit getClasses() per Application.
 */
@SecurityScheme(
	    securitySchemeName = "bearerAuth",
	    type = SecuritySchemeType.HTTP,
	    scheme = "bearer"
)
@ApplicationScoped
@ApplicationPath("/property-management")
public class ApplicationPathConfig extends Application {
}