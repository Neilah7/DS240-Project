/**
 * Milestone 3: Task class for the stack (LIFO) task list.
 */
class Task {
    String taskDescription;
    boolean isUrgent;

    Task(String desc, boolean urgent) {
        this.taskDescription = desc;
        this.isUrgent = urgent;
    }

    @Override
    public String toString() {
        return (isUrgent ? "[URGENT] " : "") + taskDescription;
    }
}