var modeDay = true;

var util_has = "#";

var html_pos = "POST";
var html_get = "GET";

var csrf__ = "meta[name='_csrf']";
var csrf_h = "meta[name='_csrf_header']";
var csrf_p = "meta[name='_csrf_parameter']";
var csrf_a = "content";

var contenedor_def = "#conte-main_conte";

var modal_load = "Loa";
var modal_resu = "Result";
var modal_rHtml = "ResultHtml";
var modal_boto = "Btn";
var modal_load_div = '#modalLoadingDiv';
var modal_para = 'modal';


function initSwitchMode() {
	$("#moon").css("opacity", "0");
	$("#stars").css("opacity", "0");
}

function switchMode() {

	if (modeDay) {
		$("#sun").css("opacity", "0");
		$("#cloud").css("opacity", "0");
		$("#moon").css("opacity", "1");
		$("#stars").css("opacity", "1");
		$("#moon").css("transform", "translateX(-157px)");
		$("#sun").css("transform", "translateX(-157px)");
		$(".conte-main_header_btn_sm svg").css("background", "#224f6d");
		$(".conte-main_header_btn_sm svg").css("border-color", "#cad4d8");
		modeDay = false;
		document.documentElement.classList.remove("light")
		document.documentElement.classList.add("dark")
		window.localStorage.setItem('mode', 'dark');
	} else {
		$("#sun").css("opacity", "1");
		$("#cloud").css("opacity", "1");
		$("#moon").css("opacity", "0");
		$("#stars").css("opacity", "0");
		$(".conte-main_header_btn_sm svg").css("background", "#9cd6ef");
		$(".conte-main_header_btn_sm svg").css("border-color", "#65c0e7");
		$("#moon").css("transform", "translateX(20px)");
		$("#sun").css("transform", "translateX(20px)");
		document.documentElement.classList.remove("dark")
		document.documentElement.classList.add("light")
		window.localStorage.setItem('mode', 'light');
		modeDay = true;
	}

}

function localStringToNumber(s) {
	return Number(String(s).replace(/[^0-9.-]+/g, ""))
}

function onFocusNum(input) {
	let value = input.value;
	input.value = value ? localStringToNumber(value) : '';
}

function onBlurNum(input) {
	let value = input.value;

	let options = {
		maximumFractionDigits: 2,
		currency: 'MXN',
		currencyDisplay: "symbol"
	}

	input.value = (value || value === 0) ? localStringToNumber(value).toLocaleString(undefined, options) : '';
}

function switchCheckBox(check, checkSi, checkNo) {
	if (check.checked) {
		$(checkSi).css('display', 'flex');
		$(checkNo).hide();
	} else {
		$(checkNo).css('display', 'flex');
		$(checkSi).hide();
	}
}

function generarId() {
	let part1 = Date.now().toString(35);
	let part2 = Math.random().toString(36).slice(2);
	return part1 + part2;
}

function selectOptionDefault(obj) {
	$(obj).parent().toggleClass("active");
}

function selectOptionOne(obj, url, data, div) {
	$(div).html($(modal_load_div).html());
	var currentele = $(obj).html();

	$("#default_option").html('<div class="option">' + currentele + '</div>');
	$(obj).parents(".select_wrap").removeClass("active");
	obtenerHtml_dataForm_div(url, data, div);
}

function plegableDiv(mostrar, div) {
	if (mostrar) {
		$(div).show();
		$('#plegable-DO').hide();
		$('#plegable-UP').show();
	} else {
		$(div).hide();
		$('#plegable-UP').hide();
		$('#plegable-DO').show();
	}
}

function htmlIr(url) {
	$(contenedor_def).html($(modal_load_div).html());
	obtenerHtml_dataForm_div(url, {}, contenedor_def);
}

function limpiarModalIr(url, div) {
	$(div).hide();
	$(div + modal_load).show();
	$(div + modal_resu).hide();
	$(div + modal_rHtml).html('');
	htmlIr(url);
}

function redirigir(url, method = html_get) {
	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_p).attr(csrf_a);

	var f = document.createElement('form');
	f.action = url;
	f.method = method;

	var i = document.createElement('input');
	i.type = 'hidden';
	i.name = tokenId;
	i.value = tokenVa;
	f.appendChild(i);

	document.body.appendChild(f);
	f.submit();
}

