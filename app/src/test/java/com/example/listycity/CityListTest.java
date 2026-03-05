package com.example.listycity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testHasCityTrue() {
        CityList cityList = mockCityList();
        assertTrue(cityList.hasCity(mockCity()));
    }

    @Test
    void testHasCityFalse() {
        CityList cityList = mockCityList();
        City other = new City("Calgary", "Alberta");
        assertFalse(cityList.hasCity(other));
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());

        cityList.add(new City("Calgary", "Alberta"));
        assertEquals(2, cityList.countCities());
    }

    @Test
    void testDeleteRemovesCity() {
        CityList cityList = mockCityList();

        cityList.delete(mockCity());

        assertEquals(0, cityList.countCities());
        assertFalse(cityList.hasCity(mockCity()));
    }

    @Test
    void testDeleteThrowsException() {
        CityList cityList = mockCityList();
        City notInList = new City("Toronto", "Ontario");

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(notInList);
        });
    }
}