import java.util.*;

/**
 * Core Integration: Console menu to demonstrate all five milestones.
 * Notes for marking:
 *  - Handles invalid inputs defensively.
 *  - Prints outputs that you can screenshot for the report.
 *  - All complexity notes are included in class comments.
 */
public class ZooKeeperPathfinder {

    // Milestone 1 data
    static ArrayList<Zone> zooZones = new ArrayList<>();

    // Milestone 2 data (Queue)
    static Queue<Visitor> pandaQueue = new LinkedList<>();

    // Milestone 3 data (Stack)
    static Stack<Task> taskStack = new Stack<>();

    // Milestone 4 data (BST)
    static AnimalBST animalBST = new AnimalBST();

    // Milestone 5 data (Graph)
    static ZooGraph graph = new ZooGraph();

    public static void main(String[] args) {
        seedData();
        Scanner sc = new Scanner(System.in);

        int choice = -1;
        while (choice != 0) {
            printMenu();
            try {
                System.out.print("Enter choice: ");
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> runLayoutDemo(sc);
                case 2 -> runQueueDemo(sc);
                case 3 -> runStackDemo(sc);
                case 4 -> runTreeDemo();
                case 5 -> runGraphDemo(sc);
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Unknown choice. Try again.");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n--- ZooKeeper’s Pathfinder ---");
        System.out.println("1) Zoo Layout (Arrays & ArrayLists)");
        System.out.println("2) Visitor Queue (Queue)");
        System.out.println("3) Keeper Task List (Stack)");
        System.out.println("4) Animal Family Tree (BST)");
        System.out.println("5) Friendship Web (Graph + BFS)");
        System.out.println("0) Exit");
    }

    // ---------------- Milestone 1 ----------------

    static void seedData() {
        // Zones & Enclosures
        Zone africa = new Zone("African Savannah", 1);
        africa.addEnclosure(new Enclosure("Lion Den", "Lions", 5));
        africa.addEnclosure(new Enclosure("Elephant Yard", "Elephants", 3));

        Zone asia = new Zone("Asian Realm", 2);
        asia.addEnclosure(new Enclosure("Panda House", "Pandas", 8));
        asia.addEnclosure(new Enclosure("Tiger Terrace", "Tigers", 4));

        Zone oceans = new Zone("Ocean World", 3);
        oceans.addEnclosure(new Enclosure("Penguin Bay", "Penguins", 20));
        oceans.addEnclosure(new Enclosure("Seal Cove", "Seals", 10));

        zooZones.add(africa);
        zooZones.add(asia);
        zooZones.add(oceans);

        // Queue seeds
        pandaQueue.add(new Visitor("Maryam", 101));
        pandaQueue.add(new Visitor("Omar", 102));

        // Stack seeds
        taskStack.push(new Task("Feed lions", true));
        taskStack.push(new Task("Refill penguin pool", false));

        // BST seeds (birth years)
        animalBST.insert("Grandma Turtle", 1980);
        animalBST.insert("Old Elephant", 1975);
        animalBST.insert("Young Panda", 2018);
        animalBST.insert("Middle Tiger", 2009);

        // Graph seeds
        graph.addEnclosure("Zoo Entrance");
        graph.addEnclosure("Lion Den");
        graph.addEnclosure("Elephant Yard");
        graph.addEnclosure("Panda House");
        graph.addEnclosure("Tiger Terrace");
        graph.addEnclosure("Penguin Bay");
        graph.addEnclosure("Seal Cove");

        // Paths (undirected)
        graph.addPath("Zoo Entrance", "Lion Den");
        graph.addPath("Lion Den", "Elephant Yard");
        graph.addPath("Zoo Entrance", "Panda House");
        graph.addPath("Panda House", "Tiger Terrace");
        graph.addPath("Lion Den", "Tiger Terrace");
        graph.addPath("Tiger Terrace", "Penguin Bay");
        graph.addPath("Penguin Bay", "Seal Cove");
    }

    static void runLayoutDemo(Scanner sc) {
        System.out.println("\n[Milestone 1] Zones and Enclosures:");
        for (Zone z : zooZones) {
            System.out.println(" - " + z.zoneName + " (id=" + z.zoneId + "):");
            for (Enclosure e : z.enclosures) {
                System.out.println("    • " + e);
            }
        }

        System.out.print("Search enclosure by name (e.g., 'Panda House'): ");
        String name = sc.nextLine().trim();
        Enclosure found = findEnclosureAcrossZones(name);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Enclosure not found.");
        }
        System.out.println("Note: Linear search across ArrayLists is O(n).");
    }

