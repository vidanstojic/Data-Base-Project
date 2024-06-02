package project.model.base;

import lombok.Getter;
import lombok.Setter;
import project.model.KupljeneKarte;
import project.model.KupljeniObjekti;
import project.model.Planeta;
import project.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Setter
@Getter
public class Server {
    public static final Server SERVER = new Server();

    private final List<Planeta> planets = new ArrayList<>();
    private final List<KupljeniObjekti> boughtObjects = new ArrayList<>();
    private final List<KupljeneKarte> boughtTickets = new ArrayList<>();
    private String tempUsername;


    private Server() {
        this.setPlanets(JDBCUtils.addPlanets());
        this.setBoughtObjects(JDBCUtils.addBoughtObjects(tempUsername));
        this.setBoughtTickets(JDBCUtils.addBoughtTickets(tempUsername));
    }


    public List<Planeta> getPlanets() {
        return planets;
    }
    public List<KupljeniObjekti> getBoughtObjects() {return boughtObjects;}
    public List<KupljeneKarte> getBoughtTickets() {return boughtTickets;}



    public void setPlanets(Collection<Planeta> planets) {
        this.planets.clear();
        this.planets.addAll(planets);
    }

    public void setBoughtObjects(Collection<KupljeniObjekti> boughtObjects) {
        this.boughtObjects.clear();
        this.boughtObjects.addAll(boughtObjects);
    }
    public void setBoughtTickets(Collection<KupljeneKarte> boughtTickets) {
        this.boughtTickets.clear();
        this.boughtTickets.addAll(boughtTickets);
    }


}
