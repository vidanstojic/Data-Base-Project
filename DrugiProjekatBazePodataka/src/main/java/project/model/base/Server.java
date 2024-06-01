package project.model.base;

import lombok.Getter;
import lombok.Setter;
import project.model.Planeta;
import project.model.Putovanje;
import project.model.StambeniObjekat;
import project.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Setter
@Getter
public class Server {
    public static final Server SERVER = new Server();

    private final List<Planeta> planets = new ArrayList<>();
    private final List<StambeniObjekat> objects = new ArrayList<>();
    private final List<Putovanje> travels = new ArrayList<>();
    private String tempUsername;


    private Server() {
        this.setPlanets(JDBCUtils.dodajNastanjivog());
    }
    public void objectsAndTravels(String imePlanete){
        this.setObjects(JDBCUtils.addObjects(imePlanete));
        this.setTravels(JDBCUtils.addTravel(imePlanete));
    }

    public List<Planeta> getPlanets() {
        return planets;
    }
    public List<StambeniObjekat> getObjects() {return objects;}

    public List<Putovanje> getTravels() {
        return travels;
    }

    public void setPlanets(Collection<Planeta> planets) {
        this.planets.clear();
        this.planets.addAll(planets);
    }

    public  void setObjects(Collection<StambeniObjekat> objects) {
        this.objects.clear();
        this.objects.addAll(objects);
    }

    public void setTravels(Collection<Putovanje> travels) {
        this.travels.clear();
        this.travels.addAll(travels);
    }
}
