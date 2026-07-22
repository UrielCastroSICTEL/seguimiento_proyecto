package com.sictel.gestion.proyecto.business.service;

import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import com.azure.identity.ClientSecretCredential;
import com.azure.identity.ClientSecretCredentialBuilder;
import com.microsoft.graph.groups.item.sites.item.SiteItemRequestBuilder;
import com.microsoft.graph.models.AadUserConversationMember;
import com.microsoft.graph.models.Attachment;
import com.microsoft.graph.models.Attendee;
import com.microsoft.graph.models.AttendeeType;
import com.microsoft.graph.models.BodyType;
import com.microsoft.graph.models.Channel;
import com.microsoft.graph.models.ChannelMembershipType;
import com.microsoft.graph.models.ConversationMember;
import com.microsoft.graph.models.ConversationMemberCollectionResponse;
import com.microsoft.graph.models.DateTimeTimeZone;
import com.microsoft.graph.models.EmailAddress;
import com.microsoft.graph.models.Event;
import com.microsoft.graph.models.FileAttachment;
import com.microsoft.graph.models.GiphyRatingType;
import com.microsoft.graph.models.Group;
import com.microsoft.graph.models.ItemBody;
import com.microsoft.graph.models.Location;
import com.microsoft.graph.models.Message;
import com.microsoft.graph.models.MessageCollectionResponse;
import com.microsoft.graph.models.OnlineMeetingProviderType;
import com.microsoft.graph.models.PlannerBucket;
import com.microsoft.graph.models.PlannerPlan;
import com.microsoft.graph.models.PlannerPlanContainer;
import com.microsoft.graph.models.PlannerTask;
import com.microsoft.graph.models.Recipient;
import com.microsoft.graph.models.Site;
import com.microsoft.graph.models.Team;
import com.microsoft.graph.models.TeamCollectionResponse;
import com.microsoft.graph.models.TeamFunSettings;
import com.microsoft.graph.models.TeamMemberSettings;
import com.microsoft.graph.models.TeamMessagingSettings;
import com.microsoft.graph.models.TeamVisibilityType;
import com.microsoft.graph.models.TeamsAppDefinition;
import com.microsoft.graph.models.TeamsAppInstallation;
import com.microsoft.graph.models.TeamsAppInstallationCollectionResponse;
import com.microsoft.graph.models.TeamsTab;
import com.microsoft.graph.models.TeamsTabConfiguration;
import com.microsoft.graph.models.User;
import com.microsoft.graph.serviceclient.GraphServiceClient;
import com.microsoft.graph.users.item.sendmail.SendMailPostRequestBody;
import com.sictel.gestion.proyecto.business.dto.CorreoAttach;
import com.sictel.gestion.proyecto.business.entitie.Correo;
import com.sictel.gestion.proyecto.business.enu.CorreoTipo;
import com.sictel.gestion.proyecto.business.repository.CorreoRepository;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

@Service
public class CorreoService {

	private static final Logger log = LogManager.getLogger(CorreoService.class);

	@Autowired
	CorreoRepository correoRepository;

	/**
	 * 
	 */
	public void test() {
		List<CorreoAttach> files = new ArrayList<CorreoAttach>();
		List<String> to = new ArrayList<String>();
		List<String> cc = new ArrayList<String>();
		List<String> cco = new ArrayList<String>();
		Correo correo = correoRepository.findById(CorreoTipo.CORREO_PROY_ALTA.toString()).get();

		to.add("ucastro@sictel.com");
		cc.add("uriel_castro_arriaga@hotmail.com");

		enviarCorreo(correo, to, cc, cco, files);

		log.debug("[CORREO] [TEST] Correo enviado...");

	}

