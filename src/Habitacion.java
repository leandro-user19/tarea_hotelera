public abstract class Habitacion {
    private String codigo;
    private String tipoHabitacion;
    private double tarifaBase;
    private int numeroNoches;
    private boolean disponible;
    private String nombre;
    private String cedula;

    public Habitacion(String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible, String nombre, String cedula){
        setCodigo(codigo);
        setTipoHabitacion(tipoHabitacion);
        setTarifaBase(tarifaBase);
        setNumeroNoches(numeroNoches);
        setDisponible(disponible);
        setNombre(nombre);
        setCedula(cedula);
    }

    public boolean isDisponible(){
        return disponible;
    }

    public void ocupar(){
        if(disponible){
            disponible=false;
            System.out.println("Habitacion ocupada");
        }else{
            System.out.println("La habitación ya está ocupada");
        }
    }

    public void liberar(){
        if(!disponible){
            disponible = true;
            System.out.println("Habitación liberada");
        } else {
            System.out.println("Ya estaba disponible");
        }
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo +
                "\nTipo: " + tipoHabitacion +
                "\nCliente: " + nombre +
                "\nCedula: " + cedula;
    }

    public abstract double hospedajeBasesubtotal();

    public abstract double descuento();

    public abstract double servicioAdicional();

    public abstract double calcularHospedaje();


    public void mostrarDatos(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Cedula: " + cedula);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public int getNumeroNoches() {
        return numeroNoches;
    }

    public void setNumeroNoches(int numeroNoches) {
        this.numeroNoches = numeroNoches;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
}
