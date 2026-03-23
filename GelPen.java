public class GelPen extends BasePen {
    public GelPen(String colour) {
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
        return "Gel pen";
    }
}
