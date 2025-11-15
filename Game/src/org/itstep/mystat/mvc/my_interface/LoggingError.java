package org.itstep.mystat.mvc.my_interface;

import org.apache.log4j.Logger;

public interface LoggingError {

	public static final Logger LOGGER = Logger.getLogger(LoggingError.class);

	public default void logError(Exception ex, String message) {
		LOGGER.fatal(message, ex);
	}

}
