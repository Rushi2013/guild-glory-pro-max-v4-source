package androidx.compose.ui.text.font;
/* compiled from: FontWeight.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"lerp", "Landroidx/compose/ui/text/font/FontWeight;", "start", "stop", "fraction", "", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontWeightKt {
    public static final androidx.compose.ui.text.font.FontWeight lerp(androidx.compose.ui.text.font.FontWeight r0, androidx.compose.ui.text.font.FontWeight r1, float r2) {
            int r0 = r0.getWeight()
            int r1 = r1.getWeight()
            int r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r1, r2)
            r1 = 1
            r2 = 1000(0x3e8, float:1.401E-42)
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            androidx.compose.ui.text.font.FontWeight r1 = new androidx.compose.ui.text.font.FontWeight
            r1.<init>(r0)
            return r1
    }
}
