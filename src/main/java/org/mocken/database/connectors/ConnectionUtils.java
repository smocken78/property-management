package org.mocken.database.connectors;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ConnectionUtils {

	private static final Map<String, String> driverToUrl = new HashMap<String, String>();

	static {
		driverToUrl.put("com.mysql.cj.jdbc.Driver", "jdbc:mysql://");
		driverToUrl.put("org.postgresql.Driver", "jdbc:postgresql://");
		driverToUrl.put("oracle.jdbc.OracleDriver", "jdbc:oracle:thin:@");
		driverToUrl.put("oracle.jdbc.driver.OracleDriver", "jdbc:oracle:thin:@");
		driverToUrl.put("com.microsoft.sqlserver.jdbc.SQLServerDriver", "jdbc:sqlserver://");
		driverToUrl.put("org.mariadb.jdbc.Driver", "jdbc:mariadb://");
		driverToUrl.put("org.sqlite.JDBC", "jdbc:sqlite:");
		driverToUrl.put("org.h2.Driver", "jdbc:h2:");
	}

	public static String buildUrl(String driverClass, String dbURL) {

		if (dbURL!=null) {
			dbURL = dbURL.trim();
		}
		
		if (isValidDBURL(dbURL))
			return dbURL;

		String template = driverToUrl.get(driverClass);
		if (template == null) {
			throw new IllegalArgumentException("Unknown driver class: " + driverClass);
		}

		return template + dbURL;
	}

	private static boolean isValidDBURL(String dbURL) {
		
		for (Iterator<String> it = driverToUrl.values().iterator(); it.hasNext();) {
			if (dbURL.startsWith(it.next())) {
				return true;
			}
		}

		return false;
	}
}
