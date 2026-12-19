package thaumcraft.auromancy.table.client;

/** The rendered item and its hover target share the same 16×16 crystal cell. */
record RequiredCrystalCell(int x, int y) {
    private static final int SIZE = 16;
    private static final int COLUMNS = 5;

    static RequiredCrystalCell at(int index, int left, int top) {
        return new RequiredCrystalCell(left + 234 + index % COLUMNS * SIZE,
                top + 110 + index / COLUMNS * SIZE);
    }

    boolean contains(int mouseX, int mouseY) {
        return mouseX >= x && mouseX < x + SIZE && mouseY >= y && mouseY < y + SIZE;
    }
}
