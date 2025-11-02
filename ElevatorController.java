import java.util.*;

public class ElevatorController {
  private final Map<Integer, List<Person>> elevatorRequests = new HashMap<>();
  private final Elevator elevator;

  public ElevatorController(Elevator elevator) {
    this.elevator = elevator;
  }

  public void goToFloor(int floorNo) throws InterruptedException {
    if (floorNo < elevator.getBottomFloor() || floorNo > elevator.getTopFloor()) {
      System.out.println("Invalid floor request: " + floorNo);
      return;
    }

    boolean goingUp = floorNo > elevator.getCurrentFloor();
    System.out.println("Moving " + (goingUp ? "up" : "down") + " to floor " + floorNo + "...");

    while (elevator.getCurrentFloor() != floorNo) {

      if (goingUp) {
        elevator.moveUp();
      } else {
        elevator.moveDown();
      }

      if (doesCurrentFloorHaveRequests()) {
        elevator.removePassengers(elevator.getCurrentFloor());
        loadPassengersAtCurrentFloor();
      }
    }

    System.out.println("Arrived at floor " + elevator.getCurrentFloor());
  }

  public void addElevatorRequest(Person person) {
    int startFloor = person.getStartFloor();

    elevatorRequests
      .computeIfAbsent(startFloor, f -> new ArrayList<>())
      .add(person);

    System.out.println("New request at floor " + startFloor + " for target " + person.getTargetFloor());
  }

  public void pickAndGoToFloor() throws InterruptedException {
    // Combine all requests — waiting + passenger destinations
    Set<Integer> allRequests = new HashSet<>(elevatorRequests.keySet());
    allRequests.addAll(elevator.getAllFloorRequests()); // from passengers inside

    if (allRequests.isEmpty()) {
      System.out.println("No pending requests. Elevator idle at floor " + elevator.getCurrentFloor());
      Thread.sleep(500);
      return;
    }

    int current = elevator.getCurrentFloor();
    int targetFloor;

    if (elevator.getDirection() > 0) {
      // Find the furthest floor above current
      Optional<Integer> upTarget = allRequests.stream()
        .filter(f -> f > current)
        .max(Integer::compareTo);

      if (upTarget.isPresent()) {
        targetFloor = upTarget.get();
      } else {
        // No requests above → reverse direction
        elevator.setDirectionToDown();
        targetFloor = allRequests.stream().min(Integer::compareTo).orElse(current);
      }
    } else {
      // Find the furthest floor below current
      Optional<Integer> downTarget = allRequests.stream()
        .filter(f -> f < current)
        .min(Integer::compareTo);

      if (downTarget.isPresent()) {
        targetFloor = downTarget.get();
      } else {
        // No requests below → reverse direction
        elevator.setDirectionToUp();
        targetFloor = allRequests.stream().max(Integer::compareTo).orElse(current);
      }
    }

    System.out.println("Next destination chosen (direction-based): " + targetFloor);
    goToFloor(targetFloor);
  }


  private int loadPassengersAtCurrentFloor() throws InterruptedException {
    List<Person> people = elevatorRequests.get(elevator.getCurrentFloor());
    if (!elevator.anyFloorHaveRequests() && (people == null || people.isEmpty())) return 0;

    int count = elevator.addPassengers(people);
    elevatorRequests.remove(elevator.getCurrentFloor());
    return count;
  }

  private boolean doesCurrentFloorHaveRequests() {
    return elevatorRequests.containsKey(elevator.getCurrentFloor()) || elevator.doesCurrentFloorHaveRequests();
  }
}
