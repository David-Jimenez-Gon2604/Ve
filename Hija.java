public class Hija extends Padre{
    //Atributos para la hija 
    protected String cilindrada;

    // constructor 
    public Hija(String marca,int vel, String modelo, String cilindrada){
      
       // llamar al constructor del padre

       super(marca,vel,modelo);

       //constructor hija
       this.cilindrada = cilindrada;
       
    }
    //sobrecarga de metodos/ Polimorfismo
    @Override
    public void saludar (){
        System.out.println("Marca del Vehiculo "+this.marca);
        System.out.println("Velocidad Maxima " +this.vel);
        System.out.println("Modelo del Vehiculo " +this.modelo);
        System.out.println("Cilindrada del Vehiculo " +this.cilindrada);

    } 



}