package com.example.listycity;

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
}
