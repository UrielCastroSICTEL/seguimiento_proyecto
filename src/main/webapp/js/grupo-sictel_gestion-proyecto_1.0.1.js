var dataTempJson = {};

var editado = false;
var editadoData = ["", "", ""];

function limpiarIr(url) {
	$('#modalConfir').hide();
	$('#modalConfirTxt').show();
	$('#modalConfirResult').hide('');
	$('#modalConfirResultHtml').html('');
	htmlIr(url);
}

function selectDate(inputDate) {
	let ini = $(inputDate + 'Ini').val();
	let fin = $(inputDate + 'Fin').val();

	if (ini !== undefined && ini !== null && ini !== "")
		$(inputDate + 'Fin').attr('min', ini);
	else
		$(inputDate + 'Fin').attr('min', '');

	if (fin !== undefined && fin !== null && fin !== "")
		$(inputDate + 'Ini').attr('max', fin);
	else
		$(inputDate + 'Ini').attr('max', '');
	if ((ini !== undefined && ini !== null && ini !== "") && (fin !== undefined && fin !== null && fin !== "")) {
		if (new Date(ini) > new Date(fin)) {
			$('#modalAvisoTxt').html('La fecha de inicio es mayor a la fecha final');
			$('#modalAviso').css('display', 'flex');
			$(inputDate + 'Ini').addClass('input-invalid');
		} else {
			$(inputDate + 'Ini').removeClass('input-invalid');
		}
	}

}

function selectTime(inputDate) {
	let ini = $(inputDate + 'Ini').val();
	let fin = $(inputDate + 'Fin').val();
	let fec = $(inputDate + 'Fecha').val();

	if ((ini !== undefined && ini !== null && ini !== "") && (fin !== undefined && fin !== null && fin !== "")) {
		if (new Date(fec + 'T' + ini + ':00') > new Date(fec + 'T' + fin + ':00')) {
			$('#modalAvisoTxt').html('La Hora de inicio es mayor a la fecha final');
			$('#modalAviso').css('display', 'flex');
			$(inputDate + 'Ini').addClass('input-invalid');
		} else {
			$(inputDate + 'Ini').removeClass('input-invalid');
		}
	}

}

function validarInputTimeJS(inputDate, result) {
	let ini = $(inputDate + 'Ini').val();
	let fin = $(inputDate + 'Fin').val();
	let fec = $(inputDate + 'Fecha').val();

	if ((ini !== undefined && ini !== null && ini !== "") && (fin !== undefined && fin !== null && fin !== "")) {
		if (new Date(fec + 'T' + ini + ':00') > new Date(fec + 'T' + fin + ':00')) {
			$(inputDate + 'Ini').addClass('input-invalid');
			result = false;
			$(inputDate + 'Ini').focus();
		} else {
			$(inputDate + 'Ini').removeClass('input-invalid');
		}
	}

	return result;
}

function agregarFile(select, div) {

	var rowCount = $('select[name="anexoTipoId"]').length;

	if (rowCount <= 4) {
		let id = generarId();
		let inputs = "<div class=\"inputs\" id=\"" + id + "\"><div class=\"form-input-grupo mitad\" id=\"fa_" + id + "\"></div><div class=\"form-input-add-cont mitad\"><input type=\"file\" accept=\"application/pdf,text/xml\" name=\"anexoTipoFile\"/><div class=\"conteElement\"><div class=\"ico\" onclick=\"eliminarElemento('#" + id + "');\"><svg viewBox=\"0 0 260 280\"><g><use xlink:href=\"#icon_util_del\"></use></g></svg></div></div></div></div>";

		$(div).append(inputs);
		$(select).clone().appendTo("#fa_" + id);
	}
}

function validarFormularioProyecto() {
	let result = true;

	let inputText = ["#proyectoIden", "#proyectoNomb", "#proyectoHistoObjet", "#proyectoHistoAlcan", "#proyectoTipo"];
	let inputAuto = ["responsable"];
	let inputAdd = [];


	result = validarFormularioJS(inputText, inputAuto, inputAdd);

	return result;
}

function validarFormularioReasig() {
	let result = true;

	let inputText = [];
	let inputAuto = ["responsable"];
	let inputAdd = [];

	result = validarFormularioJS(inputText, inputAuto, inputAdd);

	return result;
}

function validarFormularioJunta() {
	let result = true;

	let inputText = ["#juntaNomb", "#juntaFecha", "#juntaIni", "#juntaFin"];
	let inputAuto = [];
	let inputAdd = [];

	result = validarFormularioJS(inputText, inputAuto, inputAdd);
	result = validarInputTimeJS("#junta", result);

	return result;
}

