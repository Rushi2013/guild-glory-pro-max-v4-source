package androidx.compose.material3.internal;
/* compiled from: MenuPosition.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/internal/WindowAlignmentMarginPosition;", "", "()V", "Horizontal", "Vertical", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowAlignmentMarginPosition {
    public static final int $stable = 0;
    public static final androidx.compose.material3.internal.WindowAlignmentMarginPosition INSTANCE = null;

    /* compiled from: MenuPosition.kt */
    @kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\u0003HÂ\u0003J\t\u0010\b\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J2\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/internal/WindowAlignmentMarginPosition$Horizontal;", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "alignment", "Landroidx/compose/ui/Alignment$Horizontal;", "margin", "", "(Landroidx/compose/ui/Alignment$Horizontal;I)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "position", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "menuWidth", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "position-95KtPRI", "(Landroidx/compose/ui/unit/IntRect;JILandroidx/compose/ui/unit/LayoutDirection;)I", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Horizontal implements androidx.compose.material3.internal.MenuPosition.Horizontal {
        public static final int $stable = 0;
        private final androidx.compose.ui.Alignment.Horizontal alignment;
        private final int margin;

        static {
                return
        }

        public Horizontal(androidx.compose.ui.Alignment.Horizontal r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.alignment = r1
                r0.margin = r2
                return
        }

        private final androidx.compose.ui.Alignment.Horizontal component1() {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = r1.alignment
                return r0
        }

        private final int component2() {
                r1 = this;
                int r0 = r1.margin
                return r0
        }

        public static /* synthetic */ androidx.compose.material3.internal.WindowAlignmentMarginPosition.Horizontal copy$default(androidx.compose.material3.internal.WindowAlignmentMarginPosition.Horizontal r0, androidx.compose.ui.Alignment.Horizontal r1, int r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                androidx.compose.ui.Alignment$Horizontal r1 = r0.alignment
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                int r2 = r0.margin
            Lc:
                androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal r0 = r0.copy(r1, r2)
                return r0
        }

        public final androidx.compose.material3.internal.WindowAlignmentMarginPosition.Horizontal copy(androidx.compose.ui.Alignment.Horizontal r2, int r3) {
                r1 = this;
                androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal r0 = new androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.material3.internal.WindowAlignmentMarginPosition.Horizontal
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal r5 = (androidx.compose.material3.internal.WindowAlignmentMarginPosition.Horizontal) r5
                androidx.compose.ui.Alignment$Horizontal r1 = r4.alignment
                androidx.compose.ui.Alignment$Horizontal r3 = r5.alignment
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.margin
                int r5 = r5.margin
                if (r1 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public int hashCode() {
                r2 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = r2.alignment
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r2.margin
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        @Override // androidx.compose.material3.internal.MenuPosition.Horizontal
        /* renamed from: position-95KtPRI */
        public int mo2571position95KtPRI(androidx.compose.ui.unit.IntRect r2, long r3, int r5, androidx.compose.ui.unit.LayoutDirection r6) {
                r1 = this;
                int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
                int r0 = r1.margin
                int r0 = r0 * 2
                int r2 = r2 - r0
                if (r5 < r2) goto L1a
                androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
                androidx.compose.ui.Alignment$Horizontal r2 = r2.getCenterHorizontally()
                int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
                int r2 = r2.align(r5, r3, r6)
                return r2
            L1a:
                androidx.compose.ui.Alignment$Horizontal r2 = r1.alignment
                int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
                int r2 = r2.align(r5, r0, r6)
                int r6 = r1.margin
                int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
                int r4 = r1.margin
                int r3 = r3 - r4
                int r3 = r3 - r5
                int r2 = kotlin.ranges.RangesKt.coerceIn(r2, r6, r3)
                return r2
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Horizontal(alignment="
                r0.<init>(r1)
                androidx.compose.ui.Alignment$Horizontal r1 = r2.alignment
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", margin="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.margin
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: MenuPosition.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\u0003HÂ\u0003J\t\u0010\b\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J*\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"Landroidx/compose/material3/internal/WindowAlignmentMarginPosition$Vertical;", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "alignment", "Landroidx/compose/ui/Alignment$Vertical;", "margin", "", "(Landroidx/compose/ui/Alignment$Vertical;I)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "position", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "menuHeight", "position-JVtK1S4", "(Landroidx/compose/ui/unit/IntRect;JI)I", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Vertical implements androidx.compose.material3.internal.MenuPosition.Vertical {
        public static final int $stable = 0;
        private final androidx.compose.ui.Alignment.Vertical alignment;
        private final int margin;

        static {
                return
        }

        public Vertical(androidx.compose.ui.Alignment.Vertical r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.alignment = r1
                r0.margin = r2
                return
        }

        private final androidx.compose.ui.Alignment.Vertical component1() {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r0 = r1.alignment
                return r0
        }

        private final int component2() {
                r1 = this;
                int r0 = r1.margin
                return r0
        }

        public static /* synthetic */ androidx.compose.material3.internal.WindowAlignmentMarginPosition.Vertical copy$default(androidx.compose.material3.internal.WindowAlignmentMarginPosition.Vertical r0, androidx.compose.ui.Alignment.Vertical r1, int r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                androidx.compose.ui.Alignment$Vertical r1 = r0.alignment
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                int r2 = r0.margin
            Lc:
                androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical r0 = r0.copy(r1, r2)
                return r0
        }

        public final androidx.compose.material3.internal.WindowAlignmentMarginPosition.Vertical copy(androidx.compose.ui.Alignment.Vertical r2, int r3) {
                r1 = this;
                androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical r0 = new androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.material3.internal.WindowAlignmentMarginPosition.Vertical
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical r5 = (androidx.compose.material3.internal.WindowAlignmentMarginPosition.Vertical) r5
                androidx.compose.ui.Alignment$Vertical r1 = r4.alignment
                androidx.compose.ui.Alignment$Vertical r3 = r5.alignment
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.margin
                int r5 = r5.margin
                if (r1 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public int hashCode() {
                r2 = this;
                androidx.compose.ui.Alignment$Vertical r0 = r2.alignment
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r2.margin
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        @Override // androidx.compose.material3.internal.MenuPosition.Vertical
        /* renamed from: position-JVtK1S4 */
        public int mo2572positionJVtK1S4(androidx.compose.ui.unit.IntRect r2, long r3, int r5) {
                r1 = this;
                int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
                int r0 = r1.margin
                int r0 = r0 * 2
                int r2 = r2 - r0
                if (r5 < r2) goto L1a
                androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
                androidx.compose.ui.Alignment$Vertical r2 = r2.getCenterVertically()
                int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
                int r2 = r2.align(r5, r3)
                return r2
            L1a:
                androidx.compose.ui.Alignment$Vertical r2 = r1.alignment
                int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
                int r2 = r2.align(r5, r0)
                int r0 = r1.margin
                int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
                int r4 = r1.margin
                int r3 = r3 - r4
                int r3 = r3 - r5
                int r2 = kotlin.ranges.RangesKt.coerceIn(r2, r0, r3)
                return r2
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Vertical(alignment="
                r0.<init>(r1)
                androidx.compose.ui.Alignment$Vertical r1 = r2.alignment
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", margin="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.margin
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            androidx.compose.material3.internal.WindowAlignmentMarginPosition r0 = new androidx.compose.material3.internal.WindowAlignmentMarginPosition
            r0.<init>()
            androidx.compose.material3.internal.WindowAlignmentMarginPosition.INSTANCE = r0
            return
    }

    private WindowAlignmentMarginPosition() {
            r0 = this;
            r0.<init>()
            return
    }
}
