package androidx.compose.foundation.text.input.internal;
/* compiled from: TextLayoutState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\u000b\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\n\u001a\u001e\u0010\r\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, d2 = {"coerceIn", "Landroidx/compose/ui/geometry/Offset;", "rect", "Landroidx/compose/ui/geometry/Rect;", "coerceIn-3MmeM6k", "(JLandroidx/compose/ui/geometry/Rect;)J", "fromDecorationToTextLayout", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "offset", "fromDecorationToTextLayout-Uv8p0NA", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;J)J", "fromTextLayoutToCore", "fromTextLayoutToCore-Uv8p0NA", "fromWindowToDecoration", "fromWindowToDecoration-Uv8p0NA", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayoutStateKt {
    /* renamed from: coerceIn-3MmeM6k  reason: not valid java name */
    public static final long m1220coerceIn3MmeM6k(long r3, androidx.compose.ui.geometry.Rect r5) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r1 = r5.getLeft()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L11
            float r0 = r5.getLeft()
            goto L26
        L11:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r1 = r5.getRight()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L22
            float r0 = r5.getRight()
            goto L26
        L22:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
        L26:
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r2 = r5.getTop()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L37
            float r3 = r5.getTop()
            goto L4c
        L37:
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r2 = r5.getBottom()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L48
            float r3 = r5.getBottom()
            goto L4c
        L48:
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
        L4c:
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            return r3
    }

    /* renamed from: fromDecorationToTextLayout-Uv8p0NA  reason: not valid java name */
    public static final long m1221fromDecorationToTextLayoutUv8p0NA(androidx.compose.foundation.text.input.internal.TextLayoutState r2, long r3) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r2.getTextLayoutNodeCoordinates()
            if (r0 == 0) goto L2a
            androidx.compose.ui.layout.LayoutCoordinates r2 = r2.getDecoratorNodeCoordinates()
            if (r2 == 0) goto L23
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto L1d
            boolean r1 = r2.isAttached()
            if (r1 == 0) goto L1d
            long r0 = r0.mo5184localPositionOfR5De75A(r2, r3)
            goto L1e
        L1d:
            r0 = r3
        L1e:
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
            goto L24
        L23:
            r2 = 0
        L24:
            if (r2 == 0) goto L2a
            long r3 = r2.m3609unboximpl()
        L2a:
            return r3
    }

    /* renamed from: fromTextLayoutToCore-Uv8p0NA  reason: not valid java name */
    public static final long m1222fromTextLayoutToCoreUv8p0NA(androidx.compose.foundation.text.input.internal.TextLayoutState r3, long r4) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r3.getTextLayoutNodeCoordinates()
            if (r0 == 0) goto L2f
            boolean r1 = r0.isAttached()
            r2 = 0
            if (r1 == 0) goto Le
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 == 0) goto L2f
            androidx.compose.ui.layout.LayoutCoordinates r3 = r3.getCoreNodeCoordinates()
            if (r3 == 0) goto L29
            boolean r1 = r3.isAttached()
            if (r1 == 0) goto L1e
            goto L1f
        L1e:
            r3 = r2
        L1f:
            if (r3 == 0) goto L29
            long r0 = r3.mo5184localPositionOfR5De75A(r0, r4)
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
        L29:
            if (r2 == 0) goto L2f
            long r4 = r2.m3609unboximpl()
        L2f:
            return r4
    }

    /* renamed from: fromWindowToDecoration-Uv8p0NA  reason: not valid java name */
    public static final long m1223fromWindowToDecorationUv8p0NA(androidx.compose.foundation.text.input.internal.TextLayoutState r1, long r2) {
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getDecoratorNodeCoordinates()
            if (r1 == 0) goto L10
            boolean r0 = r1.isAttached()
            if (r0 == 0) goto L10
            long r2 = r1.mo5192windowToLocalMKHz9U(r2)
        L10:
            return r2
    }
}
