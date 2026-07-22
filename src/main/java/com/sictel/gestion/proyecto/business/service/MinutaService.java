/**
 * 
 */
package com.sictel.gestion.proyecto.business.service;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import com.sictel.gestion.proyecto.business.dto.CorreoAttach;
import com.sictel.gestion.proyecto.business.dto.MinutaResumen;
import com.sictel.gestion.proyecto.business.dto.MinutaResumenAc;
import com.sictel.gestion.proyecto.business.dto.MinutaResumenActivi;
import com.sictel.gestion.proyecto.business.dto.MinutaResumenEmpl;
import com.sictel.gestion.proyecto.business.dto.MinutaResumenPunt;
import com.sictel.gestion.proyecto.business.entitie.Acuerdo;
import com.sictel.gestion.proyecto.business.entitie.Agenda;
import com.sictel.gestion.proyecto.business.entitie.Asistente;
import com.sictel.gestion.proyecto.business.entitie.Compromiso;
import com.sictel.gestion.proyecto.business.entitie.Correo;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Junta;
import com.sictel.gestion.proyecto.business.entitie.Minuta;
import com.sictel.gestion.proyecto.business.entitie.MinutaActivi;
import com.sictel.gestion.proyecto.business.entitie.Participante;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.enu.CorreoTipo;
import com.sictel.gestion.proyecto.business.repository.AcuerdoRepository;
import com.sictel.gestion.proyecto.business.repository.AgendaRepository;
import com.sictel.gestion.proyecto.business.repository.AsistenteRepository;
import com.sictel.gestion.proyecto.business.repository.CompromisoRepository;
import com.sictel.gestion.proyecto.business.repository.CorreoRepository;
import com.sictel.gestion.proyecto.business.repository.EmpleadoRepository;
import com.sictel.gestion.proyecto.business.repository.JuntaRepository;
import com.sictel.gestion.proyecto.business.repository.MinutaActiviRepository;
import com.sictel.gestion.proyecto.business.repository.MinutaRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoHistoRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoRepository;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.pdf.JRPdfExporter;
import net.sf.jasperreports.pdf.SimplePdfExporterConfiguration;
import net.sf.jasperreports.pdf.type.PdfVersionEnum;

/**
 * 
 */
@Service
public class MinutaService {

	@Autowired
	EmpleadoRepository empleadoRepository;

	@Autowired
	ProyectoRepository proyectoRepository;

	@Autowired
	CorreoService correoService;

	@Autowired
	MinutaRepository minutaRepository;

	@Autowired
	JuntaRepository juntaRepository;

	@Autowired
	CompromisoRepository compromisoRepository;

	@Autowired
	AcuerdoRepository acuerdoRepository;

	@Autowired
	AsistenteRepository asistenteRepository;

	@Autowired
	MinutaActiviRepository minutaActiviRepository;

	@Autowired
	AgendaRepository agendaRepository;

	@Autowired
	CorreoRepository correoRepository;

	@Autowired
	ProyectoHistoRepository proyectoHistoRepository;

	@Autowired
	ResourceLoader resourceLoader;

	SimpleDateFormat sdfAñoMesDia = new SimpleDateFormat("yyyyMMdd000000000");
	SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdfTime = new SimpleDateFormat("HH:mm");

