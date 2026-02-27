package Day1;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Cargo cargo = new Cargo();

        System.out.println("Enter the cargo details:");
        System.out.println("Enter the name");

        cargo.setName(scanner.nextLine());

        System.out.println("Enter the description");
        cargo.setDescription(scanner.nextLine());
        System.out.println("Enter the length");
        cargo.setLength(scanner.nextDouble());
        System.out.println("Enter the width");
        cargo.setWidth(scanner.nextDouble());

        System.out.println("The cargo details are:");
        cargo.displayCargoDetails();
    }
}