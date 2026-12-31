package androidx.compose.foundation.text.handwriting;
/* compiled from: HandwritingDetector.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005"}, d2 = {"handwritingDetector", "Landroidx/compose/ui/Modifier;", "callback", "Lkotlin/Function0;", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HandwritingDetector_androidKt {
    public static final androidx.compose.ui.Modifier handwritingDetector(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            boolean r0 = androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt.isStylusHandwritingSupported()
            if (r0 == 0) goto L1d
            androidx.compose.foundation.text.handwriting.HandwritingDetectorElement r0 = new androidx.compose.foundation.text.handwriting.HandwritingDetectorElement
            r0.<init>(r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            float r2 = androidx.compose.foundation.text.handwriting.StylusHandwritingKt.getHandwritingBoundsHorizontalOffset()
            float r0 = androidx.compose.foundation.text.handwriting.StylusHandwritingKt.getHandwritingBoundsVerticalOffset()
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m682paddingVpY3zN4(r1, r2, r0)
        L1d:
            return r1
    }
}
