public class App {
    public static void main(String[] args) throws Exception {
        View view = new View();

        int [] numeros = { 5, 10, 20, 2, 40, 33, 7, 22, 4, 39, 1 };
        while (true) { 
            view.showMenu();
            int option = view.inputOption(3);

            switch(option){
                case 1:
                    System.out.println("Metodo MergeSorter");
                    view.showPasosMenu();
                    int showSteps = view.inputOption(2);
                    System.out.println("");
                    MergeSorter mergeSorter = new MergeSorter();
                    mergeSorter.sort(numeros, showSteps == 1);
                    System.exit(option);
                case 2:
                    System.out.println("Metodo QuickSorter");
                    view.showPasosMenu();
                    int showStep = view.inputOption(2);
                    System.out.println("");
                    QuickSorter quickSorter = new QuickSorter();
                    quickSorter.sort(numeros, showStep == 1);
                    System.exit(option);
                case 3:
                    System.out.println("Adios");
                    System.exit(option);
                default:
                    System.exit(option);
            }
        }
    }
}
