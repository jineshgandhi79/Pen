public class BallPointPen extends BasePen {
    public BallPointPen(String colour) {
        super(colour);
    }

    @Override
    protected void performOpen() {
    }

    @Override
    protected void performClose() {
    }

    @Override
    protected String penTypeName() {
        return "Ballpoint pen";
    }
}
