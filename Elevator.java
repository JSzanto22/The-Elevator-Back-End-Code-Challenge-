import java.util.*;

public class Elevator {
  private final int TOP_FLOOR;
  private final int BOTTOM_FLOOR;
  private final int WEIGHT_CAPACITY;
  private final int PEOPLE_CAPACITY;
  private Integer floorTraversalDelay;
  private Integer passengerInteractionDelay;
  private Integer direction = 0;
  private Integer currentPassengerWeight = 0;
  private Integer currentPassengerCount = 0;
  private Integer currentFloor = 0;
  private Map<Integer, List<Person>> passengers = new HashMap<>();

  public Elevator(Integer floorTraversalDelay, int PEOPLE_CAPACITY, int WEIGHT_CAPACITY, int BOTTOM_FLOOR, int TOP_FLOOR, Integer passengerInteractionDelay) {
    this.floorTraversalDelay = floorTraversalDelay;
    this.PEOPLE_CAPACITY = PEOPLE_CAPACITY;
    this.WEIGHT_CAPACITY = WEIGHT_CAPACITY;
    if(BOTTOM_FLOOR >= 100 || BOTTOM_FLOOR < -100) {
      this.BOTTOM_FLOOR = -100;
    }
    else{this.BOTTOM_FLOOR = BOTTOM_FLOOR;}
    if(TOP_FLOOR <= -100 || TOP_FLOOR > 100) {
      this.TOP_FLOOR = 100;
    } else {this.TOP_FLOOR = TOP_FLOOR;}
    this.passengerInteractionDelay = passengerInteractionDelay;
  }

  public Elevator(int topFloor, int bottomFloor, int weightCapacity, int peopleCapacity) {
    this.TOP_FLOOR = topFloor;
    this.BOTTOM_FLOOR = bottomFloor;
    this.WEIGHT_CAPACITY = weightCapacity;
    this.PEOPLE_CAPACITY = peopleCapacity;
  }

  /*
  Iterates up or down (1 time)
  if it is ever the case that the elevator has reach the TOP/BOTTOM floor direction will be swapped
   */

  public void moveUp() throws InterruptedException {
    if (currentFloor < TOP_FLOOR) {
      System.out.println("Moving up from floor " + currentFloor + "...");
      Thread.sleep(floorTraversalDelay); // delay to simulate travel
      currentFloor++;
      System.out.println("Arrived at floor " + currentFloor);
    }

    // Flip direction only if we actually hit the top
    if (currentFloor >= TOP_FLOOR) {
      direction = -1; // start moving down next
      System.out.println("Reached top floor. Changing direction to DOWN.");
    }
  }

  public void moveDown() throws InterruptedException {
    if (currentFloor > BOTTOM_FLOOR) {
      System.out.println("Moving down from floor " + currentFloor + "...");
      Thread.sleep(floorTraversalDelay);
      currentFloor--;
      System.out.println("Arrived at floor " + currentFloor);
    }

    // Flip direction only if we actually hit the bottom
    if (currentFloor <= BOTTOM_FLOOR) {
      direction = 1; // start moving up next
      System.out.println("Reached bottom floor. Changing direction to UP.");
    }
  }


  public int getCurrentPassengerCount(){
    return currentPassengerCount;
  }

  public int getCurrentFloor(){return currentFloor;}

  public void setDirectionToIdle(){
    direction = 0;
  }

  public void setDirectionToDown(){
    direction = -1;
  }

  public void setDirectionToUp(){
    direction = 1;
  }

  public int getDirection(){return direction;}

  public int getTraversalDelay(){return floorTraversalDelay;}

  public int getWeightCapacity(){
    return WEIGHT_CAPACITY;
  }

  public int getBottomFloor(){
    return BOTTOM_FLOOR;
  }

  public int getTopFloor(){
    return TOP_FLOOR;
  }

  public int getPeopleCapacity(){
    return PEOPLE_CAPACITY;
  }

  public int getCurrentPassengerWeight(){
    return currentPassengerWeight;
  }

  public int removePassengers(Integer floor) throws InterruptedException {
    int count = 0;

    if (!passengers.containsKey(floor) || passengers.get(floor).isEmpty()) return count;

    List<Person> people = passengers.get(floor);
    System.out.println("Passengers leaving...");

    for (Person person : people) {
      Thread.sleep(passengerInteractionDelay);
      currentPassengerWeight -= person.getWeight();
      count++;
      currentPassengerCount--;
      System.out.println("Removed " + person.getName() +
        " | Weight now: " + currentPassengerWeight +
        " | Count now: " + currentPassengerCount);
    }

    passengers.remove(floor);
    System.out.println("These passengers have left the elevator: " + people);
    return count;
  }


  public int addPassengers(List<Person> people) throws InterruptedException {
    int count = 0;
    if (people == null || people.isEmpty()) return count;

    System.out.println("Passengers entering...");

    for (Person person : people) {
      // stop if either capacity would be exceeded
      if (currentPassengerWeight + person.getWeight() > WEIGHT_CAPACITY ||
        currentPassengerCount + 1 > PEOPLE_CAPACITY) {
        System.out.println("A passenger is forced to take the stairs: " + person.getName());
        continue;
      }

      Thread.sleep(passengerInteractionDelay);
      count++;
      currentPassengerCount++;
      currentPassengerWeight += person.getWeight();

      // assign passenger by their target floor
      passengers.computeIfAbsent(person.getTargetFloor(), f -> new ArrayList<>()).add(person);
    }

    System.out.println("Passengers added: " + people);
    return count;
  }

//
//  public int addPassenger(Person person) throws InterruptedException{
//    Thread.sleep(passengerInteractionDelay);
//    List<Person> people = passengers.get(currentFloor);
//    if(currentPassengerWeight + person.getWeight() > WEIGHT_CAPACITY && currentPassengerCount + 1 < PEOPLE_CAPACITY) {
//      passengers.put(currentFloor, people);
//      return 1;
//    }
//    return 0;
//  }

  public boolean doesCurrentFloorHaveRequests() {
    return (passengers.containsKey(getCurrentFloor()) && !passengers.get(getCurrentFloor()).isEmpty());
  }

  public Set<Integer> getAllFloorRequests() {
    return passengers.keySet();
  }

  public boolean anyFloorHaveRequests() {
    return !passengers.isEmpty();
  }

  public int getHighestFloor() {
    if(passengers == null) return Integer.MIN_VALUE;

    int maxFloor = Integer.MIN_VALUE;
    Set<Integer> floors = passengers.keySet();
    for(Integer floor : floors) {
      maxFloor = Math.max(maxFloor, floor);
    }
    return maxFloor;
  }

  public int getLowestFloor() {
    if(passengers == null) return Integer.MAX_VALUE;

    int minFloor = Integer.MAX_VALUE;
    Set<Integer> floors = passengers.keySet();
    for(Integer floor : floors) {
      minFloor = Math.min(minFloor, floor);
    }
    return minFloor;
  }


  @Override
  public String toString() {
    String direction;
    String state = String.format("Elevator{CurrentPassengerWeight: %d, CurrentPassengerCount: %d, CurrentFloor %d, Direction: %d}", currentPassengerWeight, currentPassengerCount, getCurrentFloor(), getDirection());
    return state;
  }

}
