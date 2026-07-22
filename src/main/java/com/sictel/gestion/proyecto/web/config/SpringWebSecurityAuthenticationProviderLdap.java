
package com.sictel.gestion.proyecto.web.config;

import java.util.Collection;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.naming.Context;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.SearchControls;
import javax.naming.ldap.InitialLdapContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.ldap.CommunicationException;
import org.springframework.ldap.core.DirContextOperations;
import org.springframework.ldap.core.support.DefaultDirObjectFactory;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.ldap.SpringSecurityLdapTemplate;
import org.springframework.security.ldap.authentication.AbstractLdapAuthenticationProvider;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

import com.sictel.gestion.proyecto.business.service.EmpleadoService;


/**
 * Specialized LDAP authentication provider which uses Active Directory
 * configuration conventions.
 * 
 * <a href="https://msdn.microsoft.com/en-us/library/ms680857%28VS.85%29.aspx">
 *
 * <h3>Active Directory Sub-Error Codes</h3>
 *
 * <ul>
 * <li>525 - user not found</li>
 * <li>52e - invalid credentials</li>
 * <li>530 - not permitted to logon at this time</li>
 * <li>532 - password expired</li>
 * <li>533 - account disabled</li>
 * <li>701 - account expired</li>
 * <li>773 - user must reset password</li>
 * <li>775 - account locked</li>
 * </ul>
 */
public final class SpringWebSecurityAuthenticationProviderLdap extends AbstractLdapAuthenticationProvider {

	private static final Pattern SUB_ERROR_CODE = Pattern.compile(".*data\\s([0-9a-f]{3,4}).*");

	private static final int USERNAME_NOT_FOUND = 0x525;

	private static final int INVALID_PASSWORD = 0x52e;

	private static final int NOT_PERMITTED = 0x530;

	private static final int PASSWORD_EXPIRED = 0x532;

	private static final int ACCOUNT_DISABLED = 0x533;

	private static final int ACCOUNT_EXPIRED = 0x701;

	private static final int PASSWORD_NEEDS_RESET = 0x773;

	private static final int ACCOUNT_LOCKED = 0x775;

	private final String domain;

	private final String rootDn;

	private final String url;

	private String searchFilter = "(&(objectClass=user)(userPrincipalName={0}))";

	@Autowired
	EmpleadoService empleadoService;

	public SpringWebSecurityAuthenticationProviderLdap(String domain, String url, String rootDn) {
		Assert.isTrue(StringUtils.hasText(url), "No se encuentra URL de AD");
		this.domain = StringUtils.hasText(domain) ? domain.toLowerCase() : null;
		this.url = url;
		this.rootDn = StringUtils.hasText(rootDn) ? rootDn.toLowerCase() : null;
	}

	@Override
	protected DirContextOperations doAuthentication(UsernamePasswordAuthenticationToken auth) {
		String username = auth.getName();
		String password = (String) auth.getCredentials();
		DirContext ctx = null;

		try {
			// ctx = bindAsUser(username, password);
			final String bindUrl = this.url;
			Hashtable<String, Object> env = new Hashtable<>();
			env.put(Context.SECURITY_AUTHENTICATION, "Simple");
			String bindPrincipal = createBindPrincipal(username);
			env.put(Context.SECURITY_PRINCIPAL, bindPrincipal);
			env.put(Context.PROVIDER_URL, bindUrl);
			env.put(Context.SECURITY_CREDENTIALS, password);
			env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
			env.put(Context.OBJECT_FACTORIES, DefaultDirObjectFactory.class.getName());
			ctx = new InitialLdapContext(env, null);

			return searchForUser(ctx, username);
		} catch (CommunicationException ex) {
			this.logger.error("Error al consultar información del AD." + username, ex);
			throw badLdapConnection(ex);
		} catch (NamingException ex) {
			this.logger.error("Error LDAP [" + ex.getMessage() + "]");
			int code = parseSubErrorCode(ex.getMessage());

			switch (code) {
			case PASSWORD_EXPIRED -> throw new InternalAuthenticationServiceException("Su contraseña expiró");
			case ACCOUNT_DISABLED -> throw new InternalAuthenticationServiceException("Su usuario está deshabilitado");
			case ACCOUNT_EXPIRED -> throw new InternalAuthenticationServiceException("Su cuenta de usuario expiró");
			case ACCOUNT_LOCKED -> throw new InternalAuthenticationServiceException("Su usuario está bloqueado");
			case USERNAME_NOT_FOUND ->
				throw new InternalAuthenticationServiceException("Verifique usuario o contraseña.");
			case INVALID_PASSWORD ->
				throw new InternalAuthenticationServiceException("Verifique usuario o contraseña.");
			case NOT_PERMITTED -> throw new InternalAuthenticationServiceException("Verifique usuario o contraseña.");
			case PASSWORD_NEEDS_RESET ->
				throw new InternalAuthenticationServiceException("La contraseña expiró, cambiela.");
			default ->
				throw new InternalAuthenticationServiceException("Error al consultar información de usuario en AD.");
			}
		}
	}