function validarFormularioId() {
	let result = true;

	let inputText = ["#proyectoStat", "#proyectoNomb", "#proyectoEmis", "#proyectoClie", "#proyectoDesc", "#proyectoAsig",
		"#proyectoVede", "#proyectoDura", "#proyectoArea", "#proyectoCeCos", "#proyectoOper", "#proyectoMonto", "#proyectoFaMo",
		"#proyectoFaFe", "#proyectoFaEm", "#proyectoDiaCr", "#proyectoCobr", "#proyectoFiAp", "#proyectoPrev", "#proyectoFaPo"];
	let inputAuto = ["responsable"];
	let inputAdd = [];

	result = validarFormularioJS(inputText, inputAuto, inputAdd);

	return result;
}

function validarFormularioMinuta() {
	let result = true;

	let inputText = ["#minutaFecha", "#minutaIni", "#minutaFin", "#minutaObj"];
	let inputAuto = [];
	let inputAdd = [];

	result = validarFormularioJS(inputText, inputAuto, inputAdd);
	result = validarInputTimeJS("#minuta", result);

	return result;
}

function validarFormularioCompro() {
	let result = true;

	let inputText = ["#acuerdoText", "#acuerdoTextIni", "#acuerdoTextFin"];
	let inputAuto = [];
	let inputAdd = ["partici"];

	result = validarFormularioJS(inputText, inputAuto, inputAdd);

	return result;
}

function validarFormularioDocumento() {
	let tempValue = undefined;
	let result = true;

	tempValue = $('#documentoFile').val();
	if (tempValue === undefined || tempValue === null || tempValue === '') {
		$('#documentoFile').addClass('input-invalid');
		result = false;
	} else {
		$('#documentoFile').removeClass('input-invalid');
	}

	$('input[name="itemVal"]').each(function() {
		if (!($(this).val() == undefined || $(this).val() === null || $(this).val() === ''))
			tempValue = $(this).val();
	});
	if (!tempValue) {
		$('input[name="itemVal"]').each(function() { $(this).addClass('input-invalid'); });
		result = false;
	} else {
		$('input[name="itemVal"]').each(function() { $(this).removeClass('input-invalid'); });
	}
	return result;
}

function validarFormularioEta() {
	let result = true;

	let inputText = ["#documentoFile", "#eta"];
	let inputAuto = [];
	let inputAdd = [];

	result = validarFormularioJS(inputText, inputAuto, inputAdd);

	return result;
}

function proyectoList(data) {
	let request = obtenerRequ_dataJson('proyecto/list/json', data)

	request.done(function(msg) {
		dataTempJson = msg;
	});
}

function proyectoHisto(data) {
	let request = obtenerRequ_dataJson('proyecto/histo/json', data)

	request.done(function(msg) {
		dataTempJson = msg;
	});
}

function juntaList(data) {
	let request = obtenerRequ_dataJson('junta/list/json', data)

	request.done(function(msg) {
		dataTempJson = msg;
	});
}

function juntaListActua(data) {
	let request = obtenerRequ_dataJson('junta/list/json/actuales', data)

	request.done(function(msg) {
		dataTempJson = msg;
	});
}

function proyectoEdit(proyectoHistoUltimo) {
	obtenerHtml_dataForm_div('proyecto/editar_form', { proyectoHistoUltimo: proyectoHistoUltimo }, '#conte-main_conte');
}

function juntaEdit(juntaId) {
	obtenerHtml_dataForm_div('junta/editar_form', { juntaId: juntaId }, '#conte-main_conte');
}

function proyectoVer(proyectoId, proyectoStatus) {
	obtenerHtml_dataForm_div('proyecto/resume/' + proyectoId, { proyectoStatus: proyectoStatus }, '#conte-main_conte');
}

function juntaVer(juntaId, proyectoStatus, juntaStatus) {
	obtenerHtml_dataForm_div('junta/resume/' + juntaId, { proyectoStatus: proyectoStatus, juntaStatus: juntaStatus }, '#conte-main_conte');
}

function proyectoCancForm(proyectoId) {
	obtenerHtml_dataForm_divConte('proyecto/cancelar_form', { proyectoId: proyectoId }, '#modalInfo');
}

function juntaCancForm(juntaId) {
	obtenerHtml_dataForm_divConte('junta/cancelar_form', { juntaId: juntaId }, '#modalInfo');
}

function juntaEvadir(proyectoHistoId, flujoId) {
	obtenerHtml_dataForm_divConte('junta/evadir_form', { proyectoHistoId: proyectoHistoId, flujoId: flujoId }, '#modalInfo');
}

function proyectoCancelar(proyectoId) {
	obtenerHtml_dataForm_divConte('proyecto/cancelar', { proyectoId: proyectoId }, '#modalInfo');
}