	/**
	 * @param correo
	 * @param to
	 * @param cc
	 * @param cco
	 * @param files
	 */
	public Boolean enviarCorreo(Correo correo, List<String> to, List<String> cc, List<String> cco,
			List<CorreoAttach> files) {
		ResourceLoader resourceLoader = new DefaultResourceLoader();
		LinkedList<Recipient> emails = null;
		Recipient recipient = null;
		EmailAddress emailAddress = null;
		Boolean result = false;
		LinkedList<Attachment> attachments = null;
		FileAttachment attachment = null;
		String temp = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			Message message = new Message();
			message.setSubject(correo.getCorreoAsunto());

			StringBuilder sb = new StringBuilder();
			sb.append(correo.getCorreoDetalle().getCorreoDetalleCabecera());
			sb.append(correo.getCorreoTexto());
			sb.append(correo.getCorreoDetalle().getCorreoDetalleElem01());
			sb.append(correo.getCorreoDetalle().getCorreoDetalleElem02());
			sb.append(correo.getCorreoDetalle().getCorreoDetallePiePag());

			temp = sb.toString();

			if (correo.getCorreoDetalle().getCorreoDetalleAttach() != null) {
				for (String string : correo.getCorreoDetalle().getCorreoDetalleAttach().split(",")) {
					Resource resource = resourceLoader.getResource("classpath:resources/".concat(string));

					temp = temp.replace(string, Base64.getEncoder().encodeToString(resource.getContentAsByteArray()));

				}
			}

			ItemBody body = new ItemBody();
			body.setContentType(BodyType.Html);
			body.setContent(temp);
			message.setBody(body);

			if (to.size() > 0) {
				emails = new LinkedList<Recipient>();
				for (String string : to) {
					recipient = new Recipient();
					emailAddress = new EmailAddress();
					emailAddress.setAddress(string);
					recipient.setEmailAddress(emailAddress);
					emails.add(recipient);
				}
				message.setToRecipients(emails);
			}

			if (cc.size() > 0) {
				emails = new LinkedList<Recipient>();
				for (String string : cc) {
					recipient = new Recipient();
					emailAddress = new EmailAddress();
					emailAddress.setAddress(string);
					recipient.setEmailAddress(emailAddress);
					emails.add(recipient);
				}
				message.setCcRecipients(emails);
			}

			if (cc.size() > 0) {
				emails = new LinkedList<Recipient>();
				for (String string : cc) {
					recipient = new Recipient();
					emailAddress = new EmailAddress();
					emailAddress.setAddress(string);
					recipient.setEmailAddress(emailAddress);
					emails.add(recipient);
				}
				message.setCcRecipients(emails);
			}

			if (cco.size() > 0) {
				emails = new LinkedList<Recipient>();
				for (String string : cco) {
					recipient = new Recipient();
					emailAddress = new EmailAddress();
					emailAddress.setAddress(string);
					recipient.setEmailAddress(emailAddress);
					emails.add(recipient);
				}
				message.setBccRecipients(emails);
			}

			if (files != null) {
				attachments = new LinkedList<Attachment>();
				for (CorreoAttach correoAttach : files) {
					attachment = new FileAttachment();
					attachment.setOdataType("#microsoft.graph.fileAttachment");
					attachment.setName(correoAttach.getName());
					attachment.setContentType(MediaType.APPLICATION_PDF_VALUE);
					attachment.setContentBytes(correoAttach.getBytes());
				}
				attachments.add(attachment);
			}

			message.setAttachments(attachments);

			SendMailPostRequestBody sendMailPostRequestBody = new SendMailPostRequestBody();

			sendMailPostRequestBody.setMessage(message);
			sendMailPostRequestBody.setSaveToSentItems(true);
			graphClient.users().byUserId(GestionProyectoConfig.CONFIG_AD_CONTEXT_SECURITY_PRI).sendMail()
					.post(sendMailPostRequestBody);

			result = true;

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;

	}