	/**
	 * @param minuta
	 * @param asistentes
	 * @param minutaActivis
	 * @param agendas
	 * @param compromisos
	 * @param acuerdos
	 * @param proyecto
	 * @return
	 */
	public Minuta guardar(Minuta minuta, List<Asistente> asistentes, List<MinutaActivi> minutaActivis,
			List<Agenda> agendas, List<Compromiso> compromisos, List<Acuerdo> acuerdos, Proyecto proyecto) {
		String temp = null;

		if (proyecto.getProyectoTeamId() != null && proyecto.getProyectoPlannerId() == null) {
			temp = correoService.crearPlan(proyecto.getProyectoTeamId(), proyecto.getProyectoIden());
			proyecto.setProyectoPlannerId(temp);
		}

		if (proyecto.getProyectoPlannerId() != null && minuta.getMinutaDepositId() == null) {
			temp = correoService.crearDeposito(proyecto.getProyectoPlannerId(), minuta.getMinutaCon());
			minuta.setMinutaDepositId(temp);
		}

		minuta.setMinutaAct(true);

		minutaRepository.save(minuta);

		Junta junta = juntaRepository.findById(minuta.getJuntaId()).get();
		junta.setMinutaId(minuta.getMinutaId());
		juntaRepository.save(junta);

		for (Compromiso compromiso : compromisos) {
			if (proyecto.getProyectoPlannerId() != null && minuta.getMinutaDepositId() != null) {
				List<String> correos = new ArrayList<String>();

				for (String empleadoId : compromiso.getCompromisoResp().split("\\|")) {
					Optional<Empleado> empleadoOpc = empleadoRepository.findById(empleadoId);
					if (empleadoOpc.isPresent())
						correos.add(empleadoOpc.get().getEmpleadoEmail());
				}

				temp = correoService.crearTarea(proyecto.getProyectoPlannerId(), minuta.getMinutaDepositId(),
						compromiso.getCompromisoText(), compromiso.getCompromisoIni(), compromiso.getCompromisoFin(),
						correos);
				compromiso.setCompromisoTaskId(temp);
				compromiso.setMinutaId(minuta.getMinutaId());
				compromisoRepository.save(compromiso);
			}
		}

		for (Acuerdo acuerdo : acuerdos) {
			acuerdo.setMinutaId(minuta.getMinutaId());
			acuerdoRepository.save(acuerdo);
		}

		for (Asistente asistente : asistentes) {
			asistente.getAsistenteId().setMinutaId(minuta.getMinutaId());
			asistenteRepository.save(asistente);
		}

		for (MinutaActivi minutaActivi : minutaActivis) {
			minutaActivi.setMinutaId(minuta.getMinutaId());
			minutaActiviRepository.save(minutaActivi);
		}

		for (Agenda agenda : agendas) {
			agenda.setMinutaId(minuta.getMinutaId());
			agendaRepository.save(agenda);
		}

		if (proyecto.getProyectoPlannerId() != null && proyecto.getProyectoCanalId() != null
				&& proyecto.getProyectoTapId() == null) {
			temp = correoService.crearPestaña(proyecto.getProyectoTeamId(), proyecto.getProyectoCanalId(),
					proyecto.getProyectoPlannerId(), proyecto.getProyectoIden());
			proyecto.setProyectoTapId(temp);
			proyectoRepository.save(proyecto);
		}

		return minuta;
	}

	/**
	 * @param proyecto
	 */
	public void validarTeam(Proyecto proyecto) {
//		if (proyecto.getProyectoGrupoId() != null && proyecto.getProyectoTeamId() == null) {
//			String temp = correoService.crearTeam(null, null);
//			proyecto.setProyectoTeamId(temp);
//			proyectoRepository.save(proyecto);
//		}
	}

	/**
	 * @param proyecto
	 */
	public void validarCanal(Proyecto proyecto) {
		if (proyecto.getProyectoTeamId() != null && proyecto.getProyectoCanalId() == null) {
			String temp = correoService.crearCanal(proyecto.getProyectoTeamId(), proyecto.getProyectoIden());
			proyecto.setProyectoCanalId(temp);
			proyectoRepository.save(proyecto);
		}
	}

	/**
	 * @param proyecto
	 */
	public void validarPlanner(Proyecto proyecto) {
		if (proyecto.getProyectoGrupoId() != null && proyecto.getProyectoPlannerId() == null) {
			String temp = correoService.crearPlan(proyecto.getProyectoTeamId(), proyecto.getProyectoIden());
			proyecto.setProyectoPlannerId(temp);
			proyectoRepository.save(proyecto);
		}
	}

