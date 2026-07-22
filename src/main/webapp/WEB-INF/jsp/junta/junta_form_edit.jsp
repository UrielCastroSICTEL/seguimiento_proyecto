<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<body>
	
	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti"> <span>JUNTA</span> </div>
		<div class="conte-main_conte_data_co">
			<br>
			<form action="javascript:void(formularioGuardarSerial('junta/guardar','#fromContrato', '#modalFormGuardar'));" id="fromContrato" enctype="multipart/form-data" onsubmit="return validarFormularioJunta();">
				<input type="hidden" name="proyectoHistoId" id="proyectoHistoId" value="${ph.proyectoHistoId}">
				<input type="hidden" name="proyectoId" id="proyectoId" value="${j.proyectoId}">
				<input type="hidden" name="juntaMeetingId" id="juntaMeetingId" value="${j.juntaMeetingId}">
				<input type="hidden" name="juntaId" id="juntaId" value="${j.juntaId}">
				<input type="hidden" name="juntaCon" id="juntaCon" value="${j.juntaCon}">
				<input type="hidden" name="flujoId" id="flujoId" value="${j.flujoId}">
				<input type="hidden" id="juntaAct" name="juntaAct" value="true">
				<input type="hidden" id="juntaStatus" name="juntaStatus" value="PENDIENTE">
				<div class="form-secc">
					<div class="conte">
						<span class="titulo">DATOS GENERALES</span>
						<div class="inputs">
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="juntaNomb">Asunto:</label>
								<div class="util-azul"><input type="hidden" id="juntaNomb" name="juntaNomb" value="${j.juntaNomb}"/>${j.juntaNomb}</div>
							</div>
							<div class="form-input-grupo mitad">
								<label class="grupo_label" for="juntaFecha">Fecha： </label>
								<input class="grupo_input" type="date" id="juntaFecha" name="juntaFecha" value="<fmt:formatDate pattern="yyyy-MM-dd" value="${j.juntaFecha}"/>">
							</div>
							<div class="form-input-grupo mitad">
							</div>
							<div class="form-input-grupo mitad">
								<label class="grupo_label" for="juntaIni">Hora inicio： </label>
								<input class="grupo_input" type="time" id="juntaIni" name="juntaIni" value="${j.juntaIni}">
							</div>
							<div class="form-input-grupo mitad">
								<label class="grupo_label" for="juntaFin">Hora fin： </label>
								<input class="grupo_input" type="time" id="juntaFin" name="juntaFin" value="${j.juntaFin}">
							</div>
						</div>
					</div>
				</div>
				<div class="form-secc">
					<div class="conte">
						<span class="titulo">ORDEN DE DÍA</span>
						<div id="inputs">
							<div class="form-input-grupo comple">
								<label class="grupo_label">Objetivo de la junta： </label>
								<textarea class="grupo_text" id="juntaObje" name="juntaObje" rows="3" cols="33">${j.juntaObje}</textarea>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label">Actividades： </label>
								<div class="grupo_add">
									<textarea class="grupo_text" id="actividadText" name="actividadText" rows="2" cols="33"></textarea>
									<span class="color-suc" onclick="agregarValor('actividadText', '#divActividades');"><svg viewBox="0 0 24 24"><use xlink:href="#icon_util_add"></use></svg></span>
								</div>
								<div id="divActividades" class="form-input-add-cont"><br>
									<c:forEach items="${actividades}" var="a"><div class="conteElement" id="r${a.actividadId}">
										<div class="numb">${a.actividadOrd}</div><div>${a.actividadText}</div>
										<div class="ico" onclick="eliminarValor('#r${a.actividadId}', '#divActividades');">
											<svg viewBox="0 0 260 280"><g><use xlink:href="#icon_util_del"></use></g></svg>
										</div>
										<input type="hidden" name="actividadTexts" value="${a.actividadText}">
										<input type="hidden" name="actividadIds" value="${a.actividadId}">
									</div></c:forEach>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-secc">
					<div class="conte">
						<span class="titulo">PARTICIPANTES</span>
						<div id="inputs">
							<div class="form-input-grupo comple">
								<table class="report-basic ">
									<thead><tr>
										<th align="left">Nombre</th>
										<th align="left">Correo</th>
									</tr>
									<tr><td colspan="3" class="report-basic_separador"></td></tr>
									<tr><td colspan="3" class="report-basic_separador_w"></td></tr></thead>
									<tbody>
										<c:forEach items="${ph.participantes}" var="p"><tr>
											<td><span class="util-font-s" >${p.empleado.empleadoNomCompl}</span></td>
											<td><a class="util_link util-font-s" href="mailto:${p.empleado.empleadoEmail}">[${p.empleado.empleadoEmail}]</a></td>
										</tr></c:forEach>
										<tr><td colspan="3" class="report-basic_separador_w"></td></tr>
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="form-secc">
					<input class="button ok" type="submit" value="GUARDAR">
				</div>			
				
			</form>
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

</body>
</html>
