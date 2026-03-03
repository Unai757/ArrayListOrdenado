import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> lista = new ArrayList<>();
        System.out.println("¿Cuantos numeros quieres añadir?");
        int numeros=sc.nextInt();
        for(int i=0;i<numeros;i++){
            System.out.println("Introduce el numero "+(i+1));
            lista.add(sc.nextInt());
        }
        //Mostramos la lista sin ordenar
        System.out.println("---------Lista sin ordenar---------");
        System.out.println(lista);
        //Ordenamos la lista con Collections.sort
        Collections.sort(lista);
        System.out.println("---------Lista ordenada---------");
        for (int numero : lista) {
            System.out.print(numero + " ");
        }
        sc.close();
        }
    }
