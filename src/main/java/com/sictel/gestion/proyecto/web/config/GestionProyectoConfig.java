/**
 * 
 */
package com.sictel.gestion.proyecto.web.config;

import java.text.SimpleDateFormat;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Configuration
@PropertySource("classpath:resources/config_gestion_proyecto.properties")
public class GestionProyectoConfig {

	@Autowired
	StandardPBEStringEncryptor standardPBEStringEncryptor;

	@Value("${config.ad.context.provider.dominio}")
	String config_ad_context_provider_dominio;
	static public String CONFIG_AD_CONTEXT_PROVIDER_DOMINIO;

	@Value("${config.ad.context.provider.root.dn}")
	String config_ad_context_provider_root_dn;
	static public String CONFIG_AD_CONTEXT_PROVIDER_ROOT_DN;

	@Value("${config.ad.context.initial.factory}")
	String config_ad_context_initial_factory;
	static public String CONFIG_AD_CONTEXT_INITIAL_FACTORY;

	@Value("${config.ad.context.provider.url}")
	String config_ad_context_provider_url;
	static public String CONFIG_AD_CONTEXT_PROVIDER_URL;

//	@Value("${config.ad.context.service}")
//	String config_ad_context_service;
//	static public String CONFIG_AD_CONTEXT_SERVICE;

	@Value("${config.ad.context.security.aut}")
	String config_ad_context_security_aut;
	static public String CONFIG_AD_CONTEXT_SECURITY_AUT;

	@Value("${config.ad.context.security.pri}")
	String config_ad_context_security_pri;
	static public String CONFIG_AD_CONTEXT_SECURITY_PRI;

	@Value("${config.ad.context.security.cre}")
	String config_ad_context_security_cre;
	static public String CONFIG_AD_CONTEXT_SECURITY_CRE;

	@Value("${config.ad.context.security.prin}")
	String config_ad_context_security_prin;
	static public String CONFIG_AD_CONTEXT_SECURITY_PRIN;

	@Value("${config.ad.context.security.cred}")
	String config_ad_context_security_cred;
	static public String CONFIG_AD_CONTEXT_SECURITY_CRED;

	@Value("${config.ad.context.filter}")
	String config_ad_context_filter;
	static public String CONFIG_AD_CONTEXT_FILTER;

	@Value("${config.ad.context.search}")
	String config_ad_context_search;
	static public String[] CONFIG_AD_CONTEXT_SEARCH;

//	@Value("${config.correo.notifi}")
//	String config_correo_notifi;
//	static public String CONFIG_CORREO_NOTIFI;

	@Value("${config.ruta}")
	String config_ruta;
	static public String CONFIG_RUTA;

	@Value("${config.resource}")
	String config_resource;
	static public String CONFIG_RESOURCE;

	@Value("${config.format.date.in}")
	String config_format_date_in;
	static public SimpleDateFormat CONFIG_FORMAT_DATE_IN;

//	@Value("${config.format.date.out}")
//	String config_format_date_out;
//	static public SimpleDateFormat CONFIG_FORMAT_DATE_OUT;

