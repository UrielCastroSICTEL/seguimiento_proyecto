<%@ taglib uri="jakarta.tags.core" prefix="c"%>

				<div class="modal-titulo">
					<h2 style="margin: 0px;">RESPONSABLE</h2>
				</div>
				<div class="form-secc">
					<form action="javascript:void(formularioGuardarSerial('catalogo/responsable/guardar','#catEmpleadoForm', '#modalFormGuardar'));" id="catEmpleadoForm">
						<input type="hidden" value="true" id="responsableAct" name="responsableAct">
						<input type="hidden" value="RESPONSABLE" id="rolId" name="rolId">
						
						<div class="form-secc">						
							<div class="conte">
								<div class="inputs util-txt-left">
									<div class="form-input-grupo comple">
										<label class="grupo_label" for="">Email:</label>
										<input class="grupo_input limpiar" type="email" id="responsableEmailForm" name="responsableEmail" placeholder="Email..." required="required" maxlength="60" list="emails" autocomplete="off" onchange="formularioRellenarInfo('catalogo/ad/consultar', this.value)"/>
									</div>
									<div class="form-input-grupo comple">
										<label class="grupo_label" for="">Número de colaborador:</label>
										<input class="grupo_input limpiar" type="text" id="responsableIdForm" name="responsableId" placeholder="No. empleado..." required="required" maxlength="30"/>
									</div>
									<div class="form-input-grupo comple">
										<label class="grupo_label" for="">Nombre colaborador:</label>
										<input class="grupo_input limpiar" type="text" id="responsableNomComplForm" name="responsableNomCompl" placeholder="Nombre completo..." required="required" maxlength="320"/>
									</div>
									<div class="form-input-grupo comple">
										<label class="grupo_label" for="">Teléfono:</label>
										<input class="grupo_input limpiar" type="tel" id="responsableTelForm" name="responsableTel" placeholder="Teléfono..." required="required" maxlength="20"/>
									</div>
								</div>
							</div>
						</div>
						
						<div class="form-input-grupo comple">
							<div class="botonera">
								<input class="button ok bottonNuev" type="submit" value="CREAR">
								<input class="button er" type="button" value="CANCELAR" onclick="$('#modalFormGuardar').hide();">
							</div>
						</div>
	
					</form>
				</div>
	
				<datalist id="emails">
					<c:forEach items="${emails}" var="v"><option value="${v.id}">${v.val}</option></c:forEach>
				</datalist>	
