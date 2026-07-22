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
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.sictel.gestion.proyecto.business.entitie.Documento;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Item;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.service.CatalogoService;
import com.sictel.gestion.proyecto.business.service.DocumentoService;
import com.sictel.gestion.proyecto.business.service.ProyectoPreService;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

/**
 * 
 */
@Controller
@SessionAttributes({ "empleado" })
public class DocumentoController {
//
	@Autowired
	DocumentoService documentoService;

	@Autowired
	ProyectoPreService proyectoPreService;

	@Autowired
	CatalogoService catalogoService;

	SimpleDateFormat date_lo = GestionProyectoConfig.CONFIG_FORMAT_DATE_LO;

	@PostMapping("/documento/form")
	public ModelAndView documentoForm(@RequestParam(name = "documentoId") UUID documentoId,
			@RequestParam(name = "modal") String modal) {
		ModelAndView modelAndView = new ModelAndView("documento/documento_form");

		Documento documento = documentoService.documento(documentoId);
		modelAndView.addObject("modal", modal);
		modelAndView.addObject("documento", documento);

		return modelAndView;
	}

	@PostMapping("/documento/guardar")
	public ModelAndView documentoGuardar(@RequestParam(required = false, name = "documentoId") UUID documentoId,
			@RequestParam(required = false, name = "proyectoId") UUID proyectoId,
			@RequestParam(required = false, name = "documentoCrea") String documentoCrea,
			@RequestParam(required = false, name = "documentoTipo") String documentoTipo,
			@RequestParam(required = false, name = "documentoOrd") Short documentoOrd,
			@RequestParam(required = false, name = "documentoFile") String documentoFile,
			@RequestParam(required = false, name = "proyecto") Proyecto proyecto,
			@RequestParam(required = false, name = "documentoFile") MultipartFile documentoFileMul,
			@RequestParam(required = false, name = "documentoFlu") String documentoFlu,
			@RequestParam(required = false, name = "eta") @DateTimeFormat(pattern = "yyyy-MM-dd") Date eta,
			@RequestParam(required = false, name = "item") String[] item,
			@RequestParam(required = false, name = "itemVal") Long[] itemVal,
			@ModelAttribute("empleado") Empleado empleado) {

		ModelAndView modelAndView = new ModelAndView("documento/documento_result");
		List<Item> items = new ArrayList<Item>();
		Documento documento = new Documento();
		Item ite = new Item();
		Date date = new Date();

		try {

			documento.setDocumentoId(documentoId);
			documento.setProyectoId(proyectoId);
			documento.setDocumentoTipo(documentoTipo);
			documento.setDocumentoOrd(documentoOrd);
			documento.setDocumentoCrea(empleado.getEmpleadoId());
			documento.setDocumentoFecha(date);
			documento.setDocumentoFechaLong(Long.valueOf(date_lo.format(date)));
			documento.setDocumentoFile(documentoFile);
			documento.setDocumentoAct(true);
			documento.setDocumentoFlu(documentoFlu);
			documento.setProyecto(proyecto);
			if (item != null) {
				for (int i = 0; i < item.length; i++) {
					ite = new Item();
					ite.setItem(item[i]);
					ite.setItemAct(true);
					ite.setItemTipo("FACTU_NO");
					ite.setItemVal(itemVal[i] == null ? 0 : itemVal[i]);
					ite.setItemFecha(date);
					ite.setItemFechaLong(Long.valueOf(date_lo.format(date)));
					items.add(ite);
				}
			}
			documento.setItems(items);

			documento = documentoService.documentoGuardar(documento, documentoFileMul);

			modelAndView.addObject("documento", documento);
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "CREADA");
			modelAndView.addObject("pdf", documento.getDocumentoFile() == null ? false : true);
			modelAndView.addObject("msgText", "Se cargo el archivo .");
			modelAndView.addObject("js", "redirigir('dashboard');");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "Error al guardar.");
			modelAndView.addObject("js", "$('#modalGran').hide();");
		}

		return modelAndView;
	}

	@GetMapping(value = "/documento/pdf/{documentoId}", produces = MediaType.APPLICATION_PDF_VALUE)
	@ResponseBody
	public HttpEntity<byte[]> documentoPDF(@PathVariable("documentoId") UUID documentoId,
			@RequestParam(required = true, name = "dispo") String dispo) {
		String nombreArch = documentoService.nombreArch(documentoId);
		byte[] body = new byte[8];

		HttpHeaders header = new HttpHeaders();
		header.setContentType(MediaType.APPLICATION_PDF);
		header.set(HttpHeaders.CONTENT_DISPOSITION, dispo.concat("; filename=\"" + nombreArch + "\""));

		body = documentoService.obtenerDocumentPDF(documentoId);

		return new HttpEntity<byte[]>(body, header);
	}

	@GetMapping("/documento")
	public ModelAndView dashboard(Model model, @RequestParam(required = false, name = "Id") String proyectoId) {
		ModelAndView modelAndView = new ModelAndView("dashboard/dashboard");

		UserDetails userSec = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userCorreo = userSec.getUsername().toUpperCase();
		Empleado empleado = catalogoService.empleado(userCorreo);

		modelAndView.addObject("js", "initSwitchMode();htmlIr('documento/histo/".concat(proyectoId)
				.concat("');obtenerJson_log('ad/sincro');"));
		modelAndView.addObject("noJun", catalogoService.juntasActualesNo());
		modelAndView.addObject("noDocPens", catalogoService.documentosPendientesNo());

		if (empleado == null) {
			modelAndView = new ModelAndView("error/error");
			modelAndView.addObject("msg", "Http Error: 403.");
			modelAndView.addObject("error", "No tiene permisos para acceder a esta aplicación.");
		}

		return modelAndView;
	}

	@PostMapping("/documento/histo/{proyectoId}")
	public ModelAndView proyectoHisto(@PathVariable("proyectoId") UUID proyectoId) {
		ModelAndView modelAndView = new ModelAndView("documento/documento_histo");
		Proyecto proyecto = null;

		proyecto = catalogoService.proyecto(proyectoId);
		modelAndView.addObject("proyecto", proyecto);

		return modelAndView;
	}

	@PostMapping("/documento/orden/compra/form")
	public ModelAndView documentoOcForm(@RequestParam(name = "proyectoId") UUID proyectoId,
			@RequestParam(name = "modal") String modal) {
		ModelAndView modelAndView = new ModelAndView("documento/documento_oc_form");

		Proyecto proyecto = catalogoService.proyecto(proyectoId);
		modelAndView.addObject("modal", modal);
		modelAndView.addObject("proyecto", proyecto);

		return modelAndView;
	}

	@PostMapping("/documento/orden/compra/flujo")
	public ModelAndView documentoOcFlujo(@RequestParam(required = false, name = "proyectoId") UUID proyectoId,
			@RequestParam(required = false, name = "documentoTipo") String documentoTipo,
			@RequestParam(required = false, name = "documentoFlu") String documentoFlu) {

		ModelAndView modelAndView = new ModelAndView("documento/documento_result");
		Documento documento = new Documento();

		try {

			documento.setDocumentoAct(true);
			documento.setDocumentoTipo(documentoTipo);
			documento.setProyectoId(proyectoId);
			documento.setDocumentoFlu(documentoFlu);
			documento.setDocumentoFecha(new Date());
			documento.setDocumentoFechaLong(Long.valueOf(date_lo.format(new Date())));

			documento = documentoService.documentoCrear(documento);

			modelAndView.addObject("documento", documento);
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "CREADA");
			modelAndView.addObject("pdf", documento.getDocumentoFile() == null ? false : true);
			modelAndView.addObject("msgText", "Se creo el flujo de compra.");
			modelAndView.addObject("js", "htmlIr('proyecto/histo');");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "Error al guardar.");
			modelAndView.addObject("js", "$('#modalGran').hide();");
		}

		return modelAndView;
	}

	@PostMapping("/documentos/form")
	public ModelAndView documentosForm(@RequestParam(name = "proyectoId") UUID proyectoId,
			@RequestParam(name = "documentoTipo") String documentoTipo, @RequestParam(name = "modal") String modal) {
		ModelAndView modelAndView = new ModelAndView("documento/documento_load_form");

		List<Documento> documentos = catalogoService.documentos(proyectoId, documentoTipo);
		Proyecto proyecto = catalogoService.proyecto(proyectoId);
		modelAndView.addObject("documentos", documentos);
		modelAndView.addObject("proyecto", proyecto);
		modelAndView.addObject("modal", modal);

		return modelAndView;
	}

	@PostMapping("/documento/orden/compra/list")
	public ModelAndView documentoOcList(@RequestParam(required = false, name = "proyectoId") UUID proyectoId,
			@RequestParam(name = "documentoTipo") String documentoTipo, @RequestParam(name = "modal") String modal) {
		ModelAndView modelAndView = new ModelAndView("documento/documento_list");

		List<Documento> documentos = catalogoService.documentos(proyectoId, documentoTipo);
		Proyecto proyecto = catalogoService.proyecto(proyectoId);
		modelAndView.addObject("documentos", documentos);
		modelAndView.addObject("proyecto", proyecto);
		modelAndView.addObject("modal", modal);

		return modelAndView;
	}

	@PostMapping("/documento/facturas/form")
	public ModelAndView documentoFacturasForm(@RequestParam(required = false, name = "documentoId") UUID documentoId,
			@RequestParam(name = "modal") String modal) {
		ModelAndView modelAndView = new ModelAndView("item/item_facturas_form");

		Documento documento = catalogoService.documento(documentoId);
		List<Item> items = catalogoService.items(documento.getDocumentoId());
		modelAndView.addObject("itemSows", catalogoService.itemSows(documento.getDocumentoId()));
		modelAndView.addObject("itemSow", catalogoService.itemSow(items));
		modelAndView.addObject("modal", modal);
		modelAndView.addObject("documento", documento);

		return modelAndView;
	}

	@PostMapping("/item/guardar")
	public ModelAndView itemGuardar(@RequestParam(required = false, name = "documentoId") UUID documentoId,
			@RequestParam(required = false, name = "item") String[] item,
			@RequestParam(required = false, name = "itemVal") Long[] itemVal,
			@ModelAttribute("empleado") Empleado empleado) {

		ModelAndView modelAndView = new ModelAndView("documento/documento_result");
		List<Item> items = new ArrayList<Item>();
		Item ite = new Item();
		Date date = new Date();

		try {

			if (item != null) {
				for (int i = 0; i < item.length; i++) {
					ite = new Item();
					ite.setItem(item[i]);
					ite.setItemAct(true);
					ite.setItemTipo("FACTU_NO");
					ite.setItemVal(itemVal[i] == null ? 0 : itemVal[i]);
					ite.setItemFecha(date);
					ite.setItemFechaLong(Long.valueOf(date_lo.format(date)));
					ite.setDocumentoId(documentoId);
					items.add(ite);
				}
			}

			items = documentoService.itemsGuardar(items);
			Documento documento = catalogoService.documento(documentoId);

			modelAndView.addObject("documento", documento);
			modelAndView.addObject("error", false);
			modelAndView.addObject("msgTitu", "CREADA");
			modelAndView.addObject("pdf", false);
			modelAndView.addObject("msgText", "Se cargo el archivo .");
			modelAndView.addObject("js", "redirigir('dashboard');");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.addObject("error", true);
			modelAndView.addObject("msgTitu", "ERROR");
			modelAndView.addObject("msgText", "Error al guardar.");
			modelAndView.addObject("js", "$('#modalGran').hide();");
		}

		return modelAndView;
	}

	@PostMapping("/documento/historicos")
	public ModelAndView documentoHistoricos(@RequestParam(name = "proyectoId") UUID proyectoId,
			@RequestParam(name = "modal") String modal) {
		ModelAndView modelAndView = new ModelAndView("documento/documento_historicos");

		Proyecto proyecto = catalogoService.proyecto(proyectoId);

		List<List<Documento>> posDocs = documentoService.posDocs(proyectoId);
		modelAndView.addObject("proyectoId", proyectoId);
		modelAndView.addObject("proyecto", proyecto);
		modelAndView.addObject("modal", modal);
		modelAndView.addObject("posDocs", posDocs);

		return modelAndView;
	}

	@PostMapping("/documento/historicoFacs")
	public ModelAndView documentoHistoricoFacs(@RequestParam(name = "proyectoId") UUID proyectoId,
			@RequestParam(name = "modal") String modal) {
		ModelAndView modelAndView = new ModelAndView("documento/documento_fac_historicos");

		Proyecto proyecto = catalogoService.proyecto(proyectoId);
		Documento documento = documentoService.sowProyectoId(proyectoId);
		List<Item> items = catalogoService.items(documento.getDocumentoId());

		List<List<Documento>> impDocs = documentoService.impDocs(proyectoId);
		List<List<Documento>> serDocs = documentoService.serDocs(proyectoId);
		List<List<Documento>> sumDocs = documentoService.sumDocs(proyectoId);
		modelAndView.addObject("itemSow", catalogoService.itemSow(items));
		modelAndView.addObject("proyectoId", proyectoId);
		modelAndView.addObject("proyecto", proyecto);
		modelAndView.addObject("modal", modal);
		modelAndView.addObject("impDocs", impDocs);
		modelAndView.addObject("serDocs", serDocs);
		modelAndView.addObject("sumDocs", sumDocs);

		return modelAndView;
	}

}
