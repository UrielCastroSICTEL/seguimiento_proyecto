/**
 * 
 */
package com.sictel.gestion.proyecto.business.service;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.sictel.gestion.proyecto.business.dto.CorreoAttach;
import com.sictel.gestion.proyecto.business.dto.JuntaOrdenDia;
import com.sictel.gestion.proyecto.business.dto.JuntaOrdenDiaActivi;
import com.sictel.gestion.proyecto.business.entitie.Correo;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Flujo;
import com.sictel.gestion.proyecto.business.entitie.Junta;
import com.sictel.gestion.proyecto.business.entitie.JuntaActivi;
import com.sictel.gestion.proyecto.business.entitie.Minuta;
import com.sictel.gestion.proyecto.business.entitie.Participante;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.entitie.ProyectoHisto;
import com.sictel.gestion.proyecto.business.enu.CorreoTipo;
import com.sictel.gestion.proyecto.business.enu.JuntaStatus;
import com.sictel.gestion.proyecto.business.repository.CorreoRepository;
import com.sictel.gestion.proyecto.business.repository.JuntaActiviRepository;
import com.sictel.gestion.proyecto.business.repository.JuntaRepository;
import com.sictel.gestion.proyecto.business.repository.MinutaRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoHistoRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoRepository;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.type.ImageTypeEnum;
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
public class JuntaService {

	@Autowired
	ProyectoHistoRepository proyectoHistoRepository;

	@Autowired
	ProyectoRepository proyectoRepository;

	@Autowired
	CatalogoService catalogoService;

	@Autowired
	CorreoRepository correoRepository;

	@Autowired
	CorreoService correoService;

	@Autowired
	JuntaRepository juntaRepository;

	@Autowired
	JuntaActiviRepository juntaActiviRepository;

	@Autowired
	MinutaRepository minutaRepository;

	@Autowired
	ResourceLoader resourceLoader;

	SimpleDateFormat sdfAñoMesDia = new SimpleDateFormat("yyyyMMdd000000000");
	SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdfTime = new SimpleDateFormat("HH:mm");

	/**
	 * @param junta
	 * @param proyectoHisto
	 * @return
	 */
	public Junta juntaGuardar(Junta junta, ProyectoHisto proyectoHisto) {
		List<JuntaActivi> juntaActivis = junta.getJuntaActivis();
		Map<Long, JuntaActivi> actiMap = new HashMap<Long, JuntaActivi>();
		Proyecto proyecto = proyectoRepository.findById(proyectoHisto.getProyectoId()).get();
		List<String> emails = new ArrayList<String>();
		List<JuntaActivi> juntaActs = juntaActiviRepository.actividades(junta.getJuntaId(), true);
		String juntaMeetingId = null;

		for (JuntaActivi juntaActivi : juntaActs) {
			juntaActivi.setActividadAct(false);
			actiMap.put(juntaActivi.getActividadId(), juntaActivi);
		}

		for (JuntaActivi juntaActivi : juntaActivis) {
			if (juntaActivi.getActividadId() != null)
				actiMap.put(juntaActivi.getActividadId(), juntaActivi);
		}

		emails.add(proyecto.getEmpleado().getEmpleadoEmail());
		for (Participante participante : proyectoHisto.getParticipantes()) {
			emails.add(participante.getEmpleado().getEmpleadoEmail());
		}

		if (junta.getJuntaMeetingId() == null)
			juntaMeetingId = correoAltaJunta(junta, emails, proyecto);
		else
			juntaMeetingId = correoEditJunta(junta, emails, proyecto);
		junta.setJuntaActivis(null);

		if (juntaMeetingId != null) {
			junta.setJuntaMeetingId(juntaMeetingId);
			juntaRepository.save(junta);

			for (JuntaActivi juntaActivi : juntaActivis) {
				juntaActivi.setJuntaId(junta.getJuntaId());
				juntaActiviRepository.save(juntaActivi);
			}
			juntaActs = new ArrayList<JuntaActivi>(actiMap.values());
			for (JuntaActivi juntaActivi : juntaActs) {
				if (juntaActivi.getActividadAct() == false)
					juntaActiviRepository.save(juntaActivi);
			}
		}

		return junta;
	}

