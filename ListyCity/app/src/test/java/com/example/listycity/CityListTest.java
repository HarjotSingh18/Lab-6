package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class tests the CityList class
 */
public class CityListTest {

    /**
     * Creates a mock CityList with one city
     * @return
     *      The mock CityList
     */
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    /**
     * Creates a mock City Object
     * @return
     *      a sample City
     */
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    /**
     * Tests if a a given city is present in the list
     */
    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        assertTrue(cityList.hasCity(new City("Edmonton", "Alberta")));
        assertFalse(cityList.hasCity(new City("Calgary", "Alberta")));
    }

    /**
     * Test whether a city is successfully removed from a list
     */
    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City extra = new City("Regina", "Saskatchewan");
        cityList.add(extra);
        assertTrue(cityList.hasCity(extra));
        cityList.delete(extra);
        assertFalse(cityList.hasCity(extra));
    }

    /**
     * Test whether an exception is thrown when deleting a city that is not in the list
     */
    @Test
    void testDeleteExceptionWhenMissing() {
        CityList cityList = mockCityList();
        City notThere = new City("Yellowknife", "Northwest Territories");
        assertThrows(IllegalArgumentException.class, () -> cityList.delete(notThere));
    }

    /**
     * Test whether the correct number of cities is returned
     */
    @Test
    void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());
        cityList.add(new City("Charlottetown", "Prince Edward Island"));
        assertEquals(2, cityList.countCities());

    }

}
