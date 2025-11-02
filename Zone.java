import java.util.ArrayList;

/**
 * Milestone 1: Zone class
 * A zone contains multiple enclosures (ArrayList<Enclosure>).
 * Searching by enclosure name across all zones in a simple linear scan is O(n).
 */
class Zone {
    String zoneName;
    int zoneId;
    ArrayList<Enclosure> enclosures = new ArrayList<>();

    Zone(String name, int id) {
        this.zoneName = name;
        this.zoneId = id;
    }

    void addEnclosure(Enclosure e) {
        enclosures.add(e);
    }

    Enclosure findEnclosureByName(String name) {
        // Linear scan in this zone: O(m), m = enclosures.size()
        for (Enclosure e : enclosures) {
            if (e.enclosureName.equalsIgnoreCase(name)) return e;
        }
        return null;
    }

    @Override
    public String toString() {
        return "Zone{" + zoneName + ", id=" + zoneId + ", enclosures=" + enclosures.size() + "}";
    }
}