	/**
	 * @param minuta
	 */
	public void correoAltaMinuta(Minuta minuta) {
		List<CorreoAttach> files = new ArrayList<CorreoAttach>();
		List<String> to = new ArrayList<String>();
		List<String> cc = new ArrayList<String>();
		List<String> cco = new ArrayList<String>();
		Correo correo = correoRepository.findById(CorreoTipo.CORREO_MINU_ALTA.toString()).get();
		CorreoAttach correoAttach = new CorreoAttach();

		Proyecto proyecto = proyectoRepository.findById(minuta.getProyectoId()).get();
		proyecto.setProyectoHistoUltimo(proyectoHistoRepository.contratoUltimo(minuta.getProyectoId()));

		byte[] body = generarMinutaResumenPDF(minuta);
		correoAttach.setBytes(body);
		correoAttach.setName(minuta.getProyectoId().toString().concat(minuta.getMinutaId().toString()).concat(".pdf"));
		correoAttach.setType(MediaType.APPLICATION_PDF_VALUE);

		files.add(correoAttach);
		to.add(proyecto.getEmpleado().getEmpleadoEmail());

		for (Participante participante : proyecto.getProyectoHistoUltimo().getParticipantes()) {
			cc.add(participante.getEmpleado().getEmpleadoEmail());
		}

		String url = GestionProyectoConfig.CONFIG_HTTP_GET + "junta/resume/" + minuta.getJuntaId().toString();

		correo.setCorreoAsunto(String.format(correo.getCorreoAsunto(), minuta.getMinutaCon(),
				proyecto.getProyectoIden().concat(" | ").concat(proyecto.getProyectoNomb())));
		correo.setCorreoTexto(String.format(correo.getCorreoTexto(),
				proyecto.getProyectoIden().concat(" | ").concat(proyecto.getProyectoNomb()),
				String.format("%03d", minuta.getMinutaCon()), sdfDate.format(minuta.getMinutaFecha()),
				sdfTime.format(minuta.getMinutaIni()), sdfTime.format(minuta.getMinutaFin()), minuta.getMinutaObj(),
				url));

		correoService.enviarCorreo(correo, to, cc, cco, files);

	}

