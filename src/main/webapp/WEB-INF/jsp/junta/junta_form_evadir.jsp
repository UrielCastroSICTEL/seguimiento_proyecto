<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<body>

				<div class="modal-titulo">
					<h2 style="margin: 0px;">Evadir junta  <span class="color-err">[${flujo.flujoNomb}]</span></h2>
				</div>
				
				<form action="javascript:void(formularioGuardarSerial('junta/evadir','#fromJuntaEva', '#modalEvad'));" id="fromJuntaEva" enctype="multipart/form-data">
					<input type="hidden" name="proyectoHistoId" id="proyectoHistoId" value="${proyectoHistoId}">
					<input type="hidden" name="flujoId" id="flujoId" value="${flujoId}">

					<div class="form-secc">
						<div id="inputs">
							<div class="form-input-grupo comple">
								<label class="grupo_label">Observaciones： </label>
								<textarea class="grupo_text" id="juntaObje" name="juntaObje" rows="3" cols="33" required="required"></textarea>
							</div>			
						</div>
					</div>
					<div class="form-input-grupo comple">
						<div class="botonera">
							<input class="button ok" type="button" value="CANCELAR" onclick="$('#modalInfo').hide();">
							<input class="button er" type="submit" value="EVADIR">
						</div>
					</div>
				</form>
	
	
	<div class="modal" id="modalEvad">
		<div class="modal-contenido util-oculto" id="modalEvadLoa">
			<div class="modal-contenido-none">
				<div class="loader">
					<div class="tile"></div>
				</div>
			</div>
		</div>
		<div class="modal-contenido-ext util-oculto" id="modalEvadResult">
			<div id="modalEvadResultHtml">
				<div class="modal-contenido-none">
					<div class="loader">
						<div class="tile"></div>
					</div>
				</div>
			</div>
		</div>
	</div>
	
	
</body>
</html>
