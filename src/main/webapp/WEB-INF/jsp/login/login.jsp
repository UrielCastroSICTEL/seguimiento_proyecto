<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestión de proyectos</title>
<link rel="icon" type="image/svg" href="<c:url value="/resources/logo_sictel_solo.svg"/>">
<link rel="stylesheet" type="text/css" href="<c:url value="/resources/login.css"/>">
<script type="text/javascript" src="<c:url value="/resources/jquery-3.7.1.js"/>"></script>
<script type="text/javascript" src="<c:url value="/resources/jquery.transit.min.js"/>"></script>
<script type="text/javascript" src="<c:url value="/resources/grupo_sictel-0.1.js"/>"></script>

<meta name="description" content="App para la gestión de contratos y convenios.">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<meta property="og:title" content="Gestión contratos" />
<meta property="og:type" content="App" />
<meta property="og:image" content="https://aplicativos.sictel.com/gestion_contrato/resources/logo_sictel_gs.jpg" />
<meta property="og:description" content="App para la gestión de contratos y convenios." />

<script type="text/javascript">


</script>


</head>

<body onload="loadLogin();">

	<svg id="svg-source" height="0" version="1.1" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" style="position: absolute">
		<g id="btn_ok">
			<path d="M30.844 3.602A1.24 1.24 0 0 0 30 3.274c-.365 0-.693.156-.921.406l-.001.001L8.957 25.674l-6.076-6.036a1.25 1.25 0 1 0-1.762 1.773l7 6.953.022.015.015.021c.074.061.159.114.25.156l.007.003c.037.026.079.053.123.077l.007.003a1.216 1.216 0 0 0 .948-.014l-.008.003c.053-.031.098-.061.14-.094l-.003.002c.102-.05.189-.11.268-.179l-.001.001.015-.023.02-.014 21-22.953a1.24 1.24 0 0 0 .328-.844c0-.365-.156-.693-.406-.921l-.001-.001z"/>
		</g>
		<g id="btn_eje_o">
			<path d="M1 10c0-3.9 3.1-7 7-7s7 3.1 7 7h-1c0-3.3-2.7-6-6-6s-6 2.7-6 6H1zm4 0c0-1.7 1.3-3 3-3s3 1.3 3 3-1.3 3-3 3-3-1.3-3-3zm1 0c0 1.1.9 2 2 2s2-.9 2-2-.9-2-2-2-2 .9-2 2z"/>
		</g>
		<g id="btn_eje_c">
			<path d="M8 2c-1.5 0-2.8.4-3.9 1.2l.8.7C5.8 3.3 6.8 3 8 3c3.3 0 6 2.7 6 6h1c0-3.9-3.1-7-7-7zM1 3l1.6 1.5C1.6 5.7 1 7.3 1 9h1c0-1.5.5-2.8 1.4-3.8l2.2 2C5.2 7.7 5 8.3 5 9c0 1.7 1.3 3 3 3 .8 0 1.5-.3 2-.8l3 2.8.7-.7-12-11L1 3zm5.3 4.9 2.9 2.7c-.3.2-.7.4-1.2.4-1.1 0-2-.9-2-2 0-.4.1-.8.3-1.1zM11 9.5l-1-.9c-.2-.8-.9-1.5-1.8-1.6l-1-.9c.3-.1.5-.1.8-.1 1.7 0 3 1.3 3 3v.5z"/>
		</g>
		<g id="error_img">
			<path style="fill:#ff0;stroke-width:.0702919" d="M52.766 11.634h-5.16L29.601 43.53l3.12 6.625 35.167.245 3.602-6.5z"/>
			<path d="M80.087 58.094c.352-.41 1.754 1.515 1.407 2.049-.312.48-1.64 1.538-4.39 3.807-9.708 8.009-15.83 15.083-17.825 20.556-.916 2.436.328-.887-.51 2.166 5.013.461 5.957 1.104 7.063 2.74 1.044 1.304 1.276 3.515 2.454 12.246 2.271-1.091 5.824-3.203 5.824-3.203l.594-17.52s14.938-9.877 15.45-9.877c.81 0 1.349 1.068.971 1.902-4.634 3.732-9.67 6.747-14.56 9.944l-.46 17.52s-7.116 4.235-7.415 4.604c-.153.253-.031 1.713.162 3.905 1.758.187 3.654-.002 5.177 1.268 1.133.967 2.173 2.996 2.238 5.019 1.778.307 6.44.146 6.44.146s.266 11.882.248 17.593c3.405 3.792 8 7.173 11.595 10.379.485.9-.426 3.536-1.1 2.924-4.338-3.942-8.482-7.7-12.733-11.635-.065-5.505-.264-10.93-.3-16.436l-4.15-.081v42.38c2.128.185 4.319.112 6.472.307 0 0 .27 11.817.27 17.545a481.559 481.559 0 0 0 11.59 10.55c.216.834-.414 2.21-1.115 2.411-3.841-3.067-9.095-7.931-12.902-11.46v-16.35l-4.198-.245c-1.146 6.748-3.636 13.648-7.37 18.398-3.425 4.338-6.903 7.007-11.541 8.776-2.184.834-2.75.9-7.092.9-4.153.034-4.989-.066-6.85-.733-4.61-1.636-8.682-4.672-11.945-8.843-3.964-5.073-5.79-10.226-7.246-18.435-1.433-.128-2.862-.054-4.295.015-.064 5.505-.099 11.011-.135 16.518-4.233 4.049-8.161 7.8-12.542 11.598-.592-.054-1.315-1.455-1.315-2.322 3.538-3.353 8.12-7.631 11.673-10.945.001-5.938.005-11.875-.024-17.813 0 0 4.436.127 6.523.127v-42.38H19.91v16.519c-3.606 3.353-8.89 8.4-12.519 11.34-.75.609-1.98-1.408-1.014-2.256 1.317-1.154 3.128-2.81 11.337-10.65.07-2.355 0-14.62.06-17.943l6.466.006c.266-3.902 2.196-5.257 3.436-5.69 1.318-.383 2.675-.335 4.018-.335l.452-3.956c.291.09-7.806-4.411-8.002-5.22-.288-5.656-.216-17.02-.216-17.02-3.263-2.07-13.025-8.502-14.402-9.492-.63-.453.369-2.836 1.108-2.353.937.61 15.26 9.68 15.26 9.68s.488 13.868.488 17.716l5.8 3.377c1.096-4.251 1.37-10.426 2.451-12.187 2.368-3.721 7.389-1.715 7.389-2.803 0-.634.068-.802-.364-2.437-1.023-4.815-2.701-7.304-16.426-19.115-1.619-1.297-3.397-2.718-6.61-4.57-.82-.474.297-3.038 1.323-2.423 3.511 2.102 2.622 1.011 9.012 6.484 9.923 8.51 13.707 13.247 15.055 19.453l.464 2.842s7.56-.339 11.837-.437c.326-1.404.216-1.632.513-2.533 1.644-5.406 7.981-13.281 16.556-20.622 6.553-5.64 6.34-4.964 6.705-5.39zm-42.763 32.36c-2.098.044-2.54 10.984-3.014 16.376l-.189 2.27h32.331l-.216-2.436c-1.24-14.15-1.464-14.997-2.759-16.399-.957-1.074-25.095-.87-26.153.189Zm14.243 27.889c.594 21.757 3.776 39.243 9.438 51.89.97 2.184 3.28 7.06 5.825 10.078 4.126-4.942 5.957-10.755 6.741-15.517.512-3.037.54-4.639.54-26.596v-23.326l-.62-1.134c-.999-1.869-1.484-1.936-12.297-1.936l-9.815-.033zm-23-6.14c-.513.233-1.187.834-1.484 1.335-.566.934-.566 1.1-.566 25.194 0 24.126 0 24.293.62 27.263 1.474 7.182 2.95 9.775 6.607 14.616 1.841-2.614 4.173-6.446 6.336-11.446 6.456-15.04 8.456-34.617 8.872-49.988l.162-7.408-9.816.033c-6.876 0-10.085.134-10.732.4zm8.304 68.341-1.294 1.869c2.764 2.443 7.886 4.556 9.848 5.42 3.618 1.157 6.035 1.187 9.756.186 5.117-1.299 8.692-4.59 9.761-5.673l-1.699-2.57c-5.527-8.408-9.842-21.556-12.026-36.773-.54-3.604-.755-5.206-.836-6.207-.027-.266-.58 3.538-.86 6.021-1.787 15.799-5.535 27.604-12.65 37.727z" style="stroke-width:.0298974;stroke-dasharray:none"/>
			<path d="M51.782 41.621a1.954 2.186 0 0 0-1.212-.624 2.005 2.243 0 0 0-1.555.656c-.627.697-.717 1.694-.395 2.51.475 1.168 1.689 1.576 2.646 1.079.934-.498 1.158-1.548 1.12-2.182-.011 0-.043-.841-.604-1.407zm-2.88-4.047c.068 1.893 2.936 1.897 3 0 .29-3.245 1.032-11.596 1.01-14.644-.024-.94-.706-1.498-1.61-1.711a4.533 5.071 0 0 0-1.767 0c-.922.221-1.643.79-1.643 1.755v.095z" style="fill:#010101;stroke-width:.373683"/>
			<path style="fill:#8b0000;fill-opacity:1;stroke-width:.373683" d="m50.222 49.492.191 3.063c-3.03.032-3.185-.028-15.315.023-2.435.01-4.539-1.17-5.698-3.407-1.227-2.372-.498-5.945.126-7.13 4.37-8.304 9.886-20.643 15.053-29.397.886-1.5 2.512-4.162 5.84-4.107 2.903.05 4.798 2.344 5.811 4.228 4.206 7.814 11.106 21.364 15.232 29.606.71 1.415 1.293 5.24-.561 7.616-.973 1.246-2.508 2.578-4.932 2.574-.627-.002-13.401-.02-15.705.023-.105-1.669-.105-1.087-.199-3.11 1.921-.033 11.03.003 15.601.063 3.48.045 4.529-3.554 3.122-6.212-3.84-7.255-11.398-22.272-15.074-29.079-1.052-1.949-2.23-2.592-3.24-2.607-1.247-.018-2.407.613-3.376 2.332-1.38 2.448-11.805 22.702-15.223 29.915-.236.497-.642 2.396-.021 3.707.569 1.203 2.12 1.845 2.931 1.872 3.01.1 15.437.027 15.437.027z"/>
		</g>
	</svg>

	

	<div class="container">
		<div class="welcome">
			<div class="pinkbox">
				<div class="signup nodisplay">
					<h1 class="title_b">REGISTRO</h1>
					<form autocomplete="off">
						<input type="text" placeholder="username">
						<input type="email" placeholder="email">
						<input type="password" placeholder="password">
						<input type="password" placeholder="confirm password">
						<button class="button submit">REGISTRARSE</button>
					</form>
				</div>
				<div class="signin">
					<h1 class="title_b">ACCESO</h1>
					<form class="more-padding" autocomplete="off" action="login" method="post">

						<div class="field username">
							<input type="text" id="username" name="username" required>
							<label for="username">Usuario</label>
						</div>
						<div class="field password">
							<input type="password" id="password" name="password" required>
							<div id="btnViewPass" class="buttonPass" onclick="passView();">
								<svg viewBox="0 0 16 16"><g filter=""><use xlink:href="#btn_eje_o"></use></g></svg>
							</div>
							<label for="password">Contraseña</label>
						</div>

						<button class="button submit" id="btnSignin" onclick="$('#modalDiv').show()">LOGIN</button>
					</form>
				</div>
			</div>
			<div class="leftbox nodisplay">
				<div class="box">
					<h2 class="title">
						<span>SISTEMA</span><br>RESGUARDO
					</h2>
					<!-- <p class="desc">
						<span>IT-SHOP</span>
					</p> -->
					<img class="logo" src="resources/logo_sictel_gs.svg" />
					<p class="account"></p>
					<button class="button" id="signin" onclick="signin();">login</button>
				</div>
			</div>
			<div class="rightbox">
				<div class="box">
					<h2 class="title">
						<span>SISTEMA</span><br><!-- GESTIÓN DE CONTRATOS -->
					</h2>
					<p class="desc">
						<span>GESTIÓN DE PROYECTOS</span>
					</p>
					<img class="logo" src="resources/logo_sictel_gs.svg" />
					<p class="account"></p>
					<button class="button nodisplay" id="signup" onclick="signup();">REGISTRARSE</button>
				</div>
			</div>
		</div>
	</div>

	<div id="modalDiv" class="modal">
		<div class="modal-contenido-none">
			<div class="loader">
				<div class="tile"></div>
			</div>
		</div>
	</div>

		<c:if test="${param.error}">

		<div id="modalErrorDiv" class="modal">
			<div class="modal-contenido">
				<div class="alert-contenedor" id="errorLogin">
					<div class="alert-icon">
						<svg viewBox="0 0 100 200"><use xlink:href="#error_img"></use></svg>
					</div>

					<div class="alert-mensaje">

						<c:if test="${not empty SPRING_SECURITY_LAST_EXCEPTION}">
							<h2>Error!</h2>
							<h4>${SPRING_SECURITY_LAST_EXCEPTION.message}</h4>
						</c:if>


						<c:if test="${empty SPRING_SECURITY_LAST_EXCEPTION}">
							<h2>Error!</h2>
							<h4>A ocurrido un error de sistema</h4>
						</c:if>
					</div>
					<div class="alert-mensaje">
						<form>
							<button class="button submit" type="button" onclick="$('#modalErrorDiv').hide();">
								<svg viewBox="0 0 30 30"><g filter=""><use xlink:href="#btn_ok"></use></g></svg>&nbsp;&nbsp;OK&nbsp;&nbsp;
							</button>
						</form>
					</div>

				</div>
			</div>
		</div>
		
		<script type="text/javascript">$('#modalErrorDiv').css('display', 'flex');</script>
		
		</c:if>

</body>