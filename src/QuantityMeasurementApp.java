public class QuantityMeasurementApp {

    // ENUM for Units
    enum Unit {
        FEET, INCHES
    }

    // Quantity Class
    static class Quantity {
        private double value;
        private Unit unit;

        public Quantity(double value, Unit unit) {
            if (Double.isNaN(value)) {
                throw new IllegalArgumentException("Invalid value");
            }
            this.value = value;
            this.unit = unit;
        }

        public double toInches() {
            if (unit == Unit.FEET) {
                return value * 12;
            }
            return value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || !(obj instanceof Quantity)) return false;

            Quantity other = (Quantity) obj;
            return Double.compare(this.toInches(), other.toInches()) == 0;
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // Inches comparison
        Quantity inch1 = new Quantity(1.0, Unit.INCHES);
        Quantity inch2 = new Quantity(1.0, Unit.INCHES);
        System.out.println("1 inch == 1 inch : " + inch1.equals(inch2));

        // Feet comparison
        Quantity feet1 = new Quantity(1.0, Unit.FEET);
        Quantity feet2 = new Quantity(1.0, Unit.FEET);
        System.out.println("1 ft == 1 ft : " + feet1.equals(feet2));

        // Cross-unit comparison
        Quantity oneFoot = new Quantity(1.0, Unit.FEET);
        Quantity twelveInches = new Quantity(12.0, Unit.INCHES);
        System.out.println("1 ft == 12 inches : " + oneFoot.equals(twelveInches));
    }
}