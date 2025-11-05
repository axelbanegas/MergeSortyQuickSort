public class QuickSorter {
    public QuickSorter() { 

    }

    public void sort(int[] numeros, boolean showSteps) {
        if (numeros == null || numeros.length <= 1) {
            printArray(numeros);
            return;
        }
        quickSort(numeros, 0, numeros.length - 1, showSteps);
        System.out.println("Resultado Final: ");
        printArray(numeros);
    }

    private void quickSort(int[] a, int lo, int hi, boolean showSteps) {
        if (lo >= hi) 
            return;
        int p = partition(a, lo, hi);
        if (showSteps) printPaso(a);
        quickSort(a, lo, p - 1, showSteps);
        quickSort(a, p + 1, hi, showSteps);
    }

    private int partition(int[] a, int lo, int hi) {
        int pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (a[j] <= pivot) {
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
                i++;
            }
        }
        int tmp = a[i];
        a[i] = a[hi];
        a[hi] = tmp;
        return i;
    }

    private void printPaso(int[] a) {
        System.out.print("Paso: [");
        for (int idx = 0; idx < a.length; idx++) {
            System.out.print(a[idx]);
            if (idx < a.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    private void printArray(int[] a) {
        if (a == null || a.length == 0) {
            System.out.println();
            return;
        }
        for (int i = 0; i < a.length; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(a[i]);
        }
        System.out.println();
    }
}