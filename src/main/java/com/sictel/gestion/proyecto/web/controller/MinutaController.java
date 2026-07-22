/**
 * 
 */
package com.sictel.gestion.proyecto.web.controller;

import java.sql.Time;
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

import com.sictel.gestion.proyecto.business.entitie.Acuerdo;
import com.sictel.gestion.proyecto.business.entitie.Agenda;
import com.sictel.gestion.proyecto.business.entitie.Asistente;
import com.sictel.gestion.proyecto.business.entitie.AsistenteId;
import com.sictel.gestion.proyecto.business.entitie.Compromiso;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Minuta;
import com.sictel.gestion.proyecto.business.entitie.MinutaActivi;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.enu.FlujoTipo;
import com.sictel.gestion.proyecto.business.service.CatalogoService;
import com.sictel.gestion.proyecto.business.service.MinutaService;
import com.sictel.gestion.proyecto.business.service.ProyectoService;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

/**
 * 
 */
@Controller
@SessionAttributes({ "empleado" })
public class MinutaController {

	@Autowired
	CatalogoService catalogoService;

	@Autowired
	MinutaService minutaService;

	@Autowired
	ProyectoService proyectoService;

	SimpleDateFormat date_lo = GestionProyectoConfig.CONFIG_FORMAT_DATE_LO;
	SimpleDateFormat date_in = new SimpleDateFormat("yyyy-MM-dd");

	@PostMapping("/minuta/acuerdo/form")
	public ModelAndView minutaAcuerdoForm() {
		ModelAndView modelAndView = new ModelAndView("minuta/minuta_acuerdo_from");

		modelAndView.addObject("hoy", new Date());

		return modelAndView;
	}

	@PostMapping("/minuta/compro/form")
	public ModelAndView minutaCompromisoForm(@RequestParam(name = "proyectoId") String proyectoHistoId) {
		ModelAndView modelAndView = new ModelAndView("minuta/minuta_compro_from");

		Proyecto proyecto = catalogoService.proyecto(UUID.fromString(proyectoHistoId));
		modelAndView.addObject("proyecto", proyecto);
		modelAndView.addObject("hoy", new Date());

		return modelAndView;
	}

