/**
 * 
 */
package com.sictel.gestion.proyecto.business.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sictel.gestion.proyecto.business.dto.ItemSow;
import com.sictel.gestion.proyecto.business.dto.ResultDualString;
import com.sictel.gestion.proyecto.business.entitie.Ad;
import com.sictel.gestion.proyecto.business.entitie.Documento;
import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.entitie.Flujo;
import com.sictel.gestion.proyecto.business.entitie.Item;
import com.sictel.gestion.proyecto.business.entitie.Minuta;
import com.sictel.gestion.proyecto.business.entitie.Proyecto;
import com.sictel.gestion.proyecto.business.entitie.ProyectoHisto;
import com.sictel.gestion.proyecto.business.entitie.Responsable;
import com.sictel.gestion.proyecto.business.enu.EmpleadoTipo;
import com.sictel.gestion.proyecto.business.enu.FacturaTipo;
import com.sictel.gestion.proyecto.business.repository.AdRepository;
import com.sictel.gestion.proyecto.business.repository.AltaRegRepository;
import com.sictel.gestion.proyecto.business.repository.DocumentoRepository;
import com.sictel.gestion.proyecto.business.repository.EmpleadoRepository;
import com.sictel.gestion.proyecto.business.repository.FlujoRepository;
import com.sictel.gestion.proyecto.business.repository.ItemRepository;
import com.sictel.gestion.proyecto.business.repository.JuntaRepository;
import com.sictel.gestion.proyecto.business.repository.MinutaRepository;
import com.sictel.gestion.proyecto.business.repository.ParticipanteRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoHistoRepository;
import com.sictel.gestion.proyecto.business.repository.ProyectoRepository;
import com.sictel.gestion.proyecto.business.repository.ResponsableRepository;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Service
public class CatalogoService {

	@Autowired
	EmpleadoRepository empleadoRepository;

	@Autowired
	ProyectoHistoRepository proyectoHistoRepository;

	@Autowired
	ProyectoRepository proyectoRepository;

	@Autowired
	ParticipanteRepository participanteRepository;

	@Autowired
	AdRepository adRepository;

	@Autowired
	MinutaRepository minutaRepository;

	@Autowired
	JuntaRepository juntaRepository;

	@Autowired
	ResponsableRepository responsableRepository;

	@Autowired
	AltaRegRepository altaRegRepository;

	@Autowired
	FlujoRepository flujoRepository;

	@Autowired
	DocumentoRepository documentoRepository;

	@Autowired
	ItemRepository itemRepository;

	/**
	 * @return
	 */
	public List<ResultDualString> emails() {
		Map<String, ResultDualString> temp = new HashMap<String, ResultDualString>();

		for (Ad ad : adRepository.emails()) {
			ResultDualString r = new ResultDualString();
			r.setId(ad.getAdEmail());
			r.setVal(ad.getAdNomb());
			temp.put(ad.getAdEmail(), r);
		}

		return new ArrayList<ResultDualString>(temp.values());
	}

	/**
	 * @param uuid
	 * @return
	 */
	public Proyecto proyectoSolo(UUID uuid) {
		Proyecto dato = null;
		Optional<Proyecto> datoOptional = proyectoRepository.findById(uuid);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		return dato;
	}

