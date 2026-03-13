import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("정수를 입력하세요! : ");

        int n1 = sc.nextInt();

        System.out.println("정수를 입력하세요! : ");
        int n2 = sc.nextInt();

        System.out.println("입력숫자1 : " + n1 + "\n"
                + "입력숫자2 : " + n2);
    }
}