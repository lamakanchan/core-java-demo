package day1.intro;

public class Addition {
    public static void main(String[] args) {
        int number1 = 10;
        int number2 = 20;
        int sum = number1 + number2;
        System.out.println(sum);
        System.out.println("sum is: " + sum);
        System.out.println("sum of number1 and number2 is: " + sum);
        System.out.println("sum of "  + number1 + " and " +number2 + " is: " + sum);

    }
}
//we can write string in different ways for different pattern
//first we only chose "sum". so, it only print out 30.
//second, we wrote "sum is: " + sum. this printed out "sum is: 30.
//Third, we wrote "sum of number1 and number2 is: " + sum.
// This printed out sum of number1 and number2 is 30.
//lastly, we wrote the string like "sum of " + number1 + " and " + number2 + " is " +sum.
//This printed out sum 10 + 20 is: 30 (here, 10 + 20 are the value we put in integers for number1 and number2.