    static Enclosure findEnclosureAcrossZones(String name) {
        // Linear scan across all zones/enclosures: O(n) overall
        for (Zone z : zooZones) {
            Enclosure e = z.findEnclosureByName(name);
            if (e != null) return e;
        }
        return null;
    }

    // ---------------- Milestone 2 ----------------

    static void runQueueDemo(Scanner sc) {
        System.out.println("\n[Milestone 2] Panda House Queue:");
        System.out.println("Current queue: " + pandaQueue);

        System.out.print("1) Join queue  2) Admit next visitor  3) Back\nChoice: ");
        String s = sc.nextLine().trim();
        switch (s) {
            case "1" -> {
                System.out.print("Visitor name: ");
                String name = sc.nextLine().trim();
                int id = (int)(Math.random() * 900 + 100);
                Visitor v = new Visitor(name, id);
                pandaQueue.add(v); // O(1)
                System.out.println(v + " joined the queue.");
            }
            case "2" -> {
                Visitor next = pandaQueue.poll(); // O(1)
                if (next == null) System.out.println("Queue is empty.");
                else System.out.println("Admitted: " + next);
            }
            default -> System.out.println("Back to main menu.");
        }
        System.out.println("Complexity: enqueue/dequeue via LinkedList are O(1).");
    }

    // ---------------- Milestone 3 ----------------

    static void runStackDemo(Scanner sc) {
        System.out.println("\n[Milestone 3] Keeper Task Stack:");
        System.out.println("Current stack (top last): " + taskStack);

        System.out.print("1) Add task  2) Complete next task  3) Back\nChoice: ");
        String s = sc.nextLine().trim();
        switch (s) {
            case "1" -> {
                System.out.print("Task description: ");
                String desc = sc.nextLine().trim();
                System.out.print("Is urgent? (y/n): ");
                boolean urgent = sc.nextLine().trim().equalsIgnoreCase("y");
                taskStack.push(new Task(desc, urgent)); // O(1)
                System.out.println("Task added.");
            }
            case "2" -> {
                if (taskStack.isEmpty()) System.out.println("No tasks to complete.");
                else System.out.println("Completed: " + taskStack.pop()); // O(1)
            }
            default -> System.out.println("Back to main menu.");
        }
        System.out.println("Complexity: push/pop are O(1).");
    }

    // ---------------- Milestone 4 ----------------

    static void runTreeDemo() {
        System.out.println("\n[Milestone 4] Animal Family Tree (BST):");
        AnimalNode oldest = animalBST.findOldestAnimal();
        if (oldest == null) System.out.println("Tree empty.");
        else System.out.println("Oldest animal: " + oldest.animalName + " (born " + oldest.birthYear + ")");
        System.out.println("Complexity: best O(log n) if balanced; worst O(n) if skewed.");
    }

    // ---------------- Milestone 5 ----------------

    static void runGraphDemo(Scanner sc) {
        System.out.println("\n[Milestone 5] Friendship Web (Graph + BFS)");
        System.out.println("Known nodes: " + graph.adjList.keySet());
        System.out.print("Target enclosure from 'Zoo Entrance': ");
        String target = sc.nextLine().trim();
        List<String> path = graph.bfsPath("Zoo Entrance", target);
        if (path.isEmpty()) System.out.println("No path found.");
        else System.out.println("Path: " + path);
        System.out.println("BFS time complexity: O(V + E).");
    }
}