public class DemoCafe {
    private String nombre;

    private String tamano;

    private double precio;


    public DemoCafe(String nombre, String tamano, double precio){
         this.nombre = nombre;
         this.tamano = tamano;
         this.precio = precio;

         mostrartiket();

    }

    public void mostrartiket(){
         System.out.println("nombre"+ nombre);
         System.out.println("tamano"+ tamano);
         System.out.println("precio"+ precio);

    }



}
