public class ElevatorBuilder {
  private int topFloor = 10;
  private int bottomFloor = -10;
  private int weightCapacity = 1500;
  private int peopleCapacity = 8;
  private Integer floorTraversalDelay = 5000;
  private Integer passengerInteractionDelay = 5000;

  private ElevatorBuilder() {}

  public static ElevatorBuilder builder(){
    return new ElevatorBuilder();
  }

  public ElevatorBuilder topfloor(int floor) {
    topFloor = floor;return this;}
  public ElevatorBuilder bottomfloor(int floor) {
    bottomFloor = floor;return this;}
  public ElevatorBuilder weightCapacity(int capacity) {
    weightCapacity = capacity;return this;}
  public ElevatorBuilder peopleCapacity(int capacity) {
    peopleCapacity = capacity;return this;}
  public ElevatorBuilder floorTraversalDelay(Integer delay) {
    floorTraversalDelay = delay;return this;}
  public ElevatorBuilder passengerInteractionDelay(Integer delay) {
    passengerInteractionDelay = delay;return this;}

  public Elevator build() {
    return new Elevator(floorTraversalDelay, peopleCapacity, weightCapacity, bottomFloor, topFloor, passengerInteractionDelay);
  }

}
