package androidx.compose.foundation.text.handwriting;
/* compiled from: StylusHandwriting.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0007\u001a\u00020\b*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0000\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003¨\u0006\r"}, d2 = {"HandwritingBoundsHorizontalOffset", "Landroidx/compose/ui/unit/Dp;", "getHandwritingBoundsHorizontalOffset", "()F", "F", "HandwritingBoundsVerticalOffset", "getHandwritingBoundsVerticalOffset", "stylusHandwriting", "Landroidx/compose/ui/Modifier;", "enabled", "", "onHandwritingSlopExceeded", "Lkotlin/Function0;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StylusHandwritingKt {
    private static final float HandwritingBoundsHorizontalOffset = 0.0f;
    private static final float HandwritingBoundsVerticalOffset = 0.0f;

    static {
            r0 = 40
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.text.handwriting.StylusHandwritingKt.HandwritingBoundsVerticalOffset = r0
            r0 = 10
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.text.handwriting.StylusHandwritingKt.HandwritingBoundsHorizontalOffset = r0
            return
    }

    public static final float getHandwritingBoundsHorizontalOffset() {
            float r0 = androidx.compose.foundation.text.handwriting.StylusHandwritingKt.HandwritingBoundsHorizontalOffset
            return r0
    }

    public static final float getHandwritingBoundsVerticalOffset() {
            float r0 = androidx.compose.foundation.text.handwriting.StylusHandwritingKt.HandwritingBoundsVerticalOffset
            return r0
    }

    public static final androidx.compose.ui.Modifier stylusHandwriting(androidx.compose.ui.Modifier r0, boolean r1, kotlin.jvm.functions.Function0<java.lang.Boolean> r2) {
            if (r1 == 0) goto L1b
            boolean r1 = androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt.isStylusHandwritingSupported()
            if (r1 == 0) goto L1b
            androidx.compose.foundation.text.handwriting.StylusHandwritingElementWithNegativePadding r1 = new androidx.compose.foundation.text.handwriting.StylusHandwritingElementWithNegativePadding
            r1.<init>(r2)
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            float r1 = androidx.compose.foundation.text.handwriting.StylusHandwritingKt.HandwritingBoundsHorizontalOffset
            float r2 = androidx.compose.foundation.text.handwriting.StylusHandwritingKt.HandwritingBoundsVerticalOffset
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m682paddingVpY3zN4(r0, r1, r2)
        L1b:
            return r0
    }
}
