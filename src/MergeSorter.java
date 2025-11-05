public class MergeSorter {
    public MergeSorter() { 
        
    }

    public void sort(int[] numeros, boolean showSteps) {
        if (numeros == null || numeros.length <= 1) {
            printArray(numeros);
            return;
        }
        int[] aux = new int[numeros.length];
        mergeSort(numeros, aux, 0, numeros.length - 1, showSteps);
        System.out.println("Resultado Final: ");
        printArray(numeros);
    }

    private void mergeSort(int[] a, int[] aux, int left, int right, boolean showSteps) {
        if (left >= right) 
            return;
        int mid = left + (right - left) / 2;
        mergeSort(a, aux, left, mid, showSteps);
        mergeSort(a, aux, mid + 1, right, showSteps);
        merge(a, aux, left, mid, right, showSteps);
    }

    private void merge(int[] a, int[] aux, int left, int mid, int right, boolean showSteps) {
        for (int k = left; k <= right; k++) aux[k] = a[k];

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (aux[i] <= aux[j]) {
                a[k++] = aux[i++];
            } else {
                a[k++] = aux[j++];
            }
        }
        while (i <= mid) a[k++] = aux[i++];
        while (j <= right) a[k++] = aux[j++];

        if (showSteps) printPaso(a);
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