
// ======================= JUNIT TEST CLASS =======================
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityLengthTest {

    // ---------- FEET ----------
    @Test
    void testFeetToFeet_SameValue() {
        assertEquals(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(1.0, LengthUnit.FEET)
        );
    }

    // ---------- INCH ----------
    @Test
    void testInchToInch_SameValue() {
        assertEquals(
                new QuantityLength(1.0, LengthUnit.INCH),
                new QuantityLength(1.0, LengthUnit.INCH)
        );
    }

    // ---------- YARD ----------
    @Test
    void testYardToFeet_Equivalent() {
        assertEquals(
                new QuantityLength(1.0, LengthUnit.YARD),
                new QuantityLength(3.0, LengthUnit.FEET)
        );
    }

    @Test
    void testYardToInch_Equivalent() {
        assertEquals(
                new QuantityLength(1.0, LengthUnit.YARD),
                new QuantityLength(36.0, LengthUnit.INCH)
        );
    }

    @Test
    void testYardToYard_DifferentValue() {
        assertNotEquals(
                new QuantityLength(1.0, LengthUnit.YARD),
                new QuantityLength(2.0, LengthUnit.YARD)
        );
    }

    // ---------- CENTIMETER ----------
    @Test
    void testCentimeterToInch_Equivalent() {
        assertEquals(
                new QuantityLength(1.0, LengthUnit.CENTIMETER),
                new QuantityLength(0.393701, LengthUnit.INCH)
        );
    }

    @Test
    void testCentimeterToFeet_NonEquivalent() {
        assertNotEquals(
                new QuantityLength(1.0, LengthUnit.CENTIMETER),
                new QuantityLength(1.0, LengthUnit.FEET)
        );
    }

    @Test
    void testCentimeterToCentimeter_SameValue() {
        assertEquals(
                new QuantityLength(2.0, LengthUnit.CENTIMETER),
                new QuantityLength(2.0, LengthUnit.CENTIMETER)
        );
    }

    // ---------- CROSS UNIT ----------
    @Test
    void testMultiUnit_YardFeetInch() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        QuantityLength inch = new QuantityLength(36.0, LengthUnit.INCH);

        assertEquals(yard, feet);
        assertEquals(feet, inch);
        assertEquals(yard, inch);
    }

    // ---------- NULL / SAFETY ----------
    @Test
    void testNullComparison() {
        assertNotEquals(
                new QuantityLength(1.0, LengthUnit.FEET),
                null
        );
    }

    @Test
    void testSameReference() {
        QuantityLength q = new QuantityLength(1.0, LengthUnit.FEET);
        assertEquals(q, q);
    }

    @Test
    void testInvalidUnitNotAllowed() {
        assertThrows(IllegalArgumentException.class, () -> {
            new QuantityLength(1.0, null);
        });
    }
}