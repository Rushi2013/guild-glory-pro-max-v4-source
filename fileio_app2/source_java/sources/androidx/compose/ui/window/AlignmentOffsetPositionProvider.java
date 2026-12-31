package androidx.compose.ui.window;
/* compiled from: Popup.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J2\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/window/AlignmentOffsetPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "alignment", "Landroidx/compose/ui/Alignment;", "offset", "Landroidx/compose/ui/unit/IntOffset;", "(Landroidx/compose/ui/Alignment;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "getOffset-nOcc-ac", "()J", "J", "calculatePosition", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "popupContentSize", "calculatePosition-llwVHH4", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AlignmentOffsetPositionProvider implements androidx.compose.ui.window.PopupPositionProvider {
    public static final int $stable = 0;
    private final androidx.compose.ui.Alignment alignment;
    private final long offset;

    static {
            return
    }

    private AlignmentOffsetPositionProvider(androidx.compose.ui.Alignment r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.alignment = r1
            r0.offset = r2
            return
    }

    public /* synthetic */ AlignmentOffsetPositionProvider(androidx.compose.ui.Alignment r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public long mo345calculatePositionllwVHH4(androidx.compose.ui.unit.IntRect r7, long r8, androidx.compose.ui.unit.LayoutDirection r10, long r11) {
            r6 = this;
            androidx.compose.ui.Alignment r0 = r6.alignment
            androidx.compose.ui.unit.IntSize$Companion r8 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r8.m6474getZeroYbymL2g()
            long r3 = r7.m6453getSizeYbymL2g()
            r5 = r10
            long r8 = r0.mo3445alignKFBX0sM(r1, r3, r5)
            androidx.compose.ui.Alignment r0 = r6.alignment
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r1.m6474getZeroYbymL2g()
            r3 = r11
            long r11 = r0.mo3445alignKFBX0sM(r1, r3, r5)
            long r11 = androidx.compose.ui.unit.IntOffset.m6435unaryMinusnOccac(r11)
            long r0 = r6.offset
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r10 != r1) goto L2e
            r10 = 1
            goto L2f
        L2e:
            r10 = -1
        L2f:
            int r0 = r0 * r10
            long r1 = r6.offset
            int r10 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r10)
            long r2 = r7.m6455getTopLeftnOccac()
            long r7 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r2, r8)
            long r7 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r7, r11)
            long r7 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r7, r0)
            return r7
    }

    public final androidx.compose.ui.Alignment getAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    /* renamed from: getOffset-nOcc-ac  reason: not valid java name */
    public final long m6553getOffsetnOccac() {
            r2 = this;
            long r0 = r2.offset
            return r0
    }
}
