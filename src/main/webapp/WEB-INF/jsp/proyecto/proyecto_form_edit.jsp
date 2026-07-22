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
			<form action="javascript:void(formularioGuardarSerial('proyecto/guardar','#fromContrato', '#modalFormGuardar'));" id="fromContrato" enctype="multipart/form-data" onsubmit="return validarFormularioProyecto();">
				<input type="hidden" name="proyectoHistoStatus" id="proyectoHistoStatus" value="ACTIVO">
				<input type="hidden" name="proyectoStatus" id="proyectoStatus" value="ACTIVO">
				<input type="hidden" name="proyectoId" id="proyectoId" value="${ph.proyectoId}">
				<input type="hidden" name="proyectoHistoId" id="proyectoHistoId" value="${ph.proyectoHistoId}">
				<input type="hidden" name="proyectoGrupoId" id="proyectoGrupoId" value="${ph.proyecto.proyectoGrupoId}">
				<input type="hidden" name="proyectoTeamId" id="proyectoTeamId" value="${ph.proyecto.proyectoTeamId}">
				<input type="hidden" name="proyectoResp" id="proyectoResp" value="${ph.proyecto.proyectoResp}">
				<input type="hidden" name="proyectoMemAdd" id="proyectoMemAdd" value="${ph.proyecto.proyectoMemAdd}">
				<div class="form-secc">
					<div class="conte">
						<span class="titulo">DATOS GENERALES</span>
						<div class="inputs">
							<div class="form-input-grupo tercio">
								<label class="grupo_label" for="proyectoIden">ID proyecto：</label>
								<div class="util-azul"><input type="hidden" id="proyectoIden" name="proyectoIden" value="${ph.proyecto.proyectoIden}"/>${ph.proyecto.proyectoIden}</div>
							</div>
							<div class="form-input-grupo tercio2">
								<label class="grupo_label" for="proyectoNomb">Nombre del proyecto：</label>
								<div class="util-azul"><input type="hidden" id="proyectoNomb" name="proyectoNomb" value="${ph.proyecto.proyectoNomb}"/>${ph.proyecto.proyectoNomb}</div>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoResp">Responsable del proyecto：</label>
								<div class="util-azul"><input type="hidden" id="responsables" name="responsables" value="[${ph.proyecto.empleado.empleadoEmail}] ${ph.proyecto.empleado.empleadoNomCompl}"/>${ph.proyecto.empleado.empleadoNomCompl}</div>
							</div>
							<div class="form-input-grupo mitad">
								<label class="grupo_label" for="proyectoIni">Inicio：</label>
								<input class="grupo_input" type="date" id="proyectoHistoIni" name="proyectoHistoIni" placeholder="Inicio" value="<fmt:formatDate pattern="yyyy-MM-dd" value="${ph.proyectoHistoIni}"/>">
							</div>
							<div class="form-input-grupo mitad">
								<label class="grupo_label" for="proyectoFin">Fin：</label>
								<input class="grupo_input" type="date" id="proyectoHistoFin" name="proyectoHistoFin" placeholder="Fin" value="<fmt:formatDate pattern="yyyy-MM-dd" value="${ph.proyectoHistoFin}"/>">
							</div>
						</div>
					</div>
				</div>
				<div class="form-secc">
					<div class="conte">
						<span class="titulo">PARTICIPANTES</span>
						<div id="inputfiles">
							<div class="inputs">								
								<div class="form-input-grupo mitad">
									<div class="grupo_add">
										<input class="grupo_input" type="text" id="participantes" name="participantes" placeholder="Nombre/Email" list="participanteList" autocomplete="off">
										<div class="grupo_edit_c" onclick="obtenerHtml_dataForm_divConte('catalogo/usuario_form', {empleadoTipo:'PARTICIPANTE',list:'participante'}, '#modalForm')"><div class="grupo_edit"><svg viewBox="0 0 32 32"><use xlink:href="#icon_util_edit"></use></svg></div></div>
									</div>
								</div>
								<div class="form-input-grupo mitad">
									<div class="grupo_add">
										<input class="grupo_input" type="text" id="participanteTxts" name="participantes" placeholder="Cargo" list="participanteTxtList" autocomplete="off">
										<span class="color-suc" onclick="agregarEmpleado('participante', '#divParticipantes');"><svg viewBox="0 0 24 24"><use xlink:href="#icon_util_add"></use></svg></span>
									</div>
								</div>
								<div class="form-input-grupo comple">
									<div id="divParticipantes" class="form-input-add-cont"><br>
										<c:forEach items="${ph.participantes}" var="p"><div class="conteElement" id="participante${p.empleado.empleadoId}">
											<div>[${p.empleado.empleadoEmail}] ${p.empleado.empleadoNomCompl}&nbsp;-&nbsp;${p.participanteCargo}</div>
											<div class="ico" onclick="eliminarElemento('#participante${p.empleado.empleadoId}');">
											<svg viewBox="0 0 260 280"><use xlink:href="#icon_util_del"></use></svg></div>
											<input type="hidden" data-si="${p.empleado.empleadoEmail}" name="participante" value="${p.empleado.empleadoId}">
											<input type="hidden" name="participanteCargo" value="${p.participanteCargo} ">
										</div></c:forEach>
									</div>
								</div>
							<%-- <div class="form-input-grupo comple">
								<div class="grupo_add">
									<input class="grupo_input" type="text" id="participantes" name="participantes" placeholder="Nombre/Email" list="participanteList" autocomplete="off">
									<span class="color-suc" onclick="agregarElemento('participante', '#divParticipantes');"><svg viewBox="0 0 24 24"><use xlink:href="#icon_util_add"></use></svg></span>
									<div class="grupo_edit_c" onclick="obtenerHtml_dataForm_divConte('catalogo/usuario_form', {empleadoTipo:'PARTICIPANTE',list:'participante'}, '#modalForm')"><div class="grupo_edit"><svg viewBox="0 0 32 32"><use xlink:href="#icon_util_edit"></use></svg></div></div>
								</div>
								<div id="divParticipantes" class="form-input-add-cont">
									<c:forEach items="${ph.participantes}" var="p"><div class="conteElement" id="participante${p.empleado.empleadoId}">
										<div>[${p.empleado.empleadoEmail}] ${p.empleado.empleadoNomCompl}&nbsp;-&nbsp;${p.participanteCargo}</div>
										<div class="ico" onclick="eliminarElemento('#participante${p.empleado.empleadoId}');">
										<svg viewBox="0 0 260 280"><use xlink:href="#icon_util_del"></use></svg></div>
										<input type="hidden" data-si="${p.empleado.empleadoEmail}" name="participante" value="${p.empleado.empleadoId}">
									</div></c:forEach>
								</div>
							</div> --%>
							</div>
						</div>
					</div>
				</div>
				<div class="form-secc">
					<div class="conte">
						<span class="titulo">OBJETIVO DEL PROYECTO:</span>
						<div class="inputs">
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoHistoObjet">Objetivo del proyecto：</label>
								<textarea id="proyectoHistoObjet" name="proyectoHistoObjet" rows="5" cols="33">${ph.proyectoHistoObjet}</textarea>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoHistoAlcan">Alcance del proyecto：</label>
								<textarea id="proyectoHistoAlcan" name="proyectoHistoAlcan" rows="5" cols="33">${ph.proyectoHistoAlcan}</textarea>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoHistoBenef">Beneficios del projecto：</label>
								<textarea id="proyectoHistoBenef" name="proyectoHistoBenef" rows="5" cols="33">${ph.proyectoHistoBenef}</textarea>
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
	
	<datalist id="participanteList">
		<c:forEach items="${empleados_p}" var="v"><option data-id="${v.empleadoId}" data-si="${v.empleadoEmail}" value="[${v.empleadoEmail}] ${v.empleadoNomCompl}"></option></c:forEach>
	</datalist>
	<datalist id="participanteTxtList">
		<c:forEach items="${cargos}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	<datalist id="responsableList">
		<c:forEach items="${empleados_r}" var="v"><option data-id="${v.empleadoId}" data-si="${v.empleadoEmail}" value="[${v.empleadoEmail}] ${v.empleadoNomCompl}"></option></c:forEach>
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
