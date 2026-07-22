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
					<span class="titulo">DATOS DEL PROYECTO</span>
					<div class="inputs">
						<div class="form-input-grupo comple">
							<div><span class="util_txt_azul_f">Nombre del proyecto：</span> ${pro.proyectoNomb}</div>
						</div>
						<div class="form-input-grupo comple">
							<div><span class="util_txt_azul_f">Responsable del proyecto：</span> <a class="util_link" href="mailto:${pro.empleado.empleadoEmail}">[${pro.empleado.empleadoEmail}]</a> ${pro.empleado.empleadoNomCompl}
							</div>
						</div>
						<div class="form-input-grupo mitad">
							<div><span class="util_txt_azul_f">Inicio：</span> <fmt:formatDate pattern="yyyy-MM-dd" value="${pro.proyectoHistoUltimo.proyectoHistoIni}"/>
							</div>
						</div>
						<div class="form-input-grupo mitad">
							<div><span class="util_txt_azul_f">Fin：</span> <fmt:formatDate pattern="yyyy-MM-dd" value="${pro.proyectoHistoUltimo.proyectoHistoFin}"/>
							</div>
						</div>
						<div class="form-input-grupo comple">
							<div><span class="util_txt_azul_f">Objetivo del proyecto：</span></div>
							<div>${pro.proyectoHistoUltimo.proyectoHistoObjet}</div>
						</div>
					</div>
				</div>
			</div>
			<div class="form-secc">
				<div class="conte">
					<span class="titulo">DATOS DE LA JUNTA <c:if test="${junta.juntaStatus == 'EVADIDA'}"><span class="color-err">${junta.juntaStatus}</span></c:if></span>
					<div class="inputs">
						<div class="form-input-grupo comple">
							<div><span class="util_txt_azul_f">Nombre de la junta：</span> ${junta.juntaNomb}</div>
						</div>
						<div class="form-input-grupo comple">
							<div><span class="util_txt_azul_f"><c:if test="${junta.juntaStatus != 'EVADIDA'}">Creada por: </c:if><c:if test="${junta.juntaStatus == 'EVADIDA'}">Evadida por: </c:if></span> <a class="util_link" href="mailto:${junta.empleado.empleadoEmail}">[${junta.empleado.empleadoEmail}]</a> ${junta.empleado.empleadoNomCompl}</div>
						</div>
						<div class="form-input-grupo mitad">
							<div><span class="util_txt_azul_f">Fecha：</span> <fmt:formatDate pattern="yyyy-MM-dd" value="${junta.juntaFecha}"/></div>
						</div>
						<c:if test="${junta.juntaStatus != 'EVADIDA'}"><div class="form-input-grupo mitad">
							<div><span class="util_txt_azul_f">Horario：</span> <fmt:formatDate value="${junta.juntaIni}" pattern="HH:mm"/> - <fmt:formatDate value="${junta.juntaFin}" pattern="HH:mm"/></div>
						</div></c:if>
					</div>
				</div>
			</div>
			<form action="javascript:void(formularioGuardarSerial('minuta/guardar','#fromMinuta', '#modalFormGuardar'));" id="fromMinuta" enctype="multipart/form-data" onsubmit="return validarFormularioMinuta();">
			<input type="hidden" name="proyectoId" id="proyectoId" value="${junta.proyectoId}">
			<input type="hidden" name="juntaId" id="juntaId" value="${junta.juntaId}">
			<input type="hidden" name="minutaNomb" id="minutaNomb" value="${junta.juntaNomb}">
			<c:if test="${junta.minutaId == null}"><div class="form-secc">
				<div class="conte">
					<span class="titulo">DATOS DE LA MINUTA</span>
					
					<div class="inputs">
						<div class="form-input-grupo tercio">
							<label class="grupo_label" for="minutaFecha">Fecha： </label>
							<input class="grupo_input" type="date" id="minutaFecha" name="minutaFecha" value="<fmt:formatDate pattern="yyyy-MM-dd" value="${junta.juntaFecha}"/>">
						</div>
						<div class="form-input-grupo tercio">
							<label class="grupo_label" for="minutaIni">Hora inicio： </label>
							<input class="grupo_input" type="time" id="minutaIni" name="minutaIni" value="<fmt:formatDate value="${junta.juntaIni}" pattern="HH:mm"/>" onchange="selectTime('#minuta')">
						</div>
						<div class="form-input-grupo tercio">
							<label class="grupo_label" for="minutaFin">Hora fin： </label>
							<input class="grupo_input" type="time" id="minutaFin" name="minutaFin" value="<fmt:formatDate value="${junta.juntaFin}" pattern="HH:mm"/>" onchange="selectTime('#minuta')">
						</div>
					</div>
					<div class="inputs">
						<div class="form-input-grupo comple">
							<label class="grupo_label">Objetivo de la junta： </label>
							<textarea class="grupo_text" id="minutaObj" name="minutaObj" rows="3" cols="33">${junta.juntaObje}</textarea>
						</div>							
					</div>
					<div class="inputs">
						<div class="form-input-grupo comple">
							<label class="grupo_label" for="juntaFecha">Participantes：</label>
						</div>
						<c:forEach items="${pro.proyectoHistoUltimo.participantes}" var="p"><div class="form-input-grupo mitad">
							<span class="util_txt_azul_f">${p.empleado.empleadoNomCompl}</span>
							<input type="hidden" name="participante" value="${p.empleado.empleadoId}">
						</div>
						<div class="form-input-grupo mitad">
							<input class="grupo_input" type="text" id="participanteCargo" name="participanteCargo" placeholder="Cargo.." value="${p.participanteCargo}" maxlength="50">
						</div></c:forEach>
					</div>
					
					<div id="inputs">
						<div class="form-input-grupo comple">
							<label class="grupo_label" for="juntaFecha">Agenda：</label>
						</div>
						<div class="form-input-grupo comple">
							<div class="grupo_add">
								<textarea class="grupo_text" id="agendaText" name="actividadText" rows="2" cols="33" maxlength="490"></textarea>
								<span class="color-suc" onclick="agregarValor('agendaText', '#divActividades');"><svg viewBox="0 0 24 24"><use xlink:href="#icon_util_add"></use></svg></span>
							</div>
							<div id="divActividades" class="form-input-add-cont"><br>
								<c:forEach items="${actividades}" var="a"><div class="conteElement" id="r${a.actividadId}">
									<div class="numb">${a.actividadOrd}</div><div>${a.actividadText}</div>
									<div class="ico" onclick="eliminarValor('#r${a.actividadId}', '#divActividades');">
										<svg viewBox="0 0 260 280"><g><use xlink:href="#icon_util_del"></use></g></svg>
									</div>
									<input type="hidden" name="agendaTexts" value="${a.actividadText}">
									<input type="hidden" name="agendaIds">
								</div></c:forEach>
							</div>
						</div>
					</div>		
					<div class="inputs">
					</div>
					
					<div id="inputs">
						<div class="form-input-grupo comple">
							<label class="grupo_label" for="juntaFecha">Puntos a tratar：</label>
						</div>
						<div class="form-input-grupo comple">
							<div class="grupo_add">
								<textarea class="grupo_text" id="puntosText" name="puntosText" rows="2" cols="33" maxlength="490"></textarea>
								<span class="color-suc" onclick="agregarValor('puntosText', '#divPuntos');"><svg viewBox="0 0 24 24"><use xlink:href="#icon_util_add"></use></svg></span>
							</div>
							<div id="divPuntos" class="form-input-add-cont"><br>
								<c:forEach items="${actividades}" var="a"><div class="conteElement" id="p${a.actividadId}">
									<div class="numb">${a.actividadOrd}</div><div>${a.actividadText}</div>
									<div class="ico" onclick="eliminarValor('#p${a.actividadId}', '#divPuntos');">
										<svg viewBox="0 0 260 280"><use xlink:href="#icon_util_del"></use></svg>
									</div>
									<input type="hidden" name="puntosTexts" value="${a.actividadText}">
									<input type="hidden" name="puntosIds">
								</div></c:forEach>
							</div>
						</div>
					</div>	
					<div class="inputs">
						<div class="form-input-grupo comple">
							<label class="grupo_label">Acuerdos y compromisos： </label>
						</div>
						<div id="divAc"><br>
							<div class="util_tab_row util_txt_azul_f"><div class="util_tab_cel">No.</div><div class="util_tab_cel">A</div><div class="util_tab_cel">C</div><div class="util_tab_cel">Acuerdo y/o Compromiso</div><div class="util_tab_cel">Responsable</div><div class="util_tab_cel">Inicio</div><div class="util_tab_cel">Fin</div></div>
						</div>
					</div>
					<div class="inputs">
						<br>
						<br>
					</div>
					<div class="inputs">
						<div class="form-input-grupo comple">
							<div class="botonera">
							<input class="button bu" type="button" value="AGREGAR ACUERDO" onclick="obtenerHtml_dataForm_divConte('minuta/acuerdo/form', {}, '#modalForm')">
							<input class="button bu" type="button" value="AGREGAR COMPROMISO" onclick="obtenerHtml_dataForm_divConte('minuta/compro/form', {proyectoId: '${junta.proyectoId}'}, '#modalForm')">
							</div>
						</div>			
					</div>	
					<div class="inputs">
						<div class="form-input-grupo comple">
							<label class="grupo_label">Observaciones： </label>
							<textarea class="grupo_text" id="minutaObs" name="minutaObs" rows="3" cols="33"></textarea>
						</div>							
					</div>
					<div id="inputs">
						<input class="button ok" type="submit" value="CREAR MINUTA">
					</div>
				</div>
			</div></c:if>
			</form>
			<c:if test="${junta.minutaId != null && junta.juntaStatus != 'EVADIDA'}"><div class="form-secc">
				<div class="conte">
					<span class="titulo">DATOS DE LA MINUTA</span>
					<div class="inputs">
						<div class="form-input-grupo mitad">
							<div><span class="util_txt_azul_f">Fecha：</span> <fmt:formatDate pattern="yyyy-MM-dd" value="${junta.juntaFecha}"/></div>
						</div>
						<div class="form-input-grupo mitad">
							<div><span class="util_txt_azul_f">Horario：</span> <fmt:formatDate value="${junta.juntaIni}" pattern="HH:mm"/> - <fmt:formatDate value="${junta.juntaFin}" pattern="HH:mm"/></div>
						</div>
					</div>
					<div class="inputs">
						<embed src="data:application/pdf;base64,${dataPdf}" type="application/pdf" width="100%" height="600px" />
					</div>
				</div>
			</div></c:if>
			<c:if test="${proyectoStatus != null && proyectoStatus != '' }"><div class="button-container">
				<div class="button ok" onclick="obtenerHtml_dataForm_div('junta/list', {juntaStatus:'${juntaStatus}', proyectoId: '${pro.proyectoId}', proyectoStatus:'${proyectoStatus}'}, '#conte-main_conte');"><svg viewBox="0 0 250 250"><use xlink:href="#icon_util_atr"></use></svg></div>
			</div></c:if>
		</div>
	</div>
	
	<datalist id="participanteTxtList">
		<c:forEach items="${cargos}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	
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

</body>
</html>
