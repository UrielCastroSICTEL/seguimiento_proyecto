/**
 * 
 */
package com.sictel.gestion.proyecto.web.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.sictel.gestion.proyecto.business.dto.ResultInfo;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Junta;
import com.sictel.gestion.proyecto.business.entitie.Participante;
import com.sictel.gestion.proyecto.business.entitie.ParticipanteId;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.entitie.ProyectoHisto;
import com.sictel.gestion.proyecto.business.enu.EmpleadoTipo;
import com.sictel.gestion.proyecto.business.enu.ProyectoStatus;
import com.sictel.gestion.proyecto.business.service.CatalogoService;
import com.sictel.gestion.proyecto.business.service.CorreoService;
import com.sictel.gestion.proyecto.business.service.DocumentoService;
import com.sictel.gestion.proyecto.business.service.JuntaService;
import com.sictel.gestion.proyecto.business.service.ProyectoPreService;
import com.sictel.gestion.proyecto.business.service.ProyectoService;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

/**
 * 
 */
@Controller
@SessionAttributes({ "empleado" })
public class ProyectoController {

	@Autowired
	ProyectoService proyectoService;

	@Autowired
	CatalogoService catalogoService;

	@Autowired
	JuntaService juntaService;

	@Autowired
	CorreoService correoService;

	@Autowired
	ProyectoPreService proyectoPreService;

	@Autowired
	DocumentoService documentoService;

	SimpleDateFormat date_lo = GestionProyectoConfig.CONFIG_FORMAT_DATE_LO;

	@PostMapping("/proyecto/form")
	public ModelAndView proyectoForm(@RequestParam(required = false, name = "altaId") UUID altaId) {
		ModelAndView modelAndView = new ModelAndView("proyecto/proyecto_form");

		List<String> cargos = catalogoService.cargos();
		List<Empleado> empleados = catalogoService.empleados(EmpleadoTipo.AMBAS, true);
		List<Empleado> empleados_p = catalogoService.empleados(EmpleadoTipo.PARTICIPANTE, true);
		List<Empleado> empleados_r = catalogoService.empleados(EmpleadoTipo.RESPONSABLE, true);
		empleados_p.addAll(empleados);
		empleados_r.addAll(empleados);
		if (altaId != null) {
			modelAndView.addObject("altaId", altaId);
			modelAndView.addObject("proyectoIden", proyectoService.altaId(altaId));
			modelAndView.addObject("proyectoNomb", proyectoService.altaDato(altaId, Short.valueOf("300")));
		}
		modelAndView.addObject("empleados_p", empleados_p);
		modelAndView.addObject("empleados_r", empleados_r);
		modelAndView.addObject("cargos", cargos);

		return modelAndView;
	}

