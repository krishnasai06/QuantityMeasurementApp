import java.util.Objects;

// ======================= ENUM =======================
enum LengthUnit {

    FEET(1.0),
    INCH(1.0 / 12.0);

    private final double toFeetFactor;

    LengthUnit(double toFeetFactor) {
        this.toFeetFactor = toFeetFactor;
    }

    public double toFeet(double value) {
        return value * toFeetFactor;
    }
}


// ======================= MAIN CLASS =======================
class QuantityLength {

    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    private double convertToFeet() {
        return unit.toFeet(value);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        QuantityLength other = (QuantityLength) obj;

        double epsilon = 0.0001; // floating precision safety
        return Math.abs(this.convertToFeet() - other.convertToFeet()) < epsilon;
    }

    @Override
    public int hashCode() {
        return Objects.hash(Math.round(convertToFeet() * 10000));
    }
}


// ======================= TEST CLASS =======================
class QuantityLengthTest {

    public static void main(String[] args) {

        QuantityLengthTest test = new QuantityLengthTest();

        test.testFeetToFeet_SameValue();
        test.testInchToInch_SameValue();
        test.testFeetToInch_Equivalent();
        test.testDifferentValues_NotEqual();
        test.testNullComparison();
        test.testSameReference();

        System.out.println("All test cases executed.");
    }

    void assertTrue(boolean condition, String testName) {
        if (condition) {
            System.out.println(testName + " PASSED");
        } else {
            System.out.println(testName + " FAILED");
        }
    }

    void assertFalse(boolean condition, String testName) {
        if (!condition) {
            System.out.println(testName + " PASSED");
        } else {
            System.out.println(testName + " FAILED");
        }
    }

    // ---------------- TEST CASES ----------------

    void testFeetToFeet_SameValue() {
        assertTrue(
                new QuantityLength(1.0, LengthUnit.FEET)
                        .equals(new QuantityLength(1.0, LengthUnit.FEET)),
                "testFeetToFeet_SameValue"
        );
    }

    void testInchToInch_SameValue() {
        assertTrue(
                new QuantityLength(1.0, LengthUnit.INCH)
                        .equals(new QuantityLength(1.0, LengthUnit.INCH)),
                "testInchToInch_SameValue"
        );
    }

    void testFeetToInch_Equivalent() {
        assertTrue(
                new QuantityLength(1.0, LengthUnit.FEET)
                        .equals(new QuantityLength(12.0, LengthUnit.INCH)),
                "testFeetToInch_Equivalent"
        );
    }

    void testDifferentValues_NotEqual() {
        assertFalse(
                new QuantityLength(1.0, LengthUnit.FEET)
                        .equals(new QuantityLength(2.0, LengthUnit.FEET)),
                "testDifferentValues_NotEqual"
        );
    }

    void testNullComparison() {
        assertFalse(
                new QuantityLength(1.0, LengthUnit.FEET).equals(null),
                "testNullComparison"
        );
    }

    void testSameReference() {
        QuantityLength q = new QuantityLength(1.0, LengthUnit.FEET);
        assertTrue(q.equals(q), "testSameReference");
    }
}