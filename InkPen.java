public class InkPen extends BasePen {
    public InkPen(String colour) {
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
        return "Ink pen";
    }
}
