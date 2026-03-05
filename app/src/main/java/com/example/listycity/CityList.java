package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class manages a list of cities.
 */
public class CityList {

    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list if it does not already exist.
     */
    public void add(City city) {

        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }

        cities.add(city);
    }

    /**
     * Returns the list of cities sorted alphabetically.
     */
    public List<City> getCities() {

        List<City> sortedCities = cities;

        Collections.sort(sortedCities);

        return sortedCities;
    }

    /**
     * Returns the number of cities currently in the list.
     * @return number of cities
     */
    public int countCities() {
        return cities.size();
    }

    /**
     * Checks whether a city exists in the list.
     * @param city city to search for
     * @return true if the city exists in the list
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a city from the list.
     * If the city does not exist an exception is thrown.
     * @param city city to remove
     */
    public void delete(City city) {

        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }

        cities.remove(city);
    }

}