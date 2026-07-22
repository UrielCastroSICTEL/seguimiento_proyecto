<%@ taglib uri="jakarta.tags.core" prefix="c"%>

				<div class="modal-titulo">
					<h2 style="margin: 0px;">${empleadoTipo}S</h2>
				</div>
				<div class="form-secc">
					<form action="javascript:void(formularioGuardarBasic('catalogo/usuario/guardar','#catEmpleadoForm', '${modal}', '#${list}List'));" id="catEmpleadoForm">
						<input type="hidden" value="true" id="empleadoActForm" name="empleadoAct">
						<input type="hidden" value="${empleadoTipo}" id="rolId" name="rolId">
						
						<div class="form-input-grupo comple">
							<label class="grupo_label" for="${list}Select">Seleccione un colaborador</label>
							<input class="grupo_input" type="text" id="${list}Select" name="${list}Select" list="${list}List" onchange="formularioObtenerInfo('catalogo/usuario/obtener', '${list}')">
							<p></p>
						</div>
						
						<div class="form-secc">						
							<div class="conte">
								<span class="titulo">${empleadoTipo}</span>
								<div class="inputs util-txt-left">
									<div class="form-input-grupo comple">
										<label class="grupo_label" for="">Email:</label>
										<input class="grupo_input limpiar" type="email" id="empleadoEmailForm" name="empleadoEmail" placeholder="Email..." required="required" maxlength="60" list="emails" autocomplete="off" onchange="formularioRellenarInfo('catalogo/ad/obtener', this.value)"/>
									</div>
									<div class="form-input-grupo comple">
										<label class="grupo_label" for="">Número de colaborador:</label>
										<input class="grupo_input limpiar" type="text" id="empleadoIdForm" name="empleadoId" placeholder="No. empleado..." required="required" maxlength="30"/>
									</div>
									<div class="form-input-grupo comple">
										<label class="grupo_label" for="">Nombre colaborador:</label>
										<input class="grupo_input limpiar" type="text" id="empleadoNomComplForm" name="empleadoNomCompl" placeholder="Nombre completo..." required="required" maxlength="320"/>
									</div>
									<div class="form-input-grupo comple">
										<label class="grupo_label" for="">Teléfono:</label>
										<input class="grupo_input limpiar" type="tel" id="empleadoTelForm" name="empleadoTel" placeholder="Teléfono..." required="required" maxlength="20"/>
									</div>
								</div>
							</div>
						</div>
						
						<div class="form-input-grupo comple">
							<div class="botonera">
								<input class="button ok bottonNuev" type="submit" value="CREAR">
								<input class="button ok bottonEdit" type="submit" value="ACTUALIZAR">
								<input class="button er bottonEdit" type="submit" value="ELIMINAR" onclick="$('#empleadoActForm').val(false);">
								<input class="button er" type="button" value="CANCELAR" onclick="$('${modal}').hide();">
							</div>
						</div>
						<script type="text/javascript">$(".bottonEdit").hide();</script>
	
					</form>
				</div>
	
				<datalist id="emails">
					<c:forEach items="${emails}" var="v"><option value="${v.id}">${v.val}</option></c:forEach>
				</datalist>	
