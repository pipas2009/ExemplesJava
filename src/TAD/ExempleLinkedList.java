package TAD;

import java.util.LinkedList;

public class ExempleLinkedList {

    public static void main(String[] args) {

        LinkedList<Persona> llista; //Declaració de LinkedList
        llista = new LinkedList<>(); //Creació de la linkedList

        System.out.println("Esta buida?"+ llista.isEmpty());
        System.out.println("SIZE: "+ llista.size());

        llista.add(new Persona("PAco", 33));
        llista.add(new Persona("Pau", 20));
        llista.add(new Persona("Aina", 49));

        llista.remove(1);//esborrar l'element de la posició 1(comença a la zero)
        System.out.println("Esta buida?"+ llista.isEmpty());
        System.out.println("SIZE: "+ llista.size());

        //Recorrer la llista
        for(int i=0; i<llista.size(); i++){
            System.out.print(" "+llista.get(i).nom+",");
        }


    }


    public static class Persona{
        String nom;
        int edat;

        public Persona(String n, int e){
            this.nom=n;
            this.edat=e;
        }
    }
}
