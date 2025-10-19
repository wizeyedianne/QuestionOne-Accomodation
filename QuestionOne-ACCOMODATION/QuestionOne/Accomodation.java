import java.util.Scanner;

class GymArea extends Area {
    GymArea() { super("Gym Area"); }
    // extra Gym-specific features could be added here
}

class SwimmingArea extends Area {
    SwimmingArea() { super("Swimming Area"); }
    // extra Swimming-specific features could be added here
}

public class Accomodation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Area gym = new GymArea();
        Area pool = new SwimmingArea();
        Area active = gym; // default
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("Main Menu - Active area: " + active.getName());
            System.out.println("S - Select active area (G = Gym, P = Swimming)");
            System.out.println("W - Add occupants");
            System.out.println("X - Remove occupants");
            System.out.println("Y - Switch ON a light (1-3)");
            System.out.println("Z - Switch OFF a light (1-3)");
            System.out.println("R - Report status");
            System.out.println("Q - Quit");
            System.out.print("Enter option: ");

            String choice = sc.nextLine().trim().toUpperCase();
            if (choice.isEmpty()) { System.out.println("No input entered."); continue; }

            switch (choice.charAt(0)) {
                case 'S': // select area
                    while (true) {
                        System.out.print("Select area (G = Gym, P = Swimming): ");
                        String a = sc.nextLine().trim().toUpperCase();
                        if (a.equals("G")) { active = gym; break; }
                        if (a.equals("P")) { active = pool; break; }
                        System.out.println("Invalid selection. Enter G or P.");
                    }
                    break;

                case 'W': // add occupants
                    int add = readNonNegativeInt(sc, "Enter number of occupants to add: ");
                    if (add > 0) {
                        active.addOccupants(add);
                        System.out.println(add + " occupant(s) added to " + active.getName() + ".");
                    } else {
                        System.out.println("No occupants added.");
                    }
                    break;

                case 'X': // remove occupants
                    int rem = readNonNegativeInt(sc, "Enter number of occupants to remove: ");
                    if (rem > 0) {
                        int before = active.occupants;
                        active.removeOccupants(rem);
                        int removed = before - active.occupants;
                        System.out.println(removed + " occupant(s) removed from " + active.getName() + ".");
                        if (removed < rem) System.out.println("Cannot remove more occupants than present; stopped at zero.");
                    } else {
                        System.out.println("No occupants removed.");
                    }
                    break;

                case 'Y': // switch ON light
                    int lightOn = readLightNumber(sc, "Enter light number to switch ON (1-3): ");
                    active.switchOnLight(lightOn);
                    System.out.println("Light " + lightOn + " switched ON in " + active.getName() + ".");
                    break;

                case 'Z': // switch OFF light
                    int lightOff = readLightNumber(sc, "Enter light number to switch OFF (1-3): ");
                    active.switchOffLight(lightOff);
                    System.out.println("Light " + lightOff + " switched OFF in " + active.getName() + ".");
                    break;

                case 'R': // report
                    System.out.println(active.report());
                    break;

                case 'Q': // quit
                    running = false;
                    break;

                default:
                    System.out.println("Unknown option. Please choose S, W, X, Y, Z, R or Q.");
            }
        }

        sc.close();
        System.out.println("Program terminated. Goodbye.");
    }

    private static int readNonNegativeInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(line);
                if (n < 0) {
                    System.out.println("Please enter a non-negative integer.");
                    continue;
                }
                return n;
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    private static int readLightNumber(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(line);
                if (n >= 1 && n <= 3) return n;
                System.out.println("Light number must be 1, 2, or 3.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please enter 1, 2 or 3.");
            }
        }
    }
}
