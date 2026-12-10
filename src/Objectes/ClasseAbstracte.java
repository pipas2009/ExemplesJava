package Objectes;

public class ClasseAbstracte {

    public static void main(String[] args) {
        // No es pot fer: Vehicle v =new Vehicle("4874683UCD");
        // No Instanciar/crear un objecte d'una classe abstracte

        Cotxe c= new Cotxe("87534893UTS",3);
        Moto m= new Moto("67349834JHY",49);
        //Sí es poden crear objectes de les subclasses de la subclasse abstracta

    }

    public static abstract class Vehicle{
        String matricula;
        Vehicle(String m){this.matricula=m;}
    }

    public static class Moto extends Vehicle{
        int cilindrada;
        Moto(String m, int c){super(m); this.cilindrada=c;}
    }
    public static class Cotxe extends Vehicle{
        int numPortes;
        Cotxe(String m, int p){super(m); this.numPortes =p;}
    }
}
