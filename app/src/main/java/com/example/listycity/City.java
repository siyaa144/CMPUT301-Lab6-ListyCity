package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {
    private String city;
    private String province;

    /**
     * This constructs a City object.
     * @param city The city name.
     * @param province The province name.
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name.
     * @return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Gets the province name.
     * @return province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compare cities alphabetically by name.
     * @param o The other City object.
     * @return negative if this < other, 0 if equal, positive if this > other.
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Two cities are equal when they have the same name and province.
     * Without this, List.contains() compares object identity, so a new
     * City("Edmonton", "Alberta") would never match one already in the list.
     * @param o The object to compare with.
     * @return true if o is a City with the same name and province.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return city.equals(other.city) && province.equals(other.province);
    }

    /**
     * Hash code consistent with equals().
     * @return hash of the name and province.
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
