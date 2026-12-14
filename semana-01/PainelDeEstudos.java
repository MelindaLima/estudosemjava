import java.util.Scanner;
public class PainelDeEstudos {
    public static void main( String [] args) {

        System.out.println("Painel de Estudos");
        System.out.println("Estudante: Melinda Lima");
        System.out.println("Curso: Sistemas para Internet");
        System.out.println("Meta 2027: Estagiar na área de dados");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String name = sc.nextLine();

        System.out.println("Olá, "+ name + "! Bem-vinda ao seu Painel de Estudos.");
        
        sc.close();

    }
}