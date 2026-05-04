public class Suite extends HabitacionSimple{
    private boolean jacuzzi;
    private boolean servicioPremium;

    public Suite (String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible,
                  String nombre, String cedula, boolean desayunoIncluido, double costoServicioBasico,
                  boolean servicio, double recargo, boolean jacuzzi, boolean servicioPremium){
        super(codigo, tipoHabitacion, tarifaBase, numeroNoches, disponible, nombre, cedula, desayunoIncluido, costoServicioBasico, servicio, recargo);
        setJacuzzi(jacuzzi);
        setServicioPremium(servicioPremium);

    }

    public boolean isJacuzzi() {
        return jacuzzi;
    }

    public void jacuzznoiuso(){
        if(jacuzzi){
            jacuzzi=false;
            System.out.println("No jacuzzi");
        }else{
            System.out.println("sin jacuzzi");
        }
    }

    public void jacuzziuso(){
        jacuzzi=true;
        System.out.println("Jacuzzi incluido");
    }



    @Override
    public double hospedajeBasesubtotal() {
        return getTarifaBase()*getNumeroNoches();
    }

    @Override
    public double descuento() {
        if (getNumeroNoches()>4){
            System.out.println("Si aplica descuento");
            return (hospedajeBasesubtotal()*0.10);
        }else{
            System.out.println("No aplica descuento");
            return 0;
        }
    }

    public double premium(){
        if (servicioPremium){
            System.out.println("Si aplica recargo");
            System.out.println("Ingrese el valor del recargo: ");
            return getRecargo();
        }else{
            System.out.println("No aplica recargo");
        }
        return 0;
    }

    public void setJacuzzi(boolean jacuzzi) {
        this.jacuzzi = jacuzzi;
    }

    public boolean isServicioPremium() {
        return servicioPremium;
    }

    public void nopremium(){
        if(servicioPremium){
            servicioPremium=false;
            System.out.println("No premium");
        }else{
            System.out.println("sin premium");
        }
    }

    public void sipremium(){
        servicioPremium=true;
        System.out.println("Premium incluido");
    }


    public void setServicioPremium(boolean servicioPremium) {
        this.servicioPremium = servicioPremium;
    }
}