	@Value("${config.format.date.id}")
	String config_format_date_id;
	static public SimpleDateFormat CONFIG_FORMAT_DATE_ID;
	static public SimpleDateFormat CONFIG_FORMAT_DATE_LO;
//
//	@Value("${config.format.deci.out}")
//	String config_format_deci_out;
//	static public DecimalFormat CONFIG_FORMAT_DECI_OUT;
//
//	@Value("${config.format.deci.id}")
//	String config_format_deci_id;
//	static public DecimalFormat CONFIG_FORMAT_DECI_ID;

//	@Value("${config.format.carp.no.contrato}")
//	String config_format_carp_no_contrato;
//	static public String CONFIG_FORMAT_CARP_NO_CONTRATO;
//
//	@Value("${config.format.carp.no.convenio}")
//	String config_format_carp_no_convenio;
//	static public String CONFIG_FORMAT_CARP_NO_CONVENIO;
//
//	@Value("${config.format.carp.no.confiden}")
//	String config_format_carp_no_confiden;
//	static public String CONFIG_FORMAT_CARP_NO_CONFIDEN;
//
//	@Value("${config.format.carp.se}")
//	String config_format_carp_se;
//	static public String CONFIG_FORMAT_CARP_SE;
//
//	@Value("${config.format.carp.default}")
//	String config_format_carp_default;
//	static public String CONFIG_FORMAT_CARP_DEFAULT;
//
//	@Value("${config.format.carp.etiqueta.file.temp}")
//	String config_format_carp_etiqueta_file_temp;
//	static public String CONFIG_FORMAT_CARP_ETIQUETA_FILE_TEMP;
//
//	@Value("${config.format.carp.etiqueta.jasper.contrato}")
//	String config_format_carp_etiqueta_jasper_contrato;
//	static public String CONFIG_FORMAT_CARP_ETIQUETA_JASPER_CONTRATO;
//
//	@Value("${config.format.carp.etiqueta.jasper.convenio}")
//	String config_format_carp_etiqueta_jasper_convenio;
//	static public String CONFIG_FORMAT_CARP_ETIQUETA_JASPER_CONVENIO;
//
//	@Value("${config.format.carp.etiqueta.periodo.fecha}")
//	String config_format_carp_etiqueta_periodo_fecha;
//	static public SimpleDateFormat CONFIG_FORMAT_CARP_ETIQUETA_PERIODO_FECHA;
//
//	@Value("${config.format.carp.etiqueta.periodo.format}")
//	String config_format_carp_etiqueta_periodo_format;
//	static public String CONFIG_FORMAT_CARP_ETIQUETA_PERIODO_FORMAT;

//	@Value("${config.format.carp.etiqueta.qr.format}")
//	String config_format_carp_etiqueta_qr_format;
//	static public String CONFIG_FORMAT_CARP_ETIQUETA_QR_FORMAT;

//	@Value("${config.format.carp.etiqueta.gs.logo}")
//	String config_format_carp_etiqueta_gs_logo;
//	static public String CONFIG_FORMAT_CARP_ETIQUETA_GS_LOGO;

//	@Value("${config.format.carp.etiqueta.empresas.max}")
//	Integer config_format_carp_etiqueta_empresas_max;
//	static public Integer CONFIG_FORMAT_CARP_ETIQUETA_EMPRESAS_MAX;

	@Value("${config.graph.clieId}")
	String config_graph_clieId;
	static public String CONFIG_GRAPH_CLIEID;

	@Value("${config.graph.tenaId}")
	String config_graph_tenaId;
	static public String CONFIG_GRAPH_TENAID;

	@Value("${config.graph.clieSe}")
	String config_graph_clieSe;
	static public String CONFIG_GRAPH_CLIESE;

	@Value("${config.graph.scopes}")
	String config_graph_scopes;
	static public String CONFIG_GRAPH_SCOPES;

	@Value("${config.graph.team.sep}")
	String config_graph_team_sep;
	static public String CONFIG_GRAPH_TEAM_SEP;

	@Value("${config.http.get}")
	String config_http_get;
	static public String CONFIG_HTTP_GET;

