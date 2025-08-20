package day4.basic;

public class OperatorsDemo2 {
    public static void main(String[] args) {
        //Assignment operators: = += -= /= *= %=
        //Associativity: right to left

        int a = 4 + 5 -7 / 3 + 3 * 5 -7 % 2;

        int x =5;
        System.out.println(x);
        x = x + 2;
        System.out.println(x);

        x+=2;
        System.out.println(x);
    }
}