	@PostMapping("/proyecto/guardar")
	public ModelAndView proyectoGuardar(@RequestParam(required = false, name = "proyectoId") UUID proyectoId,
			@RequestParam(required = false, name = "proyectoIden") String proyectoIden,
			@RequestParam(required = false, name = "proyectoGrupoId") String proyectoGrupoId,
			@RequestParam(required = false, name = "proyectoStatus") String proyectoStatus,
			@RequestParam(required = false, name = "proyectoTipo") String proyectoTipo,
			@RequestParam(required = false, name = "proyectoFecha") @DateTimeFormat(pattern = "yyyy-MM-dd") Date proyectoFecha,
			@RequestParam(required = false, name = "proyectoNomb") String proyectoNomb,
			@RequestParam(required = false, name = "proyectoResp") String proyectoResp,
			@RequestParam(required = false, name = "proyectoAct") Boolean proyectoAct,
			@RequestParam(required = false, name = "proyectoMemAdd") Boolean proyectoMemAdd,
			@RequestParam(required = false, name = "proyectoHistoId") Long proyectoHistoId,
			@RequestParam(required = false, name = "proyectoHistoFecha") @DateTimeFormat(pattern = "yyyy-MM-dd") Date proyectoHistoFecha,
			@RequestParam(required = false, name = "proyectoHistoStatus") String proyectoHistoStatus,
			@RequestParam(required = false, name = "proyectoHistoIni") @DateTimeFormat(pattern = "yyyy-MM-dd") Date proyectoHistoIni,
			@RequestParam(required = false, name = "proyectoHistoFin") @DateTimeFormat(pattern = "yyyy-MM-dd") Date proyectoHistoFin,
			@RequestParam(required = false, name = "proyectoHistoObjet") String proyectoHistoObjet,
			@RequestParam(required = false, name = "proyectoHistoAlcan") String proyectoHistoAlcan,
			@RequestParam(required = false, name = "proyectoHistoBenef") String proyectoHistoBenef,
			@RequestParam(required = false, name = "proyectoHistoAct") Boolean proyectoHistoAct,
			@RequestParam(required = false, name = "participante") String[] participante,
			@RequestParam(required = false, name = "participanteCargo") String[] participanteCargo,
			@RequestParam(required = false, name = "altaId") UUID altaId,
			@ModelAttribute("empleado") Empleado empleado) {

		ModelAndView modelAndView = new ModelAndView("proyecto/proyecto_form_result");
		List<Participante> participantes = new ArrayList<Participante>();
		ParticipanteId participanteId = null;
		Proyecto proyecto = new Proyecto();
		ProyectoHisto proyectoHisto = new ProyectoHisto();

		if (proyectoFecha == null)
			proyectoFecha = new Date();
		if (proyectoHistoFecha == null)
			proyectoHistoFecha = new Date();

		proyecto.setProyectoId(proyectoId);
		proyecto.setProyectoIden(proyectoIden.trim());
		proyecto.setProyectoGrupoId(proyectoGrupoId);
		proyecto.setProyectoStatus(proyectoStatus);
		proyecto.setProyectoFecha(proyectoFecha);
		proyecto.setProyectoFechaLong(Long.valueOf(date_lo.format(proyectoFecha)));
		proyecto.setProyectoNomb(proyectoNomb);
		proyecto.setProyectoResp(proyectoResp);
		proyecto.setProyectoAct(proyectoAct);
		proyecto.setProyectoMemAdd(proyectoMemAdd);
		proyecto.setProyectoTipo(proyectoTipo);
//		proyecto.setProyectoHistoUltimo(proyectoHistoUltimo);

		proyectoHisto.setProyectoHistoId(proyectoHistoId);
		proyectoHisto.setProyectoId(proyectoId);
		proyectoHisto.setProyectoHistoFecha(proyectoHistoFecha);
		proyectoHisto.setProyectoHistoFechaLong(Long.valueOf(date_lo.format(proyectoHistoFecha)));
		proyectoHisto.setProyectoHistoStatus(proyectoHistoStatus);
		proyectoHisto.setProyectoHistoIni(proyectoHistoIni);
		proyectoHisto.setProyectoHistoFin(proyectoHistoFin);
		proyectoHisto.setProyectoHistoObjet(proyectoHistoObjet);
		proyectoHisto.setProyectoHistoAlcan(proyectoHistoAlcan);
		proyectoHisto.setProyectoHistoBenef(proyectoHistoBenef);
		proyectoHisto.setProyectoHistoAct(proyectoHistoAct);
		proyectoHisto.setProyectoHistoCrea(empleado.getEmpleadoId());
//		proyectoHisto.setProyectoHisto(proyectoHistoAct);
//		proyectoHisto.setProyecto(proyecto);
//		proyectoHisto.setParticipantes(participantes);

		if (participante != null) {
			for (int i = 0; i < participante.length; i++) {
				participanteId = new ParticipanteId();
				participanteId.setEmpleadoId(participante[i]);
				participanteId.setProyectoHistoId(proyectoHistoId);
				participantes.add(new Participante(participanteId,
						participanteCargo.length == 0 ? null : participanteCargo[i].trim(), empleado.getEmpleadoId(),
						true));
			}
		}

		participanteId = new ParticipanteId();
		participanteId.setEmpleadoId(proyectoResp);
		participanteId.setProyectoHistoId(proyectoHistoId);
		participantes.add(new Participante(participanteId, "Responsable del proyecto", empleado.getEmpleadoId(), true));

		proyectoHisto.setParticipantes(participantes);
		proyectoHisto.setProyecto(proyecto);

		try {
			proyectoHisto = proyectoService.proyectoGuardar(proyectoHisto);
			modelAndView.addObject("proyectoHisto", proyectoHisto);
			modelAndView.addObject("enviar_email", true);
			proyecto = catalogoService.proyecto(proyectoHisto.getProyectoId());
			byte[] body = proyectoService.generarProyectoResumenPDF(proyecto);
			if (altaId != null)
				proyectoService.altaPro(altaId, proyecto.getProyectoId());
			if (proyectoId == null && proyecto.getProyectoShareUrl() != null)
				proyectoService.correoAltaProyecto(proyecto, body);
			proyectoService.grupoValidar();
			modelAndView.addObject("body", body);
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgText", "Error al guardar.");
		}

		return modelAndView;
	}

