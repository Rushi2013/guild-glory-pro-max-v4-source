package androidx.compose.foundation.text;
/* compiled from: TextLayoutResultProxy.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0000ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0000ø\u0001\u0000¢\u0006\u0004\b&\u0010$J\u0016\u0010'\u001a\u00020\u001a*\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010$R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Landroidx/compose/foundation/text/TextLayoutResultProxy;", "", "value", "Landroidx/compose/ui/text/TextLayoutResult;", "innerTextFieldCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "decorationBoxCoordinates", "(Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;)V", "getDecorationBoxCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setDecorationBoxCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "getInnerTextFieldCoordinates", "setInnerTextFieldCoordinates", "getValue", "()Landroidx/compose/ui/text/TextLayoutResult;", "getLineEnd", "", "lineIndex", "visibleEnd", "", "getLineForVerticalPosition", "vertical", "", "getOffsetForPosition", "position", "Landroidx/compose/ui/geometry/Offset;", "coerceInVisibleBounds", "getOffsetForPosition-3MmeM6k", "(JZ)I", "isPositionOnText", "offset", "isPositionOnText-k-4lQ0M", "(J)Z", "translateDecorationToInnerCoordinates", "translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release", "(J)J", "translateInnerToDecorationCoordinates", "translateInnerToDecorationCoordinates-MK-Hz9U$foundation_release", "coercedInVisibleBoundsOfInputText", "coercedInVisibleBoundsOfInputText-MK-Hz9U", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayoutResultProxy {
    public static final int $stable = 8;
    private androidx.compose.ui.layout.LayoutCoordinates decorationBoxCoordinates;
    private androidx.compose.ui.layout.LayoutCoordinates innerTextFieldCoordinates;
    private final androidx.compose.ui.text.TextLayoutResult value;

    static {
            return
    }

    public TextLayoutResultProxy(androidx.compose.ui.text.TextLayoutResult r1, androidx.compose.ui.layout.LayoutCoordinates r2, androidx.compose.ui.layout.LayoutCoordinates r3) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            r0.innerTextFieldCoordinates = r2
            r0.decorationBoxCoordinates = r3
            return
    }

    public /* synthetic */ TextLayoutResultProxy(androidx.compose.ui.text.TextLayoutResult r2, androidx.compose.ui.layout.LayoutCoordinates r3, androidx.compose.ui.layout.LayoutCoordinates r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r1 = this;
            r6 = r5 & 2
            r0 = 0
            if (r6 == 0) goto L6
            r3 = r0
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = r0
        Lb:
            r1.<init>(r2, r3, r4)
            return
    }

    /* renamed from: coercedInVisibleBoundsOfInputText-MK-Hz9U  reason: not valid java name */
    private final long m1089coercedInVisibleBoundsOfInputTextMKHz9U(long r6) {
            r5 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r5.innerTextFieldCoordinates
            if (r0 == 0) goto L1e
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto L16
            androidx.compose.ui.layout.LayoutCoordinates r1 = r5.decorationBoxCoordinates
            r2 = 0
            if (r1 == 0) goto L1c
            r3 = 0
            r4 = 2
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(r1, r0, r3, r4, r2)
            goto L1c
        L16:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r2 = r0.getZero()
        L1c:
            if (r2 != 0) goto L24
        L1e:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r2 = r0.getZero()
        L24:
            long r6 = androidx.compose.foundation.text.TextLayoutResultProxyKt.m1095access$coerceIn3MmeM6k(r6, r2)
            return r6
    }

    public static /* synthetic */ int getLineEnd$default(androidx.compose.foundation.text.TextLayoutResultProxy r0, int r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            int r0 = r0.getLineEnd(r1, r2)
            return r0
    }

    /* renamed from: getOffsetForPosition-3MmeM6k$default  reason: not valid java name */
    public static /* synthetic */ int m1090getOffsetForPosition3MmeM6k$default(androidx.compose.foundation.text.TextLayoutResultProxy r0, long r1, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r3 = 1
        L5:
            int r0 = r0.m1091getOffsetForPosition3MmeM6k(r1, r3)
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getDecorationBoxCoordinates() {
            r1 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.decorationBoxCoordinates
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getInnerTextFieldCoordinates() {
            r1 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.innerTextFieldCoordinates
            return r0
    }

    public final int getLineEnd(int r2, boolean r3) {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.value
            int r2 = r0.getLineEnd(r2, r3)
            return r2
    }

    public final int getLineForVerticalPosition(float r3) {
            r2 = this;
            r0 = 0
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            long r0 = r2.m1089coercedInVisibleBoundsOfInputTextMKHz9U(r0)
            long r0 = r2.m1093translateDecorationToInnerCoordinatesMKHz9U$foundation_release(r0)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            androidx.compose.ui.text.TextLayoutResult r0 = r2.value
            int r3 = r0.getLineForVerticalPosition(r3)
            return r3
    }

    /* renamed from: getOffsetForPosition-3MmeM6k  reason: not valid java name */
    public final int m1091getOffsetForPosition3MmeM6k(long r1, boolean r3) {
            r0 = this;
            if (r3 == 0) goto L6
            long r1 = r0.m1089coercedInVisibleBoundsOfInputTextMKHz9U(r1)
        L6:
            long r1 = r0.m1093translateDecorationToInnerCoordinatesMKHz9U$foundation_release(r1)
            androidx.compose.ui.text.TextLayoutResult r3 = r0.value
            int r1 = r3.m5756getOffsetForPositionk4lQ0M(r1)
            return r1
    }

    public final androidx.compose.ui.text.TextLayoutResult getValue() {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.value
            return r0
    }

    /* renamed from: isPositionOnText-k-4lQ0M  reason: not valid java name */
    public final boolean m1092isPositionOnTextk4lQ0M(long r4) {
            r3 = this;
            long r4 = r3.m1089coercedInVisibleBoundsOfInputTextMKHz9U(r4)
            long r4 = r3.m1093translateDecorationToInnerCoordinatesMKHz9U$foundation_release(r4)
            androidx.compose.ui.text.TextLayoutResult r0 = r3.value
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            int r0 = r0.getLineForVerticalPosition(r1)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            androidx.compose.ui.text.TextLayoutResult r2 = r3.value
            float r2 = r2.getLineLeft(r0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L30
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            androidx.compose.ui.text.TextLayoutResult r5 = r3.value
            float r5 = r5.getLineRight(r0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L30
            r4 = 1
            goto L31
        L30:
            r4 = 0
        L31:
            return r4
    }

    public final void setDecorationBoxCoordinates(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r0.decorationBoxCoordinates = r1
            return
    }

    public final void setInnerTextFieldCoordinates(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r0.innerTextFieldCoordinates = r1
            return
    }

    /* renamed from: translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release  reason: not valid java name */
    public final long m1093translateDecorationToInnerCoordinatesMKHz9U$foundation_release(long r5) {
            r4 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r4.innerTextFieldCoordinates
            if (r0 == 0) goto L22
            boolean r1 = r0.isAttached()
            r2 = 0
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 != 0) goto L10
            goto L22
        L10:
            androidx.compose.ui.layout.LayoutCoordinates r1 = r4.decorationBoxCoordinates
            if (r1 == 0) goto L22
            boolean r3 = r1.isAttached()
            if (r3 == 0) goto L1b
            r2 = r1
        L1b:
            if (r2 != 0) goto L1e
            goto L22
        L1e:
            long r5 = r0.mo5184localPositionOfR5De75A(r2, r5)
        L22:
            return r5
    }

    /* renamed from: translateInnerToDecorationCoordinates-MK-Hz9U$foundation_release  reason: not valid java name */
    public final long m1094translateInnerToDecorationCoordinatesMKHz9U$foundation_release(long r5) {
            r4 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r4.innerTextFieldCoordinates
            if (r0 == 0) goto L22
            boolean r1 = r0.isAttached()
            r2 = 0
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 != 0) goto L10
            goto L22
        L10:
            androidx.compose.ui.layout.LayoutCoordinates r1 = r4.decorationBoxCoordinates
            if (r1 == 0) goto L22
            boolean r3 = r1.isAttached()
            if (r3 == 0) goto L1b
            r2 = r1
        L1b:
            if (r2 != 0) goto L1e
            goto L22
        L1e:
            long r5 = r2.mo5184localPositionOfR5De75A(r0, r5)
        L22:
            return r5
    }
}