	/**
	 * @param correo
	 * @param to
	 * @param cc
	 * @param cco
	 * @param files
	 */
	public String enviarJunta(Correo correo, List<String> emails, String ini, String fin) {

		ResourceLoader resourceLoader = new DefaultResourceLoader();
		String result = null;
		DateTimeTimeZone timeZone = null;
		Attendee attendee = null;
		EmailAddress emailAddress = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			Event event = new Event();
			event.setSubject(correo.getCorreoAsunto());

			StringBuilder sb = new StringBuilder();
			sb.append(correo.getCorreoDetalle().getCorreoDetalleCabecera());
			sb.append(correo.getCorreoTexto());
			sb.append(correo.getCorreoDetalle().getCorreoDetalleElem01());
			sb.append(correo.getCorreoDetalle().getCorreoDetalleElem02());
			sb.append(correo.getCorreoDetalle().getCorreoDetallePiePag());

			String temp = sb.toString();

			if (correo.getCorreoDetalle().getCorreoDetalleAttach() != null) {
				for (String string : correo.getCorreoDetalle().getCorreoDetalleAttach().split(",")) {
					Resource resource = resourceLoader.getResource("classpath:resources/".concat(string));

					temp = temp.replace(string, Base64.getEncoder().encodeToString(resource.getContentAsByteArray()));

				}
			}

//			Correo correo = correoRepository.findById(viatiAntiCrea.toString()).get();

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			timeZone = new DateTimeTimeZone();
			timeZone.setDateTime(ini);
//			timeZone.setDateTime(sdfDate.format(cale.getCalendarioFecha()).concat("T")
//					.concat(sdfTime.format(cale.getCalendarioIni())));
			timeZone.setTimeZone("America/Mexico_City");
			event.setStart(timeZone);
			timeZone = new DateTimeTimeZone();
			timeZone.setDateTime(fin);
//			timeZone.setDateTime(sdfDate.format(cale.getCalendarioFecha()).concat("T")
//					.concat(sdfTime.format(cale.getCalendarioFin())));
			timeZone.setTimeZone("America/Mexico_City");
			event.setEnd(timeZone);

			LinkedList<Attendee> attendees = new LinkedList<Attendee>();

			for (String adIdTemp : emails) {
				attendee = new Attendee();
				emailAddress = new EmailAddress();
				emailAddress.setAddress(adIdTemp);
				attendee.setEmailAddress(emailAddress);
				attendee.setType(AttendeeType.Required);
				attendees.add(attendee);
			}

			event.setAttendees(attendees);

			ItemBody body = new ItemBody();
			body.setContentType(BodyType.Html);
			body.setContent(temp);
			event.setBody(body);

//			log.debug("- - - - - - - -- - - - -- - - - - - -");
//			log.debug(sdfDate.format(cale.getCalendarioFecha()));
//			log.debug(sdfTime.format(cale.getCalendarioIni()));
//			log.debug(sdf.parse(sdfDate.format(cale.getCalendarioFecha()).concat(" ")
//					.concat(sdfTime.format(cale.getCalendarioIni()))));
//			log.debug("- - - - - - - -- - - - -- - - - - - -");
//			log.debug("- - - - - - - -- - - - -- - - - - - -");
//			log.debug(sdfDate.format(cale.getCalendarioFecha()));
//			log.debug(sdfTime.format(cale.getCalendarioFin()));
//			log.debug(sdf.parse(sdfDate.format(cale.getCalendarioFecha()).concat(" ")
//					.concat(sdfTime.format(cale.getCalendarioFin()))));
//			log.info("- - - - - - - -- - - - -- - - - - - -");

			Location location = new Location();
			location.setDisplayName("Online");
			event.setLocation(location);

			event.setAllowNewTimeProposals(true);
			event.setTransactionId(UUID.randomUUID().toString());

			event.setIsOnlineMeeting(true);
			event.setOnlineMeetingProvider(OnlineMeetingProviderType.TeamsForBusiness);

			Event resultt = graphClient.users().byUserId(GestionProyectoConfig.CONFIG_AD_CONTEXT_SECURITY_PRI).events()
					.post(event, requestConfiguration -> {
						requestConfiguration.headers.add("Prefer",
								"outlook.timezone=\"" + "America/Mexico_City" + "\"");
					});

			log.debug(resultt.getId());

			log.info("Correo tipo [MEETING][CREAR] uuid: ".concat(resultt.getId()));

			result = resultt.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;

	}

	/**
	 * @param correo
	 * @param to
	 * @param cc
	 * @param cco
	 * @param files
	 */
	public String editarEvento(Correo correo, String ini, String fin, String id) {
		String result = null;
		DateTimeTimeZone timeZone = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			Event event = new Event();

//			StringBuilder sb = new StringBuilder();
//			sb.append(correo.getCorreoDetalle().getCorreoDetalleCabecera());
//			sb.append(correo.getCorreoTexto());
//			sb.append(correo.getCorreoDetalle().getCorreoDetalleElem01());
//			sb.append(correo.getCorreoDetalle().getCorreoDetalleElem02());
//			sb.append(correo.getCorreoDetalle().getCorreoDetallePiePag());
//			String temp = sb.toString();

//			ItemBody body = new ItemBody();
//			body.setContentType(BodyType.Html);
//			body.setContent(temp);
//			event.setBody(body);

			timeZone = new DateTimeTimeZone();
			timeZone.setDateTime(ini);
			timeZone.setTimeZone("America/Mexico_City");
			event.setStart(timeZone);
			timeZone = new DateTimeTimeZone();
			timeZone.setDateTime(fin);
			timeZone.setTimeZone("America/Mexico_City");
			event.setEnd(timeZone);

//			event.setIsOnlineMeeting(true);
//			event.setOnlineMeetingProvider(OnlineMeetingProviderType.TeamsForBusiness);
//			event.setIsReminderOn(true);
//			event.setHideAttendees(false);

			Event resultt = graphClient.users().byUserId(GestionProyectoConfig.CONFIG_AD_CONTEXT_SECURITY_PRI).events()
					.byEventId(id).patch(event);

			log.debug(resultt.getId());

			log.info("Correo tipo [MEETING][EDITA] uuid: ".concat(resultt.getId()));

			result = resultt.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;

	}

	/**
	 * @param juntaMeetingId
	 * @return
	 */
	public String eliminarEvento(String juntaMeetingId) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			graphClient.users().byUserId(GestionProyectoConfig.CONFIG_AD_CONTEXT_SECURITY_PRI).events()
					.byEventId(juntaMeetingId).delete();

			log.debug(juntaMeetingId);

			log.info("Correo tipo [MEETING][ELIMI] uuid: ".concat(juntaMeetingId));

