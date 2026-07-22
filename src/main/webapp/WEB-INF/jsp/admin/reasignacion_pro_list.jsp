<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="jakarta.tags.functions" prefix="fn"%>

<!DOCTYPE html>
<html>
<body>

		<div>
			<!-- <form>
				<div class="inputs">
					<div class="form-input-grupo mitad">
						<label class="grupo_label">Nombre: </label>
						<input class="grupo_input" type="text" id="nomb" autocomplete="off" list="nombres" onchange="filtraProy();">
					</div>
				</div>
			</form> -->
			<c:forEach items="${proyectos}" var="v"><div class="project-box-wrapper" id="p_${v.proyectoId}">
				<div class="proyecto">

					<div class="cont">
						<div class="cont-btn"><%-- ${v.empleado.empleadoId} - ${empleado.empleadoId} --%>
							<div class="btn blu" onclick="proyectoReasiForm('${v.proyectoId}');"><svg viewBox="0 0 32 32"><use xlink:href="#icon_menu_reas"></use></svg></div>
						</div>
						<div class="cont-cab">
							<span><span class="titulo-01"><b>Nombre: </b></span><span class="titulo-02">${v.proyectoNomb} </span></span>
							<span><span class="titulo-01"><b>Fecha de creación: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${v.proyectoFecha}"/></span></span>
							<span><span class="titulo-01"><b>Responsable: </b></span><span class="titulo-02"><a class="link" href="mailto:${v.empleado.empleadoEmail}">[${v.empleado.empleadoEmail}]</a> </span><span class="titulo-02">${v.empleado.empleadoNomCompl}</span> <span class="titulo-03">${v.empleado.empleadoId}</span></span>
							<span class="separador"></span>
							<c:if test="${v.proyectoHistoUltimo.participantes.size() > 0}"><span class="box-content-header-cita"><span class="titulo-01"><b>Participantes:</b></span></span>
								<ol class="separador">
								<c:forEach items="${v.proyectoHistoUltimo.participantes}" var="p">
									<li class="titulo-01" id="e_${p.empleado.empleadoId}">
										<span><span class="titulo-02"><a class="link" href="mailto:${p.empleado.empleadoEmail}">[${p.empleado.empleadoEmail}]</a> </span><span class="titulo-02">${p.empleado.empleadoNomCompl}</span> <span class="titulo-03">${p.empleado.empleadoId}</span></span>
									</li>
								</c:forEach></ol></c:if>
						</div>

						<div class="cont-pie">
							<div>[<fmt:formatDate pattern="yyyy-MM-dd" value="${v.proyectoHistoUltimo.proyectoHistoIni}"/> - <fmt:formatDate pattern="yyyy-MM-dd" value="${v.proyectoHistoUltimo.proyectoHistoFin}"/>]</div>
						</div>						
						<div class="cont-cab">
						</div>
					</div>

				</div>
			</div></c:forEach>
		</div>
	
	
		<datalist id="nombres">
			<c:forEach items="${proyectoNombs}" var="v"><option value="${v}"></option></c:forEach>
		</datalist>
		<datalist id="participantes">
			<c:forEach items="${empleadoNomCompls}" var="v"><option value="${v}"></option></c:forEach>
		</datalist>
		
		<script type="text/javascript">proyectoList({proyectoStatus:'ACTIVO',proyectoAct:true});</script>
	
	
</body>
</html>
