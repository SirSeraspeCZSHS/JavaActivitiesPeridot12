package Basic_Structure_and_Syntax;

public class Datatype {
    public static void main(String[] args) {
        System.out.println("Acticviy # 2: Data Types");
        byte myByte = 100;
        System.out.println("Byte value: " + myByte);
        short myShort = 5000;
        System.out.println("Short value: " + myShort);
        int myInt = 100000;
        System.out.println("Int value: " + myInt);
        long myLong = 1234567890123456789l;
        System.out.println("Long value: " + myLong);
        float myFloat = 3.14f;
        System.out.println("Float value: " + myFloat);
        double myDouble = 3.141592653589793d;
        System.out.println("Double value: " + myDouble);
        float myScientificFloat = 1.23e4f; // scientific notation for float
        System.out.println("Scientific Float value: " + myScientificFloat);
        double myScientificDouble = 1.23e-4d; // scientific notation for double
        System.out.println("Scientific Double value: " + myScientificDouble);
        boolean myBoolean = true;
        System.out.println("Boolean value: " + myBoolean);
        char myChar = 'A';
        System.out.println("Char value: " + myChar);
        char myVar1 = 123, myVar2 = 125, myVar3 = 37;
            System.out.println(myVar1);
            System.out.println(myVar2);
            System.out.println(myVar3);
        String myNull;
        myNull = null;
        System.out.println("Null value: " + myNull);
        var myVarNum = 5;         // int
        var myVarDouble = 9.98;   // double
        var myVarChar = 'D';      // char
        var myVarBoolean = true;  // boolean
        var myVarString = "Hello"; // String
        System.out.println("Var Num value: " + myVarNum);
        System.out.println("Var Double value: " + myVarDouble);
        System.out.println("Var Char value: " + myVarChar);
        System.out.println("Var Boolean value: " + myVarBoolean);
        System.out.println("Var String value: " + myVarString);
    }
}
