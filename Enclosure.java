/**
 * Milestone 1: Enclosure class
 * Represents a single animal enclosure in the zoo.
 * Time complexity note:
 * - Accessing fields: O(1)
 */
class Enclosure {
    String enclosureName;
    String animalType;
    int capacity;

    Enclosure(String name, String type, int capacity) {
        this.enclosureName = name;
        this.animalType = type;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return enclosureName + " (" + animalType + ", cap=" + capacity + ")";
    }
}