package androidx.compose.material3.internal;
/* compiled from: MenuPosition.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0006J\u0010\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u0006J\u0010\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0006¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/internal/MenuPosition;", "", "()V", "bottomToAnchorTop", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "offset", "", "bottomToWindowBottom", "margin", "centerToAnchorTop", "endToAnchorEnd", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "leftToWindowLeft", "rightToWindowRight", "startToAnchorStart", "topToAnchorBottom", "topToWindowTop", "Horizontal", "Vertical", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MenuPosition {
    public static final int $stable = 0;
    public static final androidx.compose.material3.internal.MenuPosition INSTANCE = null;

    /* compiled from: MenuPosition.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "", "position", "", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "menuWidth", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "position-95KtPRI", "(Landroidx/compose/ui/unit/IntRect;JILandroidx/compose/ui/unit/LayoutDirection;)I", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Horizontal {
        /* renamed from: position-95KtPRI */
        int mo2571position95KtPRI(androidx.compose.ui.unit.IntRect r1, long r2, int r4, androidx.compose.ui.unit.LayoutDirection r5);
    }

    /* compiled from: MenuPosition.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material3/internal/MenuPosition$Vertical;", "", "position", "", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "menuHeight", "position-JVtK1S4", "(Landroidx/compose/ui/unit/IntRect;JI)I", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Vertical {
        /* renamed from: position-JVtK1S4 */
        int mo2572positionJVtK1S4(androidx.compose.ui.unit.IntRect r1, long r2, int r4);
    }

    static {
            androidx.compose.material3.internal.MenuPosition r0 = new androidx.compose.material3.internal.MenuPosition
            r0.<init>()
            androidx.compose.material3.internal.MenuPosition.INSTANCE = r0
            return
    }

    private MenuPosition() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ androidx.compose.material3.internal.MenuPosition.Vertical bottomToAnchorTop$default(androidx.compose.material3.internal.MenuPosition r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = r0.bottomToAnchorTop(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.internal.MenuPosition.Vertical bottomToWindowBottom$default(androidx.compose.material3.internal.MenuPosition r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = r0.bottomToWindowBottom(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.internal.MenuPosition.Vertical centerToAnchorTop$default(androidx.compose.material3.internal.MenuPosition r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = r0.centerToAnchorTop(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.internal.MenuPosition.Horizontal endToAnchorEnd$default(androidx.compose.material3.internal.MenuPosition r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.material3.internal.MenuPosition$Horizontal r0 = r0.endToAnchorEnd(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.internal.MenuPosition.Horizontal leftToWindowLeft$default(androidx.compose.material3.internal.MenuPosition r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.material3.internal.MenuPosition$Horizontal r0 = r0.leftToWindowLeft(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.internal.MenuPosition.Horizontal rightToWindowRight$default(androidx.compose.material3.internal.MenuPosition r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.material3.internal.MenuPosition$Horizontal r0 = r0.rightToWindowRight(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.internal.MenuPosition.Horizontal startToAnchorStart$default(androidx.compose.material3.internal.MenuPosition r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.material3.internal.MenuPosition$Horizontal r0 = r0.startToAnchorStart(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.internal.MenuPosition.Vertical topToAnchorBottom$default(androidx.compose.material3.internal.MenuPosition r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = r0.topToAnchorBottom(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.internal.MenuPosition.Vertical topToWindowTop$default(androidx.compose.material3.internal.MenuPosition r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = r0.topToWindowTop(r1)
            return r0
    }

    public final androidx.compose.material3.internal.MenuPosition.Vertical bottomToAnchorTop(int r4) {
            r3 = this;
            androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical r0 = new androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getBottom()
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r2 = r2.getTop()
            r0.<init>(r1, r2, r4)
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = (androidx.compose.material3.internal.MenuPosition.Vertical) r0
            return r0
    }

    public final androidx.compose.material3.internal.MenuPosition.Vertical bottomToWindowBottom(int r3) {
            r2 = this;
            androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical r0 = new androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getBottom()
            r0.<init>(r1, r3)
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = (androidx.compose.material3.internal.MenuPosition.Vertical) r0
            return r0
    }

    public final androidx.compose.material3.internal.MenuPosition.Vertical centerToAnchorTop(int r4) {
            r3 = this;
            androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical r0 = new androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r2 = r2.getTop()
            r0.<init>(r1, r2, r4)
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = (androidx.compose.material3.internal.MenuPosition.Vertical) r0
            return r0
    }

    public final androidx.compose.material3.internal.MenuPosition.Horizontal endToAnchorEnd(int r4) {
            r3 = this;
            androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal r0 = new androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getEnd()
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r2 = r2.getEnd()
            r0.<init>(r1, r2, r4)
            androidx.compose.material3.internal.MenuPosition$Horizontal r0 = (androidx.compose.material3.internal.MenuPosition.Horizontal) r0
            return r0
    }

    public final androidx.compose.material3.internal.MenuPosition.Horizontal leftToWindowLeft(int r3) {
            r2 = this;
            androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal r0 = new androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal
            androidx.compose.ui.AbsoluteAlignment r1 = androidx.compose.ui.AbsoluteAlignment.INSTANCE
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getLeft()
            r0.<init>(r1, r3)
            androidx.compose.material3.internal.MenuPosition$Horizontal r0 = (androidx.compose.material3.internal.MenuPosition.Horizontal) r0
            return r0
    }

    public final androidx.compose.material3.internal.MenuPosition.Horizontal rightToWindowRight(int r3) {
            r2 = this;
            androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal r0 = new androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal
            androidx.compose.ui.AbsoluteAlignment r1 = androidx.compose.ui.AbsoluteAlignment.INSTANCE
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getRight()
            r0.<init>(r1, r3)
            androidx.compose.material3.internal.MenuPosition$Horizontal r0 = (androidx.compose.material3.internal.MenuPosition.Horizontal) r0
            return r0
    }

    public final androidx.compose.material3.internal.MenuPosition.Horizontal startToAnchorStart(int r4) {
            r3 = this;
            androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal r0 = new androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getStart()
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r2 = r2.getStart()
            r0.<init>(r1, r2, r4)
            androidx.compose.material3.internal.MenuPosition$Horizontal r0 = (androidx.compose.material3.internal.MenuPosition.Horizontal) r0
            return r0
    }

    public final androidx.compose.material3.internal.MenuPosition.Vertical topToAnchorBottom(int r4) {
            r3 = this;
            androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical r0 = new androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getTop()
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r2 = r2.getBottom()
            r0.<init>(r1, r2, r4)
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = (androidx.compose.material3.internal.MenuPosition.Vertical) r0
            return r0
    }

    public final androidx.compose.material3.internal.MenuPosition.Vertical topToWindowTop(int r3) {
            r2 = this;
            androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical r0 = new androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getTop()
            r0.<init>(r1, r3)
            androidx.compose.material3.internal.MenuPosition$Vertical r0 = (androidx.compose.material3.internal.MenuPosition.Vertical) r0
            return r0
    }
}
