import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String letra;

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma letra: ");
        letra = sc.nextLine();
        System.out.print(letra);


        Scanner sc2 = new Scanner(System.in);
        System.out.print("Digite uma letra: ");
        letra = sc2.nextLine();
        System.out.print(letra);

        sc.close();
        sc2.close();

    }
}