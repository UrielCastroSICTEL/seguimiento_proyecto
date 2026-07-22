/**
 * 
 */
package com.sictel.gestion.proyecto.business.service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.sictel.gestion.proyecto.business.entitie.Documento;
import com.sictel.gestion.proyecto.business.entitie.Flujo;
import com.sictel.gestion.proyecto.business.entitie.Item;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.enu.DocumentoTipo;
import com.sictel.gestion.proyecto.business.repository.DocumentoRepository;
import com.sictel.gestion.proyecto.business.repository.FlujoRepository;
import com.sictel.gestion.proyecto.business.repository.ItemRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoRepository;
import com.sictel.gestion.proyecto.web.config.GestionProyectoConfig;

/**
 * 
 */
@Service
public class DocumentoService {

	@Autowired
	ProyectoRepository proyectoRepository;

	@Autowired
	DocumentoRepository documentoRepository;

	@Autowired
	ItemRepository itemRepository;

	@Autowired
	ResourceLoader resourceLoader;

	@Autowired
	FlujoRepository flujoRepository;

	/**
	 * @param documento
	 * @param documentoFileMul
	 * @return
	 */
	public Documento documentoGuardar(Documento documento, MultipartFile docFileMul) {
		Proyecto proyecto = proyectoRepository.findById(documento.getProyectoId()).get();
		Flujo flujo = documentoOrd(documento.getDocumentoTipo());
		documento.setDocumentoOrd(documentoOrd(documento.getDocumentoTipo()).getFlujoNivel());
		List<Item> items = documento.getItems();
		documento.setItems(null);

		StringBuilder strb = new StringBuilder();

		strb.append(GestionProyectoConfig.CONFIG_RUTA);
		strb.append(proyecto.getProyectoIden());
		strb.append("_");
		strb.append(proyecto.getProyectoFechaLong().toString());
		strb.append("//");
		strb.append(proyecto.getProyectoIden());
		strb.append("_");
		strb.append(flujo.getFlujoNomb().replaceAll("[^a-zA-Z0-9]", ""));
		strb.append(".pdf");

		try {
			File file = new File(strb.toString());
			if (!file.getParentFile().exists()) {
				file.getParentFile().mkdirs();
			}
			OutputStream os;

			os = new FileOutputStream(file);
			os.write(docFileMul.getBytes());
			os.close();

			documento.setDocumentoFile(file.getAbsolutePath());

			documentoRepository.save(documento);

			if (flujo.getFlujoSub() != null) {
				Flujo flujoNext = flujoRepository.findById(flujo.getFlujoSub()).get();

				Documento documentoTemp = new Documento();
				documentoTemp.setDocumentoAct(true);
				documentoTemp.setDocumentoTipo(flujoNext.getFlujoNomb());
				documentoTemp.setProyectoId(proyecto.getProyectoId());
				documentoTemp.setDocumentoFlu(documento.getDocumentoFlu());
				documentoRepository.save(documentoTemp);
			}

			for (Item item : items) {
				item.setDocumentoId(documento.getDocumentoId());
				itemRepository.save(item);
			}

		} catch (Exception e) {
			e.printStackTrace();
			documento = null;
		}

		return documento;
	}

