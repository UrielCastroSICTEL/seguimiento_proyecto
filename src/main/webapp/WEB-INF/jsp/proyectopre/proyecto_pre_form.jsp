<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="jakarta.tags.functions" prefix="fn"%>
<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti">SOLICITUD ID DE PROYECTO</div>
		<div class="conte-main_conte_data_co">
			<br>
			
			<form action="javascript:void(formularioGuardarSerial('proyecto/pre/guardar','#fromContrato', '#modalFormGuardar'));" id="fromContrato" enctype="multipart/form-data" onsubmit="return validarFormularioId();">
				<input type="hidden" name="proyectoHistos" id="proyectoHistos" value="ACTIVO">
				<input type="hidden" name="proyectoStatus" id="proyectoStatus" value="ACTIVO">
				<input type="hidden" name="proyectoResp" id="proyectoResp" value="">
				<div class="form-secc">
					<div class="conte">
						<span class="titulo">DATOS GENERALES</span>
						<div class="inputs">
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoStat">02 INFORMAR SI ES PROYECTO NUEVO / CONTINUIDAD / RENOVACIÓN：</label>
								<input class="grupo_input" type="text" id="proyectoStat" name="proyectoStat" autocomplete="off" list="status">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoNomb">03 NOMBRE DEL PROYECTO：</label>
								<input class="grupo_input" type="text" id="proyectoNomb" name="proyectoNomb" autocomplete="off" placeholder="Nombre del proyecto" >
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoEmis">04 EMISOR：</label>
								<input class="grupo_input" type="text" id="proyectoEmis" name="proyectoEmis" autocomplete="off" list="emisores">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoClie">05 CLIENTE：</label>
								<input class="grupo_input" type="text" id="proyectoClie" name="proyectoClie" autocomplete="off" list="clientes">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoDesc">06 DESCRIPCIÓN DE PROYECTO：</label>
								<input class="grupo_input" type="text" id="proyectoDesc" name="proyectoDesc" autocomplete="off">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoAsig">07 PM ASIGNADO：</label>
								<input class="grupo_input" type="text" id="proyectoAsig" name="proyectoAsig" autocomplete="off" list="pms">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoVede">08 VENDEDOR：</label>
								<input class="grupo_input" type="text" id="proyectoVede" name="proyectoVede" autocomplete="off" list="vendedores">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoDura">09 DURACIÓN DEL PROYECTO：</label>
								<input class="grupo_input" type="text" id="proyectoDura" name="proyectoDura" autocomplete="off">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoArea">10 ÁREA：</label>
								<input class="grupo_input" type="text" id="proyectoArea" name="proyectoArea" autocomplete="off" list="areas">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoCeCos">11 CENTRO DE COSTOS：</label>
								<input class="grupo_input" type="text" id="proyectoCeCos" name="proyectoCeCos" autocomplete="off" list="centros">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoOper">12 OPERACIONES：</label>
								<input class="grupo_input" type="text" id="proyectoOper" name="proyectoOper" autocomplete="off" list="operas">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoMonto">13 MONTO DEL PROYECTO：</label>
								<input class="grupo_input" type="text" id="proyectoMonto" name="proyectoMonto" autocomplete="off" onfocus="onFocusNum(this)" onblur="onBlurNum(this);">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoFaMo">14 MONTO A FACTURAR：</label>
								<input class="grupo_input" type="text" id="proyectoFaMo" name="proyectoFaMo" autocomplete="off" onfocus="onFocusNum(this)" onblur="onBlurNum(this);">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoFaFe">15 FECHA COMIENZO FACTURACIÓN：</label>
								<input class="grupo_input" type="date" id="proyectoFaFe" name="proyectoFaFe" autocomplete="off">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoFaEm">16 TOTAL DE FACTURAS A EMITIR：</label>
								<input class="grupo_input" type="number" id="proyectoFaEm" name="proyectoFaEm" autocomplete="off">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoDiaCr">17 DÍAS DE CRÉDITO (previamente documentos enviados para evaluación)：</label>
								<input class="grupo_input" type="number" id="proyectoDiaCr" name=proyectoDiaCr autocomplete="off">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoCobr">18 CONTACTO DE COBRANZA：</label>
								<input class="grupo_input" type="text" id="proyectoCobr" name="proyectoCobr" autocomplete="off">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoFiAp">19 APLICA FIANZA：</label>
								<input class="grupo_input" type="text" id="proyectoFiAp" name="proyectoFiAp" autocomplete="off" list="sino">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoPrev">20 LIDER DE PREVENTA：</label>
								<input class="grupo_input" type="text" id="proyectoPrev" name="proyectoPrev" autocomplete="off" list="colaboladores">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoFaPo">21 PORTAL DE FACTURACION：</label>
								<input class="grupo_input" type="text" id="proyectoFaPo" name="proyectoFaPo" autocomplete="off" list="sino">
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="fianzaContrato">Vo. Bo.：</label>
								<div class="grupo_add">
									<input class="grupo_input" type="text" id="responsables" name="responsables" placeholder="Responsable del Vo. Bo.：" list="responsableList" autocomplete="off" onchange="obtenerVal('#responsable', '#proyectoResp');">
									<div class="grupo_edit_c" onclick="obtenerHtml_dataForm_divConte('catalogo/usuario_form', {empleadoTipo:'RESPONSABLE',list:'responsable'}, '#modalForm')"><div class="grupo_edit"><svg viewBox="0 0 32 32"><use xlink:href="#icon_util_edit"></use></svg></div></div>
								</div>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="fianzaContrato">Con copia：</label>
								<div class="grupo_add">
									<input class="grupo_input" type="text" id="participantes" name="participantes" placeholder="Nombre/Email" list="participanteList" autocomplete="off">
									<div class="grupo_edit_c" onclick="obtenerHtml_dataForm_divConte('catalogo/usuario_form', {empleadoTipo:'PARTICIPANTE',list:'participante'}, '#modalForm')"><div class="grupo_edit"><svg viewBox="0 0 32 32"><use xlink:href="#icon_util_edit"></use></svg></div></div>
									<span class="color-suc" onclick="agregarElemento('participante', '#divParticipantes');"><svg viewBox="0 0 24 24"><use xlink:href="#icon_util_add"></use></svg></span>
								</div>
							</div>
							<div class="form-input-grupo comple">
								<div id="divParticipantes" class="form-input-add-cont"><br></div>
							</div>
							<div class="form-input-grupo comple">
								<label class="grupo_label" for="proyectoFaPo">Responsables：</label>
								<c:forEach items="${responsables}" var="v"><div class="project-box-wrapper" id="p_${v.responsableId}">
									<div class="proyecto">
										<div class="cont">
											<div class="cont-cab">
												<span><span class="titulo-01"><b><a class="link" href="mailto:${v.responsableEmail}">[${v.responsableEmail}]</a></b> - </span><span class="titulo-02">${v.responsableNomCompl}</span></span>
												<span class="separador"></span>
											</div>
										</div>
									</div>
								</div></c:forEach>
							</div>
						</div>
					</div>
				</div>
				<div class="form-secc">
					<input class="button ok" type="submit" value="GUARDAR">
				</div>
			</form>
				
				<datalist id="status">
					<option value="PROYECTO NUEVO"></option>
					<option value="CONTINUIDAD"></option>
					<option value="RENOVACIÓN"></option>
				</datalist>	
				
				<datalist id="emisores">
					<option value="EXPERTOS EN COMPUTO Y COMUNICACIONES, SA DE CV"></option>
					<option value="SICTEL SOLUCIONES TI SA DE CV"></option>
					<option value="CONSORCIO INMOCONSTRUCTOR INMX"></option>
					<option value="TECHNOLOGIT GROUP DE MEXICO"></option>
					<option value="SICZEM INGENIERIA Y CONSTRUCCION MEXICO"></option>
					<option value="CONSTRUCTORA HHE"></option>
				</datalist>
				
				<datalist id="colaboladores">
					<c:forEach items="${emails}" var="v"><option value="${fn:toUpperCase(v.val)}"></option></c:forEach>
				</datalist>
				
				
				<datalist id="sino">
					<option value="SI"></option>
					<option value="NO"></option>
				</datalist>	
			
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
	<datalist id="pms">
		<c:forEach items="${pms}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	<datalist id="vendedores">
		<c:forEach items="${vendedores}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	<datalist id="areas">
		<c:forEach items="${areas}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	<datalist id="centros">
		<c:forEach items="${centros}" var="v"><option value="${v}"></option></c:forEach>
	</datalist>
	<datalist id="operas">
		<c:forEach items="${operas}" var="v"><option value="${v}"></option></c:forEach>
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
