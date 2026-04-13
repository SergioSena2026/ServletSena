<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">

  <!-- Bootstrap CSS -->
  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css" integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
  <script src="https://kit.fontawesome.com/f90d3bf50d.js" crossorigin="anonymous"></script>

  <title>Editar Equipo</title>
</head>
<body>

<!-- Cabecero -->
<jsp:include page="/WEB-INF/paginas/comunes/cabecero.jsp"/>
<form action="${pageContext.request.contextPath}/ServletControlador?accion=modificar" method="POST" class="was-validated">
  <input type="hidden" name="id" value="${equipo.id}">
  <!-- Botones de navegación -->
  <jsp:include page="/WEB-INF/paginas/comunes/botonesNavegacionEdicion.jsp"/>

  <section id="details">
    <div class="container">
      <div class="row">
        <div class="col">
          <div class="card">
            <div class="card-header">
              <h4>Editar Equipo</h4>
            </div>
            <div class="card-body">
              <!-- Verificación para evitar errores si equipo es null -->
              <c:if test="${not empty equipo}">

                <!-- Campo Marca -->
                <div class="form-group">
                  <label for="marca">Marca</label>
                  <input type="text" id="marca" class="form-control" name="marca" required
                         value="${equipo.marca}" autofocus aria-label="Marca del Equipo">
                </div>

                <!-- Campo Modelo -->
                <div class="form-group">
                  <label for="modelo">Modelo</label>
                  <input type="text" id="modelo" class="form-control" name="modelo" required
                         value="${equipo.modelo}" aria-label="Modelo del Equipo">
                </div>

                <!-- Campo Tipo -->
                <div class="form-group">
                  <label for="tipo">Tipo</label>
                  <input type="text" id="tipo" class="form-control" name="tipo" required
                         value="${equipo.tipo}" aria-label="Tipo de Equipo">
                </div>


                <!-- Campo Descripción de Falla -->
                <div class="form-group">
                  <label for="descripcion_falla">Descripción de la Falla</label>
                  <input type="text" id="descripcion_falla" class="form-control" name="descripcion_falla" required
                         value="${equipo.descripcion_falla}" autofocus aria-label="Descripción de la Falla">
                </div>

                <div class="modal-footer">
                  <button class="btn btn-primary" type="submit">Guardar</button>
                </div>
              </c:if>

            </div>
          </div>
        </div>
      </div>
    </div>
  </section>
</form>
<!-- Pie de Página -->
<jsp:include page="/WEB-INF/paginas/comunes/piePagina.jsp"/>

<!-- Scripts de Bootstrap y dependencias -->
<script src="https://code.jquery.com/jquery-3.3.1.slim.min.js" integrity="sha384-q8i/X+965DzO0rT7abK41JStQIAqVgRVzpbzo5smXKp4YfRvH+8abtTE1Pi6jizo" crossorigin="anonymous"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.14.7/umd/popper.min.js" integrity="sha384-UO2eT0CpHqdSJQ6hJty5KVphtPhzWj9WO1clHTMGa3JDZwrnQq4sF86dIHNDz0W1" crossorigin="anonymous"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/js/bootstrap.min.js" integrity="sha384-JjSmVgyd0p3pXB1rRibZUAYoIIy6OrQ6VrjIEaFf/nJGzIxFDsf4x0xIM+B07jRM" crossorigin="anonymous"></script>

</body>
</html>
