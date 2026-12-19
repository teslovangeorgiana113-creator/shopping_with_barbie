package object;
import object.SuperObject;

import java.util.List;

public class ObjectUtils {

    public static <T extends SuperObject>
    void showObjectsOfType(Class<T> type, List<SuperObject> objects){
        for(SuperObject obj : objects){
            if(type.isInstance(obj)){
              System.out.println(obj);
            }
        }
    }

    //count by category
    public static int countByCategory(String type, List<SuperObject> objects){
        int counter = 0;
        for(SuperObject obj : objects){
            if(type.equals(obj.type)){
                counter++;
            }
        }
        return counter;
    }
}
