/**
 * 
 */
package com.sictel.gestion.proyecto.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Controller
public class ErrorController {
	@RequestMapping(value = "/error", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView renderErrorPage(HttpServletRequest httpRequest) {

		ModelAndView errorPage = new ModelAndView("error/error");
		String error = "";
		String msg = "";
		int httpErrorCode = getErrorCode(httpRequest);

		switch (httpErrorCode) {
		case 400: {
			error = "Http Error: 400.";
			msg = "Solicitud no procesada.";
			break;
		}
		case 401: {
			error = "Http Error: 401.";
			msg = "Acceso prohibido.";
			break;
		}
		case 404: {
			error = "Http Error: 404.";
			msg = "Recurso no encontrado.";
			break;
		}
		case 403: {
			error = "Http Error: 403.";
			msg = "No tiene permisos para acceder a esta aplicación.";
			break;
		}
		case 500: {
			error = "Http Error: 500.";
			msg = "Error interno en el servidor.";
			break;
		}
		}
		errorPage.addObject("msg", msg);
		errorPage.addObject("error", error);
		return errorPage;
	}

	private int getErrorCode(HttpServletRequest httpRequest) {
		try {
			return (Integer) httpRequest.getAttribute("jakarta.servlet.error.status_code");
		} catch (Exception e) {
			return 0;
		}
	}
}
