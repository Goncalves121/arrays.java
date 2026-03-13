import java.util.Scanner;

public class AjustarParImpar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o número da posição " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) { 
                numeros[i] += 1;
            } else { 
                numeros[i] -= 1;
            }
        }

        System.out.println("Array modificado:");
        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }

        sc.close();
    }
}