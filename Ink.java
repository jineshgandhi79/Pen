public class Ink {
    public static final double FULL_LEVEL = 1.0d;
    public static final double EMPTY_LEVEL = 0.0d;
    public static final double UNITS_CONSUMED_PER_WRITE = 0.05d;

    private final String colour;
    private double level;

    private Ink(String colour, double level) {
        this.colour = colour;
        this.level = level;
    }

    public static Ink fullCartridge(String colour) {
        if (colour == null) {
            throw new IllegalArgumentException("colour must not be null");
        }
        return new Ink(colour, FULL_LEVEL);
    }

    public void consume() {
        double proposed = this.level - UNITS_CONSUMED_PER_WRITE;
        if (proposed <= EMPTY_LEVEL) {
            this.level = EMPTY_LEVEL;
            return;
        }
        this.level = proposed;
    }

    public boolean isEmpty() {
        return this.level <= EMPTY_LEVEL;
    }

    public double getLevel() {
        return this.level;
    }

    public String getColour() {
        return this.colour;
    }

    public String levelAsPercentage() {
        long percent = Math.round(this.level * 100.0d);
        return percent + "%";
    }
}