	/**
	 * @param minuta
	 * @return
	 */
	public byte[] generarMinutaResumenPDF(Minuta minuta) {
		List<MinutaResumenActivi> actividades = new ArrayList<MinutaResumenActivi>();
		List<MinutaResumenEmpl> empleados = new ArrayList<MinutaResumenEmpl>();
		List<MinutaResumenPunt> puntos = new ArrayList<MinutaResumenPunt>();
		List<MinutaResumenAc> acs = new ArrayList<MinutaResumenAc>();
		List<MinutaResumen> data = new ArrayList<MinutaResumen>();
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		SimpleDateFormat sdf = GestionProyectoConfig.CONFIG_FORMAT_DATE_IN;
		Resource resource = null;
		JRPdfExporter exporter = new JRPdfExporter();
		List<JasperPrint> jasperPrintList = new ArrayList<JasperPrint>();
		Map<String, Object> parametersRes = new HashMap<String, Object>();
		String qrCodeText = "";
		JasperReport jr;
		JasperPrint jp;

		try {

			qrCodeText = GestionProyectoConfig.CONFIG_HTTP_GET + "junta/resume/" + minuta.getJuntaId().toString();
			resource = resourceLoader.getResource("classpath:resources/report/logo_sictel_gs.svg");
			Junta junta = juntaRepository.findById(minuta.getJuntaId()).get();

			MinutaResumen minutaResumen = new MinutaResumen();

			minutaResumen.setImgLo(resource.getInputStream());
			if (junta.getJuntaFecha() != null)
				minutaResumen.setJuntaFecha(sdf.format(junta.getJuntaFecha()));
			if (minuta.getMinutaCreaLong() != null)
				minutaResumen.setMinutaFecha(sdfDate.format(
						GestionProyectoConfig.CONFIG_FORMAT_DATE_LO.parse(minuta.getMinutaCreaLong().toString())));
			if (minuta.getMinutaFin() != null)
				minutaResumen.setMinutaFin(sdfTime.format(minuta.getMinutaFin()));
			if (minuta.getMinutaIni() != null)
				minutaResumen.setMinutaIni(sdfTime.format(minuta.getMinutaIni()));
			minutaResumen.setMinutaObj(minuta.getMinutaObj());
			minutaResumen.setMinutaObs(minuta.getMinutaObs());
			minutaResumen.setMinutaUrl(qrCodeText);

			for (MinutaActivi minutaActivi : minutaActiviRepository.actividades(minuta.getMinutaId(), true)) {
				MinutaResumenActivi elem = new MinutaResumenActivi();

				elem.setActividadText(minutaActivi.getActividadText());
				elem.setActividadOrd(minutaActivi.getActividadOrd().toString());

				actividades.add(elem);
			}
			minutaResumen.setActividades(new JRBeanCollectionDataSource(actividades, false));

			for (Agenda agenda : agendaRepository.actividades(minuta.getMinutaId(), true)) {
				MinutaResumenPunt elem = new MinutaResumenPunt();

				elem.setActividadText(agenda.getActividadText());
				elem.setActividadOrd(agenda.getActividadOrd().toString());

				puntos.add(elem);
			}
			minutaResumen.setPuntos(new JRBeanCollectionDataSource(puntos, false));

			for (Asistente asistente : asistenteRepository.asistentes(minuta.getMinutaId(), true)) {
				MinutaResumenEmpl elem = new MinutaResumenEmpl();

				elem.setEmpleadoNomCompl(asistente.getEmpleado().getEmpleadoNomCompl());
				elem.setParticipanteCargo(asistente.getAsistenteCargo());

				empleados.add(elem);
			}
			minutaResumen.setEmpleados(new JRBeanCollectionDataSource(empleados, false));

			for (Acuerdo acuerdo : acuerdoRepository.acuerdos(minuta.getMinutaId(), true)) {
				MinutaResumenAc elem = new MinutaResumenAc();

				elem.setActividad("X");
				elem.setAcTxt(acuerdo.getAcuerdoText());
				elem.setCompromiso("");
				elem.setFecha("");
				elem.setNo(acuerdo.getAcuerdoOrd().toString());
				elem.setResponsable("");

				acs.add(elem);
			}
			for (Compromiso compromiso : compromisoRepository.compromisos(minuta.getMinutaId(), true)) {
				MinutaResumenAc elem = new MinutaResumenAc();
				StringBuilder responsables = new StringBuilder();

				for (String empleadoId : compromiso.getCompromisoResp().split("\\|")) {
					Optional<Empleado> empleadoOpc = empleadoRepository.findById(empleadoId);
					if (empleadoOpc.isPresent()) {
						responsables.append(empleadoOpc.get().getEmpleadoNomCompl()).append(", ");
					}
				}
				if (responsables.length() >= 2)
					responsables.delete(responsables.length() - 2, responsables.length());

				elem.setActividad("");
				elem.setAcTxt(compromiso.getCompromisoText());
				elem.setCompromiso("X");
				elem.setFecha(sdfDate.format(compromiso.getCompromisoFin()));
				elem.setNo(compromiso.getCompromisoOrd().toString());
				elem.setResponsable(responsables.toString());

				acs.add(elem);
			}
			minutaResumen.setAcs(new JRBeanCollectionDataSource(acs, false));

			data.add(minutaResumen);

			resource = resourceLoader.getResource("classpath:resources/report/minuta_resu_.jasper");
			jr = (JasperReport) JRLoader.loadObject(resource.getInputStream());
			jp = JasperFillManager.fillReport(jr, parametersRes, new JRBeanCollectionDataSource(data, false));
			jasperPrintList.add(jp);

			baos = new ByteArrayOutputStream();
			exporter.setExporterInput(SimpleExporterInput.getInstance(jasperPrintList));
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(baos));
			SimplePdfExporterConfiguration configuration = new SimplePdfExporterConfiguration();
			configuration.setPdfVersion(PdfVersionEnum.VERSION_1_2);
			exporter.setConfiguration(configuration);
			exporter.exportReport();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return baos.toByteArray();
	}

	/**
	 * @param minutaId
	 * @return
	 */
	public Minuta minuta(Long minutaId) {
		Minuta dato = null;
		Optional<Minuta> datoOptional = minutaRepository.findById(minutaId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		return dato;
	}

	/**
	 * @param minutaId
	 * @return
	 */
	public String nombreArch(Long minutaId) {
		Minuta minuta =minutaRepository.findById(minutaId).get();
		StringBuilder sb = new StringBuilder();

		sb.append(minuta.getProyecto().getProyectoIden()).append("_");
		sb.append(minuta.getMinutaNomb().replaceAll("[^a-zA-Z0-9]", ""));
		sb.append("_Minuta.pdf");

		return sb.toString();
	}

}