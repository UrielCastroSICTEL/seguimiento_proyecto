<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti">ALTA DE PROYECTO</div>
		<div class="conte-main_conte_data_co">
			<br>
			
			<form action="javascript:void(formularioGuardarSerial('proyecto/guardar','#fromContrato', '#modalFormGuardar'));" id="fromContrato" enctype="multipart/form-data" onsubmit="return validarFormularioProyecto();">
				<input type="hidden" name="proyectoHistoStatus" id="proyectoHistoStatus" value="ACTIVO">
				<input type="hidden" name="proyectoStatus" id="proyectoStatus" value="ACTIVO">
				<input type="hidden" name="proyectoMemAdd" id="proyectoMemAdd" value="false">
				<input type="hidden" name="proyectoResp" id="proyectoResp" value="">
				<input type="hidden" name="altaId" id="altaId" value="${altaId}">
				<div class="form-secc">
					<div class="conte">
						<span class="titulo">DATOS GENERALES</span>
						<div class="inputs">
							<div class="form-input-grupo tercio">
								<label class="grupo_label" for="proyectoIden">ID proyecto：</label>
								<input class="grupo_input" type="text" id="proyectoIden" name="proyectoIden" placeholder="Id" maxlength="8" onchange="validarIdProy('catalogo/proyecto/existe', '#proyectoIden')" value="${proyectoIden}">
							</div>
							<div class="form-input-grupo tercio2">
								<label class="grupo_label" for="proyectoNomb">Nombre del proyecto：</label>
								<input class="grupo_input" type="text" id="proyectoNomb" name="proyectoNomb" placeholder="Nombre del proyecto" maxlength="120" value="${proyectoNomb}">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="fianzaContrato">Responsable del proyecto：</label>
								<div class="grupo_add">
									<input class="grupo_input" type="text" id="responsables" name="responsables" placeholder="Responsable del proyecto：" list="responsableList" autocomplete="off" onchange="obtenerVal('#responsable', '#proyectoResp');">
									<div class="grupo_edit_c" onclick="obtenerHtml_dataForm_divConte('catalogo/usuario_form', {empleadoTipo:'RESPONSABLE',list:'responsable'}, '#modalForm')">
										<div class="grupo_edit">
											<svg viewBox="0 0 32 32"><use xlink:href="#icon_util_edit"></use></svg>
										</div>
									</div>
								</div>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoIni">Proyecto Tipo：</label>
								<select class="grupo_input" id="proyectoTipo" name="proyectoTipo">
									<option disabled selected value></option>
									<option value="IP">IP</option>
									<option value="Carrier">Carrier</option>
									<option value="Gobierno">Gobierno</option>
									<option value="Telmex">Telmex</option>
								</select>
							</div>
							<div class="form-input-grupo mitad">
								<label class="grupo_label" for="proyectoIni">Inicio：</label>
								<input class="grupo_input" type="date" id="proyectoHistoIni" name="proyectoHistoIni" onchange="selectDate('#proyectoHisto')">
							</div>
							<div class="form-input-grupo mitad">
								<label class="grupo_label" for="proyectoFin">Fin：</label>
								<input class="grupo_input" type="date" id="proyectoHistoFin" name="proyectoHistoFin" onchange="selectDate('#proyectoHisto')">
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
										<input class="grupo_input" type="text" id="participanteTxts" name="participantes" placeholder="Cargo" list="participanteTxtList" autocomplete="off" maxlength="50">
										<span class="color-suc" onclick="agregarEmpleado('participante', '#divParticipantes');"><svg viewBox="0 0 24 24"><use xlink:href="#icon_util_add"></use></svg></span>
									</div>
								</div>
								<div class="form-input-grupo comple">
									<div id="divParticipantes" class="form-input-add-cont"><br></div>
								</div>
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
								<textarea id="proyectoHistoObjet" name="proyectoHistoObjet" rows="5" cols="33"></textarea>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoHistoAlcan">Alcance del proyecto：</label>
								<textarea id="proyectoHistoAlcan" name="proyectoHistoAlcan" rows="5" cols="33"></textarea>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoHistoBenef">Beneficios del projecto：</label>
								<textarea id="proyectoHistoBenef" name="proyectoHistoBenef" rows="5" cols="33"></textarea>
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
