/**
 * 
 */
package com.sictel.gestion.proyecto.business.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import com.sictel.gestion.proyecto.business.dto.CorreoAttach;
import com.sictel.gestion.proyecto.business.dto.ProyectoAlta;
import com.sictel.gestion.proyecto.business.dto.ProyectoPre;
import com.sictel.gestion.proyecto.business.entitie.Alta;
import com.sictel.gestion.proyecto.business.entitie.AltaReg;
import com.sictel.gestion.proyecto.business.entitie.AltarRegId;
import com.sictel.gestion.proyecto.business.entitie.Correo;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.entitie.Registro;
import com.sictel.gestion.proyecto.business.entitie.Responsable;
import com.sictel.gestion.proyecto.business.enu.CorreoTipo;
import com.sictel.gestion.proyecto.business.repository.AltaRegRepository;
import com.sictel.gestion.proyecto.business.repository.AltaRepository;
import com.sictel.gestion.proyecto.business.repository.CorreoRepository;
import com.sictel.gestion.proyecto.business.repository.DocumentoRepository;
import com.sictel.gestion.proyecto.business.repository.EmpleadoRepository;
import com.sictel.gestion.proyecto.business.repository.FlujoRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoHistoRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoRepository;
import com.sictel.gestion.proyecto.business.repository.RegistroRepository;
import com.sictel.gestion.proyecto.business.repository.ResponsableRepository;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxExporterConfiguration;

/**
 * 
 */
@Service
public class ProyectoPreService {
	SimpleDateFormat sdfAñoMesDia = new SimpleDateFormat("yyyyMMddHHmmssSSS");
	SimpleDateFormat date = new SimpleDateFormat("dd/MM/yyyy");

	@Autowired
	EmpleadoRepository empleadoRepository;

	@Autowired
	ProyectoHistoRepository proyectoHistoRepository;

	@Autowired
	ResponsableRepository responsableRepository;

	@Autowired
	RegistroRepository registroRepository;

	@Autowired
	AltaRepository altaRepository;

	@Autowired
	AltaRegRepository altaRegRepository;

	@Autowired
	ResourceLoader resourceLoader;

	@Autowired
	CorreoService correoService;

	@Autowired
	CorreoRepository correoRepository;

	@Autowired
	DocumentoRepository documentoRepository;

	@Autowired
	ProyectoRepository proyectoRepository;

	@Autowired
	FlujoRepository flujoRepository;

	/**
	 * @param proyectoPre
	 * @param empleadoId
	 * @param proyectoResp
	 * @param participante
	 * @return
	 */
	public Alta proyectoPreGuardar(ProyectoPre proyectoPre, String empleadoId, String proyectoResp,
			String[] participante) {

		String[] registroIds = { "100", "200", "300", "400", "500", "600", "700", "800", "900", "1000", "1100", "1200",
				"1300", "1400", "1500", "1600", "1700", "1800", "1900", "2000", "2100" };

		String[] altaVals = { "Este rubro será llenado por Tesorería.", proyectoPre.getProyectoStat(),
				proyectoPre.getProyectoNomb(), proyectoPre.getProyectoEmis(), proyectoPre.getProyectoClie(),
				proyectoPre.getProyectoDesc(), proyectoPre.getProyectoAsig(), proyectoPre.getProyectoVede(),
				proyectoPre.getProyectoDura(), proyectoPre.getProyectoArea(), proyectoPre.getProyectoCeCos(),
				proyectoPre.getProyectoOper(), proyectoPre.getProyectoMonto(), proyectoPre.getProyectoFaMo(),
				date.format(proyectoPre.getProyectoFaFe()), proyectoPre.getProyectoFaEm().toString(),
				proyectoPre.getProyectoDiaCr().toString(), proyectoPre.getProyectoCobr(), proyectoPre.getProyectoFiAp(),
				proyectoPre.getProyectoPrev(), proyectoPre.getProyectoFaPo() };
		Map<Short, Registro> registroMap = new HashMap<Short, Registro>();
		List<Registro> registros = registroRepository.registros(true);
		StringBuilder usuas = new StringBuilder();
		Registro registro = null;
		Alta alta = new Alta();
		AltaReg altaReg = null;

		if (participante != null) {
			for (String string : participante) {
				usuas.append(string).append(",");
			}
		}

		usuas.append(empleadoId).append(",");
		usuas.append(proyectoResp);

		alta.setAltaAct(true);
		alta.setAltaCrea(empleadoId);
		alta.setAltaFecha(new Date());
		alta.setAltaFechaLong(Long.valueOf(sdfAñoMesDia.format(new Date())));
		alta.setAltaParti(usuas.toString());
		alta.setAltaResp(proyectoResp);
		alta.setAltaNomb(proyectoPre.getProyectoNomb());
		alta.setAltaStatus("ACTIVO");
		altaRepository.save(alta);

		for (Registro reg : registros) {
			registroMap.put(reg.getRegistroId(), reg);
//			System.out.println(registro.getRegistroOrd() + " - " + registro.getRegistroNomb());
		}

		for (int i = 0; i < registroIds.length; i++) {
			registro = registroMap.get(Short.valueOf(registroIds[i]));
			altaReg = new AltaReg();
			altaReg.setAltarRegId(new AltarRegId(alta.getAltaId(), registro.getRegistroId()));
			altaReg.setRegistroVal(altaVals[i]);
			altaRegRepository.save(altaReg);
//			System.out.println(registroIds[i] + " - " + altaVals[i]);
		}

		return alta;
	}

