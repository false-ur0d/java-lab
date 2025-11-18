package academy.tochkavhoda.introduction;

public class ZeroSteps1 {
    public int sum(int x, int y) {
        return x + y;
    }

    public int mul(int x, int y) {
        return x * y;
    }

    public int div(int x, int y) {
        return x / y;
    }

    public int mod(int x, int y) {
        return x % y;
    }

    public boolean isEqual(int x, int y) {
        return x == y;
    }

    public boolean isGreater(int x, int y) {
        return x > y;
    }

    public double calculateTriangleSquare(int side1, int side2) {
        return (side1 * (double) side2) / 2.0;
    }

    public double calculateTrianglePerimeter(int side1, int side2) {
        double hypotenuse = Math.sqrt((long) side1 * side1 + (long) side2 * side2);
        return side1 + side2 + hypotenuse;
    }

    public int reverseNumber(int number) {
        int sign = number < 0 ? -1 : 1;
        int n = Math.abs(number);
        int a = n / 100;
        int b = (n / 10) % 10;
        int c = n % 10;
        return sign * (c * 100 + b * 10 + a);
    }

    public long calculate15Degree(int number) {
        long x = number;
        long x2 = x * x;
        long x3 = x2 * x;       
        long x5 = x3 * x2;      
        long x10 = x5 * x5;   
        long x15 = x10 * x5;
        return x15;
    }

    public boolean isInsideRect(int xLeft, int yTop, int xRight, int yBottom, int x, int y) {
        return x >= xLeft && x <= xRight && y >= yTop && y <= yBottom;
    }

    public double sqrtAbs(int number) {
        return Math.sqrt(Math.abs((double) number));
    }

    public boolean isTriangleExist(int side1, int side2, int side3) {
        return side1 + side2 > side3 && side1 + side3 > side2 && side2 + side3 > side1;
    }

    public int getDigitsProduction(int number) {
        int n = Math.abs(number);
        int d1 = (n / 1000) % 10;
        int d2 = (n / 100) % 10;
        int d3 = (n / 10) % 10;
        int d4 = n % 10;
        return d1 * d2 * d3 * d4;
    }

    public boolean isCircleInsideSquare(int radius, int side) {
        return 2L * radius < side;
    }

    public char getCharByCode(short code) {
        return (char) code;
    }

    public short getCodeByChar(char character) {
        return (short) character;
    }

    public char getCharByCodeAndOffset(char ch, short offset) {
        return (char) (ch + offset);
    }

    public boolean isGreaterOrEqual(char ch1, char ch2) {
        return ch1 >= ch2;
    }

    public char getAverageChar(char ch1, char ch2) {
        int avg = ((int) ch1 + (int) ch2) / 2;
        return (char) avg;
    }
}
