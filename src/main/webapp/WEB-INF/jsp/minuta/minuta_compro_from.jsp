<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>

				<div class="modal-titulo">
					<h2 style="margin: 0px;">Agregar compromiso</h2>
				</div>
				<div class="form-secc">
					<form action="javascript:void(agregarCompromiso('acuerdoText', '#divAc'));" id="catEmpleadoForm" onsubmit="return validarFormularioCompro();">
						
						<div class="form-secc">						
							<div class="conte">
								<span class="titulo">Compromiso</span>
								<div class="inputs util-txt-left">
									<div class="form-input-grupo comple">
										<label class="grupo_label">Compromiso： </label>
										<textarea class="grupo_text" id="acuerdoText" name="acuerdoText" rows="3" cols="33"></textarea>
									</div>
									<div class="form-input-grupo comple">
										<label class="grupo_label" for="fianzaContrato">Responsable：</label>
										<div class="grupo_add">
											<input class="grupo_input" type="text" id="particis" name="particis" placeholder="Nombre/Email" list="particiList" autocomplete="off">
											<span class="color-suc" onclick="agregarElemento('partici', '#divPartici');"><svg viewBox="0 0 24 24"><use xlink:href="#icon_util_add"></use></svg></span>
										</div>
									</div>
									<div class="form-input-grupo comple">
										<div id="divPartici" class="form-input-add-cont"><br></div>
									</div>
									<div class="form-input-grupo mitad">
										<label class="grupo_label" for="acuerdoTextIni">Fecha Inicio： </label>
										<input class="grupo_input" type="date" id="acuerdoTextIni" name="acuerdoTextIni" value="<fmt:formatDate pattern="yyyy-MM-dd" value="${hoy}"/>">
									</div>
									<div class="form-input-grupo mitad">
										<label class="grupo_label" for="acuerdoTextFin">Fecha Fin： </label>
										<input class="grupo_input" type="date" id="acuerdoTextFin" name="acuerdoTextFin" >
									</div>
								</div>
							</div>
						</div>
						
						<div class="form-input-grupo comple">
							<div class="botonera">
								<input class="button ok bottonNuev" type="submit" value="AGREGAR">
								<input class="button er" type="button" value="CANCELAR" onclick="$('#modalForm').hide();">
							</div>
						</div>
						<script type="text/javascript">$(".bottonEdit").hide();</script>
	
					</form>
				</div>
	
	<datalist id="particiList">
		<%-- <option data-id="${proyecto.empleado.empleadoId}" data-si="${proyecto.empleado.empleadoEmail}" value="[${proyecto.empleado.empleadoEmail}] ${proyecto.empleado.empleadoNomCompl}"></option> --%>
		<c:forEach items="${proyecto.proyectoHistoUltimo.participantes}" var="v"><option data-id="${v.empleado.empleadoId}" data-si="${v.empleado.empleadoEmail}" value="[${v.empleado.empleadoEmail}] ${v.empleado.empleadoNomCompl}"></option></c:forEach>
	</datalist>
