import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SeriesModelTest {

    private SeriesModel series;

    @BeforeEach
    void setUp() {
        series = new SeriesModel("S001", "Breaking Bad", 18, "62");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("S001", series.getSeriesId());
        assertEquals("Breaking Bad", series.getSeriesName());
        assertEquals(18, series.getSeriesAge());
        assertEquals("62", series.getSeriesNumberOfEps());
    }

    @Test
    void testSetters() {
        series.setSeriesId("S002");
        series.setSeriesName("Stranger Things");
        series.setSeriesAge(16);
        series.setSeriesNumberOfEps("34");

        assertEquals("S002", series.getSeriesId());
        assertEquals("Stranger Things", series.getSeriesName());
        assertEquals(16, series.getSeriesAge());
        assertEquals("34", series.getSeriesNumberOfEps());
    }

    @Test
    void testToString() {
        String expected = "\nSeries ID: S001" +
                "\nName: Breaking Bad" +
                "\nAge Restriction: 18" +
                "\nEpisodes: 62" +
                "\n************************";

        assertEquals(expected, series.toString());
    }
}
