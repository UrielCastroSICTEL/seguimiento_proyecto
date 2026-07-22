<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<body>

				<c:if test="${error}"><div class="msg-result color-err">
					<div class="msg-result_ico"><svg viewBox="0 0 100 150"><use xlink:href="#icon_result_er"></use></svg></div>
					<div class="msg-result_txt"><h2>Error</h2><div>${msgText}</div></div>
				</div></c:if>
				<c:if test="${!error}"><div class="msg-result color-suc">
					<div class="msg-result_ico"><svg viewBox="0 0 100 150"><use xlink:href="#icon_result_su"></use></svg></div>
					<div class="msg-result_txt"><h2>GUARDADO</h2><div>Guardado: ${proyectoHisto.proyecto.proyectoNomb}</div></div>
				</div>
				<div class="msg-result color-inf">
					<a href="proyecto/resume/pdf/${proyectoHisto.proyecto.proyectoId}?dispo=inline" target="_blank"><svg style="width: 80px;" viewBox="0 0 42 32"><use xlink:href="#icon_util_dow"></use></svg></a>
				</div></c:if>				
				<div class="button-container">
					<div class="button ok" onclick="limpiarIr('dashboard/info');">OK</div>
				</div>
				<%-- <c:if test="${enviar_email}"><script type="text/javascript">obtenerJson_log('proyecto/grupo/validar', {proyectoId:"${proyectoHisto.proyecto.proyectoId}"});</script></c:if> --%>				
				<script type="text/javascript">obtenerJson_log('proyecto/grupo/validar');</script>
</body>
</html>
