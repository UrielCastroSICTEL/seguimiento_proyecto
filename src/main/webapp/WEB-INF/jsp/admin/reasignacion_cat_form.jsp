<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<body>

	<div class="conte-main_conte_data">
		<div class="conte-main_conte_data_">
			<div class="wrapper">
				<div class="select_wrap">
					<div class="default_option" onclick="selectOptionDefault(this);" id="default_option">
						<div class="option">
							<div class="icon"><svg viewBox="0 0 32 32"><use xlink:href="#icon_menu_resp"></use></svg></div>
							<p>SELECCIONE UN RESPONSABLE</p>
						</div>
					</div>
					<div class="select">
						<c:forEach items="${empleados}" var="v">
						<div class="option" onclick="selectOptionOne(this, 'admin/reasignacion/proyecto/list', {empleadoId:'${v.empleadoId}'}, '#conteProy');">
							<div class="icon"><svg viewBox="0 0 32 32"><use xlink:href="#icon_menu_opti"></use></svg></div>
							<p>[${v.empleadoEmail}] ${v.empleadoNomCompl}</p>
						</div>								
						</c:forEach>
					</div>
				</div>
			</div>		
		</div>
		
		<div class="conte-main_conte_data_co">
			<br>
			<div id="conteProy"></div>
			<br>
		</div>
	</div>
			
</body>
</html>
