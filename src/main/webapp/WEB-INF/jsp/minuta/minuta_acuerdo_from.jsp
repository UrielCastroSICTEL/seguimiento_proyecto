<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

				<div class="modal-titulo">
					<h2 style="margin: 0px;">Agregar acuerdo</h2>
				</div>
				<div class="form-secc">
					<form action="javascript:void(agregarAcuerdo('acuerdoText', '#divAc'));" id="catEmpleadoForm">
						
						<div class="form-secc">						
							<div class="conte">
								<span class="titulo">Acuerdo</span>
								<div class="inputs util-txt-left">
									<div class="form-input-grupo comple">
										<label class="grupo_label">Acuerdo： </label>
										<textarea class="grupo_text" id="acuerdoText" name="acuerdoText" rows="3" cols="33"></textarea>
									</div>
								</div>
							</div>
						</div>
						
						<div class="form-input-grupo comple">
							<div class="botonera">
								<input class="button ok bottonNuev" type="submit" value="AGREGAR" onclick="$('#modalForm').hide()">
								<input class="button er" type="button" value="CANCELAR" onclick="$('#modalForm').hide();">
							</div>
						</div>
						<script type="text/javascript">$(".bottonEdit").hide();</script>
	
					</form>
				</div>