function juntaCancelar(juntaId) {
	obtenerHtml_dataForm_divConte('junta/cancelar', { juntaId: juntaId }, '#modalInfo');
}

function proyectoReasiForm(proyectoId) {
	obtenerHtml_dataForm_divConte('admin/reasignacion/proyecto/cancelar_form', { proyectoId: proyectoId }, '#modalInfo');
}

function proyectoReasignar(proyectoId, empleadoId) {
	obtenerHtml_dataForm_divConte('admin/reasignacion/proyecto/cancelar', { proyectoId: proyectoId, empleadoId: empleadoId }, '#modalInfo');
}

function responsableCancForm(responsableId) {
	obtenerHtml_dataForm_divConte('responsable/cancelar_form', { responsableId: responsableId }, '#modalInfo');
}

function responsableCancelar(responsableId) {
	obtenerHtml_dataForm_divConte('responsable/cancelar', { responsableId: responsableId }, '#modalInfo');
}

function proyectoForm(altaId) {
	$(contenedor_def).html($(modal_load_div).html());
	obtenerHtml_dataForm_div('proyecto/form', { altaId: altaId }, '#conte-main_conte');
}

function filtraProy() {
	let tempIds = new Array();
	let idTemp = null;
	let show = false;

	let nombre = $("#nomb").val().toLowerCase();
	let nombreTe = "";
	let partic = $("#part").val().toLowerCase();
	let particTe = "";

	for (let j in dataTempJson) {
		idTemp = { id: '#p_' + dataTempJson[j].proyectoId, sh: false }
		tempIds[idTemp.id] = idTemp;
	}

	for (let j in dataTempJson) {
		show = false;
		nombreTe = dataTempJson[j].proyectoIden + ' | ' + dataTempJson[j].proyectoNomb;
		nombreTe = nombreTe.toLowerCase();

		particTe = dataTempJson[j].empleado.empleadoNomCompl;
		particTe = particTe.toLowerCase();

		for (let k in dataTempJson[j].proyectoHistoUltimo.participantes) {
			particTe = particTe + '-' + dataTempJson[j].proyectoHistoUltimo.participantes[k].empleado.empleadoNomCompl;
			particTe = particTe.toLowerCase();
		}

		if (nombreTe.indexOf(nombre) > -1 && particTe.indexOf(partic) > -1)
			show = true;

		idTemp = { id: '#p_' + dataTempJson[j].proyectoId, sh: show }
		tempIds[idTemp.id] = idTemp;

	}

	for (let j in tempIds) {
		if (tempIds[j].sh) {
			$(tempIds[j].id).show();
		} else {
			$(tempIds[j].id).hide();
		}
	}
}

function filtraJunta() {
	let tempIds = new Array();
	let idTemp = null;
	let show = false;

	let nombre = $("#nomb").val().toLowerCase();
	let nombreTe = "";
	let partic = $("#part").val().toLowerCase();
	let particTe = "";

	for (let j in dataTempJson) {
		idTemp = { id: '#j_' + dataTempJson[j].juntaId, sh: false }
		tempIds[idTemp.id] = idTemp;
	}

	for (let j in dataTempJson) {
		show = false;
		nombreTe = dataTempJson[j].juntaNomb;
		nombreTe = nombreTe.toLowerCase();

		particTe = dataTempJson[j].empleado.empleadoNomCompl;
		particTe = particTe.toLowerCase();

		if (nombreTe.indexOf(nombre) > -1 && particTe.indexOf(partic) > -1)
			show = true;

		idTemp = { id: '#j_' + dataTempJson[j].juntaId, sh: show }
		tempIds[idTemp.id] = idTemp;

	}

	for (let j in tempIds) {
		if (tempIds[j].sh) {
			$(tempIds[j].id).show();
		} else {
			$(tempIds[j].id).hide();
		}
	}
}

function infoHisto(id, div) {
	obtenerHtml_html_divConte(id, div);
}

function agregarValor(input, div) {

	let va = $(util_has + input).val();
	let id = generarId();

	if (va !== undefined && va !== null && va !== "") {

		let tempHtml = '<div class="conteElement" id="' + id + '"><div class="numb">1</div><div>' + va + '&nbsp;</div><div class="ico" onclick="eliminarValor(\'#' + id +
			'\', \'' + div + '\');"><svg viewBox="0 0 260 280"><g><use xlink:href="#icon_util_del"></use></g></svg></div><input type="hidden" name="'
			+ input + "s" + '" value="' + va + '"><input type="hidden" name="' + input.replace("Text", "") + 'Ids" value=""></div>';
		$(div).append(tempHtml);
		$(util_has + input).val('');

	}

	$(div + " .numb").each(function(index, item) {
		item.innerHTML = index + 1;
	});
}

