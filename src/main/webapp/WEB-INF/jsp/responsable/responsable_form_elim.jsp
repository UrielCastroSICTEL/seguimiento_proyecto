<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<body>

				<c:if test="${!permiso}"><div class="msg-result color-err">
					<div class="msg-result_ico"><svg viewBox="0 0 100 150"><use xlink:href="#icon_result_er"></use></svg></div>
					<div class="msg-result_txt"><h2>Error</h2><div>No cuenta con permisos para eliminar</div></div>
				</div>
				<div class="button-container">
					<div class="button ok" onclick="$('#modalInfo').hide();">OK</div>
				</div></c:if>
				<c:if test="${permiso}"><div class="modal-titulo">
					<h2 style="margin: 0px;">¿Estás seguro que deseas eliminar este responsable?</h2>
				</div>
				<div class="button-container">
					<div class="button er1" onclick="$('#modalInfo').hide();">CANCELAR</div>
					<div class="button-separador"></div>
					<div class="button er" onclick="responsableCancelar('${responsableId}')">ACEPTAR</div>
				</div></c:if>			
				<!-- <div class="button-container">
					<div class="button ok" onclick="limpiarModalIr('dashboard/info', '#modalInfo');">OK</div>
				</div> -->
</body>
</html>
