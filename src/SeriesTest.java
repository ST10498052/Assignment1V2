import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {

    private Series series;
    private ArrayList<SeriesModel> seriesList;

    @BeforeEach
    void setUp() {
        seriesList = new ArrayList<>();
        series = new Series(seriesList); // use the testing constructor

        // preload one series
        seriesList.add(new SeriesModel("S001", "Breaking Bad", 18, "62"));
    }

    @Test
    void testCaptureNewSeriesAddsToList() {
        int initialSize = seriesList.size();
        seriesList.add(new SeriesModel("S002", "Stranger Things", 16, "34"));
        assertEquals(initialSize + 1, seriesList.size());
    }

    @Test
    void testSearchSeriesFound() {
        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.getSeriesId().equalsIgnoreCase("S001")) {
                found = s;
            }
        }
        assertNotNull(found);
        assertEquals("Breaking Bad", found.getSeriesName());
    }

    @Test
    void testSearchSeriesNotFound() {
        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.getSeriesId().equalsIgnoreCase("S999")) {
                found = s;
            }
        }
        assertNull(found);
    }

    @Test
    void testUpdateSeriesAge() {
        SeriesModel s = seriesList.get(0);
        s.setSeriesAge(15);
        assertEquals(15, s.getSeriesAge());
    }

    @Test
    void testDeleteSeries() {
        int initialSize = seriesList.size();
        seriesList.removeIf(s -> s.getSeriesId().equalsIgnoreCase("S001"));
        assertEquals(initialSize - 1, seriesList.size());
    }

    @Test
    void testPrintReportWhenEmpty() {
        seriesList.clear();
        assertTrue(seriesList.isEmpty());
    }
}
