/**
 * 
 */
package com.sictel.gestion.proyecto.business.service;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import javax.imageio.ImageIO;

import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.sictel.gestion.proyecto.business.dto.CorreoAttach;
import com.sictel.gestion.proyecto.business.dto.ProyectoResumen;
import com.sictel.gestion.proyecto.business.dto.ProyectoResumenEmpl;
import com.sictel.gestion.proyecto.business.entitie.Alta;
import com.sictel.gestion.proyecto.business.entitie.AltaReg;
import com.sictel.gestion.proyecto.business.entitie.AltarRegId;
import com.sictel.gestion.proyecto.business.entitie.Correo;
import com.sictel.gestion.proyecto.business.entitie.Documento;
import com.sictel.gestion.proyecto.business.entitie.Flujo;
import com.sictel.gestion.proyecto.business.entitie.Junta;
import com.sictel.gestion.proyecto.business.entitie.JuntaActivi;
import com.sictel.gestion.proyecto.business.entitie.Participante;
import com.sictel.gestion.proyecto.business.entitie.ParticipanteId;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.entitie.ProyectoHisto;
import com.sictel.gestion.proyecto.business.enu.CorreoTipo;
import com.sictel.gestion.proyecto.business.enu.DocumentoTipo;
import com.sictel.gestion.proyecto.business.enu.JuntaStatus;
import com.sictel.gestion.proyecto.business.enu.ProyectoStatus;
import com.sictel.gestion.proyecto.business.repository.AltaRegRepository;
import com.sictel.gestion.proyecto.business.repository.AltaRepository;
import com.sictel.gestion.proyecto.business.repository.CorreoRepository;
import com.sictel.gestion.proyecto.business.repository.DocumentoRepository;
import com.sictel.gestion.proyecto.business.repository.EmpleadoRepository;
import com.sictel.gestion.proyecto.business.repository.FlujoRepository;
import com.sictel.gestion.proyecto.business.repository.JuntaActiviRepository;
import com.sictel.gestion.proyecto.business.repository.JuntaRepository;
import com.sictel.gestion.proyecto.business.repository.MinutaRepository;
import com.sictel.gestion.proyecto.business.repository.ParticipanteRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoHistoRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoRepository;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

import jakarta.transaction.Transactional;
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
public class ProyectoService {

	@Autowired
	ProyectoHistoRepository proyectoHistoRepository;

	@Autowired
	ProyectoRepository proyectoRepository;

	@Autowired
	ParticipanteRepository participanteRepository;

	@Autowired
	JuntaRepository juntaRepository;

	@Autowired
	JuntaActiviRepository juntaActiviRepository;

	@Autowired
	ResourceLoader resourceLoader;

	@Autowired
	CorreoRepository correoRepository;

	@Autowired
	EmpleadoRepository empleadoRepository;

	@Autowired
	MinutaRepository minutaRepository;

	@Autowired
	CorreoService correoService;

	@Autowired
	AltaRepository altaRepository;

	@Autowired
	AltaRegRepository altaRegRepository;

	@Autowired
	DocumentoRepository documentoRepository;
	
	@Autowired
	FlujoRepository flujoRepository;

