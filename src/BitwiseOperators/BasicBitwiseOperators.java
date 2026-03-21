package BitwiseOperators;

public class BasicBitwiseOperators {
    public static void basicOperators(int a, int b){
        System.out.println("AND (&) "+ (a&b));
        System.out.println("OR (|) "+ (a|b));
        System.out.println("NOT (~a) "+ (~a));
        System.out.println("XOR (^) "+ (a^b));
        System.out.println("LEFT SHIFT (<<) "+ (a<<b));
        System.out.println("RIGHT SHIFT (>>) "+ (a>>b));

    }
    public static void main(String[] args) {
        int a= 5;
        int b= 1;
        basicOperators(a,b);

    }
}
