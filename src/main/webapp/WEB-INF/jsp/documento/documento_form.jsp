<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti" style="padding-bottom: 0px;">CARGAR ARCHIVO - ${documento.documentoTipo.toUpperCase()}</div>
		<div class="conte-main_conte_data_ti"><span class="util-mayu color-err">[${documento.proyecto.proyectoIden} | ${documento.proyecto.proyectoNomb}]</span></div>
		<div class="conte-main_conte_data_co util-txt-left">
			<br>
			
			<form action="javascript:void(formularioGuardarSerial('documento/guardar','#fromSow', '${modal}'));" id="fromSow" enctype="multipart/form-data"<c:if test="${documento.documentoTipo == 'SOW'}"> onsubmit="return validarFormularioDocumento();"</c:if><c:if test="${documento.documentoTipo == '--Tiempos de entrega (ETA)'}"> onsubmit="return validarFormularioEta();"</c:if>>
				<input type="hidden" name="documentoId" id="documentoId" value="${documento.documentoId}">
				<input type="hidden" name="proyectoId" id="proyectoId" value="${documento.proyecto.proyectoId}">
				<input type="hidden" name="documentoTipo" id="documentoTipo" value="${documento.documentoTipo}">
				<c:if test="${documento.documentoFlu != null}"><input type="hidden" name="documentoFlu" id="documentoFlu" value="${documento.documentoFlu}"></c:if>
				<div class="form-secc">
					<div class="inputs">
						<div class="form-input-grupo comple">
							<label class="grupo_label" for="documentoFile" style="font-size: medium;">Archivo - ${documento.documentoTipo} PDF: </label>
							<input class="grupo_input" type="file" id="documentoFile" name="documentoFile" accept="application/pdf,text/xml" <c:if test="${documento.documentoTipo != 'SOW' && documento.documentoTipo != '--Tiempos de entrega (ETA)'}">required="required"</c:if>>
						</div>
					</div>
				</div>
				<c:if test="${documento.documentoTipo == 'SOW'}"><div class="form-secc">
					<div class="inputs util-font-s">
						<div class="form-input-grupo comple">
							<label class="grupo_label" for="juntaNomb" style="font-size: medium;">Número de facturas: </label>
							
							<label class="grupo_label" for="Suministro">
								<input type="number" style="width: 45px; margin-right: 15px;" id="itemVal" name="itemVal">
								<input type="hidden" id="item" name="item" value="Suministro"> Suministro</label>
							<label class="grupo_label" for="Implementación">
								<input type="number" style="width: 45px; margin-right: 15px;" id="itemVal" name="itemVal">
								<input type="hidden" id="item" name="item" value="Implementación"> Implementación</label>
							<label class="grupo_label" for="Servicios">
								<input type="number" style="width: 45px; margin-right: 15px;" id="itemVal" name="itemVal">
								<input type="hidden"id="item" name="item" value="Servicios"> Servicios</label>
						</div>
					</div>
				</div></c:if>
				<c:if test="${documento.documentoTipo == '--Tiempos de entrega (ETA)'}"><div class="form-secc">
					<div class="inputs util-font-s">
						<div class="form-input-grupo comple">
							<label class="grupo_label" for="juntaNomb" style="font-size: medium;">Tipo de Proyecto: </label>
							<input class="grupo_input" type="date" id="eta" name="eta">
						</div>
					</div>
				</div></c:if>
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
	

</body>
</html>