	/**
	 * @param proyectoHisto
	 * @return
	 */
	public ProyectoHisto proyectoGuardar(ProyectoHisto proyectoHisto) {
		List<Participante> participantes = proyectoHisto.getParticipantes();
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHH");
		Proyecto proyecto = proyectoHisto.getProyecto();
		String temp = null;
		Boolean par = null;
		Documento documento = null;

		proyectoHisto.setParticipantes(null);
		proyectoHisto.setProyecto(null);
		proyectoHisto.setProyectoHistoAct(true);

		proyecto.setProyectoAct(true);

		if (proyecto.getProyectoGrupoId() == null) {
			String responsable = empleadoRepository.findById(proyecto.getProyectoResp()).get().getEmpleadoEmail();
			String name = String.format(GestionProyectoConfig.CONFIG_GRAPH_TEAM_SEP, proyecto.getProyectoIden(),
					proyecto.getProyectoNomb());
			temp = correoService.crearTeam(responsable, name);
			proyecto.setProyectoGrupoId(temp);
		}
		

		if (proyecto.getProyectoGrupoId() != null && proyecto.getProyectoTeamId() == null) {
			String name = String.format(GestionProyectoConfig.CONFIG_GRAPH_TEAM_SEP, proyecto.getProyectoIden(),
					proyecto.getProyectoNomb());
			temp = correoService.renombrarTeam(proyecto.getProyectoGrupoId(), name);
			proyecto.setProyectoTeamId(temp);
		}

		if (proyecto.getProyectoTeamId() != null && proyecto.getProyectoCanalId() == null) {
			temp = correoService.crearCanal(proyecto.getProyectoTeamId(), proyecto.getProyectoIden());
			proyecto.setProyectoCanalId(temp);
		}

		if (proyecto.getProyectoTeamId() != null && proyecto.getProyectoShareUrl() == null) {
			temp = correoService.urlShare(proyecto.getProyectoTeamId());
			proyecto.setProyectoShareUrl(temp);
		}

		if (proyecto.getProyectoCanalId() != null && proyecto.getProyectoShareUrl() != null) {
			correoService.crearPestañaLin(proyecto.getProyectoTeamId(), proyecto.getProyectoCanalId(),
					proyecto.getProyectoShareUrl(), proyecto.getProyectoIden());
		}

		if (proyecto.getProyectoGrupoId() != null && proyecto.getProyectoTeamId() != null) {
			List<String> emails = new ArrayList<String>();
			for (Participante participante : participantes) {
				emails.add(empleadoRepository.findById(participante.getParticipanteId().getEmpleadoId()).get()
						.getEmpleadoEmail());
			}
			par = correoService.addParticis(proyecto.getProyectoTeamId(), emails);
			proyecto.setProyectoMemAdd(par);
		}

		if (proyecto.getProyectoId() != null && proyectoHisto.getProyectoHistoId() != null) {
			proyectoHisto.setProyectoHistoId(null);
		} else {
			proyectoRepository.save(proyecto);
			documento = new Documento();
			documento.setDocumentoAct(true);
			documento.setDocumentoTipo(DocumentoTipo.SOW);
			documento.setProyectoId(proyecto.getProyectoId());
			documentoRepository.save(documento);
			
			Flujo flujo = flujoRepository.flujo(proyecto.getProyectoTipo(), true);
			
			documento = new Documento();
			documento.setDocumentoAct(true);
			documento.setDocumentoTipo(flujo.getFlujoNomb());
			documento.setProyectoId(proyecto.getProyectoId());
			documentoRepository.save(documento);
		}

		proyectoHisto.setProyectoId(proyecto.getProyectoId());
		proyectoHistoRepository.save(proyectoHisto);

		for (Participante participante : participantes) {
			participante.getParticipanteId().setProyectoHistoId(proyectoHisto.getProyectoHistoId());
			participanteRepository.save(participante);
		}

		proyectoHisto.setProyecto(proyecto);

		return proyectoHisto;
	}

