package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Institute {

    private final String name;
    private final String address;
    private final List<ResearchAssociate> staff = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<ResearchAssociate> getStaff() {
        return Collections.unmodifiableList(staff);
    }

    void addStaff(ResearchAssociate associate) {
        if (!staff.contains(associate)) {
            staff.add(associate);
        }
    }

    @Override
    public String toString() {
        return String.format("%s (адрес: %s)", name, address);
    }
}
