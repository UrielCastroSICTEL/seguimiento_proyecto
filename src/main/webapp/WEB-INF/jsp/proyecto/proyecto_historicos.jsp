<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>

<!DOCTYPE html>
<html>
<body>
								<c:forEach items="${histos}" var="h"><span><span class="titulo-01"><b>Fecha emisión: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${h.proyectoHistoFecha}"/> </span></span>
								<span><span class="titulo-01"><b>Crea: </b></span><span class="titulo-02"><a class="util_link" href="mailto:${h.empleado.empleadoEmail}">[${h.empleado.empleadoEmail}]</a> ${h.empleado.empleadoNomCompl}</span></span>
								<span class="util_ali_middl"><span class="titulo-01"><b>Resumen de proyecto PDF: </b></span><span class="titulo-02"><a href="proyecto/histo/pdf/${h.proyectoHistoId}?dispo=inline" target="_blank"><span class="util_btn_svg"><svg style="width: 20px; height: 20px; margin: 5px;" viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></span></a></span></span>
								<span class="separador"></span></c:forEach>
</body>
</html>