function obtenerJson_log(urlPost, dataFormu = {}) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;

	let dataAjax = {
		url: urlPost,
		method: html_pos,
		data: dataFormu,
		headers: headers
	};

	let request = $.ajax(dataAjax);

	request.done(function(msg) {
		console.log(msg);
	});

	request.fail(function(jqXHR, textStatus) {
		console.log("Error: " + textStatus);
	});

}

function obtenerHtml_dataForm_div(urlPost, dataFormu, div) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;

	let dataAjax = {
		url: urlPost,
		method: html_pos,
		data: dataFormu,
		headers: headers
	};

	let request = $.ajax(dataAjax);

	request.done(function(msg) {
		$(div).html(msg);
	});

	request.fail(function(jqXHR, textStatus) {
		console.log("Error: " + textStatus);
		$(div).html(jqXHR.responseText);
	});

}

function obtenerHtml_html_divConte(idHtml, div) {
	$(div + modal_boto).hide();
	$(div + modal_rHtml).html('');
	$(div).css('display', 'flex');
	$(div + modal_load).show();
	$(div + modal_resu).hide();

	$(div + modal_load).hide();
	$(div + modal_rHtml).html($(idHtml).html());
	$(div + modal_resu).show();
	$(div + modal_boto).show();
}

function obtenerHtml_dataForm_divConte(urlPost, dataFormu, div) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;
	dataFormu[modal_para] = div;

	$(div + modal_rHtml).html('');
	$(div).css('display', 'flex');
	$(div + modal_load).show();
	$(div + modal_resu).hide();

	let dataAjax = {
		url: urlPost,
		method: html_pos,
		data: dataFormu,
		headers: headers
	};

	let request = $.ajax(dataAjax);

	request.done(function(msg) {
		$(div + modal_load).hide();
		$(div + modal_rHtml).html(msg);
		$(div + modal_resu).show();
	});

	request.fail(function(jqXHR, textStatus) {
		$(div + modal_load).hide();
		console.log("Error: " + textStatus);
		$(div + modal_rHtml).html(jqXHR.responseText);
		$('#containerErrorMsg').css('position', 'static');
		$(div + modal_resu).show();
	});

}

function obtenerRequ_dataForm_divConte(urlPost, dataFormu, div) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;

	$(div + modal_load).show();
	$(div + modal_resu).hide();

	let dataAjax = {
		url: urlPost,
		method: html_pos,
		data: dataFormu,
		headers: headers
	};

	let request = $.ajax(dataAjax);

	request.fail(function(jqXHR, textStatus) {
		$(div + modal_load).hide();
		console.log("Error: " + textStatus);
		var tempHtml = $(div + modal_rHtml).html();
		$(div + modal_rHtml).html(jqXHR.responseText);
		$('#containerErrorMsg').css('position', 'static');
		$(div + modal_resu).show();
		setTimeout(function() {
			$(div + modal_rHtml).html(tempHtml);
		}, 3250);
	});

	return request;

}

function obtenerRequ_dataSere_divResult(urlPost, dataFormu, div) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;

	$(div + modal_load).show();
	$(div + modal_resu).hide();

	let dataAjax = {
		type: html_pos,
		enctype: 'multipart/form-data',
		url: urlPost,
		data: dataFormu,
		processData: false,
		contentType: false,
		cache: false,
		headers: headers
	};

	let request = $.ajax(dataAjax);

	request.fail(function(jqXHR, textStatus) {
		$(div + modal_load).hide();
		console.log("Error: " + textStatus);
		$(div + modal_rHtml).html(jqXHR.responseText);
		$('#containerErrorMsg').css('position', 'static');
		$(div + modal_resu).show();
	});

	return request;

}

function obtenerRequ_dataForm_div(urlPost, dataFormu, div) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;

	let dataAjax = {
		url: urlPost,
		method: html_pos,
		data: dataFormu,
		headers: headers
	};

	let request = $.ajax(dataAjax);

	request.fail(function(jqXHR, textStatus) {
		console.log("Error: " + textStatus);
		$(div).html(jqXHR.responseText);
	});

	return request;
}

function obtenerRequ_dataJson(urlPost, dataFormu) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;

	let dataAjax = {
		url: urlPost,
		method: html_pos,
		data: dataFormu,
		headers: headers
	};

	let request = $.ajax(dataAjax);

	request.fail(function(jqXHR, textStatus) {
		console.log("Error: " + textStatus);
		$(div).html(jqXHR.responseText);
	});

	return request;
}

