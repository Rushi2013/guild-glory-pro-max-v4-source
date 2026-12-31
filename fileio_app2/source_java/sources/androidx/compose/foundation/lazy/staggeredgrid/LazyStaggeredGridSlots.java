package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGrid.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "", "positions", "", "sizes", "([I[I)V", "getPositions", "()[I", "getSizes", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridSlots {
    public static final int $stable = 8;
    private final int[] positions;
    private final int[] sizes;

    static {
            return
    }

    public LazyStaggeredGridSlots(int[] r1, int[] r2) {
            r0 = this;
            r0.<init>()
            r0.positions = r1
            r0.sizes = r2
            return
    }

    public final int[] getPositions() {
            r1 = this;
            int[] r0 = r1.positions
            return r0
    }

    public final int[] getSizes() {
            r1 = this;
            int[] r0 = r1.sizes
            return r0
    }
}