	@PostMapping(value = "/proyecto/alta/correo", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResultInfo proyectoAltaCorreo(@RequestParam(name = "proyectoId") UUID proyectoId) {
		ResultInfo resultInfo = new ResultInfo();
		proyectoService.grupoValidar();
		Boolean result = false;

		Proyecto proyecto = catalogoService.proyecto(proyectoId);
		byte[] body = proyectoService.generarProyectoResumenPDF(proyecto);

		if (proyecto.getProyectoShareUrl() != null) {
			result = proyectoService.correoAltaProyecto(proyecto, body);
		}

		if (result) {
			resultInfo.setVal(String.format("CORREO, Alta proyecto   - UUID - %s", proyectoId.toString()));
			resultInfo.setError(!result);
		} else {
			resultInfo.setVal(String.format("ERROR , Envio de correo - UUID - %s", proyectoId.toString()));
			resultInfo.setError(!result);
		}

		return resultInfo;
	}

	@GetMapping(value = "/proyecto/resume/pdf/{proyectoId}", produces = MediaType.APPLICATION_PDF_VALUE)
	@ResponseBody
	public HttpEntity<byte[]> carpetaEtiqueta(@PathVariable("proyectoId") String proyectoId,
			@RequestParam(required = true, name = "dispo") String dispo) {
//		String carpetaNo = "test.pdf";
		byte[] body = new byte[8];
		UUID uuid = UUID.fromString(proyectoId);

		HttpHeaders header = new HttpHeaders();
		header.setContentType(MediaType.APPLICATION_PDF);
		header.set(HttpHeaders.CONTENT_DISPOSITION, dispo);

		body = proyectoService.generarProyectoResumenPDF(catalogoService.proyecto(uuid));

		return new HttpEntity<byte[]>(body, header);
	}

	@PostMapping("/proyecto/list")
	public ModelAndView proyectoList(@RequestParam(name = "proyectoStatus") String proyectoStatus) {
		ModelAndView modelAndView = null;
		List<Proyecto> proyectos = new ArrayList<Proyecto>();

		switch (ProyectoStatus.valueOf(proyectoStatus)) {
		case ACTIVO: {
			proyectos = proyectoService.proyectos(proyectoStatus, true);
			modelAndView = new ModelAndView("proyecto/proyecto_list_a");
			break;
		}
		case SIN_CAMBIO: {
			proyectos = proyectoService.proyectosZombies();
			modelAndView = new ModelAndView("proyecto/proyecto_list_z");
			break;
		}
		case ELIMINADO: {
			proyectos = proyectoService.proyectos(proyectoStatus, true);
			modelAndView = new ModelAndView("proyecto/proyecto_list_e");
			break;
		}
		default:
			break;
		}

		List<String> proyectoNombs = proyectoService.proyectoNombs(proyectos);
		List<String> empleadoNomCompls = proyectoService.empleadoNomCompls(proyectos);
		modelAndView.addObject("empleadoNomCompls", empleadoNomCompls);
		modelAndView.addObject("proyectoStatus", proyectoStatus);
		modelAndView.addObject("proyectoNombs", proyectoNombs);
		modelAndView.addObject("proyectos", proyectos);

		return modelAndView;
	}

	@PostMapping(value = "/proyecto/list/json", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<Proyecto> proyectoListJson(@RequestParam(name = "proyectoStatus") String proyectoStatus,
			@RequestParam(name = "proyectoAct") Boolean proyectoAct) {
		List<Proyecto> proyectos = new ArrayList<Proyecto>();

		switch (ProyectoStatus.valueOf(proyectoStatus)) {
		case ACTIVO: {
			proyectos = proyectoService.proyectos(proyectoStatus, true);
			break;
		}
		case SIN_CAMBIO: {
			proyectos = proyectoService.proyectosZombies();
			break;
		}
		case ELIMINADO: {
			proyectos = proyectoService.proyectos(proyectoStatus, true);
			break;
		}
		default:
			break;
		}

		return proyectos;
	}

	@PostMapping(value = "/proyecto/editar_form")
	public ModelAndView proyectoEditarForm(@RequestParam(name = "proyectoHistoUltimo") Long proyectoHistoUltimo) {
		ModelAndView modelAndView = new ModelAndView("proyecto/proyecto_form_edit");
		ProyectoHisto proyectoHisto = catalogoService.proyectoHisto(proyectoHistoUltimo);

		List<String> cargos = catalogoService.cargos();
		List<Empleado> empleados = catalogoService.empleados(EmpleadoTipo.AMBAS, true);
		List<Empleado> empleados_p = catalogoService.empleados(EmpleadoTipo.PARTICIPANTE, true);
		List<Empleado> empleados_r = catalogoService.empleados(EmpleadoTipo.RESPONSABLE, true);
		empleados_p.addAll(empleados);
		empleados_r.addAll(empleados);
		modelAndView.addObject("empleados_p", empleados_p);
		modelAndView.addObject("empleados_r", empleados_r);
		modelAndView.addObject("ph", proyectoHisto);
		modelAndView.addObject("cargos", cargos);

		return modelAndView;
	}

	@PostMapping(value = "/proyecto/cancelar_form")
	public ModelAndView adminExpedienteEditarForm(@RequestParam(name = "proyectoId") String proyectoId,
			@ModelAttribute("empleado") Empleado empleado) {
		ModelAndView modelAndView = new ModelAndView("proyecto/proyecto_form_elim");
		UUID uuid = UUID.fromString(proyectoId);

		Proyecto proyecto = catalogoService.proyectoSolo(uuid);
		modelAndView.addObject("permiso", proyecto.getProyectoResp().equals(empleado.getEmpleadoId()));
		modelAndView.addObject("uuid", proyectoId);

		return modelAndView;
	}

	@PostMapping(value = "/proyecto/cancelar")
	public ModelAndView aproyectoCancelar(@RequestParam(name = "proyectoId") String proyectoId,
			@ModelAttribute("empleado") Empleado empleado) {
		ModelAndView modelAndView = new ModelAndView("proyecto/proyecto_result");
		UUID uuid = UUID.fromString(proyectoId);

		Proyecto proyecto = catalogoService.proyectoSolo(uuid);
		if (proyecto.getProyectoResp().equals(empleado.getEmpleadoId())) {
			proyectoService.proyectoCancelar(proyecto);
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "ELIMINADO");
			modelAndView.addObject("msgText", "Se elimino el proyecto y su historico.");
			modelAndView.addObject("js", "limpiarModalIr('dashboard/info', '#modalInfo');");
		} else {
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "No se tiene el permiso para cancelar.");
			modelAndView.addObject("js", "$('#modalInfo').hide();");
		}

		return modelAndView;
	}

