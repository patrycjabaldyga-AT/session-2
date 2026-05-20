import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;

public class Main {
    public static void main(String[] args) {
        InventoryItem[] items = new InventoryItem[3];
        items[0] = new InventoryItem();
        items[1] = new InventoryItem();
        items[2] = new InventoryItem();
        items[0].name = "Laptop";
        items[0].quantity = 10;
        items[1].name = "Smartphone";
        items[1].quantity = 15;
        items[2].name = "Tablet";
        items[2].quantity = 20;

        int[][] theMatrix = {{2,3,4}, {3,4,5}};
        System.out.println(theMatrix[1][2]);


}
}
