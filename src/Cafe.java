public class Cafe {
    private String nombre;
    private String tamano;
    private double precio;

    public Cafe(String nombre, String tamano, Double precio){
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;
    }

    public void MostrarTicket(){
        System.out.println("----- TICKET -----");
        System.out.println("Nombre: " + nombre);
        System.out.println("Tamaño: " + tamano);
        System.out.println("Precio: $" + precio);
        System.out.println("------------------");
    }


}
