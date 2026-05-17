public class Main {

    public static double f(double x) {
        return Math.sqrt(1 + Math.pow(x, 5));
    }


    public static double rectangleMethod(double a, double b, double h) {
        double sum = 0.0;
        int n = (int) Math.round((b - a) / h);

        for (int i = 0; i < n; i++) {

            double xMid = a + i * h + h / 2.0;
            sum += f(xMid);
        }
        return h * sum;
    }


    public static double trapezoidalMethod(double a, double b, double h) {
        int n = (int) Math.round((b - a) / h);

        double sum = 0.5 * (f(a) + f(b));

        for (int i = 1; i < n; i++) {
            sum += f(a + i * h);
        }
        return h * sum;
    }


    public static double simpsonMethod(double a, double b, double h) {
        int n = (int) Math.round((b - a) / h);


        if (n % 2 != 0) {
            throw new IllegalArgumentException("Для методу Сімпсона кількість відрізків (n) має бути парною!");
        }

        double sum = f(a) + f(b);

        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            if (i % 2 == 0) {
                sum += 2 * f(x);
            } else {
                sum += 4 * f(x);
            }
        }
        return (h / 3.0) * sum;
    }

    public static void main(String[] args) {

        double a = 0.0;
        double b = 2.0;
        double h = 0.25;

        System.out.println("Обчислення інтеграла функції sqrt(1 + x^5)");
        System.out.printf("Інтервал: [%.2f, %.2f], крок: %.2f\n", a, b, h);
        System.out.println("--------------------------------------------------");

        double rectResult = rectangleMethod(a, b, h);
        System.out.printf("1. Метод прямокутників (середніх): %.6f\n", rectResult);

        double trapResult = trapezoidalMethod(a, b, h);
        System.out.printf("2. Метод трапецій:                 %.6f\n", trapResult);

        double simpResult = simpsonMethod(a, b, h);
        System.out.printf("3. Метод Сімпсона:                 %.6f\n", simpResult);
    }
}