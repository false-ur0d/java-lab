package academy.tochkavhoda.introduction;

import java.util.Random;

public class ZeroSteps2 {
    public int sumSquares(int count) {
        if (count <= 0) return 0;
        int sum = 0;
        for (int i = 1; i <= count; i++) {
            sum += i * i;
        }
        return sum;
    }

    public int sumOdds(int count) {
        if (count <= 0) return 0;
        int sum = 0;
        for (int i = 1; i <= count; i += 2) {
            sum += i;
        }
        return sum;
    }

    public double sumInverses(int count) {
        if (count <= 0) return 0.0;
        double sum = 0.0;
        for (int i = 1; i <= count; i++) {
            sum += 1.0 / i;
        }
        return sum;
    }

    public long factorial(int count) {
        if (count <= 0) return 1L;
        long prod = 1L;
        for (int i = 1; i <= count; i++) {
            prod *= i;
        }
        return prod;
    }

    public int prodDigits(int value) {
        int n = Math.abs(value);
        if (n == 0) return 0;
        int prod = 1;
        while (n > 0) {
            prod *= (n % 10);
            n /= 10;
        }
        return prod;
    }

    public int fibonacci(int number) {
        if (number <= 0) return 0;
        if (number == 1) return 1;
        int a = 0;
        int b = 1;
        for (int i = 2; i <= number; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public long sum2Powers(int max) {
        if (max < 0) return 0L;
        long sum = 0L;
        long term = 1L;
        for (int i = 0; i <= max; i++) {
            sum += term;
            term <<= 1;
        }
        return sum;
    }

    public int sumSquaresWithBarrier(int count, int barrier) {
        if (count <= 0) return 0;
        int sum = 0;
        for (int i = 1; i <= count; i++) {
            sum += i * i;
            if (sum > barrier) break;
        }
        return sum;
    }

    public int sumPairProd(int count1, int count2) {
        if (count1 <= 0 || count2 <= 0) return 0;
        int sum = 0;
        for (int i = 1; i <= count1; i++) {
            for (int j = 1; j <= count2; j++) {
                sum += i * j;
            }
        }
        return sum;
    }

    public int sumPairProdWithBarrier(int count1, int count2, int barrier) {
        if (count1 <= 0 || count2 <= 0) return 0;
        int sum = 0;
        for (int i = 1; i <= count1; i++) {
            for (int j = 1; j <= count2; j++) {
                int p = i * j;
                if (p < barrier) sum += p;
            }
        }
        return sum;
    }

    public double sumInversePairProd(int count1, int count2) {
        if (count1 <= 0 || count2 <= 0) return 0.0;
        double sum = 0.0;
        for (int i = 1; i <= count1; i++) {
            for (int j = 1; j <= count2; j++) {
                sum += 1.0 / (i * j);
            }
        }
        return sum;
    }

    public int sumTripleProd(int count1, int count2, int count3) {
        if (count1 <= 0 || count2 <= 0 || count3 <= 0) return 0;
        int sum = 0;
        for (int i = 1; i <= count1; i++) {
            for (int j = 1; j <= count2; j++) {
                for (int k = 1; k <= count3; k++) {
                    sum += i * j * k;
                }
            }
        }
        return sum;
    }

    public double calculateE() {
        double sum = 1.0;
        double term = 1.0;
        int n = 1;
        while (true) {
            term /= n;
            if (term < 1e-6) break;
            sum += term;
            n++;
        }
        return sum;
    }

    public double calculatePi() {
        double sum = 0.0;
        double term;
        int k = 0;
        do {
            term = 1.0 / (2L * k + 1L);
            if (k % 2 == 0) sum += term; else sum -= term;
            k++;
        } while (term >= 1e-8);
        return 4.0 * sum;
    }

    public double calculateCircleSquare(double length, int count) {
        if (length <= 0 || count <= 0) return 0.0;
        double cx = length / 2.0;
        double cy = length / 2.0;
        double radius = length / 2.0;
        double r2 = radius * radius;
        Random rnd = new Random();
        int inside = 0;
        for (int i = 0; i < count; i++) {
            double x = rnd.nextDouble() * length;
            double y = rnd.nextDouble() * length;
            double dx = x - cx;
            double dy = y - cy;
            if (dx * dx + dy * dy <= r2) inside++;
        }
        return length * length * ((double) inside / count);
    }
}
