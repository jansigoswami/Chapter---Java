import java.util.Scanner;

public class Input {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("please enter your roll num");
        int rollno = input.nextInt();
        System.out.println("Your rolll num is - " + rollno  );
    }
}
