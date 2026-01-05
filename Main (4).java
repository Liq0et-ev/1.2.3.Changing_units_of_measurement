import java.util.Scanner;
import java.util.InputMismatchException;
//Vladislav Ebert 241RDB316
public class Main {
    public static void main(String[] args) {
        double x = 0, y = 0;
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print(" ");
            System.out.print("Ievadiet x koordinātu: ");
            x = sc.nextDouble();
            System.out.print("Ievadiet y koordinātu: ");
            y = sc.nextDouble();

            boolean GreyCircle = (((Math.pow((x - 5), 2))+ (Math.pow((y - 3),2)))<=4*4);

            boolean GreyTriangle = ((y >= (-x + 9)) && (x <= 5) && (y <= 8));

            boolean WhiteCube = ((x>=4) && (x <= 5) && (y >= 2) && (y <=3));

            if (GreyCircle && WhiteCube) {
                System.out.println("White");
            } else if (GreyCircle && WhiteTriangle) {
                System.out.println("Grey");
            } else {
                System.out.println("White");
            }


            sc.close();

        } catch (InputMismatchException e) {
            System.out.println("Nav reāli skaitli");
        }
    }
}

