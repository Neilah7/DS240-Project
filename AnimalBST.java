/**
 * Milestone 4: Binary Search Tree for animals (key = birthYear).
 * findOldestAnimal(): walk to the leftmost node.
 * Complexity:
 *  - Best (balanced): O(log n)
 *  - Worst (skewed):  O(n)
 */
class AnimalBST {
    AnimalNode root;

    void insert(String name, int year) {
        root = insertRec(root, name, year);
    }

    private AnimalNode insertRec(AnimalNode root, String name, int year) {
        if (root == null) return new AnimalNode(name, year);
        if (year < root.birthYear) root.leftChild = insertRec(root.leftChild, name, year);
        else root.rightChild = insertRec(root.rightChild, name, year);
        return root;
    }

    AnimalNode findOldestAnimal() {
        if (root == null) return null;
        AnimalNode current = root;
        while (current.leftChild != null) {
            current = current.leftChild;
        }
        return current;
    }
}