	@Bean
	public GestionProyectoConfig reguardo() {
		CONFIG_HTTP_GET = config_http_get;

		CONFIG_AD_CONTEXT_INITIAL_FACTORY = standardPBEStringEncryptor.decrypt(config_ad_context_initial_factory);
		CONFIG_AD_CONTEXT_PROVIDER_URL = standardPBEStringEncryptor.decrypt(config_ad_context_provider_url);
		CONFIG_AD_CONTEXT_PROVIDER_DOMINIO = standardPBEStringEncryptor.decrypt(config_ad_context_provider_dominio);
		CONFIG_AD_CONTEXT_PROVIDER_ROOT_DN = standardPBEStringEncryptor.decrypt(config_ad_context_provider_root_dn);
//		CONFIG_AD_CONTEXT_SERVICE = standardPBEStringEncryptor.decrypt(config_ad_context_service);
		CONFIG_AD_CONTEXT_SECURITY_AUT = standardPBEStringEncryptor.decrypt(config_ad_context_security_aut);
		CONFIG_AD_CONTEXT_SECURITY_PRI = standardPBEStringEncryptor.decrypt(config_ad_context_security_pri);
		CONFIG_AD_CONTEXT_SECURITY_CRE = standardPBEStringEncryptor.decrypt(config_ad_context_security_cre);
		CONFIG_AD_CONTEXT_SECURITY_PRIN = standardPBEStringEncryptor.decrypt(config_ad_context_security_prin);
		CONFIG_AD_CONTEXT_SECURITY_CRED = standardPBEStringEncryptor.decrypt(config_ad_context_security_cred);
		CONFIG_AD_CONTEXT_FILTER = standardPBEStringEncryptor.decrypt(config_ad_context_filter);
		CONFIG_AD_CONTEXT_SEARCH = standardPBEStringEncryptor.decrypt(config_ad_context_search).split("\\|");
//		CONFIG_CORREO_NOTIFI = standardPBEStringEncryptor.decrypt(config_correo_notifi);

		CONFIG_RUTA = standardPBEStringEncryptor.decrypt(config_ruta);
		CONFIG_RESOURCE = config_resource;

		CONFIG_FORMAT_DATE_IN = new SimpleDateFormat(config_format_date_in);
//		CONFIG_FORMAT_DATE_OUT = new SimpleDateFormat(config_format_date_out);
		CONFIG_FORMAT_DATE_ID = new SimpleDateFormat(config_format_date_id);
		CONFIG_FORMAT_DATE_LO = new SimpleDateFormat(config_format_date_id.replaceAll("_", ""));
//		CONFIG_FORMAT_DECI_OUT = new DecimalFormat(config_format_deci_out);
//		CONFIG_FORMAT_DECI_ID = new DecimalFormat(config_format_deci_id);

//		CONFIG_FORMAT_CARP_NO_CONTRATO = config_format_carp_no_contrato;
//		CONFIG_FORMAT_CARP_NO_CONVENIO = config_format_carp_no_convenio;
//		CONFIG_FORMAT_CARP_NO_CONFIDEN = config_format_carp_no_confiden;
//		CONFIG_FORMAT_CARP_SE = config_format_carp_se;
//		CONFIG_FORMAT_CARP_ETIQUETA_FILE_TEMP = config_format_carp_etiqueta_file_temp;
//		CONFIG_FORMAT_CARP_ETIQUETA_JASPER_CONTRATO = config_format_carp_etiqueta_jasper_contrato;
//		CONFIG_FORMAT_CARP_ETIQUETA_JASPER_CONVENIO = config_format_carp_etiqueta_jasper_convenio;
//		CONFIG_FORMAT_CARP_ETIQUETA_PERIODO_FECHA = new SimpleDateFormat(config_format_carp_etiqueta_periodo_fecha);
//		CONFIG_FORMAT_CARP_ETIQUETA_PERIODO_FORMAT = config_format_carp_etiqueta_periodo_format;
//		CONFIG_FORMAT_CARP_ETIQUETA_QR_FORMAT = config_format_carp_etiqueta_qr_format;
//		CONFIG_FORMAT_CARP_ETIQUETA_GS_LOGO = config_format_carp_etiqueta_gs_logo;

		CONFIG_GRAPH_CLIEID = standardPBEStringEncryptor.decrypt(config_graph_clieId);
		CONFIG_GRAPH_CLIESE = standardPBEStringEncryptor.decrypt(config_graph_clieSe);
		CONFIG_GRAPH_SCOPES = standardPBEStringEncryptor.decrypt(config_graph_scopes);
		CONFIG_GRAPH_TENAID = standardPBEStringEncryptor.decrypt(config_graph_tenaId);
		CONFIG_GRAPH_TEAM_SEP = config_graph_team_sep;

		return new GestionProyectoConfig();
	}

}
