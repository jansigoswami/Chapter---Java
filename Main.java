import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("jansi is great");
        Scanner input = new Scanner(System.in);
        System.out.println("what you say?");
        System.out.println(input.nextLine());
    }
}

// public means the class Main can be accessed publically
//class is name group of properties and functions,
//Main is name of the file, if the name of file is Main.java thn public class have to have Main as its name.
//functions in classes are known as menthod
//main function is reserved - entry point of java progr.
//static variables n function do not depend on obj
// static - is used bcz we want to run main fn without creating an obj of class Main/Demo.
//  (String[] args) - cmd line arguments string[ ] is an array (coollection of strngs)
//javac Main.java
//java Main
//system is a class
//out is in system
// scanner class can be used for inputs 
//SYSTEM.OUT - MEANS cmd line / computer/ display
//system.in means ur keyboard/ input
