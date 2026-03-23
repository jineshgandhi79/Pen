public abstract class BasePen implements Pen {
    public static final int WRITE_THRESHOLD_CHARS = 1;

    private Ink ink;
    private boolean penIsOpen;

    protected BasePen(String initialColour) {
        if (initialColour == null) {
            throw new InvalidPenConfigurationException("Pen constructed with null colour.");
        }
        this.ink = Ink.fullCartridge(initialColour);
        this.penIsOpen = false;
    }

    protected abstract void performOpen();

    protected abstract void performClose();

    protected abstract String penTypeName();

    @Override
    public void open() {
        if (this.penIsOpen) {
            return;
        }
        performOpen();
        this.penIsOpen = true;
    }

    @Override
    public void close() {
        if (!this.penIsOpen) {
            return;
        }
        performClose();
        this.penIsOpen = false;
    }

    @Override
    public void write(String text) {
        if (!this.penIsOpen) {
            throw new PenIsClosedException("Cannot write with " + penTypeName() + " — pen is closed.");
        }
        if (text == null || text.trim().isEmpty()) {
            return;
        }
        if (this.ink.isEmpty()) {
            throw new InkFinishedException("Ink finished — current colour is " + this.ink.getColour() + ". Please refill.");
        }
        int characterCount = text.length();
        int consumes = (int) Math.ceil((double) characterCount / (double) WRITE_THRESHOLD_CHARS);
        for (int i = 0; i < consumes; i++) {
            if (this.ink.isEmpty()) {
                break;
            }
            this.ink.consume();
        }
        System.out.println(text);
    }

    @Override
    public void refill(String colour) {
        this.ink = Ink.fullCartridge(colour);
    }

    @Override
    public String getCurrentInkColour() {
        return this.ink.getColour();
    }

    @Override
    public double getInkLevel() {
        return this.ink.getLevel();
    }

    @Override
    public boolean isOpen() {
        return this.penIsOpen;
    }
}
