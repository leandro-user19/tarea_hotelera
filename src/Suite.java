public class Suite extends HabitacionSimple {
    private boolean jacuzzi;
    private boolean servicioPremium;

    public Suite(String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible,
                 String nombre, String cedula, boolean desayunoIncluido, double costoServicioBasico,
                 boolean servicio, double recargo, boolean jacuzzi, boolean servicioPremium) {

        super(codigo, tipoHabitacion, tarifaBase, numeroNoches, disponible,
                nombre, cedula, desayunoIncluido, costoServicioBasico, servicio, recargo);

        this.jacuzzi = jacuzzi;
        this.servicioPremium = servicioPremium;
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

    public double premium() {
        if (servicioPremium) {
            return getRecargo();
        }
        return 0;
    }

    public double calcularHospedaje() {
        return hospedajeBasesubtotal() - descuento() + premium() + servicioAdicional();
    }

    public boolean isJacuzzi() {
        return jacuzzi;
    }

    public void setJacuzzi(boolean jacuzzi) {
        this.jacuzzi = jacuzzi;
    }

    public boolean isServicioPremium() {
        return servicioPremium;
    }

    public void setServicioPremium(boolean servicioPremium) {
        this.servicioPremium = servicioPremium;
    }
}