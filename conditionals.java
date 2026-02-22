import java.util.Scanner;
public class conditionals {
    public static void main(String[] args) {

 Scanner input = new Scanner (System.in);

 System.out.println("Enter a number: ");
 int numberOne = input.nextInt();

if (numberOne> 0) {
    System.out.println("The number is positive");
}
else if (numberOne < 0) {
    System.out.println("The number is negative");
}
else {
    System.out.println("The number is zero");
}
