/**
 * 
 */
package com.sictel.gestion.proyecto.business.service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import com.sictel.gestion.proyecto.business.entitie.Empleado;
import com.sictel.gestion.proyecto.business.repository.EmpleadoRepository;

/**
 * 
 */
@Service
public class EmpleadoService {

	@Autowired
	EmpleadoRepository empleadoRepository;

	/**
	 * Devuelve el rol del empleado para usarse por Spring Security
	 * 
	 * @param username
	 * @return
	 */
	public Set<GrantedAuthority> obtenerRol(String username) {
		Set<GrantedAuthority> authorities = new HashSet<GrantedAuthority>();

		String empleadoId = username.toLowerCase();
		empleadoId = empleadoId.replace("@grupo-sictel.com", "").toUpperCase();

		Optional<Empleado> empleadoOpc = empleadoRepository.findById(empleadoId);

		if (empleadoOpc.isPresent()) {
			Empleado empleado = empleadoOpc.get();
			authorities.add(new SimpleGrantedAuthority(empleado.getRolId()));
		}

		return authorities;
	}

}
