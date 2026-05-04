public class HabitacionSimple extends Habitacion{
    private boolean desayunoIncluido;
    private double costoServicioBasico;
    private boolean servicio=true;
    private double recargo;

    public HabitacionSimple (String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible, String nombre, String cedula, boolean desayunoIncluido, double costoServicioBasico, boolean servicio, double recargo){
        super(codigo, tipoHabitacion, tarifaBase, numeroNoches, disponible, nombre, cedula);
        setDesayunoIncluido(desayunoIncluido);
        setCostoServicioBasico(costoServicioBasico);
        setServicio(servicio);
        setRecargo(recargo);

    }

    public boolean isDesayunoIncluido() {
        return desayunoIncluido;
    }

    public void noDesayuno(){
        if(desayunoIncluido){
            desayunoIncluido=false;
            System.out.println("Desayuno no incluido");
        }else{
            System.out.println("No Desayuno");
        }
    }

    public void siDesayuno(){
        desayunoIncluido=true;
        System.out.println("Desayuno incluido");
    }

    @Override
    public double hospedajeBasesubtotal() {
        return getTarifaBase(35)*getNumeroNoches();
    }

    @Override
    public double descuento() {
        if (getNumeroNoches()>4){
            System.out.println("Si aplica descuento");
                    return (hospedajeBasesubtotal()*0.10)-hospedajeBasesubtotal();
        }else{
            System.out.println("No aplica descuento");
            return 0;
        }
    }

    @Override
    public double servicioAdicional() {
        if (servicio){
            System.out.println("Si aplica recargo");
            System.out.println("Ingrese el valor del recargo: ");
            return recargo;
        }else{
            System.out.println("No aplica recargo");
        }
        return 0;
    }

    @Override
    public double calcularHospedaje() {
        return hospedajeBasesubtotal()-descuento()+0.15+servicioAdicional();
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
