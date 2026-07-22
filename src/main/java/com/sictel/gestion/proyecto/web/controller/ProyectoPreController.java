/**
 * 
 */
package com.sictel.gestion.proyecto.web.controller;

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

import com.sictel.gestion.proyecto.business.dto.ProyectoPre;
import com.sictel.gestion.proyecto.business.dto.ResultDualString;
import com.sictel.gestion.proyecto.business.dto.ResultInfo;
import com.sictel.gestion.proyecto.business.entitie.Alta;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Responsable;
import com.sictel.gestion.proyecto.business.enu.EmpleadoTipo;
import com.sictel.gestion.proyecto.business.enu.ProyectoStatus;
import com.sictel.gestion.proyecto.business.service.CatalogoService;
import com.sictel.gestion.proyecto.business.service.ProyectoPreService;

/**
 * 
 */
@Controller
@SessionAttributes({ "empleado" })
public class ProyectoPreController {

	@Autowired
	ProyectoPreService proyectoPreService;

	@Autowired
	CatalogoService catalogoService;

	@PostMapping("/responsable/list")
	public ModelAndView responsableList() {
		ModelAndView modelAndView = new ModelAndView("responsable/responsable_list");

		List<Responsable> reponsables = catalogoService.responsables();
		modelAndView.addObject("reponsables", reponsables);

		return modelAndView;
	}

	@PostMapping(value = "/responsable/cancelar_form")
	public ModelAndView adminExpedienteEditarForm(@RequestParam(name = "responsableId") String responsableId,
			@ModelAttribute("empleado") Empleado empleado) {
		ModelAndView modelAndView = new ModelAndView("responsable/responsable_form_elim");
		modelAndView.addObject("permiso", true);
		modelAndView.addObject("responsableId", responsableId);

		return modelAndView;
	}