	@PostMapping(value = "/proyecto/resume/{proyectoId}")
	public ModelAndView proyectoResumenPost(@PathVariable("proyectoId") String proyectoId,
			@RequestParam(required = false, name = "proyectoStatus") String proyectoStatus) {
		ModelAndView modelAndView = new ModelAndView("proyecto/proyecto_resumen");
		UUID uuid = UUID.fromString(proyectoId);

		Proyecto proyecto = catalogoService.proyecto(uuid);
		List<ProyectoHisto> proyectoHistos = proyectoService.histos(uuid);
		List<Junta> juntas = juntaService.juntas(uuid);

		if (proyecto.getProyectoStatus().equals(ProyectoStatus.ELIMINADO.toString())) {
			modelAndView.addObject("juntas", juntas);
		} else {
			modelAndView.addObject("noConclu", proyectoService.noConclu(juntas));
			modelAndView.addObject("noActivo", proyectoService.noActivo(juntas));
			modelAndView.addObject("noActual", proyectoService.noActual(juntas));
		}

		modelAndView.addObject("proyectoStatus", proyectoStatus);
		modelAndView.addObject("histos", proyectoHistos);
		modelAndView.addObject("pro", proyecto);
		modelAndView.addObject("uuid", proyectoId);

		return modelAndView;
	}

