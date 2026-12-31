package androidx.compose.foundation.text.selection;
/* compiled from: SelectionMode.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\f*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014j\u0002\b\u0015j\u0002\b\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionMode;", "", "(Ljava/lang/String;I)V", "compare", "", "position", "Landroidx/compose/ui/geometry/Offset;", "bounds", "Landroidx/compose/ui/geometry/Rect;", "compare-3MmeM6k$foundation_release", "(JLandroidx/compose/ui/geometry/Rect;)I", "isSelected", "", "start", "end", "isSelected-2x9bVx0$foundation_release", "(Landroidx/compose/ui/geometry/Rect;JJ)Z", "containsInclusive", "offset", "containsInclusive-Uv8p0NA", "(Landroidx/compose/ui/geometry/Rect;J)Z", "Vertical", "Horizontal", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum SelectionMode extends java.lang.Enum<androidx.compose.foundation.text.selection.SelectionMode> {
    private static final /* synthetic */ androidx.compose.foundation.text.selection.SelectionMode[] $VALUES = null;
    public static final androidx.compose.foundation.text.selection.SelectionMode Horizontal = null;
    public static final androidx.compose.foundation.text.selection.SelectionMode Vertical = null;



    private static final /* synthetic */ androidx.compose.foundation.text.selection.SelectionMode[] $values() {
            androidx.compose.foundation.text.selection.SelectionMode r0 = androidx.compose.foundation.text.selection.SelectionMode.Vertical
            androidx.compose.foundation.text.selection.SelectionMode r1 = androidx.compose.foundation.text.selection.SelectionMode.Horizontal
            androidx.compose.foundation.text.selection.SelectionMode[] r0 = new androidx.compose.foundation.text.selection.SelectionMode[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.foundation.text.selection.SelectionMode$Vertical r0 = new androidx.compose.foundation.text.selection.SelectionMode$Vertical
            java.lang.String r1 = "Vertical"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.SelectionMode.Vertical = r0
            androidx.compose.foundation.text.selection.SelectionMode$Horizontal r0 = new androidx.compose.foundation.text.selection.SelectionMode$Horizontal
            java.lang.String r1 = "Horizontal"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.SelectionMode.Horizontal = r0
            androidx.compose.foundation.text.selection.SelectionMode[] r0 = $values()
            androidx.compose.foundation.text.selection.SelectionMode.$VALUES = r0
            return
    }

    SelectionMode(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    /* synthetic */ SelectionMode(java.lang.String r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    /* renamed from: containsInclusive-Uv8p0NA  reason: not valid java name */
    private final boolean m1386containsInclusiveUv8p0NA(androidx.compose.ui.geometry.Rect r4, long r5) {
            r3 = this;
            float r0 = r4.getLeft()
            float r1 = r4.getRight()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L2a
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 > 0) goto L2a
            float r0 = r4.getTop()
            float r4 = r4.getBottom()
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            int r6 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r6 > 0) goto L2a
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 > 0) goto L2a
            r4 = 1
            goto L2b
        L2a:
            r4 = 0
        L2b:
            return r4
    }

    public static androidx.compose.foundation.text.selection.SelectionMode valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.selection.SelectionMode> r0 = androidx.compose.foundation.text.selection.SelectionMode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.selection.SelectionMode r1 = (androidx.compose.foundation.text.selection.SelectionMode) r1
            return r1
    }

    public static androidx.compose.foundation.text.selection.SelectionMode[] values() {
            androidx.compose.foundation.text.selection.SelectionMode[] r0 = androidx.compose.foundation.text.selection.SelectionMode.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.selection.SelectionMode[] r0 = (androidx.compose.foundation.text.selection.SelectionMode[]) r0
            return r0
    }

    /* renamed from: compare-3MmeM6k$foundation_release  reason: not valid java name */
    public abstract int mo1387compare3MmeM6k$foundation_release(long r1, androidx.compose.ui.geometry.Rect r3);

    /* renamed from: isSelected-2x9bVx0$foundation_release  reason: not valid java name */
    public final boolean m1388isSelected2x9bVx0$foundation_release(androidx.compose.ui.geometry.Rect r3, long r4, long r6) {
            r2 = this;
            boolean r0 = r2.m1386containsInclusiveUv8p0NA(r3, r4)
            r1 = 1
            if (r0 != 0) goto L23
            boolean r0 = r2.m1386containsInclusiveUv8p0NA(r3, r6)
            if (r0 == 0) goto Le
            goto L23
        Le:
            int r4 = r2.mo1387compare3MmeM6k$foundation_release(r4, r3)
            int r3 = r2.mo1387compare3MmeM6k$foundation_release(r6, r3)
            r5 = 0
            if (r4 <= 0) goto L1b
            r4 = r1
            goto L1c
        L1b:
            r4 = r5
        L1c:
            if (r3 <= 0) goto L1f
            goto L20
        L1f:
            r1 = r5
        L20:
            r3 = r4 ^ r1
            return r3
        L23:
            return r1
    }
}
