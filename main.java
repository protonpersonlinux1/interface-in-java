import java.util.Scanner;

public class main{
    Scanner scn = new Scanner(System.in);

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        try {
            System.out.println("Enter 2 number");

        int x = scn.nextInt();
        int y = scn.nextInt();
        int z = x/y;
        System.out.println(x + "/" + y + "= " + z);

    }

    catch (ArithmeticException ex){
        System.out.println("---CATCH BLOCK---");
        System.out.println(ex.toString());
    }

    finally {
        System.out.println("finaly blok");
        System.out.println("App made by");
        System.out.println("me");
        scn.close();

    }
    System.out.println("DONE");
    
    }
}