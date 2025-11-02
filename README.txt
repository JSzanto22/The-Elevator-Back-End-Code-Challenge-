OVERVIEW:
This project simulates the behavior of a single elevator in a building that serves multiple floors.
The simulation models passengers, floor requests, movement logic, and elevator constraints such as weight and capacity limits.

The system runs continuously, generating random passengers and processing requests until the user quits manually.

Core Components:
Main- Entry point. Initializes the elevator and controller, starts the simulation loop.
ElevatorController- Manages elevator requests, picks next destination, handles logic for moving between floors.
Elevator- Represents the elevator state — current floor, direction, passengers, capacity, and weight. Elevator also
holds the low level operations (move-up, move-down)
Person- Represents an individual passenger with name, start floor, target floor, and weight.

Assumptions Made:
Building/Floors
- Floors range form -100 to 100 (This was chosen arbitrarily for simulation flexibility)
- The elevator may receive requests for any valid floor in this range to any other floor except the starting floor.

Passengers:
Each Person object has:
  > A random startFloor and targetFloor (not equal to each other).
  > A random weight.
Passengers can be generated randomly (currently 75% chance per loop, with 1–6 people).
Once a passenger boards, their destination floor is recorded in the elevator’s passenger map (passengers).

Elevator:
Has a maximum weight (WEIGHT_CAPACITY) and maximum people (PEOPLE_CAPACITY).
Cannot exceed either constraint when loading new passengers.

The elevator tracks the...
currentFloor
currentPassengerWeight
currentPassengerCount
A map of passengers grouped by target floor.

Each passenger loading/unloading includes a delay (passengerInteractionDelay) to simulate real-time actions.

Requests:
- Two sets of requests are considered
  1) External requests (ElevatorRequests) - people waiting on floors.
  2) Internal requests (Passengers) - passengers inside who want to get off.
 The controller will always look at both when deciding movement

 Movement Logic:
  - If there are no active requests (Internal or External), the elevator idle.
      Otherwise
        > The elevator picks the furthest floor in its current direction (up or down) to serve next.
        > Moves one floor at a time, printing its state as it travels.
        > Loads/unloads passengers when reaching the relevant floor.

  User Interaction:
    - The simulation runs indefinitely, but the user can quit by pressing CTRL + C or by just ending the program if an IDE
    is being used.
    - Console Prompts indicate ongoing actions (moving, loading, unloading, waiting).



