/**
 * 
 */
package com.sictel.gestion.proyecto.web.controller;

import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

import com.sictel.gestion.proyecto.business.entitie.Alta;
import com.sictel.gestion.proyecto.business.entitie.Documento;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Flujo;
import com.sictel.gestion.proyecto.business.entitie.Item;
import com.sictel.gestion.proyecto.business.entitie.Junta;
import com.sictel.gestion.proyecto.business.entitie.JuntaActivi;
import com.sictel.gestion.proyecto.business.entitie.Minuta;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.entitie.ProyectoHisto;
import com.sictel.gestion.proyecto.business.enu.FlujoTipo;
import com.sictel.gestion.proyecto.business.enu.JuntaStatus;
import com.sictel.gestion.proyecto.business.service.CatalogoService;
import com.sictel.gestion.proyecto.business.service.CorreoService;
import com.sictel.gestion.proyecto.business.service.DocumentoService;
import com.sictel.gestion.proyecto.business.service.JuntaService;
import com.sictel.gestion.proyecto.business.service.MinutaService;
import com.sictel.gestion.proyecto.business.service.ProyectoPreService;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

/**
 * 
 */
@Controller
@SessionAttributes({ "empleado" })
public class JuntaController {

	@Autowired
	JuntaService juntaService;

	@Autowired
	CatalogoService catalogoService;

	@Autowired
	CorreoService correoService;

	@Autowired
	MinutaService minutaService;

	@Autowired
	ProyectoPreService proyectoPreService;
	
	@Autowired
	DocumentoService documentoService;

	SimpleDateFormat date_lo = GestionProyectoConfig.CONFIG_FORMAT_DATE_LO;

	@PostMapping("/junta/form")
	public ModelAndView juntaForm(@RequestParam(name = "proyectoHistoId") Long proyectoHistoId,
			@RequestParam(name = "modal") String modal) {
		ModelAndView modelAndView = new ModelAndView("junta/junta_form");

		ProyectoHisto proyectoHisto = catalogoService.proyectoHisto(proyectoHistoId);
		Short conse = catalogoService.juntaConsecutivo(proyectoHisto.getProyectoId());
		Flujo flujo = catalogoService.juntaFlujo(FlujoTipo.JUN.toString(), conse);
		modelAndView.addObject("ph", proyectoHisto);
		modelAndView.addObject("modal", modal);
		modelAndView.addObject("flujo", flujo);
		modelAndView.addObject("hoy", new Date());

		return modelAndView;
	}

