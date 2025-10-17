package com.example.listycity;

import androidx.annotation.OpenForTesting;

import java.util.Objects;


/**
 * This is a class that defines a City
 */
public class City implements Comparable{

    private String city;
    private String province;


    /**
     * Creates a city with a name and a province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city
     * @return
     *      The name of the city
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province
     * @return
     *      The name of the province
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compare alphabetically by city name
     * @param o
     * @return
     *      A negative integer, zero, or a positive integer as this object is less than,
     *      equal to, or greater than the specified object.
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Two cities are equal if both name and province are the same
     * @param o
     * @return
     *      True if the cities are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        City other = (City) o;

        return Objects.equals(this.city, other.city) && Objects.equals(this.province, other.province);

    }

    /**
     * Returns the hash code of the city
     * @return
     *      The hash code of the city
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }



}



