package thaumcraft.scanning.client;

/** Aspect rows centered above the crosshair in scaled GUI coordinates. */
record ThaumometerAspectHudLayout(int width, int bottom, int columns, int count) {
    private static final int ICON = 16;
    private static final int PITCH = 20;
    private static final int GAP = 12;

    static boolean usesHud(boolean firstPerson, boolean heldItem) {
        return firstPerson || heldItem;
    }

    static ThaumometerAspectHudLayout of(int width, int height, int requested) {
        int bottom = height / 2 - GAP;
        int maxRows = Math.max(0, (bottom - ICON) / PITCH + 1);
        int maxColumns = Math.max(1, (width - ICON) / PITCH + 1);
        int columns = Math.min(maxColumns, Math.max(5, ceilDiv(requested, Math.max(1, maxRows))));
        int count = bottom < ICON || width < ICON ? 0 : Math.min(requested, columns * maxRows);
        return new ThaumometerAspectHudLayout(width, bottom, columns, count);
    }

    int x(int index) {
        int rowLength = Math.min(columns, count - index / columns * columns);
        return (width - ICON - (rowLength - 1) * PITCH) / 2 + index % columns * PITCH;
    }

    int y(int index) {
        return bottom - ICON - (ceilDiv(count, columns) - 1 - index / columns) * PITCH;
    }

    private static int ceilDiv(int n, int d) {
        return (n + d - 1) / d;
    }
}