	/**
	 * @param altaId
	 * @return
	 */
	public Alta alta(UUID altaId) {
		Alta dato = null;

		Optional<Alta> datoOptional = altaRepository.findById(altaId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		return dato;
	}

	/**
	 * @param alta
	 * @return
	 */
	public byte[] generarProyectoPreXml(Alta alta) {
		List<ProyectoAlta> data = new ArrayList<ProyectoAlta>();
		ProyectoAlta proyectoAlta = null;
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		Resource resource = null;
		JRXlsxExporter exporter = new JRXlsxExporter();
		List<JasperPrint> jasperPrintList = new ArrayList<JasperPrint>();
		Map<String, Object> parametersRes = new HashMap<String, Object>();
		JasperReport jr;
		JasperPrint jp;

		try {

			for (AltaReg altaReg : alta.getAltaRegs()) {
				proyectoAlta = new ProyectoAlta();
				proyectoAlta.setAltaNum(altaReg.getRegistro().getRegistroOrd().toString());
				proyectoAlta.setAltaTxt(altaReg.getRegistro().getRegistroNomb());
				proyectoAlta.setAltaVal(altaReg.getRegistroVal());
				data.add(proyectoAlta);
			}

			resource = resourceLoader.getResource("classpath:resources/report/logo_sictel_gs_.svg");
			parametersRes.put("imgLo", resource.getInputStream());

			resource = resourceLoader.getResource("classpath:resources/report/proyecto_alta_.jasper");
			jr = (JasperReport) JRLoader.loadObject(resource.getInputStream());
			jp = JasperFillManager.fillReport(jr, parametersRes, new JRBeanCollectionDataSource(data, false));
			jasperPrintList.add(jp);

			baos = new ByteArrayOutputStream();
			exporter.setExporterInput(SimpleExporterInput.getInstance(jasperPrintList));
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(baos));
			SimpleXlsxExporterConfiguration configuration = new SimpleXlsxExporterConfiguration();
			exporter.setConfiguration(configuration);
			exporter.exportReport();

			File targetFile = new File("C:\\Users\\c547sic\\OneDrive\\Escritorio\\qr-code.xlsx");
			OutputStream outStream = new FileOutputStream(targetFile);
			outStream.write(baos.toByteArray());
			IOUtils.closeQuietly(outStream);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return baos.toByteArray();
	}

	/**
	 * @param alta
	 * @param body
	 */
	public void correoAltaProyecto(Alta alta, byte[] body) {
		List<Responsable> responsables = responsableRepository.responsables(true);
		List<CorreoAttach> files = new ArrayList<CorreoAttach>();
		List<String> to = new ArrayList<String>();
		List<String> cc = new ArrayList<String>();
		List<String> cco = new ArrayList<String>();
		Correo correo = correoRepository.findById(CorreoTipo.CORREO_PREP_ALTA.toString()).get();
		CorreoAttach correoAttach = new CorreoAttach();

		for (Responsable res : responsables) {
			to.add(res.getResponsableEmail());
		}

		correoAttach.setBytes(body);
		correoAttach.setName(alta.getAltaId().toString().concat(".xlsx"));
		correoAttach.setType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

		files.add(correoAttach);

		for (String string : alta.getAltaParti().split(",")) {
			Empleado e = empleadoRepository.findById(string).get();
			cc.add(e.getEmpleadoEmail());
		}

		correo.setCorreoAsunto(String.format(correo.getCorreoAsunto(), alta.getAltaNomb()));
		correo.setCorreoTexto(String.format(correo.getCorreoTexto(), alta.getAltaId().toString(), alta.getAltaNomb(),
				alta.getCrea().getEmpleadoNomCompl(), alta.getResponsable().getEmpleadoNomCompl()));

		correoService.enviarCorreo(correo, to, cc, cco, files);

	}

	/**
	 * @return
	 */
	public Integer obtenerIDs() {
		Integer result = 0;

		Map<String, String> ids = null;
		ids = correoService.obtenerIds();

		for (Map.Entry<String, String> entry : ids.entrySet()) {

			Optional<Alta> optional = altaRepository.findById(UUID.fromString(entry.getKey()));
			if (optional.isPresent()) {
				if (optional.get().getAltaIdSap() == null) {
					Alta alta = optional.get();
					alta.setAltaIdSap(entry.getValue());
					altaRepository.save(alta);
					result++;
				}
			}
		}

		return result;
	}

	/**
	 * @return
	 */
	public Integer proysActivos() {
		Integer consecu = null;
		consecu = altaRepository.proysActivos();
		consecu = consecu == null ? 0 : consecu;
		return consecu;
	}

	/**
	 * @param proyectoStatus
	 * @param b
	 * @return
	 */
	public List<ProyectoPre> altas(String altaStatus, Boolean altaAct) {
		List<Alta> altas = altaRepository.proyectosActivos(altaStatus, altaAct);
		List<ProyectoPre> result = new ArrayList<ProyectoPre>();

		for (Alta alta : altas) {
			ProyectoPre proyectoPre = new ProyectoPre();
			proyectoPre.setProyectoId(alta.getAltaIdSap());
			for (AltaReg altaReg : alta.getAltaRegs()) {
				Short registroId = altaReg.getAltarRegId().getRegistroId();

				switch (registroId) {

				case 200: {
					proyectoPre.setProyectoStat(altaReg.getRegistroVal());
				}
				case 300: {
					proyectoPre.setProyectoNomb(altaReg.getRegistroVal());
				}
				case 400: {
					proyectoPre.setProyectoEmis(altaReg.getRegistroVal());
				}
				case 500: {
					proyectoPre.setProyectoClie(altaReg.getRegistroVal());
				}
				case 600: {
					proyectoPre.setProyectoDesc(altaReg.getRegistroVal());
				}
				case 700: {
					proyectoPre.setProyectoAsig(altaReg.getRegistroVal());
				}
				case 800: {
					proyectoPre.setProyectoVede(altaReg.getRegistroVal());
				}
				case 900: {
					proyectoPre.setProyectoDura(altaReg.getRegistroVal());
				}
				case 1000: {
					proyectoPre.setProyectoArea(altaReg.getRegistroVal());
				}
				case 1100: {
					proyectoPre.setProyectoCeCos(altaReg.getRegistroVal());
				}
				case 1200: {
					proyectoPre.setProyectoOper(altaReg.getRegistroVal());
				}
				case 1300: {
					proyectoPre.setProyectoMonto(altaReg.getRegistroVal());
				}
				case 1400: {
					proyectoPre.setProyectoFaMo(altaReg.getRegistroVal());
				}
//				case 1500: {
//					proyectoPre.setProyectoFaFe(altaReg.getRegistroVal());
//				}
//				case 1600: {
//					proyectoPre.setProyectoFaEm(altaReg.getRegistroVal());
//				}
//				case 1700: {
//					proyectoPre.setProyectoDiaCr(altaReg.getRegistroVal());
//				}
				case 1800: {
					proyectoPre.setProyectoCobr(altaReg.getRegistroVal());
				}
				case 1900: {
					proyectoPre.setProyectoFiAp(altaReg.getRegistroVal());
				}
				case 2000: {
					proyectoPre.setProyectoPrev(altaReg.getRegistroVal());
				}
				case 2100: {
					proyectoPre.setProyectoFaPo(altaReg.getRegistroVal());
				}

				default:
				}
			}

			proyectoPre.setProyectoFaPo(alta.getAltaId().toString());
			result.add(proyectoPre);
		}

		return result;
	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public Alta altaProyectoId(UUID proyectoId) {
		return altaRepository.alta(proyectoId);
	}

	/**
	 * @param proyectos
	 * @return
	 */
	public List<Proyecto> agregarSolicitudId(List<Proyecto> proyectos) {
		List<Alta> altas = altaRepository.proyectosActivos();
		List<ProyectoPre> result = new ArrayList<ProyectoPre>();

		for (Alta alta : altas) {
			ProyectoPre proyectoPre = new ProyectoPre();
			proyectoPre.setProyectoId(alta.getAltaIdSap());
			proyectoPre.setEmpleado(alta.getResponsable());
			proyectoPre.setProyectoVede(alta.getAltaId().toString());
			for (AltaReg altaReg : alta.getAltaRegs()) {
				Short registroId = altaReg.getAltarRegId().getRegistroId();

				switch (registroId) {

				case 200: {
					proyectoPre.setProyectoStat(altaReg.getRegistroVal());
				}
				case 300: {
					proyectoPre.setProyectoNomb(altaReg.getRegistroVal());
				}
				case 400: {
					proyectoPre.setProyectoEmis(altaReg.getRegistroVal());
				}
				case 500: {
					proyectoPre.setProyectoClie(altaReg.getRegistroVal());
				}
				case 600: {
					proyectoPre.setProyectoDesc(altaReg.getRegistroVal());
				}
				case 700: {
					proyectoPre.setProyectoAsig(altaReg.getRegistroVal());
				}
//				case 800: {
//					proyectoPre.setProyectoVede(altaReg.getRegistroVal());
//				}
				case 900: {
					proyectoPre.setProyectoDura(altaReg.getRegistroVal());
				}
				case 1000: {
					proyectoPre.setProyectoArea(altaReg.getRegistroVal());
				}
				case 1100: {
					proyectoPre.setProyectoCeCos(altaReg.getRegistroVal());
				}
				case 1200: {
					proyectoPre.setProyectoOper(altaReg.getRegistroVal());
				}
				case 1300: {
					proyectoPre.setProyectoMonto(altaReg.getRegistroVal());
				}
				case 1400: {
					proyectoPre.setProyectoFaMo(altaReg.getRegistroVal());
				}
//				case 1500: {
//					proyectoPre.setProyectoFaFe(altaReg.getRegistroVal());
//				}
//				case 1600: {
//					proyectoPre.setProyectoFaEm(altaReg.getRegistroVal());
//				}
//				case 1700: {
//					proyectoPre.setProyectoDiaCr(altaReg.getRegistroVal());
//				}
				case 1800: {
					proyectoPre.setProyectoCobr(altaReg.getRegistroVal());
				}
				case 1900: {
					proyectoPre.setProyectoFiAp(altaReg.getRegistroVal());
				}
				case 2000: {
					proyectoPre.setProyectoPrev(altaReg.getRegistroVal());
				}
				case 2100: {
					proyectoPre.setProyectoFaPo(altaReg.getRegistroVal());
				}

				default:
				}
			}

			proyectoPre.setProyectoFaPo(alta.getAltaId().toString());
			result.add(proyectoPre);
		}

		for (ProyectoPre pre : result) {
			Proyecto proyecto = new Proyecto();
			proyecto.setProyectoIden(pre.getProyectoId());
			proyecto.setProyectoNomb(pre.getProyectoNomb());
			proyecto.setEmpleado(pre.getEmpleado());
			proyecto.setProyectoTeamId(pre.getProyectoVede());
			proyectos.add(proyecto);
		}

		return proyectos;
	}

	/**
	 * @param altaId
	 * @return
	 */
	public String nombreArch(UUID altaId) {
		Alta alta = altaRepository.findById(altaId).get();
		StringBuilder sb = new StringBuilder();

		if (alta.getAltaIdSap() != null)
			sb.append(alta.getAltaIdSap()).append("_");
		else if (alta.getAltaNomb() != null)
			sb.append(alta.getAltaNomb().replaceAll("[^a-zA-Z0-9]", "")).append("_");
		sb.append("SolicitudId.xlsx");

		return sb.toString();
	}

}
