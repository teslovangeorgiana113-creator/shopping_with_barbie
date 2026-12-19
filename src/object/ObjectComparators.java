package object;
import java.util.Comparator;

//Comparable => natural order; Comparator => order by certain criteria (by name, by rarity, by value)

public class ObjectComparators {

    public static Comparator<SuperObject> byName = Comparator.comparing(other->other.name);

    public static Comparator<SuperObject> byType = Comparator.comparing(other->other.type);

    public static Comparator<SuperObject> byValueDesc = (o1,o2) -> Integer.compare(o1.value, o2.value);
}
