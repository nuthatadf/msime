package app.msime.android;

/** 符号网格按可见高度分配整数行：保留最小格高，能放下多行时均分剩余空间，但不超过最大格高。 */
public final class SymbolGridRowPolicy {
    private SymbolGridRowPolicy() { }

    /**
     * 返回单个网格格子的内容高度（像素）。格子上下间距由调用方另行加入。
     * 可见区域不足一行时返回最小高度，让外层滚动容器承载溢出内容。
     * 均分后的高度不超过最大格高：矮键盘只放得下一两行时，不把这一两行拉成整块高的方块；
     * 剩下的空间露出下一行的上半截，或在分类没有更多行时留空。最大格高小于最小格高时以最小格高为准。
     */
    public static int cellHeight(int visibleHeightPx, int minimumCellHeightPx, int maximumCellHeightPx,
            int verticalMarginPx) {
        if (minimumCellHeightPx <= 0) return 0;
        if (visibleHeightPx <= 0) return minimumCellHeightPx;
        int rowExtent = minimumCellHeightPx + Math.max(0, verticalMarginPx) * 2;
        int rows = visibleHeightPx / rowExtent;
        if (rows <= 0) return minimumCellHeightPx;
        int candidate = visibleHeightPx / rows - Math.max(0, verticalMarginPx) * 2;
        return Math.max(minimumCellHeightPx, Math.min(candidate, maximumCellHeightPx));
    }
}
