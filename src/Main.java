import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите номер задания:");
        int t = in.nextInt();
        switch (t) {
            case 1: {
                System.out.println("Введите значение температуры в цельсиях");
                int c = in.nextInt();
                double f = (c * 1.8 + 32);
                System.out.println("Значение температуры в фаренгейтах:" + f);
            }
            break;
            case 2: {
                System.out.println("Введите количество рублей:");
                double rub = in.nextInt();
                double usdt = rub * 0.012;
                double eu = rub * 0.0104;
                System.out.println("Евро:" + eu);
                System.out.println("Доллары:" + usdt);
            }
            break;
        }
    }
}

