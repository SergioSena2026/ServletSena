<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<fmt:setLocale value="es_MX"/>

<section id="equipos">
  <div class="container">
    <div class="row">
      <div class="col-md-9">
        <div class="card">
          <div class="card-header">
            <h4>Listado de Equipos</h4>
          </div>
          <table class="table table-striped">
            <thead class="thead-dark">
            <tr>
              <th>#</th>
              <th>Marca</th>
              <th>Modelo</th>
              <th>Tipo</th>
              <th>Descripción de Falla</th>
            </tr>
            </thead>
            <tbody>
            <!-- Iteramos cada elemento de la lista de equipos -->
            <c:forEach var="equipo" items="${equipos}" varStatus="status">
              <tr>
                <td>${status.count}</td>
                <td>${equipo.marca}</td>
                <td>${equipo.modelo}</td>
                <td>${equipo.tipo}</td>
                <td>${equipo.descripcion_falla}</td>
                <td>
                  <a href="${pageContext.request.contextPath}/ServletControlador?accion=editar&id=${equipo.id}"
                     class="btn btn-secondary">
                    <i class="fas fa-edit"></i> Editar
                  </a>
                </td>
              </tr>
            </c:forEach>
            </tbody>
          </table>
        </div>
      </div>

      <!-- Inicio Tarjetas para los totales -->
      <div class="col-md-3">
        <div class="card text-center bg-success text-white mb-3">
          <div class="card-body">
            <h3>Total Equipos</h3>
            <h4 class="display-4">
              <i class="fas fa-users"></i> ${totalEquipo}
            </h4>
          </div>
        </div>
      </div>
      <!-- Fin Tarjetas para los totales -->
    </div>
  </div>
</section>
<!-- Agregar equipo MODAL -->
<jsp:include page="/WEB-INF/paginas/equipo/agregarEquipo.jsp"/>
