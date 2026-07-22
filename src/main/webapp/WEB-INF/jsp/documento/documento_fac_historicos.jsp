<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="jakarta.tags.functions" prefix="fn"%>

<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<script type="text/javascript">extenderModal('#modalFormResult');</script>
		<div class="conte-main_conte_data_co">
			
			
			
			<c:if test="${itemSow.suministro > 0}"><div class="project-box-wrapper" id="p_${proyectoId}">
				<div class="cabecera"><div class="proy">
					<div>SUMINISTRO <span class="color-suc">[${itemSow.suministro}]</span></div>
					<c:if test="${sumDocsNo > 0}"><div class="espa"></div>
					<div class="indicador">&nbsp;${sumDocsNo}&nbsp;</div></c:if>
				</div></div>
				<div class="proyecto">
					<div class="cont">
						<div class="cont-cab">
							<div id="ju-${proyectoId}" class="cont-cab" style="margin: 5px 5px 5px 20px;">
								<c:forEach items="${suminis}" var="docs"><c:set var="documentoPeNo" value="0" scope="request"/><c:set var="documentoCaNo" value="0" scope="request"/><c:forEach items="${docs}" var="d">
								<c:set var="documentoTipo" value="${d.documentoTipo}" scope="request"/>
								<c:if test="${d.documentoFile != null}"><c:set var="documentoCaNo" value="${documentoCaNo + 1}" scope="request"/></c:if>
								<c:if test="${d.documentoFile == null}"><c:set var="documentoPeNo" value="${documentoPeNo + 1}" scope="request"/></c:if></c:forEach>
								<div class="etapa-cont">
									<div class="etapa">
										<div class="ico">
											<c:if test="${documentoCaNo > 0}"><div class="ico_txt" tooltip="${documentoTipo.toUpperCase()}" tabindex="0">
												<div class="ico_svg" onclick="obtenerHtml_dataForm_divConte('documento/orden/compra/list', {proyectoId:'${proyecto.proyectoId}',documentoTipo:'${documentoTipo}',modal:'#modalGran'}, '#modalGran');">
													<svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg>
												</div>
											 </div></c:if>
											<c:if test="${documentoPeNo > 0}"><div class="ico_txt" tooltip="CARGAR DOCUMENTO" tabindex="0">
												<div class="ico_svg" onclick="obtenerHtml_dataForm_divConte('documentos/form', {proyectoId:'${proyecto.proyectoId}',documentoTipo:'${documentoTipo}',modal:'#modalGran'}, '#modalGran');">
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
								</div></c:forEach>
								
							</div>						
							<span class="separador"></span>
						</div>						
						<div class="cont-cab">
						</div>
					</div>
				</div>
			</div></c:if>
			
			
			
			<c:if test="${itemSow.implementa > 0}"><div class="project-box-wrapper" id="p_${proyectoId}">
				<div class="cabecera"><div class="proy">
					<div>IMPLEMENTACIÓN <span class="color-suc">[${itemSow.implementa}]</span></div>
					<c:if test="${impDocsNo > 0}"><div class="espa"></div>
					<div class="indicador">&nbsp;${impDocsNo}&nbsp;</div></c:if>
				</div></div>
				<div class="proyecto">
					<div class="cont">
						<div class="cont-cab">
							<div id="ju-${proyectoId}" class="cont-cab" style="margin: 5px 5px 5px 20px;">
								<c:forEach items="${suminis}" var="docs"><c:set var="documentoPeNo" value="0" scope="request"/><c:set var="documentoCaNo" value="0" scope="request"/><c:forEach items="${docs}" var="d">
								<c:set var="documentoTipo" value="${d.documentoTipo}" scope="request"/>
								<c:if test="${d.documentoFile != null}"><c:set var="documentoCaNo" value="${documentoCaNo + 1}" scope="request"/></c:if>
								<c:if test="${d.documentoFile == null}"><c:set var="documentoPeNo" value="${documentoPeNo + 1}" scope="request"/></c:if></c:forEach>
								<div class="etapa-cont">
									<div class="etapa">
										<div class="ico">
											<c:if test="${documentoCaNo > 0}"><div class="ico_txt" tooltip="${documentoTipo.toUpperCase()}" tabindex="0">
												<div class="ico_svg" onclick="obtenerHtml_dataForm_divConte('documento/orden/compra/list', {proyectoId:'${proyecto.proyectoId}',documentoTipo:'${documentoTipo}',modal:'#modalGran'}, '#modalGran');">
													<svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg>
												</div>
											 </div></c:if>
											<c:if test="${documentoPeNo > 0}"><div class="ico_txt" tooltip="CARGAR DOCUMENTO" tabindex="0">
												<div class="ico_svg" onclick="obtenerHtml_dataForm_divConte('documentos/form', {proyectoId:'${proyecto.proyectoId}',documentoTipo:'${documentoTipo}',modal:'#modalGran'}, '#modalGran');">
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
								</div></c:forEach>
								
							</div>						
							<span class="separador"></span>
						</div>						
						<div class="cont-cab">
						</div>
					</div>
				</div>
			</div></c:if>
			
			
			
			<c:if test="${itemSow.servicio > 0}"><div class="project-box-wrapper" id="p_${proyectoId}">
				<div class="cabecera"><div class="proy">
					<div>SERVICIOS <span class="color-suc">[${itemSow.servicio}]</span></div>
					<c:if test="${serDocsNo > 0}"><div class="espa"></div>
					<div class="indicador">&nbsp;${serDocsNo}&nbsp;</div></c:if>
				</div></div>
				<div class="proyecto">
					<div class="cont">
						<div class="cont-cab">
							<div id="ju-${proyectoId}" class="cont-cab" style="margin: 5px 5px 5px 20px;">
								<c:forEach items="${suminis}" var="docs"><c:set var="documentoPeNo" value="0" scope="request"/><c:set var="documentoCaNo" value="0" scope="request"/><c:forEach items="${docs}" var="d">
								<c:set var="documentoTipo" value="${d.documentoTipo}" scope="request"/>
								<c:if test="${d.documentoFile != null}"><c:set var="documentoCaNo" value="${documentoCaNo + 1}" scope="request"/></c:if>
								<c:if test="${d.documentoFile == null}"><c:set var="documentoPeNo" value="${documentoPeNo + 1}" scope="request"/></c:if></c:forEach>
								<div class="etapa-cont">
									<div class="etapa">
										<div class="ico">
											<c:if test="${documentoCaNo > 0}"><div class="ico_txt" tooltip="${documentoTipo.toUpperCase()}" tabindex="0">
												<div class="ico_svg" onclick="obtenerHtml_dataForm_divConte('documento/orden/compra/list', {proyectoId:'${proyecto.proyectoId}',documentoTipo:'${documentoTipo}',modal:'#modalGran'}, '#modalGran');">
													<svg viewBox="0 0 20 20"><use xlink:href="#icon_util_pdf"></use></svg>
												</div>
											 </div></c:if>
											<c:if test="${documentoPeNo > 0}"><div class="ico_txt" tooltip="CARGAR DOCUMENTO" tabindex="0">
												<div class="ico_svg" onclick="obtenerHtml_dataForm_divConte('documentos/form', {proyectoId:'${proyecto.proyectoId}',documentoTipo:'${documentoTipo}',modal:'#modalGran'}, '#modalGran');">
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
								</div></c:forEach>
								
							</div>						
							<span class="separador"></span>
						</div>						
						<div class="cont-cab">
						</div>
					</div>
				</div>
			</div></c:if>
			
			
	
			<div class="modal" id="modalGran">
				<div class="modal-contenido util-oculto" id="modalGranLoa">
					<div class="modal-contenido-none">
						<div class="loader">
							<div class="tile"></div>
						</div>
					</div>
				</div>
				<div class="modal-contenido-ext util-oculto" id="modalGranResult">
					<div id="modalGranResultHtml">
						<div class="modal-contenido-none">
							<div class="loader">
								<div class="tile"></div>
							</div>
						</div>
					</div>
				</div>
			</div>
				
				
				
			<div class="button-container">
				<div class="button ok" onclick="$('${modal}').hide()">CERRAR</div>
			</div>
		</div>
	</div>
	
	
</body>
</html>
