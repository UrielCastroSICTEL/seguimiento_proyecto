<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti">CREAR JUNTA <span class="util-mayu color-err">[${flujo.flujoNomb}]</span></div>
		<div class="conte-main_conte_data_co util-txt-left">
			<br>
			
			<form action="javascript:void(formularioGuardarSerial('junta/guardar','#fromJunta', '#modalGran'));" id="fromJunta" enctype="multipart/form-data" onsubmit="return validarFormularioJunta();">
				<input type="hidden" name="proyectoHistoId" id="proyectoHistoId" value="${ph.proyectoHistoId}">
				<input type="hidden" name="proyectoId" id="proyectoId" value="${ph.proyectoId}">
				<input type="hidden" id="juntaStatus" name="juntaStatus" value="PENDIENTE">
				<input type="hidden" id="juntaAct" name="juntaAct" value="true">
				<input type="hidden" id="flujoId" name="flujoId" value="${flujo.flujoId}">
				<div class="form-secc">
					<div class="inputs">
						<div class="form-input-grupo mitad">
							<label class="grupo_label" for="juntaNomb">Asunto: </label>
							<input class="grupo_input" type="text" id="juntaNomb" name="juntaNomb" placeholder="Asunto de la junta" maxlength="160" value="${flujo.flujoNomb}">
						</div>
						<div class="form-input-grupo mitad">
							<label class="grupo_label" for="juntaFecha">Fecha： </label>
							<input class="grupo_input" type="date" id="juntaFecha" name="juntaFecha" value="<fmt:formatDate pattern="yyyy-MM-dd" value="${hoy}"/>">
						</div>
						<div class="form-input-grupo mitad">
							<label class="grupo_label" for="juntaIni">Hora inicio： </label>
							<input class="grupo_input" type="time" id="juntaIni" name="juntaIni" onchange="selectTime('#junta')"> 
						</div>
						<div class="form-input-grupo mitad">
							<label class="grupo_label" for="juntaFin">Hora fin： </label>
							<input class="grupo_input" type="time" id="juntaFin" name="juntaFin" onchange="selectTime('#junta')">
						</div>
					</div>
				</div>
				<div class="form-secc">
					<div class="conte">
						<span class="titulo">ORDEN DE DÍA</span>
						<div id="inputs">
							<div class="form-input-grupo comple">
								<label class="grupo_label">Objetivo de la junta： </label>
								<textarea class="grupo_text" id="juntaObje" name="juntaObje" rows="3" cols="33"></textarea>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label">Actividades： </label>
								<div class="grupo_add">
									<textarea class="grupo_text" id="actividadText" name="actividadText" rows="2" cols="33" maxlength="490"></textarea>
									<span class="color-suc" onclick="agregarValor('actividadText', '#divActividades');"><svg viewBox="0 0 24 24"><use xlink:href="#icon_util_add"></use></svg></span>
								</div>
								<div id="divActividades" class="form-input-add-cont"><br></div>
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
				<div class="form-input-grupo comple">
					<div class="botonera">
						<input class="button ok" type="submit" value="GUARDAR"> <!--  onclick="$('#juntaAgenda').val($('#editor > div').html());" -->
						<input class="button er" type="button" value="CANCELAR" onclick="$('${modal}').hide();">
						<!-- <input class="button er" type="button" value="xx" onclick="console.log($('#editor > div').html());"> -->
					</div>
				</div>
			</form>
			
		</div>
	</div>

	
 	<c:if test="${flujo.flujoEvadir}"><script type="text/javascript">$('#modalEvadir').css('display', 'flex');</script>
	<div class="modal" id="modalEvadir">
		<div class="modal-contenido" id="modalEvadirTxt">
			<div class="modal-titulo">
				<h2 style="margin: 0px;">¿Se llevará a cabo la junta de <span class="color-err">[${flujo.flujoNomb}]</span>?</h2>
			</div>
			<div class="button-container">
				<div class="button er" onclick="juntaEvadir('${ph.proyectoHistoId}','${flujo.flujoId}');">SALTAR JUNTA</div>
				<div class="button-separador"></div>
				<div class="button ok" onclick="$('#modalEvadir').hide();">SEGUIR NORMAL</div>
			</div>
		</div>
	</div></c:if> 
	

</body>
</html>
