package dominio;

public class Equipo {
    //==ATRIBUTOS DE INSTANCIA==
    private int id;
    private String marca;
    private String modelo;
    private String tipo;
    private String descripcion_falla;
    private String estado;

    //==CONSTRUCTORES
    //Constructor Vacío
    public Equipo() {
    }

    // Constructor para cuando solo se necesita el ID
    public Equipo(int id) {
        this.id = id;
    }

    /*
            Constructor sin id, lo genera la base de datos
            Constructor sin estado, está "Recibido" por defecto en la base de datos
        */
    public Equipo(String marca, String modelo, String tipo, String descripcion_falla) {
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.descripcion_falla = descripcion_falla;
    }

    // Constructor completo
    public Equipo(int id, String marca, String modelo, String tipo, String descripcion_falla) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.descripcion_falla = descripcion_falla;
    }

    //==METODOS GET==
    public int getId() {return this.id;}
    public String getMarca() {return this.marca;}
    public String getModelo() {return this.modelo;}
    public String getTipo() {return this.tipo;}
    public String getDescripcion_falla() {return this.descripcion_falla;}
    public String getEstado() {return this.estado;}

    //==METODOS SET==
    public void setMarca(String marca) {this.marca = marca;}
    public void setModelo(String modelo) {this.modelo = modelo;}
    public void setTipo(String tipo) {this.tipo = tipo;}
    public void setDescripcion_falla(String descripcion_falla) {this.descripcion_falla = descripcion_falla;}
    public void setEstado(String estado) {this.estado = estado;}

    //==ToString==
    @Override
    public String toString() {
        return "Equipos{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", tipo='" + tipo + '\'' +
                ", descripcion_falla='" + descripcion_falla + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
