/**
 * 
 */
package com.sictel.gestion.proyecto.web.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.enu.EmpleadoTipo;
import com.sictel.gestion.proyecto.business.service.CatalogoService;
import com.sictel.gestion.proyecto.business.service.ProyectoService;

/**
 * 
 */
@Controller
@SessionAttributes({ "empleado" })
public class AdminController {

	@Autowired
	ProyectoService proyectoService;

	@Autowired
	CatalogoService catalogoService;

	@PostMapping("/admin/reasignacion/busqueda")
	public ModelAndView adminReasignacionBusqueda() {
		ModelAndView modelAndView = new ModelAndView("admin/reasignacion_cat_form");

		List<Empleado> empleados = catalogoService.proyectoResponsables();
//		List<Empleado> empleados = catalogoService.empleados(EmpleadoTipo.RESPONSABLE, true);
//		empleados.addAll(catalogoService.empleados(EmpleadoTipo.AMBAS, true));

		modelAndView.addObject("empleados", empleados);
		return modelAndView;
	}

	@PostMapping("/admin/reasignacion/proyecto/list")
	public ModelAndView adminReasignacionProyectoList(@RequestParam(name = "empleadoId") String empleadoId) {
		ModelAndView modelAndView = new ModelAndView("admin/reasignacion_pro_list");
		List<Proyecto> proyectos = null;

		proyectos = proyectoService.proyectosResponsable(empleadoId);

		modelAndView.addObject("proyectos", proyectos);
		return modelAndView;
	}

	@PostMapping("/admin/reasignacion/proyecto/cancelar_form")
	public ModelAndView adminReasignacionProyectoCancelarForm(@RequestParam(name = "proyectoId") String proyectoId) {
		ModelAndView modelAndView = new ModelAndView("admin/reasignacion_form_elim");

		List<Empleado> empleados = catalogoService.empleados(EmpleadoTipo.AMBAS, true);
		List<Empleado> empleados_r = catalogoService.empleados(EmpleadoTipo.RESPONSABLE, true);
		empleados_r.addAll(empleados);

		modelAndView.addObject("empleados_r", empleados_r);
		modelAndView.addObject("uuid", proyectoId);

		return modelAndView;
	}

	@PostMapping("/admin/reasignacion/proyecto/cancelar")
	public ModelAndView adminReasignacionProyectoCancelar(@RequestParam(name = "proyectoId") String proyectoId,
			@RequestParam(name = "empleadoId") String empleadoId) {
		ModelAndView modelAndView = new ModelAndView("proyecto/proyecto_result");
		UUID uuid = UUID.fromString(proyectoId);

		Proyecto proyecto = proyectoService.proyectoReasignar(uuid, empleadoId);

		if (proyecto != null) {
			proyectoService.proyectoCancelar(proyecto);
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "REASIGNADO");
			modelAndView.addObject("msgText", "Se elimino el proyecto y su historico.");
			modelAndView.addObject("js", "limpiarModalIr('admin/reasignacion/busqueda', '#modalInfo');");
		} else {
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "Error en el sistema.");
			modelAndView.addObject("js", "$('#modalInfo').hide();");
		}

		return modelAndView;
	}

}
