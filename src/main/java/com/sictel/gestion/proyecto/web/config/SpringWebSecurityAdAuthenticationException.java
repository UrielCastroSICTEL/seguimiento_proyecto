/**
 * 
 */
package com.sictel.gestion.proyecto.web.config;

import org.springframework.security.core.AuthenticationException;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public class SpringWebSecurityAdAuthenticationException extends AuthenticationException {

	/**
	* 
	*/
	private static final long serialVersionUID = 1L;

	private final String dataCode;

	SpringWebSecurityAdAuthenticationException(String dataCode, String message, Throwable cause) {
		super(message, cause);
		this.dataCode = dataCode;
	}

	public String getDataCode() {
		return this.dataCode;
	}

}
