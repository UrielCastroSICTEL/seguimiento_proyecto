<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti" style="padding-bottom: 0px;">SELECCIONE EL ARCHIVO A CARGAR</div>
		<div class="conte-main_conte_data_ti"><span class="util-mayu color-err">[${proyecto.proyectoIden} | ${proyecto.proyectoNomb}]</span></div>
		<div class="conte-main_conte_data_co util-txt-left">
			<br>
			<c:forEach items="${documentos}" var="d"><c:if test="${d.documentoFile == null}"><div class="etapa-cont util_btn_svg" onclick="obtenerHtml_dataForm_divConte('documento/form', {documentoId:'${d.documentoId}',modal:'${modal}'}, '${modal}');">
				<div class="etapa" style="background-color: darkorange;">
					<div class="txt">
						<span class="titulo">Documento - ${d.documentoTipo.toUpperCase()}</span>
						<span class="titulo">Flujo - ${d.documentoFlu.toUpperCase()}</span>
					</div>
				</div>
			</div></c:if></c:forEach>
			<br>
			<br>
			
			<div class="form-input-grupo comple">
				<div class="botonera">
					<input class="button er" type="button" value="CANCELAR" onclick="$('${modal}').hide();">
				</div>
			</div>
			
		</div>
	</div>

</body>
</html>
