package day4.basic;

public class OperatorsDemo3 {
    public static void main(String[] args) {
        // increment and decrement operators: ++ --

        int a = 10;
        System.out.println(a);
        ++a; //a+=1; a = a+1; // you can use all these if you want to increase value of a by 1.
        int x =5;
        System.out.println(x);
        System.out.println(x++); //post increment (when the ++ is after x, it is post increment)
        System.out.println(x);
        System.out.println(++x); //pre increment (when the ++ is before x, it is pre increment)

        int m =8;
        int n = m++;
        System.out.println(m); //9
        System.out.println(n); //8


    }
}
