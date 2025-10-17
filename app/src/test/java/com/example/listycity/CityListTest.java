package com.example.listycity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");

    }


    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }
}

@Test
void testHasCity() {
    CityList cityList = mockCityList();
    City city = new City("Edmonton", "Alberta");
    assertTrue(cityList.hasCity(city));

    City notAdded = new City("Calgary", "Alberta");
    assertFalse(cityList.hasCity(notAdded));
}

@Test
void testDelete() {
    CityList cityList = mockCityList();
    City city = new City("Edmonton", "Alberta");
    assertTrue(cityList.hasCity(city));

    cityList.delete(city);
    assertFalse(cityList.hasCity(city));
}

@Test
void testDeleteException() {
    CityList cityList = mockCityList();
    City city = new City("Calgary", "Alberta");
    assertThrows(IllegalArgumentException.class, () -> {
        cityList.delete(city);
    });
}

@Test
void testCountCities() {
    CityList cityList = mockCityList();
    assertEquals(1, cityList.countCities());

    City city = new City("Regina", "Saskatchewan");
    cityList.add(city);
    assertEquals(2, cityList.countCities());
}
