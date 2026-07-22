<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="jakarta.tags.functions" prefix="fn"%>

<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div>
			<form>
			<div class="form-secc" style="padding: 10px">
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
		</div>
		
		<div class="conte-main_conte_data_co">
			<c:forEach items="${proyectos}" var="v"><div class="project-box-wrapper" id="p_${v.proyectoId}">
				<div class="proyecto">

					<div class="cont">
						<div class="cont-cab">
							<span><span class="titulo-01"><b>Nombre: </b></span><span class="titulo-02">${v.proyectoIden} | ${v.proyectoNomb} </span></span>
							<span><span class="titulo-01"><b>Fecha de creación: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${v.proyectoFecha}"/></span></span>
							<span><span class="titulo-01"><b>Responsable: </b></span><span class="titulo-02"><a class="link" href="mailto:${v.empleado.empleadoEmail}">[${v.empleado.empleadoEmail}]</a> </span><span class="titulo-02">${v.empleado.empleadoNomCompl}</span> <span class="titulo-03">${v.empleado.empleadoId}</span></span>
							<span><span class="titulo-01"><b>Tipo: </span><span class="titulo-02">${v.proyectoTipo}</span></b></span>
							<c:if test="${v.proyectoHistoUltimo == null}"><span class="util_ali_middl"><span class="titulo-01"><b>Resumen de proyecto PDF: </b></span></span>
							<span class="util_ali_middl"><span class="titulo-01"><b>Historico: </b></span></span>
							<%-- <div id="ph-${v.proyectoId}" class="cont-cab" style="margin: 5px 5px 5px 20px;"></div>
							<span class="util_ali_middl"><span class="titulo-01"><b>Flujo punta a punta: </b></span><span class="titulo-02"><span class="util_btn_svg" onclick="obtenerHtml_dataForm_div('junta/historicos', { proyectoId : '${v.proyectoTeamId}' }, '#ju-${v.proyectoTeamId}');"><svg style="width: 20px; height: 20px; margin: 5px 5px -2px 5px;" viewBox="0 0 20 20"><use xlink:href="#icon_util-do"></use></svg></span></span></span> --%>
							<%-- <div id="ju-${v.proyectoTeamId}" class="cont-cab" style="margin: 5px 5px 5px 20px;"></div> --%>
							<div class="etapa-cont"><div class="etapaBtnCenter">
								<div class="button er" onclick="obtenerHtml_dataForm_div('junta/historicos', { proyectoId : '${v.proyectoTeamId}' }, '#ju-${v.proyectoTeamId}');"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_flo"></use></svg>&nbsp;&nbsp;&nbsp;FPP&nbsp;&nbsp;&nbsp;</div>
							</div></div>
							<div id="ju-${v.proyectoTeamId}" class="cont-cab" style="margin: 5px 5px 5px 20px;"></div></c:if>
							<c:if test="${v.proyectoHistoUltimo != null}"><span class="util_ali_middl"><span class="titulo-01"><b>Resumen de proyecto PDF: </b></span><span class="titulo-02"><a href="proyecto/histo/pdf/${v.proyectoHistoUltimo.proyectoHistoId}?dispo=inline" target="_blank"><span class="util_btn_svg"><svg style="width: 20px; height: 20px; margin: 5px;" viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></span></a></span></span>
							<span class="util_ali_middl"><span class="titulo-01"><b>Historico: </b></span><span class="titulo-02"><span class="util_btn_svg" onclick="obtenerHtml_dataForm_div('proyecto/historicos', { proyectoId : '${v.proyectoId}' }, '#ph-${v.proyectoId}');"><svg style="width: 20px; height: 20px; margin: 5px 5px -2px 5px;" viewBox="0 0 20 20"><use xlink:href="#icon_util-do"></use></svg></span></span></span>
							<div id="ph-${v.proyectoId}" class="cont-cab" style="margin: 5px 5px 5px 20px;"></div>
							<%-- <span class="util_ali_middl"><span class="titulo-01"><b>Flujo punta a punta: </b></span><span class="titulo-02"><span class="util_btn_svg" onclick="obtenerHtml_dataForm_div('junta/historicos', { proyectoId : '${v.proyectoId}' }, '#ju-${v.proyectoId}');"><svg style="width: 20px; height: 20px; margin: 5px 5px -2px 5px;" viewBox="0 0 20 20"><use xlink:href="#icon_util-do"></use></svg></span></span></span> --%>
							<%-- <div id="ju-${v.proyectoId}" class="cont-cab" style="margin: 5px 5px 5px 20px;"></div> --%>
							<div class="etapa-cont"><div class="etapaBtnCenter">
								<div class="button er" onclick="obtenerHtml_dataForm_div('junta/historicos', { proyectoId : '${v.proyectoId}' }, '#ju-${v.proyectoId}');"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_flo"></use></svg>&nbsp;&nbsp;&nbsp;FPP&nbsp;&nbsp;&nbsp;</div>
								<c:if test="${v.pendientes > 0}"><div class="espa"></div>
								<div class="indicador">&nbsp;${v.pendientes}&nbsp;</div></c:if>
							</div></div>
							<div id="ju-${v.proyectoId}" class="cont-cab" style="margin: 5px 5px 5px 20px;"></div></c:if>
							<span class="separador"></span>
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
	</div>
	
	
	<datalist id="nombres">
		<c:forEach items="${proyectoNombs}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	<datalist id="participantes">
		<c:forEach items="${empleadoNomCompls}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	
	<script type="text/javascript">proyectoHisto({});</script>
	
	
</body>
</html>