function formularioObtenerInfo(url, list, select) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;

	let va = $(util_has + list + "Select").val();
	let id = $(util_has + list + "List option[value='" + va + "']").data("id");

	if (select !== undefined) {
		va = $(util_has + select + " option:selected").text();
		id = $(util_has + select).val();
	}

	console.log(id + "\t\t[" + va + "]");

	if (va !== undefined && id !== undefined && va !== null && id !== null) {

		let dataAjax = {
			url: url,
			method: html_pos,
			data: { id: id },
			headers: headers
		};

		let request = $.ajax(dataAjax);

		request.done(function(msg) {

			for (let key in msg) {
				let inputTepm = $(util_has + key + 'Form');
				if (inputTepm[0] !== undefined && inputTepm[0].type === 'checkbox') {
					inputTepm.prop('checked', msg[key]);
				} else {
					inputTepm.val(msg[key]);
				}
				if (typeof msg[key] === 'object' && !Array.isArray(msg[key]) && msg[key] !== null) {
					inputTepm.val(msg[key][key + 'Id']);
				}
			}

			$(".bottonEdit").show();
			$(".bottonNuev").hide();

		});

	} else {
		$(".bottonEdit").hide();
		$(".limpiar").val('');
		$(".bottonNuev").show();
	}

}

function formularioObtenerSelect(url, select) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;

	let dataAjax = {
		url: url,
		method: html_pos,
		data: {},
		headers: headers
	};

	let request = $.ajax(dataAjax);

	request.done(function(msg) {
		$(select).html('');
		$(select).append("<option disabled=\"disabled\" selected=\"selected\"></option>");
		for (let opc in msg) {
			$(select).append("<option value=\"" + msg[opc].id + "\" data-si=\"" + msg[opc].si + "\">" + msg[opc].val + "</option>");
		}
	});

}

function formularioGuardarBasic(urlIr, idForm, div, list, select, selects) {

	let dataForm = $(idForm).serialize();
	let request = obtenerRequ_dataForm_divConte(urlIr, dataForm, div);

	request.done(function(msg) {
		$(div + modal_load).hide();
		$(div + modal_rHtml).html(msg);
		$(div + modal_resu).show();

		if (msg !== "") {
			if (list !== undefined) {
				$(list).html('');
				$(list.replace("List", 's')).val('');
				for (let opc in msg) {
					$(list).append("<option data-id=\"" + msg[opc].id + "\" data-si=\"" + msg[opc].si + "\" value=\"" + msg[opc].val + "\"></option>");
				}
			}
			if (select !== undefined) {
				$(select).html('');
				$(select).append("<option disabled=\"disabled\" selected=\"selected\"></option>");
				for (let opc in msg) {
					$(select).append("<option value=\"" + msg[opc].id + "\" data-si=\"" + msg[opc].si + "\">" + msg[opc].val + "</option>");
				}
			}
			if (selects !== undefined) {
				$('select[name="' + selects + '"]').each(function() {
					$(this).html('');
					$(this).append("<option disabled=\"disabled\" selected=\"selected\"></option>");
					for (let opc in msg) {
						$(this).append("<option value=\"" + msg[opc].id + "\" data-si=\"" + msg[opc].si + "\">" + msg[opc].val + "</option>");
					}
				});
			}
			$(div + modal_rHtml).html('<div class="msg-result color-suc"><div class="msg-result_ico"><svg viewBox="0 0 100 150"><g><use xlink:href="#icon_result_su"></use></g></svg></div><div class="msg-result_txt"><h2>Guardado</h2><div>Catálogo actualizado...</div></div></div>');
			setTimeout(function() {
				$(div).hide();
			}, 2750);
		} else {
			$(div + modal_rHtml).html('<div class="msg-result color-err"><div class="msg-result_ico"><svg viewBox="0 0 100 150"><g><use xlink:href="#icon_result_er"></use></g></svg></div><div class="msg-result_txt"><h2>ERROR</h2><div>ERROR actualizado catálogo...</div></div></div>');
			setTimeout(function() {
				$(div).hide();
			}, 2750);
		}
	});
}

function formularioGuardarSerial(urlIr, idForm, div) {

	$(div).css('display', 'flex');
	let form = $(idForm)[0];
	let dataForm = new FormData(form);
	//let dataForm = $(idForm).serialize();
	let request = obtenerRequ_dataSere_divResult(urlIr, dataForm, div);

	request.done(function(msg) {
		$(div + modal_load).hide();
		$(div + modal_rHtml).html(msg);
		$(div + modal_resu).show();
	});
}

