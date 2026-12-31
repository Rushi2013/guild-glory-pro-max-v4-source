package androidx.compose.material3.internal;
/* compiled from: MenuPosition.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/internal/AnchorAlignmentOffsetPosition;", "", "()V", "Horizontal", "Vertical", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnchorAlignmentOffsetPosition {
    public static final int $stable = 0;
    public static final androidx.compose.material3.internal.AnchorAlignmentOffsetPosition INSTANCE = null;

    /* compiled from: MenuPosition.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\b\u001a\u00020\u0003HÂ\u0003J\t\u0010\t\u001a\u00020\u0003HÂ\u0003J\t\u0010\n\u001a\u00020\u0006HÂ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÖ\u0001J2\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/internal/AnchorAlignmentOffsetPosition$Horizontal;", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "menuAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "anchorAlignment", "offset", "", "(Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Horizontal;I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "position", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "menuWidth", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "position-95KtPRI", "(Landroidx/compose/ui/unit/IntRect;JILandroidx/compose/ui/unit/LayoutDirection;)I", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Horizontal implements androidx.compose.material3.internal.MenuPosition.Horizontal {
        public static final int $stable = 0;
        private final androidx.compose.ui.Alignment.Horizontal anchorAlignment;
        private final androidx.compose.ui.Alignment.Horizontal menuAlignment;
        private final int offset;

        static {
                return
        }

        public Horizontal(androidx.compose.ui.Alignment.Horizontal r1, androidx.compose.ui.Alignment.Horizontal r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.menuAlignment = r1
                r0.anchorAlignment = r2
                r0.offset = r3
                return
        }

        private final androidx.compose.ui.Alignment.Horizontal component1() {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = r1.menuAlignment
                return r0
        }

        private final androidx.compose.ui.Alignment.Horizontal component2() {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = r1.anchorAlignment
                return r0
        }

        private final int component3() {
                r1 = this;
                int r0 = r1.offset
                return r0
        }

        public static /* synthetic */ androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Horizontal copy$default(androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Horizontal r0, androidx.compose.ui.Alignment.Horizontal r1, androidx.compose.ui.Alignment.Horizontal r2, int r3, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                if (r5 == 0) goto L6
                androidx.compose.ui.Alignment$Horizontal r1 = r0.menuAlignment
            L6:
                r5 = r4 & 2
                if (r5 == 0) goto Lc
                androidx.compose.ui.Alignment$Horizontal r2 = r0.anchorAlignment
            Lc:
                r4 = r4 & 4
                if (r4 == 0) goto L12
                int r3 = r0.offset
            L12:
                androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public final androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Horizontal copy(androidx.compose.ui.Alignment.Horizontal r2, androidx.compose.ui.Alignment.Horizontal r3, int r4) {
                r1 = this;
                androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal r0 = new androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal
                r0.<init>(r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Horizontal
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal r5 = (androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Horizontal) r5
                androidx.compose.ui.Alignment$Horizontal r1 = r4.menuAlignment
                androidx.compose.ui.Alignment$Horizontal r3 = r5.menuAlignment
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                androidx.compose.ui.Alignment$Horizontal r1 = r4.anchorAlignment
                androidx.compose.ui.Alignment$Horizontal r3 = r5.anchorAlignment
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                int r1 = r4.offset
                int r5 = r5.offset
                if (r1 == r5) goto L29
                return r2
            L29:
                return r0
        }

        public int hashCode() {
                r2 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = r2.menuAlignment
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                androidx.compose.ui.Alignment$Horizontal r1 = r2.anchorAlignment
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.offset
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        @Override // androidx.compose.material3.internal.MenuPosition.Horizontal
        /* renamed from: position-95KtPRI  reason: not valid java name */
        public int mo2571position95KtPRI(androidx.compose.ui.unit.IntRect r2, long r3, int r5, androidx.compose.ui.unit.LayoutDirection r6) {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r3 = r1.anchorAlignment
                int r4 = r2.getWidth()
                r0 = 0
                int r3 = r3.align(r0, r4, r6)
                androidx.compose.ui.Alignment$Horizontal r4 = r1.menuAlignment
                int r4 = r4.align(r0, r5, r6)
                int r4 = -r4
                androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r6 != r5) goto L19
                int r5 = r1.offset
                goto L1c
            L19:
                int r5 = r1.offset
                int r5 = -r5
            L1c:
                int r2 = r2.getLeft()
                int r2 = r2 + r3
                int r2 = r2 + r4
                int r2 = r2 + r5
                return r2
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Horizontal(menuAlignment="
                r0.<init>(r1)
                androidx.compose.ui.Alignment$Horizontal r1 = r2.menuAlignment
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", anchorAlignment="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.ui.Alignment$Horizontal r1 = r2.anchorAlignment
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", offset="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.offset
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: MenuPosition.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\b\u001a\u00020\u0003HÂ\u0003J\t\u0010\t\u001a\u00020\u0003HÂ\u0003J\t\u0010\n\u001a\u00020\u0006HÂ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÖ\u0001J*\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/internal/AnchorAlignmentOffsetPosition$Vertical;", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "menuAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "anchorAlignment", "offset", "", "(Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/Alignment$Vertical;I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "position", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "menuHeight", "position-JVtK1S4", "(Landroidx/compose/ui/unit/IntRect;JI)I", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Vertical implements androidx.compose.material3.internal.MenuPosition.Vertical {
        public static final int $stable = 0;
        private final androidx.compose.ui.Alignment.Vertical anchorAlignment;
        private final androidx.compose.ui.Alignment.Vertical menuAlignment;
        private final int offset;

        static {
                return
        }

        public Vertical(androidx.compose.ui.Alignment.Vertical r1, androidx.compose.ui.Alignment.Vertical r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.menuAlignment = r1
                r0.anchorAlignment = r2
                r0.offset = r3
                return
        }

        private final androidx.compose.ui.Alignment.Vertical component1() {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r0 = r1.menuAlignment
                return r0
        }

        private final androidx.compose.ui.Alignment.Vertical component2() {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r0 = r1.anchorAlignment
                return r0
        }

        private final int component3() {
                r1 = this;
                int r0 = r1.offset
                return r0
        }

        public static /* synthetic */ androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Vertical copy$default(androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Vertical r0, androidx.compose.ui.Alignment.Vertical r1, androidx.compose.ui.Alignment.Vertical r2, int r3, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                if (r5 == 0) goto L6
                androidx.compose.ui.Alignment$Vertical r1 = r0.menuAlignment
            L6:
                r5 = r4 & 2
                if (r5 == 0) goto Lc
                androidx.compose.ui.Alignment$Vertical r2 = r0.anchorAlignment
            Lc:
                r4 = r4 & 4
                if (r4 == 0) goto L12
                int r3 = r0.offset
            L12:
                androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public final androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Vertical copy(androidx.compose.ui.Alignment.Vertical r2, androidx.compose.ui.Alignment.Vertical r3, int r4) {
                r1 = this;
                androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical r0 = new androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical
                r0.<init>(r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Vertical
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical r5 = (androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.Vertical) r5
                androidx.compose.ui.Alignment$Vertical r1 = r4.menuAlignment
                androidx.compose.ui.Alignment$Vertical r3 = r5.menuAlignment
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                androidx.compose.ui.Alignment$Vertical r1 = r4.anchorAlignment
                androidx.compose.ui.Alignment$Vertical r3 = r5.anchorAlignment
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                int r1 = r4.offset
                int r5 = r5.offset
                if (r1 == r5) goto L29
                return r2
            L29:
                return r0
        }

        public int hashCode() {
                r2 = this;
                androidx.compose.ui.Alignment$Vertical r0 = r2.menuAlignment
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                androidx.compose.ui.Alignment$Vertical r1 = r2.anchorAlignment
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.offset
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        @Override // androidx.compose.material3.internal.MenuPosition.Vertical
        /* renamed from: position-JVtK1S4  reason: not valid java name */
        public int mo2572positionJVtK1S4(androidx.compose.ui.unit.IntRect r2, long r3, int r5) {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r3 = r1.anchorAlignment
                int r4 = r2.getHeight()
                r0 = 0
                int r3 = r3.align(r0, r4)
                androidx.compose.ui.Alignment$Vertical r4 = r1.menuAlignment
                int r4 = r4.align(r0, r5)
                int r4 = -r4
                int r2 = r2.getTop()
                int r2 = r2 + r3
                int r2 = r2 + r4
                int r3 = r1.offset
                int r2 = r2 + r3
                return r2
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Vertical(menuAlignment="
                r0.<init>(r1)
                androidx.compose.ui.Alignment$Vertical r1 = r2.menuAlignment
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", anchorAlignment="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.ui.Alignment$Vertical r1 = r2.anchorAlignment
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", offset="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.offset
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            androidx.compose.material3.internal.AnchorAlignmentOffsetPosition r0 = new androidx.compose.material3.internal.AnchorAlignmentOffsetPosition
            r0.<init>()
            androidx.compose.material3.internal.AnchorAlignmentOffsetPosition.INSTANCE = r0
            return
    }

    private AnchorAlignmentOffsetPosition() {
            r0 = this;
            r0.<init>()
            return
    }
}
