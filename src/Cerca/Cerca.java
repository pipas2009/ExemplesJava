package Cerca;

public class Cerca {

    public static void main(String[] args) {
        int[] nums= {3,5,7,3,5,6,3,33,5,7,9,5};
        int[] numsOrd= {0,2,4,5,6,8,9,11,17,33,39,45};

        int pos33 = cercaLineal(nums, 33);
        System.out.println("Posició del 33 dins l'array: "+pos33);

        int pos89 = cercaLineal(nums, 89);
        System.out.println("Posició del 89 dins l'array: "+pos89);

        pos33 = cercaLinealOrdenada(numsOrd, 33);
        System.out.println("Posició del 33 dins l'array: "+pos33);

        pos89 = cercaLinealOrdenada(numsOrd, 89);
        System.out.println("Posició del 89 dins l'array: "+pos89);
    }

    public static int cercaLineal(int[] a, int valor){
        for(int i=0; i<a.length; i++){
           if(a[i] == valor){ return i;}
        }
        return -1;
    }

    public static int cercaLinealOrdenada(int[] a, int valor){
        for(int i=0; i<a.length; i++){
            if(a[i] == valor){ return i;
            }else if(a[i]>valor){return -1;}
        }
        return -1;
    }
}
