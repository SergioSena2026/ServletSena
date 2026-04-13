<div class="modal fade" id="agregarEquipoModal">
  <div class="modal-dialog modal-lg">
    <div class="modal-content">
      <div class="modal-header bg-info text-white">
        <h5 class="modal-title">Agregar Equipos</h5>
        <button class="close" data-dismiss="modal">
          <span>&times;</span>
        </button>
      </div>

      <form action="${pageContext.request.contextPath}/ServletControlador?accion=insertar"
            method="POST" class="was-validated">

        <div class="modal-body">
          <div class="form-group">
            <label for="marca">Marca</label>
            <input type="text" class="form-control" name="marca" required>
          </div>
          <div class="form-group">
            <label for="modelo">Modelo</label>
            <input type="text" class="form-control" name="modelo" required>
          </div>
          <div class="form-group">
            <label for="tipo">Tipo</label>
            <input type="text" class="form-control" name="tipo" required>
          </div>
          <div class="form-group">
            <label for="descripcion_falla">Descripción de la Falla</label>
            <input type="text" class="form-control" name="descripcion_falla" required>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn btn-primary" type="submit">Guardar</button>
        </div>
      </form>
    </div>
  </div>
</div>