	@PostMapping("/minuta/guardar")
	public ModelAndView minutaGuardar(@RequestParam(required = false, name = "proyectoId") UUID proyectoId,
			@RequestParam(required = false, name = "minutaId") Long minutaId,
			@RequestParam(required = false, name = "juntaId") Long juntaId,
			@RequestParam(required = false, name = "minutaNomb") String minutaNomb,
			@RequestParam(required = false, name = "minutaFecha") @DateTimeFormat(pattern = "yyyy-MM-dd") Date minutaFecha,
			@RequestParam(required = false, name = "minutaIni") @DateTimeFormat(pattern = "HH:mm") Date minutaIni,
			@RequestParam(required = false, name = "minutaFin") @DateTimeFormat(pattern = "HH:mm") Date minutaFin,
			@RequestParam(required = false, name = "minutaObj") String minutaObj,
			@RequestParam(required = false, name = "minutaObs") String minutaObs,
			@RequestParam(required = false, name = "puntosTexts") String[] puntosTexts,
			@RequestParam(required = false, name = "puntosIds") Long[] puntosIds,
			@RequestParam(required = false, name = "agendaTexts") String[] agendaTexts,
			@RequestParam(required = false, name = "agendaIds") Long[] agendaIds,
			@RequestParam(required = false, name = "participante") String[] participante,
			@RequestParam(required = false, name = "participanteCargo") String[] participanteCargo,
			@RequestParam(required = false, name = "acTipo") String[] acTipo,
			@RequestParam(required = false, name = "acTxt") String[] acTxt,
			@RequestParam(required = false, name = "acIni") String[] acIni,
			@RequestParam(required = false, name = "acFin") String[] acFin,
			@RequestParam(required = false, name = "acRep") String[] acRep,
			@ModelAttribute("empleado") Empleado empleado) {

		ModelAndView modelAndView = new ModelAndView("minuta/minuta_result");
		List<Asistente> asistentes = new ArrayList<Asistente>();
		List<MinutaActivi> minutaActivis = new ArrayList<MinutaActivi>();
		List<Agenda> agendas = new ArrayList<Agenda>();
		List<Compromiso> compromisos = new ArrayList<Compromiso>();
		List<Acuerdo> acuerdos = new ArrayList<Acuerdo>();
		Minuta minuta = new Minuta();

		Proyecto proyecto = catalogoService.proyectoSolo(proyectoId);

		try {

			minuta.setMinutaId(minutaId);
			minuta.setProyectoId(proyectoId);
			minuta.setJuntaId(juntaId);
//			minuta.setMinutaPlannerId(minutaPlannerId);
//			minuta.setMinutaDepositId(minutaDepositId);
			minuta.setMinutaCon(catalogoService.minutaConsecutivo(proyectoId));
			minuta.setFlujoId(catalogoService.juntaFlujo(FlujoTipo.JUN.toString(), minuta.getMinutaCon()).getFlujoId());
			minuta.setMinutaCrea(empleado.getEmpleadoId());
			minuta.setMinutaNomb(minutaNomb);
			minuta.setMinutaDurac(Long.valueOf((minutaFin.getTime() - minutaIni.getTime()) / 1000).intValue());
			minuta.setMinutaFecha(minutaFecha);
			minuta.setMinutaFechLong(Long.valueOf(date_lo.format(minutaFecha)));
			minuta.setMinutaCreaLong(Long.valueOf(date_lo.format(new Date())));
			minuta.setMinutaIni(new Time(minutaIni.getTime()));
			minuta.setMinutaFin(new Time(minutaFin.getTime()));
			minuta.setMinutaObs(minutaObs);
			minuta.setMinutaObj(minutaObj);
//			minuta.setMinutaAct(minutaAct);

			if (participante != null) {
				for (int i = 0; i < participante.length; i++) {
					AsistenteId asistenteId = new AsistenteId();
					asistenteId.setEmpleadoId(participante[i]);
					asistenteId.setMinutaId(minutaId);
					asistentes.add(new Asistente(asistenteId, empleado.getEmpleadoId(),
							participanteCargo.length == 0 ? null : participanteCargo[i], true, true));
				}
			}

			if (agendaTexts != null) {
				for (int i = 0; i < agendaTexts.length; i++) {
					Agenda agenda = new Agenda();
					agenda.setActividadAct(true);
					agenda.setActividadFechLong(minuta.getMinutaCreaLong());
					agenda.setActividadId(agendaIds.length == 0 ? null : agendaIds[i]);
					agenda.setActividadOrd(Integer.valueOf(i + 1).shortValue());
					agenda.setActividadText(agendaTexts[i]);
					agenda.setMinutaId(minutaId);
					agendas.add(agenda);
				}
			}

			if (puntosTexts != null) {
				for (int i = 0; i < puntosTexts.length; i++) {
					MinutaActivi minutaActivi = new MinutaActivi();
					minutaActivi.setActividadAct(true);
					minutaActivi.setActividadFechLong(minuta.getMinutaCreaLong());
					minutaActivi.setActividadId(puntosIds.length == 0 ? null : puntosIds[i]);
					minutaActivi.setActividadOrd(Integer.valueOf(i + 1).shortValue());
					minutaActivi.setActividadText(puntosTexts[i]);
					minutaActivi.setMinutaId(minutaId);
					minutaActivis.add(minutaActivi);
				}
			}

			if (acTipo != null) {
				for (int i = 0; i < acTipo.length; i++) {
					if (acTipo[i].equals("A")) {
						Acuerdo acuerdo = new Acuerdo();
						acuerdo.setAcuerdoAct(true);
						acuerdo.setAcuerdoFechLong(minuta.getMinutaCreaLong());
						acuerdo.setAcuerdoId(null);
						acuerdo.setAcuerdoOrd(Integer.valueOf(i + 1).shortValue());
						acuerdo.setAcuerdoText(acTxt[i]);
						acuerdo.setMinutaId(minutaId);
						acuerdos.add(acuerdo);
					} else {
						Compromiso compromiso = new Compromiso();
						compromiso.setCompromisoAct(true);
						compromiso.setCompromisoFechLong(minuta.getMinutaCreaLong());
						if (acFin[i] != null)
							compromiso.setCompromisoFin(date_in.parse(acFin[i]));
						compromiso.setCompromisoId(null);
						if (acIni[i] != null)
							compromiso.setCompromisoIni(date_in.parse(acIni[i]));
						compromiso.setCompromisoOrd(Integer.valueOf(i + 1).shortValue());
						if (acRep[i] != null)
							compromiso.setCompromisoResp(acRep[i]);
						compromiso.setCompromisoTaskId(null);
						compromiso.setCompromisoText(acTxt[i]);
						compromiso.setMinutaId(minutaId);
						compromisos.add(compromiso);
					}
				}
			}

			minutaService.validarTeam(proyecto);
			minutaService.validarCanal(proyecto);
			minutaService.validarPlanner(proyecto);
			minutaService.guardar(minuta, asistentes, minutaActivis, agendas, compromisos, acuerdos, proyecto);
			minutaService.correoAltaMinuta(minuta);

			modelAndView.addObject("minuta", minuta);
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "CREADA");
			modelAndView.addObject("pdf", true);
			modelAndView.addObject("msgText", "Se creo la minuta solicitada.");
			modelAndView.addObject("js", "limpiarModalIr('junta/resume/" + juntaId + "', '#modalInfo');");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "Error al guardar.");
			modelAndView.addObject("js", "$('#modalGran').hide();");
		}

		return modelAndView;
	}

	@GetMapping(value = "/minuta/resume/pdf/{minutaId}", produces = MediaType.APPLICATION_PDF_VALUE)
	@ResponseBody
	public HttpEntity<byte[]> juntaResumenPDF(@PathVariable("minutaId") Long minutaId,
			@RequestParam(required = true, name = "dispo") String dispo) {
		String nombreArch = minutaService.nombreArch(minutaId);
		byte[] body = new byte[8];

		HttpHeaders header = new HttpHeaders();
		header.setContentType(MediaType.APPLICATION_PDF);
		header.set(HttpHeaders.CONTENT_DISPOSITION, dispo.concat("; filename=\"" + nombreArch + "\""));

		body = minutaService.generarMinutaResumenPDF(minutaService.minuta(minutaId));

		return new HttpEntity<byte[]>(body, header);
	}

}
