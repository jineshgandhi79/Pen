public class Main {
    public static void main(String[] args) {
        System.out.println("--- create pens ---");
        Pen ballpoint = PenFactory.createPen(PenType.BALLPOINT, "BLUE");
        Pen gel = PenFactory.createPen(PenType.GEL, "BLUE");
        Pen ink = PenFactory.createPen(PenType.INK, "BLUE");
        Pen retractableBall = PenFactory.createPen(PenType.RETRACTABLE_BALLPOINT, "BLUE");
        Pen retractableGel = PenFactory.createPen(PenType.RETRACTABLE_GEL, "BLUE");

        Pen[] pens = new Pen[] { ballpoint, gel, ink, retractableBall, retractableGel };

        System.out.println("--- ink levels before first write ---");
        for (Pen p : pens) {
            System.out.println(p.getClass().getSimpleName() + " level: " + percentOf(p.getInkLevel()));
        }

        System.out.println("--- open and write ---");
        for (Pen p : pens) {
            p.open();
            p.write("Hello from " + p.getClass().getSimpleName());
        }

        System.out.println("--- ink levels after first write ---");
        for (Pen p : pens) {
            System.out.println(p.getClass().getSimpleName() + " level: " + percentOf(p.getInkLevel()));
        }

        System.out.println("--- refill one pen mid-use ---");
        ballpoint.refill("RED");
        System.out.println("ballpoint current colour: " + ballpoint.getCurrentInkColour());
        ballpoint.write("Writing after refill with RED");

        System.out.println("--- demonstrate retractable interface ---");
        if (retractableBall instanceof Retractable) {
            Retractable r = (Retractable) retractableBall;
            r.retract();
            try {
                retractableBall.write("This should fail because pen is retracted");
            } catch (PenIsClosedException e) {
                System.out.println(e.getMessage());
            }
            r.extend();
            retractableBall.write("Now using extend() then write");
        }

        System.out.println("--- drain a pen until ink finished ---");
        Pen penToDrain = gel;
        try {
            while (true) {
                penToDrain.write("x");
            }
        } catch (InkFinishedException e) {
            System.out.println("Drained pen caught: " + e.getMessage());
        }

        System.out.println("--- try to write on a closed pen ---");
        ballpoint.close();
        try {
            ballpoint.write("Attempting to write while closed");
        } catch (PenIsClosedException e) {
            System.out.println("Caught closed exception: " + e.getMessage());
        }

        System.out.println("--- refill drained pen and write ---");
        penToDrain.refill("GREEN");
        penToDrain.open();
        penToDrain.write("Writing successfully after refill");

        System.out.println("--- final ink levels ---");
        for (Pen p : pens) {
            System.out.println(p.getClass().getSimpleName() + " final level: " + percentOf(p.getInkLevel()));
        }
    }

    private static String percentOf(double level) {
        long percent = Math.round(level * 100.0d);
        return percent + "%";
    }
}
