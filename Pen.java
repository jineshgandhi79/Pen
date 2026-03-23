public interface Pen {
    void open();
    void close();
    void write(String text);
    void refill(String colour);
    String getCurrentInkColour();
    double getInkLevel();
    boolean isOpen();
}
