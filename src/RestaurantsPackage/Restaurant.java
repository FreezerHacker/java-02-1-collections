package RestaurantsPackage;

import java.util.Objects;

public class Restaurant implements Comparable<Restaurant> {

    private String name;
    private Integer points;


    public Restaurant(String name, Integer points) {

        this.name = name;
        this.points = points;




    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Restaurant that = (Restaurant) o;
        return Objects.equals(name, that.name) && Objects.equals(points, that.points);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, points);
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "name='" + name + '\'' +
                ", points=" + points +
                '}';
    }



    @Override
    public int compareTo(Restaurant other) {
        int result = this.name.compareTo(other.name);
        if (result != 0) {

            return result;
        }

        else {

            return Integer.compare(other.points, this.points);
        }



    }
}
