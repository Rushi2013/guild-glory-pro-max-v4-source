package androidx.compose.ui.text.style;
/* compiled from: TextGeometricTransform.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"lerp", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "start", "stop", "fraction", "", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextGeometricTransformKt {
    public static final androidx.compose.ui.text.style.TextGeometricTransform lerp(androidx.compose.ui.text.style.TextGeometricTransform r3, androidx.compose.ui.text.style.TextGeometricTransform r4, float r5) {
            androidx.compose.ui.text.style.TextGeometricTransform r0 = new androidx.compose.ui.text.style.TextGeometricTransform
            float r1 = r3.getScaleX()
            float r2 = r4.getScaleX()
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r2, r5)
            float r3 = r3.getSkewX()
            float r4 = r4.getSkewX()
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r4, r5)
            r0.<init>(r1, r3)
            return r0
    }
}
