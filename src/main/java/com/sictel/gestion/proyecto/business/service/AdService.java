package com.sictel.gestion.proyecto.business.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.InitialLdapContext;
import javax.naming.ldap.LdapContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sictel.gestion.proyecto.business.entitie.Ad;
import com.sictel.gestion.proyecto.business.repository.AdRepository;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

@Service
public class AdService {

	private static final Logger log = LogManager.getLogger(AdService.class);

	@Autowired
	AdRepository adRepository;

	/**
	 * 
	 */
	@SuppressWarnings("rawtypes")
	public void sincronizarAD() {

		List<Ad> ads = new ArrayList<Ad>();

		try {

			Properties properties = new Properties();
			properties.put(Context.INITIAL_CONTEXT_FACTORY, GestionProyectoConfig.CONFIG_AD_CONTEXT_INITIAL_FACTORY);
			properties.put(Context.PROVIDER_URL, GestionProyectoConfig.CONFIG_AD_CONTEXT_PROVIDER_URL);
			properties.put(Context.SECURITY_AUTHENTICATION, GestionProyectoConfig.CONFIG_AD_CONTEXT_SECURITY_AUT);
			properties.put(Context.SECURITY_CREDENTIALS, GestionProyectoConfig.CONFIG_AD_CONTEXT_SECURITY_CRED);
			properties.put(Context.SECURITY_PRINCIPAL, GestionProyectoConfig.CONFIG_AD_CONTEXT_SECURITY_PRIN);
			properties.put(Context.REFERRAL, "ignore");

			LdapContext ldapContext = new InitialLdapContext(properties, null);

			SearchControls searchCtls = new SearchControls();
			searchCtls.setSearchScope(SearchControls.SUBTREE_SCOPE);

			String searchFilter = GestionProyectoConfig.CONFIG_AD_CONTEXT_FILTER;
			String[] searchBases = GestionProyectoConfig.CONFIG_AD_CONTEXT_SEARCH;

			for (int i = 0; i < searchBases.length; i++) {

				try {

					NamingEnumeration<SearchResult> values = ldapContext.search(searchBases[i], searchFilter,
							searchCtls);

					while (values.hasMoreElements()) {

						Object result = values.next();
						Attributes attribs = ((SearchResult) result).getAttributes();

						Ad ad = new Ad();

						log.debug("--------------------------------------------------------------------------------");

						if (null != attribs) {

							for (NamingEnumeration ae = attribs.getAll(); ae.hasMoreElements();) {

								Attribute atr = (Attribute) ae.next();
								String attributeID = atr.getID();
								String attributeVa = atr.get(0).toString();

								log.debug("nom [" + attributeID + "] val [" + attributeVa + "]");

								switch (attributeID) {

								case "mail":
									ad.setAdEmail(attributeVa);
									break;

								case "sAMAccountName":
									ad.setAdId(attributeVa.toUpperCase());
									break;

								case "name":
									ad.setAdNomb(attributeVa);
									break;

								case "title":
									ad.setAdPuesto(attributeVa);
									break;

								case "telephoneNumber":
									ad.setAdTel(attributeVa);
									break;

								default:
									break;
								}
							}
						}
						if (ad.getAdId() != null)
							ads.add(ad);
					}
				} catch (Exception e) {
					log.error("Error carpeta de AD :".concat(searchBases[i]));
				}

			}

			for (Ad adTemp : ads) {

				if (adTemp.getAdId().length() <= 60) {
					adTemp.setAdAct(true);
					adTemp.setAdId(adTemp.getAdId().toUpperCase());
					Ad ad = obtenerAd(adTemp.getAdId());
					if (ad != null && adTemp.getAdEmail() == null) {
						adTemp.setAdEmail(ad.getAdEmail());
					}
					if (ad != null && adTemp.getAdTel() == null) {
						adTemp.setAdTel(ad.getAdTel());
					}
					if (ad != null && adTemp.getAdAct() == false) {
						adTemp.setAdAct(false);
					}
					adRepository.save(adTemp);

				} else {
					log.debug("No se guardo: [" + adTemp.getAdId() + "] na [" + adTemp.getAdNomb() + "] tel ["
							+ adTemp.getAdTel() + "] ti [" + adTemp.getAdPuesto() + "] mail [" + adTemp.getAdEmail()
							+ "]");
				}

				log.debug("userPrincipalName [" + adTemp.getAdId() + "] na [" + adTemp.getAdNomb() + "] tel ["
						+ adTemp.getAdTel() + "] ti [" + adTemp.getAdPuesto() + "] mail [" + adTemp.getAdEmail() + "]");

			}

			log.info("sincronizado AD correcto :)");

		} catch (Exception e) {
			log.error("Error en sincro AD ");
		}
	}

	/**
	 * @param lowerCase
	 * @return
	 */
	public Ad obtenerAd(String adId) {
		Ad ad = null;

		Optional<Ad> adOpc = adRepository.findById(adId);

		if (adOpc.isPresent()) {
			ad = adOpc.get();
		}

		return ad;
	}

	/**
	 * @param empleadoEmail
	 * @param b
	 */
	public Ad obtenerPorEmail(String empleadoEmail) {
		Ad ad = null;

		List<Ad> adList = adRepository.buscarAdId(empleadoEmail);

		if (!adList.isEmpty()) {
			ad = adList.get(0);
		}

		return ad;
	}

}
