import java.util.Scanner;

public class RegulaFalsi {
    static double f(double x) {
        return x * x * x - x - 4;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan batas bawah (a): ");
        double a = in.nextDouble();
        System.out.print("Masukkan batas atas (b): ");
        double b = in.nextDouble();
        double c, fa, fb, fc;

        do {
            fa = f(a); fb = f(b);
            c = (a*fb - b*fa) / (fb - fa);
            fc = f(c);
            if (fa*fc < 0) b = c; else a = c;
        } while (Math.abs(fc) > 0.0001);

        System.out.println("Akar = " + c);
    }
}