	/**
	 * @param sowId
	 * @return
	 */
	public byte[] obtenerDocumentPDF(UUID documentoId) {
		Documento documento = documentoRepository.findById(documentoId).get();
		byte[] byteArray = new byte[8];
		try {
			byteArray = FileUtils.readFileToByteArray(new File(documento.getDocumentoFile()));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return byteArray;
	}

	/**
	 * @param documentoTipo
	 * @return
	 */
	public Flujo documentoOrd(String flujoNomb) {
		return flujoRepository.flujoNombre(flujoNomb, true);
	}

	/**
	 * @param documentoId
	 * @return
	 */
	public String nombreArch(UUID documentoId) {
		Documento documento = documentoRepository.findById(documentoId).get();
		return FilenameUtils.getName(documento.getDocumentoFile());
	}

	/**
	 * @param documento
	 * @return
	 */
	public Documento documentoCrear(Documento documento) {
		documentoRepository.save(documento);
		return documento;
	}

	/**
	 * @param items
	 * @return
	 */
	public List<Item> itemsGuardar(List<Item> items) {
		for (Item item : items) {
			itemRepository.save(item);
		}
		return items;
	}

	/**
	 * @param proyectos
	 * @return
	 */
	public List<Proyecto> agregarNoPendientes(List<Proyecto> proyectos) {
		for (Proyecto proyecto : proyectos) {
			proyecto.setPendientes(documentoRepository.pendientes(proyecto.getProyectoId(), true));
		}
		return proyectos;
	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public Documento sowProyectoId(UUID proyectoId) {
		return documentoRepository.documento(proyectoId, DocumentoTipo.SOW, true);
	}

	/**
	 * @param documentoId
	 * @return
	 */
	public Documento documento(UUID documentoId) {
		Documento dato = null;

		Optional<Documento> datoOptional = documentoRepository.findById(documentoId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		return dato;
	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public List<Documento> preDocs(UUID proyectoId) {
		List<Documento> preDocs = new ArrayList<Documento>();

		Proyecto proyecto = proyectoRepository.findById(proyectoId).get();
		Flujo flujo = flujoRepository.flujo(proyecto.getProyectoTipo(), true);

		preDocs.add(documentoRepository.documento(proyectoId, flujo.getFlujoNomb(), true));

		while (flujo.getFlujoSub() != null) {
			flujo = flujoRepository.findById(flujo.getFlujoSub()).get();
			Documento documento = documentoRepository.documento(proyectoId, flujo.getFlujoNomb(), true);
			if (documento != null)
				preDocs.add(documento);
		}

		return preDocs;
	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public List<List<Documento>> posDocs(UUID proyectoId) {
		List<List<Documento>> preDocs = new ArrayList<List<Documento>>();
		List<Documento> documentos = null;

		Flujo flujo = flujoRepository.flujo("Flujo de junta", true);
		
		documentos = documentoRepository.documentos(proyectoId, flujo.getFlujoNomb(), true);
		if (documentos.size() > 0)
			preDocs.add(documentos);

		while (flujo.getFlujoSub() != null) {
			flujo = flujoRepository.findById(flujo.getFlujoSub()).get();
			documentos = documentoRepository.documentos(proyectoId, flujo.getFlujoNomb(), true);
			if (documentos.size() > 0)
				preDocs.add(documentos);
		}

		return preDocs;
	}

	/**
	 * @param posDocs
	 * @return
	 */
	public Integer posDocsNo(List<List<Documento>> posDocs) {
		Integer posDocsNo = 0;
		
		for (List<Documento> list : posDocs) {
			for (Documento docu : list) {
				if (docu.getDocumentoFile() == null) 
					posDocsNo++;
			}
		}

		return posDocsNo;
	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public List<List<Documento>> impDocs(UUID proyectoId) {
		List<List<Documento>> preDocs = new ArrayList<List<Documento>>();
		List<Documento> documentos = null;

		Flujo flujo = flujoRepository.flujo("Implementación", true);
		
		documentos = documentoRepository.documentos(proyectoId, flujo.getFlujoNomb(), true);
		if (documentos.size() > 0)
			preDocs.add(documentos);

		while (flujo.getFlujoSub() != null) {
			flujo = flujoRepository.findById(flujo.getFlujoSub()).get();
			documentos = documentoRepository.documentos(proyectoId, flujo.getFlujoNomb(), true);
			if (documentos.size() > 0)
				preDocs.add(documentos);
		}

		return preDocs;
	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public List<List<Documento>> sumDocs(UUID proyectoId) {
		List<List<Documento>> preDocs = new ArrayList<List<Documento>>();
		List<Documento> documentos = null;

		Flujo flujo = flujoRepository.flujo("Suministro", true);
		
		documentos = documentoRepository.documentos(proyectoId, flujo.getFlujoNomb(), true);
		if (documentos.size() > 0)
			preDocs.add(documentos);

		while (flujo.getFlujoSub() != null) {
			flujo = flujoRepository.findById(flujo.getFlujoSub()).get();
			documentos = documentoRepository.documentos(proyectoId, flujo.getFlujoNomb(), true);
			if (documentos.size() > 0)
				preDocs.add(documentos);
		}

		return preDocs;
	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public List<List<Documento>> serDocs(UUID proyectoId) {
		List<List<Documento>> preDocs = new ArrayList<List<Documento>>();
		List<Documento> documentos = null;

		Flujo flujo = flujoRepository.flujo("Servicio", true);
		
		documentos = documentoRepository.documentos(proyectoId, flujo.getFlujoNomb(), true);
		if (documentos.size() > 0)
			preDocs.add(documentos);

		while (flujo.getFlujoSub() != null) {
			flujo = flujoRepository.findById(flujo.getFlujoSub()).get();
			documentos = documentoRepository.documentos(proyectoId, flujo.getFlujoNomb(), true);
			if (documentos.size() > 0)
				preDocs.add(documentos);
		}

		return preDocs;
	}

}
