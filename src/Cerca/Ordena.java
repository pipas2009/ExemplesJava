package Cerca;

public class Ordena {

    public static void main(String[] args) {
        int[] nums = {5, 8, 7, 3, 6, 2, 9, 4};

        System.out.println("Posició del mínim: " + posMinim(nums, 0, nums.length - 1));
        printArray(nums);
        //insertation(nums);
        //selection(nums);
        //bubbleSorts(nums);
        //bubbleRec(nums, nums.length - 1);
        mergeSort(nums, 0, nums.length-1);
        printArray(nums);
    }

    public static void insertation(int[] a) {
        for (int k = 1; k < a.length; k++) {
            int temp = a[k];
            int j = k - 1;
            while (j >= 0 && temp <= a[j]) {
                if (a[j] < temp) {
                    a[k] = a[j];
                    a[k] = temp;
                }
                a[j + 1] = temp;
            }
        }
    }

    public static void printArray(int[] a) {
        System.out.println("\n Array: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + ", ");
        }
    }

    public static int posMinim(int[] a, int i, int j) {
        int m = a[i];
        int pos = i;
        for (int k = i + 1; k <= j; k++) {
            if (a[k] < m) {
                m = a[k];
                pos = k;
            }
        }
        return pos;
    }

    public static void selection(int[] a) {
        for (int i = 1; i < a.length - 1; i++) {
            int pos = posMinim(a, i, a.length - 1);
            int temp = a[i];
            a[i] = a[pos];
            a[pos] = temp;
        }
    }

    public static void bubbleSorts(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
    }

    public static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static void bubbleRec(int[] a, int f) {
        if (f > 0) {
            for (int i = 0; i < f; i++) {
                if (a[i] > a[i + 1]) {
                    swap(a, i, i + 1);
                }
            }
            bubbleRec(a, f - 1);
        }
    }

    public static void mergeSort(int[] a, int b, int t){
        if(b<t){
            int mid= (b+t)/2;
            mergeSort(a,b,mid);
            mergeSort(a, mid+1, t);
            merge(a, b, mid, t);
        }
    }

    public static void merge(int[] A, int b, int m, int e) {

        int i = b;
        int j = m + 1;
        int index = b;
        int k;

        int[] temp = new int[A.length];

        while (i <= m && j <= e) {
            if (A[i] < A[j]) {
                temp[index] = A[i];
                i = i + 1;
            } else {
                temp[index] = A[j];
                j = j + 1;
            }
            index++;
        }

        if (i > m) {
            while (j <= e) {
                temp[index] = A[j];
                index++;
                j++;
            }
        } else {
            while (i <= m) {
                temp[index] = A[i];
                index++;
                i++;
            }
        }
        k = b;
        while (k < index) {
            A[k] = temp[k];
            k++;
        }
    }
}
