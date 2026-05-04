public class HabitacionSimple extends Habitacion {
    private boolean desayunoIncluido;
    private double costoServicioBasico;
    private boolean servicio = true;
    private double recargo;

    public HabitacionSimple(String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible,
                            String nombre, String cedula, boolean desayunoIncluido, double costoServicioBasico,
                            boolean servicio, double recargo) {

        super(codigo, tipoHabitacion, tarifaBase, numeroNoches, disponible, nombre, cedula);

        this.desayunoIncluido = desayunoIncluido;
        this.costoServicioBasico = costoServicioBasico;
        this.servicio = servicio;
        this.recargo = recargo;
    }

    @Override
    public double hospedajeBasesubtotal() {
        return getTarifaBase() * getNumeroNoches();
    }

    @Override
    public double descuento() {
        if (getNumeroNoches() > 4) {
            return hospedajeBasesubtotal() * 0.10;
        }
        return 0;
    }

    @Override
    public double servicioAdicional() {
        if (servicio) {
            return recargo;
        }
        return 0;
    }

    @Override
    public double calcularHospedaje() {
        return hospedajeBasesubtotal()
                - descuento()
                + servicioAdicional();
    }

    public boolean isDesayunoIncluido() {
        return desayunoIncluido;
    }

    public void setDesayunoIncluido(boolean desayunoIncluido) {
        this.desayunoIncluido = desayunoIncluido;
    }

    public double getCostoServicioBasico() {
        return costoServicioBasico;
    }

    public void setCostoServicioBasico(double costoServicioBasico) {
        this.costoServicioBasico = costoServicioBasico;
    }

    public boolean isServicio() {
        return servicio;
    }

    public void setServicio(boolean servicio) {
        this.servicio = servicio;
    }

    public double getRecargo() {
        return recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }
}