	@GetMapping(value = "/proyecto/resume/{proyectoId}")
	public RedirectView proyectoResumenGet(@PathVariable("proyectoId") String proyectoId,
			RedirectAttributes attributes) {
		attributes.addAttribute("proyectoId", proyectoId);
		return new RedirectView("../../dashboard");
	}

	@GetMapping(value = "/proyecto/histo/pdf/{proyectoHistoId}", produces = MediaType.APPLICATION_PDF_VALUE)
	@ResponseBody
	public HttpEntity<byte[]> proyectoHistoPdf(@PathVariable("proyectoHistoId") Long proyectoHistoId,
			@RequestParam(required = true, name = "dispo") String dispo) {
		byte[] body = new byte[8];
		String nombreArch = proyectoService.nombreArch(proyectoHistoId);

		HttpHeaders header = new HttpHeaders();
		header.setContentType(MediaType.APPLICATION_PDF);
		header.set(HttpHeaders.CONTENT_DISPOSITION, dispo.concat("; filename=\"" + nombreArch + "\""));

		ProyectoHisto proyectoHisto = catalogoService.proyectoHisto(proyectoHistoId);
		Proyecto proyecto = proyectoHisto.getProyecto();
		proyecto.setProyectoHistoUltimo(proyectoHisto);

		body = proyectoService.generarProyectoResumenPDF(proyecto);

		return new HttpEntity<byte[]>(body, header);
	}

	@PostMapping(value = "/proyecto/grupo/validar", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResultInfo proyectoGrupoValidar() {
		ResultInfo resultInfo = new ResultInfo();
		proyectoService.grupoValidar();
		proyectoService.linkValidar();
		proyectoService.pestaValidar();
		proyectoService.integrantesPendientes();

		resultInfo.setVal("Validación de datos... ");
		resultInfo.setError(false);
		return resultInfo;
	}

	@PostMapping("/proyecto/histo")
	public ModelAndView proyectoHisto() {
		ModelAndView modelAndView = new ModelAndView("proyecto/proyecto_histo");
		List<Proyecto> proyectos = new ArrayList<Proyecto>();

		proyectos = proyectoService.proyectos();
		proyectos = proyectoPreService.agregarSolicitudId(proyectos);
		proyectos = documentoService.agregarNoPendientes(proyectos);

		List<String> proyectoNombs = proyectoService.proyectoNombs(proyectos);
		List<String> empleadoNomCompls = proyectoService.empleadoNomCompls(proyectos);
		modelAndView.addObject("empleadoNomCompls", empleadoNomCompls);
		modelAndView.addObject("proyectoNombs", proyectoNombs);
		modelAndView.addObject("proyectos", proyectos);

		return modelAndView;
	}

	@PostMapping(value = "/proyecto/histo/json", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<Proyecto> proyectoHistoJson() {
		List<Proyecto> proyectos = null;

		proyectos = proyectoService.proyectos();

		return proyectos;
	}

	@PostMapping("/proyecto/historicos")
	public ModelAndView proyectoHistoricos(@RequestParam(name = "proyectoId") UUID proyectoId) {
		ModelAndView modelAndView = new ModelAndView("proyecto/proyecto_historicos");
		List<ProyectoHisto> ProyectoHisto = new ArrayList<ProyectoHisto>();

		ProyectoHisto = proyectoService.histos(proyectoId);

		modelAndView.addObject("histos", ProyectoHisto);

		return modelAndView;
	}

}
