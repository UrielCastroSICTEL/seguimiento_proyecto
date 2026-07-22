<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti" style="padding-bottom: 0px;">FACTURACIONES PENDIENTES</div>
		<div class="conte-main_conte_data_ti"><span class="util-mayu color-err">[${documento.proyecto.proyectoIden} | ${documento.proyecto.proyectoNomb}]</span></div>
		<div class="conte-main_conte_data_co util-txt-left">
			<br>
								<table class="report-basic">
								<thead><tr>
									<th align="left">Fecha registro</th>
									<th align="left">Suministro</th>
									<th align="left">Implementación</th>
									<th align="left">Servicio</th>
								</tr>
								<tr><td colspan="4" class="report-basic_separador"></td></tr>
								<tr><td colspan="4" class="report-basic_separador_w"></td></tr></thead>
								<tbody>
									<c:forEach items="${itemSows}" var="i"><tr>
										<td><fmt:formatDate pattern="yyyy-MM-dd" value="${i.itemFecha}"/></td>
										<td>${i.suministro}</td>
										<td>${i.implementa}</td>
										<td>${i.servicio}</td>
									</tr></c:forEach>
									<tr><td colspan="3" class="report-basic_separador_w"></td></tr>
							</table>
							
			<form action="javascript:void(formularioGuardarSerial('item/guardar','#fromSow', '#modalGran'));" id="fromSow" enctype="multipart/form-data" onsubmit="return validarFormularioDocumento();">
				<input type="hidden" name="documentoId" id="documentoId" value="${documento.documentoId}">
				<input type="hidden" name="documentoFile" id="documentoFile" value="2e16a5ce-b072-4dea-889c-c80e9ade2dbf">
				<div class="form-secc">
					<div class="inputs util-font-s">
						<div class="form-input-grupo comple">
							<label class="grupo_label" for="juntaNomb" style="font-size: medium;">Número de facturas: </label>
							
							<label class="grupo_label" for="Suministro">
								<input type="number" style="width: 45px; margin-right: 15px;" id="itemVal" name="itemVal" value="${itemSow.suministro}">
								<input type="hidden" id="item" name="item" value="Suministro"> Suministro</label>
							<label class="grupo_label" for="Implementación">
								<input type="number" style="width: 45px; margin-right: 15px;" id="itemVal" name="itemVal" value="${itemSow.implementa}">
								<input type="hidden" id="item" name="item" value="Implementación"> Implementación</label>
							<label class="grupo_label" for="Servicios">
								<input type="number" style="width: 45px; margin-right: 15px;" id="itemVal" name="itemVal" value="${itemSow.servicio}">
								<input type="hidden"id="item" name="item" value="Servicios"> Servicios</label>
						</div>
					</div>
				</div>
				<div class="form-input-grupo comple">
					<div class="botonera">
						<input class="button ok" type="submit" value="GUARDAR">
						<input class="button er" type="button" value="CANCELAR" onclick="$('${modal}').hide();">
					</div>
				</div>
			</form>
			
		</div>
	</div>
	

</body>
</html>
