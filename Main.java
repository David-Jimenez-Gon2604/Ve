public class Main {

    public static void main(String[] args) {
        Padre padre = new Padre("HONDA",4500,"CIVIC 2001");
        padre.saludar();
        System.out.println("-------------------------");

         Hija hija = new Hija("BMW ", 2640, "M3 COMPETITION", "2,993 cm" );
        hija.saludar();

    }
}