	@PostMapping(value = "/responsable/cancelar")
	public ModelAndView aproyectoCancelar(@RequestParam(name = "responsableId") String responsableId) {
		ModelAndView modelAndView = new ModelAndView("responsable/responsable_result");

		Responsable responsable = catalogoService.responsableCancelar(responsableId);

		if (responsable != null) {
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "ELIMINADO");
			modelAndView.addObject("msgText", "Se elimino el responsable.");
			modelAndView.addObject("js", "limpiarModalIr('responsable/list', '#modalInfo');");
		} else {
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "No se ha eliminado el responsable.");
			modelAndView.addObject("js", "$('#modalInfo').hide();");
		}

		return modelAndView;
	}

	@PostMapping("/proyecto/pre/form")
	public ModelAndView proyectoForm() {
		ModelAndView modelAndView = new ModelAndView("proyectopre/proyecto_pre_form");

		List<String> cargos = catalogoService.cargos();
		List<Empleado> empleados = catalogoService.empleados(EmpleadoTipo.AMBAS, true);
		List<Empleado> empleados_p = catalogoService.empleados(EmpleadoTipo.PARTICIPANTE, true);
		List<Empleado> empleados_r = catalogoService.empleados(EmpleadoTipo.RESPONSABLE, true);
		List<Responsable> responsables = catalogoService.responsables();
		empleados_p.addAll(empleados);
		empleados_r.addAll(empleados);
		List<ResultDualString> emails = catalogoService.emails();
		List<String> pms = catalogoService.altaCat(Short.valueOf("700"));
		modelAndView.addObject("responsables", responsables);
		modelAndView.addObject("empleados_p", empleados_p);
		modelAndView.addObject("empleados_r", empleados_r);
		modelAndView.addObject("cargos", cargos);
		modelAndView.addObject("emails", emails);
		modelAndView.addObject("pms", pms);
		modelAndView.addObject("vendedores", catalogoService.altaCat(Short.valueOf("800")));
		modelAndView.addObject("areas", catalogoService.altaCat(Short.valueOf("1000")));
		modelAndView.addObject("centros", catalogoService.altaCat(Short.valueOf("1100")));
		modelAndView.addObject("operas", catalogoService.altaCat(Short.valueOf("1200")));

		return modelAndView;
	}

	@PostMapping("/proyecto/pre/guardar")
	public ModelAndView proyectoGuardar(@RequestParam(required = false, name = "proyectoStat") String proyectoStat,
			@RequestParam(required = false, name = "proyectoNomb") String proyectoNomb,
			@RequestParam(required = false, name = "proyectoEmis") String proyectoEmis,
			@RequestParam(required = false, name = "proyectoClie") String proyectoClie,
			@RequestParam(required = false, name = "proyectoDesc") String proyectoDesc,
			@RequestParam(required = false, name = "proyectoAsig") String proyectoAsig,
			@RequestParam(required = false, name = "proyectoVede") String proyectoVede,
			@RequestParam(required = false, name = "proyectoDura") String proyectoDura,
			@RequestParam(required = false, name = "proyectoArea") String proyectoArea,
			@RequestParam(required = false, name = "proyectoCeCos") String proyectoCeCos,
			@RequestParam(required = false, name = "proyectoOper") String proyectoOper,
			@RequestParam(required = false, name = "proyectoMonto") String proyectoMonto,
			@RequestParam(required = false, name = "proyectoFaMo") String proyectoFaMo,
			@RequestParam(required = false, name = "proyectoFaFe") @DateTimeFormat(pattern = "yyyy-MM-dd") Date proyectoFaFe,
			@RequestParam(required = false, name = "proyectoFaEm") Integer proyectoFaEm,
			@RequestParam(required = false, name = "proyectoDiaCr") Integer proyectoDiaCr,
			@RequestParam(required = false, name = "proyectoCobr") String proyectoCobr,
			@RequestParam(required = false, name = "proyectoFiAp") String proyectoFiAp,
			@RequestParam(required = false, name = "proyectoPrev") String proyectoPrev,
			@RequestParam(required = false, name = "proyectoFaPo") String proyectoFaPo,
			@RequestParam(required = false, name = "proyectoResp") String proyectoResp,
			@RequestParam(required = false, name = "participante") String[] participante,
			@ModelAttribute("empleado") Empleado empleado) {

		ModelAndView modelAndView = new ModelAndView("proyectopre/proyecto_pre_form_result");
		ProyectoPre proyectoPre = new ProyectoPre();

		proyectoPre.setProyectoStat(proyectoStat.trim());
		proyectoPre.setProyectoNomb(proyectoNomb.trim());
		proyectoPre.setProyectoEmis(proyectoEmis.trim());
		proyectoPre.setProyectoClie(proyectoClie.trim());
		proyectoPre.setProyectoDesc(proyectoDesc.trim());
		proyectoPre.setProyectoAsig(proyectoAsig.trim());
		proyectoPre.setProyectoVede(proyectoVede.trim());
		proyectoPre.setProyectoDura(proyectoDura.trim());
		proyectoPre.setProyectoArea(proyectoArea.trim());
		proyectoPre.setProyectoCeCos(proyectoCeCos.trim());
		proyectoPre.setProyectoOper(proyectoOper.trim());
		proyectoPre.setProyectoMonto(proyectoMonto.trim());
		proyectoPre.setProyectoFaMo(proyectoFaMo.trim());
		proyectoPre.setProyectoFaFe(proyectoFaFe);
		proyectoPre.setProyectoFaEm(proyectoFaEm);
		proyectoPre.setProyectoDiaCr(proyectoDiaCr);
		proyectoPre.setProyectoCobr(proyectoCobr.trim());
		proyectoPre.setProyectoFiAp(proyectoFiAp.trim());
		proyectoPre.setProyectoPrev(proyectoPrev.trim());
		proyectoPre.setProyectoFaPo(proyectoFaPo.trim());

		try {

			Alta alta = proyectoPreService.proyectoPreGuardar(proyectoPre, empleado.getEmpleadoId(), proyectoResp,
					participante);
			modelAndView.addObject("alta", alta);
			alta = proyectoPreService.alta(alta.getAltaId());
			byte[] body = proyectoPreService.generarProyectoPreXml(alta);
			proyectoPreService.correoAltaProyecto(alta, body);
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgText", "Error al guardar.");
		}

		return modelAndView;
	}

	@PostMapping(value = "/proyecto/pre/obtenerId", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResultInfo proyectoPreObtenerID() {
		ResultInfo resultInfo = new ResultInfo();
		Integer result = proyectoPreService.obtenerIDs();

		if (result >= 0) {
			resultInfo.setVal(String.format("CREA, se crearon %d grupos.", result));
			resultInfo.setError(false);
		} else {
			resultInfo.setVal("ERROR, al tratar de valo");
			resultInfo.setError(true);
		}

		return resultInfo;
	}

	@PostMapping("/proyecto/pre/list")
	public ModelAndView proyectoList(@RequestParam(name = "proyectoStatus") String proyectoStatus) {
		ModelAndView modelAndView = null;
		List<ProyectoPre> altas = new ArrayList<ProyectoPre>();
		proyectoPreService.obtenerIDs();

		switch (ProyectoStatus.valueOf(proyectoStatus)) {
		case ACTIVO: {
			altas = proyectoPreService.altas(proyectoStatus, true);
			modelAndView = new ModelAndView("proyectopre/proyecto_pre_list");
			break;
		}
		default:
			break;
		}

		modelAndView.addObject("altas", altas);

		return modelAndView;
	}

	@GetMapping(value = "/proyecto/pre/xlsx/{altaId}", produces = "application/vnd.ms-excel")
	@ResponseBody
	public HttpEntity<byte[]> juntaResumenPDF(@PathVariable("altaId") UUID altaId,
			@RequestParam(required = true, name = "dispo") String dispo) {
		String nombreArch = proyectoPreService.nombreArch(altaId);
		byte[] body = new byte[8];

		HttpHeaders header = new HttpHeaders();
		header.setContentType(MediaType.parseMediaType("application/vnd.ms-excel"));
		header.set(HttpHeaders.CONTENT_DISPOSITION, dispo.concat("; filename=\"" + nombreArch + "\""));

		body = proyectoPreService.generarProyectoPreXml(proyectoPreService.alta(altaId));

		return new HttpEntity<byte[]>(body, header);
	}

}
