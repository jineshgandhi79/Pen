public class PenFactory {
    public static Pen createPen(PenType type, String colour) {
        if (type == null) {
            throw new UnknownPenTypeException("No pen implementation found for type: null");
        }
        switch (type) {
            case BALLPOINT:
                return new BallPointPen(colour);
            case GEL:
                return new GelPen(colour);
            case INK:
                return new InkPen(colour);
            case RETRACTABLE_BALLPOINT:
                return new RetractableBallPointPen(colour);
            case RETRACTABLE_GEL:
                return new RetractableGelPen(colour);
            default:
                throw new UnknownPenTypeException("No pen implementation found for type: " + type.name());
        }
    }
}
