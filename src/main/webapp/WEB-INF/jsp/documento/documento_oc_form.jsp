<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti" style="padding-bottom: 0px;">INICIAR FLUJO DE ORDEN DE COMPRA</div>
		<div class="conte-main_conte_data_ti"><span class="util-mayu color-err">[${proyecto.proyectoIden} | ${proyecto.proyectoNomb}]</span></div>
		<div class="conte-main_conte_data_co util-txt-left">
			<br>
			
			<form action="javascript:void(formularioGuardarSerial('documento/orden/compra/flujo','#fromSow', '#modalGran'));" id="fromSow" enctype="multipart/form-data">
				<input type="hidden" name="documentoTipo" id="documentoTipo" value="Generación SOC">
				<input type="hidden" name="proyectoId" id="proyectoId" value="${proyecto.proyectoId}">
				<div class="form-secc">
					<div class="inputs">
						<div class="form-input-grupo comple">
							<label class="grupo_label" for="documentoFlu" style="font-size: medium;">Nombre de la orden de compra: </label>
							<input class="grupo_input" type="text" id="documentoFlu" name="documentoFlu" placeholder="Nombre de la orden de compra" maxlength="40" required="required">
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

</body>
</html>
