import java.util.Scanner;
public class VariabelTipeDataaa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //operator aritmatika
    System.out.print("bilangan 1: ");
    int a = sc.nextInt();
    System.out.print("bilangan 2: ");
    int b = sc.nextInt();
    System.out.println("hasil: ");
    System.out.println(a + "+" + b + "=" + (a+b));
    System.out.println(a + "-" + b + "=" + (a-b));
    System.out.println(a + "*" + b + "=" + (a*b));
    System.out.println(a + "/" + b + "=" + (a/b));
    }
}
