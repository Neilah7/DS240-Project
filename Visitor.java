/**
 * Milestone 2: Visitor class for the queue simulation.
 */
class Visitor {
    String visitorName;
    int ticketId;

    Visitor(String name, int id) {
        this.visitorName = name;
        this.ticketId = id;
    }

    @Override
    public String toString() {
        return visitorName + " [#" + ticketId + "]";
    }
}