function formularioRellenarInfo(url, test) {

	let tokenVa = $(csrf__).attr(csrf_a);
	let tokenId = $(csrf_h).attr(csrf_a);

	let headers = {};
	headers[tokenId] = tokenVa;

	console.log("Test val [" + test + "]");

	if (test !== undefined && test !== null && test.length > 4) {

		let dataAjax = {
			url: url,
			method: html_pos,
			data: { test: test },
			headers: headers
		};

		let request = $.ajax(dataAjax);

		request.done(function(msg) {

			for (let key in msg) {
				let inputTepm = $(util_has + key + 'Form');
				if (inputTepm[0] !== undefined && inputTepm[0].type === 'checkbox') {
					inputTepm.prop('checked', msg[key]);
				} else {
					inputTepm.val(msg[key]);
				}
				if (typeof msg[key] === 'object' && !Array.isArray(msg[key]) && msg[key] !== null) {
					inputTepm.val(msg[key][key + 'Id']);
				}
			}

		});

	}

}

function formularioValidarInput(url, test) {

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
				$(test).addClass('input-invalid');
			} else {
				$(test).removeClass('input-invalid');
			}
		});

	}

}

function validarFormularioJS(inputText, inputAuto, inputAdd) {
	let tempValue = undefined;
	let inpuFocus = "";
	let result = true;

	for (let key in inputText) {
		tempValue = undefined;
		tempValue = $(inputText[key]).val();
		if (tempValue === undefined || tempValue === null || tempValue === '') {
			$(inputText[key]).addClass('input-invalid');
			result = false;
			inpuFocus = inputText[key];
		} else {
			$(inputText[key]).removeClass('input-invalid');
		}
	}

	for (let key in inputAuto) {
		tempValue = $(util_has + inputAuto[key] + "List option[value='" + $(util_has + inputAuto[key] + "s").val() + "']").data("id");
		if (tempValue === undefined || tempValue === null || tempValue === '') {
			$(util_has + inputAuto[key] + "s").addClass('input-invalid');
			result = false;
			inpuFocus = util_has + inputAuto[key] + "s";
		} else {
			$(util_has + inputAuto[key] + "s").removeClass('input-invalid');
		}
	}
	
	for (let key in inputAdd) {
			tempValue = undefined;
			$("input[name='" + inputAdd[key] + "']").each(function() {
				tempValue = $(this).val();
			});
			if (tempValue === undefined || tempValue === null || tempValue === '') {
				$("#" + inputAdd[key] + "s").addClass('input-invalid');
				result = false;
				inpuFocus = "#" + inputAdd[key] + "s";
			} else {
				$("#" + inputAdd[key] + "s").removeClass('input-invalid');
			}
		}

	$(inpuFocus).focus();
	return result;
}

function agregarElemento(select, div) {
	let esta = false;
	let va = $(util_has + select + "s").val();
	let id = $(util_has + select + "List option[value='" + va + "']").data("id");
	let si = $(util_has + select + "List option[value='" + va + "']").data("si");

	if (va !== undefined && id !== undefined && va !== null && id !== null) {
		$("input[name='" + select + "']").each(function() {
			console.log($(this).val() + " == " + id);
			if (id == $(this).val()) {
				esta = true;
			}
		});

		if (!esta) {
			let tempHtml = '<div class="conteElement" id="' + select + id + '"><div>' + va + '&nbsp;</div><div class="ico" onclick="eliminarElemento(\'#' + select + id + '\');"><svg viewBox="0 0 260 280"><g><use xlink:href="#icon_util_del"></use></g></svg></div><input type="hidden" data-si="' + si + '" name="' + select + '" value="' + id + '"></div>';
			$(div).append(tempHtml);
			$(util_has + select + "s").val('');
		}
	}
}

function eliminarElemento(id) {
	$(id).remove();
}

function obtenerVal(inputDataList, inputIdResult) {
	let tempVal = undefined;

	tempVal = $(inputDataList + "List option[value='" + $(inputDataList + "s").val() + "']").data("id")
	if (tempVal === undefined || tempVal === '') {
		tempVal === ''
	}

	$(inputIdResult).val(tempVal);
}

function extenderModal(idModal) {
	$(idModal).css({
	  "width": "80%",
	  "max-height": "80%",
	  "overflow-y": "auto",
	  "text-align": "left"
	});
}