//Ups_2025
import java.util.Scanner;

public class View {

    //Variable global privada para el scaner
    private final Scanner scanner;
    public View(){
        System.out.println("Metodos de Ordenamiento");
        scanner = new Scanner(System.in);
    }
    
    public void showMenu(){
        System.out.println("------Menu metodos-------");
        System.out.println("1   ->    MergeSort ");
        System.out.println("2   ->    QuickSort ");
        System.out.println("3   ->    Salir ");
        System.err.println("Seleccione la opcion: ");
    }

    public int inputOption(int max){
        int option = -1;
        while(true){
            if(scanner.hasNextInt()){
                //si ingreso un numero
                option = scanner.nextInt();
                if (option >= 1 && option <= max) 
                    break;   
            }else{
                scanner.next();
            }
            System.out.print("Opcion Invalida, ingrese nuevamente: ");
        }
        return option;
    }

    public void showPasosMenu() {
        System.out.println("-Desea ver los pasos?-");
        System.out.println("1   ->    Si");
        System.out.println("2   ->    No");
        System.err.println("Seleccione la opcion: ");
    }
}

 