	/**
	 * @param junta
	 * @param emails
	 * @param proyecto
	 */
	public String correoAltaJunta(Junta junta, List<String> emails, Proyecto proyecto) {
		Correo correo = correoRepository.findById(CorreoTipo.CORREO_JUNT_ALTA.toString()).get();
		StringBuffer sb = new StringBuffer();

		String ini = sdfDate.format(junta.getJuntaFecha()).concat("T").concat(sdfTime.format(junta.getJuntaIni()));
		String fin = sdfDate.format(junta.getJuntaFecha()).concat("T").concat(sdfTime.format(junta.getJuntaFin()));

		Empleado empleado = catalogoService.empleado(junta.getJuntaCrea());

		sb.append("<p>").append(junta.getJuntaObje()).append("</p><ol>");
		for (JuntaActivi juntaActivi : junta.getJuntaActivis()) {
			sb.append("<li>").append(juntaActivi.getActividadText()).append("</li>");
		}
		sb.append("</ol>");

		correo.setCorreoAsunto(String.format(correo.getCorreoAsunto(), junta.getJuntaNomb()));
		correo.setCorreoTexto(String.format(correo.getCorreoTexto(), proyecto.getProyectoNomb(), junta.getJuntaNomb(),
				empleado.getEmpleadoNomCompl(), sb.toString()));

		String juntaMeetingId = correoService.enviarJunta(correo, emails, ini, fin);

		return juntaMeetingId;
	}

	/**
	 * @param junta
	 * @param emails
	 * @param proyecto
	 * @return
	 */
	private String correoEditJunta(Junta junta, List<String> emails, Proyecto proyecto) {
		Correo correo = correoRepository.findById(CorreoTipo.CORREO_JUNT_ALTA.toString()).get();

		StringBuffer sb = new StringBuffer();
		Empleado empleado = catalogoService.empleado(junta.getJuntaCrea());

		sb.append("<p>").append(junta.getJuntaObje()).append("</p><ol>");
		for (JuntaActivi juntaActivi : junta.getJuntaActivis()) {
			sb.append("<li>").append(juntaActivi.getActividadText()).append("</li>");
		}
		sb.append("</ol>");

		correo.setCorreoAsunto(String.format(correo.getCorreoAsunto(), junta.getJuntaNomb()));
		correo.setCorreoTexto(String.format(correo.getCorreoTexto(), proyecto.getProyectoNomb(), junta.getJuntaNomb(),
				empleado.getEmpleadoNomCompl(), sb.toString()));

		String ini = sdfDate.format(junta.getJuntaFecha()).concat("T").concat(sdfTime.format(junta.getJuntaIni()));
		String fin = sdfDate.format(junta.getJuntaFecha()).concat("T").concat(sdfTime.format(junta.getJuntaFin()));

		correoService.editarEvento(correo, ini, fin, junta.getJuntaMeetingId());
		return junta.getJuntaMeetingId();
	}

	public void testEditJunta() {
		Correo correo = correoRepository.findById(CorreoTipo.CORREO_JUNT_ALTA.toString()).get();
		String ini = "2025-06-26T12:00:00";
		String fin = "2025-06-26T13:00:00";
		String id = "AAMkADQwYTA2OWM4LWU2MjItNDQ5OS1hNzYxLTRlZWYwOWI1ZTRlZQBGAAAAAAA0bMBWc8oJRIsZIfx3c5_yBwAmR4FgsfXYRa7xzqaKGAWgAAAAAAENAAAmR4FgsfXYRa7xzqaKGAWgAABMZIHHAAA=";
		correoService.editarEvento(correo, ini, fin, id);
	}

