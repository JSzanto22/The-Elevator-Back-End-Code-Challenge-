import java.util.List;
import java.util.Arrays;

public class Person {

  private static List<String> NAMES = Arrays.asList(
    "Oliver R.", "Ava M.", "Liam T.", "Sophia L.", "Ethan B.", "Mia C.", "Noah D.", "Isabella G.",
    "Lucas P.", "Amelia S.", "Elijah K.", "Harper N.", "James W.", "Evelyn F.", "Benjamin J.",
    "Luna H.", "Henry V.", "Charlotte E.", "Alexander Q.", "Grace A.", "Daniel Z.", "Ella Y.",
    "Sebastian O.", "Aria U.", "Jack I.", "Scarlett X.", "Owen J.", "Victoria D.", "Levi M.",
    "Chloe L.", "Samuel P.", "Hazel B.", "Wyatt T.", "Lily R.", "David S.", "Zoe C.",
    "Julian K.", "Nora F.", "Matthew N.", "Penelope W.", "Caleb G.", "Layla H."
  );

  private final String name;
  private final int startFloor;
  private final int targetFloor;
  private final int weight;

  public static Person generateRandomPerson(Elevator elevator) {
    String name = NAMES.get((int) (Math.random() * NAMES.size()));
    int topFloor = elevator.getTopFloor();
    int bottomFloor = elevator.getBottomFloor();
    int startFloor = (int) (Math.random() * ((topFloor - bottomFloor) + 1)) + bottomFloor;
    int targetFloor = (int) (Math.random() * ((topFloor - bottomFloor) + 1)) + bottomFloor;
    int weight = ((int) (Math.random() * 200) + 50);
    while (targetFloor == startFloor) {targetFloor = (int) (Math.random() * ((topFloor - bottomFloor) + 1)) + bottomFloor;}
    return new Person(name, startFloor, targetFloor, weight);
  }

  private Person(String name, int startFloor, int targetFloor, int weight){
    this.name = name;
    this.startFloor = startFloor;
    this.targetFloor = targetFloor;
    this.weight = weight;
  }

  public String getName(){
  return name;
  }

  public int getStartFloor(){
  return startFloor;
  }

  public int getTargetFloor(){
  return targetFloor;
  }

  public int getWeight(){
  return weight;
  }


@Override
  public String toString() {
    return name;
}


}
