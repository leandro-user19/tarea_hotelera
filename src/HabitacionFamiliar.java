public class HabitacionFamiliar extends Suite {

    private int numeroPersonas;
    private double descuentoFamiliar;

    public HabitacionFamiliar(String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible,
                              String nombre, String cedula, boolean desayunoIncluido, double costoServicioBasico,
                              boolean servicio, double recargo, boolean jacuzzi, boolean servicioPremium,
                              int numeroPersonas, double descuentoFamiliar) {

        super(codigo, tipoHabitacion, tarifaBase, numeroNoches, disponible,
                nombre, cedula, desayunoIncluido, costoServicioBasico,
                servicio, recargo, jacuzzi, servicioPremium);

        setNumeroPersonas(numeroPersonas);
        setDescuentoFamiliar(descuentoFamiliar);
    }

    public int getNumeroPersonas() {
        return numeroPersonas;
    }

    public void setNumeroPersonas(int numeroPersonas) {
        this.numeroPersonas = numeroPersonas;
    }

    @Override
    public double hospedajeBasesubtotal() {
        double subtotal = super.hospedajeBasesubtotal();

        if (numeroPersonas > 4) {
            System.out.println("Recargo por personas extra");
            subtotal += 20 * (numeroPersonas - 4);
        }

        return subtotal;
    }



    public double getDescuentoFamiliar() {
        return descuentoFamiliar;
    }

    @Override
    public double descuento() {
        if (getNumeroPersonas() >= 4) {
            System.out.println("Aplica descuento familiar");
            return hospedajeBasesubtotal() * 0.15;
        } else {
            System.out.println("No aplica descuento familiar");
            return 0;
        }
    }

    public void setDescuentoFamiliar(double descuentoFamiliar) {
        this.descuentoFamiliar = descuentoFamiliar;
    }
}

