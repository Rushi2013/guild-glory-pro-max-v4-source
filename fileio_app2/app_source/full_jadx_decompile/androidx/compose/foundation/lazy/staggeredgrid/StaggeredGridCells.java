package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridCells.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0003\b\t\nJ\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "", "calculateCrossAxisCellSizes", "", "Landroidx/compose/ui/unit/Density;", "availableSize", "", "spacing", "Adaptive", "Fixed", "FixedSize", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface StaggeredGridCells {

    /* compiled from: LazyStaggeredGridCells.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$Adaptive;", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "minSize", "Landroidx/compose/ui/unit/Dp;", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "equals", "", "other", "", "hashCode", "", "calculateCrossAxisCellSizes", "", "Landroidx/compose/ui/unit/Density;", "availableSize", "spacing", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Adaptive implements androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells {
        public static final int $stable = 0;
        private final float minSize;

        static {
                return
        }

        private Adaptive(float r2) {
                r1 = this;
                r1.<init>()
                r1.minSize = r2
                r0 = 0
                float r0 = (float) r0
                float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
                int r2 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r2, r0)
                if (r2 <= 0) goto L12
                return
            L12:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "invalid minSize"
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                throw r2
        }

        public /* synthetic */ Adaptive(float r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
        public int[] calculateCrossAxisCellSizes(androidx.compose.ui.unit.Density r3, int r4, int r5) {
                r2 = this;
                int r0 = r4 + r5
                float r1 = r2.minSize
                int r3 = r3.mo367roundToPx0680j_4(r1)
                int r3 = r3 + r5
                int r0 = r0 / r3
                r3 = 1
                int r3 = java.lang.Math.max(r0, r3)
                int[] r3 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridCellsKt.access$calculateCellsCrossAxisSizeImpl(r4, r3, r5)
                return r3
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells.Adaptive
                if (r0 == 0) goto L12
                float r0 = r1.minSize
                androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells$Adaptive r2 = (androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells.Adaptive) r2
                float r2 = r2.minSize
                boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r2)
                if (r2 == 0) goto L12
                r2 = 1
                goto L13
            L12:
                r2 = 0
            L13:
                return r2
        }

        public int hashCode() {
                r1 = this;
                float r0 = r1.minSize
                int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
                return r0
        }
    }

    /* compiled from: LazyStaggeredGridCells.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\u0003H\u0016J\u001c\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$Fixed;", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "count", "", "(I)V", "equals", "", "other", "", "hashCode", "calculateCrossAxisCellSizes", "", "Landroidx/compose/ui/unit/Density;", "availableSize", "spacing", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Fixed implements androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells {
        public static final int $stable = 0;
        private final int count;

        static {
                return
        }

        public Fixed(int r2) {
                r1 = this;
                r1.<init>()
                r1.count = r2
                if (r2 <= 0) goto L8
                return
            L8:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "grid with no rows/columns"
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                throw r2
        }

        @Override // androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
        public int[] calculateCrossAxisCellSizes(androidx.compose.ui.unit.Density r1, int r2, int r3) {
                r0 = this;
                int r1 = r0.count
                int[] r1 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridCellsKt.access$calculateCellsCrossAxisSizeImpl(r2, r1, r3)
                return r1
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells.Fixed
                if (r0 == 0) goto Le
                int r0 = r1.count
                androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells$Fixed r2 = (androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells.Fixed) r2
                int r2 = r2.count
                if (r0 != r2) goto Le
                r2 = 1
                goto Lf
            Le:
                r2 = 0
            Lf:
                return r2
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.count
                int r0 = -r0
                return r0
        }
    }

    /* compiled from: LazyStaggeredGridCells.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$FixedSize;", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "size", "Landroidx/compose/ui/unit/Dp;", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "equals", "", "other", "", "hashCode", "", "calculateCrossAxisCellSizes", "", "Landroidx/compose/ui/unit/Density;", "availableSize", "spacing", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class FixedSize implements androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells {
        public static final int $stable = 0;
        private final float size;

        static {
                return
        }

        private FixedSize(float r1) {
                r0 = this;
                r0.<init>()
                r0.size = r1
                return
        }

        public /* synthetic */ FixedSize(float r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
        public int[] calculateCrossAxisCellSizes(androidx.compose.ui.unit.Density r2, int r3, int r4) {
                r1 = this;
                float r0 = r1.size
                int r2 = r2.mo367roundToPx0680j_4(r0)
                int r0 = r2 + r4
                int r4 = r4 + r3
                if (r0 >= r4) goto L16
                int r4 = r4 / r0
                int[] r3 = new int[r4]
                r0 = 0
            Lf:
                if (r0 >= r4) goto L1a
                r3[r0] = r2
                int r0 = r0 + 1
                goto Lf
            L16:
                int[] r3 = new int[]{r3}
            L1a:
                return r3
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells.FixedSize
                if (r0 == 0) goto L12
                float r0 = r1.size
                androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells$FixedSize r2 = (androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells.FixedSize) r2
                float r2 = r2.size
                boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r2)
                if (r2 == 0) goto L12
                r2 = 1
                goto L13
            L12:
                r2 = 0
            L13:
                return r2
        }

        public int hashCode() {
                r1 = this;
                float r0 = r1.size
                int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
                return r0
        }
    }

    int[] calculateCrossAxisCellSizes(androidx.compose.ui.unit.Density r1, int r2, int r3);
}
