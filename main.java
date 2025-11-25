import java.sql.SQLOutput;
import java.util.Scanner;

public class PedidosCafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean anotherOrder;

        System.out.println("Do you want to order? true or false");
        anotherOrder = sc.nextBoolean();

        while (anotherOrder) {

            System.out.println("Do you want latte? true or false");
            boolean isLatte = sc.nextBoolean();

            if (!isLatte) {
                System.out.println("---------------------");
                System.out.println("Sorry! All drinks have a latte");
            } else {

            // Só chega aqui quem respondeu TRUE para latte:
            System.out.println("---------------------");
            System.out.println("Do you want ice? true or false");
            boolean isIced = sc.nextBoolean();

            System.out.println("---------------------");
            System.out.println("Do you want chantilly? true or false");
            boolean withChantilly = sc.nextBoolean();

            System.out.println("---------------------");
            System.out.println("How many pumps of vanilla do you want?");
            int vanillaPump = sc.nextInt();


            // Ingredientes
            if (withChantilly) {
                System.out.println("---------------------");
                System.out.println("Your order will include: Vanilla latte topped with whipped cream.");
            } else if (isIced) {
                System.out.println("---------------------");
                System.out.println("Your order will include: Espresso + milk + vanilla + ice.");
            } else {
                System.out.println("---------------------");
                System.out.println("Your order will include: Espresso, steamed milk and a hint of vanilla");
            }

            if (vanillaPump >= 2) {
                System.out.println("charge $1 extra");
            }

        }
            System.out.println("---------------------");
            System.out.println("Do you want to order again? true or false");
            anotherOrder = sc.nextBoolean();

        }
        System.out.println("Thank you!");
    }
}