	/**
	 * @param uuid
	 * @return
	 */
	public Proyecto proyecto(UUID uuid) {
		Proyecto dato = null;
		ProyectoHisto datoUltimo = null;
		Optional<Proyecto> datoOptional = proyectoRepository.findById(uuid);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
			datoUltimo = proyectoHistoRepository.contratoUltimo(uuid);
			dato.setProyectoHistoUltimo(datoUltimo);
		}
		return dato;
	}

	/**
	 * @param proyectoHistoUltimo
	 * @return
	 */
	public ProyectoHisto proyectoHisto(Long proyectoHistoUltimo) {

		ProyectoHisto dato = null;
		Optional<ProyectoHisto> datoOptional = proyectoHistoRepository.findById(proyectoHistoUltimo);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		return dato;

	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public ProyectoHisto proyectoHisto(UUID proyectoId) {
		ProyectoHisto datoUltimo = null;
		datoUltimo = proyectoHistoRepository.contratoUltimo(proyectoId);
		return datoUltimo;
	}

	/**
	 * @param empleadoId
	 * @return
	 */
	public Empleado empleado(String empleadoId) {

		Empleado dato = null;
		Optional<Empleado> datoOptional = empleadoRepository.findById(empleadoId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		return dato;

	}

	/**
	 * @param empleadoTipo
	 * @param empleadoAct
	 * @return
	 */
	public List<Empleado> empleados(EmpleadoTipo empleadoTipo, Boolean empleadoAct) {
		return empleadoRepository.empleados(empleadoTipo.toString(), empleadoAct);
	}

	/**
	 * @param empleado
	 * @return
	 */
	public String empleadoGuardar(Empleado empleado) {
		try {
			Optional<Empleado> datoOptional = empleadoRepository.findById(empleado.getEmpleadoId());
			if (datoOptional.isPresent()) {
				Empleado dato = datoOptional.get();
				if (empleado.getEmpleadoAct()) {
					if (dato.getEmpleadoAct()) {
						if (dato.getRolId().equals(EmpleadoTipo.AMBAS.toString())) {
							empleado.setRolId(EmpleadoTipo.AMBAS.toString());
						} else if (!dato.getRolId().equals(empleado.getRolId())) {
							empleado.setRolId(EmpleadoTipo.AMBAS.toString());
						}
					}
				} else {
					if (dato.getRolId().equals(EmpleadoTipo.AMBAS.toString())) {
						switch (EmpleadoTipo.valueOf(empleado.getRolId())) {
						case PARTICIPANTE:
							empleado.setRolId(EmpleadoTipo.RESPONSABLE.toString());
							empleado.setEmpleadoAct(true);
							break;
						case RESPONSABLE:
							empleado.setRolId(EmpleadoTipo.PARTICIPANTE.toString());
							empleado.setEmpleadoAct(true);
							break;
						default:
							break;
						}
					}
				}
			}

			empleadoRepository.save(empleado);
			return empleado.getEmpleadoId();
		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * @return
	 */
	public List<Empleado> proyectoResponsables() {
		List<Empleado> empleados = new ArrayList<Empleado>();
		List<String> empleadoIds = proyectoRepository.responsables();
		Optional<Empleado> empleadoOpt = null;

		for (String empleadoId : empleadoIds) {
			empleadoOpt = empleadoRepository.findById(empleadoId);
			if (empleadoOpt.isPresent())
				empleados.add(empleadoOpt.get());
		}

		return empleados;
	}

	/**
	 * @return
	 */
	public List<String> cargos() {
		return participanteRepository.cargos();
	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public Short minutaConsecutivo(UUID proyectoId) {
		Integer consecu = null;
		consecu = minutaRepository.consecutivo(proyectoId, true);
		consecu = consecu == null ? 0 : consecu;
		consecu++;
		return consecu.shortValue();
	}

	/**
	 * @param proyectoId
	 * @return
	 */
	public Short juntaConsecutivo(UUID proyectoId) {
		Integer consecu = null;
		consecu = juntaRepository.consecutivo(proyectoId, true);
		consecu = consecu == null ? 0 : consecu;
		consecu++;
		return consecu.shortValue();
	}

	/**
	 * @return
	 */
	public Integer juntasActualesNo() {
		SimpleDateFormat sdfAñoMesDia = new SimpleDateFormat("yyyyMMdd000000000");
		Date fecha = new Date(new Date().getTime() - (86400L * 2000));
		Long juntaFechLong = Long.valueOf(sdfAñoMesDia.format(fecha));
		return juntaRepository.juntasActu(juntaFechLong, true).size();
	}

	/**
	 * @return
	 */
	public Integer documentosPendientesNo(UUID proyectoId) {
		Integer pendientes = documentoRepository.pendientes(proyectoId, true);

		return pendientes;
	}

	/**
	 * @return
	 */
	public Integer documentosPendientesNo() {
		Integer pendientes = documentoRepository.pendientes(true);

		return pendientes;
	}

	/**
	 * @param minutaId
	 * @return
	 */
	public Minuta minuta(Long minutaId) {

		Minuta dato = null;
		Optional<Minuta> datoOptional = minutaRepository.findById(minutaId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		return dato;

	}

	/**
	 * @param proyectoIden
	 * @return
	 */
	public Boolean proyectoIden(String proyectoIden) {
		Boolean existe = null;
		List<Proyecto> resumen = proyectoRepository.iden(proyectoIden);
		existe = resumen.isEmpty() ? false : true;
		return existe;
	}

	/**
	 * @return
	 */
	public List<Responsable> responsables() {
		return responsableRepository.responsables(true);
	}

	/**
	 * @param responsableId
	 * @return
	 */
	public Responsable responsableCancelar(String responsableId) {
		Responsable dato = null;
		Optional<Responsable> datoOptional = responsableRepository.findById(responsableId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		dato.setResponsableAct(false);
		responsableRepository.save(dato);
		return dato;
	}

	/**
	 * @param responsable
	 * @return
	 */
	public Responsable responsableGuardar(Responsable responsable) {
		responsableRepository.save(responsable);
		return responsable;
	}

	/**
	 * @return
	 */
	public List<String> altaCat(Short registroId) {
		return altaRegRepository.catalogo(registroId);
	}

	/**
	 * @param conse
	 * @return
	 */
	public Flujo juntaFlujo(String flujoTipo, Short conse) {
		return flujoRepository.flujo(flujoTipo, conse, true);
	}

	/**
	 * @param flujoId
	 * @return
	 */
	public Flujo flujo(Short flujoId) {

		Flujo dato = null;
		Optional<Flujo> datoOptional = flujoRepository.findById(flujoId);
		if (datoOptional.isPresent()) {
			dato = datoOptional.get();
		}
		return dato;

	}

	/**
	 * @param proyectoId
	 * @param documentoTipo
	 * @return
	 */
	public List<Documento> documentos(UUID proyectoId, String documentoTipo) {
		return documentoRepository.documentos(proyectoId, documentoTipo, true);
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
	 * @param documentoId
	 * @return
	 */
	public List<Item> items(UUID documentoId) {
		List<Item> result = null;

		Long itemFechaLong = itemRepository.ultimoCambio(documentoId, true);
		result = itemRepository.ultimos(documentoId, itemFechaLong);

		return result;
	}

	/**
	 * @param items
	 * @return
	 */
	public Long itemNos(List<Item> items) {
		Long result = 0L;
		for (Item item : items) {
			result = result + item.getItemVal();
		}
		return result;
	}

	/**
	 * @param items
	 * @return
	 */
	public ItemSow itemSow(List<Item> items) {
		ItemSow itemSow = new ItemSow();

		itemSow.setImplementa(0L);
		itemSow.setServicio(0L);
		itemSow.setSuministro(0L);

		for (Item item : items) {
			switch (item.getItem()) {
			case FacturaTipo.IMPLEMENTA:
				itemSow.setImplementa(item.getItemVal());
				break;
			case FacturaTipo.SERVICIO:
				itemSow.setServicio(item.getItemVal());
				break;
			case FacturaTipo.SUMINISTRO:
				itemSow.setSuministro(item.getItemVal());
				break;
			default:
				break;
			}
			itemSow.setItemFecha(item.getItemFecha());
		}

		return itemSow;
	}

	/**
	 * @param items
	 * @return
	 */
	public List<ItemSow> itemSows(UUID documentoId) {
		List<ItemSow> itemSows = new ArrayList<ItemSow>();

		List<Long> fechas = itemRepository.fechas(documentoId, true);

		for (Long itemFechaLong : fechas) {
			List<Item> items = itemRepository.ultimos(documentoId, itemFechaLong);
			ItemSow itemSow = new ItemSow();

			itemSow.setImplementa(0L);
			itemSow.setServicio(0L);
			itemSow.setSuministro(0L);

			for (Item item : items) {
				switch (item.getItem()) {
				case FacturaTipo.IMPLEMENTA:
					itemSow.setImplementa(item.getItemVal());
					break;
				case FacturaTipo.SERVICIO:
					itemSow.setServicio(item.getItemVal());
					break;
				case FacturaTipo.SUMINISTRO:
					itemSow.setSuministro(item.getItemVal());
					break;
				default:
					break;
				}
				itemSow.setItemFecha(item.getItemFecha());
			}

			itemSows.add(itemSow);
		}

		return itemSows;
	}
}
