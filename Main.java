import java.util.Scanner;

public class Main {

  public static void main(String[] args) throws InterruptedException {

    System.out.println("🚪 Welcome to the Elevator Simulation!");
    Scanner scan = new Scanner(System.in);

    Elevator elevator = null;

    System.out.print("Do you want to leave everything on default? (y/n): ");
    String answer = scan.nextLine().trim();

    if (answer.equalsIgnoreCase("n")) {
      System.out.print("Please enter the elevator's top floor: ");
      int topFloor = scan.nextInt();

      System.out.print("Please enter the elevator's bottom floor: ");
      int bottomFloor = scan.nextInt();

      System.out.print("Please enter the elevator's people capacity: ");
      int peopleCapacity = scan.nextInt();

      System.out.print("Please enter the elevator's weight capacity (LB whole number): ");
      int weightCapacity = scan.nextInt();

      System.out.print("Please enter the elevator's floor traversal delay (ms): ");
      int floorTraversalDelay = scan.nextInt();

      System.out.print("Please enter the elevator's passenger interaction delay (ms): ");
      int passengerInteractionDelay = scan.nextInt();

      elevator = ElevatorBuilder.builder()
        .topfloor(topFloor)
        .bottomfloor(bottomFloor)
        .peopleCapacity(peopleCapacity)
        .weightCapacity(weightCapacity)
        .floorTraversalDelay(floorTraversalDelay)
        .passengerInteractionDelay(passengerInteractionDelay)
        .build();

      scan.nextLine(); // clear buffer
    } else if (!answer.equalsIgnoreCase("y")) {
      System.out.println("Invalid input — defaults will be used.");
    }

    // Use defaults if none entered
    if (elevator == null) {
      elevator = ElevatorBuilder.builder().build();
    }

    ElevatorController elevatorController = new ElevatorController(elevator);

    System.out.println("\nPress Ctrl + C to stop the program.\n");
    Thread.sleep(1000);

    while (true) {
      // Add random people occasionally (75% chance)
      int randomChance = (int) (Math.random() * 100);
      if (randomChance < 75) { // 0–74 → 75% chance
        int numPeople = (int) (Math.random() * 6) + 1; // 1–6 people
        for (int i = 0; i < numPeople; i++) {
          elevatorController.addElevatorRequest(Person.generateRandomPerson(elevator));
        }
      }

      // Print elevator state
      System.out.println("\n" + elevator);

      // Move to next destination (this includes delay internally)
      elevatorController.pickAndGoToFloor();

      // Pause between iterations to simulate time passing
      Thread.sleep(5000);
    }
  }
}
