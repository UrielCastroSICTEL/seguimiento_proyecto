/**
 * 
 */
package com.sictel.gestion.proyecto.web.config;

import java.beans.PropertyVetoException;
import java.util.Properties;

import javax.sql.DataSource;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.mchange.v2.c3p0.ComboPooledDataSource;

import jakarta.persistence.EntityManagerFactory;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Configuration
@PropertySource("classpath:resources/config_gestion_proyecto_con.properties")
@EnableJpaRepositories("com.sictel.gestion.proyecto.business.repository")
@EnableTransactionManagement
@ComponentScan(basePackages = { "com.sictel.gestion.proyecto.business.service",
		"com.sictel.gestion.proyecto.business.dto" })
public class SpringWebBusinessConfig {

	@Autowired
	StandardPBEStringEncryptor standardPBEStringEncryptor;

	@Value("${hibernate.pakage.scan}")
	String hibernate_pakage_scan;

	@Value("${jdbc.driver.class.name}")
	String jdbc_driver_class_name;
	@Value("${jdbc.username}")
	String jdbc_username;
	@Value("${jdbc.password}")
	String jdbc_password;
	@Value("${jdbc.url}")
	String jdbc_url;

	@Value("${hibernate.dialect}")
	String hibernate_dialect;
	@Value("${hibernate.hbm2ddl.auto}")
	String hibernate_hbm2ddl_auto;
	@Value("${hibernate.connection.autocommit}")
	String hibernate_connection_autocommit;
	@Value("${hibernate.cache}")
	String hibernate_cache;
	@Value("${hibernate.query.cache}")
	String hibernate_query_cache;
	@Value("${hibernate.statistics}")
	String hibernate_statistics;
	@Value("${hibernate.format.sql}")
	String hibernate_format_sql;

	@Value("${hibernate.show.sql}")
	String hibernate_show_sql;

	@Value("${c3p0.acquire.increment}")
	private Integer c3p0_acquire_increment;
	@Value("${c3p0.max.size}")
	private Integer c3p0_max_size;
	@Value("${c3p0.min.size}")
	private Integer c3p0_min_size;
	@Value("${c3p0.max.idle.time}")
	private Integer c3p0_max_idle_time;
	@Value("${c3p0.unreturned.connection.timeout}")
	private Integer c3p0_unreturned_connection_timeout;

	@Bean
	DataSource dataSource(Environment env) {
		ComboPooledDataSource ds = new ComboPooledDataSource();
		try {
			ds.setDriverClass(standardPBEStringEncryptor.decrypt(jdbc_driver_class_name));
//			System.out.println(standardPBEStringEncryptor.decrypt(jdbc_driver_class_name));
		} catch (IllegalStateException e) {
			e.printStackTrace();
		} catch (PropertyVetoException e) {
			e.printStackTrace();
		}
		ds.setJdbcUrl(standardPBEStringEncryptor.decrypt(jdbc_url));
//		System.out.println(standardPBEStringEncryptor.decrypt(jdbc_url));
		ds.setUser(standardPBEStringEncryptor.decrypt(jdbc_username));
//		System.out.println(standardPBEStringEncryptor.decrypt(jdbc_username));
		ds.setPassword(standardPBEStringEncryptor.decrypt(jdbc_password));
//		System.out.println(standardPBEStringEncryptor.decrypt(jdbc_password));
		ds.setAcquireIncrement(c3p0_acquire_increment);
		ds.setMinPoolSize(c3p0_min_size);
		ds.setMaxPoolSize(c3p0_max_size);
		ds.setMaxIdleTime(c3p0_max_idle_time);
		ds.setUnreturnedConnectionTimeout(c3p0_unreturned_connection_timeout);

		return ds;
	}

	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource, Environment env) {
		LocalContainerEntityManagerFactoryBean entityManager = new LocalContainerEntityManagerFactoryBean();
		entityManager.setPackagesToScan(standardPBEStringEncryptor.decrypt(hibernate_pakage_scan));
//		System.out.println(standardPBEStringEncryptor.decrypt(hibernate_pakage_scan));
		entityManager.setDataSource(dataSource);
		entityManager.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

		Properties jpaProperties = new Properties();
		jpaProperties.put("hibernate.hbm2ddl.auto", hibernate_hbm2ddl_auto);
		jpaProperties.put("hibernate.dialect", standardPBEStringEncryptor.decrypt(hibernate_dialect));
//		System.out.println(standardPBEStringEncryptor.decrypt(hibernate_dialect));
		jpaProperties.put("hibernate.connection.autocommit", hibernate_connection_autocommit);
//		jpaProperties.put("hibernate.cache.use_second_level_cache", hibernate_cache);
//		jpaProperties.put("hibernate.cache.use_query_cache", hibernate_query_cache);
//		jpaProperties.put("hibernate.cache.provider_class", "org.hibernate.cache.EhCacheProvider");
//		jpaProperties.put("hibernate.cache.region.factory_class", "org.hibernate.cache.ehcache.EhCacheRegionFactory");
		jpaProperties.put("hibernate.generate_statistics", hibernate_statistics);
		jpaProperties.put("hibernate.show_sql", hibernate_show_sql);
		jpaProperties.put("hibernate.format_sql", hibernate_format_sql);

		entityManager.setJpaProperties(jpaProperties);

		return entityManager;
	}

	@Bean
	public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
		JpaTransactionManager transactionManager = new JpaTransactionManager();
		transactionManager.setEntityManagerFactory(entityManagerFactory);
		return transactionManager;
	}

}