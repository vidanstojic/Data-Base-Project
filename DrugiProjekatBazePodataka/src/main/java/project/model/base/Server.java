package project.model.base;

import project.model.Planeta;
import project.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Server {
    public static final Server SERVER = new Server();

    private final List<Planeta> people = new ArrayList<>();

    private Server() {
        this.setPeople(JDBCUtils.dodajNastanjivog());
    }

    public List<Planeta> getPeople() {
        return people;
    }

    public void setPeople(Collection<Planeta> people) {
        this.people.clear();
        this.people.addAll(people);
    }
}