	@PostMapping("/junta/guardar")
	public ModelAndView juntaGuardar(@RequestParam(required = false, name = "proyectoId") UUID proyectoId,
			@RequestParam(required = false, name = "juntaId") Long juntaId,
			@RequestParam(required = false, name = "proyectoHistoId") Long proyectoHistoId,
			@RequestParam(required = false, name = "juntaNomb") String juntaNomb,
			@RequestParam(required = false, name = "juntaDurac") Integer juntaDurac,
			@RequestParam(required = false, name = "juntaStatus") String juntaStatus,
			@RequestParam(required = false, name = "juntaCon") Integer juntaCon,
			@RequestParam(required = false, name = "juntaFecha") @DateTimeFormat(pattern = "yyyy-MM-dd") Date juntaFecha,
			@RequestParam(required = false, name = "juntaObje") String juntaObje,
			@RequestParam(required = false, name = "juntaIni") @DateTimeFormat(pattern = "HH:mm") Date juntaIni,
			@RequestParam(required = false, name = "juntaFin") @DateTimeFormat(pattern = "HH:mm") Date juntaFin,
			@RequestParam(required = false, name = "juntaAct") Boolean juntaAct,
			@RequestParam(required = false, name = "juntaMeetingId") String juntaMeetingId,
			@RequestParam(required = false, name = "actividadIds") Long[] actividadIds,
			@RequestParam(required = false, name = "actividadTexts") String[] actividadTexts,
			@RequestParam(required = false, name = "flujoId") Short flujoId,
			@ModelAttribute("empleado") Empleado empleado) {

		ModelAndView modelAndView = new ModelAndView("junta/junta_result");
		Junta junta = new Junta();
		JuntaActivi juntaActivi = null;
		List<JuntaActivi> juntaActivis = new ArrayList<JuntaActivi>();
		ProyectoHisto proyectoHisto = catalogoService.proyectoHisto(proyectoHistoId);

		try {

			junta.setJuntaId(juntaId);
			junta.setProyectoId(proyectoId);
			junta.setJuntaCrea(empleado.getEmpleadoId());
			junta.setJuntaNomb(juntaNomb);
			if (juntaCon == null)
				junta.setJuntaCon(catalogoService.juntaConsecutivo(proyectoId));
			junta.setJuntaDurac(Long.valueOf((juntaFin.getTime() - juntaIni.getTime()) / 1000).intValue());
			junta.setJuntaFecha(juntaFecha);
			junta.setJuntaFechLong(Long.valueOf(date_lo.format(juntaFecha)));
			junta.setJuntaCreaLong(Long.valueOf(date_lo.format(new Date())));
			junta.setJuntaIni(new Time(juntaIni.getTime()));
			junta.setJuntaFin(new Time(juntaFin.getTime()));
			junta.setJuntaMeetingId(juntaMeetingId);
			junta.setJuntaObje(juntaObje);
			junta.setJuntaAct(juntaAct);
			junta.setJuntaStatus(juntaStatus);
			junta.setFlujoId(flujoId);

			if (actividadTexts != null) {
				for (int i = 0; i < actividadTexts.length; i++) {
					juntaActivi = new JuntaActivi();
					juntaActivi.setActividadAct(true);
					juntaActivi.setActividadFechLong(junta.getJuntaCreaLong());
					juntaActivi.setActividadId(actividadIds.length == 0 ? null : actividadIds[i]);
					juntaActivi.setActividadOrd(Integer.valueOf(i + 1).shortValue());
					juntaActivi.setActividadText(actividadTexts[i]);
					juntaActivi.setJuntaId(juntaId);
					juntaActivis.add(juntaActivi);
				}
			}

			junta.setJuntaActivis(juntaActivis);
			junta = juntaService.juntaGuardar(junta, proyectoHisto);

			modelAndView.addObject("junta", junta);
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "CREADA");
			modelAndView.addObject("pdf", true);
			modelAndView.addObject("msgText", "Se creo la junta solicitada.");
			modelAndView.addObject("js", "limpiarModalIr('proyecto/resume/" + proyectoId + "', '#modalInfo');");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "Error al guardar.");
			modelAndView.addObject("js", "$('#modalGran').hide();");
		}

		return modelAndView;
	}

	@GetMapping(value = "/junta/resume/pdf/{juntaId}", produces = MediaType.APPLICATION_PDF_VALUE)
	@ResponseBody
	public HttpEntity<byte[]> juntaResumenPDF(@PathVariable("juntaId") Long juntaId,
			@RequestParam(required = true, name = "dispo") String dispo) {
		String nombreArch = juntaService.nombreArch(juntaId);
		byte[] body = new byte[8];

		HttpHeaders header = new HttpHeaders();
		header.setContentType(MediaType.APPLICATION_PDF);
		header.set(HttpHeaders.CONTENT_DISPOSITION, dispo.concat("; filename=\"" + nombreArch + "\""));

		body = juntaService.generarJuntaResumenPDF(juntaService.junta(juntaId));

		return new HttpEntity<byte[]>(body, header);
	}

	@PostMapping("/junta/list")
	public ModelAndView juntaList(@RequestParam(name = "juntaStatus") String juntaStatus,
			@RequestParam(name = "proyectoStatus") String proyectoStatus,
			@RequestParam(name = "proyectoId") String proyectoId) {
		ModelAndView modelAndView = null;
		List<Junta> juntas = new ArrayList<Junta>();
		UUID uuid = UUID.fromString(proyectoId);
		Proyecto proyecto = catalogoService.proyectoSolo(uuid);

		switch (JuntaStatus.valueOf(juntaStatus)) {
		case PENDIENTE: {
			modelAndView = new ModelAndView("junta/junta_list_p");
			juntas = juntaService.juntas(uuid, true);
			break;
		}
		case ACTUALMENTE: {
			modelAndView = new ModelAndView("junta/junta_list_p");
			juntas = juntaService.juntasActuales(uuid);
			break;
		}
		case HISTORICO: {
			modelAndView = new ModelAndView("junta/junta_list_c");
			juntas = juntaService.juntas(uuid, false);
			break;
		}
		default:
			break;
		}

		List<String> juntaNombs = juntaService.juntaNombs(juntas);
		List<String> empleadoNomCompls = juntaService.empleadoNomCompls(juntas);
		modelAndView.addObject("empleadoNomCompls", empleadoNomCompls);
		modelAndView.addObject("proyectoStatus", proyectoStatus);
		modelAndView.addObject("juntaStatus", juntaStatus);
		modelAndView.addObject("juntaNombs", juntaNombs);
		modelAndView.addObject("proyecto", proyecto);
		modelAndView.addObject("juntas", juntas);

		return modelAndView;
	}

	@PostMapping(value = "/junta/list/json", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<Junta> juntaListJson(@RequestParam(name = "juntaStatus") String juntaStatus,
			@RequestParam(name = "proyectoId") String proyectoId) {
		List<Junta> juntas = new ArrayList<Junta>();
		UUID uuid = UUID.fromString(proyectoId);

		switch (JuntaStatus.valueOf(juntaStatus)) {
		case PENDIENTE: {
			juntas = juntaService.juntas(uuid, true);
			break;
		}
		case ACTUALMENTE: {
			juntas = juntaService.juntasActuales(uuid);
			break;
		}
		case HISTORICO: {
			juntas = juntaService.juntas(uuid, false);
			break;
		}
		default:
			break;
		}

		return juntas;
	}

	@PostMapping(value = "/junta/editar_form")
	public ModelAndView juntaEditarForm(@RequestParam(name = "juntaId") Long juntaId) {
		ModelAndView modelAndView = new ModelAndView("junta/junta_form_edit");
		List<JuntaActivi> actividades = juntaService.actividades(juntaId);
		Junta junta = juntaService.junta(juntaId);
		ProyectoHisto proyectoHisto = catalogoService.proyectoHisto(junta.getProyectoId());

		modelAndView.addObject("j", junta);
		modelAndView.addObject("ph", proyectoHisto);
		modelAndView.addObject("actividades", actividades);

		return modelAndView;
	}

	@PostMapping(value = "/junta/cancelar_form")
	public ModelAndView juntaCancelarForm(@RequestParam(name = "juntaId") Long juntaId,
			@ModelAttribute("empleado") Empleado empleado) {
		ModelAndView modelAndView = new ModelAndView("junta/junta_form_elim");
		Junta junta = juntaService.junta(juntaId);

		modelAndView.addObject("permiso", junta.getJuntaCrea().equals(empleado.getEmpleadoId()));
		modelAndView.addObject("juntaId", juntaId);

		return modelAndView;
	}

	@PostMapping(value = "/junta/cancelar")
	public ModelAndView juntaCancelar(@RequestParam(name = "juntaId") Long juntaId,
			@ModelAttribute("empleado") Empleado empleado) {
		ModelAndView modelAndView = new ModelAndView("junta/junta_result");
		Junta junta = juntaService.junta(juntaId);

		if (junta.getJuntaCrea().equals(empleado.getEmpleadoId())) {
			juntaService.juntaCancelar(junta);
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "ELIMINADO");
			modelAndView.addObject("msgText", "Se canceló la junta.");
			modelAndView.addObject("js",
					"limpiarModalIr('proyecto/resume/" + junta.getProyectoId() + "', '#modalInfo');");
		} else {
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "No se tiene el permiso para cancelar.");
			modelAndView.addObject("js", "$('#modalInfo').hide();");
		}

		return modelAndView;
	}

	@RequestMapping(value = "/junta/resume/{juntaId}", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView juntaResumen(@PathVariable("juntaId") Long juntaId,
			@RequestParam(required = false, name = "juntaStatus") String juntaStatus,
			@RequestParam(required = false, name = "proyectoStatus") String proyectoStatus) {
		ModelAndView modelAndView = new ModelAndView("junta/junta_resumen");
		Junta junta = juntaService.junta(juntaId);
		Proyecto proyecto = catalogoService.proyecto(junta.getProyectoId());
		List<JuntaActivi> actividades = juntaService.actividades(juntaId);

		if (junta.getMinutaId() != null) {
			modelAndView.addObject("minuta", catalogoService.minuta(junta.getMinutaId()));
			byte[] body = minutaService.generarMinutaResumenPDF(minutaService.minuta(junta.getMinutaId()));
			modelAndView.addObject("dataPdf", Base64.getEncoder().encodeToString(body));

		}

		modelAndView.addObject("junta", junta);
		modelAndView.addObject("pro", proyecto);
		modelAndView.addObject("actividades", actividades);
		modelAndView.addObject("proyectoStatus", proyectoStatus);
		modelAndView.addObject("juntaStatus", juntaStatus);

		return modelAndView;
	}

	@PostMapping("/junta/list/actuales")
	public ModelAndView juntaListActuales() {
		ModelAndView modelAndView = new ModelAndView("junta/junta_list_a");
		List<Junta> juntas = new ArrayList<Junta>();

		juntas = juntaService.juntasActuales();

		List<String> juntaNombs = juntaService.juntaNombs(juntas);
		List<String> empleadoNomCompls = juntaService.empleadoNomCompls(juntas);
		modelAndView.addObject("empleadoNomCompls", empleadoNomCompls);
		modelAndView.addObject("juntaNombs", juntaNombs);
		modelAndView.addObject("juntas", juntas);

		return modelAndView;
	}

	@PostMapping(value = "/junta/list/json/actuales", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<Junta> juntaListJsonActuales() {
		List<Junta> juntas = new ArrayList<Junta>();

		juntas = juntaService.juntasActuales();

		return juntas;
	}

	@PostMapping("/junta/historicos")
	public ModelAndView juntaHistoricos(@RequestParam(name = "proyectoId") UUID proyectoId) {
		ModelAndView modelAndView = new ModelAndView("junta/junta_historicos");
		List<Junta> juntas = new ArrayList<Junta>();
		Alta alta = null;
		Documento documento = null;
		List<Documento> preDocs = new ArrayList<Documento>();
		List<Item> items = new ArrayList<Item>();
		List<List<Documento>> posDocs = new ArrayList<List<Documento>>();

		Proyecto proyecto = catalogoService.proyecto(proyectoId);

		if (proyecto != null) {
			alta = proyectoPreService.altaProyectoId(proyectoId);
			juntas = juntaService.juntas(proyectoId);
			documento = documentoService.sowProyectoId(proyectoId);
			preDocs = documentoService.preDocs(proyectoId);
			if (documento != null)
				items = catalogoService.items(documento.getDocumentoId());
			posDocs = documentoService.posDocs(proyectoId);
		} else
			alta = proyectoPreService.alta(proyectoId);

		modelAndView.addObject("juntas", juntas);
		modelAndView.addObject("proyecto", proyecto);
		modelAndView.addObject("alta", alta);
		modelAndView.addObject("documentoSow", documento);
		modelAndView.addObject("documentoSowItemNos", catalogoService.itemNos(items));
		modelAndView.addObject("preDocs", preDocs);
		modelAndView.addObject("posDocsNo", documentoService.posDocsNo(posDocs));
		modelAndView.addObject("minutaConsecutivo", catalogoService.minutaConsecutivo(proyectoId));

		return modelAndView;
	}

	@PostMapping(value = "/junta/evadir_form")
	public ModelAndView juntaEvadirForm(@RequestParam(name = "proyectoHistoId") Long proyectoHistoId,
			@RequestParam(name = "flujoId") Short flujoId, @ModelAttribute("empleado") Empleado empleado) {
		ModelAndView modelAndView = new ModelAndView("junta/junta_form_evadir");

		modelAndView.addObject("proyectoHistoId", proyectoHistoId);
		modelAndView.addObject("flujoId", flujoId);
		modelAndView.addObject("flujo", catalogoService.flujo(flujoId));

		return modelAndView;
	}

	@PostMapping("/junta/evadir")
	public ModelAndView juntaEvadir(@RequestParam(required = false, name = "proyectoHistoId") Long proyectoHistoId,
			@RequestParam(required = false, name = "flujoId") Short flujoId,
			@RequestParam(required = false, name = "juntaObje") String juntaObje,
			@ModelAttribute("empleado") Empleado empleado) {

		ProyectoHisto proyectoHisto = catalogoService.proyectoHisto(proyectoHistoId);
		ModelAndView modelAndView = new ModelAndView("junta/junta_result");
		Flujo flujo = catalogoService.flujo(flujoId);
		Junta junta = new Junta();
		Minuta minuta = new Minuta();

		try {
//
			junta.setJuntaId(null);
			junta.setProyectoId(proyectoHisto.getProyectoId());
			junta.setJuntaCrea(empleado.getEmpleadoId());
			junta.setJuntaNomb(flujo.getFlujoNomb());
			junta.setJuntaCon(flujo.getFlujoOrd());
			junta.setJuntaDurac(0);
			junta.setJuntaFecha(new Date());
			junta.setJuntaFechLong(Long.valueOf(date_lo.format(new Date())));
			junta.setJuntaCreaLong(Long.valueOf(date_lo.format(new Date())));
			junta.setJuntaIni(null);
			junta.setJuntaFin(null);
			junta.setJuntaMeetingId(null);
			junta.setJuntaObje(juntaObje);
			junta.setJuntaAct(true);
			junta.setJuntaStatus(JuntaStatus.EVADIDA.toString());
			junta.setJuntaActivis(null);
			junta.setFlujoId(flujoId);

			minuta.setMinutaId(null);
			minuta.setProyectoId(proyectoHisto.getProyectoId());
//			minuta.setJuntaId(juntaId);
//			minuta.setMinutaPlannerId(minutaPlannerId);
//			minuta.setMinutaDepositId(minutaDepositId);
			minuta.setMinutaCon(flujo.getFlujoOrd());
			minuta.setMinutaCrea(empleado.getEmpleadoId());
			minuta.setMinutaNomb(flujo.getFlujoNomb());
			minuta.setMinutaDurac(0);
			minuta.setMinutaFecha(new Date());
			minuta.setMinutaFechLong(Long.valueOf(date_lo.format(new Date())));
			minuta.setMinutaCreaLong(Long.valueOf(date_lo.format(new Date())));
			minuta.setMinutaIni(null);
			minuta.setMinutaFin(null);
			minuta.setMinutaObs(juntaObje);
			minuta.setMinutaObj(null);
			minuta.setMinutaAct(true);
			minuta.setFlujoId(flujoId);

			junta = juntaService.juntaEvadirGuardar(junta, minuta, proyectoHisto);
			juntaService.correoEvadirJunta(junta, flujo);

			modelAndView.addObject("junta", junta);
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "EVADIDA");
			modelAndView.addObject("pdf", false);
			modelAndView.addObject("msgText", "Se evadio la junta.");
			modelAndView.addObject("js",
					"limpiarModalIr('proyecto/resume/" + proyectoHisto.getProyectoId() + "', '#modalInfo');");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "Error al guardar.");
			modelAndView.addObject("js", "$('#modalGran').hide();");
		}
//
		return modelAndView;
	}

}
