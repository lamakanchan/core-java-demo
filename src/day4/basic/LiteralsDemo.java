package day4.basic;

public class LiteralsDemo {
    public static void main(String[] args) {
        //literals: a source code representation of fixed value
        // literals: fixed value + data type
        // 1.Integer Literal type 344 456456,343453,98406343 (default int)

        byte b = 127;
        short s = 23324;
        int i = 2147483647;
        long l = 345984454;  //when the long value is less than or equal to given int
        long l2 = 43854390548L; //when the long value is larger than given int value, you need L at the end.
        long l3 = 94593850948956L;

        //2. floating literals 23.45, 67.89 (double)
        float f = 32.45F;
        double d = 32.45;

        // 3. boolean literals true false
        boolean bl1 = true;
        boolean bl2 = false;

        //4. Character literals '1' 'a' '@'
        // character literals can be any character.

        char ch1 = 'a';
        char ch2 = '1';
        char ch3 = '@'; //you can only put one character within the single qoute
        char ch4 = '\u0000';   //however, if you need to write more than one character, you need to add \ in the front

        //5. String literals: "fsd"
        String s1 = "Hello";
        String s2 = "abc@123";
        String s3 = "123";
        String s4 = "23.34";
        String s5 = "true";
        String s6 = "";
        String s7 = " ";
        String s8 = "Hello, my name is Kanchan Lama. I am learning full stack java.";
        String s9 = "a";
        //no matter what you write inside the double quote, it is a string.

        //6. Null Literals

        String s10 = null;

        //this is an object in java
        LiteralsDemo ob = new LiteralsDemo();
        LiteralsDemo obj = null;




    }
}
