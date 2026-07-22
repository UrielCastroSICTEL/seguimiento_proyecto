<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti" style="padding-bottom: 0px;">ARCHIVOS CARGADOS</div>
		<div class="conte-main_conte_data_ti"><span class="util-mayu color-err">[${proyecto.proyectoIden} | ${proyecto.proyectoNomb}]</span></div>
		<div class="conte-main_conte_data_co util-txt-left">
			<br>
			<c:forEach items="${documentos}" var="d"><c:if test="${d.documentoFile != null}"><div class="etapa-cont util_btn_svg">
				<div class="etapa">
					<div>
						<div class="ico_svg">
							<a href="documento/pdf/${d.documentoId}?dispo=inline" target="_blank"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></a>
						</div>
					 </div>
					<div class="txt">
						<span class="titulo">Documento - ${d.documentoTipo.toUpperCase()}</span>
						<span><span class=""><b>Flujo de compra: </b></span><span class="titulo-02"><span class="titulo">${d.documentoFlu}</span></span></span>
						<span><span class=""><b>Fecha de carga: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${d.documentoFecha}"/></span></span>
						<span><span class=""><b>Responsable de carga: </b></span><span class="titulo-02"><c:if test="${d.documentoFile != null}"><a class="util_link" href="mailto:${d.empleado.empleadoEmail}">[${d.empleado.empleadoEmail}]</a> ${d.empleado.empleadoNomCompl}</c:if></span></span>
					</div>
				</div>
			</div></c:if></c:forEach>
			<br>
			<br>
			
			<div class="form-input-grupo comple">
				<div class="botonera">
					<input class="button er" type="button" value="CERRAR" onclick="$('${modal}').hide();">
				</div>
			</div>
			
		</div>
	</div>

</body>
</html>
