package androidx.compose.foundation.text.selection;
/* compiled from: SelectionHandles.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u00020\bX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/selection/HandlePositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "handleReferencePoint", "Landroidx/compose/ui/Alignment;", "positionProvider", "Landroidx/compose/foundation/text/selection/OffsetProvider;", "(Landroidx/compose/ui/Alignment;Landroidx/compose/foundation/text/selection/OffsetProvider;)V", "prevPosition", "Landroidx/compose/ui/geometry/Offset;", "J", "calculatePosition", "Landroidx/compose/ui/unit/IntOffset;", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "popupContentSize", "calculatePosition-llwVHH4", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HandlePositionProvider implements androidx.compose.ui.window.PopupPositionProvider {
    public static final int $stable = 0;
    private final androidx.compose.ui.Alignment handleReferencePoint;
    private final androidx.compose.foundation.text.selection.OffsetProvider positionProvider;
    private long prevPosition;

    static {
            return
    }

    public HandlePositionProvider(androidx.compose.ui.Alignment r1, androidx.compose.foundation.text.selection.OffsetProvider r2) {
            r0 = this;
            r0.<init>()
            r0.handleReferencePoint = r1
            r0.positionProvider = r2
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r0.prevPosition = r1
            return
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public long mo345calculatePositionllwVHH4(androidx.compose.ui.unit.IntRect r7, long r8, androidx.compose.ui.unit.LayoutDirection r10, long r11) {
            r6 = this;
            androidx.compose.foundation.text.selection.OffsetProvider r8 = r6.positionProvider
            long r8 = r8.mo971provideF1C5BW0()
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r8)
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            long r8 = r6.prevPosition
        Lf:
            r6.prevPosition = r8
            androidx.compose.ui.Alignment r0 = r6.handleReferencePoint
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            long r3 = r1.m6474getZeroYbymL2g()
            r1 = r11
            r5 = r10
            long r10 = r0.mo3445alignKFBX0sM(r1, r3, r5)
            long r0 = r7.m6455getTopLeftnOccac()
            long r7 = androidx.compose.ui.unit.IntOffsetKt.m6443roundk4lQ0M(r8)
            long r7 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r0, r7)
            long r7 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r7, r10)
            return r7
    }
}
