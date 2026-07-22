<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="jakarta.tags.functions" prefix="fn"%>

<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti">
			<span>SOLICITUDES DE ID</span>		
		</div>
		<!-- <div>
			<form>
			<div class="form-secc">
				<div class="inputs">
					<div class="form-input-grupo mitad">
						<label class="grupo_label">Nombre: </label>
						<input class="grupo_input" type="text" id="nomb" autocomplete="off" list="nombres" onchange="filtraProy();">
					</div>
					<div class="form-input-grupo mitad">
						<label class="grupo_label">Participante: </label>
						<input class="grupo_input" type="text" id="part" autocomplete="off" list="participantes" onchange="filtraProy();">
					</div>
				</div>
			</div>
			</form>			
		</div> -->
		
		<div class="conte-main_conte_data_co">
			<c:forEach items="${altas}" var="v"><div class="project-box-wrapper" id="p_${v.proyectoId}">
				<div class="proyecto">

					<div class="cont">
						<div class="cont-cab">
							<span><span class="titulo-01"><b>ID: </b></span><span class="titulo-02">${v.proyectoId}</span></span>
							<span><span class="titulo-01"><b>Nombre: </b></span><span class="titulo-02">${v.proyectoNomb} </span></span>
							<span><span class="titulo-01"><b>Emisor: </b></span><span class="titulo-02">${v.proyectoEmis} </span></span>
							<span><span class="titulo-01"><b>Cliente: </b></span><span class="titulo-02">${v.proyectoClie} </span></span>
							<span class="separador"></span>
							<c:if test="${v.proyectoId != null}"><div><input class="button er" type="button" value="GENERAR PROYECTO" onclick="proyectoForm('${v.proyectoFaPo}')"></div></c:if>
						</div>

												
						<div class="cont-cab">
						</div>
					</div>

				</div>
			</div></c:forEach>
			<!-- <div class="button-container">
				<div class="button ok" onclick="redirigir('dashboard');"><svg viewBox="0 0 250 250"><use xlink:href="#icon_util_atr"></use></svg></div>
			</div> -->
		</div>
	</div>
	
	
	<%-- <datalist id="nombres">
		<c:forEach items="${proyectoNombs}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	<datalist id="participantes">
		<c:forEach items="${empleadoNomCompls}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	
	<script type="text/javascript">proyectoList({proyectoStatus:'${proyectoStatus}',proyectoAct:true});</script> --%>
	
	
</body>
</html>
