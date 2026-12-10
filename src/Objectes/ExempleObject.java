package Objectes;

public class ExempleObject {

    public static void main(String[] args) {
        Persona p1= new Persona("Paco", 40);
        Persona p2= new Persona("Paco", 40);
        Persona p3=p1;
        System.out.println(p1);
        System.out.println(p2);

        String totesPersones= p1 +"\n"+ p2.toString();

        System.out.println("Són iguals? "+p1.equals(p2));
        System.out.println("Són iguals? "+p1.equals(p3));

    }

    public static class Persona{
        String nom;
        int edat;

        public Persona(String n, int e){
            this.nom=n; this.edat=e;
        }

        public boolean equals(Object o){
            Persona altra= (Persona) o;
            return nom.equals(altra.nom) && edat==altra.edat;
        }

        public String toString(){
            return nom.toUpperCase() +", "+ edat+ "anys.";
        }
    }
}
