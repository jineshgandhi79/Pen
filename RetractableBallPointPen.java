public class RetractableBallPointPen extends BasePen implements Retractable {
    public RetractableBallPointPen(String colour) {
        super(colour);
    }

    @Override
    public void extend() {
        super.open();
    }

    @Override
    public void retract() {
        super.close();
    }

    @Override
    public void open() {
        extend();
    }

    @Override
    public void close() {
        retract();
    }

    @Override
    protected void performOpen() {
    }

    @Override
    protected void performClose() {
    }

    @Override
    protected String penTypeName() {
        return "Retractable ballpoint pen";
    }
}
