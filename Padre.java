public class Padre {
    //Atributos
    protected String marca;
    protected int vel;
    protected String modelo;

    //Constructor
    public Padre(String marca, int vel, String modelo){
        this.marca = marca;
        this.vel = vel;
        this.modelo = modelo;

    }

    //Metodo del padre
    public void saludar(){
        System.out.println("Hola soy el Papa");
        System.out.println("Marca del Vehiculo "+this.marca);
        System.out.println("Velocidad Maxima  "+this.vel);
        System.out.println("Modelo del Vehiculo "+this.modelo);

    }
}