			result = juntaMeetingId;

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;
	}

	/**
	 * @param emails
	 * @param proyectoIden
	 * @param proyectoName
	 * @return
	 */
	public String crearGrupo365(List<String> emails, String proyectoIden, String proyectoName) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);
			String name = String.format(GestionProyectoConfig.CONFIG_GRAPH_TEAM_SEP, proyectoIden, proyectoName);

			Group group = new Group();
			group.setDescription("Grupo creado automaticamente para los planes y tareas del proyecto ["
					.concat(proyectoIden).concat("]"));
			group.setDisplayName(name);
			LinkedList<String> groupTypes = new LinkedList<String>();
			groupTypes.add("Unified");
			group.setGroupTypes(groupTypes);
			group.setMailEnabled(false);
			group.setMailNickname(proyectoIden.concat(sdf.format(new Date())));
			group.setSecurityEnabled(true);
			HashMap<String, Object> additionalData = new HashMap<String, Object>();
			LinkedList<String> ownersOdataBind = new LinkedList<String>();

			for (String string : emails) {
				try {
					User user = graphClient.users().byUserId(string).get();
					ownersOdataBind.add("https://graph.microsoft.com/v1.0/users/".concat(user.getId()));
				} catch (Exception e) {
					log.warn("Correo tipo [ GROUP ][ERROR] agregar user : ".concat(string));
				}
			}

			additionalData.put("owners@odata.bind", ownersOdataBind);
