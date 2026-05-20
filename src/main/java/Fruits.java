import java.util.HashSet;

public class Fruits {
    static void main(String[] args) {
        HashSet<String> fruits = new HashSet<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("orange");
        fruits.add("blueberry");
        System.out.println(fruits);

        fruits.add("apple");
        fruits.add("raspberry");
        System.out.println(fruits);
        fruits.add("apple");
        System.out.println(fruits);
    }
}
