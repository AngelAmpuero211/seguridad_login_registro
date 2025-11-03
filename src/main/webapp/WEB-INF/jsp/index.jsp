<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login y Registro</title>
    <link rel="stylesheet" href="/webjars/bootstrap/5.3.3/css/bootstrap.min.css" />
</head>
<body class="bg-light">
    <div class="container my-5">
        <h1 class="text-center mb-5 text-primary">Plataforma de Autenticación Core</h1>

        <div class="row">
            <div class="col-md-6 border-end pe-4">
                <h2 class="mb-4 text-success">Registro de Usuario</h2>
                <form:form action="/procesa/registro" method="post" modelAttribute="nuevoUsuario" class="bg-white p-4 rounded shadow-sm">
                    <div class="mb-3">
                        <form:label path="nombreUsuario" class="form-label">Nombre de Usuario:</form:label>
                        <form:input path="nombreUsuario" class="form-control"/>
                        <form:errors path="nombreUsuario" class="text-danger small"/>
                    </div>
                    <div class="mb-3">
                        <form:label path="contrasena" class="form-label">Contraseña:</form:label>
                        <form:password path="contrasena" class="form-control"/>
                        <form:errors path="contrasena" class="text-danger small"/>
                    </div>
                    <div class="mb-3">
                        <form:label path="confirmacionContrasena" class="form-label">Confirmación de Contraseña:</form:label>
                        <form:password path="confirmacionContrasena" class="form-control"/>
                        <form:errors path="confirmacionContrasena" class="text-danger small"/>
                    </div>

                    <!-- Nombre Real -->
                    <div class="mb-3">
                        <form:label path="nombre" class="form-label">Nombre:</form:label>
                        <form:input path="nombre" class="form-control"/>
                        <form:errors path="nombre" class="text-danger small"/>
                    </div>
                    <div class="mb-3">
                        <form:label path="apellido" class="form-label">Apellido:</form:label>
                        <form:input path="apellido" class="form-control"/>
                        <form:errors path="apellido" class="text-danger small"/>
                    </div>
                    <div class="mb-3">
                        <form:label path="correo" class="form-label">Correo Electrónico:</form:label>
                        <form:input path="correo" class="form-control"/>
                        <form:errors path="correo" class="text-danger small"/>
                    </div>
                    <div class="mb-3">
                        <form:label path="fechaDeNacimiento" class="form-label">Fecha de Nacimiento:</form:label>
                        <form:input path="fechaDeNacimiento" type="date" class="form-control"/>
                        <form:errors path="fechaDeNacimiento" class="text-danger small"/>
                    </div>

                    <button type="submit" class="btn btn-success w-100 mt-3">Registrar</button>
                </form:form>
            </div>
            <div class="col-md-6 ps-4">
                <h2 class="mb-4 text-primary">Iniciar Sesión</h2>
                <form action="/procesa/login" method="post" class="bg-white p-4 rounded shadow-sm">
                    <c:if test="${not empty org.springframework.validation.BindingResult.nombreUsuarioLogin}">
                        <div class="alert alert-danger" role="alert">
                            <c:forEach items="${org.springframework.validation.BindingResult.nombreUsuarioLogin.globalErrors}" var="error">
                                ${error.defaultMessage}<br>
                            </c:forEach>
                            <c:forEach items="${org.springframework.validation.BindingResult.nombreUsuarioLogin.fieldErrors}" var="error">
                                ${error.defaultMessage}<br>
                            </c:forEach>
                        </div>
                    </c:if>
                    <div class="mb-3">
                        <label for="nombreUsuarioLogin" class="form-label">Nombre de Usuario:</label>
                        <input type="text" name="nombreUsuarioLogin" id="nombreUsuarioLogin" class="form-control" 
                               value="${nombreUsuarioLogin != null ? nombreUsuarioLogin : ''}">
                    </div>
                    <div class="mb-3">
                        <label for="contrasenaLogin" class="form-label">Contraseña:</label>
                        <input type="password" name="contrasenaLogin" id="contrasenaLogin" class="form-control">
                    </div>

                    <button type="submit" class="btn btn-primary w-100 mt-3">Entrar</button>
                </form>
            </div>
        </div>
    </div>
</body>
</html>