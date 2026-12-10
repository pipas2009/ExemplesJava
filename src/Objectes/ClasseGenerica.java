package Objectes;

public class ClasseGenerica {

    public static void main(String[] args) {
        Parking<Cotxe> pc= new Parking();
        pc.aparcar(new Cotxe("647382HJK"),1);
        pc.aparcar(new Cotxe("478342HUS"),3);

        Parking<Bicicleta> pb= new Parking<>();
        pb.aparcar(new Bicicleta("megamo"),2);

        pc.print();
        pb.print();
    }

    public static class Parking<E>{
        E pc1, pc2, pc3;
        public Parking(){
            pc1=null; pc2=null;pc3=null;
        }

        public void aparcar(E c, int np){
            if(np==1){pc1=c;}
            if(np==2){pc2=c;}
            if(np==3){pc3=c;}
        }

        public void print(){
            System.out.println("PARKING: ");
            String s= "";
            if(pc1==null){s="Buida";}else{s= pc1.toString();}
            System.out.println(s);
            if(pc2==null){s="Buida";}else{s= pc2.toString();}
            System.out.println(s);
            if(pc3==null){s="Buida";}else{s= pc3.toString();}
            System.out.println(s);
        }
    }

    public static class Cotxe{
        String matricula;
        Cotxe(String m){ this.matricula = m;}
        public String toString(){return matricula;}
    }

    public static class Bicicleta{
        String marca;
        Bicicleta(String m){this.marca=m;}
        public String toString(){return marca;}
    }
}
