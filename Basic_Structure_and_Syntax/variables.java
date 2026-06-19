package Basic_Structure_and_Syntax;

public class variables {
    public static void main(String[] args) {
        String name = "Ireneo D. Seraspe JR.";
        int age = 23;// declaring and initializing variables
        final int score = 10;
        String subject;// declaring variables without initializing
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Score: " + score);
        //score = 15; // This will cause an error because score is declared as final
        age = 24; // reassigning the value of age
        System.out.println("Updated Age: " + age);
        float height = 5.9f; // declaring and initializing a float variable
        System.out.println("Height: " + height);
        char section = 'P';
        System.out.println("Section: " + section);
        boolean regularStudent = true;
        System.out.println("Regular Student: " + regularStudent);
    }
}