	private DirContextOperations searchForUser(DirContext context, String username) throws NamingException {
		SearchControls searchControls = new SearchControls();
		searchControls.setSearchScope(SearchControls.SUBTREE_SCOPE);
		String bindPrincipal = createBindPrincipal(username);
		String searchRoot = (this.rootDn != null) ? this.rootDn : searchRootFromPrincipal(bindPrincipal);

		try {
			return SpringSecurityLdapTemplate.searchForSingleEntryInternal(context, searchControls, searchRoot,
					this.searchFilter, new Object[] { bindPrincipal, username });
		} catch (CommunicationException ex) {
			throw badLdapConnection(ex);
		} catch (IncorrectResultSizeDataAccessException ex) {
			if (ex.getActualSize() != 0) {
				throw ex;
			}
			throw badCredentials();
		}
	}

	@Override
	protected Collection<? extends GrantedAuthority> loadUserAuthorities(DirContextOperations userData, String username,
			String password) {
		Set<GrantedAuthority> authorities = new HashSet<GrantedAuthority>();

		authorities = empleadoService.obtenerRol(username);

		return authorities;
	}

	private BadCredentialsException badCredentials() {
		return new BadCredentialsException(
				this.messages.getMessage("LdapAuthenticationProvider.badCredentials", "Contraseña incorrecta."));
	}

	private InternalAuthenticationServiceException badLdapConnection(Throwable cause) {
		return new InternalAuthenticationServiceException(this.messages.getMessage(
				"LdapAuthenticationProvider.badLdapConnection", "Error al consultar información del AD."), cause);
	}

	private int parseSubErrorCode(String message) {
		Matcher matcher = SUB_ERROR_CODE.matcher(message);
		if (matcher.matches()) {
			return Integer.parseInt(matcher.group(1), 16);
		}
		return -1;
	}

	String createBindPrincipal(String username) {
		if (this.domain == null || username.toLowerCase().endsWith(this.domain)) {
			return username;
		}
		return username + "@" + this.domain;
	}

	private String searchRootFromPrincipal(String bindPrincipal) {
		int atChar = bindPrincipal.lastIndexOf('@');
		if (atChar < 0) {
			this.logger.debug("User principal '" + bindPrincipal
					+ "' does not contain the domain, and no domain has been configured");
			throw badCredentials();
		}
		return rootDnFromDomain(bindPrincipal.substring(atChar + 1, bindPrincipal.length()));
	}

	private String rootDnFromDomain(String domain) {
		String[] tokens = StringUtils.tokenizeToStringArray(domain, ".");
		StringBuilder root = new StringBuilder();
		for (String token : tokens) {
			if (root.length() > 0) {
				root.append(',');
			}
			root.append("dc=").append(token);
		}
		return root.toString();
	}

}
