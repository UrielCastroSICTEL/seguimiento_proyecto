<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<body>
	
	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti"> <span>PROYECTO</span> </div>
		<div class="conte-main_conte_data_co">
			<br>
			<div class="form-secc">
				<div class="conte">
					<span class="titulo">DATOS GENERALES</span>
					<div class="inputs">
							<div class="form-input-grupo tercio">
								<div><span class="util_txt_azul_f">ID proyecto：</span> ${pro.proyectoIden}</div>
							</div>
						<div class="form-input-grupo tercio2">
							<div><span class="util_txt_azul_f">Nombre del proyecto：</span> ${pro.proyectoNomb}</div>
						</div>
						<div class="form-input-grupo comple">
							<div><span class="util_txt_azul_f">Responsable del proyecto：</span> <a class="util_link" href="mailto:${pro.empleado.empleadoEmail}">[${pro.empleado.empleadoEmail}]</a> ${pro.empleado.empleadoNomCompl}
								<span class="util_btn_svg"><svg class="medi" viewBox="0 0 32 32"><use xlink:href="#icon_util_ast"></use></svg></span>
							</div>
						</div>
						<div class="form-input-grupo mitad">
							<div><span class="util_txt_azul_f">Inicio：</span> <fmt:formatDate pattern="yyyy-MM-dd" value="${pro.proyectoHistoUltimo.proyectoHistoIni}"/>
								<span class="util_btn_svg" onclick="infoHisto('#iniHito', '#modalTemp');"><svg class="medi" viewBox="0 0 32 32"><use xlink:href="#icon_util_ast"></use></svg></span>
							</div>
						</div>
						<div class="form-input-grupo mitad">
							<div><span class="util_txt_azul_f">Fin：</span> <fmt:formatDate pattern="yyyy-MM-dd" value="${pro.proyectoHistoUltimo.proyectoHistoFin}"/>
								<span class="util_btn_svg" onclick="infoHisto('#finHito', '#modalTemp');"><svg class="medi" viewBox="0 0 32 32"><use xlink:href="#icon_util_ast"></use></svg></span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<c:if test="${pro.proyectoStatus != 'ELIMINADO' && pro.proyectoAct == true}"><div class="conte-main_conte_data_co-kpis">
				<div class="kpi link color-suc" onclick="obtenerHtml_dataForm_div('junta/list', {juntaStatus:'PENDIENTE', proyectoId: '${pro.proyectoId}', proyectoStatus:'${proyectoStatus}'}, '#conte-main_conte');">
					<svg viewBox="0 0 32 32"><use class="color-suc" xlink:href="#icon_menu_junt"></use></svg>
					<div class="kpi_txt msg-result err">
						<span class="kpi_label">JUNTAS NUEVAS</span>
						<span class="kpi_value"><fmt:formatNumber type="number" pattern="###,##0" value="${noActivo}"/></span>
					</div>
				</div>
				<div class="kpi link" onclick="obtenerHtml_dataForm_div('junta/list', {juntaStatus:'ACTUALMENTE', proyectoId: '${pro.proyectoId}', proyectoStatus:'${proyectoStatus}'}, '#conte-main_conte');">
					<svg viewBox="0 0 32 32"><use xlink:href="#icon_menu_junt"></use></svg>
					<div class="kpi_txt">
						<span class="kpi_label">JUNTAS RECIENTES</span>
						<span class="kpi_value"><fmt:formatNumber type="number" pattern="###,##0" value="${noActual}"/></span>
					</div>
				</div>
				<div class="kpi link color-err" onclick="obtenerHtml_dataForm_div('junta/list', {juntaStatus:'HISTORICO', proyectoId: '${pro.proyectoId}', proyectoStatus:'${proyectoStatus}'}, '#conte-main_conte');">
					<svg viewBox="0 0 32 32"><use class="color-err" xlink:href="#icon_menu_junt"></use></svg>
					<div class="kpi_txt">
						<span class="kpi_label">JUNTAS HISTORICO</span>
						<span class="kpi_value"><fmt:formatNumber type="number" pattern="###,##0" value="${noConclu}"/></span>
					</div>
				</div>
			</div>
			<div class="form-secc">
				<div id="inputs">
					<input class="button ok" type="button" value="CREAR JUNTA" onclick="obtenerHtml_dataForm_divConte('junta/form', {proyectoHistoId:${pro.proyectoHistoUltimo.proyectoHistoId},modal:'#modalGran'}, '#modalGran');">
				</div>
			</div></c:if>
			<c:if test="${pro.proyectoStatus == 'ELIMINADO' && pro.proyectoAct == true}"><div class="form-secc">
				<div class="conte">
					<span class="titulo">JUNTAS MINUTAS</span>
					<div id="inputs">
						<div class="form-input-grupo comple">
							<table class="report-basic">
								<thead><tr>
									<th align="left">No.</th>
									<th align="left">Nombre de junta</th>
									<th align="left">Fecha</th>
									<th align="left">Horario</th>
									<th align="left">Orden del día</th>
									<th align="left">Autor minuta</th>
									<th align="left">Minuta</th>
								</tr>
								<tr><td colspan="7" class="report-basic_separador"></td></tr>
								<tr><td colspan="7" class="report-basic_separador_w"></td></tr></thead>
								<tbody>
									<c:forEach items="${juntas}" var="j"><tr>
										<td>${j.juntaCon}</td>
										<td>${j.juntaNomb}</td>
										<td><fmt:formatDate pattern="yyyy-MM-dd" value="${j.juntaFecha}"/></td>
										<td><fmt:formatDate value="${j.juntaIni}" pattern="HH:mm"/> - <fmt:formatDate value="${j.juntaFin}" pattern="HH:mm"/></td>
										<td><a href="junta/resume/pdf/${j.juntaId}?dispo=inline" target="_blank"><span class="util_btn_svg"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></span></a></td>
										<td>${j.minuta.empleado.empleadoNomCompl}</td>
										<td><a href="minuta/resume/pdf/${j.minuta.minutaId}?dispo=inline" target="_blank"><span class="util_btn_svg"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></span></a></td>
									</tr></c:forEach>
									<tr><td colspan="7" class="report-basic_separador_w"></td></tr>
							</table>
						</div>
					</div>
				</div>
			</div></c:if>
			<div class="form-secc">
				<div class="conte">
					<span class="titulo">PARTICIPANTES</span>
					<div id="inputs">
						<div class="form-input-grupo comple">
							<table class="report-basic">
								<thead><tr>
									<th align="left">Nombre</th>
									<th align="left">Cargo</th>
									<th align="left">Correo</th>
									<th align="left">Teléfono<span class="util_btn_svg" onclick=""><svg class="medi" viewBox="0 0 32 32"><use xlink:href="#icon_util_ast"></use></svg></span></th>
								</tr>
								<tr><td colspan="4" class="report-basic_separador"></td></tr>
								<tr><td colspan="4" class="report-basic_separador_w"></td></tr></thead>
								<tbody>
									<c:forEach items="${pro.proyectoHistoUltimo.participantes}" var="p"><tr>
										<td>${p.empleado.empleadoNomCompl}</td>
										<td>${p.participanteCargo}</td>
										<td><a class="util_link" href="mailto:${p.empleado.empleadoEmail}">[${p.empleado.empleadoEmail}]</a></td>
										<td>${p.empleado.empleadoTel}</td>
									</tr></c:forEach>
									<tr><td colspan="3" class="report-basic_separador_w"></td></tr>
							</table>
						</div>
					</div>
				</div>
			</div>
			<div class="form-secc">
				<div class="conte">
					<span class="titulo">OBJETIVO DEL PROYECTO:</span>
					<div class="inputs">
						<div class="form-input-grupo comple">
							<div><span class="util_txt_azul_f">Objetivo del proyecto：<span class="util_btn_svg" onclick="infoHisto('#objetHito', '#modalTemp');"><svg class="medi" viewBox="0 0 32 32"><use xlink:href="#icon_util_ast"></use></svg></span></span></div>
							<div>${pro.proyectoHistoUltimo.proyectoHistoObjet}</div>
						</div>
						<div class="form-input-grupo comple">
							<div class="util-pos-left util_btn_svg" onclick="plegableDiv(true,'#divObjeMas');" id="plegable-DO"><svg class="gran" viewBox="0 0 20 20"><use xlink:href="#icon_util-do"></use></svg></div>
							<div class="util-pos-left util_btn_svg util-oculto" onclick="plegableDiv(false,'#divObjeMas');" id="plegable-UP"><svg class="gran" viewBox="0 0 20 20"><use xlink:href="#icon_util-up"></use></svg></div>
						</div>
						<div class="util-oculto" id="divObjeMas">
							<div class="form-input-grupo comple">
								<div><span class="util_txt_azul_f">Alcance del proyecto：<span class="util_btn_svg" onclick="infoHisto('#alcanHito', '#modalTemp');"><svg class="medi" viewBox="0 0 32 32"><use xlink:href="#icon_util_ast"></use></svg></span></span></div>
								<div>${pro.proyectoHistoUltimo.proyectoHistoAlcan}</div>
							</div>
							<div class="form-input-grupo comple">
								<div><span class="util_txt_azul_f">Beneficios del projecto：<span class="util_btn_svg" onclick="infoHisto('#benefHito', '#modalTemp');"><svg class="medi" viewBox="0 0 32 32"><use xlink:href="#icon_util_ast"></use></svg></span></span></div>
								<div>${pro.proyectoHistoUltimo.proyectoHistoBenef}</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="form-secc">
				<div class="conte">
					<span class="titulo">HISTORICOS</span>
					<div id="inputs">
						<div class="form-input-grupo comple">
							<table class="report-basic">
								<thead><tr>
									<th align="left">Fecha</th>
									<th align="left">Usuario que modifica</th>
									<th align="left">PDF</th>
								</tr>
								<tr><td colspan="3" class="report-basic_separador"></td></tr>
								<tr><td colspan="3" class="report-basic_separador_w"></td></tr></thead>
								<tbody>
									<c:forEach items="${histos}" var="h"><tr>
										<td><fmt:formatDate pattern="yyyy-MM-dd" value="${h.proyectoHistoFecha}"/></td>
										<td><a class="util_link" href="mailto:${h.empleado.empleadoEmail}">[${h.empleado.empleadoEmail}]</a> ${h.empleado.empleadoNomCompl}</td>
										<td><a href="proyecto/histo/pdf/${h.proyectoHistoId}?dispo=inline" target="_blank"><span class="util_btn_svg"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></span></a></td>
									</tr></c:forEach>
									<tr><td colspan="3" class="report-basic_separador_w"></td></tr>
							</table>
						</div>
					</div>
				</div>
			</div>
			<c:if test="${proyectoStatus != null && proyectoStatus != '' }"><div class="button-container">
				<div class="button ok" onclick="obtenerHtml_dataForm_div('proyecto/list', {proyectoStatus:'${proyectoStatus}'}, '#conte-main_conte');"><svg viewBox="0 0 250 250"><use xlink:href="#icon_util_atr"></use></svg></div>
			</div></c:if>
		</div>
	</div>
	
	<div class="modal" id="modalTemp">
		<div class="modal-contenido util-oculto" id="modalTempLoa">
			<div class="modal-contenido-none">
				<div class="loader">
					<div class="tile"></div>
				</div>
			</div>
		</div>
		<div class="modal-contenido util-oculto" id="modalTempResult">
			<div id="modalTempResultHtml">
				<div class="modal-contenido-none">
					<div class="loader">
						<div class="tile"></div>
					</div>
				</div>
			</div>
			<div id="modalTempBtn">
				<div class="modal-contenido-none">
					<input class="button ok" type="button" value="ok" onclick="$(modalTemp).hide();">
				</div>
			</div>
		</div>
	</div>
	
	<c:set var="temp" value="@@"/>	
	<div id="iniHito" class="util-oculto">
		<div class="form-secc">
			<c:forEach items="${histos}" var="h"><c:if test="${temp != h.proyectoHistoIni}"><div class="util_txt_azul_f"> Feha de registro: <fmt:formatDate pattern="yyyy-MM-dd" value="${h.proyectoHistoFecha}"/></div>
			<div><fmt:formatDate pattern="yyyy-MM-dd" value="${h.proyectoHistoIni}"/>&nbsp;</div><c:set var="temp" value="${h.proyectoHistoIni}"/></c:if></c:forEach>
		</div>
	</div>
	<c:set var="temp" value="@@"/>	
	<div id="finHito" class="util-oculto">
		<div class="form-secc">
			<c:forEach items="${histos}" var="h"><c:if test="${temp != h.proyectoHistoFin}"><div class="util_txt_azul_f"> Feha de registro: <fmt:formatDate pattern="yyyy-MM-dd" value="${h.proyectoHistoFecha}"/></div>
			<div><fmt:formatDate pattern="yyyy-MM-dd" value="${h.proyectoHistoFin}"/>&nbsp;</div><c:set var="temp" value="${h.proyectoHistoFin}"/></c:if></c:forEach>
		</div>
	</div>
	<c:set var="temp" value="@@"/>	
	<div id="objetHito" class="util-oculto">
		<div class="form-secc">
			<c:forEach items="${histos}" var="h"><c:if test="${temp != h.proyectoHistoObjet}"><div class="util_txt_azul_f"> Feha de registro: <fmt:formatDate pattern="yyyy-MM-dd" value="${h.proyectoHistoFecha}"/></div>
			<div>${h.proyectoHistoObjet}&nbsp;</div><c:set var="temp" value="${h.proyectoHistoObjet}"/></c:if></c:forEach>
		</div>
	</div>
	<c:set var="temp" value="@@"/>	
	<div id="alcanHito" class="util-oculto">
		<div class="form-secc">
			<c:forEach items="${histos}" var="h"><c:if test="${temp != h.proyectoHistoAlcan}"><div class="util_txt_azul_f"> Feha de registro: <fmt:formatDate pattern="yyyy-MM-dd" value="${h.proyectoHistoFecha}"/></div>
			<div>${h.proyectoHistoAlcan}&nbsp;</div><c:set var="temp" value="${h.proyectoHistoAlcan}"/></c:if></c:forEach>
		</div>
	</div>
	<c:set var="temp" value="@@"/>	
	<div id="benefHito" class="util-oculto">
		<div class="form-secc">
			<c:forEach items="${histos}" var="h"><c:if test="${temp != h.proyectoHistoBenef}"><div class="util_txt_azul_f"> Feha de registro: <fmt:formatDate pattern="yyyy-MM-dd" value="${h.proyectoHistoFecha}"/></div>
			<div>${h.proyectoHistoBenef}&nbsp;</div><c:set var="temp" value="${h.proyectoHistoBenef}"/></c:if></c:forEach>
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
	
	<div class="modal" id="modalGran">
		<div class="modal-contenido util-oculto" id="modalGranLoa">
			<div class="modal-contenido-none">
				<div class="loader">
					<div class="tile"></div>
				</div>
			</div>
		</div>
		<div class="modal-contenido-ext util-oculto" id="modalGranResult">
			<div id="modalGranResultHtml">
				<div class="modal-contenido-none">
					<div class="loader">
						<div class="tile"></div>
					</div>
				</div>
			</div>
		</div>
	</div>

</body>
</html>