	/**
	 * @param juntaId
	 * @return
	 */
	public Junta junta(Long juntaId) {
		Junta dato = null;
		Optional<Junta> datoOptional = juntaRepository.findById(juntaId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		return dato;
	}

	/**
	 * @param junta
	 * @return
	 */
	public byte[] generarJuntaResumenPDF(Junta junta) {
		List<JuntaOrdenDiaActivi> actividades = new ArrayList<JuntaOrdenDiaActivi>();
		List<JuntaOrdenDia> data = new ArrayList<JuntaOrdenDia>();
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		SimpleDateFormat sdf = GestionProyectoConfig.CONFIG_FORMAT_DATE_IN;
		Resource resource = null;
		JRPdfExporter exporter = new JRPdfExporter();
		List<JasperPrint> jasperPrintList = new ArrayList<JasperPrint>();
		Map<String, Object> parametersRes = new HashMap<String, Object>();
		JuntaOrdenDiaActivi elem = null;
		String qrCodeText = "";
		JasperReport jr;
		JasperPrint jp;
		int size = 250;

		try {

			qrCodeText = GestionProyectoConfig.CONFIG_HTTP_GET + "junta/resume/" + junta.getJuntaId().toString();

			QRCodeWriter qrCodeWriter = new QRCodeWriter();
			Map<EncodeHintType, Object> hintMap = new HashMap<EncodeHintType, Object>();
			hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
			hintMap.put(EncodeHintType.MARGIN, 2);
			hintMap.put(EncodeHintType.QR_VERSION, 6);
			BitMatrix byteMatrix = qrCodeWriter.encode(qrCodeText, BarcodeFormat.QR_CODE, size, size, hintMap);
			BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_RGB);
			image.createGraphics();
			Graphics2D graphics = (Graphics2D) image.getGraphics();
			graphics.setColor(Color.WHITE);
			graphics.fillRect(0, 0, size, size);
			graphics.setColor(Color.BLACK);
			for (int i = 0; i < size; i++) {
				for (int j = 0; j < size; j++) {
					if (byteMatrix.get(i, j)) {
						graphics.fillRect(i, j, 1, 1);
					}
				}
			}
			ImageIO.write(image, ImageTypeEnum.JPEG.getFileExtension(), baos);
			resource = resourceLoader.getResource("classpath:resources/report/logo_sictel_gs.svg");

			JuntaOrdenDia juntaOrdenDia = new JuntaOrdenDia();

			juntaOrdenDia.setActividades(null);
			juntaOrdenDia.setImgLo(resource.getInputStream());
			juntaOrdenDia.setImgQr(new ByteArrayInputStream(baos.toByteArray()));
			juntaOrdenDia.setJuntaCrea(junta.getEmpleado().getEmpleadoNomCompl());
			if (junta.getJuntaFecha() != null)
				juntaOrdenDia.setJuntaFecha(sdf.format(junta.getJuntaFecha()));
			if (junta.getJuntaIni() != null && junta.getJuntaFin() != null)
				juntaOrdenDia.setJuntaHorario(
						sdfTime.format(junta.getJuntaIni()) + " - " + sdfTime.format(junta.getJuntaFin()));
			juntaOrdenDia.setJuntaNomb(junta.getJuntaNomb());
			juntaOrdenDia.setProyectoFecha(
					sdf.format(GestionProyectoConfig.CONFIG_FORMAT_DATE_LO.parse(junta.getJuntaCreaLong().toString())));
			juntaOrdenDia.setProyectoNomb(junta.getProyecto().getProyectoNomb());
			juntaOrdenDia.setProyectoIden(junta.getProyecto().getProyectoIden());
			juntaOrdenDia.setProyectoResp(junta.getProyecto().getEmpleado().getEmpleadoNomCompl());
			juntaOrdenDia.setProyectoUrl(qrCodeText);
			juntaOrdenDia.setJuntaObje(junta.getJuntaObje());

			for (JuntaActivi juntaActivi : juntaActiviRepository.actividades(junta.getJuntaId(), true)) {
				elem = new JuntaOrdenDiaActivi();

				elem.setActividadText(juntaActivi.getActividadText());
				elem.setActividadOrd(juntaActivi.getActividadOrd().toString());

				actividades.add(elem);
			}

			juntaOrdenDia.setActividades(new JRBeanCollectionDataSource(actividades, false));

			data.add(juntaOrdenDia);

			resource = resourceLoader.getResource("classpath:resources/report/junta_orden_dia.jasper");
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
	 * @return
	 */
	public List<Junta> juntas(UUID uuid, Boolean activas) {
		List<Junta> juntas = null;

		if (activas)
			juntas = juntaRepository.juntasActi(uuid, true);
		else
			juntas = juntaRepository.juntasNoActi(uuid, true);

		return juntas;
	}

	/**
	 * @param uuid
	 * @return
	 */
	public List<Junta> juntas(UUID uuid) {
		List<Junta> juntas = juntaRepository.juntas(uuid, true);

		return juntas;
	}

	/**
	 * @param uuid
	 * @return
	 */
	public List<Junta> juntasActuales(UUID proyectoId) {
		Date fecha = new Date(new Date().getTime() - (86400L * 2000));
		Long juntaFechLong = Long.valueOf(sdfAñoMesDia.format(fecha));
		return juntaRepository.juntasActu(proyectoId, juntaFechLong, true);
	}

	/**
	 * @return
	 */
	public List<Junta> juntasActuales() {
		Date fecha = new Date(new Date().getTime() - (86400L * 2000));
		Long juntaFechLong = Long.valueOf(sdfAñoMesDia.format(fecha));
		return juntaRepository.juntasActu(juntaFechLong, true);
	}

	/**
	 * @param juntas
	 * @return
	 */
	public List<String> juntaNombs(List<Junta> juntas) {
		Map<String, String> strings = new HashMap<String, String>();

		for (Junta junta : juntas) {
			strings.put(junta.getJuntaNomb(), junta.getJuntaNomb());
		}

		return new ArrayList<String>(strings.values());
	}

	/**
	 * @param juntas
	 * @return
	 */
	public List<String> empleadoNomCompls(List<Junta> juntas) {
		Map<String, String> strings = new HashMap<String, String>();

		for (Junta junta : juntas) {
			strings.put(junta.getEmpleado().getEmpleadoNomCompl(), junta.getEmpleado().getEmpleadoNomCompl());
		}

		return new ArrayList<String>(strings.values());
	}

	/**
	 * @param junta
	 */
	public Junta juntaCancelar(Junta junta) {

		String juntaMeetingId = correoService.eliminarEvento(junta.getJuntaMeetingId());

		if (juntaMeetingId != null) {
			junta.setJuntaAct(false);
			junta.setJuntaStatus(JuntaStatus.ELIMINADO.toString());
			juntaRepository.save(junta);
		}

		return junta;
	}

	/**
	 * @param juntaStatus
	 * @param uuid
	 * @return
	 */
	public List<JuntaActivi> actividades(Long juntaId) {
		List<JuntaActivi> juntaActs = juntaActiviRepository.actividades(juntaId, true);
		return juntaActs;
	}

	/**
	 * @param junta
	 * @param minuta
	 * @param proyectoHisto
	 * @return
	 */
	public Junta juntaEvadirGuardar(Junta junta, Minuta minuta, ProyectoHisto proyectoHisto) {
		Proyecto proyecto = proyectoRepository.findById(proyectoHisto.getProyectoId()).get();
		List<String> emails = new ArrayList<String>();
		String temp = null;

		emails.add(proyecto.getEmpleado().getEmpleadoEmail());
		for (Participante participante : proyectoHisto.getParticipantes()) {
			emails.add(participante.getEmpleado().getEmpleadoEmail());
		}

		junta.setJuntaMeetingId(null);
		juntaRepository.save(junta);

		if (proyecto.getProyectoTeamId() != null && proyecto.getProyectoPlannerId() == null) {
			temp = correoService.crearPlan(proyecto.getProyectoTeamId(), proyecto.getProyectoIden());
			proyecto.setProyectoPlannerId(temp);
		}

		if (proyecto.getProyectoPlannerId() != null && minuta.getMinutaDepositId() == null) {
			temp = correoService.crearDeposito(proyecto.getProyectoPlannerId(), minuta.getMinutaCon());
			minuta.setMinutaDepositId(temp);
		}

		minuta.setJuntaId(junta.getJuntaId());
		minutaRepository.save(minuta);

		junta.setMinutaId(minuta.getMinutaId());
		juntaRepository.save(junta);

		if (proyecto.getProyectoPlannerId() != null && proyecto.getProyectoCanalId() != null
				&& proyecto.getProyectoTapId() == null) {
			temp = correoService.crearPestaña(proyecto.getProyectoTeamId(), proyecto.getProyectoCanalId(),
					proyecto.getProyectoPlannerId(), proyecto.getProyectoIden());
			proyecto.setProyectoTapId(temp);
		}
		proyectoRepository.save(proyecto);

		return junta;
	}

	/**
	 * @param junta
	 * @param flujo
	 */
	public void correoEvadirJunta(Junta junta, Flujo flujo) {
		List<CorreoAttach> files = new ArrayList<CorreoAttach>();
		List<String> to = new ArrayList<String>();
		List<String> cc = new ArrayList<String>();
		List<String> cco = new ArrayList<String>();
		Correo correo = correoRepository.findById(CorreoTipo.CORREO_JUNT_EVAD.toString()).get();

		Proyecto proyecto = proyectoRepository.findById(junta.getProyectoId()).get();
		proyecto.setProyectoHistoUltimo(proyectoHistoRepository.contratoUltimo(junta.getProyectoId()));

		for (Participante participante : proyecto.getProyectoHistoUltimo().getParticipantes()) {
			to.add(participante.getEmpleado().getEmpleadoEmail());
		}

		Empleado empleado = catalogoService.empleado(junta.getJuntaCrea());

		correo.setCorreoAsunto(String.format(correo.getCorreoAsunto(), flujo.getFlujoNomb()));
		correo.setCorreoTexto(String.format(correo.getCorreoTexto(),
				proyecto.getProyectoIden().concat(" | ").concat(proyecto.getProyectoNomb()), flujo.getFlujoNomb(),
				empleado.getEmpleadoNomCompl(), junta.getJuntaObje()));

		correoService.enviarCorreo(correo, to, cc, cco, files);

	}

	/**
	 * @param juntaId
	 * @return
	 */
	public String nombreArch(Long juntaId) {
		Junta junta = juntaRepository.findById(juntaId).get();
		StringBuilder sb = new StringBuilder();

		sb.append(junta.getProyecto().getProyectoIden()).append("_");
		sb.append(junta.getJuntaNomb().replaceAll("[^a-zA-Z0-9]", ""));
		sb.append("_OrdenDia.pdf");

		return sb.toString();
	}

}
