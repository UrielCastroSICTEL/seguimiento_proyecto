<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="jakarta.tags.functions" prefix="fn"%>

<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti">
			<span>RESPONSABLES</span>		
		</div>
		
		<div class="conte-main_conte_data_co">
			<c:forEach items="${reponsables}" var="v"><div class="project-box-wrapper" id="p_${v.responsableId}">
				<div class="proyecto">

					<div class="cont">
						<div class="cont-btn">
							<div class="btn roj" onclick="responsableCancForm('${v.responsableId}')"><svg viewBox="0 0 260 280"><use xlink:href="#icon_util_del"></use></svg></div>
						</div>
						<div class="cont-cab">
							<span><span class="titulo-01"><b>No: </b></span><span class="titulo-02">${v.responsableId}</span></span>
							<span><span class="titulo-01"><b>Nombre: </b></span><span class="titulo-02">${v.responsableNomCompl} </span></span>
							<span><span class="titulo-01"><b>Correo: </b></span><span class="titulo-02"><a class="link" href="mailto:${v.responsableEmail}">[${v.responsableEmail}]</a> </span></span>
							<span class="separador"></span>
						</div>

						<div class="cont-pie">
							<div>[${v.responsableId} - ${v.responsableNomCompl}]</div>
						</div>						
						<div class="cont-cab">
						</div>
					</div>

				</div>
			</div></c:forEach>
			<div class="button-container">
				<div class="button ok" onclick="obtenerHtml_dataForm_divConte('catalogo/responsable_form', {}, '#modalFormGuardar')">AGREGAR RESPONSABLE</div>
			</div>
			<%-- <table class="report-basic" style="width: 100%;">
				<thead>
					<tr>
						<th align="left">Nombre</th>
						<th align="center">Creado</th>
						<th align="center">Periodo</th>
						<th align="left">Autoriza</th>
						<th align="left"></th>
						<th align="left"></th>
						<!-- <th align="left">Monto</th> -->
						<!-- <th align="left">Periodo</th> -->
					</tr>
					<tr>
						<td colspan="10" class="report-basic_separador"></td>
					</tr>
					<tr>
						<td colspan="10" class="report-basic_separador_w"></td>
					</tr>
				</thead>
				<tbody>
					<c:forEach items="${proyectos}" var="v">
						<tr id="p_${v.proyectoId}">
							<td>${v.proyectoNomb}</td>
							<td align="center"><fmt:formatDate pattern="yyyy-MM-dd" value="${v.proyectoFecha}"/></td>
							<td align="center"><fmt:formatDate pattern="yyyy-MM-dd" value="${v.proyectoHistoUltimo.proyectoHistoIni}"/> - <fmt:formatDate pattern="yyyy-MM-dd" value="${v.proyectoHistoUltimo.proyectoHistoFin}"/></td>
							<td>${v.empleado.empleadoNomCompl}</td>
							<td><fmt:formatNumber type="number" pattern="$ #,###,###.00">${v.ultimo.fianzaMonto}</fmt:formatNumber></td>
							<td><fmt:formatDate pattern="yyyy-MM-dd" value="${v.ultimo.fianzaIni}"/> - <fmt:formatDate pattern="yyyy-MM-dd" value="${v.ultimo.fianzaFin}"/></td>
							<td align="center"><div onclick="expedienteVer(${v.ultimo.expedienteId});"><svg viewBox="0 0 24 24" class="util-icon_btn"><use xlink:href="#icon_util_ver"></use></svg></div></td>
							<td align="center"><div onclick="expedienteEdit(${v.ultimo.expedienteId}, 'FIANZA');"><svg viewBox="0 0 24 24" class="util-icon_btn"><use xlink:href="#icon_util_mod"></use></svg></div></td>
						<tr>
							<td colspan="7" class="report-basic_separador_w"></td>
						</tr>
					</c:forEach>
				</tbody>
			</table> --%>
		</div>
	</div>
	
	<div class="modal" id="modalFormGuardar">
		<div class="modal-contenido util-oculto" id="modalFormGuardarLoa">
			<div class="modal-contenido-none">
				<div class="loader">
					<div class="tile"></div>
				</div>
			</div>
		</div>
		<div class="modal-contenido util-oculto" id="modalFormGuardarResult">
			<div id="modalFormGuardarResultHtml">
				<div class="modal-contenido-none">
					<div class="loader">
						<div class="tile"></div>
					</div>
				</div>
			</div>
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