	/**
	 * @param proyecto
	 * @return
	 */
	public byte[] generarProyectoResumenPDF(Proyecto proyecto) {

		List<ProyectoResumenEmpl> empleados = new ArrayList<ProyectoResumenEmpl>();
		List<ProyectoResumen> data = new ArrayList<ProyectoResumen>();
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		SimpleDateFormat sdf = GestionProyectoConfig.CONFIG_FORMAT_DATE_IN;
		Resource resource = null;
		JRPdfExporter exporter = new JRPdfExporter();
		List<JasperPrint> jasperPrintList = new ArrayList<JasperPrint>();
		Map<String, Object> parametersRes = new HashMap<String, Object>();
		ProyectoResumenEmpl elem = null;
		String qrCodeText = "";
		JasperReport jr;
		JasperPrint jp;
		int size = 250;

		try {

			qrCodeText = GestionProyectoConfig.CONFIG_HTTP_GET + "proyecto/resume/"
					+ proyecto.getProyectoId().toString();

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

//			Proyecto proyecto = proyectoRepository.findById(proyectoId).get();
//			proyecto.setProyectoHistoUltimo(proyectoHistoRepository.contratoUltimo(proyecto.getProyectoId()));

			ProyectoResumen proyectoResumen = new ProyectoResumen();

			proyectoResumen.setEmpleados(null);
			proyectoResumen.setImgLo(resource.getInputStream());
			proyectoResumen.setImgQr(new ByteArrayInputStream(baos.toByteArray()));
			proyectoResumen.setProyectoAlcan(proyecto.getProyectoHistoUltimo().getProyectoHistoAlcan());
			proyectoResumen.setProyectoBenef(proyecto.getProyectoHistoUltimo().getProyectoHistoBenef());
			proyectoResumen.setProyectoFecha(sdf.format(proyecto.getProyectoHistoUltimo().getProyectoHistoFecha()));
			if (proyecto.getProyectoHistoUltimo().getProyectoHistoFin() != null)
				proyectoResumen.setProyectoFin(sdf.format(proyecto.getProyectoHistoUltimo().getProyectoHistoFin()));
			if (proyecto.getProyectoHistoUltimo().getProyectoHistoIni() != null)
				proyectoResumen.setProyectoIni(sdf.format(proyecto.getProyectoHistoUltimo().getProyectoHistoIni()));
			proyectoResumen.setProyectoNomb(proyecto.getProyectoNomb());
			proyectoResumen.setProyectoIden(proyecto.getProyectoIden());
			proyectoResumen.setProyectoObjet(proyecto.getProyectoHistoUltimo().getProyectoHistoObjet());
			proyectoResumen.setProyectoResp(proyecto.getEmpleado().getEmpleadoNomCompl());
			proyectoResumen.setProyectoUrl(qrCodeText);

			for (Participante participante : proyecto.getProyectoHistoUltimo().getParticipantes()) {
				elem = new ProyectoResumenEmpl();

				elem.setEmpleadoEmail(participante.getEmpleado().getEmpleadoEmail());
				elem.setEmpleadoNomCompl(participante.getEmpleado().getEmpleadoNomCompl());
				elem.setEmpleadoTel(participante.getEmpleado().getEmpleadoTel());
				elem.setAsistenteCargo(participante.getParticipanteCargo());

				empleados.add(elem);
			}

			proyectoResumen.setEmpleados(new JRBeanCollectionDataSource(empleados, false));

			data.add(proyectoResumen);

			resource = resourceLoader.getResource("classpath:resources/report/proyecto_resu_.jasper");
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

//			File targetFile = new File("C:\\Users\\c547sic\\OneDrive\\Escritorio\\qr-code.pdf");
//			OutputStream outStream = new FileOutputStream(targetFile);
//			outStream.write(baos.toByteArray());
//			IOUtils.closeQuietly(outStream);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return baos.toByteArray();
	}

	/**
	 * @param proyectoStatus
	 * @return
	 */
	public List<Proyecto> proyectos(String proyectoStatus, Boolean proyectoAct) {
		List<Proyecto> proyectos = proyectoRepository.proyectos(proyectoStatus, proyectoAct);
		ProyectoHisto datoUltimo = null;

		for (Proyecto proyecto : proyectos) {
			datoUltimo = proyectoHistoRepository.contratoUltimo(proyecto.getProyectoId());
			proyecto.setProyectoHistoUltimo(datoUltimo);
		}

		return proyectos;
	}

	/**
	 * @param empleadoId
	 * @return
	 */
	public List<Proyecto> proyectosResponsable(String empleadoId) {
		List<Proyecto> proyectos = proyectoRepository.proyectosResponsable(empleadoId);
		ProyectoHisto datoUltimo = null;

		for (Proyecto proyecto : proyectos) {
			datoUltimo = proyectoHistoRepository.contratoUltimo(proyecto.getProyectoId());
			proyecto.setProyectoHistoUltimo(datoUltimo);
		}

		return proyectos;
	}

	/**
	 * @param proyectos
	 * @return
	 */
	public List<String> proyectoNombs(List<Proyecto> proyectos) {
		Map<String, String> strings = new HashMap<String, String>();

		for (Proyecto proyecto : proyectos) {
			strings.put(proyecto.getProyectoNomb(),
					proyecto.getProyectoIden().concat(" | ").concat(proyecto.getProyectoNomb()));
		}

		return new ArrayList<String>(strings.values());
	}

	/**
	 * @param proyectos
	 * @return
	 */
	public List<String> empleadoNomCompls(List<Proyecto> proyectos) {
		Map<String, String> strings = new HashMap<String, String>();

		for (Proyecto proyecto : proyectos) {
			strings.put(proyecto.getEmpleado().getEmpleadoNomCompl(), proyecto.getEmpleado().getEmpleadoNomCompl());
			if (proyecto.getProyectoHistoUltimo() != null
					&& proyecto.getProyectoHistoUltimo().getParticipantes() != null) {
				for (Participante participante : proyecto.getProyectoHistoUltimo().getParticipantes()) {
					strings.put(participante.getEmpleado().getEmpleadoNomCompl(),
							participante.getEmpleado().getEmpleadoNomCompl());
				}
			}
		}

		return new ArrayList<String>(strings.values());
	}

	/**
	 * @param proyecto
	 */
	public Proyecto proyectoCancelar(Proyecto proyecto) {

		proyecto.setProyectoAct(true);
		proyecto.setProyectoStatus(ProyectoStatus.ELIMINADO.toString());
		proyectoRepository.save(proyecto);

		List<ProyectoHisto> historico = proyectoHistoRepository.histo(proyecto.getProyectoId());

		for (ProyectoHisto proyectoHisto : historico) {
			proyectoHisto.setParticipantes(null);
			proyectoHisto.setProyecto(null);
			proyectoHisto.setProyectoHistoAct(true);
			proyectoHisto.setProyectoHistoStatus(ProyectoStatus.ELIMINADO.toString());
			proyectoHistoRepository.save(proyectoHisto);
		}

		return proyecto;
	}

	/**
	 * @param uuid
	 * @return
	 */
	public List<ProyectoHisto> histos(UUID uuid) {
		return proyectoHistoRepository.histo(uuid);
	}

	/**
	 * @param uuid
	 * @param proyecto
	 */
	public Boolean correoAltaProyecto(Proyecto proyecto, byte[] body) {
		List<CorreoAttach> files = new ArrayList<CorreoAttach>();
		List<String> to = new ArrayList<String>();
		List<String> cc = new ArrayList<String>();
		List<String> cco = new ArrayList<String>();
		Correo correo = correoRepository.findById(CorreoTipo.CORREO_PROY_ALTA.toString()).get();
		CorreoAttach correoAttach = new CorreoAttach();
		Boolean result = false;

		correoAttach.setBytes(body);
		correoAttach.setName(proyecto.getProyectoId().toString().concat(".pdf"));
		correoAttach.setType(MediaType.APPLICATION_PDF_VALUE);

		files.add(correoAttach);
		to.add(proyecto.getEmpleado().getEmpleadoEmail());

		for (Participante participante : proyecto.getProyectoHistoUltimo().getParticipantes()) {
			cc.add(participante.getEmpleado().getEmpleadoEmail());
		}

		String url = GestionProyectoConfig.CONFIG_HTTP_GET + "proyecto/resume/" + proyecto.getProyectoId().toString();

		correo.setCorreoAsunto(String.format(correo.getCorreoAsunto(), proyecto.getProyectoNomb()));
		correo.setCorreoTexto(String.format(correo.getCorreoTexto(), proyecto.getProyectoNomb(),
				proyecto.getEmpleado().getEmpleadoNomCompl(), proyecto.getProyectoHistoUltimo().getProyectoHistoObjet(),
				proyecto.getProyectoShareUrl(), proyecto.getProyectoShareUrl(), url));

		result = correoService.enviarCorreo(correo, to, cc, cco, files);

		return result;

	}

	/**
	 * @return
	 */
	public Integer grupoValidar() {
		Integer result = 0;
		String temp = null;

		List<Proyecto> proyectos = proyectoRepository.gruposPendientes(true);

		for (Proyecto proyecto : proyectos) {
			try {

				if (proyecto.getProyectoGrupoId() != null && proyecto.getProyectoTeamId() == null) {
					String name = String.format(GestionProyectoConfig.CONFIG_GRAPH_TEAM_SEP, proyecto.getProyectoIden(),
							proyecto.getProyectoNomb());
					temp = correoService.renombrarTeam(proyecto.getProyectoGrupoId(), name);
					proyecto.setProyectoTeamId(temp);
				}
				if (proyecto.getProyectoTeamId() != null && proyecto.getProyectoCanalId() == null) {
					temp = correoService.crearCanal(proyecto.getProyectoTeamId(), proyecto.getProyectoIden());
					proyecto.setProyectoCanalId(temp);
				}
				if (proyecto.getProyectoTeamId() != null && proyecto.getProyectoShareUrl() == null) {
					temp = correoService.urlShare(proyecto.getProyectoTeamId());
					proyecto.setProyectoShareUrl(temp);
					if (temp != null) {
						proyecto.setProyectoHistoUltimo(
								proyectoHistoRepository.contratoUltimo(proyecto.getProyectoId()));
						byte[] body = generarProyectoResumenPDF(proyecto);
						correoAltaProyecto(proyecto, body);
						proyecto.setProyectoHistoUltimo(null);
					}
				}
				if (proyecto.getProyectoCanalId() != null && proyecto.getProyectoShareUrl() != null) {
					correoService.crearPestañaLin(proyecto.getProyectoTeamId(), proyecto.getProyectoCanalId(),
							proyecto.getProyectoShareUrl(), proyecto.getProyectoIden());
				}

				proyectoRepository.save(proyecto);
				result++;
			} catch (Exception e) {
				result = -1;
				e.printStackTrace();
			}
		}

		return result;
	}

	/**
	 * 
	 */
	public Integer integrantesPendientes() {
		Integer result = 0;

		List<Proyecto> proyectos = proyectoRepository.integrantesPendientes(true);

		for (Proyecto proyecto : proyectos) {
			try {
				if (proyecto.getProyectoGrupoId() != null && proyecto.getProyectoTeamId() != null) {
					ProyectoHisto datoUltimo = proyectoHistoRepository.contratoUltimo(proyecto.getProyectoId());
					Boolean par = null;
					List<String> emails = new ArrayList<String>();
					for (Participante participante : datoUltimo.getParticipantes()) {
						emails.add(empleadoRepository.findById(participante.getParticipanteId().getEmpleadoId()).get()
								.getEmpleadoEmail());
					}
					par = correoService.addParticis(proyecto.getProyectoTeamId(), emails);
					proyecto.setProyectoMemAdd(par);
				}
				proyectoRepository.save(proyecto);
				result++;
			} catch (Exception e) {
				result = -1;
				e.printStackTrace();
			}
		}

		return result;
	}

	/**
	 * 
	 */
	public Integer linkValidar() {
		Integer result = 0;
		String temp = null;

		List<Proyecto> proyectos = proyectoRepository.linkPendientes(true);

		for (Proyecto proyecto : proyectos) {
			try {
				if (proyecto.getProyectoTeamId() != null && proyecto.getProyectoShareUrl() == null) {
					temp = correoService.urlShare(proyecto.getProyectoTeamId());
					proyecto.setProyectoShareUrl(temp);
					if (temp != null) {
						proyecto.setProyectoHistoUltimo(
								proyectoHistoRepository.contratoUltimo(proyecto.getProyectoId()));
						byte[] body = generarProyectoResumenPDF(proyecto);
						correoAltaProyecto(proyecto, body);
						proyecto.setProyectoHistoUltimo(null);
					}
				}
				if (proyecto.getProyectoCanalId() != null && proyecto.getProyectoShareUrl() != null) {
					correoService.crearPestañaLin(proyecto.getProyectoTeamId(), proyecto.getProyectoCanalId(),
							proyecto.getProyectoShareUrl(), proyecto.getProyectoIden());
				}
				proyectoRepository.save(proyecto);
				result++;
			} catch (Exception e) {
				result = -1;
				e.printStackTrace();
			}
		}

		return result;
	}

	/**
	 * 
	 */
	public Integer pestaValidar() {
		Integer result = 0;
		String temp = null;

		List<Proyecto> proyectos = proyectoRepository.pestaPendientes(true);

		for (Proyecto proyecto : proyectos) {
			try {
				if (proyecto.getProyectoPlannerId() != null && proyecto.getProyectoCanalId() != null
						&& proyecto.getProyectoTapId() == null) {
					temp = correoService.crearPestaña(proyecto.getProyectoTeamId(), proyecto.getProyectoCanalId(),
							proyecto.getProyectoPlannerId(), proyecto.getProyectoIden());
					proyecto.setProyectoTapId(temp);
				}
				proyectoRepository.save(proyecto);
				result++;
			} catch (Exception e) {
				result = -1;
				e.printStackTrace();
			}
		}

		return result;
	}

	/**
	 * @return
	 */
	public Integer proysActivos() {
		Integer consecu = null;
		consecu = proyectoRepository.proysActivos();
		consecu = consecu == null ? 0 : consecu;
		return consecu;
	}

	/**
	 * @return
	 */
	public Integer proysEliminados() {
		Integer consecu = null;
		consecu = proyectoRepository.proysEliminados();
		consecu = consecu == null ? 0 : consecu;
		return consecu;
	}

	/**
	 * @return
	 */
	public List<Proyecto> proyectosZombies() {
		SimpleDateFormat sdfAñoMesDia = new SimpleDateFormat("yyyyMMddHHmmssSSS");
		List<Proyecto> proyectos = new ArrayList<Proyecto>();
		Long s15d = 16 * 86400L * 1000;
		Date fecha = null;
		Long feLon = null;
		Long temp = null;

		List<Proyecto> temps = proyectoRepository.proyectosActivos();
		for (Proyecto proyecto : temps) {
			try {
				feLon = proyecto.getProyectoFechaLong();
				temp = proyectoHistoRepository.ultimoCambio(proyecto.getProyectoId(), true);
				if (temp != null && feLon < temp)
					feLon = temp;
				temp = proyectoHistoRepository.ultimoCambio(proyecto.getProyectoId(), true);
				if (temp != null && feLon < temp)
					feLon = temp;
				fecha = sdfAñoMesDia.parse(feLon.toString());
				temp = new Date().getTime();
				if (fecha.getTime() < (temp - s15d)) {
					ProyectoHisto datoUltimo = proyectoHistoRepository.contratoUltimo(proyecto.getProyectoId());
					proyecto.setProyectoHistoUltimo(datoUltimo);
					proyectos.add(proyecto);
				}
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		return proyectos;
	}

	/**
	 * @param juntas
	 * @return
	 */
	public Integer noConclu(List<Junta> juntas) {
		Integer result = 0;
		for (Junta junta : juntas) {
			if (junta.getMinutaId() != null)
				result++;
		}
		return result;
	}

	/**
	 * @param juntas
	 * @return
	 */
	public Integer noActivo(List<Junta> juntas) {
		Integer result = 0;
		for (Junta junta : juntas) {
			if (junta.getMinutaId() == null)
				result++;
		}
		return result;
	}

	/**
	 * @param juntas
	 * @return
	 */
	public Object noActual(List<Junta> juntas) {
		SimpleDateFormat sdfAñoMesDia = new SimpleDateFormat("yyyyMMdd000000000");
		Date fecha = new Date(new Date().getTime() - (86400L * 2000));
		Long juntaFechLong = Long.valueOf(sdfAñoMesDia.format(fecha));
		Integer result = 0;
		for (Junta junta : juntas) {
			if (junta.getMinutaId() == null && junta.getJuntaFechLong() >= juntaFechLong)
				result++;
		}
		return result;
	}

	/**
	 * @return
	 */
	public List<Proyecto> proyectos() {
		List<Proyecto> proyectos = proyectoRepository.proyectos(true);
		ProyectoHisto datoUltimo = null;

		for (Proyecto proyecto : proyectos) {
			datoUltimo = proyectoHistoRepository.contratoUltimo(proyecto.getProyectoId());
			proyecto.setProyectoHistoUltimo(datoUltimo);
		}

		return proyectos;
	}

	/**
	 * @param uuid
	 * @param empleadoId
	 * @return
	 */
	@Transactional
	public Proyecto proyectoReasignar(UUID uuid, String empleadoId) {
		Proyecto result = null;

		try {
			Proyecto pr = proyectoRepository.findById(uuid).get();
			Proyecto proyecto = new Proyecto();
			BeanUtils.copyProperties(proyecto, pr);

			proyecto.setEmpleado(null);
			proyecto.setProyectoResp(empleadoId);
			proyecto.setProyectoHistoUltimo(null);
			proyecto.setProyectoId(null);
			proyectoRepository.save(proyecto);

//			List<ProyectoHisto> proyectoHistos = nuevoHistos(uuid);
//			List<Junta> juntas = nuevoJuntas(uuid);			
//			List<MinutaService> minutas = nuevoMinutas(uuid);

			List<ProyectoHisto> proyectoHistos = histos(uuid);
			for (ProyectoHisto ph : proyectoHistos) {
				ProyectoHisto proyectoHisto = new ProyectoHisto();
				BeanUtils.copyProperties(proyectoHisto, ph);

				proyectoHisto.setEmpleado(null);
				proyectoHisto.setProyecto(null);
				proyectoHisto.setProyectoId(proyecto.getProyectoId());
				proyectoHisto.setProyectoHistoId(null);
				List<Participante> participantes = proyectoHisto.getParticipantes();
				proyectoHisto.setParticipantes(null);
				proyectoHistoRepository.save(proyectoHisto);

				for (Participante pa : participantes) {
					Participante participante = new Participante();
					ParticipanteId participanteId = new ParticipanteId();
					BeanUtils.copyProperties(participanteId, pa.getParticipanteId());
					BeanUtils.copyProperties(participante, pa);
					participanteId.setProyectoHistoId(proyectoHisto.getProyectoHistoId());
					participante.setParticipanteId(participanteId);
					participante.setEmpleado(null);
					participanteRepository.save(participante);
				}

				ph.setProyectoHistoStatus(ProyectoStatus.ELIMINADO.toString());
				ph.setProyectoHistoAct(false);
				proyectoHistoRepository.save(ph);
			}

			List<Junta> juntas = juntaRepository.juntas(uuid, true);
			for (Junta ju : juntas) {
				Junta junta = new Junta();
				BeanUtils.copyProperties(junta, ju);
				junta.setEmpleado(null);
				junta.setProyecto(null);
				junta.setProyectoId(proyecto.getProyectoId());
				junta.setJuntaId(null);
				junta.setMinuta(null);
				List<JuntaActivi> juntaActivis = ju.getJuntaActivis();
				junta.setJuntaActivis(null);
				juntaRepository.save(junta);

				for (JuntaActivi ja : juntaActivis) {
					JuntaActivi juntaActivi = new JuntaActivi();
					BeanUtils.copyProperties(juntaActivi, ja);
					juntaActivi.setActividadId(null);
					juntaActivi.setJuntaId(junta.getJuntaId());
					juntaActiviRepository.save(juntaActivi);
				}

				ju.setJuntaAct(false);
				ju.setJuntaStatus(JuntaStatus.ELIMINADO.toString());
				juntaRepository.save(ju);
			}

			pr.setProyectoStatus(ProyectoStatus.ELIMINADO.toString());
			pr.setProyectoAct(false);
			proyectoRepository.save(pr);

		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * @param altaId
	 * @return
	 */
	public String altaId(UUID altaId) {
		String dato = null;
		Optional<Alta> datoOptional = altaRepository.findById(altaId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get().getAltaIdSap();
		}
		return dato;
	}

	/**
	 * @param altaId
	 * @return
	 */
	public String altaDato(UUID altaId, Short registroId) {
		String dato = null;
		AltarRegId altarRegId = new AltarRegId(altaId, registroId);		
		Optional<AltaReg> datoOptional = altaRegRepository.findById(altarRegId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get().getRegistroVal();
		}
		return dato;
	}

	/**
	 * @param altaId
	 * @param proyectoId
	 */
	public UUID altaPro(UUID altaId, UUID proyectoId) {
		UUID uuid = null;
		Optional<Alta> datoOptional = altaRepository.findById(altaId);
		if (datoOptional.isPresent()) {
			Alta dato = datoOptional.get();
			dato.setProyectoId(proyectoId);
			altaRepository.save(dato);
			uuid = dato.getAltaId();
		}
		return uuid;		
	}

	/**
	 * @param proyectoHistoId
	 * @return
	 */
	public String nombreArch(Long proyectoHistoId) {
		ProyectoHisto proyectoHisto = proyectoHistoRepository.findById(proyectoHistoId).get();
		StringBuilder sb = new StringBuilder();
		
		sb.append(proyectoHisto.getProyecto().getProyectoIden()).append("_");
		sb.append("ResumenProyecto.pdf");
		
		return sb.toString();
	}

}