//			LinkedList<String> membersOdataBind = new LinkedList<String>();
//			additionalData.put("members@odata.bind", membersOdataBind);
			group.setAdditionalData(additionalData);

			Group group_r = graphClient.groups().post(group);
			log.info("Correo tipo [ GROUP ][CREAR] id: ".concat(group_r.getId()));
			result = group_r.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;
	}

	/**
	 * @param proyectoGrupoId
	 * @return
	 */
	public String crearTeam(String proyectoGrupoId) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			Team team = new Team();
			TeamMemberSettings memberSettings = new TeamMemberSettings();
			memberSettings.setAllowCreatePrivateChannels(true);
			memberSettings.setAllowCreateUpdateChannels(true);
			team.setMemberSettings(memberSettings);
			TeamMessagingSettings messagingSettings = new TeamMessagingSettings();
			messagingSettings.setAllowUserEditMessages(true);
			messagingSettings.setAllowUserDeleteMessages(true);
			team.setMessagingSettings(messagingSettings);
			TeamFunSettings funSettings = new TeamFunSettings();
			funSettings.setAllowGiphy(true);
			funSettings.setGiphyContentRating(GiphyRatingType.Strict);
			team.setFunSettings(funSettings);
			Team team_r = graphClient.groups().byGroupId(proyectoGrupoId).team().put(team);

			log.info("Correo tipo [ TEAMS ][CREAR] temp ID: ".concat(team_r.getId()));
			result = team_r.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;

	}

	/**
	 * @param emails
	 * @param proyectoName
	 * @return
	 */
	public String crearTeam(String responsable, String proyectoName) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			String string = UUID.randomUUID().toString();
			Team team = new Team();
			team.setVisibility(TeamVisibilityType.Public);
			team.setId(string);
			team.setDisplayName(proyectoName);
			team.setDescription(string);
			team.setFirstChannelName("General");
			LinkedList<ConversationMember> members = new LinkedList<ConversationMember>();
			AadUserConversationMember conversationMember = new AadUserConversationMember();
			conversationMember.setOdataType("#microsoft.graph.aadUserConversationMember");
			LinkedList<String> roles = new LinkedList<String>();
			roles.add("owner");
			conversationMember.setRoles(roles);
			HashMap<String, Object> additionalData = new HashMap<String, Object>();
			additionalData.put("user@odata.bind", "https://graph.microsoft.com/v1.0/users('" + responsable + "')");
			conversationMember.setAdditionalData(additionalData);
			members.add(conversationMember);
			team.setMembers(members);
			HashMap<String, Object> additionalData1 = new HashMap<String, Object>();
			additionalData1.put("template@odata.bind", "https://graph.microsoft.com/v1.0/teamsTemplates('standard')");
			team.setAdditionalData(additionalData1);
			graphClient.teams().post(team);

			log.info("Correo tipo [ TEAMS ][CREAR] temp ID: ".concat(string));
			result = string;

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
			result = null;
			;
		}

		return result;
	}

	/**
	 * @param proyectoGrupoId
	 * @return
	 */
	public String renombrarTeam(String idTemp, String proyectoName) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			TeamCollectionResponse teamCollectionResponse = graphClient.teams().get(requestConfiguration -> {
				requestConfiguration.queryParameters.filter = "displayName eq '" + proyectoName + "'";
			});

			for (Team teamTemp : teamCollectionResponse.getValue()) {
				if (idTemp.equals(teamTemp.getDescription())) {
					log.info("Correo tipo [ TEAMS ][OBTEN] id: ".concat(teamTemp.getId()));
					result = teamTemp.getId();
				}
			}

			if (result != null) {
				Team team_edit = new Team();
				team_edit.setDescription("Grupo creado automaticamente para los planes y tareas del proyecto ["
						.concat(proyectoName).concat("]"));
				graphClient.teams().byTeamId(result).patch(team_edit);

				log.info("Correo tipo [ TEAMS ][EDITA] id: ".concat(result));
			} else {
				log.warn("Correo tipo [ TEAMS ][ERROR] No: ".concat(idTemp));
				result = null;
			}

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
			result = null;
		}

		return result;
	}

	/**
	 * @param proyectoGrupoId
	 * @return
	 */
	public String urlShare(String proyectoGrupoId) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			SiteItemRequestBuilder siteRequestBuilder = graphClient.groups().byGroupId(proyectoGrupoId).sites()
					.bySiteId("root");
			if (siteRequestBuilder.get() != null) {
				Site rootSite = siteRequestBuilder.get();

				log.debug("Successfully retrieved the root site for group: " + proyectoGrupoId);
				log.debug("Site ID: " + rootSite.getId());
				log.debug("Site Display Name: " + rootSite.getDisplayName());
				log.debug("Site Web URL: " + rootSite.getWebUrl());

				result = rootSite.getWebUrl();

				log.info("Correo tipo [SHARE_P][G_URL] Url: ".concat(result));
			} else {
				log.warn("Correo tipo [SHARE_P][ERROR] No: ".concat(proyectoGrupoId));
				result = null;
			}

		} catch (

		Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
			result = null;
		}

		return result;
	}

	/**
	 * @param proyectoTeamId
	 * @param emails
	 * @return
	 */
	public Boolean addParticis(String proyectoTeamId, List<String> emails) {
		Map<String, String> correos = new HashMap<String, String>();
		String correo = null;
		Boolean result = true;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };
			ConversationMemberCollectionResponse cms = null;

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			try {
				cms = graphClient.teams().byTeamId(proyectoTeamId).members().get();

				for (ConversationMember cm : cms.getValue()) {
					correo = cm.getBackingStore().get("email").toString();
					correos.put(correo, correo);
				}
			} catch (Exception e) {
				log.warn("Correo tipo [ PARTI ][ERROR] Error al consultar team");
			}

			for (String email : emails) {
				if (!correos.containsKey(email)) {
					try {
						User user = graphClient.users().byUserId(email).get();
						log.debug("Correo tipo [ PARTI ][ERROR] agregar user : ".concat(user.getMail()));
					} catch (Exception e) {
						correos.put(email, email);
					}
					try {
						AadUserConversationMember conversationMember = new AadUserConversationMember();
						conversationMember.setOdataType("#microsoft.graph.aadUserConversationMember");
						LinkedList<String> roles = new LinkedList<String>();
						roles.add("owner");
						conversationMember.setRoles(roles);
						HashMap<String, Object> additionalData = new HashMap<String, Object>();
						additionalData.put("user@odata.bind",
								"https://graph.microsoft.com/v1.0/users('" + email + "')");
						conversationMember.setAdditionalData(additionalData);
						graphClient.teams().byTeamId(proyectoTeamId).members().post(conversationMember);
						correos.put(email, email);
					} catch (Exception e) {
						correos.put(email, email);
					}

				}
			}

			for (String email : emails) {
				if (!correos.containsKey(email))
					result = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
			result = false;
		}

		return result;
	}

	/**
	 * @param proyectoTeamId
	 * @param proyectoIden
	 * @return
	 */
	public String crearCanal(String proyectoTeamId, String proyectoIden) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			Channel channel = new Channel();
			channel.setDisplayName("Tareas de juntas - ".concat(proyectoIden));
			channel.setDescription("Este canal contiene las tareas de las juntas generadas automaticamente");
			channel.setMembershipType(ChannelMembershipType.Standard);
			Channel channel_r = graphClient.teams().byTeamId(proyectoTeamId).channels().post(channel);

			log.info("Correo tipo [CHANNEL][CREAR] id: ".concat(channel_r.getId()));
			result = channel_r.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;

	}

	/**
	 * @param proyectoGrupoId
	 * @param proyectoIden
	 * @return
	 */
	public String crearPlan(String proyectoGrupoId, String proyectoIden) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			PlannerPlan plannerPlan = new PlannerPlan();
			PlannerPlanContainer container = new PlannerPlanContainer();
			container.setUrl("https://graph.microsoft.com/v1.0/groups/".concat(proyectoGrupoId));
			plannerPlan.setContainer(container);
			plannerPlan.setTitle("Plan - ".concat(proyectoIden));
			PlannerPlan plannerPlan_r = graphClient.planner().plans().post(plannerPlan);

			log.info("Correo tipo [PLANNER][CREAR] id: ".concat(plannerPlan_r.getId()));
			result = plannerPlan_r.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;

	}

	/**
	 * @param minutaPlannerId
	 * @param minutaCon
	 * @return
	 */
	public String crearDeposito(String minutaPlannerId, Short minutaCon) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			PlannerBucket plannerBucket = new PlannerBucket();
			plannerBucket.setName(String.format("Junta %03d", minutaCon));
			plannerBucket.setPlanId(minutaPlannerId);
			plannerBucket.setOrderHint(" !");
			PlannerBucket plannerBucket_r = graphClient.planner().buckets().post(plannerBucket);

			log.info("Correo tipo [BUCKET ][CREAR] id: ".concat(plannerBucket_r.getId()));
			result = plannerBucket_r.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;

	}

	/**
	 * @param proyectoGrupoId
	 * @param proyectoCanalId
	 * @param minutaPlannerId
	 * @return
	 */
	public String crearPestaña(String proyectoGrupoId, String proyectoCanalId, String minutaPlannerId,
			String proyectoIden) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			TeamsTab teamsTab = new TeamsTab();
			teamsTab.setDisplayName("Tareas - ".concat(proyectoIden));
			TeamsTabConfiguration configuration = new TeamsTabConfiguration();
			configuration.setEntityId(minutaPlannerId);
			configuration.setContentUrl(
					"https://tasks.teams.microsoft.com/teamsui/{tid}/Home/PlannerFrame?page=7&auth_pvr=OrgId&auth_upn={userPrincipalName}&groupId={groupId}&planRoute=/v1/plan/"
							+ minutaPlannerId
							+ "&subEntityId={subEntityId}&channelId={channelId}&entityId={entityId}&tid={tid}&userObjectId={userObjectId}&sessionId={sessionId}&theme={theme}&mkt={locale}&ringId={ringId}&PlannerRouteHint={tid}&tabVersion=20200228.1_s");
			configuration.setRemoveUrl(
					"https://tasks.teams.microsoft.com/teamsui/{tid}/Home/PlannerFrame?page=13&auth_pvr=OrgId&auth_upn={userPrincipalName}&groupId={groupId}&planRoute=/v1/plan/"
							+ minutaPlannerId
							+ "&subEntityId={subEntityId}&channelId={channelId}&entityId={entityId}&tid={tid}&userObjectId={userObjectId}&sessionId={sessionId}&theme={theme}&mkt={locale}&ringId={ringId}&PlannerRouteHint={tid}&tabVersion=20200228.1_s");
			configuration.setWebsiteUrl("https://planner.cloud.microsoft/webui/v1/plan/3LPtN12hDUO4r0Cm0wuki2UAB9Ic");
			teamsTab.setConfiguration(configuration);
			HashMap<String, Object> additionalData = new HashMap<String, Object>();
			additionalData.put("teamsApp@odata.bind",
					"https://graph.microsoft.com/v1.0/appCatalogs/teamsApps/com.microsoft.teamspace.tab.planner");
			teamsTab.setAdditionalData(additionalData);
			TeamsTab teamsTab_r = graphClient.teams().byTeamId(proyectoGrupoId).channels().byChannelId(proyectoCanalId)
					.tabs().post(teamsTab);

			log.info("Correo tipo [PESTAÑA][CREAR] id: ".concat(teamsTab_r.getId()));
			result = teamsTab_r.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;
	}

	/**
	 * @param proyectoGrupoId
	 * @param proyectoCanalId
	 * @param minutaPlannerId
	 * @return
	 */
	public String crearPestañaLin(String proyectoTeamId, String proyectoCanalId, String proyectoShareUrl,
			String proyectoIden) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			TeamsTab teamsTab = new TeamsTab();
			teamsTab.setDisplayName("SharePoint - ".concat(proyectoIden));
			TeamsTabConfiguration configuration = new TeamsTabConfiguration();
			configuration.setContentUrl(proyectoShareUrl);
			configuration.setWebsiteUrl(proyectoShareUrl);
			teamsTab.setConfiguration(configuration);
			HashMap<String, Object> additionalData = new HashMap<String, Object>();
			additionalData.put("teamsApp@odata.bind",
					"https://graph.microsoft.com/v1.0/appCatalogs/teamsApps/com.microsoft.teamspace.tab.web");
			teamsTab.setAdditionalData(additionalData);
			TeamsTab teamsTab_r = graphClient.teams().byTeamId(proyectoTeamId).channels().byChannelId(proyectoCanalId)
					.tabs().post(teamsTab);

			log.info("Correo tipo [PESTAÑA][CREAR] id: ".concat(teamsTab_r.getId()));
			result = teamsTab_r.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;
	}

	/**
	 * @param minutaPlannerId
	 * @param minutaDepositId
	 * @param titulo
	 * @param ini
	 * @param fin
	 * @param responsables
	 * @return
	 */
	public String crearTarea(String minutaPlannerId, String minutaDepositId, String titulo, Date ini, Date fin,
			List<String> responsables) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			PlannerTask plannerTask = new PlannerTask();
			plannerTask.setPlanId(minutaPlannerId);
			plannerTask.setBucketId(minutaDepositId);
			plannerTask.setTitle(titulo);
			plannerTask.setStartDateTime(ini.toInstant().atOffset(ZoneOffset.UTC));
			plannerTask.setDueDateTime(fin.toInstant().atOffset(ZoneOffset.UTC));
