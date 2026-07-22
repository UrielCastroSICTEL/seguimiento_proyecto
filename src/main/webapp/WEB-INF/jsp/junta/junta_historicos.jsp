<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>

<!DOCTYPE html>
<html>
<body>
								<div class="etapa-cont">
									<div class="etapa">
										<div class="ico">
											<div class="ico_txt" tooltip="EXCEL DE SOLICITUD" tabindex="0">
												<div class="ico_svg">
													<a href="proyecto/pre/xlsx/${alta.altaId}?dispo=attachment"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_xls"></use></svg></a>
												</div>
											 </div>
										</div>
										<div class="txt">
											<span class="titulo">Solicitud de id</span>
											<span><span class=""><b>Solicita: </b></span><span class="titulo-02"><a class="util_link" href="mailto:${alta.crea.empleadoEmail}">[${alta.crea.empleadoEmail}]</a> ${alta.crea.empleadoNomCompl}</span></span>
											<span><span class=""><b>Fecha de solicitud: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${alta.altaFecha}"/></span></span>
										</div>
									</div>
								</div>
								
								<c:if test="${proyecto != null}"><div class="etapa-cont">
									<div class="etapa">
										<div class="ico">
											<div class="ico_txt" tooltip="RESUMEN DEL PROYECTO" tabindex="0">
												<div class="ico_svg">
													<a href="proyecto/histo/pdf/${proyecto.proyectoHistoUltimo.proyectoHistoId}?dispo=inline" target="_blank"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></a>
												</div>
											 </div>
										</div>
										<div class="txt">
											<span class="titulo">Alta de proyecto</span>
											<span><span class=""><b>Genera alta: </b></span><span class="titulo-02"><a class="util_link" href="mailto:${proyecto.empleado.empleadoEmail}">[${proyecto.empleado.empleadoEmail}]</a> ${proyecto.empleado.empleadoNomCompl}</span></span>
											<span><span class=""><b>Fecha de alta: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${proyecto.proyectoFecha}"/></span></span>
										</div>
									</div>
								</div>
								
								<c:forEach items="${preDocs}" var="d"><div class="etapa-cont<c:if test="${d.documentoFile == null}"> util_btn_svg</c:if>" <c:if test="${d.documentoFile == null}">onclick="obtenerHtml_dataForm_divConte('documento/form', {documentoId:'${d.documentoId}',modal:'#modalFormGuardar'}, '#modalFormGuardar');""</c:if>>
									<div class="etapa" <c:if test="${d.documentoFile == null}">style="background-color: darkorange;"</c:if>>
										<div class="ico">
											<c:if test="${d.documentoFile != null}"><div class="ico_txt" tooltip="DOCUMENTO - ${d.documentoTipo.toUpperCase()}" tabindex="0">
												<div class="ico_svg">
													<a href="documento/pdf/${d.documentoId}?dispo=inline" target="_blank"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></a>
												</div>
											 </div></c:if>
										</div>
										<div class="txt">
											<span class="titulo">Documento - ${d.documentoTipo.toUpperCase()}</span>
											<span><span class=""><b>Fecha de carga: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${d.documentoFecha}"/></span></span>
											<span><span class=""><b>Responsable de carga: </b></span><span class="titulo-02"><c:if test="${d.documentoFile != null}"><a class="util_link" href="mailto:${d.empleado.empleadoEmail}">[${d.empleado.empleadoEmail}]</a> ${d.empleado.empleadoNomCompl}</c:if></span></span>
										</div>
									</div>
								</div></c:forEach>
								
								<div class="etapa-cont<c:if test="${documentoSow.documentoFile == null}"> util_btn_svg</c:if>" <c:if test="${documentoSow.documentoFile == null}">onclick="obtenerHtml_dataForm_divConte('documento/form', {documentoId:'${documentoSow.documentoId}',modal:'#modalFormGuardar'}, '#modalFormGuardar');""</c:if>>
									<div class="etapa" <c:if test="${documentoSow.documentoFile == null}">style="background-color: darkorange;"</c:if>>
										<div class="ico">
											<c:if test="${documentoSow.documentoFile != null}"><div class="ico_txt" tooltip="DOCUMENTO SOW" tabindex="0">
												<div class="ico_svg">
													<a href="sow/pdf/${documentoSow.documentoId}?dispo=inline" target="_blank"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></a>
												</div>
											 </div></c:if>
										</div>
										<div class="txt">
											<span class="titulo">Documento SOW</span>
											<span><span class=""><b>Fecha de carga: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${documentoSow.documentoFecha}"/></span></span>
											<span><span class=""><b>Responsable de carga: </b></span><span class="titulo-02"><c:if test="${documentoSow.documentoFile != null}"><a class="util_link" href="mailto:${documentoSow.empleado.empleadoEmail}">[${documentoSow.empleado.empleadoEmail}]</a> ${documentoSow.empleado.empleadoNomCompl}</c:if></span></span>
											<c:if test="${documentoSow.documentoFile != null}"><span><span class=""><b>Facturas planeadas: </b></span><span class="util_btn_svg titulo-02" onclick="obtenerHtml_dataForm_divConte('documento/facturas/form', {documentoId:'${documentoSow.documentoId}',modal:'#modalFormGuardar'}, '#modalFormGuardar');">${documentoSowItemNos}</span></span></c:if>
										</div>
									</div>
								</div></c:if>
								
								<c:forEach items="${juntas}" var="junta"><div class="etapa-cont">
									<div class="etapa">
										<div class="ico">
											<c:if test="${junta.juntaStatus != 'EVADIDA'}"><c:if test="${junta.juntaId != null}"><div class="ico_txt" tooltip="ORDEN DEL DÍA" tabindex="0">
												<div class="ico_svg">
													<a href="junta/resume/pdf/${junta.juntaId}?dispo=inline" target="_blank"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></a>
												</div>
											 </div></c:if>
											 <c:if test="${junta.minuta.minutaId != null}"><div class="ico_txt" tooltip="MUNITA DEL PROYECTO" tabindex="0">
												<div class="ico_svg">
													<a href="minuta/resume/pdf/${junta.minuta.minutaId}?dispo=inline" target="_blank"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></a>
												</div>
											 </div></c:if></c:if>
											<%-- <c:if test="${junta.juntaStatus != 'EVADIDA'}"><c:if test="${junta.juntaId != null}"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></c:if>
											<c:if test="${junta.minuta.minutaId != null}"><svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></c:if></c:if> --%>
										</div>
										<div class="txt">
											<span class="titulo">Junta <c:if test="${junta.juntaStatus == 'EVADIDA'}"><span class="color-err">${junta.juntaStatus}</span></c:if> [${junta.juntaNomb}]</span>
											<span><span class=""><b><c:if test="${junta.juntaStatus != 'EVADIDA'}">Creada por: </c:if><c:if test="${junta.juntaStatus == 'EVADIDA'}">Evadida por: </c:if></b></span><span class="titulo-02"><a class="util_link" href="mailto:${junta.empleado.empleadoEmail}">[${junta.empleado.empleadoEmail}]</a> ${junta.empleado.empleadoNomCompl}</span></span>
											<span><span class=""><b>Fecha de alta: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${junta.juntaFecha}"/></span></span>
											<c:if test="${junta.juntaStatus != 'EVADIDA'}"><span><span class=""><b>Horario: </b></span><span class="titulo-02"><fmt:formatDate value="${junta.juntaIni}" pattern="HH:mm"/> - <fmt:formatDate value="${junta.juntaFin}" pattern="HH:mm"/></span></span></c:if>
										</div>
									</div>
								</div></c:forEach>
								
								<c:if test="${minutaConsecutivo > 3}"><div class="etapa-cont">
									<div class="etapaBtnCenter">
										<div class="button er" onclick="obtenerHtml_dataForm_divConte('documento/historicos', {proyectoId:'${proyecto.proyectoId}'}, '#modalForm')">
											<svg viewBox="0 0 20 20"><use xlink:href="#icon_util_flo"></use></svg>&nbsp;&nbsp;&nbsp;FLUJO DE COMPRA&nbsp;&nbsp;&nbsp;
										</div>
										<c:if test="${posDocsNo > 0}"><div class="espa"></div>
										<div class="indicador">&nbsp;${posDocsNo}&nbsp;</div></c:if>
									</div>
								</div></c:if>
								
								<c:if test="${minutaConsecutivo > 3}"><div class="etapa-cont">
									<div class="etapaBtnCenter">
										<div class="button er" onclick="obtenerHtml_dataForm_divConte('documento/historicoFacs', {proyectoId:'${proyecto.proyectoId}'}, '#modalForm')">
											<svg viewBox="0 0 20 20"><use xlink:href="#icon_util_flo"></use></svg>&nbsp;&nbsp;&nbsp;FLUJO DE FACTURACION&nbsp;&nbsp;&nbsp;
										</div>
										<c:if test="${posDocsNo > 0}"><div class="espa"></div>
										<div class="indicador">&nbsp;${posDocsNo}&nbsp;</div></c:if>
									</div>
								</div></c:if>
								
								<%-- <c:if test="${minutaConsecutivo > 3}"><div class="etapa-cont">
									<div class="etapaBtn">
										<input class="button er" type="button" value="AGREGAR FLUJO DE COMPRA" onclick="obtenerHtml_dataForm_divConte('documento/orden/compra/form', {proyectoId:'${proyecto.proyectoId}',modal:'#modalFormGuardar'}, '#modalFormGuardar');">
									</div>
								</div></c:if>
								
								<c:forEach items="${posDocs}" var="docs"><c:set var="documentoPeNo" value="0" scope="request"/><c:set var="documentoCaNo" value="0" scope="request"/><c:forEach items="${docs}" var="d">
								<c:set var="documentoTipo" value="${d.documentoTipo}" scope="request"/>
								<c:if test="${d.documentoFile != null}"><c:set var="documentoCaNo" value="${documentoCaNo + 1}" scope="request"/></c:if>
								<c:if test="${d.documentoFile == null}"><c:set var="documentoPeNo" value="${documentoPeNo + 1}" scope="request"/></c:if></c:forEach>
								<div class="etapa-cont">
									<div class="etapa">
										<div class="ico">
											<c:if test="${documentoCaNo > 0}"><div class="ico_txt" tooltip="${documentoTipo.toUpperCase()}" tabindex="0">
												<div class="ico_svg" onclick="obtenerHtml_dataForm_divConte('documento/orden/compra/list', {proyectoId:'${proyecto.proyectoId}',documentoTipo:'${documentoTipo}',modal:'#modalFormGuardar'}, '#modalFormGuardar');">
													<svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg>
												</div>
											 </div></c:if>
											<c:if test="${documentoPeNo > 0}"><div class="ico_txt" tooltip="CARGAR DOCUMENTO" tabindex="0">
												<div class="ico_svg" onclick="obtenerHtml_dataForm_divConte('documentos/form', {proyectoId:'${proyecto.proyectoId}',documentoTipo:'${documentoTipo}',modal:'#modalFormGuardar'}, '#modalFormGuardar');">
													<svg class="color-err" viewBox="0 0 20 20"><use xlink:href="#icon_util_lod"></use></svg>
												</div>
											 </div></c:if>
										</div>
										<div class="txt">
											<span class="titulo" <c:if test="${documentoPeNo > 0}">style="color: var(--gs_color-RO01);"</c:if>>Documento - ${documentoTipo.toUpperCase()}</span>
											<span><span><b>No. Documentos pendientes: </b></span><span class="titulo-02">${documentoPeNo}</span></span>
											<span><span><b>No. Documentos cargados: </b></span><span class="titulo-02">${documentoCaNo}</span></span>
										</div>
									</div>
								</div></c:forEach> --%>
	
								
								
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
																
								<%-- <c:forEach items="${juntas}" var="junta"><span><span class="titulo-01"><b>Nombre de la junta: </b></span><span class="titulo-02">${junta.juntaNomb}</span></span>
								<span><span class="titulo-01"><b>Fecha: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${junta.juntaFecha}"/></span></span>
								<span><span class="titulo-01"><b>Horario: </b></span><span class="titulo-02"><fmt:formatDate value="${junta.juntaIni}" pattern="HH:mm"/> - <fmt:formatDate value="${junta.juntaFin}" pattern="HH:mm"/></span></span>
								<span class="util_ali_middl"><span class="titulo-01"><b>Orden del día PDF: </b></span><span class="titulo-02"><a href="junta/resume/pdf/${junta.juntaId}?dispo=inline" target="_blank"><span class="util_btn_svg"><svg style="width: 20px; height: 20px; margin: 5px;" viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></span></a></span></span>
								<c:if test="${not empty junta.minutaId}"><div class="util_ali_do" style="margin: 5px 5px 5px 20px;">
									<span><span class="titulo-03"><b>MINUTA DE LA JUNTA</b></span></span>
									<span><span class="titulo-01"><b>Fecha: </b></span><span class="titulo-02"><fmt:formatDate pattern="yyyy-MM-dd" value="${junta.minuta.minutaFecha}"/></span></span>
									<span><span class="titulo-01"><b>Horario: </b></span><span class="titulo-02"><fmt:formatDate value="${junta.minuta.minutaIni}" pattern="HH:mm"/> - <fmt:formatDate value="${junta.minuta.minutaFin}" pattern="HH:mm"/></span></span>
									<span class="util_ali_middl"><span class="titulo-01"><b>Orden del día PDF: </b></span><span class="titulo-02"><a href="minuta/resume/pdf/${junta.minuta.minutaId}?dispo=inline" target="_blank"><span class="util_btn_svg"><svg style="width: 20px; height: 20px; margin: 5px;" viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg></span></a></span></span>
								</div></c:if>
								<c:if test="${empty junta.minutaId}"><div class="util_ali_do" style="margin: 5px 5px 5px 20px;">
									<span><span class="titulo-04"><b>NO HAY MINUTA PARA ESTA JUNTA</b></span></span>
								</div></c:if></c:forEach> --%>
</body>
</html>
