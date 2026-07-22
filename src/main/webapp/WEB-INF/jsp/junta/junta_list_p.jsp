<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="jakarta.tags.functions" prefix="fn"%>

<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti">
			<span>JUNTAS DEL PROJECTO: <span class="util-mayu">[${proyecto.proyectoNomb}]</span> </span>		
		</div>
		<div>
			<form>
			<div class="form-secc">
				<div class="inputs">
					<div class="form-input-grupo mitad">
						<label class="grupo_label">Nombre: </label>
						<input class="grupo_input" type="text" id="nomb" autocomplete="off" list="nombres" onchange="filtraJunta();">
					</div>
					<div class="form-input-grupo mitad">
						<label class="grupo_label">Crea: </label>
						<input class="grupo_input" type="text" id="part" autocomplete="off" list="participantes" onchange="filtraJunta();">
					</div>
				</div>
			</div>
			</form>			
		</div>
		
		<div class="conte-main_conte_data_co">
			<c:forEach items="${juntas}" var="v"><div class="project-box-wrapper" id="j_${v.juntaId}">
				<div class="proyecto">

					<div class="cont">
						<div class="cont-btn">
							<div class="btn blu" onclick="juntaEdit('${v.juntaId}');"><svg viewBox="0 0 32 32"><use xlink:href="#icon_util_edit"></use></svg></div>
							<div class="btn blu" onclick="juntaVer('${v.juntaId}','${proyectoStatus}','${juntaStatus}');"><svg viewBox="0 0 32 32"><use xlink:href="#icon_menu_junt"></use></svg></div>
							<c:if test="${v.empleado.empleadoId == empleado.empleadoId}"><div class="btn roj" onclick="juntaCancForm('${v.juntaId}')"><svg viewBox="0 0 260 280"><use xlink:href="#icon_util_del"></use></svg></div></c:if>
						</div>
						<div class="cont-cab">
							<span><span class="titulo-01"><b>Proyecto: </b></span><span class="titulo-02">${proyecto.proyectoIden} | ${proyecto.proyectoNomb} </span></span>
							<span><span class="titulo-01"><b>Nombre: </b></span><span class="titulo-02">${v.juntaNomb} </span></span>
							<span><span class="titulo-01"><b>Fecha: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${v.juntaFecha}"/></span></span>
							<span><span class="titulo-01"><b>Horario: </b></span><span class="titulo-02"><fmt:formatDate value="${v.juntaIni}" pattern="HH:mm"/> - <fmt:formatDate value="${v.juntaFin}" pattern="HH:mm"/></span></span>
							<span><span class="titulo-01"><b>Creada por: </b></span><span class="titulo-02"><a class="link" href="mailto:${v.empleado.empleadoEmail}">[${v.empleado.empleadoEmail}]</a> </span><span class="titulo-02">${v.empleado.empleadoNomCompl}</span> <span class="titulo-03">${v.empleado.empleadoId}</span></span>
							<span class="separador"></span>
						</div>

						<div class="cont-pie">
							<div><fmt:formatDate value="${v.juntaFecha}" pattern="yyyy/MM/dd"/> [<fmt:formatDate value="${v.juntaIni}" pattern="HH:mm"/> - <fmt:formatDate value="${v.juntaFin}" pattern="HH:mm"/>]</div>
						</div>						
						<div class="cont-cab">
						</div>
					</div>

				</div>
			</div></c:forEach>
			<div class="button-container">
				<div class="button ok" onclick="proyectoVer('${proyecto.proyectoId}','${proyectoStatus}');"><svg viewBox="0 0 250 250"><use xlink:href="#icon_util_atr"></use></svg></div>
			</div>
		</div>
	</div>
	
	
	<datalist id="nombres">
		<c:forEach items="${juntaNombs}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	<datalist id="participantes">
		<c:forEach items="${empleadoNomCompls}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	
	<script type="text/javascript">juntaList({juntaStatus:'${juntaStatus}', proyectoId: '${proyecto.proyectoId}'});</script>
	
	
</body>
</html>
