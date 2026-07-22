/**
 * 
 */
package com.sictel.gestion.proyecto.web.controller;

import java.time.Year;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

import com.sictel.gestion.proyecto.business.dto.ResultInfo;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.service.AdService;
import com.sictel.gestion.proyecto.business.service.CatalogoService;
import com.sictel.gestion.proyecto.business.service.CorreoService;
import com.sictel.gestion.proyecto.business.service.ProyectoPreService;
import com.sictel.gestion.proyecto.business.service.ProyectoService;

/**
 * 
 */
@Controller
@SessionAttributes({ "adId", "empleado" })
public class DashboardController {

	@Autowired
	ProyectoService proyectoService;

	@Autowired
	ProyectoPreService proyectoPreService;

	@Autowired
	CatalogoService catalogoService;

	@Autowired
	CorreoService correoService;

	@Autowired
	AdService adService;

	@GetMapping("/dashboard")
	public ModelAndView dashboard(Model model, @RequestParam(required = false, name = "proyectoId") String proyectoId) {
		ModelAndView modelAndView = new ModelAndView("dashboard/dashboard");

		UserDetails userSec = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userCorreo = userSec.getUsername().toUpperCase();
		Empleado empleado = catalogoService.empleado(userCorreo);

		model.addAttribute("empleado", empleado);
		modelAndView.addObject("js", "initSwitchMode();htmlIr('dashboard/info');obtenerJson_log('ad/sincro');");
		if (proyectoId != null)
			modelAndView.addObject("js", "initSwitchMode();htmlIr('proyecto/resume/" + proyectoId + "');");
		modelAndView.addObject("noJun", catalogoService.juntasActualesNo());
		modelAndView.addObject("noDocPens", catalogoService.documentosPendientesNo());
//		correoService.testParti();
		if (empleado == null) {
			modelAndView = new ModelAndView("error/error");
			modelAndView.addObject("msg", "Http Error: 403.");
			modelAndView.addObject("error", "No tiene permisos para acceder a esta aplicación.");
		}

		return modelAndView;
	}

	@PostMapping("/dashboard/info")
	public ModelAndView dashboardInfo() {
		ModelAndView modelAndView = new ModelAndView("dashboard/dashboard_dash");
		short año = (short) Year.now().getValue();
		modelAndView.addObject("proyActivoNo", proyectoService.proysActivos());
		modelAndView.addObject("proyTermiaNo", proyectoService.proysEliminados());
		modelAndView.addObject("proyZombieNo", proyectoService.proyectosZombies().size());
		modelAndView.addObject("proyPresolNo", proyectoPreService.proysActivos());
		modelAndView.addObject("año", año);

		return modelAndView;
	}

	@PostMapping(value = "/ad/sincro", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResultInfo adSincro() {
		adService.sincronizarAD();

		ResultInfo resultInfo = new ResultInfo();
		resultInfo.setError(false);

		return resultInfo;
	}

}
