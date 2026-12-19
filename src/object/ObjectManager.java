package object;

import main.GamePanel;

import java.awt.*;
import java.util.ArrayList;

public class ObjectManager {

    GamePanel gp;
    public final ArrayList<SuperObject> objects = new ArrayList<>();
    public final ArrayList<SuperObject> toRemove = new ArrayList<>();

    public ObjectManager(GamePanel gp) {
        this.gp = gp;
    }

    public void addObject(SuperObject obj) {
        objects.add(obj);
    }

    public void markForRemoval(SuperObject obj) {

        toRemove.add(obj);
    }

    public void applyRemovals(){
        objects.removeAll(toRemove);
        toRemove.clear();
    }

    public ArrayList<SuperObject> getObjects() {

        return objects;
    }

    public void reset() {
        this.objects.clear();
    }
}
