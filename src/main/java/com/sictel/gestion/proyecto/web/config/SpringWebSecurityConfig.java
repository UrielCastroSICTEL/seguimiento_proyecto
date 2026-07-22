/**
 * 
 */
package com.sictel.gestion.proyecto.web.config;

import java.nio.charset.StandardCharsets;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.iv.RandomIvGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CsrfFilter;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;

import jakarta.servlet.DispatcherType;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Configuration
@EnableWebSecurity
public class SpringWebSecurityConfig {

	@Autowired
	PasswordEncoder passwordEncoder;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf((csrf) -> csrf.ignoringRequestMatchers("/login", "/WEB-INF/jsp/**", "/resources/**"))
				.authorizeHttpRequests((authorize) -> authorize
						.dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()
						.requestMatchers("/login", "/WEB-INF/jsp/login/**", "/error", "/resources/**").permitAll()
						.requestMatchers("/admin/**").hasAnyAuthority("ADMIN").anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults()).formLogin((form) -> form.loginPage("/login").permitAll()
						.failureUrl("/login?error=true").defaultSuccessUrl("/dashboard", true))
				.logout((logout) -> logout.logoutSuccessUrl("/login"));
		http.sessionManagement((httpSecuritySessionManagementConfigurer) -> httpSecuritySessionManagementConfigurer
				.maximumSessions(5).expiredUrl("/login"));

		CharacterEncodingFilter filter = new CharacterEncodingFilter();
		filter.setEncoding(StandardCharsets.UTF_8.name());
		filter.setForceEncoding(true);
		http.addFilterBefore(filter, CsrfFilter.class);

		return http.build();
	}

	@Bean
	public AuthenticationProvider ldapAuthenticationProvider() {
		return new SpringWebSecurityAuthenticationProviderLdap(GestionProyectoConfig.CONFIG_AD_CONTEXT_PROVIDER_DOMINIO,
				GestionProyectoConfig.CONFIG_AD_CONTEXT_PROVIDER_URL,
				GestionProyectoConfig.CONFIG_AD_CONTEXT_PROVIDER_ROOT_DN);
	}

	@Bean
	public AuthenticationManager authManager(HttpSecurity http) throws Exception {
		AuthenticationManagerBuilder authenticationManagerBuilder = http
				.getSharedObject(AuthenticationManagerBuilder.class);
		authenticationManagerBuilder.authenticationProvider(ldapAuthenticationProvider());
		return authenticationManagerBuilder.build();
	}

	@Bean
	public HandlerMappingIntrospector mvcHandlerMappingIntrospector() {
		return new HandlerMappingIntrospector();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return PasswordEncoderFactories.createDelegatingPasswordEncoder();
	}

	@Bean
	public StandardPBEStringEncryptor standardPBEStringEncryptor() {
		StandardPBEStringEncryptor standardPBEStringEncryptor = new StandardPBEStringEncryptor();
		standardPBEStringEncryptor.setAlgorithm("PBEWithMD5AndDES");
		standardPBEStringEncryptor.setPassword("$2a$10$thxzJeYp71DVDlekURxgCOrsDf.w2Ktg8ohdVJYdtyIU7kcQRoH3m");
		standardPBEStringEncryptor.setIvGenerator(new RandomIvGenerator());
		return standardPBEStringEncryptor;
	}

}
