package RestaurantsPackage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        HashSet<Restaurant> restaurants = new HashSet<>();

        restaurants.add(new Restaurant("RandomRestaurantONe", 8));
        restaurants.add(new Restaurant("A", 8));
        restaurants.add(new Restaurant("RandomRestaurantONe", 8));
        restaurants.add(new Restaurant("RandomRestaurantONe", 6));
        restaurants.add(new Restaurant("I like Spain Tasca", 9));

        System.out.println(restaurants);
        System.out.println("Total restaurants: " + restaurants.size());

        List<Restaurant> list = new ArrayList<>(restaurants);
        Collections.sort(list);
        System.out.println(list);


    }
}