import java.util.Scanner;
import java.util.ArrayList;

public class ParesImpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        ArrayList<Integer> pares = new ArrayList<>();
        ArrayList<Integer> impares = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o número da posição " + (i+1) + ": ");
            numeros[i] = sc.nextInt();

            if (numeros[i] % 2 == 0) {
                pares.add(numeros[i]);
            } else {
                impares.add(numeros[i]);
            }
        }

        System.out.println("Quantidade de números pares: " + pares.size());
        System.out.println("Números pares: " + pares);

        System.out.println("Quantidade de números ímpares: " + impares.size());
        System.out.println("Números ímpares: " + impares);

        sc.close();
    }
}