<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<body>
	
	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_ti"> DASHBOARD ${año} </div>
		<div class="conte-main_conte_data_co">
			<div class="conte-main_conte_data_co-kpis">
				<div class="kpi link color-suc" onclick="$(contenedor_def).html($(modal_load_div).html());obtenerHtml_dataForm_div('proyecto/pre/list', {proyectoStatus:'ACTIVO'}, '#conte-main_conte');">
					<svg viewBox="0 0 32 32"><use class="color-suc" xlink:href="#icon_menu_proy"></use></svg>
					<div class="kpi_txt msg-result err">
						<span class="kpi_label">SOLICITUDES ID</span>
						<span class="kpi_value"><fmt:formatNumber type="number" pattern="###,##0" value="${proyPresolNo}"/></span>
					</div>
				</div>
			</div>
			<div class="conte-main_conte_data_co-kpis">
				<div class="kpi link color-suc" onclick="obtenerHtml_dataForm_div('proyecto/list', {proyectoStatus:'ACTIVO'}, '#conte-main_conte');">
					<svg viewBox="0 0 32 32"><use class="color-suc" xlink:href="#icon_menu_proy"></use></svg>
					<div class="kpi_txt msg-result err">
						<span class="kpi_label">PROY. ACTIVOS</span>
						<span class="kpi_value"><fmt:formatNumber type="number" pattern="###,##0" value="${proyActivoNo}"/></span>
					</div>
				</div>
				<div class="kpi link color-err" onclick="obtenerHtml_dataForm_div('proyecto/list', {proyectoStatus:'SIN_CAMBIO'}, '#conte-main_conte');">
					<svg viewBox="0 0 32 32"><use class="color-err" xlink:href="#icon_menu_proy"></use></svg>
					<div class="kpi_txt">
						<span class="kpi_label">PROY. SIN CAMBIOS</span>
						<span class="kpi_value"><fmt:formatNumber type="number" pattern="###,##0" value="${proyZombieNo}"/></span>
					</div>
				</div>
				<div class="kpi link" onclick="obtenerHtml_dataForm_div('proyecto/list', {proyectoStatus:'ELIMINADO'}, '#conte-main_conte');">
					<svg viewBox="0 0 32 32"><use xlink:href="#icon_menu_proy"></use></svg>
					<div class="kpi_txt">
						<span class="kpi_label">PROY. FINALIZADOS</span>
						<span class="kpi_value"><fmt:formatNumber type="number" pattern="###,##0" value="${proyTermiaNo}"/></span>
					</div>
				</div>
			</div>
			<br>
		</div>
	</div>
	
	<script type="text/javascript">obtenerJson_log('proyecto/grupo/validar');</script>

</body>
</html>
