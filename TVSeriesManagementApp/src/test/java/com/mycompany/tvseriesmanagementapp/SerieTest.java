package com.mycompany.tvseriesmanagementapp;

/**
 *
 * @author muano
 */
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SerieTest {

    private Serie serie;

    @BeforeEach
    void setUp() {
        serie = new Serie();
        // Seed with some series
        serie.getSeriesCollection().add(new SeriesModel("101", "Extreme Sports", "12", "10"));
        serie.getSeriesCollection().add(new SeriesModel("102", "Bargain Hunters", "10", "10"));
        serie.getSeriesCollection().add(new SeriesModel("103", "Home Cooking", "10", "20"));
    }

    //Test Search Series
    @Test
    void TestSearchSeries() {
        SeriesModel found = serie.SearchSeries("101");
        assertNotNull(found);
        assertEquals("Extreme Sports", found.SeriesName);
        assertEquals("12", found.SeriesAge);
        assertEquals("10", found.SeriesNumberOfEpisode);
    }

    @Test
    void TestSearchSeries_SeriesNotFound() {
        SeriesModel found = serie.SearchSeries("999");
        assertNull(found);
    }

    //Test Update series
    @Test
    void TestUpdateSeries() {
        boolean updated = serie.UpdateSeries("102", "Bargain Hunters 2", "9", "12");
        assertTrue(updated);
        SeriesModel found = serie.SearchSeries("102");
        assertEquals("Bargain Hunters 2", found.SeriesName);
        assertEquals("9", found.SeriesAge);
        assertEquals("12", found.SeriesNumberOfEpisode);
    }

    //Test Delete Series
    @Test
    void TestDeleteSeries() {
        boolean deleted = serie.DeleteSeries("103");
        assertTrue(deleted);
        assertNull(serie.SearchSeries("103"));
    }

    //Test delete series not found
    @Test
    void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = serie.DeleteSeries("555");
        assertFalse(deleted);
    }

    //Test Age valid
    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(serie.isValidAge("2"));
        assertTrue(serie.isValidAge("18"));
        assertTrue(serie.isValidAge("12"));
    }

    //Test Age invalid
    @Test
    void TestSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse(serie.isValidAge("1"));
        assertFalse(serie.isValidAge("19"));
        assertFalse(serie.isValidAge("Ten"));
        assertFalse(serie.isValidAge(""));
    }
}
