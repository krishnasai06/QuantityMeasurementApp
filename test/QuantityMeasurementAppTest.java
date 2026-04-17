import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    void testFeetEquality() {
        QuantityMeasurementApp.Quantity q1 =
                new QuantityMeasurementApp.Quantity(1.0, QuantityMeasurementApp.Unit.FEET);

        QuantityMeasurementApp.Quantity q2 =
                new QuantityMeasurementApp.Quantity(1.0, QuantityMeasurementApp.Unit.FEET);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testInchesEquality() {
        QuantityMeasurementApp.Quantity q1 =
                new QuantityMeasurementApp.Quantity(5.0, QuantityMeasurementApp.Unit.INCHES);

        QuantityMeasurementApp.Quantity q2 =
                new QuantityMeasurementApp.Quantity(5.0, QuantityMeasurementApp.Unit.INCHES);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testFeetToInchesEquality() {
        QuantityMeasurementApp.Quantity q1 =
                new QuantityMeasurementApp.Quantity(1.0, QuantityMeasurementApp.Unit.FEET);

        QuantityMeasurementApp.Quantity q2 =
                new QuantityMeasurementApp.Quantity(12.0, QuantityMeasurementApp.Unit.INCHES);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testDifferentValues() {
        QuantityMeasurementApp.Quantity q1 =
                new QuantityMeasurementApp.Quantity(1.0, QuantityMeasurementApp.Unit.FEET);

        QuantityMeasurementApp.Quantity q2 =
                new QuantityMeasurementApp.Quantity(2.0, QuantityMeasurementApp.Unit.FEET);

        assertFalse(q1.equals(q2));
    }

    @Test
    void testNullComparison() {
        QuantityMeasurementApp.Quantity q =
                new QuantityMeasurementApp.Quantity(1.0, QuantityMeasurementApp.Unit.FEET);

        assertFalse(q.equals(null));
    }
}