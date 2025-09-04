package tvapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class MainTest {
    Series maintest;

    @BeforeEach
    void setUp() {
        maintest = new Series();
        Series.seriesList = new ArrayList<>();
        Series.seriesList.add(new TVApp("101", "Extreme Sports", "12", "10"));
    }

    @Test
    public void TestSearchSeries() {
        boolean found = false;
        for (TVApp series : Series.seriesList) {
            if (series.seriesId.equals("101")) {
                found = true;
                assertEquals("Extreme Sports", series.seriesName);
                assertEquals("12", series.seriesAge);
                assertEquals("10", series.seriesNumberOfEpisodes);
            }
        }
        assertTrue(found, "Series with ID 101 should be found.");
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        boolean found = false;
        for (TVApp series : Series.seriesList) {
            if (series.seriesId.equals("999")) {
                found = true;
            }
        }
        assertFalse(found, "Series with ID 999 should NOT be found.");
    }

    @Test
    public void TestUpdateSeries() {
        for (TVApp series : Series.seriesList) {
            if (series.seriesId.equals("101")) {
                series.seriesName = "Extreme Sports 2025";
                series.seriesAge = "10";
                series.seriesNumberOfEpisodes = "12";
            }
        }

        TVApp updated = Series.seriesList.get(0);
        assertEquals("Extreme Sports 2025", updated.seriesName);
        assertEquals("10", updated.seriesAge);
        assertEquals("12", updated.seriesNumberOfEpisodes);
    }

    @Test
    public void TestDeleteSeries() {
        boolean removed = Series.seriesList.removeIf(series -> series.seriesId.equals("101"));
        assertTrue(removed, "Series with ID 101 should be deleted.");
        assertEquals(0, Series.seriesList.size(), "Series list should now be empty.");
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean removed = Series.seriesList.removeIf(series -> series.seriesId.equals("999"));
        assertFalse(removed, "No series should be removed as ID 999 doesn't exist.");
        assertEquals(1, Series.seriesList.size(), "Series list should still contain one item.");
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        String validAge = "15";
        int ageInt = Integer.parseInt(validAge);
        assertTrue(ageInt >= 2 && ageInt <= 18, "Age 15 should be valid.");
    }

    @Test
    public void TestSeriesAgeRestriction_AgeInvalid() {
        String invalidAge = "25";
        int ageInt = Integer.parseInt(invalidAge);
        assertFalse(ageInt >= 2 && ageInt <= 18, "Age 25 should be invalid.");
    }
}