function eliminarValor(id, div) {
	$(id).remove();
	$(div + " .numb").each(function(index, item) {
		item.innerHTML = index + 1;
	});
}


function agregarEmpleado(select, div) {
	let esta = false;
	let va = $(util_has + select + "s").val();
	let id = $(util_has + select + "List option[value='" + va + "']").data("id");
	let si = $(util_has + select + "List option[value='" + va + "']").data("si");
	let tx = $(util_has + select + "Txts").val();

	if (va !== undefined && id !== undefined && tx !== undefined && va !== null && id !== null && tx !== null && tx !== "") {
		$("input[name='" + select + "']").each(function() {
			console.log($(this).val() + " == " + id);
			if (id == $(this).val()) {
				esta = true;
			}
		});

		if (!esta) {
			let tempHtml = '<div class="conteElement" id="' + select + id + '"><div>' + va + ' - ' + tx + '&nbsp;</div><div class="ico" onclick="eliminarElemento(\'#' + select + id
				+ '\');"><svg viewBox="0 0 260 280"><g><use xlink:href="#icon_util_del"></use></g></svg></div><input type="hidden" name="' + select + 'Cargo" value="' + tx + '"><input type="hidden" data-si="' + si + '" name="' + select + '" value="' + id + '"></div>';
			$(div).append(tempHtml);
			$(util_has + select + "s").val('');
			$(util_has + select + "Txts").val('');
		}
	}
}

function agregarAcuerdo(input, div) {

	let va = $(util_has + input).val();
	let id = generarId();

	if (va !== undefined && va !== null && va !== "") {

		let tempHtml = '<div class="util_tab_row" id="'
			+ id + '"><div class="util_tab_cel"><span class="numb">1</span></div><div class="util_tab_cel">A</div><div class="util_tab_cel">&nbsp;</div><div class="util_tab_cel">'
			+ va + '&nbsp;</div><div class="util_tab_cel">Todos</div><div class="util_tab_cel">&nbsp;</div><div class="util_tab_cel">&nbsp;</div></div>'
			+ '<input type="hidden" name="acTipo" value="A"><input type="hidden" name="acTxt" value="' + va + '"><input type="hidden" name="acIni"><input type="hidden" name="acFin">'
			+ '<input type="hidden" name="acRep">';

		$(div).append(tempHtml);
		$(util_has + input).val('');

	}

	$(div + " .numb").each(function(index, item) {
		item.innerHTML = index + 1;
	});
}

function agregarCompromiso(input, div) {

	let va = $(util_has + input).val();
	let id = generarId();
	let ini = $(util_has + input + 'Ini').val();
	let fin = $(util_has + input + 'Fin').val();
	let re = "";
	let no = "";

	$("input[name='partici']").each(function() {
		re = re + $(this).val() + '|';
	});

	$("input[name='partici']").each(function() {
		if (no != "")
			no = no + ', ';
		no = no + $(this).data("si");
	});

	if (va !== undefined && va !== null && va !== "") {

		let tempHtml = '<div class="util_tab_row" id="'
			+ id + '"><div class="util_tab_cel"><span class="numb">1</span></div><div class="util_tab_cel">&nbsp;</div><div class="util_tab_cel">C</div><div class="util_tab_cel">'
			+ va + '&nbsp;</div><div class="util_tab_cel">' + no + '</div><div class="util_tab_cel">' + ini + '</div><div class="util_tab_cel">' + fin + '</div></div>'
			+ '<input type="hidden" name="acTipo" value="C"><input type="hidden" name="acTxt" value="' + va + '"><input type="hidden" name="acIni" value="' + ini + '"><input type="hidden" name="acFin" value="' + fin + '">'
			+ '<input type="hidden" name="acRep" value="' + re + '">';

		$(div).append(tempHtml);
		$(util_has + input).val('');
		$('#modalForm').hide();

	}

	$(div + " .numb").each(function(index, item) {
		item.innerHTML = index + 1;
	});
}



function validarIdProy(url, test) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;
	let value = $(test).val();

	console.log("Test val [" + value + "]");

	if (value !== undefined && value !== null && value.length >= 3) {

		let dataAjax = {
			url: url,
			method: html_pos,
			data: { value: value },
			headers: headers
		};

		let request = $.ajax(dataAjax);

		request.done(function(msg) {
			if (msg.error) {
				$('#modalAvisoTxt').html('El ID del proyecto ya existe');
				$('#modalAviso').css('display', 'flex');
				$(test).addClass('input-invalid');
			} else {
				$(test).removeClass('input-invalid');
			}
		});

	}

}