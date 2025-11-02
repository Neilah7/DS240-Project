/**
 * Milestone 4: AnimalNode for a BST keyed by birthYear.
 * Older animals (smaller birthYear number) go to the left.
 */
class AnimalNode {
    String animalName;
    int birthYear;
    AnimalNode leftChild, rightChild;

    AnimalNode(String name, int year) {
        this.animalName = name;
        this.birthYear = year;
    }
}