//			HashMap<String, Object> additionalData = new HashMap<String, Object>();
//
//			for (String userId : responsables) {
//
//				try {
//					User user_r = graphClient.users().byUserId(userId).get();
//
//					JsonObject obj = new JsonObject();
//					obj.addProperty("@odata.type", "#microsoft.graph.plannerAssignment");
//					obj.addProperty("orderHint", " !");
//
////					Map<String, Object> userAssignmentProperties = new HashMap<>();
////					userAssignmentProperties.put("@odata.type", "#microsoft.graph.plannerAssignment");
////					userAssignmentProperties.put("orderHint", " !");
//
//					additionalData.put(user_r.getId(), obj);
//				} catch (Exception e) {
//					log.error("Correo tipo [ TAREA ][ERROR] Usuario no esta en el AD: ".concat(userId));
//				}
//
//			}
//
//			if (!additionalData.isEmpty()) {
//				PlannerAssignments assignments = new PlannerAssignments();
//				assignments.setAdditionalData(additionalData);
//				plannerTask.setAssignments(assignments);
//			}

			PlannerTask plannerTask_r = graphClient.planner().tasks().post(plannerTask);

			log.info("Correo tipo [ TAREA ][CREAR] id: ".concat(plannerTask_r.getId()));
			result = plannerTask_r.getId();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;

	}

	/**
	 * @param proyectoGrupoId
	 */
	public String infoApps(String proyectoGrupoId) {
		String result = null;

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			TeamsAppInstallationCollectionResponse teamsAppInstallationCollectionResponse = graphClient.teams()
					.byTeamId(proyectoGrupoId).installedApps().get(requestConfiguration -> {
						requestConfiguration.queryParameters.expand = new String[] { "teamsAppDefinition" };
					});

			for (TeamsAppInstallation app : teamsAppInstallationCollectionResponse.getValue()) {
				log.info("-----------------");
				log.info(app.getId());
				log.info(app.getOdataType());

				TeamsAppDefinition teamapp = app.getTeamsAppDefinition();

				if (teamapp != null) {
					if (teamapp.getDisplayName() != null)
						log.info(teamapp.getDisplayName());
					if (teamapp.getId() != null)
						log.info(teamapp.getId());
					if (teamapp.getTeamsAppId() != null)
						log.info(teamapp.getTeamsAppId());
					if (teamapp.getOdataType() != null)
						log.info(teamapp.getOdataType());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;

	}

	/**
	 * @return
	 */
	public Map<String, String> obtenerIds() {

		Map<String, String> result = new HashMap<String, String>();

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			MessageCollectionResponse mcres = graphClient.users()
					.byUserId(GestionProyectoConfig.CONFIG_AD_CONTEXT_SECURITY_PRI).messages()
					.get(requestConfiguration -> {
						requestConfiguration.queryParameters.select = new String[] { "sender", "subject", "body" };
					});

			for (Message message : mcres.getValue()) {

				if (message.getSubject().contains("RE: SOLICITUD ALTA DE ID DE PROYECTO")) {
					Integer index = message.getBody().getContent().indexOf("ID temporal:</b> ");
					if (index > 0) {
						String uuid = null;
						String idPo = null;
						uuid = message.getBody().getContent().substring(index + 17, index + 53);
						index = message.getBody().getContent().indexOf("ID SAP");
						index = message.getBody().getContent().indexOf("color:red", index);
						index = message.getBody().getContent().indexOf(">", index);
						idPo = message.getBody().getContent().substring(index + 1, index + 101);
						idPo = idPo.substring(0, idPo.indexOf("<"));
						idPo = idPo.trim();
						log.info("Correo tipo [CONSULT][OBTEN] id: [".concat(uuid + "][" + idPo + "]"));
						result.put(uuid, idPo);
					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}

		return result;
	}

	public void testParti() {

		try {

			String clientId = GestionProyectoConfig.CONFIG_GRAPH_CLIEID;
			String tenantId = GestionProyectoConfig.CONFIG_GRAPH_TENAID;
			String clientSecret = GestionProyectoConfig.CONFIG_GRAPH_CLIESE;
			String[] scopes = new String[] { GestionProyectoConfig.CONFIG_GRAPH_SCOPES };

			final ClientSecretCredential credential = new ClientSecretCredentialBuilder().clientId(clientId)
					.tenantId(tenantId).clientSecret(clientSecret).build();

			final GraphServiceClient graphClient = new GraphServiceClient(credential, scopes);

			MessageCollectionResponse mcres = graphClient.users()
					.byUserId(GestionProyectoConfig.CONFIG_AD_CONTEXT_SECURITY_PRI).messages()
					.get(requestConfiguration -> {
						requestConfiguration.queryParameters.select = new String[] { "sender", "subject", "body" };
					});

			for (Message message : mcres.getValue()) {

				if (message.getSubject().contains("RE: SOLICITUD ALTA DE ID DE PROYECTO")) {
					Integer index = message.getBody().getContent().indexOf("ID temporal:</b> ");
					if (index > 0) {
						String uuid = message.getBody().getContent().substring(index + 17, index + 53);
						System.out.println("[" + uuid + "]");
						index = message.getBody().getContent().indexOf("ID SAP");
						index = message.getBody().getContent().indexOf("color:red", index);
						index = message.getBody().getContent().indexOf(">", index);
						uuid = message.getBody().getContent().substring(index + 1, index + 101);
						uuid = uuid.substring(0, uuid.indexOf("<"));
						uuid = uuid.trim();
						System.out.println("[" + uuid + "]");
					}
				}

			}

//
//			String string = UUID.randomUUID().toString();
//			System.out.println(string);
//
//			Team team = new Team();
//			team.setId(string);
//			team.setDisplayName(string);
//			team.setDescription("My sample team’s description");
//			team.setFirstChannelName("General");
//			LinkedList<ConversationMember> members = new LinkedList<ConversationMember>();
//			AadUserConversationMember conversationMember = new AadUserConversationMember();
//			conversationMember.setOdataType("#microsoft.graph.aadUserConversationMember");
//			LinkedList<String> roles = new LinkedList<String>();
//			roles.add("owner");
//			conversationMember.setRoles(roles);
//			HashMap<String, Object> additionalData = new HashMap<String, Object>();
//			User user = graphClient.users().byUserId("ucastro@sictel.com").get();
//			additionalData.put("user@odata.bind", "https://graph.microsoft.com/v1.0/users('" + user.getId() + "')");
//			conversationMember.setAdditionalData(additionalData);
//			members.add(conversationMember);
//			team.setMembers(members);
//			HashMap<String, Object> additionalData1 = new HashMap<String, Object>();
//			additionalData1.put("template@odata.bind", "https://graph.microsoft.com/v1.0/teamsTemplates('standard')");
//			team.setAdditionalData(additionalData1);
//			graphClient.teams().post(team);

//			String string = "78395c3d-2fa3-4ff1-be62-2062f60b0134";
//			List<String> correos = new ArrayList<String>();
//
//			correos.add("ucastro@sictel.com");
//			correos.add("uriel_castro_arriaga@hotmail.com");
//			correos.add("reservas@sictel.com");
//			correos.add("dmontanof@sictel.com");
//			correos.add("jmorales@sictel.com");
//			correos.add("csegovia@sictel.com");
//
//			String s = crearGrupo365(correos, "BBB004" , "Prueba 004");
//			String s = "e0a2705a-6f96-4fee-89f0-7b64658eac9e";
//			crearTeam(s);
//			crearCanal(s, "BBB004");

//			crearPestañaLin("30047138-e63d-4311-8507-9236c6eb6ef0", "19:a397cb2164174909b07028c27d67a602@thread.tacv2",
//					"https://sictelti.sharepoint.com/sites/BBB011PruebaCanalpestaa", "BBB011");

//			crearTeam("reservas@sictel.com", "BBB005 | Prueba 005");

//			addParticis(string, correos);

//			crearCanal("bb5b2c4f-90ab-47d3-8f62-88a70491b155", "AAA007_02");
//			crearPlan("bb5b2c4f-90ab-47d3-8f62-88a70491b155", "AAA007_02");
//			crearDeposito("Lk1qlLkxz0GJf46J9J9wUGUABBH8", Integer.valueOf(3).shortValue());
//			crearTarea("Lk1qlLkxz0GJf46J9J9wUGUABBH8","gd4VA59ObUGDITFUByt2jmUAK0UB","test", new Date(), new Date(),null);
//			crearPestaña("bb5b2c4f-90ab-47d3-8f62-88a70491b155", "19:a5e6b532ee0a4a86babb10a0b22c2949@thread.tacv2", "Lk1qlLkxz0GJf46J9J9wUGUABBH8", "007");

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
		}
	}

}
