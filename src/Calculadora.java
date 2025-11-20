import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        System.out.println("CALCULADORA SIMPLE");
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce dos números:");
        int num1 = sc.nextInt();
        sc.nextLine();
        int num2 = sc.nextInt();
        sc.nextLine();
        System.out.println("Introduce la operación a realizar (1=suma / 2=resta):");
        int op = sc.nextInt();
        sc.nextLine();
        double resultado = 0;
        switch (op){
            case 1:
                resultado = num1 + num2;
                break;
            case 2:
                resultado = num1 - num2;
                break;
        }
        System.out.println("El resultado es " + resultado);
    }
}
