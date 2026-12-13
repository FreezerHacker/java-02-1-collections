package RestaurantsPackage;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

        HashSet<Restaurant> restaurants = new HashSet<>();

        restaurants.add(new Restaurant("RandomRestaurantONe", 8));
        restaurants.add(new Restaurant("RandomRestaurantONe", 8));
        restaurants.add(new Restaurant("RandomRestaurantONe", 6));
        restaurants.add(new Restaurant("I like Spain Tasca", 9));

        System.out.println(restaurants);
        System.out.println("Total restaurants: " + restaurants.size());

    }
}