/**
 * 
 */
package com.sictel.gestion.proyecto.web.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

import com.sictel.gestion.proyecto.business.dto.ResultDualString;
import com.sictel.gestion.proyecto.business.dto.ResultInfo;
import com.sictel.gestion.proyecto.business.entitie.Ad;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Responsable;
import com.sictel.gestion.proyecto.business.enu.EmpleadoTipo;
import com.sictel.gestion.proyecto.business.service.AdService;
import com.sictel.gestion.proyecto.business.service.CatalogoService;

/**
 * 
 */
@Controller
@SessionAttributes({ "adId", "empleado" })
public class CatalogoController {

	@Autowired
	CatalogoService catalogoService;

	@Autowired
	AdService adService;

	@PostMapping(value = "/catalogo/ad/obtener", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public Empleado adminCatalogoAdObtener(@RequestParam(name = "test") String test) {
		Empleado empleado = null;

		Ad ad = adService.obtenerPorEmail(test);
		if (ad != null && ad.getAdAct()) {
			empleado = new Empleado();
			empleado.setEmpleadoAct(ad.getAdAct());
			empleado.setEmpleadoEmail(ad.getAdEmail());
			empleado.setEmpleadoId(ad.getAdId());
			empleado.setEmpleadoNomCompl(ad.getAdNomb());
			empleado.setEmpleadoTel(ad.getAdTel());
		}

		return empleado;
	}

	@PostMapping(value = "/catalogo/ad/consultar", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public Responsable adminCatalogoAdConsultar(@RequestParam(name = "test") String test) {
		Responsable responsable = null;

		Ad ad = adService.obtenerPorEmail(test);
		if (ad != null && ad.getAdAct()) {
			responsable = new Responsable();
			responsable.setResponsableEmail(ad.getAdEmail());
			responsable.setResponsableId(ad.getAdId());
			responsable.setResponsableNomCompl(ad.getAdNomb());
			responsable.setResponsableTel(ad.getAdTel());
		}

		return responsable;
	}

	@PostMapping("/catalogo/usuario_form")
	public ModelAndView adminCatalogoEmpleadoForm(@RequestParam(name = "empleadoTipo") String empleadoTipo,
			@RequestParam(name = "list") String list, @RequestParam(name = "modal") String modal) {
		ModelAndView modelAndView = new ModelAndView("catalogo/empleado_form");

		List<Empleado> empleados = catalogoService.empleados(EmpleadoTipo.valueOf(empleadoTipo), true);
		empleados.addAll(catalogoService.empleados(EmpleadoTipo.AMBAS, true));
		List<ResultDualString> emails = catalogoService.emails();
		modelAndView.addObject("empleadoTipo", empleadoTipo);
		modelAndView.addObject("empleados", empleados);
		modelAndView.addObject("emails", emails);
		modelAndView.addObject("list", list);
		modelAndView.addObject("modal", modal);

		return modelAndView;
	}

	@PostMapping(value = "/catalogo/usuario/obtener", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public Empleado adminCatalogoEmpleadoObtener(@RequestParam(required = false, name = "id") String id) {
		Empleado empleado = null;

		empleado = catalogoService.empleado(id);

		return empleado;
	}

	@PostMapping(value = "/catalogo/usuario/guardar", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<ResultDualString> adminCatalogoEmpleadoGuardar(
			@RequestParam(required = false, name = "empleadoId") String empleadoId,
			@RequestParam(name = "empleadoNomCompl") String empleadoNomCompl,
			@RequestParam(name = "empleadoEmail") String empleadoEmail,
			@RequestParam(name = "empleadoTel") String empleadoTel,
			@RequestParam(name = "empleadoAct") Boolean empleadoAct, @RequestParam(name = "rolId") String rolId) {

		Empleado empleado = new Empleado();
		List<ResultDualString> result = null;
		String logrado = null;

		empleado.setEmpleadoTel(empleadoTel);
		empleado.setEmpleadoId(empleadoId);
		empleado.setEmpleadoNomCompl(empleadoNomCompl);
		empleado.setEmpleadoEmail(empleadoEmail);
		empleado.setEmpleadoAct(empleadoAct);
		empleado.setRolId(rolId);

		logrado = catalogoService.empleadoGuardar(empleado);
		if (logrado != null) {
			result = new ArrayList<ResultDualString>();
			List<Empleado> empleados = catalogoService.empleados(EmpleadoTipo.valueOf(rolId), true);
			empleados.addAll(catalogoService.empleados(EmpleadoTipo.AMBAS, true));
			for (Empleado e : empleados) {
				ResultDualString rd = new ResultDualString();
				rd.setId(e.getEmpleadoId());
				rd.setVal("[" + e.getEmpleadoId() + "] " + e.getEmpleadoNomCompl());
				result.add(rd);
			}
		}

		return result;
	}

	@PostMapping(value = "/catalogo/proyecto/existe", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResultInfo adminCatalogoProyectoExiste(@RequestParam(name = "value") String proyectoIden) {
		ResultInfo resultInfo = new ResultInfo();

		if (catalogoService.proyectoIden(proyectoIden)) {
			resultInfo.setError(true);
		} else {
			resultInfo.setError(false);
		}

		return resultInfo;
	}

	@PostMapping("/catalogo/responsable_form")
	public ModelAndView adminCatalogoResponsableForm() {
		ModelAndView modelAndView = new ModelAndView("catalogo/responsable_form");

		List<ResultDualString> emails = catalogoService.emails();
		modelAndView.addObject("emails", emails);

		return modelAndView;
	}

	@PostMapping(value = "/catalogo/responsable/guardar")
	public ModelAndView  adminCatalogoResponsableGuardar(
			@RequestParam(required = false, name = "responsableId") String responsableId,
			@RequestParam(name = "responsableNomCompl") String responsableNomCompl,
			@RequestParam(name = "responsableEmail") String responsableEmail,
			@RequestParam(name = "responsableTel") String responsableTel,
			@RequestParam(name = "responsableAct") Boolean responsableAct, @RequestParam(name = "rolId") String rolId) {
		ModelAndView modelAndView = new ModelAndView("responsable/responsable_result");

		Responsable responsable = new Responsable();
		responsable.setResponsableTel(responsableTel);
		responsable.setResponsableId(responsableId);
		responsable.setResponsableNomCompl(responsableNomCompl);
		responsable.setResponsableEmail(responsableEmail);
		responsable.setResponsableAct(responsableAct);
		responsable.setRolId(rolId);

		responsable = catalogoService.responsableGuardar(responsable);

		if (responsable != null) {
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "ELIMINADO");
			modelAndView.addObject("msgText", "Se agregó el responsable.");
			modelAndView.addObject("js", "limpiarModalIr('responsable/list', '#modalInfo');");
		} else {
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "No se ha creadó el responsable.");
			modelAndView.addObject("js", "$('#modalInfo').hide();");
		}

		return modelAndView;
	}

}
