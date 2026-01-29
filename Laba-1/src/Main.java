import  java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("n");
        double n = in.nextDouble();
        System.out.println("x");
        double x = in.nextDouble();
        double sum = 0;
        for (double j = 0; j <= n; j++) {
            double f = Math.pow(-1, j) * Math.pow(x, 2 * j);
            sum += f / factjrial(j);


        }
        System.out.println(sum);
    }

    static double factjrial(double j)
    {
        double f = 1;
        for (double i = 1; i <= j; i++) {

            f *= i;
        }
        return f;
    }
}