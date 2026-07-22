<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<body>
				<form action="javascript:void(proyectoReasignar('${uuid}',$('#proyectoResp').val()));" onsubmit="return validarFormularioReasig();">
				<input type="hidden" name="proyectoResp" id="proyectoResp" value="">
				<div class="modal-titulo">
					<div class="form-input-grupo comple">
						<label class="grupo_label" for="fianzaContrato">Nuevo responsable del proyecto：</label>
						<div class="grupo_add">
							<input class="grupo_input" type="text" id="responsables" name="responsables" placeholder="Responsable del proyecto：" list="responsableList" autocomplete="off" onchange="obtenerVal('#responsable', '#proyectoResp');">
							<div class="grupo_edit_c" onclick="obtenerHtml_dataForm_divConte('catalogo/usuario_form', {empleadoTipo:'RESPONSABLE',list:'responsable'}, '#modalFormSec')"><div class="grupo_edit"><svg viewBox="0 0 32 32"><use xlink:href="#icon_util_edit"></use></svg></div></div>
						</div>
					</div>
				</div>
				<div class="button-container">
					<div class="button er" onclick="$('#modalInfo').hide();">CANCELAR</div>
					<div class="button-separador"></div>
					<button class="button er1" type="submit">REASIGNAR</button>
				</div>
				</form>

				<div class="modal" id="modalFormSec">
					<div class="modal-contenido util-oculto" id="modalFormSecLoa">
						<div class="modal-contenido-none">
							<div class="loader">
								<div class="tile"></div>
							</div>
						</div>
					</div>
					<div class="modal-contenido util-oculto" id="modalFormSecResult">
						<div id="modalFormSecResultHtml">
							<div class="modal-contenido-none">
								<div class="loader">
									<div class="tile"></div>
								</div>
							</div>
						</div>
					</div>
				</div>
				
				
				<datalist id="responsableList">
					<c:forEach items="${empleados_r}" var="v"><option data-id="${v.empleadoId}" data-si="${v.empleadoEmail}" value="[${v.empleadoEmail}] ${v.empleadoNomCompl}"></option></c:forEach>
				</datalist>

</body>
</html>
