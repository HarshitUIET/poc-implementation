
package Day2;
import java.util.Scanner;

public class Main{
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the number of shipments:");
    int n = sc.nextInt();
    sc.nextLine(); 

    Shipment[] shipments = new Shipment[n];

    for (int i = 0; i < n; i++) {
      System.out.println("Enter the shipment " + (i + 1) + " details:");
      System.out.print("Enter the shipper name: ");
      String shipperName = sc.nextLine();
      System.out.print("Enter the mode of transportation: ");
      String modeOfTransportation = sc.nextLine();
      System.out.print("Enter the total Weight (in Kg): ");
      Float totalWeight = sc.nextFloat();
      sc.nextLine(); 
      System.out.print("Enter the arrival port: ");
      String arrivalPort = sc.nextLine();
      System.out.print("Enter the departure port: ");
      String departurePort = sc.nextLine();

      shipments[i] = Shipment.createNewShipment(shipperName, modeOfTransportation, totalWeight, arrivalPort, departurePort);
    }

    System.out.println("\nShipment Details are :");

    System.out.printf("%-15s%-15s%-25s%-15s%-20s%s\n", "Shipment ID", "Shipper Name", "Mode of Transportation", "Total Weight", "Arrival Port", "Departure Port");

    for (Shipment shipment : shipments) {
      System.out.println(shipment);
    }

  }
}